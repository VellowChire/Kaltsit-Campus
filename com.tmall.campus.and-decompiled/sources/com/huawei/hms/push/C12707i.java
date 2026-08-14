package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.push.utils.PluginUtil;
import com.huawei.hms.support.log.HMSLog;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.huawei.hms.push.i */
/* JADX INFO: compiled from: SelfShow.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12707i {
    /* JADX INFO: renamed from: a */
    public static void m57189a(Context context, Intent intent) {
        try {
            if (context == null || intent == null) {
                HMSLog.m57334d("PushSelfShowLog", "enter SelfShowReceiver receiver, context or intent is null");
                return;
            }
            String action = intent.getAction();
            if ("com.huawei.intent.action.PUSH".equals(action) || "com.huawei.push.msg.NOTIFY_MSG".equals(action) || "com.huawei.intent.action.PUSH_DELAY_NOTIFY".equals(action)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra("selfshow_info");
                byte[] byteArrayExtra2 = intent.getByteArrayExtra("selfshow_token");
                if (byteArrayExtra != null && byteArrayExtra2 != null && byteArrayExtra.length != 0 && byteArrayExtra2.length != 0) {
                    m57192a(context, intent, byteArrayExtra, byteArrayExtra2);
                    return;
                }
                HMSLog.m57339i("PushSelfShowLog", "self show info or token is null.");
            }
        } catch (RuntimeException e) {
            HMSLog.m57338e("PushSelfShowLog", "onReceive RuntimeException.", e);
        } catch (Exception unused) {
            HMSLog.m57334d("PushSelfShowLog", "onReceive Exception.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57192a(Context context, Intent intent, byte[] bArr, byte[] bArr2) {
        String stringExtra = intent.getStringExtra("selfshow_event_id");
        int intExtra = intent.getIntExtra("selfshow_notify_id", 0);
        HMSLog.m57339i("PushSelfShowLog", "get notifyId:" + intExtra);
        C12709k c12709k = new C12709k(bArr, bArr2);
        if (!c12709k.m57238z()) {
            HMSLog.m57334d("PushSelfShowLog", "parseMessage failed");
            return;
        }
        HMSLog.m57339i("PushSelfShowLog", "onReceive the msg id = " + c12709k.m57228p() + ",and cmd is " + c12709k.m57218i() + ",and the eventId is " + stringExtra);
        if (stringExtra == null) {
            m57190a(context, intent, c12709k);
        } else {
            m57191a(context, intent, stringExtra, c12709k, intExtra);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57190a(Context context, Intent intent, C12709k c12709k) {
        HMSLog.m57339i("PushSelfShowLog", "receive a selfshow message, the cmd type is " + c12709k.m57218i());
        if (C12708j.m57193b(c12709k.m57218i())) {
            long jM57264a = C12715q.m57264a(c12709k.m57206c());
            if (jM57264a == 0) {
                new C12714p(context, c12709k).start();
                return;
            }
            HMSLog.m57334d("PushSelfShowLog", "waiting...");
            intent.setPackage(context.getPackageName());
            C12715q.m57269a(context, intent, jM57264a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57191a(Context context, Intent intent, String str, C12709k c12709k, int i) {
        HMSLog.m57334d("PushSelfShowLog", "receive a selfshow user handle message eventId = " + str);
        if (!BiddingConst.ADN_ID.OTHER.equals(str)) {
            C12715q.m57268a(context, intent);
        } else {
            C12715q.m57267a(context, i);
        }
        if ("1".equals(str)) {
            new C12708j(context, c12709k).m57197c();
            PluginUtil.onNotificationClicked(context, c12709k.m57228p(), c12709k.m57204b());
        } else if ("2".equals(str)) {
            C12703e.m57184a(context, c12709k.m57228p(), c12709k.m57204b(), "2");
        } else {
            HMSLog.m57334d("PushSelfShowLog", "other event");
        }
    }
}
