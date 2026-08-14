package com.byazt.p622rc;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p740wg.C10440a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rc.vf */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1050, 16})
public class C9716vf {

    /* JADX INFO: renamed from: a */
    public String f43722a;

    /* JADX INFO: renamed from: dt */
    public C10440a f43723dt;

    /* JADX INFO: renamed from: t */
    public String f43724t;

    /* JADX INFO: renamed from: vf */
    public String f43725vf;

    public C9716vf(String str, String str2, String str3) {
        this.f43725vf = str;
        this.f43722a = str2;
        this.f43724t = str3;
        this.f43723dt = new C10440a();
    }

    public C9716vf(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.f43725vf = str;
        this.f43722a = str2;
        this.f43724t = str3;
        this.f43723dt = new C10440a(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12);
    }

    /* JADX INFO: renamed from: vf */
    public String m46781vf() {
        return this.f43725vf;
    }

    /* JADX INFO: renamed from: a */
    public String m46777a() {
        return this.f43722a;
    }

    /* JADX INFO: renamed from: t */
    public String m46780t() {
        return this.f43724t;
    }

    /* JADX INFO: renamed from: dt */
    public C10440a m46778dt() {
        return this.f43723dt;
    }

    /* JADX INFO: renamed from: i */
    public boolean m46779i() {
        C10440a c10440a = this.f43723dt;
        return c10440a != null && c10440a.m50971dt();
    }

    /* JADX INFO: renamed from: w */
    public String m46782w() {
        C10440a c10440a = this.f43723dt;
        if (c10440a != null) {
            return c10440a.m50970a();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static C9716vf m46776vf(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("app_id");
        String strOptString2 = jSONObject.optString("app_key");
        String strOptString3 = jSONObject.optString("custom_type");
        if (!TextUtils.equals(strOptString3, "1")) {
            return new C9716vf(str, strOptString, strOptString2);
        }
        return new C9716vf(str, strOptString, strOptString2, jSONObject.optString("init_class_name"), jSONObject.optString("banner_class_name"), jSONObject.optString("interstitial_class_name"), jSONObject.optString("reward_class_name"), jSONObject.optString("full_video_class_name"), jSONObject.optString("splash_class_name"), jSONObject.optString("feed_class_name"), jSONObject.optString("draw_class_name"), strOptString3);
    }

    public String toString() {
        return "AdNetworkConfValue{mAdnName='" + this.f43725vf + DinamicTokenizer.TokenSQ + "mAppId='" + this.f43722a + DinamicTokenizer.TokenSQ + ", mAppKey='" + this.f43724t + DinamicTokenizer.TokenSQ + ", mGMCustomConfig=" + this.f43723dt + DinamicTokenizer.TokenRBR;
    }
}
