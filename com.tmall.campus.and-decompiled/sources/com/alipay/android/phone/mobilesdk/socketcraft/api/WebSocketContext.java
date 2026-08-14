package com.alipay.android.phone.mobilesdk.socketcraft.api;

/* JADX INFO: loaded from: classes2.dex */
public interface WebSocketContext {
    public static final String RESERVED_PREFIX = "ws.";

    void clear();

    Object getAttribute(String str);

    Object removeAttribute(String str);

    void setAttribute(String str, Object obj);
}
