package com.linkpay.skuBll.service.impl;

import com.linkpay.skuBase.api.SkuApi;
import com.linkpay.skuBll.model.SkuProduct;
import com.linkpay.skuBll.model.SkuProductGetResponse;
import com.linkpay.skuBll.service.SkuProductService;
import java.util.stream.Collectors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class SkuProductServiceImpl implements SkuProductService {

    @Autowired
    private SkuApi skuProductApi;

    @Override
    public SkuProductGetResponse skuProductGet(SkuProduct cardProduct) {

        var cardProductCopy = new com.linkpay.skuBase.model.SkuProduct();

        BeanUtils.copyProperties(cardProduct, cardProductCopy);
        var getResponse = skuProductApi.skuGet(cardProductCopy);
        if (!HttpStatus.OK.equals(getResponse.getStatusCode())) {
            log.warn("fail to request skuBase.cardProductGet, response: [{}]", getResponse);
        }

        var resultBody = getResponse.getBody();
        var result = new SkuProductGetResponse();
        BeanUtils.copyProperties(resultBody, result);

        if (resultBody.getData() != null && resultBody.getData().size() > 0) {
            var dataList  = resultBody.getData().stream().map(
                e -> {
                    var data = new SkuProduct();
                    BeanUtils.copyProperties(e, data);
                    return data;
                }
            ).collect(Collectors.toList());

            result.setData(dataList);
        }

        return result;
    }
}
