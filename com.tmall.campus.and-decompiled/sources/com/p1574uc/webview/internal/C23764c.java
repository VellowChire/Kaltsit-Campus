package com.p1574uc.webview.internal;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.uc.webview.internal.c */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23764c extends BroadcastReceiver {

    /* JADX INFO: renamed from: c */
    private static Method f74312c;

    /* JADX INFO: renamed from: a */
    Context f74313a;

    /* JADX INFO: renamed from: b */
    a f74314b;

    /* JADX INFO: renamed from: com.uc.webview.internal.c$a */
    /* JADX INFO: compiled from: U4Source */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo81790a();

        /* JADX INFO: renamed from: b */
        void mo81791b();

        /* JADX INFO: renamed from: c */
        void mo81792c();
    }

    public C23764c(Context context) {
        this.f74313a = context.getApplicationContext();
        try {
            f74312c = PowerManager.class.getMethod("isScreenOn", new Class[0]);
        } catch (Exception unused) {
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
            this.f74314b.mo81790a();
        } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            this.f74314b.mo81791b();
        } else if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
            this.f74314b.mo81792c();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81789a(PowerManager powerManager) {
        try {
            return ((Boolean) f74312c.invoke(powerManager, new Object[0])).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m81788a(Context context) {
        return ((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
    }
}
