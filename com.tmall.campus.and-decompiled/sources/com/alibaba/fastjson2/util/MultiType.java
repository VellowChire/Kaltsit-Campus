package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSON;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiType implements Type {
    public final Type[] types;

    public int size() {
        return this.types.length;
    }

    public Type getType(int i) {
        return this.types[i];
    }

    public String toString() {
        return JSON.toJSONString(this.types);
    }
}
