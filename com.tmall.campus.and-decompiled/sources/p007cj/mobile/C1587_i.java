package p007cj.mobile;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: renamed from: cj.mobile._i */
/* JADX INFO: loaded from: classes.dex */
public final class C1587_i implements Serializable {

    /* JADX INFO: renamed from: _a */
    public int f1341_a;

    /* JADX INFO: renamed from: _b */
    public int f1342_b;

    /* JADX INFO: renamed from: _c */
    public int f1343_c;

    /* JADX INFO: renamed from: _d */
    public boolean f1344_d;

    /* JADX INFO: renamed from: _e */
    public int f1345_e;

    /* JADX INFO: renamed from: _f */
    public int f1346_f;

    /* JADX INFO: renamed from: _g */
    public List<Integer> f1347_g;

    /* JADX INFO: renamed from: _h */
    public int f1348_h;

    /* JADX INFO: renamed from: _i */
    public boolean f1349_i;

    /* JADX INFO: renamed from: _j */
    public int f1350_j;

    /* JADX INFO: renamed from: _k */
    public long f1351_k;

    /* JADX INFO: renamed from: _l */
    public int f1352_l;

    /* JADX INFO: renamed from: _m */
    public boolean f1353_m;

    /* JADX INFO: renamed from: _n */
    public boolean f1354_n;

    /* JADX INFO: renamed from: _o */
    public boolean f1355_o;

    /* JADX INFO: renamed from: _p */
    public boolean f1356_p;

    /* JADX INFO: renamed from: _q */
    public List<String> f1357_q;

    /* JADX INFO: renamed from: _r */
    public float f1358_r;

    /* JADX INFO: renamed from: _s */
    public float f1359_s;

    /* JADX INFO: renamed from: _t */
    public float f1360_t;

    /* JADX INFO: renamed from: _u */
    public float f1361_u;

    /* JADX INFO: renamed from: _v */
    public boolean f1362_v;

    /* JADX INFO: renamed from: _w */
    public boolean f1363_w;

    /* JADX INFO: renamed from: _x */
    public Map<String, Object> f1364_x;

    /* JADX INFO: renamed from: _y */
    public String f1365_y = "0";

    /* JADX INFO: renamed from: _z */
    public String f1366_z = "0";

    /* JADX INFO: renamed from: _A */
    public String f1338_A = "0";

    /* JADX INFO: renamed from: _B */
    public String f1339_B = "0";

    /* JADX INFO: renamed from: _C */
    public String f1340_C = "0";

    /* JADX INFO: renamed from: _a */
    public final long m763_a() {
        long j = this.f1351_k;
        if (j <= 0 || j > 5000) {
            return 300L;
        }
        return j;
    }

    /* JADX INFO: renamed from: _a */
    public final String m764_a(boolean z) {
        List<Integer> list;
        List<Integer> list2;
        List<Integer> list3;
        List<Integer> list4;
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(0);
            if (m767_c()) {
                jSONArray.put(1);
            }
            if (z) {
                if (m769_d() && (list4 = this.f1347_g) != null && list4.contains(4)) {
                    jSONArray.put(2);
                }
                if (m769_d() && (list3 = this.f1347_g) != null && list3.contains(3)) {
                    jSONArray.put(3);
                }
                if (m769_d() && (list2 = this.f1347_g) != null && list2.contains(2)) {
                    jSONArray.put(4);
                }
                if (m769_d() && (list = this.f1347_g) != null && list.contains(1)) {
                    jSONArray.put(5);
                }
                if (m765_b()) {
                    if (1 == this.f1350_j) {
                        jSONArray.put(7);
                    } else {
                        jSONArray.put(6);
                    }
                }
            }
            return jSONArray.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: _b */
    public final boolean m765_b() {
        return m769_d() && this.f1349_i && _kj.m838_a("sdk_local_enhance_f_click_limit", "fClickLimit") < ((long) this.f1352_l);
    }

    /* JADX INFO: renamed from: _b */
    public final boolean m766_b(boolean z) {
        List<Integer> list;
        return z && (list = this.f1347_g) != null && list.contains(1);
    }

    /* JADX INFO: renamed from: _c */
    public final boolean m767_c() {
        int i = this.f1341_a;
        return i == 1 || i == 2;
    }

    /* JADX INFO: renamed from: _c */
    public final boolean m768_c(boolean z) {
        return z && this.f1349_i && _kj.m838_a("sdk_local_enhance_f_click_limit", "fClickLimit") < ((long) this.f1352_l);
    }

    /* JADX INFO: renamed from: _d */
    public final boolean m769_d() {
        return this.f1344_d && C1973_a.m1216_a(this.f1357_q) && _kj.m838_a("sdk_local_enhance_limit", "enhanceLimit") < ((long) this.f1345_e) && System.currentTimeMillis() - _kj.m838_a("sdk_local_enhance_last_time", "enhanceLastTime") > ((long) this.f1346_f) * 1000;
    }

    /* JADX INFO: renamed from: _d */
    public final boolean m770_d(boolean z) {
        List<Integer> list;
        return z && (list = this.f1347_g) != null && list.contains(2);
    }

    /* JADX INFO: renamed from: _a */
    public static HashMap m762_a(C1587_i c1587_i) {
        String str;
        HashMap map = new HashMap();
        if (c1587_i != null) {
            map.put("__MP_ENH__", c1587_i.f1365_y);
            map.put("__MP_ENH_REA__", c1587_i.f1366_z);
            map.put("__MP_ENH_C__", c1587_i.f1338_A);
            map.put("__MP_ENH_C_REA__", c1587_i.f1339_B);
            str = c1587_i.f1340_C;
        } else {
            map.put("__MP_ENH__", "0");
            map.put("__MP_ENH_REA__", "0");
            map.put("__MP_ENH_C__", "0");
            map.put("__MP_ENH_C_REA__", "0");
            str = "";
        }
        map.put("__MP_ENH_EXP_CT__", str);
        return map;
    }
}
