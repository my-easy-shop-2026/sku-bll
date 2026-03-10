package com.linkpay.skuBll.controller;

import com.linkpay.skuBll.api.SkuProductGetApiDelegate;
import com.linkpay.skuBll.model.SkuProduct;
import com.linkpay.skuBll.model.SkuProductGetResponse;
import com.linkpay.commonModule.jwt.JwtUtil;
import java.util.Optional;

import com.linkpay.skuBll.service.SkuProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.NativeWebRequest;


@Component
@Slf4j
public class SkuProductApiControllerImpl implements SkuProductGetApiDelegate {

    @Autowired
    SkuProductService skuProductService;

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    private NativeWebRequest nativeWebRequest;

    @Override
    public Optional<NativeWebRequest> getRequest() {
        return Optional.of(nativeWebRequest);
    }

    @Override
    public ResponseEntity<SkuProductGetResponse> skuGet(SkuProduct skuProduct) {
        return new ResponseEntity<>(skuProductService.skuProductGet(skuProduct), HttpStatus.OK);
    }
}