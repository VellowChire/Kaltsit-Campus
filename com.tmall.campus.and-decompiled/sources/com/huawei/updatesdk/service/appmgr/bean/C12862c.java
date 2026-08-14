package com.huawei.updatesdk.service.appmgr.bean;

import android.text.TextUtils;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.AbstractC12816b;

/* JADX INFO: renamed from: com.huawei.updatesdk.service.appmgr.bean.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12862c extends AbstractC12816b {

    @SDKNetTransmission
    private String appName;

    @SDKNetTransmission
    private String downUrl;

    @SDKNetTransmission
    private long fileSize;

    @SDKNetTransmission
    private String pkgName;

    @SDKNetTransmission
    private String sha256;

    @SDKNetTransmission
    private long versionCode;

    @SDKNetTransmission
    private String versionName;

    /* JADX INFO: renamed from: a */
    public String m57928a() {
        return this.appName;
    }

    /* JADX INFO: renamed from: b */
    public String m57929b() {
        return this.downUrl;
    }

    /* JADX INFO: renamed from: c */
    public long m57930c() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: d */
    public String m57931d() {
        return this.pkgName;
    }

    /* JADX INFO: renamed from: e */
    public String m57932e() {
        return this.sha256;
    }

    /* JADX INFO: renamed from: f */
    public boolean m57933f() {
        return (TextUtils.isEmpty(this.sha256) || TextUtils.isEmpty(this.downUrl) || this.fileSize <= 0) ? false : true;
    }
}
