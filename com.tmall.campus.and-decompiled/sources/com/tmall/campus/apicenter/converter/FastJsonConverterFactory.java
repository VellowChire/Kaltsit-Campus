package com.tmall.campus.apicenter.converter;

import com.alibaba.fastjson.JSONObject;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.Converter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes7.dex */
public class FastJsonConverterFactory extends Converter.Factory {
    public List<Transformer<Object, JSONObject>> transformers;

    public static FastJsonConverterFactory create(List<Transformer<Object, JSONObject>> list) {
        FastJsonConverterFactory fastJsonConverterFactory = new FastJsonConverterFactory();
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(new StandardTransformer());
        fastJsonConverterFactory.transformers = Collections.unmodifiableList(list);
        return fastJsonConverterFactory;
    }

    @Override // com.tmall.campus.apicenter.Converter.Factory
    public Converter<MtopResponse, ?> responseBodyConverter(Type type, Annotation[] annotationArr, APICenter aPICenter) {
        return new FastJsonResponseBodyConverter(type, this.transformers);
    }
}
