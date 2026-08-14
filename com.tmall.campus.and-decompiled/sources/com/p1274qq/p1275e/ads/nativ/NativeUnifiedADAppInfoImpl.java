package com.p1274qq.p1275e.ads.nativ;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class NativeUnifiedADAppInfoImpl implements NativeUnifiedADAppMiitInfo {

    /* JADX INFO: renamed from: a */
    private final String f64719a;

    /* JADX INFO: renamed from: b */
    private final String f64720b;

    /* JADX INFO: renamed from: c */
    private final long f64721c;

    /* JADX INFO: renamed from: d */
    private final String f64722d;

    /* JADX INFO: renamed from: e */
    private final String f64723e;

    /* JADX INFO: renamed from: f */
    private final String f64724f;

    /* JADX INFO: renamed from: g */
    private final String f64725g;

    /* JADX INFO: renamed from: h */
    private final String f64726h;

    /* JADX INFO: renamed from: i */
    private final String f64727i;

    /* JADX INFO: renamed from: j */
    private final String f64728j;

    public interface Keys {
        public static final String APP_NAME = "app_name";
        public static final String AUTHOR_NAME = "author_name";
        public static final String DESCRIPTION_URL = "description_url";
        public static final String ICP_INFO_URL = "icp_info_url";
        public static final String ICP_NUMBER = "icp_number";
        public static final String PACKAGE_SIZE = "package_size";
        public static final String PERMISSION_URL = "permission_url";
        public static final String PRIVACY_AGREEMENT = "privacy_agreement";
        public static final String SUITABLE_AGE = "suitable_age";
        public static final String VERSION_NAME = "version_name";
    }

    public NativeUnifiedADAppInfoImpl(JSONObject jSONObject) {
        this.f64719a = jSONObject.optString("app_name");
        this.f64720b = jSONObject.optString(Keys.AUTHOR_NAME);
        this.f64721c = jSONObject.optLong(Keys.PACKAGE_SIZE);
        this.f64722d = jSONObject.optString(Keys.PERMISSION_URL);
        this.f64723e = jSONObject.optString(Keys.PRIVACY_AGREEMENT);
        this.f64724f = jSONObject.optString(Keys.VERSION_NAME);
        this.f64725g = jSONObject.optString(Keys.DESCRIPTION_URL);
        this.f64726h = jSONObject.optString(Keys.ICP_NUMBER);
        this.f64727i = jSONObject.optString(Keys.SUITABLE_AGE);
        this.f64728j = jSONObject.optString(Keys.ICP_INFO_URL);
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppMiitInfo
    public String getAppName() {
        return this.f64719a;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppMiitInfo
    public String getAuthorName() {
        return this.f64720b;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppMiitInfo
    public String getDescriptionUrl() {
        return this.f64725g;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppMiitInfo
    public String getIcpInfoUrl() {
        return this.f64728j;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppMiitInfo
    public String getIcpNumber() {
        return this.f64726h;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppMiitInfo
    public long getPackageSizeBytes() {
        return this.f64721c;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppMiitInfo
    public String getPermissionsUrl() {
        return this.f64722d;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppMiitInfo
    public String getPrivacyAgreement() {
        return this.f64723e;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppMiitInfo
    public String getSuitableAge() {
        return this.f64727i;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppMiitInfo
    public String getVersionName() {
        return this.f64724f;
    }
}
