package com.huawei.updatesdk.service.appmgr.bean;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.huawei.updatesdk.p860a.p861a.p866d.AbstractC12803g;
import com.huawei.updatesdk.p860a.p861a.p866d.C12797a;
import com.huawei.updatesdk.p860a.p869b.p872c.p873c.AbstractC12816b;
import com.huawei.updatesdk.p874b.p875a.p876a.C12820b;
import com.huawei.updatesdk.p874b.p875a.p877b.C12822b;
import com.huawei.updatesdk.p874b.p884h.C12852b;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class Param extends AbstractC12816b {
    private String fSha2_;
    private int isPre_;
    private List<String> keySets_;
    private int maple_;
    private String oldVersion_;
    private String package_;
    private String sSha2_;
    private int targetSdkVersion_;
    private int versionCode_;

    public Param() {
    }

    public Param(PackageInfo packageInfo) {
        this.package_ = packageInfo.packageName;
        this.versionCode_ = packageInfo.versionCode;
        String str = packageInfo.versionName;
        this.oldVersion_ = str == null ? "null" : str;
        this.targetSdkVersion_ = packageInfo.applicationInfo.targetSdkVersion;
        this.isPre_ = C12852b.m57884a(packageInfo);
        this.maple_ = C12852b.m57885a(this.package_);
        this.keySets_ = C12822b.m57784a().m57787a(packageInfo);
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null && signatureArr.length > 0) {
            setApkSignature(signatureArr[0].toCharsString());
        }
        this.fSha2_ = C12820b.m57774a().m57775a(packageInfo);
    }

    public void setApkFileSha256(String str) {
        this.fSha2_ = str;
    }

    public void setApkSignature(String str) {
        String strM57664b = AbstractC12803g.m57664b(C12797a.m57645a(AbstractC12803g.m57665c(str)));
        if (TextUtils.isEmpty(strM57664b)) {
            return;
        }
        this.sSha2_ = strM57664b.toLowerCase(Locale.getDefault());
    }

    public void setMapleState(int i) {
        this.maple_ = i;
    }

    public void setPackageName(String str) {
        this.package_ = str;
    }

    public void setTargetSdkVersion(int i) {
        this.targetSdkVersion_ = i;
    }

    public void setVersionCode(int i) {
        this.versionCode_ = i;
    }

    public void setVersionName(String str) {
        this.oldVersion_ = str;
    }
}
