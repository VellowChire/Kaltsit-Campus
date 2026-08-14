package com.byazt.p284bn;

import android.text.TextUtils;
import com.byazt.aka.C6997a;
import com.byazt.p364fe.C7762a;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10161fo;
import com.byazt.p709ux.C10287a;
import com.byazt.p786yd.C10885vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bn.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1231, 63})
public class C7253a {
    /* JADX INFO: renamed from: vf */
    public static boolean m30012vf(String str) {
        String strM29999t = m29999t();
        return (TextUtils.isEmpty(strM29999t) || TextUtils.isEmpty(str) || strM29999t.compareTo(str) < 0) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public static String m30007vf(String str, String str2, String str3) {
        JSONArray jSONArray;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        jSONArray = new JSONArray(str);
                    } catch (JSONException unused) {
                        jSONArray = new JSONArray();
                    }
                } else {
                    jSONArray = new JSONArray();
                }
                int i = 0;
                while (true) {
                    if (i < jSONArray.length()) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null && str2.equals(jSONObjectOptJSONObject.getString("name"))) {
                            jSONObjectOptJSONObject.put("value", str3);
                            break;
                        }
                        i++;
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", str2);
                        jSONObject.put("value", str3);
                        jSONArray.put(jSONObject);
                        break;
                    }
                }
                return jSONArray.toString();
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: vf */
    public static double m30002vf(Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Float) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        try {
            if (obj instanceof String) {
                return Double.valueOf((String) obj).doubleValue();
            }
            return 0.0d;
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static long m30003vf(Map<String, Object> map) {
        if (map == null) {
            return 0L;
        }
        try {
            if (map.get("creative_id") != null) {
                return ((Long) map.get("creative_id")).longValue();
            }
            return 0L;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m29995a(Map<String, Object> map) {
        if (map == null) {
            return 0L;
        }
        try {
            if (map.get(MediationConstant.EXTRA_ADID) != null) {
                return ((Long) map.get(MediationConstant.EXTRA_ADID)).longValue();
            }
            return 0L;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m30000t(Map<String, Object> map) {
        if (map == null || map.get("request_id") == null) {
            return null;
        }
        return (String) map.get("request_id");
    }

    /* JADX INFO: renamed from: a */
    public static void m29998a(String str) {
        C10161fo.m49520a(str);
    }

    /* JADX INFO: renamed from: vf */
    public static String m30006vf() {
        return C10161fo.m49549w();
    }

    /* JADX INFO: renamed from: a */
    private static Map<String, String> m29996a() {
        return C10161fo.m49530mj();
    }

    /* JADX INFO: renamed from: a */
    private static JSONArray m29997a(C10885vf c10885vf) {
        if (c10885vf == null || TextUtils.isEmpty(c10885vf.mo28808cp())) {
            return null;
        }
        try {
            return new JSONArray(c10885vf.mo28808cp());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONArray m30008vf(C10885vf c10885vf) {
        JSONArray jSONArrayM30001t = m30001t(m30006vf());
        try {
            Map<String, String> mapM29996a = m29996a();
            if (mapM29996a != null && mapM29996a.size() > 0) {
                for (String str : mapM29996a.keySet()) {
                    String str2 = mapM29996a.get(str);
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("name", str);
                        jSONObject.putOpt("value", str2);
                        jSONArrayM30001t.put(jSONObject);
                    }
                }
            }
            JSONArray jSONArrayM29997a = m29997a(c10885vf);
            if (jSONArrayM29997a != null) {
                for (int i = 0; i < jSONArrayM29997a.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayM29997a.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && !TextUtils.equals("personal_ads_type", jSONObjectOptJSONObject.optString("name"))) {
                        jSONArrayM30001t.put(jSONObjectOptJSONObject);
                    }
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONArrayM30001t;
    }

    /* JADX INFO: renamed from: vf */
    private static void m30010vf(C7762a.vf vfVar, String str, String str2, boolean z, C10885vf c10885vf) {
        JSONObject jSONObject;
        JSONArray jSONArrayM30008vf = m30008vf(c10885vf);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("name", "mediation_sdk_version");
            jSONObject2.putOpt("value", C10287a.m50322a());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("name", "mediation_req_type");
            jSONObject3.putOpt("value", "1");
            if (TextUtils.isEmpty(str)) {
                jSONObject = null;
            } else {
                jSONObject = new JSONObject();
                jSONObject.putOpt("name", "waterfall_abtest");
                jSONObject.putOpt("value", str);
            }
            jSONArrayM30008vf.put(jSONObject3);
            jSONArrayM30008vf.put(jSONObject2);
            if (jSONObject != null) {
                jSONArrayM30008vf.put(jSONObject);
            }
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.putOpt("name", "m_req_id");
                jSONObject4.putOpt("value", str2);
                jSONArrayM30008vf.put(jSONObject4);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        if (!z) {
            m30009vf(vfVar);
        }
        C6997a.m26891vf(C10161fo.m49527i());
        if (vfVar != null) {
            vfVar.m34126g(jSONArrayM30008vf.toString());
        }
    }

    /* JADX INFO: renamed from: t */
    public static JSONArray m30001t(String str) {
        JSONArray jSONArray;
        try {
            if (TextUtils.isEmpty(str)) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray(str);
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            jSONArray = null;
        }
        return jSONArray == null ? new JSONArray() : jSONArray;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30009vf(C7762a.vf vfVar) {
        if (vfVar != null && C10161fo.m49550y()) {
            try {
                String strM49532t = C10161fo.m49532t("tt_pangle_preview_ad_id");
                String strM49532t2 = C10161fo.m49532t("tt_pangle_preview_creative_id");
                String strM49532t3 = C10161fo.m49532t("tt_pangle_preview_ext");
                C8651a.m40009vf(MediationConstant.TAG, "pangle preview adId:" + strM49532t + " creativeId:" + strM49532t2 + " ext" + strM49532t3);
                if (!TextUtils.isEmpty(strM49532t) && !TextUtils.isEmpty(strM49532t2)) {
                    vfVar.m34137vf(strM49532t).m34120a(strM49532t2);
                }
                if (TextUtils.isEmpty(strM49532t3)) {
                    return;
                }
                vfVar.m34132t(strM49532t3);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7762a.vf m30004vf(C10105a c10105a, C9885a c9885a, boolean z) {
        return m30005vf(c10105a, c9885a.m47764l(), c9885a.m47773qa(), c9885a.m47753cz(), c9885a.m47772pw(), z);
    }

    /* JADX INFO: renamed from: vf */
    public static C7762a.vf m30005vf(C10105a c10105a, String str, String str2, String str3, String str4, boolean z) {
        C10885vf c10885vfMo49195jq = null;
        C7762a.vf vfVarM34131t = new C7762a.vf(c10105a == null ? null : c10105a.m49199l()).m34123dt(str).m34131t(1);
        if (c10105a != null) {
            vfVarM34131t.m34142w(c10105a.mo49172a()).m34130mj(c10105a.mo49178c()).m34121a(c10105a.mo49212pw());
            c10885vfMo49195jq = c10105a.mo49195jq();
            if (c10885vfMo49195jq != null) {
                vfVarM34131t.m34143w(c10885vfMo49195jq.mo28814h()).m34139vf(c10885vfMo49195jq.mo28815i()).m34124dt(c10885vfMo49195jq.mo28829ww()).m34137vf(c10885vfMo49195jq.mo28827vf()).m34120a(c10885vfMo49195jq.mo28806a()).m34122dt(c10885vfMo49195jq.mo28819lg()).m34136vf(c10885vfMo49195jq.mo28822p()).m34128i(c10885vfMo49195jq.mo28817ju()).m34132t(c10885vfMo49195jq.mo28825t());
                String strMo28826tn = c10885vfMo49195jq.mo28826tn();
                if (!TextUtils.isEmpty(strMo28826tn)) {
                    vfVarM34131t.m34130mj(strMo28826tn);
                }
                if (c10885vfMo49195jq.mo28816jq() != 0) {
                    vfVarM34131t.m34142w(c10885vfMo49195jq.mo28816jq());
                }
            }
            int[] iArrM30013vf = m30013vf(c10105a, c10885vfMo49195jq);
            if (iArrM30013vf != null && iArrM30013vf.length > 0) {
                vfVarM34131t.m34140vf(iArrM30013vf);
            }
            if (5 == c10105a.mo49221tn() || 9 == c10105a.mo49221tn()) {
                vfVarM34131t.m34131t(c10105a.mo49184e());
            }
        }
        if (!TextUtils.isEmpty(str4)) {
            vfVarM34131t.m34145y(str4);
        }
        m30010vf(vfVarM34131t, str2, str3, z, c10885vfMo49195jq);
        return vfVarM34131t;
    }

    /* JADX INFO: renamed from: vf */
    private static int[] m30013vf(C10105a c10105a, C10885vf c10885vf) {
        if (c10885vf != null && c10885vf.mo28809cz() != null && c10885vf.mo28809cz().length > 0) {
            return c10885vf.mo28809cz();
        }
        try {
            Map<String, Object> mapMo49233xj = c10105a.mo49233xj();
            if (mapMo49233xj != null) {
                return (int[]) mapMo49233xj.get(MediationConstant.PANGLE_VID);
            }
            return null;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private static String m29999t() {
        try {
            return C6997a.m26888t();
        } catch (Throwable unused) {
            return "0.0";
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30011vf(C10105a c10105a) {
        if (c10105a != null && c10105a.mo49233xj() != null) {
            Object obj = c10105a.mo49233xj().get(MediationConstant.BANNER_AUTO_HEIGHT);
            try {
                if (obj instanceof Boolean) {
                    return ((Boolean) obj).booleanValue();
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
