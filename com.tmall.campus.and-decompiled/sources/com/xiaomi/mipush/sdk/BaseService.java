package com.xiaomi.mipush.sdk;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseService extends Service {

    /* JADX INFO: renamed from: a */
    public HandlerC24107a f75901a;

    /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.BaseService$a */
    public static class HandlerC24107a extends Handler {

        /* JADX INFO: renamed from: a */
        public WeakReference<BaseService> f75902a;

        public HandlerC24107a(WeakReference<BaseService> weakReference) {
            this.f75902a = weakReference;
        }

        /* JADX INFO: renamed from: a */
        public void m83776a() {
            if (hasMessages(1001)) {
                removeMessages(1001);
            }
            sendEmptyMessageDelayed(1001, 1000L);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<BaseService> weakReference;
            BaseService baseService;
            if (message.what != 1001 || (weakReference = this.f75902a) == null || (baseService = weakReference.get()) == null) {
                return;
            }
            AbstractC24090b.m83717c("TimeoutHandler " + baseService.toString() + " kill self");
            if (!baseService.mo83775a()) {
                baseService.stopSelf();
            } else {
                AbstractC24090b.m83717c("TimeoutHandler has job");
                sendEmptyMessageDelayed(1001, 1000L);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo83775a();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        if (this.f75901a == null) {
            this.f75901a = new HandlerC24107a(new WeakReference(this));
        }
        this.f75901a.m83776a();
    }
}
