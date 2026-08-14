package com.xiaomi.push.service;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: renamed from: com.xiaomi.push.service.ca */
/* JADX INFO: loaded from: classes8.dex */
public class HandlerC24494ca extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ XMPushService f78077a;

    public HandlerC24494ca(XMPushService xMPushService) {
        this.f78077a = xMPushService;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (message != null) {
            try {
                int i = message.what;
                if (i == 17) {
                    Object obj = message.obj;
                    if (obj != null) {
                        this.f78077a.onStart((Intent) obj, 1);
                    }
                } else if (i == 18) {
                    Message messageObtain = Message.obtain((Handler) null, 0);
                    messageObtain.what = 18;
                    Bundle bundle = new Bundle();
                    bundle.putString("xmsf_region", this.f78077a.f77837a);
                    messageObtain.setData(bundle);
                    message.replyTo.send(messageObtain);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
