package com.anythink.core.p215e;

import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATCustomAdapterConfig;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p121h.C4602aa;
import com.anythink.core.common.p121h.C4617ap;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4670l;
import com.anythink.core.common.p121h.C4675q;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p215e.C5273l;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.meishu.sdk.platform.gdt.GDTConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C5282u {

    /* JADX INFO: renamed from: a */
    private static final String[] f18858a = {"unit_id", "unitid", "slot_id", "placement_id", "zone_id", "ad_place_id", "position_id", GDTConstants.POS_ID, "placement_name", "spot_id", "ad_tag", MediationConstant.EXTRA_ADID, "plid", "space_id", "location", "tagid", "adslot_id", ATAdConst.NETWORK_REQUEST_PARAMS_KEY.INSTANCE_ID, "pid"};

    /* JADX INFO: renamed from: a */
    private static String m15795a(String str, C4652bx c4652bx) {
        try {
            int iM9830y = c4652bx.m9830y();
            if (iM9830y == 3 || iM9830y == 7 || c4652bx.m9795n() == 35) {
                return str;
            }
            Map<String, Object> mapM9814s = c4652bx.m9814s();
            for (String str2 : f18858a) {
                String strM14646a = C5202p.m14646a(mapM9814s, str2, "");
                if (!TextUtils.isEmpty(strM14646a)) {
                    return strM14646a;
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static void m15800a(C5273l c5273l, Map<String, C4652bx> map, List<C4652bx> list) {
        m15801a(c5273l, map, list, c5273l.m15677ax(), 0, 1);
        m15801a(c5273l, map, list, c5273l.m15678ay(), 0, 6);
        m15801a(c5273l, map, list, c5273l.m15679az(), 1, 3);
        m15801a(c5273l, map, list, c5273l.m15623Y(), 3, 4);
        m15801a(c5273l, map, list, c5273l.m15631aA(), 2, 2);
        m15801a(c5273l, map, list, c5273l.m15613O(), 6, 11);
        m15801a(c5273l, map, list, c5273l.m15637aG(), 7, 8);
        m15801a(c5273l, map, list, c5273l.m15638aH(), 3, 5);
        m15801a(c5273l, map, list, c5273l.m15608J(), 8, 10);
        m15801a(c5273l, map, list, c5273l.m15711bs(), 2, 12);
        m15801a(c5273l, map, list, c5273l.m15712bt(), 1, 13);
    }

    /* JADX INFO: renamed from: a */
    private static void m15801a(C5273l c5273l, Map<String, C4652bx> map, List<C4652bx> list, JSONArray jSONArray, int i, int i2) {
        try {
            C4675q c4675qM15697be = c5273l.m15697be();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    C4652bx c4652bxM15794a = m15794a(i2, i, jSONObjectOptJSONObject, c5273l);
                    map.put(c4652bxM15794a.m9576G(), c4652bxM15794a);
                    if (c4652bxM15794a.m9795n() == 35) {
                        list.add(c4652bxM15794a);
                    }
                    m15799a(c5273l, c4652bxM15794a);
                    if (c4675qM15697be != null && c4652bxM15794a.m9795n() == 2) {
                        if (i == 0) {
                            c4675qM15697be.f13482a = true;
                        }
                        if (i == 1) {
                            c4675qM15697be.f13483b = true;
                        }
                    }
                    if (c5273l.m15706bn() == null && c4652bxM15794a.m9827w() && c4652bxM15794a.m9713ba() == 1) {
                        c5273l.m15630a(Boolean.TRUE);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m15799a(C5273l c5273l, C4652bx c4652bx) {
        if (c4652bx.m9695az() > 0.0d || c5273l == null) {
            return;
        }
        double dM15641aK = c5273l.m15641aK();
        if (dM15641aK > 0.0d) {
            c4652bx.m9746d(dM15641aK);
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<C4652bx> m15796a(C5273l c5273l) {
        List<C4652bx> listM15798a = m15798a(c5273l, c5273l.m15679az(), 1, 3);
        List<C4652bx> listM15798a2 = m15798a(c5273l, c5273l.m15623Y(), 3, 4);
        List<C4652bx> listM15798a3 = m15798a(c5273l, c5273l.m15631aA(), 2, 2);
        List<C4652bx> listM15798a4 = m15798a(c5273l, c5273l.m15613O(), 6, 11);
        List<C4652bx> listM15798a5 = m15798a(c5273l, c5273l.m15637aG(), 7, 8);
        List<C4652bx> listM15798a6 = m15798a(c5273l, c5273l.m15638aH(), 3, 5);
        listM15798a.addAll(listM15798a2);
        listM15798a.addAll(listM15798a3);
        listM15798a.addAll(listM15798a4);
        listM15798a.addAll(listM15798a5);
        listM15798a.addAll(listM15798a6);
        return listM15798a;
    }

    /* JADX INFO: renamed from: b */
    public static List<C4652bx> m15803b(C5273l c5273l) {
        List<C4652bx> listM15798a = m15798a(c5273l, c5273l.m15677ax(), 0, 1);
        listM15798a.addAll(m15798a(c5273l, c5273l.m15678ay(), 4, 6));
        Collections.sort(listM15798a);
        return listM15798a;
    }

    /* JADX INFO: renamed from: c */
    public static List<C4652bx> m15804c(C5273l c5273l) {
        return m15798a(c5273l, c5273l.m15608J(), 8, 10);
    }

    /* JADX INFO: renamed from: a */
    public static List<C4652bx> m15797a(C5273l c5273l, JSONArray jSONArray) {
        return m15798a(c5273l, jSONArray, 3, 4);
    }

    /* JADX INFO: renamed from: d */
    public static List<C4652bx> m15805d(C5273l c5273l) {
        return m15798a(c5273l, c5273l.m15711bs(), 2, 12);
    }

    /* JADX INFO: renamed from: e */
    public static List<C4652bx> m15806e(C5273l c5273l) {
        return m15798a(c5273l, c5273l.m15712bt(), 1, 13);
    }

    /* JADX INFO: renamed from: a */
    private static List<C4652bx> m15798a(C5273l c5273l, JSONArray jSONArray, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                if (jSONObject != null) {
                    C4652bx c4652bxM15794a = m15794a(i2, i, jSONObject, c5273l);
                    m15799a(c5273l, c4652bxM15794a);
                    arrayList.add(c4652bxM15794a);
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static C4652bx m15794a(int i, int i2, JSONObject jSONObject, C5273l c5273l) {
        String str;
        long j;
        int i3;
        C4602aa c4602aaM8821a;
        ATCustomAdapterConfig aTCustomAdapterConfigM8288b;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        int i4 = (i2 == 0 || i2 == 4 || i2 == 8) ? 0 : 1;
        C4652bx c4652bx = new C4652bx(i);
        c4652bx.m9775i(i2);
        c4652bx.m9770h(i4);
        if (jSONObject.isNull(C4813k.f14622D)) {
            c4652bx.m9743c("");
        } else {
            c4652bx.m9743c(jSONObject.optString(C4813k.f14622D));
        }
        if (jSONObject.isNull(C4813k.f14619A)) {
            c4652bx.m9759f(-1);
        } else {
            c4652bx.m9759f(jSONObject.optInt(C4813k.f14619A));
        }
        if (jSONObject.isNull(C4813k.f14620B)) {
            c4652bx.m9765g(-1);
        } else {
            c4652bx.m9765g(jSONObject.optInt(C4813k.f14620B));
        }
        if (jSONObject.isNull("nw_firm_id")) {
            c4652bx.m9753e(-1);
        } else {
            c4652bx.m9753e(jSONObject.optInt("nw_firm_id"));
        }
        if (jSONObject.isNull("content")) {
            c4652bx.m9700b("");
            c4652bx.m9631a(new HashMap());
        } else {
            String strOptString = jSONObject.optString("content");
            Map<String, Object> mapM14669c = C5202p.m14669c(strOptString);
            if (c4652bx.m9795n() == 22 && C5202p.m14642a(mapM14669c, "unit_type", 0) == 1) {
                mapM14669c.put("render_type", 1);
            }
            c4652bx.m9700b(strOptString);
            c4652bx.m9631a(mapM14669c);
            c4652bx.m9786k(m15795a(c5273l.m15725i(), c4652bx));
        }
        if (jSONObject.isNull(C4813k.f14752z)) {
            c4652bx.m9630a("");
        } else {
            c4652bx.m9630a(jSONObject.optString(C4813k.f14752z));
        }
        if (jSONObject.isNull(C4813k.f14623E)) {
            c4652bx.m9755e("unknown");
        } else {
            c4652bx.m9755e(jSONObject.optString(C4813k.f14623E));
        }
        if (jSONObject.isNull(C4813k.f14750x)) {
            c4652bx.m9766g(0L);
        } else {
            c4652bx.m9766g(jSONObject.optInt(C4813k.f14750x));
        }
        if (jSONObject.isNull(C4813k.f14748v)) {
            c4652bx.m9771h(0L);
        } else {
            c4652bx.m9771h(jSONObject.optInt(C4813k.f14748v));
        }
        if (jSONObject.isNull(C4813k.f14749w)) {
            c4652bx.m9788l(1);
        } else {
            c4652bx.m9788l(jSONObject.optInt(C4813k.f14749w));
        }
        if (jSONObject.isNull(C4813k.f14624F)) {
            c4652bx.m9776i(-1L);
        } else {
            c4652bx.m9776i(jSONObject.optLong(C4813k.f14624F));
        }
        if (jSONObject.isNull("unit_id")) {
            c4652bx.m9761f("");
        } else {
            c4652bx.m9761f(jSONObject.optString("unit_id"));
        }
        if (jSONObject.isNull("ecpm")) {
            c4652bx.m9697b(0.0d);
            str = "unit_type";
        } else {
            str = "unit_type";
            c4652bx.m9697b(jSONObject.optDouble("ecpm", 0.0d));
        }
        if (jSONObject.isNull(C4813k.f14627I)) {
            c4652bx.m9781j(2000L);
        } else {
            c4652bx.m9781j(jSONObject.optInt(C4813k.f14627I));
        }
        if (jSONObject.isNull(C4813k.f14629K)) {
            c4652bx.m9767g("");
        } else {
            c4652bx.m9767g(jSONObject.optString(C4813k.f14629K));
        }
        if (jSONObject.isNull(C4813k.f14630L)) {
            c4652bx.m9792m(0);
        } else {
            c4652bx.m9792m(jSONObject.optInt(C4813k.f14630L));
        }
        if (jSONObject.isNull(C4813k.f14631M)) {
            c4652bx.m9796n(3000);
        } else {
            c4652bx.m9796n(jSONObject.optInt(C4813k.f14631M));
        }
        if (jSONObject.isNull("payload")) {
            c4652bx.m9772h("");
        } else {
            c4652bx.m9772h(jSONObject.optString("payload"));
        }
        if (jSONObject.isNull("error")) {
            c4652bx.m9777i("");
        } else {
            c4652bx.m9777i(jSONObject.optString("error"));
        }
        if (jSONObject.isNull(C4813k.f14632N)) {
            c4652bx.m9785k(C4598c.f12292a);
        } else {
            c4652bx.m9785k(jSONObject.optLong(C4813k.f14632N));
        }
        if (jSONObject.isNull(C4813k.f14633O)) {
            c4652bx.m9789l(-1L);
        } else {
            c4652bx.m9789l(jSONObject.optLong(C4813k.f14633O));
        }
        if (jSONObject.isNull(C4813k.f14634P)) {
            c4652bx.m9760f(C4598c.f12292a);
        } else {
            c4652bx.m9760f(jSONObject.optLong(C4813k.f14634P));
        }
        if (jSONObject.isNull(C4813k.f14684am)) {
            c4652bx.m9784k(i4 ^ 1);
        } else {
            c4652bx.m9784k(jSONObject.optInt(C4813k.f14684am));
        }
        if (jSONObject.isNull(C4813k.f14635Q)) {
            c4652bx.m9800o(1);
        } else {
            c4652bx.m9800o(jSONObject.optInt(C4813k.f14635Q));
        }
        if (jSONObject.isNull(C4813k.f14636R)) {
            c4652bx.m9804p(1);
        } else {
            c4652bx.m9804p(jSONObject.optInt(C4813k.f14636R));
        }
        if (jSONObject.isNull(C4813k.f14637S)) {
            c4652bx.m9808q(-1);
        } else {
            c4652bx.m9808q(jSONObject.optInt(C4813k.f14637S));
        }
        if (jSONObject.isNull(C4813k.f14638T)) {
            c4652bx.m9782j("publisher_defined");
        } else {
            c4652bx.m9782j(jSONObject.optString(C4813k.f14638T));
        }
        if (jSONObject.isNull(C4813k.f14639U)) {
            j = 0;
            c4652bx.m9793m(0L);
        } else {
            j = 0;
            c4652bx.m9793m(jSONObject.optLong(C4813k.f14639U));
        }
        if (jSONObject.isNull(C4813k.f14640V)) {
            c4652bx.m9797n(j);
        } else {
            c4652bx.m9797n(jSONObject.optLong(C4813k.f14640V));
        }
        if (jSONObject.isNull(C4813k.f14641W)) {
            c4652bx.m9740c(0.0d);
        } else {
            c4652bx.m9740c(jSONObject.optDouble(C4813k.f14641W, 0.0d));
        }
        if (jSONObject.isNull(C4813k.f14642X)) {
            c4652bx.m9812r(1);
        } else {
            c4652bx.m9812r(jSONObject.optInt(C4813k.f14642X));
        }
        if (jSONObject.isNull(C4813k.f14643Y)) {
            c4652bx.m9815s(1);
        } else {
            c4652bx.m9815s(jSONObject.optInt(C4813k.f14643Y));
        }
        if (jSONObject.isNull(C4813k.f14644Z)) {
            c4652bx.m9818t(2);
        } else {
            c4652bx.m9818t(jSONObject.optInt(C4813k.f14644Z));
        }
        if (jSONObject.isNull(C4813k.f14672aa)) {
            c4652bx.m9780j(1);
        } else {
            c4652bx.m9780j(jSONObject.optInt(C4813k.f14672aa));
        }
        if (jSONObject.isNull("s2s_sw")) {
            c4652bx.m9821u(2);
        } else {
            c4652bx.m9821u(jSONObject.optInt("s2s_sw"));
        }
        if (jSONObject.isNull(C4813k.f14673ab)) {
            c4652bx.m9826w(2);
        } else {
            c4652bx.m9826w(jSONObject.optInt(C4813k.f14673ab));
        }
        if (jSONObject.isNull(C4813k.f14674ac)) {
            c4652bx.m9824v(0);
        } else {
            c4652bx.m9824v(jSONObject.optInt(C4813k.f14674ac));
        }
        if (jSONObject.isNull(C4813k.f14676ae)) {
            c4652bx.m9829x(1);
        } else {
            c4652bx.m9829x(jSONObject.optInt(C4813k.f14676ae));
        }
        if (jSONObject.isNull(C4813k.f14679ah)) {
            c4652bx.m9790l("");
        } else {
            c4652bx.m9790l(jSONObject.optString(C4813k.f14679ah));
        }
        if (jSONObject.isNull(C4813k.f14677af)) {
            c4652bx.m9831y(2);
        } else {
            c4652bx.m9831y(jSONObject.optInt(C4813k.f14677af));
        }
        if (jSONObject.isNull("ad_type")) {
            i3 = -1;
            c4652bx.m9833z(-1);
        } else {
            i3 = -1;
            c4652bx.m9833z(jSONObject.optInt("ad_type", -1));
        }
        if (jSONObject.isNull(C4813k.f14680ai)) {
            c4652bx.m9565A(i3);
        } else {
            c4652bx.m9565A(jSONObject.optInt(C4813k.f14680ai, i3));
        }
        if (c4652bx.m9830y() == 2 && c4652bx.m9795n() == 22) {
            c4652bx.m9620a(ATAdConst.CURRENCY.RMB_CENT);
        } else {
            c4652bx.m9620a(ATAdConst.CURRENCY.USD);
        }
        if (jSONObject.isNull(C4813k.f14681aj)) {
            c4652bx.m9579H(0);
        } else {
            c4652bx.m9579H(jSONObject.optInt(C4813k.f14681aj, 0));
        }
        if (jSONObject.isNull("bid_floor")) {
            c4652bx.m9746d(0.0d);
        } else {
            c4652bx.m9746d(jSONObject.optDouble("bid_floor", 0.0d));
        }
        if (jSONObject.isNull(C4813k.f14686ao)) {
            c4652bx.m9581I(-1);
        } else {
            c4652bx.m9581I(jSONObject.optInt(C4813k.f14686ao, -1));
        }
        if (jSONObject.isNull(C4813k.f14687ap)) {
            c4652bx.m9752e(c4652bx.m9584K());
        } else {
            c4652bx.m9752e(jSONObject.optDouble(C4813k.f14687ap, c4652bx.m9584K()));
        }
        if (jSONObject.isNull(C4813k.f14688aq)) {
            c4652bx.m9798n(C4559i.k.f11438b);
        } else {
            c4652bx.m9798n(jSONObject.optString(C4813k.f14688aq, C4559i.k.f11438b));
        }
        if (jSONObject.isNull(C4813k.f14689ar)) {
            c4652bx.m9583J(2);
        } else {
            c4652bx.m9583J(jSONObject.optInt(C4813k.f14689ar, 2));
        }
        if (jSONObject.isNull(C4813k.f14690as)) {
            c4652bx.m9589M(1);
        } else {
            c4652bx.m9589M(jSONObject.optInt(C4813k.f14690as));
        }
        if (jSONObject.isNull(C4813k.f14691at)) {
            c4652bx.m9591N(2);
        } else {
            c4652bx.m9591N(jSONObject.optInt(C4813k.f14691at, 2));
        }
        if (!jSONObject.has(C4813k.f14692au)) {
            c4652bx.m9802o("TopOn");
        } else {
            c4652bx.m9802o(jSONObject.optString(C4813k.f14692au));
        }
        c4652bx.m9805p(jSONObject.optLong(C4813k.f14693av, 15000L));
        int[] iArr = null;
        if (!jSONObject.isNull(C5273l.a.f18702ar) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(C5273l.a.f18702ar)) != null && jSONArrayOptJSONArray.length() > 0) {
            try {
                iArr = new int[jSONArrayOptJSONArray.length()];
                for (int i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                    iArr[i5] = jSONArrayOptJSONArray.getInt(i5);
                }
            } catch (Exception unused) {
            }
        }
        c4652bx.m9634a(iArr);
        c4652bx.m9593O(jSONObject.optInt(C4813k.f14694aw, 1));
        c4652bx.m9595P(jSONObject.optInt(C4813k.f14695ax, 1));
        if (!jSONObject.isNull(C4813k.f14696ay)) {
            c4652bx.m9632a(jSONObject.optJSONArray(C4813k.f14696ay));
        }
        if (!jSONObject.isNull(C4813k.f14697az)) {
            c4652bx.m9597Q(jSONObject.optInt(C4813k.f14697az));
        }
        if (!jSONObject.isNull("ad_s_reqf_mode")) {
            c4652bx.m9599R(jSONObject.optInt("ad_s_reqf_mode"));
        }
        c4652bx.m9603T(jSONObject.optInt(str, 0));
        c4652bx.m9605U(jSONObject.optInt(C4813k.f14648aC, 0));
        c4652bx.m9601S(jSONObject.optInt("network_id"));
        c4652bx.m9607V(jSONObject.optInt(C4813k.f14650aE, 2));
        c4652bx.m9769h(jSONObject.optDouble(C4813k.f14660aO, 0.0d));
        c4652bx.m9764g(jSONObject.optDouble(C4813k.f14661aP, 0.0d));
        c4652bx.m9633a(jSONObject.optJSONObject(C4813k.f14662aQ));
        c4652bx.m9609W(jSONObject.optInt(C4813k.f14663aR));
        c4652bx.m9610X(jSONObject.optInt(C4813k.f14664aS, 1));
        C4617ap c4617apM15701bi = c5273l.m15701bi();
        if (c4617apM15701bi != null) {
            C4617ap c4617ap = new C4617ap();
            c4617ap.m9060b(c4617apM15701bi.m9066e());
            c4617ap.m9057a(c4617apM15701bi.m9064d());
            c4617ap.m9058a(c4617apM15701bi.m9056a());
            String strOptString2 = jSONObject.optString(C4813k.f14665aT);
            if (!TextUtils.isEmpty(strOptString2)) {
                c4617ap.m9061b(strOptString2);
            }
            String strOptString3 = jSONObject.optString(C4813k.f14666aU);
            if (!TextUtils.isEmpty(strOptString3)) {
                c4617ap.m9065d(strOptString3);
            }
            c4652bx.m9627a(c4617ap);
        }
        c4652bx.m9617a(jSONObject.optDouble(C4813k.f14667aV, 0.0d));
        c4652bx.m9613Y(jSONObject.optInt(C4813k.f14668aW, 2));
        c4652bx.m9615Z(jSONObject.optInt(C4813k.f14669aX, 1));
        c4652bx.m9809q(jSONObject.optLong(C4813k.f14670aY, 500L));
        String strOptString4 = jSONObject.optString(C4813k.f14671aZ);
        if (!TextUtils.isEmpty(strOptString4)) {
            try {
                c4602aaM8821a = C4602aa.m8821a(strOptString4);
            } catch (Throwable unused2) {
            }
        } else {
            c4602aaM8821a = c4652bx.m9795n() == 2 ? C4602aa.m8820a() : null;
        }
        c4652bx.m9624a(c4602aaM8821a);
        c4652bx.m9662aa(jSONObject.optInt(C4813k.f14703ba, 0));
        c4652bx.m9813r(jSONObject.optLong(C4813k.f14704bb, 0L));
        c4652bx.m9664ab(c5273l.m15668ao());
        JSONObject jSONObjectM15718bz = c5273l.m15718bz();
        if (jSONObjectM15718bz != null && (jSONObjectOptJSONObject = jSONObjectM15718bz.optJSONObject(String.valueOf(c4652bx.m9795n()))) != null) {
            c4652bx.m9666ac(jSONObjectOptJSONObject.optInt(C4813k.f14705bc, 2));
            c4652bx.m9806p(jSONObjectOptJSONObject.optString(C4813k.f14706bd, ""));
            c4652bx.m9762f(jSONObjectOptJSONObject.optJSONArray(C4813k.f14707be));
            c4652bx.m9701b(jSONObjectOptJSONObject.optJSONArray(C4813k.f14708bf));
            c4652bx.m9744c(jSONObjectOptJSONObject.optJSONArray(C4813k.f14709bg));
            c4652bx.m9668ad(jSONObjectOptJSONObject.optInt(C4813k.f14721bs, 2));
            c4652bx.m9750d(jSONObjectOptJSONObject.optJSONArray(C4813k.f14722bt));
            c4652bx.m9756e(jSONObjectOptJSONObject.optJSONArray(C4813k.f14723bu));
        }
        c4652bx.m9670ae(jSONObject.optInt(C4813k.f14710bh));
        c4652bx.m9816s(jSONObject.optLong(C4813k.f14711bi));
        c4652bx.m9819t(jSONObject.optLong(C4813k.f14712bj));
        c4652bx.m9774i(jSONObject.optDouble(C4813k.f14713bk, 0.0d));
        c4652bx.m9567B(jSONObject.optInt(C4813k.f14714bl, 2));
        c4652bx.m9569C(jSONObject.optInt(C4813k.f14715bm, 2));
        c4652bx.m9571D(jSONObject.optInt(C4813k.f14716bn, 0));
        JSONObject jSONObjectM15687bE = c5273l.m15687bE();
        if (jSONObjectM15687bE != null) {
            c4652bx.m9794m(jSONObjectM15687bE.optString(C4813k.f14717bo, ""));
        }
        c4652bx.m9573E(jSONObject.optInt(C4813k.f14718bp, 2));
        c4652bx.m9672af(jSONObject.optInt(C4813k.f14719bq, 1));
        c4652bx.m9575F(jSONObject.optInt(C4813k.f14720br, 2));
        ATAdRequest aTAdRequest = c5273l.f18614i;
        if (aTAdRequest != null) {
            c4652bx.m9621a(aTAdRequest);
        }
        c4652bx.m9629a(C4670l.m10045a(jSONObject.optJSONObject(C4813k.f14724bv)));
        c4652bx.m9741c(jSONObject.optInt(C4813k.f14725bw, 2));
        c4652bx.m9698b(jSONObject.optInt(C4813k.f14726bx, 2));
        c4652bx.m9748d(jSONObject.optLong(C4813k.f14727by, 0L));
        c4652bx.m9747d(jSONObject.optInt(C4813k.f14728bz, 2));
        c4652bx.m9618a(jSONObject.optInt(C4813k.f14699bA, 0));
        c4652bx.m9676ah(jSONObject.optInt(C4813k.f14700bB, 1));
        c4652bx.m9678ai(jSONObject.optInt(C4813k.f14701bC, 2));
        c4652bx.m9825v(jSONObject.optLong(C4813k.f14702bD, 500L));
        if (c4652bx.m9795n() >= 100000 && (aTCustomAdapterConfigM8288b = C4569s.m8182b().m8288b(c4652bx.m9817t())) != null) {
            c4652bx.m9780j(aTCustomAdapterConfigM8288b.isRealTimeBidSwitch() ? 2 : 1);
            c4652bx.m9766g(aTCustomAdapterConfigM8288b.getAdCacheTime());
            if (aTCustomAdapterConfigM8288b.getLossNoticePostion() > 0) {
                c4652bx.m9581I(aTCustomAdapterConfigM8288b.getLossNoticePostion());
            }
        }
        return c4652bx;
    }

    /* JADX INFO: renamed from: a */
    private static void m15802a(Map<String, Object> map, int i) {
        if (map != null && i == 22 && C5202p.m14642a(map, "unit_type", 0) == 1) {
            map.put("render_type", 1);
        }
    }
}
