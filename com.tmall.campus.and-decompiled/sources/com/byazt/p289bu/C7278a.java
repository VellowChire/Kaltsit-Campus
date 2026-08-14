package com.byazt.p289bu;

import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p481ki.InterfaceC8624t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9619dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.byazt.bu.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1130, 63})
public class C7278a {

    /* JADX INFO: renamed from: vf */
    public static Map<String, Map<String, Map<String, Integer>>> f30545vf = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:48:0x00a4  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m30217vf(String str, C7088k c7088k) {
        String strValueOf;
        String strM54554vf;
        if (TextUtils.isEmpty(str)) {
        }
        InterfaceC8624t interfaceC8624t = (InterfaceC8624t) C9619dt.getService("pitaya");
        if (interfaceC8624t == null || interfaceC8624t.isPitayaEnvAvailable()) {
            try {
                strValueOf = String.valueOf(C11136po.m54586z(c7088k));
                strM54554vf = C11136po.m54554vf(c7088k, BiddingConst.ADN_ID.OTHER);
                switch (str) {
                    case "load_video_start":
                        m30221y(strValueOf, strM54554vf);
                        break;
                    case "load_video_cancel":
                        m30222z(strValueOf, strM54554vf);
                        break;
                    case "load_video_success":
                        m30212g(strValueOf, strM54554vf);
                        break;
                    case "load_video_error":
                        m30211fo(strValueOf, strM54554vf);
                        break;
                    case "play_start":
                        m30209a(strValueOf, strM54554vf);
                        break;
                    case "feed_play":
                        m30215t(strValueOf, strM54554vf);
                        break;
                    case "feed_break":
                        m30220w(strValueOf, strM54554vf);
                        break;
                    case "feed_pause":
                        m30213i(strValueOf, strM54554vf);
                        break;
                    case "feed_over":
                        m30210dt(strValueOf, strM54554vf);
                        break;
                    case "play_error":
                        m30214mj(strValueOf, strM54554vf);
                        break;
                    case "show":
                        m30218vf(strValueOf, strM54554vf);
                        break;
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m30218vf(String str, String str2) {
        m30219vf(str, str2, "show_c");
    }

    /* JADX INFO: renamed from: a */
    private static void m30209a(String str, String str2) {
        m30219vf(str, str2, "ps_c");
    }

    /* JADX INFO: renamed from: t */
    private static void m30215t(String str, String str2) {
        m30219vf(str, str2, "fpl_c");
    }

    /* JADX INFO: renamed from: dt */
    private static void m30210dt(String str, String str2) {
        m30219vf(str, str2, "fo_c");
    }

    /* JADX INFO: renamed from: i */
    private static void m30213i(String str, String str2) {
        m30219vf(str, str2, "fpu_c");
    }

    /* JADX INFO: renamed from: w */
    private static void m30220w(String str, String str2) {
        m30219vf(str, str2, "fb_c");
    }

    /* JADX INFO: renamed from: mj */
    private static void m30214mj(String str, String str2) {
        m30219vf(str, str2, "pe_c");
    }

    /* JADX INFO: renamed from: y */
    private static void m30221y(String str, String str2) {
        m30219vf(str, str2, "lvs_c");
    }

    /* JADX INFO: renamed from: g */
    private static void m30212g(String str, String str2) {
        m30219vf(str, str2, "lvsu_c");
    }

    /* JADX INFO: renamed from: fo */
    private static void m30211fo(String str, String str2) {
        m30219vf(str, str2, "lve_c");
    }

    /* JADX INFO: renamed from: z */
    private static void m30222z(String str, String str2) {
        m30219vf(str, str2, "lvc_c");
    }

    /* JADX INFO: renamed from: vf */
    private static void m30219vf(String str, String str2, String str3) {
        Map<String, Map<String, Integer>> map = f30545vf.get(str);
        if (map == null) {
            map = new HashMap<>();
            f30545vf.put(str, map);
        }
        Map<String, Integer> map2 = map.get(str2);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(str2, map2);
        }
        Integer num = map2.get(str3);
        if (num == null) {
            map2.put(str3, 1);
        } else {
            map2.put(str3, Integer.valueOf(num.intValue() + 1));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m30216vf() {
        JSONObject jSONObject = new JSONObject();
        if (f30545vf.isEmpty()) {
            return jSONObject;
        }
        try {
            for (Map.Entry<String, Map<String, Map<String, Integer>>> entry : f30545vf.entrySet()) {
                String key = entry.getKey();
                Map<String, Map<String, Integer>> value = entry.getValue();
                JSONObject jSONObject2 = new JSONObject();
                if (value != null) {
                    for (Map.Entry<String, Map<String, Integer>> entry2 : value.entrySet()) {
                        String key2 = entry2.getKey();
                        Map<String, Integer> value2 = entry2.getValue();
                        JSONObject jSONObject3 = new JSONObject();
                        if (value2 != null) {
                            for (Map.Entry<String, Integer> entry3 : value2.entrySet()) {
                                jSONObject3.put(entry3.getKey(), entry3.getValue());
                            }
                        }
                        jSONObject2.put(key2, jSONObject3);
                    }
                }
                jSONObject.put(key, jSONObject2);
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }
}
