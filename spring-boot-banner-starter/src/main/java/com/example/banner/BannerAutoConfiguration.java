package com.example.banner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(BannerProperties.class)
@ConditionalOnProperty(prefix = "banner.custom", name = "enabled", havingValue = "true", matchIfMissing = true)
public class BannerAutoConfiguration {

    private static final Logger logger = LoggerFactory.getLogger(BannerAutoConfiguration.class);

    private final BannerProperties bannerProperties;

    public BannerAutoConfiguration(BannerProperties bannerProperties) {
        this.bannerProperties = bannerProperties;
    }

    @Bean
    @ConditionalOnMissingBean
    public String bannerMessageBean() {
        String message = bannerProperties.getMessage();
        logger.info("Custom Banner Bean is being created.");
        logger.info("Banner Message from properties: [{}]", message != null ? message : "null");
        return message;
    }
}
