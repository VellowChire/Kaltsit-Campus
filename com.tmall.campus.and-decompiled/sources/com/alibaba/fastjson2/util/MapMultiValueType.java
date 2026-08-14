package com.alibaba.fastjson2.util;

import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class MapMultiValueType<T extends Map> implements Type {
    public final Class<T> mapType;
    public final Map<String, Type> valueTypes;

    public Type getType(String str) {
        return this.valueTypes.get(str);
    }
}
