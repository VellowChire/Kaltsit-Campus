package com.baidu.oauth.sdkbqt.auth;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.j */
/* JADX INFO: loaded from: classes2.dex */
public class HandlerC5847j extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5846i f21985a;

    public HandlerC5847j(C5846i c5846i) {
        this.f21985a = c5846i;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            this.f21985a.m18816h();
        }
    }
}
