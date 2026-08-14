package com.byazt.p443ip;

import android.os.Build;
import com.byazt.cxp.C7461dt;
import com.byazt.p564oj.C9307a;
import com.byazt.p564oj.C9308t;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ip.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1686, 16})
public class C8391vf {

    /* JADX INFO: renamed from: vf */
    public static C8391vf f36938vf = new C8391vf();

    /* JADX INFO: renamed from: a */
    public volatile int f36939a = -1;

    /* JADX INFO: renamed from: t */
    public volatile long f36941t = 0;

    /* JADX INFO: renamed from: dt */
    public volatile long f36940dt = 0;

    private C8391vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8391vf m38418vf() {
        return f36938vf;
    }

    /* JADX INFO: renamed from: a */
    public long m38419a() {
        return this.f36941t;
    }

    /* JADX INFO: renamed from: t */
    public long m38423t() {
        return this.f36940dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m38425vf(long j, long j2) {
        this.f36941t = j;
        this.f36940dt = j2;
    }

    /* JADX INFO: renamed from: dt */
    public void m38421dt() {
        JSONObject jSONObjectM52378st = C9390c.m44357a().m52378st();
        if (jSONObjectM52378st == null) {
            this.f36939a = 1;
        }
        if (m38427vf(jSONObjectM52378st)) {
            new C9308t().m43985vf(jSONObjectM52378st, this.f36939a);
        } else if (m38420a(jSONObjectM52378st)) {
            new C9307a().m43982vf(jSONObjectM52378st, this.f36939a);
        } else {
            this.f36939a = 1;
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m38422i() {
        return this.f36939a == 0 || this.f36939a == 3;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m38426vf(String str) {
        String str2 = Build.MANUFACTURER;
        String str3 = Build.BRAND;
        if (str2 != null && str3 != null) {
            return str2.equalsIgnoreCase(str) || str3.equalsIgnoreCase(str);
        }
        if (str2 != null) {
            return str2.equalsIgnoreCase(str);
        }
        if (str3 != null) {
            return str3.equalsIgnoreCase(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public int m38428w() {
        if (!C9420y.m44864qa().m44888dt()) {
            return 0;
        }
        if (this.f36939a == -1) {
            int iM31695qa = C7461dt.m31667vf().m31695qa();
            if (iM31695qa == -1) {
                if (C9390c.m44357a().m52378st() == null) {
                    this.f36939a = 1;
                } else {
                    this.f36939a = 2;
                }
            } else {
                this.f36939a = iM31695qa;
            }
        }
        return this.f36939a;
    }

    /* JADX INFO: renamed from: vf */
    public void m38424vf(int i) {
        if (this.f36939a != i) {
            C7461dt.m31667vf().m31712w(i);
        }
        this.f36939a = i;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m38427vf(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("register")) != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                if (m38426vf(jSONArrayOptJSONArray.optString(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m38420a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("callback")) != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                if (m38426vf(jSONArrayOptJSONArray.optString(i))) {
                    return true;
                }
            }
        }
        return false;
    }
}
