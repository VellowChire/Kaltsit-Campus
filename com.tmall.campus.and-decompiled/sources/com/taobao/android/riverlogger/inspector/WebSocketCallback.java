package com.taobao.android.riverlogger.inspector;

/* JADX INFO: loaded from: classes6.dex */
interface WebSocketCallback {
    void onSocketClose(int i, String str);

    void onSocketError(String str);

    void onSocketMessage(String str);

    void onSocketOpen();
}
