package com.huawei.updatesdk.p874b.p878b;

import android.content.Context;
import android.os.Build;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12806c;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.C12817c;
import com.huawei.updatesdk.p874b.p879c.AbstractC12830c;
import com.huawei.updatesdk.p874b.p879c.C12829b;
import com.huawei.updatesdk.p874b.p884h.C12851a;
import com.huawei.updatesdk.service.appmgr.bean.SDKNetTransmission;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.b.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12826c extends C12817c {

    @SDKNetTransmission
    private String buildNumber;

    @SDKNetTransmission
    private String density;

    @SDKNetTransmission
    private int emuiApiLevel;

    @SDKNetTransmission
    private String firmwareVersion;

    @SDKNetTransmission
    private String manufacturer;

    @SDKNetTransmission
    private String phoneType;

    @SDKNetTransmission
    private String resolution;

    /* JADX INFO: renamed from: ts */
    @SDKNetTransmission
    private long f54037ts;

    public C12826c() {
        this.emuiApiLevel = 0;
        Context contextM57718a = C12810a.m57717c().m57718a();
        this.f54037ts = System.currentTimeMillis();
        this.firmwareVersion = Build.VERSION.RELEASE.trim();
        this.buildNumber = C12806c.m57693c();
        AbstractC12830c abstractC12830cM57816a = C12829b.m57816a();
        this.phoneType = abstractC12830cM57816a.m57821f();
        this.density = C12806c.m57698f(contextM57718a);
        this.resolution = C12806c.m57697e(contextM57718a);
        this.emuiApiLevel = C12851a.m57882d().m57883a();
        this.manufacturer = abstractC12830cM57816a.m57820e();
    }

    public String toString() {
        return getClass().getName() + " {\n\tmethod_: " + m57753b() + "\n}";
    }
}
