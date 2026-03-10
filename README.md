# sku-bll


## quick start

1. clone
   ```
   git clone --recurse-submodules <url>
   mvn clean generate-sources
   ```

2. run

    - maven
    ```
    mvn spring-boot:run -Dspring-boot.run.arguments="--spring.config.additional-location=src/main/resources/application-local.yml --spring.profiles.active=local"
    ```
    - java
    ```
    mvn package -Dmaven.test.skip=true
    java -XX:+UseG1GC -jar -Dspring.config.additional-location=src/main/resources/application-local.yml -Dspring.profiles.active=local target/order-base-0.0.1-SNAPSHOT.jar
    ```
    - intellij
      `edit configuration` -> `environment variables` set as
   ```
   spring.profiles.active=local;spring.config.additional-location=src/main/resources/application-local.yml
   ```





## other

```
git submodule add https://gitlab.ops-link.com/backend/linkpay-openapi.git src/main/resources/linkpay-openapi
```

## nacos
```
josh_sinrui@joshdeMacBook-Pro seata % curl -X GET 'http://127.0.0.1:8848/nacos/v1/ns/instance/list?serviceName=linkpay-agency-base&groupName=SERVICE_GROUP'
{"name":"SERVICE_GROUP@@linkpay-agency-base","groupName":"SERVICE_GROUP","clusters":"","cacheMillis":10000,"hosts":[{"instanceId":"192.168.21.2#8086#DEFAULT#SERVICE_GROUP@@linkpay-agency-base","ip":"192.168.21.2","port":8086,"weight":1.0,"healthy":true,"enabled":true,"ephemeral":true,"clusterName":"DEFAULT","serviceName":"SERVICE_GROUP@@linkpay-agency-base","metadata":{"preserved.register.source":"SPRING_CLOUD"},"instanceHeartBeatInterval":5000,"instanceHeartBeatTimeOut":15000,"ipDeleteTimeout":30000}],"lastRefTime":1706604702343,"checksum":"","allIPs":false,"reachProtectionThreshold":false,"valid":true}%    
```