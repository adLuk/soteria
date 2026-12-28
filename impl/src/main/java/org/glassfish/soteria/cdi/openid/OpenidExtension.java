package org.glassfish.soteria.cdi.openid;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.spi.*;
import jakarta.security.enterprise.authentication.mechanism.http.HttpAuthenticationMechanism;
import jakarta.security.enterprise.authentication.mechanism.http.OpenIdAuthenticationMechanismDefinition;
import jakarta.security.enterprise.identitystore.IdentityStore;
import org.glassfish.soteria.authorization.spi.MultiOpenIdAuthenticationMechanismDefinition;
import org.glassfish.soteria.authorization.spi.NamedOpenIdDefinition;
import org.glassfish.soteria.authorization.spi.OidcIdentityStore;
import org.glassfish.soteria.cdi.CdiProducer;
import org.glassfish.soteria.cdi.spi.BeanDecorator;
import org.glassfish.soteria.configuration.spi.openid.OpenIdAuthenticationMechanismDefinitionConsumer;
import org.glassfish.soteria.configuration.spi.openid.OpenIdAuthenticationMechanismDefinitionMapper;
import org.glassfish.soteria.configuration.spi.openid.OpenIdAuthenticationMechanismDefinitionRepository;
import org.glassfish.soteria.configuration.spi.openid.OpenIdDefaultProviderIdConsumer;
import org.glassfish.soteria.configuration.spi.openid.impl.InMemoryOpenIdAuthenticationMechanismDefinitionRepository;
import org.glassfish.soteria.configuration.spi.openid.impl.OpenIdAuthenticationMechanismDefinitionMapperImpl;
import org.glassfish.soteria.mechanisms.OpenIdAuthenticationMechanism;
import org.glassfish.soteria.mechanisms.openid.OpenIdIdentityStore;

import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.glassfish.soteria.cdi.CdiUtils.getBeanReference;

/**
 * Configure OpenID Authentication Mechanism with ability to autodetect missing beans and create default instances
 * provided in this library. Configurations are loaded from annotations and stored in map which is propagated to
 * configuration consumer beans. Whole annotation configuration is mapped to standard domain DTO classes by using mapper
 * implementation {@link OpenIdAuthenticationMechanismDefinitionMapper} and stored in {@link OpenIdAuthenticationMechanismDefinitionRepository}.
 * Repository is used as source of configuration data for configuration controller who itself become configuration
 * provider with ability to provide configuration for selected openid provider.
 */
public class OpenidExtension {

    private final Logger LOGGER;
    private final static Pattern lastIntPattern = Pattern.compile("[^0-9]+([0-9]+)$");


    private Map<String, OpenIdAuthenticationMechanismDefinition> openIdAuthenticationMechanismDefinitions = new HashMap<>();
    private String defaultOIdcProvider;


    private List<OpenIdAuthenticationMechanismDefinitionConsumer> configurationConsumer = new ArrayList<>();
    private List<OpenIdDefaultProviderIdConsumer> defaultConfigurationConsumer = new ArrayList<>();
    private OpenIdAuthenticationMechanismDefinitionRepository openIdAuthenticationMechanismRepository;
    private OidcIdentityStore identityStore;
    private OpenIdAuthenticationMechanismDefinitionMapper openidConfigMapper;
    private OpenIdAuthenticationMechanism mechanism;

    public OpenidExtension(Logger LOGGER) {
        this.LOGGER = LOGGER;
    }

