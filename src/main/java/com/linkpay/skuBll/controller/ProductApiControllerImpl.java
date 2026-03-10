package com.linkpay.skuBll.controller;

import com.linkpay.skuBll.api.ProductApiDelegate;
import com.linkpay.skuBll.api.ProductGetApiDelegate;
import com.linkpay.skuBll.model.ProductDisplayRequest;
import com.linkpay.skuBll.model.ProductDisplayResponse;
import com.linkpay.skuBll.model.ProductGetRequest;
import com.linkpay.skuBll.model.ProductGetResponse;
import com.linkpay.skuBll.service.ProductService;
import com.linkpay.commonModule.exception.NoPermissionException;
import com.linkpay.commonModule.exception.NoWebRequestException;
import com.linkpay.commonModule.jwt.JwtTokenHeaderKey;
import com.linkpay.commonModule.jwt.JwtUtil;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.NativeWebRequest;


@Component
@Slf4j
public class ProductApiControllerImpl implements ProductApiDelegate, ProductGetApiDelegate {

    @Autowired
    ProductService productService;

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    private NativeWebRequest nativeWebRequest;

    @Override
    public Optional<NativeWebRequest> getRequest() {
        return Optional.of(nativeWebRequest);
    }

    @Override
    public ResponseEntity<ProductDisplayResponse> productDisplay(
        ProductDisplayRequest productDisplayRequest) {

        var request = getRequest();
        var authorizationHeader = request
            .orElseThrow(() -> new NoWebRequestException())
            .getHeader(JwtTokenHeaderKey.AUTHORIZATION);;
        var accessToken = (String)null;

        if(authorizationHeader != null && authorizationHeader.startsWith(JwtTokenHeaderKey.BEARER_PREFIX)){
            accessToken = authorizationHeader.substring(7);
        } else {
            log.info("no permission. authorization: {}", authorizationHeader);
            throw new NoPermissionException();
        }

        var validateResult = jwtUtil.validateAccessToken(accessToken);
        if (!validateResult.getSuccess()) {
            log.info("jwt validate failed: {}", validateResult);
            throw new NoPermissionException();
        }

        if (validateResult.getData() == null) {
            log.error("jwt validate result no data: {}", validateResult);
            throw new NoPermissionException();
        }

        var claims = validateResult.getData();

        var jwt = jwtUtil.jwt().importClaims(claims);
        var userId = jwt.getSubject().orElseThrow(() -> {
            log.error("jwt does not have subject, {}", jwt);
            return new NoPermissionException();
        });

        productDisplayRequest.setUserId(Long.parseLong(userId));

        return new ResponseEntity<>(productService.productDisplay(productDisplayRequest), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<ProductGetResponse> productGet(ProductGetRequest productGetRequest) {

        var request = getRequest();
        var authorizationHeader = request
            .orElseThrow(() -> new NoWebRequestException())
            .getHeader(JwtTokenHeaderKey.AUTHORIZATION);;
        var accessToken = (String)null;

        if(authorizationHeader != null && authorizationHeader.startsWith(JwtTokenHeaderKey.BEARER_PREFIX)){
            accessToken = authorizationHeader.substring(7);
        } else {
            log.info("no permission. authorization: {}", authorizationHeader);
            throw new NoPermissionException();
        }

        var validateResult = jwtUtil.validateAccessToken(accessToken);
        if (!validateResult.getSuccess()) {
            log.info("jwt validate failed: {}", validateResult);
            throw new NoPermissionException();
        }

        if (validateResult.getData() == null) {
            log.error("jwt validate result no data: {}", validateResult);
            throw new NoPermissionException();
        }

        var claims = validateResult.getData();

        var jwt = jwtUtil.jwt().importClaims(claims);
        var userId = jwt.getSubject().orElseThrow(() -> {
            log.error("jwt does not have subject, {}", jwt);
            return new NoPermissionException();
        });

        productGetRequest.setUserId(Long.parseLong(userId));


        return new ResponseEntity<>(productService.productGet(productGetRequest), HttpStatus.OK);
    }
}