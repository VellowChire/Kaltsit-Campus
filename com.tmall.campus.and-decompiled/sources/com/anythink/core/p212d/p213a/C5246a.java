package com.anythink.core.p212d.p213a;

import android.text.TextUtils;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.d.a.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5246a {

    /* JADX INFO: renamed from: a */
    public static final int f18055a = 10;

    /* JADX INFO: renamed from: b */
    public static final int f18056b = 4;

    /* JADX INFO: renamed from: c */
    private int f18057c;

    /* JADX INFO: renamed from: d */
    private String f18058d;

    /* JADX INFO: renamed from: e */
    private String f18059e;

    /* JADX INFO: renamed from: f */
    private int f18060f;

    /* JADX INFO: renamed from: g */
    private String f18061g;

    /* JADX INFO: renamed from: h */
    private String f18062h;

    /* JADX INFO: renamed from: i */
    private double f18063i;

    /* JADX INFO: renamed from: j */
    private long f18064j;

    /* JADX INFO: renamed from: k */
    private String f18065k;

    /* JADX INFO: renamed from: l */
    private int f18066l;

    /* JADX INFO: renamed from: a */
    public final int m14965a() {
        return this.f18066l;
    }

    /* JADX INFO: renamed from: a */
    public final void m14967a(int i) {
        this.f18066l = i;
    }

    /* JADX INFO: renamed from: b */
    public final String m14970b() {
        return this.f18059e;
    }

    /* JADX INFO: renamed from: a */
    public final void m14969a(String str) {
        this.f18059e = str;
    }

    /* JADX INFO: renamed from: c */
    public final int m14973c() {
        return this.f18060f;
    }

    /* JADX INFO: renamed from: b */
    public final void m14971b(int i) {
        this.f18060f = i;
    }

    /* JADX INFO: renamed from: d */
    public final String m14976d() {
        return this.f18061g;
    }

    /* JADX INFO: renamed from: b */
    public final void m14972b(String str) {
        this.f18061g = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m14978e() {
        return this.f18062h;
    }

    /* JADX INFO: renamed from: c */
    public final void m14975c(String str) {
        this.f18062h = str;
    }

    /* JADX INFO: renamed from: f */
    public final double m14980f() {
        return this.f18063i;
    }

    /* JADX INFO: renamed from: a */
    public final void m14966a(double d) {
        this.f18063i = d;
    }

    /* JADX INFO: renamed from: g */
    public final long m14981g() {
        return this.f18064j;
    }

    /* JADX INFO: renamed from: a */
    public final void m14968a(long j) {
        this.f18064j = j;
    }

    /* JADX INFO: renamed from: h */
    public final String m14982h() {
        return this.f18065k;
    }

    /* JADX INFO: renamed from: d */
    public final void m14977d(String str) {
        this.f18065k = str;
    }

    /* JADX INFO: renamed from: i */
    public final JSONObject m14983i() {
        JSONObject jSONObject = new JSONObject();
        try {
            m14964a(jSONObject, "req_id", this.f18059e);
            m14964a(jSONObject, "unit_id", this.f18061g);
            m14964a(jSONObject, "dsp_id", this.f18062h);
            m14964a(jSONObject, "ecpm", Double.valueOf(this.f18063i));
            m14964a(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(this.f18064j));
            m14964a(jSONObject, "lc_id", this.f18065k);
            m14964a(jSONObject, "nw_firm_id", Integer.valueOf(this.f18060f));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private static void m14964a(JSONObject jSONObject, String str, Object obj) {
        if (obj == null || TextUtils.isEmpty(str)) {
            return;
        }
        if ((obj instanceof String) && ((String) obj).isEmpty()) {
            return;
        }
        if ((obj instanceof Integer) && ((Integer) obj).intValue() == 0) {
            return;
        }
        if ((obj instanceof Long) && ((Long) obj).longValue() == 0) {
            return;
        }
        if ((obj instanceof Double) && ((Double) obj).doubleValue() == 0.0d) {
            return;
        }
        if (str.equals("ecpm")) {
            jSONObject.put(str, String.valueOf(obj));
        } else {
            jSONObject.put(str, obj);
        }
    }

    public final String toString() {
        return "PlacementStatisticsBean{requestId='" + this.f18059e + DinamicTokenizer.TokenSQ + ", networkFirmId=" + this.f18060f + ", adSourceId='" + this.f18061g + DinamicTokenizer.TokenSQ + ", dspId='" + this.f18062h + DinamicTokenizer.TokenSQ + ", price=" + this.f18063i + ", recordTime=" + this.f18064j + ", psId='" + this.f18065k + DinamicTokenizer.TokenSQ + ", placementId='" + this.f18058d + DinamicTokenizer.TokenSQ + ", type= " + this.f18057c + DinamicTokenizer.TokenSQ + ", segmentId= " + this.f18066l + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: j */
    public final String m14984j() {
        return this.f18058d;
    }

    /* JADX INFO: renamed from: e */
    public final void m14979e(String str) {
        this.f18058d = str;
    }

    /* JADX INFO: renamed from: k */
    public final int m14985k() {
        return this.f18057c;
    }

    /* JADX INFO: renamed from: c */
    public final void m14974c(int i) {
        this.f18057c = i;
    }
}
