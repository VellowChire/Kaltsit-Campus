package com.hihonor.push.sdk;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.common.p119f.C4576a;
import com.hihonor.push.sdk.common.data.DownMsgType;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HonorMessageService extends Service {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f52636c = 0;

    /* JADX INFO: renamed from: a */
    public final HandlerC12371a f52637a;

    /* JADX INFO: renamed from: b */
    public final Messenger f52638b;

    /* JADX INFO: renamed from: com.hihonor.push.sdk.HonorMessageService$a */
    public class HandlerC12371a extends Handler {
        public HandlerC12371a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Log.i("HonorMessageService", "handle message for broadcast.");
            Bundle data = message.getData();
            if (data != null) {
                Intent intent = new Intent();
                intent.putExtras(data);
                HonorMessageService honorMessageService = HonorMessageService.this;
                int i = HonorMessageService.f52636c;
                honorMessageService.m56017a(intent);
            }
        }
    }

    public HonorMessageService() {
        HandlerC12371a handlerC12371a = new HandlerC12371a(Looper.getMainLooper());
        this.f52637a = handlerC12371a;
        this.f52638b = new Messenger(handlerC12371a);
    }

    /* JADX INFO: renamed from: a */
    public final void m56017a(Intent intent) {
        try {
            if (TextUtils.equals(intent.getStringExtra(C4576a.a.f11990b), DownMsgType.RECEIVE_TOKEN)) {
                String stringExtra = intent.getStringExtra("push_token");
                Context contextM56063a = C12404l.f52696e.m56063a();
                C12383d c12383d = C12383d.f52657b;
                if (!TextUtils.equals(stringExtra, c12383d.m56051b(contextM56063a))) {
                    c12383d.m56050a(contextM56063a, stringExtra);
                }
                Log.i("HonorMessageService", "onNewToken");
                onNewToken(stringExtra);
            } else {
                Log.i("HonorMessageService", "parse remote data start.");
                C12375a1 c12375a1M56027a = C12376b.m56027a(new CallableC12415q0(intent));
                C12373a c12373a = new C12373a(this);
                c12375a1M56027a.getClass();
                c12375a1M56027a.m56020a(new C12421t0(C12411o0.f52709c.f52710a, c12373a));
            }
            Log.i("HonorMessageService", "dispatch message end.");
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f52638b.getBinder();
    }

    public void onMessageReceived(HonorPushDataMsg honorPushDataMsg) {
    }

    public void onNewToken(String str) {
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        Log.i("HonorMessageService", "handle message for service.");
        m56017a(intent);
        return 2;
    }
}
