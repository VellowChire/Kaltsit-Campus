package com.tmall.campus.apicenter.converter;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.tmall.campus.apicenter.Converter;
import com.tmall.campus.apicenter.ResponseException;
import java.lang.reflect.Type;
import java.util.List;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes7.dex */
public final class FastJsonResponseBodyConverter<T> implements Converter<MtopResponse, T> {
    public final List<Transformer<T, JSONObject>> transformers;
    public final Type type;

    public FastJsonResponseBodyConverter(Type type, List<Transformer<T, JSONObject>> list) {
        this.type = type;
        this.transformers = list;
    }

    @Override // com.tmall.campus.apicenter.Converter
    public T convert(MtopResponse mtopResponse) throws ResponseException {
        T tTransform;
        try {
            org.json.JSONObject dataJsonObject = mtopResponse.getDataJsonObject();
            if (dataJsonObject == null) {
                throw new ResponseException(mtopResponse, new IllegalArgumentException("json data is null"));
            }
            List<Transformer<T, JSONObject>> list = this.transformers;
            if (list != null && !list.isEmpty()) {
                JSONObject object = JSON.parseObject(dataJsonObject.toString());
                for (Transformer<T, JSONObject> transformer : this.transformers) {
                    if (transformer != null && (tTransform = transformer.transform(this.type, object)) != null) {
                        return tTransform;
                    }
                }
            }
            throw new ResponseException(mtopResponse, new IllegalArgumentException("can not transform " + this.type));
        } catch (Throwable th) {
            if (th instanceof ResponseException) {
                ResponseException responseException = th;
                if (responseException.response() == null) {
                    responseException.setResponse(mtopResponse);
                }
                throw th;
            }
            throw new ResponseException(mtopResponse, th);
        }
    }
}
