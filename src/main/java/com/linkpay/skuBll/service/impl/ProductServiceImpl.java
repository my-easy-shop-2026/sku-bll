package com.linkpay.skuBll.service.impl;

import com.linkpay.skuBase.api.ProductApi;
import com.linkpay.skuBll.model.ProductDisplayRequest;
import com.linkpay.skuBll.model.ProductDisplayResponse;
import com.linkpay.skuBll.model.ProductGetRequest;
import com.linkpay.skuBll.model.ProductGetResponse;
import com.linkpay.skuBll.service.ProductService;
import com.linkpay.commonModule.constant.ResponseCode;
import com.linkpay.commonModule.result.ResultUtil;
import com.linkpay.commonModule.util.copyUtil.CopyUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

  @Autowired
  private ProductApi productApi;

  @Autowired
  private CopyUtil copyUtil;

  @Override
  public ProductDisplayResponse productDisplay(ProductDisplayRequest productDisplayRequest) {

    var productDisplayRequestCopy = new com.linkpay.skuBase.model.ProductDisplayRequest();

    BeanUtils.copyProperties(productDisplayRequest, productDisplayRequestCopy);

    var productDisplayResponse = (ResponseEntity<com.linkpay.skuBase.model.ProductDisplayResponse>)null;
    try {
      productDisplayResponse = productApi.productDisplay(productDisplayRequestCopy);
    } catch(Exception e) {
      log.warn("fail to request skuBase.productDisplay, error: [{}]", e.getMessage(), e);
      return ResultUtil.error(
          new ProductDisplayResponse(),
          ResponseCode.INTERNAL_REQUEST_ERROR
      );
    }

    if (!HttpStatus.OK.equals(productDisplayResponse.getStatusCode())
        || productDisplayResponse.getBody() == null
        || !productDisplayResponse.getBody().getSuccess()) {
      log.warn("fail to request skuBase.productDisplay, response: [{}]", productDisplayResponse);
      return ResultUtil.error(
          new ProductDisplayResponse(),
          ResponseCode.INTERNAL_REQUEST_ERROR
      );
    }

    var resultBody = productDisplayResponse.getBody();
    var result = copyUtil.copy(resultBody, ProductDisplayResponse.class);

    return result;
  }

  @Override
  public ProductGetResponse productGet(ProductGetRequest productGetRequest) {

    var productGetRequestCopy = new com.linkpay.skuBase.model.ProductGetRequest();
    BeanUtils.copyProperties(productGetRequest, productGetRequestCopy);

    var productGetResponse = (ResponseEntity<com.linkpay.skuBase.model.ProductGetResponse>)null;
    try {
      productGetResponse = productApi.productGet(productGetRequestCopy);
    } catch(Exception e) {
      log.warn("fail to request skuBase.productGet, error: [{}]", e.getMessage(), e);
      return ResultUtil.error(
          new ProductGetResponse(),
          ResponseCode.INTERNAL_REQUEST_ERROR
      );
    }

    if (!HttpStatus.OK.equals(productGetResponse.getStatusCode())
        || productGetResponse.getBody() == null
        || !productGetResponse.getBody().getSuccess()) {
      log.warn("fail to request skuBase.productGet, response: [{}]", productGetResponse);
      return ResultUtil.error(
          new ProductGetResponse(),
          ResponseCode.INTERNAL_REQUEST_ERROR
      );
    }

    var resultBody = productGetResponse.getBody();
    var result = copyUtil.copy(resultBody, ProductGetResponse.class);

    return result;
  }
}
