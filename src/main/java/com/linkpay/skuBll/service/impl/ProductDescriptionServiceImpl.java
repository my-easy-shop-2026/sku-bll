package com.linkpay.skuBll.service.impl;

import com.linkpay.skuBase.api.ProductApi;
import com.linkpay.skuBase.api.ProductDescriptionApi;
import com.linkpay.skuBll.model.SkuProduct;
import com.linkpay.skuBll.model.SkuProductGetResponse;
import com.linkpay.skuBll.model.ProductDescription;
import com.linkpay.skuBll.model.ProductDescriptionGetResponse;
import com.linkpay.skuBll.model.ProductDisplayRequest;
import com.linkpay.skuBll.model.ProductDisplayResponse;
import com.linkpay.skuBll.service.ProductDescriptionService;

import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductDescriptionServiceImpl implements ProductDescriptionService {

  @Autowired
  private ProductDescriptionApi productDescriptionApi;

  @Override
  public ProductDescriptionGetResponse productDescriptionGet(
      ProductDescription productDescription) {

    var productDescriptionCopy = new com.linkpay.skuBase.model.ProductDescription();

    BeanUtils.copyProperties(productDescription, productDescriptionCopy);
    var productDescriptionGetResponse = productDescriptionApi.productDescriptionGet(productDescriptionCopy);
    if (!HttpStatus.OK.equals(productDescriptionGetResponse.getStatusCode())) {
      log.warn("fail to request skuBase.productDescriptionGet, response: [{}]", productDescriptionGetResponse);
    }

    var resultBody = productDescriptionGetResponse.getBody();
    var result = new ProductDescriptionGetResponse();
    BeanUtils.copyProperties(resultBody, result);

    if (resultBody.getData() != null && resultBody.getData().size() > 0) {
      var dataList  = resultBody.getData().stream().map(
          e -> {
            var data = new ProductDescription();
            BeanUtils.copyProperties(e, data);
            return data;
          }
      ).collect(Collectors.toList());

      result.setData(dataList);
    }

    return result;
  }
}
