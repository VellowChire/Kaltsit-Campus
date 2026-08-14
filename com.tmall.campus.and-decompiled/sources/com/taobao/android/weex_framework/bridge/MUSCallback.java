package com.taobao.android.weex_framework.bridge;

/* JADX INFO: loaded from: classes6.dex */
public interface MUSCallback {
    void invoke(Object... objArr);

    void invokeAndKeepAlive(Object... objArr);

    void release();
}
