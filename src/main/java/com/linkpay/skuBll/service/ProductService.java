package com.linkpay.skuBll.service;


import com.linkpay.skuBll.model.ProductDisplayRequest;
import com.linkpay.skuBll.model.ProductDisplayResponse;
import com.linkpay.skuBll.model.ProductGetRequest;
import com.linkpay.skuBll.model.ProductGetResponse;

public interface ProductService {
  ProductDisplayResponse productDisplay(
      ProductDisplayRequest productDisplayRequest);

  ProductGetResponse productGet(ProductGetRequest productGetRequest);
}
