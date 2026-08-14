package com.taobao.android.weex;

/* JADX INFO: loaded from: classes6.dex */
public interface WeexCallback {
    void invoke(Object... objArr);

    void invokeAndKeepAlive(Object... objArr);

    void release();
}
