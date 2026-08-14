package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.ali.user.mobile.register.RegistConstants;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.support.log.HMSLog;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.m */
/* JADX INFO: compiled from: ReportAaidToken.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12689m extends Thread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f53470a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f53471b;

    public C12689m(Context context, String str) {
        this.f53470a = context;
        this.f53471b = str;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        if (!C12692p.m57140a()) {
            HMSLog.m57334d("ReportAaidToken", "Not HW Phone.");
            return;
        }
        if (C12690n.m57123b(this.f53470a)) {
            return;
        }
        String strM57131a = C12691o.m57131a(this.f53470a);
        if (TextUtils.isEmpty(strM57131a)) {
            HMSLog.m57340w("ReportAaidToken", "AAID is empty.");
            return;
        }
        if (!C12690n.m57125d(this.f53470a, strM57131a, this.f53471b)) {
            HMSLog.m57334d("ReportAaidToken", "This time need not report.");
            return;
        }
        String string = AGConnectServicesConfig.fromContext(this.f53470a).getString(RegistConstants.REGION_INFO);
        if (TextUtils.isEmpty(string)) {
            HMSLog.m57339i("ReportAaidToken", "The data storage region is empty.");
            return;
        }
        String strM57102a = AbstractC12681e.m57102a(this.f53470a, "com.huawei.hms.opendevicesdk", "ROOT", null, string);
        if (TextUtils.isEmpty(strM57102a)) {
            return;
        }
        String strM57124c = C12690n.m57124c(this.f53470a, strM57131a, this.f53471b);
        C12690n.m57122b(this.f53470a, AbstractC12680d.m57098a(this.f53470a, strM57102a + "/rest/appdata/v1/aaid/report", strM57124c, (Map<String, String>) null), strM57131a, this.f53471b);
    }
}
