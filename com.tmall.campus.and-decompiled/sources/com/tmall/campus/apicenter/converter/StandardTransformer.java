package com.tmall.campus.apicenter.converter;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.tmall.campus.apicenter.ResponseException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes7.dex */
public class StandardTransformer<T> implements Transformer<T, JSONObject> {
    @Override // com.tmall.campus.apicenter.converter.Transformer
    public T transform(Type type, JSONObject jSONObject) throws ResponseException {
        try {
            return (T) JSON.parseObject(jSONObject.toJSONString(), type, new Feature[0]);
        } catch (Exception e) {
            throw new ResponseException("RES_DATA_TRANSFORM_ERROR", e.getMessage());
        }
    }
}
