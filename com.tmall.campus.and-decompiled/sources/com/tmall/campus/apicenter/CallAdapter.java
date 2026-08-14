package com.tmall.campus.apicenter;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes7.dex */
public interface CallAdapter<R, T> {
    /* JADX INFO: renamed from: adapt */
    T adapt2(APICall<R> aPICall);

    Type responseType();

    public static abstract class Factory {
        public abstract CallAdapter<?, ?> get(Type type, Annotation[] annotationArr, APICenter aPICenter);

        public static Class<?> getRawType(Type type) {
            return Utils.getRawType(type);
        }
    }
}
