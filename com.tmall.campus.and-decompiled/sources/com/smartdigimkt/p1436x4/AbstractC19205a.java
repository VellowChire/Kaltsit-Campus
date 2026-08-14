package com.smartdigimkt.p1436x4;

import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.p215e.C5273l;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.meishu.sdk.platform.gdt.GDTConstants;
import com.smartdigimkt.p1304c3.C17613c;
import com.smartdigimkt.p1430w4.C19183c;
import com.smartdigimkt.p1430w4.C19185e;
import com.smartdigimkt.p1430w4.C19186f;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMAdConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.x4.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19205a {

    /* JADX INFO: renamed from: a */
    public static final String[] f70790a = {"unit_id", "unitid", "slot_id", "placement_id", "zone_id", "ad_place_id", "position_id", GDTConstants.POS_ID, "placement_name", "spot_id", "ad_tag", MediationConstant.EXTRA_ADID, "plid", "space_id", "location", "tagid", "adslot_id", ATAdConst.NETWORK_REQUEST_PARAMS_KEY.INSTANCE_ID, "pid"};

    /* JADX INFO: renamed from: a */
    public static ArrayList m78167a(C19185e c19185e, JSONArray jSONArray, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                if (jSONObject != null) {
                    C19186f c19186fM78166a = m78166a(i2, i, jSONObject, c19185e);
                    if (c19186fM78166a.f70748r <= 0.0d) {
                        double d = c19185e.f70720s;
                        if (d > 0.0d) {
                            c19186fM78166a.f70748r = d;
                        }
                    }
                    arrayList.add(c19186fM78166a);
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static C19186f m78166a(int i, int i2, JSONObject jSONObject, C19185e c19185e) {
        JSONArray jSONArrayOptJSONArray;
        int i3 = (i2 == 0 || i2 == 4 || i2 == 8) ? 0 : 1;
        C19186f c19186f = new C19186f(i);
        c19186f.f70744n = i2;
        c19186f.f70737g = i3;
        if (!jSONObject.isNull(C4813k.f14622D)) {
            jSONObject.optString(C4813k.f14622D);
        }
        if (!jSONObject.isNull(C4813k.f14619A)) {
            jSONObject.optInt(C4813k.f14619A);
        }
        if (!jSONObject.isNull(C4813k.f14620B)) {
            jSONObject.optInt(C4813k.f14620B);
        }
        if (jSONObject.isNull("nw_firm_id")) {
            c19186f.f70732b = -1;
        } else {
            c19186f.f70732b = jSONObject.optInt("nw_firm_id");
        }
        if (jSONObject.isNull("content")) {
            c19186f.f70734d = "";
            c19186f.f70735e = new HashMap();
        } else {
            String strOptString = jSONObject.optString("content");
            LinkedHashMap linkedHashMapM78328a = AbstractC19247k.m78328a(strOptString);
            c19186f.f70734d = strOptString;
            c19186f.f70735e = linkedHashMapM78328a;
            String str = c19185e.f70706e;
            try {
                int i4 = c19186f.f70744n;
                if (i4 != 3 && i4 != 7) {
                    String[] strArr = f70790a;
                    for (int i5 = 0; i5 < 19; i5++) {
                        if (!TextUtils.isEmpty((String) AbstractC19247k.m78325a(linkedHashMapM78328a, strArr[i5], ""))) {
                            break;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        if (jSONObject.isNull(C4813k.f14752z)) {
            c19186f.f70733c = "";
        } else {
            c19186f.f70733c = jSONObject.optString(C4813k.f14752z);
        }
        if (!jSONObject.isNull(C4813k.f14623E)) {
            jSONObject.optString(C4813k.f14623E);
        }
        if (!jSONObject.isNull(C4813k.f14750x)) {
            jSONObject.optInt(C4813k.f14750x);
        }
        if (!jSONObject.isNull(C4813k.f14748v)) {
            jSONObject.optInt(C4813k.f14748v);
        }
        if (!jSONObject.isNull(C4813k.f14749w)) {
            jSONObject.optInt(C4813k.f14749w);
        }
        if (!jSONObject.isNull(C4813k.f14624F)) {
            jSONObject.optLong(C4813k.f14624F);
        }
        if (jSONObject.isNull("unit_id")) {
            c19186f.f70741k = "";
        } else {
            c19186f.f70741k = jSONObject.optString("unit_id");
        }
        if (jSONObject.isNull("ecpm")) {
            c19186f.f70736f = 0.0d;
        } else {
            c19186f.f70736f = jSONObject.optDouble("ecpm", 0.0d);
        }
        if (!jSONObject.isNull(C4813k.f14627I)) {
            jSONObject.optInt(C4813k.f14627I);
        }
        if (!jSONObject.isNull(C4813k.f14629K)) {
            jSONObject.optString(C4813k.f14629K);
        }
        if (!jSONObject.isNull(C4813k.f14630L)) {
            jSONObject.optInt(C4813k.f14630L);
        }
        if (!jSONObject.isNull(C4813k.f14631M)) {
            jSONObject.optInt(C4813k.f14631M);
        }
        if (jSONObject.isNull("payload")) {
            c19186f.f70738h = "";
        } else {
            c19186f.f70738h = jSONObject.optString("payload");
        }
        if (jSONObject.isNull("error")) {
            c19186f.f70739i = "";
        } else {
            c19186f.f70739i = jSONObject.optString("error");
        }
        if (!jSONObject.isNull(C4813k.f14632N)) {
            jSONObject.optLong(C4813k.f14632N);
        }
        if (!jSONObject.isNull(C4813k.f14633O)) {
            jSONObject.optLong(C4813k.f14633O);
        }
        if (!jSONObject.isNull(C4813k.f14634P)) {
            jSONObject.optLong(C4813k.f14634P);
        }
        if (jSONObject.isNull(C4813k.f14684am)) {
            c19186f.f70740j = i3 ^ 1;
        } else {
            c19186f.f70740j = jSONObject.optInt(C4813k.f14684am);
        }
        if (!jSONObject.isNull(C4813k.f14635Q)) {
            jSONObject.optInt(C4813k.f14635Q);
        }
        if (!jSONObject.isNull(C4813k.f14636R)) {
            jSONObject.optInt(C4813k.f14636R);
        }
        if (!jSONObject.isNull(C4813k.f14637S)) {
            jSONObject.optInt(C4813k.f14637S);
        }
        if (jSONObject.isNull(C4813k.f14638T)) {
            c19186f.f70742l = "publisher_defined";
        } else {
            c19186f.f70742l = jSONObject.optString(C4813k.f14638T);
        }
        if (!jSONObject.isNull(C4813k.f14639U)) {
            jSONObject.optLong(C4813k.f14639U);
        }
        if (!jSONObject.isNull(C4813k.f14640V)) {
            jSONObject.optLong(C4813k.f14640V);
        }
        if (!jSONObject.isNull(C4813k.f14641W)) {
            jSONObject.optDouble(C4813k.f14641W, 0.0d);
        }
        if (!jSONObject.isNull(C4813k.f14642X)) {
            jSONObject.optInt(C4813k.f14642X);
        }
        if (!jSONObject.isNull(C4813k.f14643Y)) {
            jSONObject.optInt(C4813k.f14643Y);
        }
        if (jSONObject.isNull(C4813k.f14644Z)) {
            c19186f.f70743m = 2;
        } else {
            c19186f.f70743m = jSONObject.optInt(C4813k.f14644Z);
        }
        if (!jSONObject.isNull(C4813k.f14672aa)) {
            jSONObject.optInt(C4813k.f14672aa);
        }
        if (!jSONObject.isNull("s2s_sw")) {
            jSONObject.optInt("s2s_sw");
        }
        if (!jSONObject.isNull(C4813k.f14673ab)) {
            jSONObject.optInt(C4813k.f14673ab);
        }
        if (!jSONObject.isNull(C4813k.f14674ac)) {
            jSONObject.optInt(C4813k.f14674ac);
        }
        if (jSONObject.isNull(C4813k.f14676ae)) {
            c19186f.f70746p = 1;
        } else {
            c19186f.f70746p = jSONObject.optInt(C4813k.f14676ae);
        }
        if (jSONObject.isNull(C4813k.f14679ah)) {
            c19186f.f70747q = "";
        } else {
            c19186f.f70747q = jSONObject.optString(C4813k.f14679ah);
        }
        if (i2 == 7) {
            C17613c.m76582a(C19229g.m78213f().m78225d()).m76580a(c19186f.f70741k, c19186f.f70747q);
        }
        if (!jSONObject.isNull(C4813k.f14677af)) {
            jSONObject.optInt(C4813k.f14677af);
        }
        if (!jSONObject.isNull(C4813k.f14680ai)) {
            jSONObject.optInt(C4813k.f14680ai, -1);
        }
        SDMAdConst.CURRENCY currency = SDMAdConst.CURRENCY.RMB;
        if (!jSONObject.isNull(C4813k.f14681aj)) {
            jSONObject.optInt(C4813k.f14681aj, 0);
        }
        if (jSONObject.isNull("bid_floor")) {
            c19186f.f70748r = 0.0d;
        } else {
            c19186f.f70748r = jSONObject.optDouble("bid_floor", 0.0d);
        }
        if (!jSONObject.isNull(C4813k.f14686ao)) {
            jSONObject.optInt(C4813k.f14686ao, -1);
        }
        if (jSONObject.isNull(C4813k.f14687ap)) {
            c19186f.f70749s = c19186f.f70736f;
        } else {
            c19186f.f70749s = jSONObject.optDouble(C4813k.f14687ap, c19186f.f70736f);
        }
        if (!jSONObject.isNull(C4813k.f14688aq)) {
            jSONObject.optString(C4813k.f14688aq, C4559i.k.f11438b);
        }
        if (!jSONObject.isNull(C4813k.f14689ar)) {
            jSONObject.optInt(C4813k.f14689ar, 2);
        }
        if (!jSONObject.isNull(C4813k.f14690as)) {
            jSONObject.optInt(C4813k.f14690as);
        }
        if (!jSONObject.isNull(C4813k.f14691at)) {
            jSONObject.optInt(C4813k.f14691at, 2);
        }
        if (jSONObject.has(C4813k.f14692au)) {
            jSONObject.optString(C4813k.f14692au);
        }
        jSONObject.optLong(C4813k.f14693av, 15000L);
        if (!jSONObject.isNull(C5273l.a.f18702ar) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(C5273l.a.f18702ar)) != null && jSONArrayOptJSONArray.length() > 0) {
            try {
                int[] iArr = new int[jSONArrayOptJSONArray.length()];
                for (int i6 = 0; i6 < jSONArrayOptJSONArray.length(); i6++) {
                    iArr[i6] = jSONArrayOptJSONArray.getInt(i6);
                }
            } catch (Exception unused2) {
            }
        }
        c19186f.f70750t = jSONObject.optInt(C4813k.f14694aw, 1);
        c19186f.f70751u = jSONObject.optInt(C4813k.f14695ax, 1);
        if (!jSONObject.isNull(C4813k.f14696ay)) {
            jSONObject.optJSONArray(C4813k.f14696ay);
        }
        if (!jSONObject.isNull(C4813k.f14697az)) {
            jSONObject.optInt(C4813k.f14697az);
        }
        if (!jSONObject.isNull("ad_s_reqf_mode")) {
            jSONObject.optInt("ad_s_reqf_mode");
        }
        c19186f.f70752v = jSONObject.optInt("unit_type", 0);
        jSONObject.optInt(C4813k.f14648aC, 0);
        jSONObject.optInt("network_id");
        jSONObject.optInt(C4813k.f14650aE, 2);
        c19186f.f70753w = jSONObject.optDouble(C4813k.f14660aO, 0.0d);
        jSONObject.optDouble(C4813k.f14661aP, 0.0d);
        jSONObject.optJSONObject(C4813k.f14662aQ);
        c19186f.f70754x = jSONObject.optInt(C4813k.f14663aR);
        jSONObject.optInt(C4813k.f14664aS, 1);
        C19183c c19183c = c19185e.f70726y;
        if (c19183c != null) {
            C19183c c19183c2 = new C19183c();
            c19183c2.f70695e = c19183c.f70695e;
            c19183c2.f70694d = c19183c.f70694d;
            c19183c2.f70691a = c19183c.f70691a;
            String strOptString2 = jSONObject.optString(C4813k.f14665aT);
            if (!TextUtils.isEmpty(strOptString2)) {
                c19183c2.f70692b = strOptString2;
            }
            String strOptString3 = jSONObject.optString(C4813k.f14666aU);
            if (!TextUtils.isEmpty(strOptString3)) {
                c19183c2.f70696f = strOptString3;
            }
            c19186f.f70730C = c19183c2;
        }
        c19186f.f70729B = jSONObject.optDouble(C4813k.f14667aV, 0.0d);
        jSONObject.optInt(C4813k.f14668aW, 2);
        jSONObject.optLong(C4813k.f14670aY, 500L);
        jSONObject.optInt(C4813k.f14703ba, 0);
        jSONObject.optLong(C4813k.f14704bb, 0L);
        jSONObject.optInt(C4813k.f14710bh);
        jSONObject.optLong(C4813k.f14711bi);
        c19186f.f70756z = jSONObject.optLong(C4813k.f14712bj);
        c19186f.f70755y = jSONObject.optDouble(C4813k.f14713bk, 0.0d);
        jSONObject.optInt(C4813k.f14714bl, 2);
        jSONObject.optInt(C4813k.f14715bm, 2);
        jSONObject.optInt(C4813k.f14716bn, 0);
        JSONObject jSONObject2 = c19185e.f70727z;
        if (jSONObject2 != null) {
            jSONObject2.optString(C4813k.f14717bo, "");
        }
        c19186f.f70728A = jSONObject.optInt(C4813k.f14718bp, 2);
        jSONObject.optInt(C4813k.f14719bq, 1);
        jSONObject.optInt(C4813k.f14720br, 2);
        return c19186f;
    }
}
