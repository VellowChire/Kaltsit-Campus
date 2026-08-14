package com.byazt.p622rc;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rc.t */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1050, 15})
public class C9715t {

    /* JADX INFO: renamed from: a */
    public String f43715a;

    /* JADX INFO: renamed from: dt */
    public int f43716dt;

    /* JADX INFO: renamed from: i */
    public String f43717i;

    /* JADX INFO: renamed from: mj */
    public double f43718mj;

    /* JADX INFO: renamed from: t */
    public String f43719t;

    /* JADX INFO: renamed from: vf */
    public String f43720vf;

    /* JADX INFO: renamed from: w */
    public double f43721w;

    public C9715t(String str, String str2, String str3, int i, String str4, double d, double d2) {
        this.f43720vf = str;
        this.f43715a = str2;
        this.f43719t = str3;
        this.f43716dt = i;
        this.f43717i = str4;
        this.f43721w = d;
        this.f43718mj = d2;
    }

    /* JADX INFO: renamed from: vf */
    public String m46774vf() {
        return this.f43715a;
    }

    /* JADX INFO: renamed from: a */
    public String m46770a() {
        return this.f43719t;
    }

    /* JADX INFO: renamed from: t */
    public int m46773t() {
        return this.f43716dt;
    }

    /* JADX INFO: renamed from: dt */
    public String m46771dt() {
        return this.f43717i;
    }

    /* JADX INFO: renamed from: i */
    public double m46772i() {
        return this.f43721w;
    }

    /* JADX INFO: renamed from: w */
    public double m46775w() {
        return this.f43718mj;
    }

    /* JADX INFO: renamed from: vf */
    public static C9715t m46769vf(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return null;
        }
        return new C9715t(str, jSONObject.optString("label_name"), jSONObject.optString("timestamp"), jSONObject.optInt("label_id"), jSONObject.optString("label_version"), jSONObject.optDouble("upper_bound"), jSONObject.optDouble("lower_bound"));
    }
}
