package com.baidu.mobads.sdk.internal;

import android.content.Context;
import com.baidu.mobads.sdk.api.IPromoteInstallAdInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ap */
/* JADX INFO: loaded from: classes2.dex */
public class C5709ap implements IPromoteInstallAdInfo {

    /* JADX INFO: renamed from: a */
    private final C5710aq f21082a;

    /* JADX INFO: renamed from: b */
    private final Context f21083b;

    /* JADX INFO: renamed from: c */
    private String f21084c;

    /* JADX INFO: renamed from: d */
    private String f21085d;

    /* JADX INFO: renamed from: e */
    private String f21086e;

    /* JADX INFO: renamed from: f */
    private String f21087f;

    /* JADX INFO: renamed from: g */
    private String f21088g;

    /* JADX INFO: renamed from: h */
    private String f21089h;

    /* JADX INFO: renamed from: i */
    private String f21090i;

    /* JADX INFO: renamed from: j */
    private String f21091j;

    /* JADX INFO: renamed from: k */
    private String f21092k;

    /* JADX INFO: renamed from: l */
    private String f21093l;

    public C5709ap(JSONObject jSONObject, Context context, C5710aq c5710aq) {
        this.f21082a = c5710aq;
        this.f21083b = context;
        try {
            this.f21084c = jSONObject.optString(PushConstants.URI_PACKAGE_NAME);
            this.f21085d = jSONObject.optString(RemoteMessageConst.Notification.ICON);
            this.f21086e = jSONObject.optString("appname");
            this.f21087f = jSONObject.optString("bidlayer");
            this.f21088g = jSONObject.optString("enc_bid_price");
            this.f21089h = jSONObject.optString("publisher");
            this.f21090i = jSONObject.optString("app_version");
            this.f21091j = jSONObject.optString("privacy_link");
            this.f21092k = jSONObject.optString("permission_link");
            this.f21093l = jSONObject.optString("function_link");
        } catch (Throwable unused) {
        }
    }

    @Override // com.baidu.mobads.sdk.api.IPromoteInstallAdInfo
    public String getIconUrl() {
        return this.f21085d;
    }

    @Override // com.baidu.mobads.sdk.api.IPromoteInstallAdInfo
    public String getBrandName() {
        return this.f21086e;
    }

    @Override // com.baidu.mobads.sdk.api.IPromoteInstallAdInfo
    public String getECPMLevel() {
        return this.f21087f;
    }

    @Override // com.baidu.mobads.sdk.api.IPromoteInstallAdInfo
    public String getPECPM() {
        return this.f21088g;
    }

    @Override // com.baidu.mobads.sdk.api.IPromoteInstallAdInfo
    public String getAppPublisher() {
        return this.f21089h;
    }

    @Override // com.baidu.mobads.sdk.api.IPromoteInstallAdInfo
    public String getAppVersion() {
        return this.f21090i;
    }

    @Override // com.baidu.mobads.sdk.api.IPromoteInstallAdInfo
    public String getPermissionUrl() {
        return this.f21092k;
    }

    @Override // com.baidu.mobads.sdk.api.IPromoteInstallAdInfo
    public String getPrivacyUrl() {
        return this.f21091j;
    }

    @Override // com.baidu.mobads.sdk.api.IPromoteInstallAdInfo
    public String getFunctionUrl() {
        return this.f21093l;
    }

    @Override // com.baidu.mobads.sdk.api.IPromoteInstallAdInfo
    public String getUnionLogoUrl() {
        return "https://union.baidu.com";
    }

    @Override // com.baidu.mobads.sdk.api.IPromoteInstallAdInfo
    public void handleAdInstall() {
        C5710aq c5710aq = this.f21082a;
        if (c5710aq != null) {
            c5710aq.m18025a(this.f21083b, this.f21084c);
        }
    }
}
