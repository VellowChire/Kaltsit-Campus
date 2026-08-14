package com.kwad.sdk.core.response.model;

import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.contentalliance.coupon.model.ActivityInfo;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14960c;
import com.kwad.sdk.core.config.C14966b;
import com.kwad.sdk.core.p1100a.C14538d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.p1151g.AbstractC15342b;
import com.kwad.sdk.p1152h.p1153a.C15350a;
import com.kwad.sdk.utils.C15548ac;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class SdkConfigData extends BaseResultData implements InterfaceC14555b, Serializable {
    public static final int DEFAULT_CAN_USE_THRESHOLD = 300;
    public static final int DEFAULT_GOOD_IDC_THRESHOLD = 200;
    public static final int DEFAULT_REQUEST_INTERVAL = 3600;
    private static final long serialVersionUID = -7796837168148055391L;
    private JSONObject abConfig;
    private JSONObject adxConfig;
    private JSONObject appConfig;
    private JSONObject mDataJsonObj;
    public long requestInterval = 3600;
    public List<C15350a> h5PreloadConfigs = new ArrayList();
    public TemplateConfig templateConfig = new TemplateConfig();
    public TemplateConfigMap templateConfigMap = new TemplateConfigMap();
    public CouponActiveConfig couponActiveConfig = new CouponActiveConfig();
    public HttpDnsInfo httpDnsInfo = new HttpDnsInfo();
    public int goodIdcThresholdMs = 200;
    public int canUseThresholdMs = 300;

    @KsJson
    public static class CouponActiveConfig extends C15131a implements InterfaceC14555b, Serializable {
        private static final long serialVersionUID = 6375241669684789095L;
        public ActivityInfo activityInfo;
        public TemplateConfig couponInfoConfig;
        public TemplateConfig couponOpenConfig;
        public int popUpShowTimeSeconds;
        public int videoSeconds;
        public int videoThreshold;
        public String title = "抽红包兑奖";
        public String secondTitle = "累计到100元可兑换京东卡";
        public String bottomTitle = "刷满5个视频抽红包，每个视频观看>5秒";
    }

    @KsJson
    public static class TemplateConfigMap extends C15131a implements InterfaceC14555b, Serializable {
        private static final long serialVersionUID = -6512236636350788192L;
        public TemplateConfig couponInfoConfig;
        public TemplateConfig couponOpenConfig;
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData
    public boolean isDataEmpty() {
        return false;
    }

    public JSONObject getAbConfig() {
        return this.abConfig;
    }

    public JSONObject getAppConfig() {
        return this.appConfig;
    }

    public JSONObject getAdxConfig() {
        return this.adxConfig;
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(C14538d.getResponseData(jSONObject.optString("data")));
            this.mDataJsonObj = jSONObject2;
            this.requestInterval = jSONObject2.optLong("requestInterval");
            this.goodIdcThresholdMs = this.mDataJsonObj.optInt("goodIdcThresholdMs", 200);
            this.canUseThresholdMs = this.mDataJsonObj.optInt("canUseThresholdMs", 300);
            C14966b.m68077k(this.mDataJsonObj);
            JSONObject jSONObjectOptJSONObject = this.mDataJsonObj.optJSONObject("abConfig");
            this.abConfig = jSONObjectOptJSONObject;
            C14966b.m68077k(jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = this.mDataJsonObj.optJSONObject("adxConfig");
            this.adxConfig = jSONObjectOptJSONObject2;
            C14966b.m68077k(jSONObjectOptJSONObject2);
            this.appConfig = this.mDataJsonObj.optJSONObject("appConfig");
            this.h5PreloadConfigs = C15548ac.m70813a(this.mDataJsonObj.optString("h5PreloadConfigs"), new InterfaceC14960c<C15350a>() { // from class: com.kwad.sdk.core.response.model.SdkConfigData.1
                @Override // com.kwad.sdk.core.InterfaceC14960c
                /* JADX INFO: renamed from: IA */
                public final /* synthetic */ InterfaceC14555b mo66964IA() {
                    return m69209NH();
                }

                /* JADX INFO: renamed from: NH */
                private static C15350a m69209NH() {
                    return new C15350a();
                }
            });
            C14966b.m68077k(this.appConfig);
            this.templateConfig.parseJson(this.mDataJsonObj.optJSONObject("templateConfig"));
            this.templateConfigMap.parseJson(this.mDataJsonObj.optJSONObject("templateConfigMap"));
            this.couponActiveConfig.parseJson(this.mDataJsonObj.optJSONObject("couponActiveConfig"));
            this.httpDnsInfo.parseJson(this.mDataJsonObj.optJSONObject("httpDnsInfo"));
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    public <T> T getAppConfigData(T t, AbstractC15342b<JSONObject, T> abstractC15342b) {
        JSONObject jSONObject = this.appConfig;
        return jSONObject != null ? abstractC15342b.apply(jSONObject) : t;
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject jSONObject = this.mDataJsonObj;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }
}
