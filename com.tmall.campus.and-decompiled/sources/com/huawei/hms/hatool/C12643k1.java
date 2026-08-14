package com.huawei.hms.hatool;

import android.content.Context;

/* JADX INFO: renamed from: com.huawei.hms.hatool.k1 */
/* JADX INFO: loaded from: classes5.dex */
public class C12643k1 {

    /* JADX INFO: renamed from: a */
    public C12641k f53356a;

    /* JADX INFO: renamed from: b */
    public C12641k f53357b;

    /* JADX INFO: renamed from: c */
    public Context f53358c;

    /* JADX INFO: renamed from: d */
    public String f53359d;

    public C12643k1(Context context) {
        if (context != null) {
            this.f53358c = context.getApplicationContext();
        }
        this.f53356a = new C12641k();
        this.f53357b = new C12641k();
    }

    /* JADX INFO: renamed from: a */
    public C12643k1 m56891a(int i, String str) {
        C12641k c12641k;
        C12672y.m57055c("hmsSdk", "Builder.setCollectURL(int type,String collectURL) is execute.TYPE : " + i);
        if (!C12663t0.m57000b(str)) {
            str = "";
        }
        if (i == 0) {
            c12641k = this.f53356a;
        } else {
            if (i != 1) {
                C12672y.m57060f("hmsSdk", "Builder.setCollectURL(int type,String collectURL): invalid type!");
                return this;
            }
            c12641k = this.f53357b;
        }
        c12641k.m56865b(str);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C12643k1 m56892a(String str) {
        C12672y.m57055c("hmsSdk", "Builder.setAppID is execute");
        this.f53359d = str;
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public C12643k1 m56893a(boolean z) {
        C12672y.m57055c("hmsSdk", "Builder.setEnableImei(boolean isReportAndroidImei) is execute.");
        this.f53356a.m56882j().m56842a(z);
        this.f53357b.m56882j().m56842a(z);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m56894a() {
        if (this.f53358c == null) {
            C12672y.m57052b("hmsSdk", "analyticsConf create(): context is null,create failed!");
            return;
        }
        C12672y.m57055c("hmsSdk", "Builder.create() is execute.");
        C12634h1 c12634h1 = new C12634h1("_hms_config_tag");
        c12634h1.m56829b(new C12641k(this.f53356a));
        c12634h1.m56827a(new C12641k(this.f53357b));
        C12628f1.m56791a().m56793a(this.f53358c);
        C12631g1.m56807a().m56810a(this.f53358c);
        C12649m1.m56936c().m56937a(c12634h1);
        C12628f1.m56791a().m56794a(this.f53359d);
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public C12643k1 m56895b(boolean z) {
        C12672y.m57055c("hmsSdk", "Builder.setEnableSN(boolean isReportSN) is execute.");
        this.f53356a.m56882j().m56844b(z);
        this.f53357b.m56882j().m56844b(z);
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public C12643k1 m56896c(boolean z) {
        C12672y.m57055c("hmsSdk", "Builder.setEnableUDID(boolean isReportUDID) is execute.");
        this.f53356a.m56882j().m56846c(z);
        this.f53357b.m56882j().m56846c(z);
        return this;
    }
}
