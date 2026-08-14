package com.vivo.push.sdk.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.vivo.push.sdk.C24061a;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.ContextDelegate;

/* JADX INFO: loaded from: classes8.dex */
public class CommandService extends Service {
    @Override // android.app.Service
    public void onCreate() {
        C24077o.m83643c("CommandService", getClass().getSimpleName() + " -- oncreate " + getPackageName());
        super.onCreate();
        C24061a.m83574a().m83570a(ContextDelegate.getContext(getApplicationContext()));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        C24077o.m83643c("CommandService", getClass().getSimpleName() + " -- onStartCommand " + getPackageName());
        if (intent == null) {
            stopSelf();
            return 2;
        }
        if (!mo83580a(intent.getAction())) {
            C24077o.m83632a("CommandService", getPackageName() + " receive invalid action " + intent.getAction());
            stopSelf();
            return 2;
        }
        try {
            C24061a.m83574a().m83578a(getClass().getName());
            C24061a.m83574a().m83577a(intent);
        } catch (Exception e) {
            C24077o.m83633a("CommandService", "onStartCommand -- error", e);
        }
        stopSelf();
        return 2;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo83580a(String str) {
        return "com.vivo.pushservice.action.RECEIVE".equals(str);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        C24077o.m83643c("CommandService", "onBind initSuc: ");
        return null;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }
}
