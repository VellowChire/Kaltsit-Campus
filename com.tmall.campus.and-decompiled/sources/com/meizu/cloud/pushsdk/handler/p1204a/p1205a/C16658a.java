package com.meizu.cloud.pushsdk.handler.p1204a.p1205a;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSettingEx;
import com.meizu.cloud.pushsdk.p1182b.p1183a.C16565a;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16658a {

    /* JADX INFO: renamed from: a */
    public Context f62030a;

    /* JADX INFO: renamed from: b */
    public C16565a f62031b;

    /* JADX INFO: renamed from: c */
    public int f62032c;

    /* JADX INFO: renamed from: d */
    public Notification f62033d;

    public C16658a(Context context) {
        this.f62030a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m72976a() {
        if (this.f62032c <= 0 || this.f62033d == null) {
            return;
        }
        try {
            ((NotificationManager) this.f62030a.getSystemService(RemoteMessageConst.NOTIFICATION)).notify(this.f62032c, this.f62033d);
            DebugLogger.m72304d("AdNotification", "again show old ad notification, notifyId:" + this.f62032c);
        } catch (Exception e) {
            e.printStackTrace();
            DebugLogger.m72305e("AdNotification", "again show old ad notification error:" + e.getMessage());
        }
        m72981b();
    }

    /* JADX INFO: renamed from: a */
    public void m72977a(int i) {
        int i2;
        if (i <= 0 || (i2 = this.f62032c) <= 0 || i != i2) {
            return;
        }
        m72981b();
        DebugLogger.m72304d("AdNotification", "clean ad notification, notifyId:" + i);
    }

    /* JADX INFO: renamed from: a */
    public final void m72978a(int i, Notification notification) {
        this.f62032c = i;
        this.f62033d = notification;
    }

    /* JADX INFO: renamed from: a */
    public void m72979a(int i, Notification notification, int i2) {
        if (i <= 0 || notification == null) {
            return;
        }
        m72978a(i, notification);
        m72982b(i2);
        DebugLogger.m72304d("AdNotification", "save ad notification, notifyId:" + i);
    }

    /* JADX INFO: renamed from: a */
    public void m72980a(MessageV3 messageV3) {
        AdvanceSetting advanceSetting = messageV3.getAdvanceSetting();
        if (advanceSetting != null) {
            advanceSetting.getNotifyType().setSound(false);
            advanceSetting.getNotifyType().setLights(false);
            advanceSetting.getNotifyType().setVibrate(false);
        }
        AdvanceSettingEx advanceSettingEx = messageV3.getAdvanceSettingEx();
        if (advanceSettingEx != null) {
            advanceSettingEx.setSoundTitle(null);
            if (Build.VERSION.SDK_INT < 29 || advanceSetting == null || !advanceSetting.isHeadUpNotification()) {
                advanceSettingEx.setPriorityDisplay(0);
            } else {
                advanceSettingEx.setPriorityDisplay(1);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m72981b() {
        this.f62032c = 0;
        this.f62033d = null;
        C16565a c16565a = this.f62031b;
        try {
            if (c16565a != null) {
                try {
                    c16565a.m72389b();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } finally {
            this.f62031b = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m72982b(int i) {
        if (i <= 0) {
            return;
        }
        C16565a c16565a = this.f62031b;
        if (c16565a != null) {
            try {
                try {
                    c16565a.m72389b();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                this.f62031b = null;
            }
        }
        C16565a c16565a2 = new C16565a(this.f62030a, new Runnable() { // from class: com.meizu.cloud.pushsdk.handler.a.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                DebugLogger.m72304d("AdNotification", "ad priority valid time out");
                C16658a.this.m72976a();
            }
        }, i * 60000);
        this.f62031b = c16565a2;
        c16565a2.m72388a();
    }
}
