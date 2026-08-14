package com.alipay.sdk.p048m.p056d0;

import com.alipay.sdk.p048m.p092z.C3799a;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

/* JADX INFO: renamed from: com.alipay.sdk.m.d0.b */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC3672b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DataReportRequest f4963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3673c f4964b;

    public RunnableC3672b(C3673c c3673c, DataReportRequest dataReportRequest) {
        this.f4964b = c3673c;
        this.f4963a = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            DataReportResult unused = C3673c.f4966e = this.f4964b.f4969c.reportData(this.f4963a);
        } catch (Throwable th) {
            DataReportResult unused2 = C3673c.f4966e = new DataReportResult();
            C3673c.f4966e.success = false;
            C3673c.f4966e.resultCode = "static data rpc upload error, " + C3799a.m3144a(th);
            C3799a.m3144a(th);
        }
    }
}
