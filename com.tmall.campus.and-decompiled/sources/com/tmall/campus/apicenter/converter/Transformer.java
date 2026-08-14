package com.tmall.campus.apicenter.converter;

import com.tmall.campus.apicenter.ResponseException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes7.dex */
public interface Transformer<R, T> {
    R transform(Type type, T t) throws ResponseException;
}
