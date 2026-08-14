package com.smartdigimkt.p1430w4;

import com.anythink.core.p215e.C5273l;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1361l3.C18191b;
import com.smartdigimkt.p1436x4.AbstractC19205a;
import com.smartdigimkt.p1442y4.AbstractC19250n;
import com.taobao.login4android.qrcode.data.QrCodeData;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.w4.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C19185e extends AbstractC19182b {

    /* JADX INFO: renamed from: A */
    public int f70698A;

    /* JADX INFO: renamed from: C */
    public String f70700C;

    /* JADX INFO: renamed from: D */
    public List f70701D;

    /* JADX INFO: renamed from: E */
    public C18191b f70702E;

    /* JADX INFO: renamed from: F */
    public JSONArray f70703F;

    /* JADX INFO: renamed from: G */
    public Boolean f70704G;

    /* JADX INFO: renamed from: H */
    public List f70705H;

    /* JADX INFO: renamed from: e */
    public final String f70706e;

    /* JADX INFO: renamed from: f */
    public long f70707f;

    /* JADX INFO: renamed from: g */
    public long f70708g;

    /* JADX INFO: renamed from: h */
    public long f70709h;

    /* JADX INFO: renamed from: i */
    public int f70710i;

    /* JADX INFO: renamed from: j */
    public int f70711j;

    /* JADX INFO: renamed from: k */
    public long f70712k;

    /* JADX INFO: renamed from: l */
    public int f70713l;

    /* JADX INFO: renamed from: m */
    public int f70714m;

    /* JADX INFO: renamed from: n */
    public int f70715n;

    /* JADX INFO: renamed from: o */
    public long f70716o;

    /* JADX INFO: renamed from: p */
    public long f70717p;

    /* JADX INFO: renamed from: q */
    public JSONArray f70718q;

    /* JADX INFO: renamed from: r */
    public JSONArray f70719r;

    /* JADX INFO: renamed from: s */
    public double f70720s;

    /* JADX INFO: renamed from: t */
    public int f70721t;

    /* JADX INFO: renamed from: u */
    public int f70722u;

    /* JADX INFO: renamed from: v */
    public long f70723v;

    /* JADX INFO: renamed from: x */
    public JSONObject f70725x;

    /* JADX INFO: renamed from: y */
    public C19183c f70726y;

    /* JADX INFO: renamed from: z */
    public JSONObject f70727z;

    /* JADX INFO: renamed from: w */
    public int f70724w = 0;

    /* JADX INFO: renamed from: B */
    public String f70699B = "";

    public C19185e(String str) {
        this.f70706e = str;
    }

    /* JADX INFO: renamed from: b */
    public static C19185e m78144b(String str, JSONObject jSONObject) {
        long jOptLong;
        C19185e c19185e = new C19185e(str);
        System.currentTimeMillis();
        try {
            c19185e.f70687a = jSONObject;
            c19185e.m78143b(jSONObject);
            c19185e.m78142a(jSONObject);
            if (jSONObject.isNull(C5273l.a.f18687ac)) {
                c19185e.f70723v = 0L;
                jOptLong = 0;
            } else {
                jOptLong = jSONObject.optLong(C5273l.a.f18687ac);
                c19185e.f70723v = jOptLong;
            }
            c19185e.f70707f = jSONObject.optLong("ps_ct", 0L);
            c19185e.f70708g = jSONObject.optLong(C5273l.a.f18709ay, 604800000L);
            c19185e.f70709h = jSONObject.optLong("ps_ct_out", 0L);
            c19185e.f70710i = jSONObject.optInt("pucs", 1);
            c19185e.f70711j = jSONObject.optInt("ad_delivery_sw", 1);
            jSONObject.optString("session_id");
            c19185e.f70712k = jSONObject.optLong("s_t", QrCodeData.QR_CODE_VALID_PERIOD);
            c19185e.f70713l = jSONObject.optInt("is_test", 2);
            c19185e.f70714m = jSONObject.optInt("format", 0);
            c19185e.f70715n = jSONObject.optInt("auto_refresh", 0);
            c19185e.f70716o = jSONObject.optInt("auto_refresh_time", 0);
            c19185e.f70717p = jSONObject.optLong(C5273l.a.f18658a, 10000L);
            jSONObject.optString(C5273l.a.f18711b);
            jSONObject.optLong("s_ts");
            c19185e.f70724w = jSONObject.optInt(C5273l.a.f18706av, 0);
            c19185e.f70725x = jSONObject.optJSONObject(C5273l.a.f18685aa);
            jSONObject.optInt("p_m_o", 0);
            jSONObject.optInt("u_n_f_sw", 0);
            c19185e.f70702E = C18191b.m77265t(jSONObject.optString("m_o_s", ""));
            if (!jSONObject.isNull("m_o")) {
                c19185e.f70701D = C18190a.m77262a(jSONObject.optString("m_o"), jSONObject.optString("m_o_ks"), jOptLong, c19185e.f70702E);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C5273l.a.f18660aB);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                C19183c c19183c = new C19183c();
                c19183c.f70691a = jSONObject.optString("unique_id");
                c19183c.f70693c = jSONObjectOptJSONObject.optString(C5273l.a.f18661aC);
                c19183c.f70694d = jSONObjectOptJSONObject.optInt(C5273l.a.f18662aD);
                c19183c.f70695e = jSONObjectOptJSONObject.optInt("c_id");
                c19185e.f70726y = c19183c;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C5273l.a.f18676aR);
            if (jSONObjectOptJSONObject2 != null) {
                c19185e.f70727z = jSONObjectOptJSONObject2;
            }
            c19185e.f70698A = jSONObject.optInt(C5273l.a.f18642K, 0);
            c19185e.f70699B = jSONObject.optString(C5273l.a.f18650S);
            c19185e.f70723v = jSONObject.optLong(C5273l.a.f18687ac, 0L);
            c19185e.f70718q = jSONObject.optJSONArray(C5273l.a.f18763g);
            c19185e.f70719r = jSONObject.optJSONArray(C5273l.a.f18779w);
            c19185e.f70720s = jSONObject.optDouble("bid_floor", 0.0d);
            c19185e.f70721t = jSONObject.optInt(AbstractC19184d.f70697a, 0);
            c19185e.f70722u = jSONObject.optInt(C5273l.a.f18644M, 0);
            double dOptDouble = jSONObject.optDouble(C5273l.a.f18778v, 0.1614d);
            AbstractC19250n.f71012a = dOptDouble;
            if (dOptDouble > 0.0d) {
                AbstractC19250n.f71013b = 1.0d / dOptDouble;
            }
            c19185e.f70700C = jSONObject.optString("asid");
            if (jSONObject.isNull("ug_list")) {
                c19185e.f70703F = new JSONArray();
            } else {
                c19185e.f70703F = jSONObject.optJSONArray("ug_list");
            }
        } catch (Throwable unused) {
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = c19185e.f70718q;
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject3 != null) {
                    C19186f c19186fM78166a = AbstractC19205a.m78166a(4, 3, jSONObjectOptJSONObject3, c19185e);
                    concurrentHashMap.put(c19186fM78166a.f70741k, c19186fM78166a);
                    if (c19186fM78166a.f70732b == 35) {
                        arrayList.add(c19186fM78166a);
                    }
                    if (c19186fM78166a.f70748r <= 0.0d) {
                        double d = c19185e.f70720s;
                        if (d > 0.0d) {
                            c19186fM78166a.f70748r = d;
                        }
                    }
                    if (c19185e.f70704G == null && c19186fM78166a.f70737g == 1 && c19186fM78166a.f70754x == 1) {
                        c19185e.f70704G = Boolean.TRUE;
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        ArrayList arrayListM78167a = AbstractC19205a.m78167a(c19185e, c19185e.f70703F, 0, 1);
        arrayList.clear();
        if (!arrayListM78167a.isEmpty()) {
            for (int i2 = 0; i2 < arrayListM78167a.size(); i2++) {
                if (((C19186f) arrayListM78167a.get(i2)).f70732b == 35) {
                    arrayList.add((C19186f) arrayListM78167a.get(i2));
                }
            }
        }
        c19185e.f70705H = arrayList;
        return c19185e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m78145b() {
        int i = this.f70724w;
        if (i != 0) {
            if (i == 1) {
                return false;
            }
            if (i != 2) {
                return true;
            }
        }
        return System.currentTimeMillis() - this.f70723v > this.f70708g;
    }
}
