package com.linkpay.skuBll.common.config;

import com.alibaba.cloud.nacos.discovery.NacosDiscoveryClient;
import com.linkpay.skuBase.api.ProductApi;
import com.linkpay.skuBase.api.ProductDescriptionApi;
import javax.annotation.Resource;

import com.linkpay.skuBase.api.SkuApi;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;


@Configuration
@Slf4j
public class SkuWebConfig {

    @Autowired
    public WebClient.Builder webClientBuilder;

    @Resource
    private NacosDiscoveryClient nacosDiscoveryClient;

    @SneakyThrows
    @Bean
    SkuApi skuProductApi() {
        var instance = nacosDiscoveryClient.getInstances("sku-base");

        var count = 0;
        while (instance.size() == 0 && count < 120) {
            log.info("wait for service sku-base ready...");
            Thread.sleep(1000);
            instance = nacosDiscoveryClient.getInstances("sku-base");
        }

        if (instance.size() == 0) {
            log.error("fail to start service due to sku-base not ready");
            return null;
        }

        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory.builder(
                    WebClientAdapter.forClient(webClientBuilder.baseUrl(
                        "http://" + instance.get(0).getHost() + ":" + instance.get(0).getPort()).build()))
                .build();
        return httpServiceProxyFactory.createClient(SkuApi.class);
    }

    @SneakyThrows
    @Bean
    ProductApi productApi() {
        var instance = nacosDiscoveryClient.getInstances("sku-base");

        var count = 0;
        while (instance.size() == 0 && count < 120) {
            log.info("wait for service sku-base ready...");
            Thread.sleep(1000);
            instance = nacosDiscoveryClient.getInstances("sku-base");
        }

        if (instance.size() == 0) {
            log.error("fail to start service due to card-base not ready");
            return null;
        }

        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory.builder(
                    WebClientAdapter.forClient(webClientBuilder.baseUrl(
                        "http://" + instance.get(0).getHost() + ":" + instance.get(0).getPort()).build()))
                .build();
        return httpServiceProxyFactory.createClient(ProductApi.class);
    }

    @SneakyThrows
    @Bean
    ProductDescriptionApi productDescriptionApi() {
        var instance = nacosDiscoveryClient.getInstances("sku-base");

        var count = 0;
        while (instance.size() == 0 && count < 120) {
            log.info("wait for service sku-base ready...");
            Thread.sleep(1000);
            instance = nacosDiscoveryClient.getInstances("sku-base");
        }

        if (instance.size() == 0) {
            log.error("fail to start service due to card-base not ready");
            return null;
        }

        HttpServiceProxyFactory httpServiceProxyFactory =
            HttpServiceProxyFactory.builder(
                    WebClientAdapter.forClient(webClientBuilder.baseUrl(
                        "http://" + instance.get(0).getHost() + ":" + instance.get(0).getPort()).build()))
                .build();
        return httpServiceProxyFactory.createClient(ProductDescriptionApi.class);
    }
}