    /**
     * Load OpenIdAuthenticationMechanismDefinition annotations defined in project to configure IODC based security
     * providers.
     *
     * @param eventIn an event to process with annotated type as payload.
     * @param <T>     type of bean.
     */
    public <T> void processAnnotations(ProcessAnnotatedType<T> eventIn) {
        AnnotatedType<T> annotatedType = eventIn.getAnnotatedType();
        if (annotatedType.isAnnotationPresent(OpenIdAuthenticationMechanismDefinition.class)) {
            OpenIdAuthenticationMechanismDefinition definition = annotatedType.getAnnotation(OpenIdAuthenticationMechanismDefinition.class);
            validateOpenIdParametersFormat(definition);
            String key = getProviderIdFromDefinition(definition, annotatedType, openIdAuthenticationMechanismDefinitions.keySet());
            if (defaultOIdcProvider == null) {
                defaultOIdcProvider = key;
            }
            openIdAuthenticationMechanismDefinitions.put(key, definition);
        }
        if (eventIn.getAnnotatedType().isAnnotationPresent(OpenIdAuthenticationMechanismDefinition.List.class)) {
            OpenIdAuthenticationMechanismDefinition.List annotation = annotatedType.getAnnotation(OpenIdAuthenticationMechanismDefinition.List.class);
            for (OpenIdAuthenticationMechanismDefinition definition : annotation.value()) {
                validateOpenIdParametersFormat(definition);
                String key = getProviderIdFromDefinition(definition, annotatedType, openIdAuthenticationMechanismDefinitions.keySet());
                if (defaultOIdcProvider == null) {
                    defaultOIdcProvider = key;
                }
                openIdAuthenticationMechanismDefinitions.put(key, definition);
            }
        }
        if (eventIn.getAnnotatedType().isAnnotationPresent(MultiOpenIdAuthenticationMechanismDefinition.class)) {
            MultiOpenIdAuthenticationMechanismDefinition multiOpenIdAuthenticationMechanismDefinition = eventIn.getAnnotatedType().getAnnotation(MultiOpenIdAuthenticationMechanismDefinition.class);
            defaultOIdcProvider = multiOpenIdAuthenticationMechanismDefinition.defaultProvider();
            for (NamedOpenIdDefinition openIdAuthenticationMechanismDefinition : multiOpenIdAuthenticationMechanismDefinition.value()) {
                String key = openIdAuthenticationMechanismDefinition.name();
                OpenIdAuthenticationMechanismDefinition definition = openIdAuthenticationMechanismDefinition.definition();
                if (openIdAuthenticationMechanismDefinitions.containsKey(key)) {
                    eventIn.veto();
                    LOGGER.log(Level.SEVERE, "Duplicit key: {0} for IODC provider configuration {1} is veto out.", new Object[]{key, definition});
                }
                validateOpenIdParametersFormat(definition);
                openIdAuthenticationMechanismDefinitions.put(key, definition);
            }
        }
    }

    /**
     * Scanning phase for openid related beans provided from application implementation to detect what needs to be
     * created to allow application work properly.
     *
     * @param event contains bean to be scanned.
     * @param <T>   type of bean to be scanned.
     */
    public <T> void processBean(ProcessBean<T> event) {
        Class<?> beanClass = event.getBean().getBeanClass();

        if (beanClass.isAssignableFrom(OpenIdAuthenticationMechanismDefinitionConsumer.class)) {
            configurationConsumer.add((OpenIdAuthenticationMechanismDefinitionConsumer) event.getBean());
        }
        if (beanClass.isAssignableFrom(OpenIdDefaultProviderIdConsumer.class)) {
            defaultConfigurationConsumer.add((OpenIdDefaultProviderIdConsumer) event.getBean());
        }
        if (beanClass.isAssignableFrom(OidcIdentityStore.class)) {
            identityStore = (OidcIdentityStore) event.getBean();
        }
        if (beanClass.isAssignableFrom(OpenIdAuthenticationMechanismDefinitionMapper.class)) {
            openidConfigMapper = (OpenIdAuthenticationMechanismDefinitionMapper) event.getBean();
        }
        if (beanClass.isAssignableFrom(OpenIdAuthenticationMechanism.class)) {
            mechanism = (OpenIdAuthenticationMechanism) event.getBean();
        }

        if (beanClass.isAssignableFrom(OpenIdAuthenticationMechanismDefinitionRepository.class)) {
            if (openIdAuthenticationMechanismRepository == null) {
                openIdAuthenticationMechanismRepository = (OpenIdAuthenticationMechanismDefinitionRepository) event.getBean();
            } else {
                event.addDefinitionError(new Exception("Only one OpenIdAuthenticationMechanismDefinitionRepository is allowed"));
            }
        }
    }

