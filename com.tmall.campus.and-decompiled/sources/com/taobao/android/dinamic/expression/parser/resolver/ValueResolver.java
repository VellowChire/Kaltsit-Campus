package com.taobao.android.dinamic.expression.parser.resolver;

/* JADX INFO: loaded from: classes6.dex */
interface ValueResolver {
    boolean canResolve(Object obj, Class<?> cls, String str);

    Object resolve(Object obj, Class<?> cls, String str);
}
