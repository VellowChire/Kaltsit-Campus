package com.byazt.p271az;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 50})
public class C7108qa {

    /* JADX INFO: renamed from: a */
    public double f29495a;

    /* JADX INFO: renamed from: dt */
    public double f29496dt;

    /* JADX INFO: renamed from: t */
    public double f29497t;

    /* JADX INFO: renamed from: vf */
    public double f29498vf;

    public C7108qa(double d, double d2, double d3, double d4) {
        this.f29498vf = d;
        this.f29495a = d2;
        this.f29497t = d3;
        this.f29496dt = d4;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m28749vf(double d, double d2) {
        double d3 = this.f29497t;
        if (d3 <= 0.0d) {
            return false;
        }
        double d4 = this.f29496dt;
        if (d4 <= 0.0d) {
            return false;
        }
        double d5 = this.f29498vf;
        if (d <= d5 || d >= d5 + d3) {
            return false;
        }
        double d6 = this.f29495a;
        return d2 > d6 && d2 < d6 + d4;
    }

    /* JADX INFO: renamed from: vf */
    public static C7108qa m28747vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("point");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("size");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() != 2 || jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() != 2) {
            return null;
        }
        return new C7108qa(jSONArrayOptJSONArray.optDouble(0), jSONArrayOptJSONArray.optDouble(1), jSONArrayOptJSONArray2.optInt(0), jSONArrayOptJSONArray2.optInt(1));
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m28748vf(C7108qa c7108qa) {
        if (c7108qa == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(0, c7108qa.f29498vf);
            jSONArray.put(1, c7108qa.f29495a);
            jSONObject.put("point", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(0, c7108qa.f29497t);
            jSONArray2.put(1, c7108qa.f29496dt);
            jSONObject.put("size", jSONArray2);
            return jSONObject;
        } catch (Exception e) {
            C8826qa.m41136vf("xeasy", "json:" + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static double m28746vf(C7108qa c7108qa, C7108qa c7108qa2) {
        if (c7108qa == null || c7108qa2 == null) {
            return 0.0d;
        }
        double d = c7108qa.f29498vf;
        double d2 = c7108qa.f29495a;
        double d3 = c7108qa.f29497t + d;
        double d4 = c7108qa.f29496dt + d2;
        double d5 = c7108qa2.f29498vf;
        double d6 = c7108qa2.f29495a;
        double d7 = c7108qa2.f29497t + d5;
        double d8 = c7108qa2.f29496dt + d6;
        double dMax = Math.max(d, d5);
        double dMax2 = Math.max(d2, d6);
        double dMin = (Math.min(d3, d7) - dMax) * (Math.min(d4, d8) - dMax2);
        if (d2 >= d8 || d3 <= d5 || d4 <= d6 || d >= d7) {
            return 0.0d;
        }
        return dMin;
    }

    /* JADX INFO: renamed from: a */
    public static C7108qa m28745a(C7108qa c7108qa, C7108qa c7108qa2) {
        if (c7108qa == null) {
            return c7108qa2;
        }
        if (c7108qa2 == null) {
            return null;
        }
        double d = c7108qa.f29498vf;
        double d2 = c7108qa.f29495a;
        double d3 = c7108qa.f29497t + d;
        double d4 = c7108qa.f29496dt + d2;
        double d5 = c7108qa2.f29498vf;
        double d6 = c7108qa2.f29495a;
        double d7 = c7108qa2.f29497t + d5;
        double d8 = c7108qa2.f29496dt + d6;
        double dMin = Math.min(d, d5);
        double dMin2 = Math.min(d2, d6);
        return new C7108qa(dMin, dMin2, Math.abs(Math.max(d3, d7) - dMin), Math.abs(Math.max(d4, d8) - dMin2));
    }
}
