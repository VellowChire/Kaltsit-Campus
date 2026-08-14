package com.p1274qq.p1275e.comm.constants;

import com.p1274qq.p1275e.comm.util.GDTLogger;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class LoadAdParams {

    /* JADX INFO: renamed from: a */
    public LoginType f64788a;

    /* JADX INFO: renamed from: b */
    public String f64789b;

    /* JADX INFO: renamed from: c */
    public String f64790c;

    /* JADX INFO: renamed from: d */
    public String f64791d;

    /* JADX INFO: renamed from: e */
    public Map<String, String> f64792e;

    /* JADX INFO: renamed from: f */
    public JSONObject f64793f;

    /* JADX INFO: renamed from: g */
    public final JSONObject f64794g = new JSONObject();

    public Map getDevExtra() {
        return this.f64792e;
    }

    public String getDevExtraJsonString() {
        try {
            Map<String, String> map = this.f64792e;
            return (map == null || map.size() <= 0) ? "" : new JSONObject((Map<?, ?>) this.f64792e).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public JSONObject getExtraInfo() {
        return this.f64793f;
    }

    @Deprecated
    public String getLoginAppId() {
        return this.f64789b;
    }

    @Deprecated
    public String getLoginOpenid() {
        return this.f64790c;
    }

    @Deprecated
    public LoginType getLoginType() {
        return this.f64788a;
    }

    public JSONObject getParams() {
        return this.f64794g;
    }

    @Deprecated
    public String getUin() {
        return this.f64791d;
    }

    public void setDevExtra(Map<String, String> map) {
        this.f64792e = map;
    }

    public void setExtraInfo(JSONObject jSONObject) {
        this.f64793f = jSONObject;
    }

    @Deprecated
    public void setLoginAppId(String str) {
        this.f64789b = str;
        GDTLogger.m76282e("注意！LoadAdParams#setLoginAppId 已废弃");
    }

    @Deprecated
    public void setLoginOpenid(String str) {
        this.f64790c = str;
        GDTLogger.m76282e("注意！LoadAdParams#setLoginOpenid 已废弃");
    }

    @Deprecated
    public void setLoginType(LoginType loginType) {
        this.f64788a = loginType;
        GDTLogger.m76282e("注意！LoadAdParams#setLoginType 已废弃");
    }

    @Deprecated
    public void setUin(String str) {
        this.f64791d = str;
        GDTLogger.m76282e("注意！LoadAdParams#setUin 已废弃");
    }

    public String toString() {
        return "LoadAdParams{, loginType=" + this.f64788a + ", loginAppId=" + this.f64789b + ", loginOpenid=" + this.f64790c + ", uin=" + this.f64791d + ", passThroughInfo=" + this.f64792e + ", extraInfo=" + this.f64793f + DinamicTokenizer.TokenRBR;
    }
}
