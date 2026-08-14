package com.tmall.campus.apicenter;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes7.dex */
public interface Converter<F, T> {

    public static abstract class Factory {
        public Converter<MtopResponse, ?> responseBodyConverter(Type type, Annotation[] annotationArr, APICenter aPICenter) {
            return null;
        }
    }

    T convert(F f) throws ResponseException;
}
