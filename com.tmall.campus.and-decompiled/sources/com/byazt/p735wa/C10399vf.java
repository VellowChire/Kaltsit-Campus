package com.byazt.p735wa;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p775xr.C10823vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wa.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1539, 16})
public class C10399vf {

    /* JADX INFO: renamed from: a */
    public long f47260a;

    /* JADX INFO: renamed from: dt */
    public String f47261dt;

    /* JADX INFO: renamed from: i */
    public final JSONObject f47262i = new JSONObject();

    /* JADX INFO: renamed from: t */
    public String f47263t;

    /* JADX INFO: renamed from: vf */
    public String f47264vf;

    /* JADX INFO: renamed from: w */
    public int f47265w;

    /* JADX INFO: renamed from: vf */
    public void m50804vf(String str) {
        this.f47264vf = str;
    }

    /* JADX INFO: renamed from: vf */
    public String m50801vf() {
        return this.f47264vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m50803vf(long j) {
        this.f47260a = j;
    }

    /* JADX INFO: renamed from: a */
    public void m50798a(String str) {
        this.f47263t = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m50802vf(int i) {
        this.f47265w = i;
    }

    /* JADX INFO: renamed from: t */
    public void m50800t(String str) {
        this.f47261dt = str;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m50797a() {
        return this.f47262i;
    }

    /* JADX INFO: renamed from: t */
    public void m50799t() {
        try {
            this.f47262i.putOpt("duration", Long.valueOf(this.f47260a));
            if ("d_i0".equals(this.f47264vf) || "d_a0".equals(this.f47264vf)) {
                this.f47262i.putOpt("data", new JSONObject(this.f47263t));
            } else {
                this.f47262i.putOpt("data", this.f47263t);
            }
            this.f47262i.putOpt(MediationConstant.KEY_ERROR_MSG, this.f47261dt);
        } catch (JSONException e) {
            C10823vf.m52893vf("__kite json error " + e.getMessage());
        }
    }

    public String toString() {
        return "FingerInfo{name='" + this.f47264vf + DinamicTokenizer.TokenSQ + ", duration=" + this.f47260a + ", data='" + this.f47263t + DinamicTokenizer.TokenSQ + ", error='" + this.f47261dt + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
