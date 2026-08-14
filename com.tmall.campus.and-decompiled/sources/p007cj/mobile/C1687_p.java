package p007cj.mobile;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: renamed from: cj.mobile._p */
/* JADX INFO: loaded from: classes.dex */
public final class C1687_p {

    /* JADX INFO: renamed from: _a */
    public String f2311_a;

    /* JADX INFO: renamed from: _b */
    public int f2312_b;

    /* JADX INFO: renamed from: _c */
    public String f2313_c;

    /* JADX INFO: renamed from: _d */
    public String f2314_d;

    /* JADX INFO: renamed from: _e */
    public List<String> f2315_e;

    /* JADX INFO: renamed from: _f */
    public String f2316_f;

    /* JADX INFO: renamed from: _g */
    public String f2317_g;

    /* JADX INFO: renamed from: _h */
    public String f2318_h;

    /* JADX INFO: renamed from: _i */
    public String f2319_i;

    /* JADX INFO: renamed from: _j */
    public String f2320_j;

    /* JADX INFO: renamed from: _k */
    public String f2321_k;

    /* JADX INFO: renamed from: _l */
    public String f2322_l;

    /* JADX INFO: renamed from: _m */
    public String f2323_m;

    /* JADX INFO: renamed from: _n */
    public String f2324_n;

    /* JADX INFO: renamed from: _o */
    public String f2325_o;

    /* JADX INFO: renamed from: _p */
    public String f2326_p;

    /* JADX INFO: renamed from: _q */
    public String f2327_q;

    /* JADX INFO: renamed from: _r */
    public String f2328_r;

    /* JADX INFO: renamed from: _s */
    public String f2329_s;

    public C1687_p() {
        this.f2312_b = -1;
    }

    public C1687_p(String str, String str2, String str3, int i, String str4, ArrayList arrayList, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f2311_a = str3;
        this.f2312_b = i;
        this.f2313_c = str4;
        this.f2314_d = PtgApiProvider.providerName;
        m1077_a(100, "");
        this.f2315_e = arrayList;
        this.f2316_f = m1077_a(150, str5);
        this.f2317_g = m1077_a(200, str6);
        this.f2318_h = m1077_a(100, "");
        this.f2319_i = str7;
        this.f2320_j = str8;
        this.f2321_k = m1077_a(100, str9);
        this.f2322_l = str10;
        this.f2323_m = m1077_a(100, str11);
        this.f2324_n = "";
        this.f2326_p = str;
        this.f2325_o = str2;
    }

    /* JADX INFO: renamed from: _a */
    public static String m1077_a(int i, String str) {
        return !TextUtils.isEmpty(str) ? str.length() > i ? str.substring(0, i) : str : "";
    }

    /* JADX INFO: renamed from: _a */
    public final JSONObject m1078_a() {
        JSONObject jSONObject = new JSONObject();
        try {
            Object obj = this.f2326_p;
            Object obj2 = "";
            if (obj == null) {
                obj = "";
            }
            jSONObject.put("adId", obj);
            Object obj3 = this.f2325_o;
            if (obj3 == null) {
                obj3 = "";
            }
            jSONObject.put("consumerAdId", obj3);
            Object obj4 = this.f2311_a;
            if (obj4 == null) {
                obj4 = "";
            }
            jSONObject.put("slotId", obj4);
            jSONObject.put("slotType", this.f2312_b);
            Object obj5 = this.f2313_c;
            if (obj5 == null) {
                obj5 = "";
            }
            jSONObject.put("consumerSlotId", obj5);
            Object obj6 = this.f2314_d;
            if (obj6 == null) {
                obj6 = "";
            }
            jSONObject.put("consumerType", obj6);
            Object obj7 = this.f2316_f;
            if (obj7 == null) {
                obj7 = "";
            }
            jSONObject.put("title", obj7);
            Object obj8 = this.f2317_g;
            if (obj8 == null) {
                obj8 = "";
            }
            jSONObject.put("desc", obj8);
            JSONArray jSONArray = new JSONArray();
            List<String> list = this.f2315_e;
            if (list != null && !list.isEmpty()) {
                for (String str : this.f2315_e) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONArray.put(str);
                    }
                }
            }
            jSONObject.put("imgList", jSONArray);
            Object obj9 = this.f2324_n;
            if (obj9 == null) {
                obj9 = "";
            }
            jSONObject.put("industryId", obj9);
            Object obj10 = this.f2319_i;
            if (obj10 == null) {
                obj10 = "";
            }
            jSONObject.put("landingPageUrl", obj10);
            Object obj11 = this.f2320_j;
            if (obj11 == null) {
                obj11 = "";
            }
            jSONObject.put("deeplink", obj11);
            Object obj12 = this.f2318_h;
            if (obj12 == null) {
                obj12 = "";
            }
            jSONObject.put("source", obj12);
            Object obj13 = this.f2321_k;
            if (obj13 == null) {
                obj13 = "";
            }
            jSONObject.put("appName", obj13);
            Object obj14 = this.f2323_m;
            if (obj14 == null) {
                obj14 = "";
            }
            jSONObject.put("appPackageName", obj14);
            Object obj15 = this.f2322_l;
            if (obj15 == null) {
                obj15 = "";
            }
            jSONObject.put("appDownloadUrl", obj15);
            jSONObject.put("mediaId", PtgAdSdk.getConfig().getMediaId());
            Object obj16 = this.f2327_q;
            if (obj16 == null) {
                obj16 = "";
            }
            jSONObject.put("blockTarget", obj16);
            Object obj17 = this.f2328_r;
            if (obj17 == null) {
                obj17 = "";
            }
            jSONObject.put("blockKeyword", obj17);
            Object obj18 = this.f2329_s;
            if (obj18 != null) {
                obj2 = obj18;
            }
            jSONObject.put("whiteKeyword", obj2);
            jSONObject.put("policyVersion", PtgAdSdk.getConfig().getPolicyVersion());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
