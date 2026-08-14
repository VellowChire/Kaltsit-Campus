package com.beizi.fusion.model;

import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.taobao.android.AliConfigListener;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class IncentiveConfig {

    @JsonNode(key = "authUrl")
    private String authUrl;

    @JsonNode(key = AliConfigListener.CONFIG_VERSION)
    private String configVersion;

    @JsonNode(key = BQCCameraParam.FOCUS_TYPE_MACRO)
    private String macro;

    @JsonNode(key = "rtaUrl")
    private String rtaUrl;

    @JsonNode(key = "transferUrl")
    private String transferUrl;

    @JsonNode(key = "userInfoUrl")
    private String userInfoUrl;

    public static IncentiveConfig objectFromData(String str) {
        try {
            return (IncentiveConfig) JsonResolver.fromJson(str, IncentiveConfig.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public String getAuthUrl() {
        return this.authUrl;
    }

    public String getConfigVersion() {
        return this.configVersion;
    }

    public String getMacro() {
        return this.macro;
    }

    public String getRtaUrl() {
        return this.rtaUrl;
    }

    public String getTransferUrl() {
        return this.transferUrl;
    }

    public String getUserInfoUrl() {
        return this.userInfoUrl;
    }

    public void setAuthUrl(String str) {
        this.authUrl = str;
    }

    public void setConfigVersion(String str) {
        this.configVersion = str;
    }

    public void setMacro(String str) {
        this.macro = str;
    }

    public void setRtaUrl(String str) {
        this.rtaUrl = str;
    }

    public void setTransferUrl(String str) {
        this.transferUrl = str;
    }

    public void setUserInfoUrl(String str) {
        this.userInfoUrl = str;
    }

    public static IncentiveConfig objectFromData(String str, String str2) {
        try {
            return (IncentiveConfig) JsonResolver.fromJson(new JSONObject(str).getString(str), IncentiveConfig.class);
        } catch (JSONException | Exception unused) {
            return null;
        }
    }
}