    /**
     * After bean discovery phase for openid related beans provided from application implementation to detect what needs to be
     * created to allow application work properly.
     *
     * @param afterBeanDiscovery contains information about beans discovered during bean discovery phase.
     * @param decorator          decorator used to decorate beans.
     * @param beanManager        bean manager used to manage beans.
     */
    public void afterBeanDiscovery(AfterBeanDiscovery afterBeanDiscovery, BeanDecorator decorator, BeanManager beanManager) {
        if (isOidcEnabled()) {
            LOGGER.log(Level.INFO, "Activating {0} authentication mechanism from {1} class", new Object[]{OpenIdAuthenticationMechanismDefinition.class.getName(), OpenIdAuthenticationMechanismDefinitionRepository.class.getName()});

            if (openidConfigMapper == null && hasConfiguration()) {
                openidConfigMapper = new OpenIdAuthenticationMechanismDefinitionMapperImpl();
                afterBeanDiscovery.addBean(new CdiProducer<OpenIdAuthenticationMechanismDefinitionMapper>()
                        .scope(ApplicationScoped.class)
                        .types(OpenIdAuthenticationMechanismDefinitionMapper.class)
                        .addToId("OpenId Configuration Definition Mapper")
                        .create(e -> openidConfigMapper));
            }

            if (openIdAuthenticationMechanismRepository == null) {
                InMemoryOpenIdAuthenticationMechanismDefinitionRepository repo = getBeanReference(InMemoryOpenIdAuthenticationMechanismDefinitionRepository.class);
                configurationConsumer.add(repo);
                openIdAuthenticationMechanismRepository = repo;
                afterBeanDiscovery.addBean(new CdiProducer<OpenIdAuthenticationMechanismDefinitionRepository>()
                        .scope(ApplicationScoped.class)
                        .types(OpenIdAuthenticationMechanismDefinitionRepository.class)
                        .addToId(InMemoryOpenIdAuthenticationMechanismDefinitionRepository.class)
                        .create(e -> openIdAuthenticationMechanismRepository));
            }

            if (identityStore == null) {
                CdiProducer<IdentityStore> identityStoreBean = new CdiProducer<IdentityStore>()
                        .scope(ApplicationScoped.class)
                        .types(IdentityStore.class)
                        .addToId(OpenIdIdentityStore.class)
                        .create(e -> getBeanReference(OpenIdIdentityStore.class));
                afterBeanDiscovery.addBean(decorator.decorateBean(identityStoreBean, IdentityStore.class, beanManager));
            }

            if (mechanism == null) {
                CdiProducer<HttpAuthenticationMechanism> authenticationMechanismBean = new CdiProducer<HttpAuthenticationMechanism>()
                        .scope(ApplicationScoped.class)
                        .types(HttpAuthenticationMechanism.class)
                        .addToId(OpenIdAuthenticationMechanism.class)
                        .create(e -> getBeanReference(OpenIdAuthenticationMechanism.class));
                decorator.decorateBean(authenticationMechanismBean, HttpAuthenticationMechanism.class, beanManager);
            }

            defaultConfigurationConsumer.forEach(consumer -> consumer.accept(defaultOIdcProvider));
            configurationConsumer.forEach(consumer -> consumer.accept(openIdAuthenticationMechanismDefinitions));

        }
    }

    protected boolean isOidcEnabled() {
        return hasConfiguration() || (openIdAuthenticationMechanismRepository != null);
    }

    protected boolean hasConfiguration() {
        return (openIdAuthenticationMechanismDefinitions != null && !openIdAuthenticationMechanismDefinitions.isEmpty());
    }

    /**
     * Validates format of extra parameters from given definition.
     *
     * @param definition definition to validate extra parameters format of.
     */
    protected void validateOpenIdParametersFormat(OpenIdAuthenticationMechanismDefinition definition) {
        for (String extraParameter : definition.extraParameters()) {
            String[] parts = extraParameter.split("=");
            if (parts.length != 2) {
                throw new DefinitionException(
                        OpenIdAuthenticationMechanismDefinition.class.getSimpleName()
                                + ".extraParameters() value '" + extraParameter
                                + "' is not of the format key=value"
                );
            }
        }
    }

    /**
     * Returns provider id from given definition.
     *
     * @param definition    definition to get provider id from.
     * @param annotatedType annotated type of definition.
     * @param usedKeys      set of keys that are already used.
     * @param <T>           type of annotated type.
     * @return provider id from given definition.
     */
    protected <T> String getProviderIdFromDefinition(
            OpenIdAuthenticationMechanismDefinition definition, AnnotatedType<T> annotatedType, Set<String> usedKeys
    ) {
        String retValue = null;
        Class<?>[] qualifiers = definition.qualifiers();
        String className = annotatedType.getJavaClass().getName();
        Set<String> qualifierNames = new HashSet<>();
        if (qualifiers != null) {
            for (Class<?> clazz : qualifiers) {
                qualifierNames.add(clazz.getName());
            }
        }
        if (!usedKeys.contains(className)) {
            retValue = className;
        } else if (!qualifierNames.isEmpty()) {
            for (String qualifierName : qualifierNames) {
                if (!usedKeys.contains(qualifierName)) {
                    retValue = qualifierName;
                    break;
                }
            }
        }

        if (retValue == null) {
            retValue = increaseSuffixNumber(className, usedKeys);
        }
        return retValue;
    }

    /**
     * Increases suffix number of given text by one.
     *
     * @param text     text to increase suffix number of.
     * @param usedKeys set of keys that are already used.
     * @return text with increased suffix number.
     */
    protected String increaseSuffixNumber(String text, Set<String> usedKeys) {
        String retValue;
        if (text != null && !text.isBlank()) {
            Matcher matcher = lastIntPattern.matcher(text);
            int lastNumberInt;
            if (matcher.find()) {
                String someNumberStr = matcher.group(1);
                lastNumberInt = Integer.parseInt(someNumberStr);
                text = text.substring(0, text.length() - someNumberStr.length());
                lastNumberInt++;
            } else {
                lastNumberInt = 0;
            }
            do {
                retValue = text + "_" + lastNumberInt;
                lastNumberInt++;
            } while (usedKeys.contains(retValue));
        }
        return text;
    }

}
