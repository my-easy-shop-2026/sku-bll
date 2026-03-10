package com.linkpay.skuBll.controller;

import com.linkpay.skuBll.api.ProductDescriptionGetApiDelegate;
import com.linkpay.skuBll.model.ProductDescription;
import com.linkpay.skuBll.model.ProductDescriptionGetResponse;
import com.linkpay.skuBll.service.ProductDescriptionService;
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
public class ProductDescriptionApiControllerImpl implements ProductDescriptionGetApiDelegate {

    @Autowired
    ProductDescriptionService productDescriptionService;

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    private NativeWebRequest nativeWebRequest;

    @Override
    public Optional<NativeWebRequest> getRequest() {
        return Optional.of(nativeWebRequest);
    }

    @Override
    public ResponseEntity<ProductDescriptionGetResponse> productDescriptionGet(
        ProductDescription productDescription) {
        return new ResponseEntity<>(productDescriptionService.productDescriptionGet(productDescription), HttpStatus.OK);
    }
}