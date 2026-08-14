package com.alipay.sdk.p048m.p056d0;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.AbstractC3563w;
import com.alipay.android.phone.mrpc.core.C3538aa;
import com.alipay.android.phone.mrpc.core.C3548h;
import com.alipay.sdk.p048m.p058e0.C3687a;
import com.alipay.sdk.p048m.p092z.C3799a;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.d0.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3673c implements InterfaceC3671a {

    /* JADX INFO: renamed from: d */
    public static C3673c f4965d;

    /* JADX INFO: renamed from: e */
    public static DataReportResult f4966e;

    /* JADX INFO: renamed from: a */
    public AbstractC3563w f4967a;

    /* JADX INFO: renamed from: b */
    public BugTrackMessageService f4968b;

    /* JADX INFO: renamed from: c */
    public DataReportService f4969c;

    public C3673c(Context context, String str) {
        this.f4967a = null;
        this.f4968b = null;
        this.f4969c = null;
        C3538aa c3538aa = new C3538aa();
        c3538aa.m2147a(str);
        C3548h c3548h = new C3548h(context);
        this.f4967a = c3548h;
        this.f4968b = (BugTrackMessageService) c3548h.mo2169a(BugTrackMessageService.class, c3538aa);
        this.f4969c = (DataReportService) this.f4967a.mo2169a(DataReportService.class, c3538aa);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C3673c m2496a(Context context, String str) {
        try {
            if (f4965d == null) {
                f4965d = new C3673c(context, str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f4965d;
    }

    @Override // com.alipay.sdk.p048m.p056d0.InterfaceC3671a
    /* JADX INFO: renamed from: a */
    public DataReportResult mo2495a(DataReportRequest dataReportRequest) throws InterruptedException {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.f4969c != null) {
            f4966e = null;
            new Thread(new RunnableC3672b(this, dataReportRequest)).start();
            for (int i = C3687a.f4972a; f4966e == null && i >= 0; i -= 50) {
                Thread.sleep(50L);
            }
        }
        return f4966e;
    }

    @Override // com.alipay.sdk.p048m.p056d0.InterfaceC3671a
    public boolean logCollect(String str) {
        BugTrackMessageService bugTrackMessageService;
        String strLogCollect;
        if (C3799a.m3146a(str) || (bugTrackMessageService = this.f4968b) == null) {
            return false;
        }
        try {
            strLogCollect = bugTrackMessageService.logCollect(C3799a.m3153f(str));
        } catch (Throwable unused) {
            strLogCollect = null;
        }
        if (C3799a.m3146a(strLogCollect)) {
            return false;
        }
        return ((Boolean) new JSONObject(strLogCollect).get("success")).booleanValue();
    }
}
