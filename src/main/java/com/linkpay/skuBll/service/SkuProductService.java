package com.linkpay.skuBll.service;


import com.linkpay.skuBll.model.SkuProduct;
import com.linkpay.skuBll.model.SkuProductGetResponse;

public interface SkuProductService {
  SkuProductGetResponse skuProductGet(SkuProduct skuProduct);
}
