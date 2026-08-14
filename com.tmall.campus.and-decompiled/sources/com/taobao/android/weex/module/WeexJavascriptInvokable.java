package com.taobao.android.weex.module;

import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface WeexJavascriptInvokable<T> {
    WeexInvokable<T> getMethodInvoker(String str);

    JSONArray getMethods();
}
