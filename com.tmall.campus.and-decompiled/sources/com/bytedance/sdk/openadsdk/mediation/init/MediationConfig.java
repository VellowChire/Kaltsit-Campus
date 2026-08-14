package com.bytedance.sdk.openadsdk.mediation.init;

import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 98, 1791})
public class MediationConfig implements IMediationConfig {

    /* JADX INFO: renamed from: a */
    private boolean f52412a;

    /* JADX INFO: renamed from: dt */
    private Map<String, Object> f52413dt;

    /* JADX INFO: renamed from: fo */
    private boolean f52414fo;

    /* JADX INFO: renamed from: g */
    private boolean f52415g;

    /* JADX INFO: renamed from: i */
    private boolean f52416i;

    /* JADX INFO: renamed from: mj */
    private boolean f52417mj;

    /* JADX INFO: renamed from: t */
    private MediationConfigUserInfoForSegment f52418t;

    /* JADX INFO: renamed from: vf */
    private String f52419vf;

    /* JADX INFO: renamed from: w */
    private JSONObject f52420w;

    /* JADX INFO: renamed from: y */
    private String f52421y;

    /* JADX INFO: renamed from: z */
    private String f52422z;

    private MediationConfig() {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public String getPublisherDid() {
        return this.f52419vf;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean isOpenAdnTest() {
        return this.f52412a;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public MediationConfigUserInfoForSegment getMediationConfigUserInfoForSegment() {
        return this.f52418t;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public Map<String, Object> getLocalExtra() {
        return this.f52413dt;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean getHttps() {
        return this.f52416i;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public JSONObject getCustomLocalConfig() {
        return this.f52420w;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public String getOpensdkVer() {
        return this.f52421y;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean isWxInstalled() {
        return this.f52417mj;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean isSupportH265() {
        return this.f52415g;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public boolean isSupportSplashZoomout() {
        return this.f52414fo;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig
    public String wxAppId() {
        return this.f52422z;
    }

    @InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 98, GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE})
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private boolean f52423a;

        /* JADX INFO: renamed from: dt */
        private Map<String, Object> f52424dt;

        /* JADX INFO: renamed from: fo */
        private boolean f52425fo;

        /* JADX INFO: renamed from: g */
        private boolean f52426g;

        /* JADX INFO: renamed from: i */
        private boolean f52427i;

        /* JADX INFO: renamed from: mj */
        private boolean f52428mj;

        /* JADX INFO: renamed from: t */
        private MediationConfigUserInfoForSegment f52429t;

        /* JADX INFO: renamed from: vf */
        private String f52430vf;

        /* JADX INFO: renamed from: w */
        private JSONObject f52431w;

        /* JADX INFO: renamed from: y */
        private String f52432y;

        /* JADX INFO: renamed from: z */
        private String f52433z;

        public Builder setPublisherDid(String str) {
            this.f52430vf = str;
            return this;
        }

        public Builder setOpenAdnTest(boolean z) {
            this.f52423a = z;
            return this;
        }

        public Builder setMediationConfigUserInfoForSegment(MediationConfigUserInfoForSegment mediationConfigUserInfoForSegment) {
            this.f52429t = mediationConfigUserInfoForSegment;
            return this;
        }

        @Deprecated
        public Builder setLocalExtra(Map<String, Object> map) {
            this.f52424dt = map;
            return this;
        }

        public Builder setHttps(boolean z) {
            this.f52427i = z;
            return this;
        }

        public Builder setCustomLocalConfig(JSONObject jSONObject) {
            this.f52431w = jSONObject;
            return this;
        }

        public Builder setWxInstalled(boolean z) {
            this.f52428mj = z;
            return this;
        }

        public Builder setOpensdkVer(String str) {
            this.f52432y = str;
            return this;
        }

        public Builder setSupportH265(boolean z) {
            this.f52426g = z;
            return this;
        }

        public Builder setSupportSplashZoomout(boolean z) {
            this.f52425fo = z;
            return this;
        }

        public Builder setWxAppId(String str) {
            this.f52433z = str;
            return this;
        }

        public MediationConfig build() {
            MediationConfig mediationConfig = new MediationConfig();
            mediationConfig.f52419vf = this.f52430vf;
            mediationConfig.f52412a = this.f52423a;
            mediationConfig.f52418t = this.f52429t;
            mediationConfig.f52413dt = this.f52424dt;
            mediationConfig.f52416i = this.f52427i;
            mediationConfig.f52420w = this.f52431w;
            mediationConfig.f52417mj = this.f52428mj;
            mediationConfig.f52421y = this.f52432y;
            mediationConfig.f52415g = this.f52426g;
            mediationConfig.f52414fo = this.f52425fo;
            mediationConfig.f52422z = this.f52433z;
            return mediationConfig;
        }
    }
}
