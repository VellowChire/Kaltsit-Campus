package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.clientreport.data.C24091a;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.manager.ClientReportClient;

/* JADX INFO: renamed from: com.xiaomi.push.el */
/* JADX INFO: loaded from: classes8.dex */
public class C24278el {

    /* JADX INFO: renamed from: a */
    public static volatile C24278el f76487a;

    /* JADX INFO: renamed from: a */
    public Context f76488a;

    public C24278el(Context context) {
        this.f76488a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C24278el m84713a(Context context) {
        if (f76487a == null) {
            synchronized (C24278el.class) {
                try {
                    if (f76487a == null) {
                        f76487a = new C24278el(context);
                    }
                } finally {
                }
            }
        }
        return f76487a;
    }

    /* JADX INFO: renamed from: a */
    public final void m84714a(C24091a c24091a) {
        if (c24091a instanceof PerfClientReport) {
            ClientReportClient.reportPerf(this.f76488a, (PerfClientReport) c24091a);
        } else if (c24091a instanceof EventClientReport) {
            ClientReportClient.reportEvent(this.f76488a, (EventClientReport) c24091a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84715a(String str, int i, long j, long j2) {
        if (i < 0 || j2 < 0 || j <= 0) {
            return;
        }
        PerfClientReport perfClientReportM84703a = C24277ek.m84703a(this.f76488a, i, j, j2);
        perfClientReportM84703a.setAppPackageName(str);
        perfClientReportM84703a.setSdkVersion("3_8_6");
        m84714a(perfClientReportM84703a);
    }

    /* JADX INFO: renamed from: a */
    public void m84716a(String str, Intent intent, int i, String str2) {
        if (intent == null) {
            return;
        }
        m84718a(str, C24277ek.m84706a(intent.getIntExtra("eventMessageType", -1)), intent.getStringExtra("messageId"), i, System.currentTimeMillis(), str2);
    }

    /* JADX INFO: renamed from: a */
    public void m84717a(String str, Intent intent, String str2) {
        if (intent == null) {
            return;
        }
        m84718a(str, C24277ek.m84706a(intent.getIntExtra("eventMessageType", -1)), intent.getStringExtra("messageId"), 5001, System.currentTimeMillis(), str2);
    }

    /* JADX INFO: renamed from: a */
    public void m84718a(String str, String str2, String str3, int i, long j, String str4) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        EventClientReport eventClientReportM84700a = C24277ek.m84700a(this.f76488a, str2, str3, i, j, str4);
        eventClientReportM84700a.setAppPackageName(str);
        eventClientReportM84700a.setSdkVersion("3_8_6");
        m84714a(eventClientReportM84700a);
    }

    /* JADX INFO: renamed from: a */
    public void m84719a(String str, String str2, String str3, int i, String str4) {
        m84718a(str, str2, str3, i, System.currentTimeMillis(), str4);
    }

    /* JADX INFO: renamed from: a */
    public void m84720a(String str, String str2, String str3, String str4) {
        m84718a(str, str2, str3, 5002, System.currentTimeMillis(), str4);
    }

    /* JADX INFO: renamed from: b */
    public void m84721b(String str, String str2, String str3, String str4) {
        m84718a(str, str2, str3, 5001, System.currentTimeMillis(), str4);
    }

    /* JADX INFO: renamed from: c */
    public void m84722c(String str, String str2, String str3, String str4) {
        m84718a(str, str2, str3, 4002, System.currentTimeMillis(), str4);
    }
}
