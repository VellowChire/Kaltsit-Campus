package com.taobao.android.weex_framework.bridge;

/* JADX INFO: loaded from: classes6.dex */
public interface JavascriptInvokable<T> {
    String getAsyncMethods();

    MUSInvokable<T> getMethodInvoker(String str);

    String getMethods();

    String getSyncMethods();
}
