package com.huawei.updatesdk.service.appmgr.bean;

import android.content.Context;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12806c;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12807d;
import com.huawei.updatesdk.p860a.p861a.p866d.p868i.C12809a;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import com.huawei.updatesdk.p874b.p878b.C12826c;
import com.huawei.updatesdk.p874b.p879c.C12829b;

/* JADX INFO: renamed from: com.huawei.updatesdk.service.appmgr.bean.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12860a extends C12826c {
    public static final String APIMETHOD = "client.getMarketInfo";

    @SDKNetTransmission
    private int deviceType;

    @SDKNetTransmission
    private int international;

    @SDKNetTransmission
    private String lang;

    @SDKNetTransmission
    private String marketPkg;

    @SDKNetTransmission
    private int net;

    @SDKNetTransmission
    private int sysBits;

    @SDKNetTransmission
    private String version;

    @SDKNetTransmission
    private String subsystem = "updatesdk";

    @SDKNetTransmission
    private String code = "0200";

    public C12860a(String str) {
        m57752a(APIMETHOD);
        this.marketPkg = str;
        this.sysBits = C12806c.m57700g();
        this.lang = C12806c.m57696e();
        m57754b("8.0");
        Context contextM57718a = C12810a.m57717c().m57718a();
        this.version = C12806c.m57703h(contextM57718a);
        this.deviceType = C12829b.m57816a().mo57811b();
        this.international = C12807d.m57709a();
        this.net = C12809a.m57714c(contextM57718a);
    }
}
