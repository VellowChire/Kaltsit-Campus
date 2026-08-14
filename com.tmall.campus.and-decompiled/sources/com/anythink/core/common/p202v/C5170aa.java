package com.anythink.core.common.p202v;

import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATSDK;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4672n;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.v.aa */
/* JADX INFO: loaded from: classes2.dex */
public final class C5170aa {

    /* JADX INFO: renamed from: a */
    public static final String f17553a = "anythink_bidding";

    /* JADX INFO: renamed from: b */
    private static final String f17554b = "anythink";

    /* JADX INFO: renamed from: c */
    private static final int f17555c = 0;

    /* JADX INFO: renamed from: d */
    private static final int f17556d = 1;

    /* JADX INFO: renamed from: e */
    private static final int f17557e = 2;

    /* JADX INFO: renamed from: a */
    public static void m14275a(String str, C4672n c4672n, String str2, C4652bx c4652bx, int i, int i2) {
        m14276a(str, c4672n, str2, c4652bx, i, i2, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m14276a(String str, C4672n c4672n, String str2, C4652bx c4652bx, int i, int i2, List<String> list) {
        if (ATSDK.isNetworkLogDebug()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("reason", str2);
                jSONObject.put("placementId", str);
                jSONObject.put("adtype", c4672n.m9535aR());
                jSONObject.put("adsourceId", c4652bx.m9576G());
                jSONObject.put("networkFirmId", c4652bx.m9795n());
                jSONObject.put("content", c4672n.m10171X());
                jSONObject.put("hourly_frequency", i);
                jSONObject.put("hourly_limit", c4652bx.m9807q());
                jSONObject.put("daily_frequency", i2);
                jSONObject.put("daily_limit", c4652bx.m9803p());
                jSONObject.put("pacing_limit", c4652bx.m9574F());
                jSONObject.put("request_fail_interval", c4652bx.m9602T());
                jSONObject.put("filter_source_ids", list != null ? list : "");
                m14278a("anythink_network", jSONObject.toString(), 2);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14279a(String str, String str2, String str3, C4652bx c4652bx) {
        if (ATSDK.isNetworkLogDebug()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", C4559i.s.f11481D);
                jSONObject.put("result", str);
                jSONObject.put("placementId", str2);
                jSONObject.put("adtype", str3);
                jSONObject.put("adsourceId", c4652bx.m9576G());
                jSONObject.put("networkFirmId", c4652bx.m9795n());
                jSONObject.put("content", c4652bx.m9811r());
                jSONObject.put("msg", c4652bx.m9588M());
                m14283a(f17553a, jSONObject.toString(), TextUtils.equals(C4559i.s.f11497n, str));
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14280a(String str, String str2, String str3, String str4) {
        if (ATSDK.isNetworkLogDebug()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action", C4559i.s.f11482E);
                jSONObject.put("result", str);
                jSONObject.put("placementId", str2);
                jSONObject.put("adtype", str3);
                jSONObject.put(MediationConstant.KEY_ERROR_MSG, str4);
                m14283a("anythink_network", jSONObject.toString(), TextUtils.equals(C4559i.s.f11497n, str));
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14277a(String str, String str2) {
        if (ATSDK.isNetworkLogDebug()) {
            m14283a("anythink_".concat(String.valueOf(str)), str2, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14283a(String str, String str2, boolean z) {
        if (z) {
            m14278a(str, str2, 1);
        } else {
            m14278a(str, str2, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14278a(String str, String str2, int i) {
        String property = System.getProperty("line.separator");
        try {
            if (str2.startsWith("{")) {
                str2 = new JSONObject(str2).toString(4);
            } else if (str2.startsWith("[")) {
                str2 = new JSONArray(str2).toString(4);
            }
        } catch (JSONException unused) {
        }
        String str3 = "╔═══════════════════════════════════════════════════════════════════════════════════════";
        for (String str4 : str2.split(property)) {
            str3 = (str3 + "\n") + "║ " + str4;
        }
        String str5 = str3 + "\n╚═══════════════════════════════════════════════════════════════════════════════════════";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(C4569s.m8182b().m8225B() ? "(DebuggerMode)" : "");
        String string = sb.toString();
        String strConcat = " \n".concat(String.valueOf(str5));
        if (i == 1) {
            Log.e(string, strConcat);
        } else if (i == 2) {
            Log.w(string, strConcat);
        } else {
            Log.i(string, strConcat);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14281a(String str, String str2, String str3, String str4, String str5) {
        String str6;
        if (ATSDK.isNetworkLogDebug()) {
            str2.hashCode();
            switch (str2) {
                case "0":
                    str6 = C4559i.s.f11502s;
                    break;
                case "1":
                    str6 = C4559i.s.f11501r;
                    break;
                case "2":
                    str6 = C4559i.s.f11499p;
                    break;
                case "3":
                    str6 = C4559i.s.f11500q;
                    break;
                case "4":
                    str6 = C4559i.s.f11503t;
                    break;
                default:
                    str6 = "";
                    break;
            }
            m14282a(str, str6, str3, str4, str5, false);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m14285b(String str, String str2, String str3, String str4, String str5) {
        m14282a(str, str2, str3, str4, str5, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0095  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m14282a(String str, String str2, String str3, String str4, String str5, boolean z) {
        String str6;
        if (ATSDK.isNetworkLogDebug()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("placementId", str);
                jSONObject.put("adtype", str2);
                jSONObject.put("api", str3);
                jSONObject.put("result", str4);
                jSONObject.put("reason", str5);
                if (z) {
                    if (!TextUtils.isEmpty(str)) {
                        Map<String, Object> mapM13880b = C5125t.m13864a().m13880b(str);
                        if (mapM13880b.size() <= 0) {
                            str6 = "";
                        } else {
                            String str7 = "";
                            for (Map.Entry<String, Object> entry : mapM13880b.entrySet()) {
                                str7 = str7 + "key=" + entry.getKey() + ",value=" + entry.getValue().toString() + ";";
                            }
                            str6 = "[" + str7 + "]";
                        }
                        jSONObject.put("extra", str6);
                    }
                }
                StringBuilder sb = new StringBuilder("anythink_network");
                sb.append(C4569s.m8182b().m8225B() ? "(DebuggerMode)" : "");
                Log.i(sb.toString(), jSONObject.toString());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m14284b(String str, String str2) {
        if (ATSDK.isNetworkLogDebug()) {
            Log.d(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14274a(C4672n c4672n, String str, String str2, String str3) {
        if (!ATSDK.isNetworkLogDebug() || c4672n == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            int iM10173Y = c4672n.m10173Y();
            if (iM10173Y == 66) {
                jSONObject.put("isAdxNetworkMode", c4672n.m10219ak());
            }
            if (c4672n.m10282i() == 2) {
                jSONObject.put("placementType", "shared placement");
            }
            if (c4672n.m10152N() != 0) {
                jSONObject.put("defaultAdSourceType", c4672n.m10152N());
            }
            jSONObject.put("placementId", c4672n.m9532aO());
            jSONObject.put("adType", c4672n.m9535aR());
            jSONObject.put("mixedFormatAdType", c4672n.m10202ac());
            jSONObject.put("action", str);
            jSONObject.put("loadType", c4672n.m10165U());
            jSONObject.put("result", str2);
            jSONObject.put("segmentId", c4672n.m10175Z());
            jSONObject.put("adSourceId", c4672n.m10150M());
            jSONObject.put("position", c4672n.m10154O());
            jSONObject.put("networkFirmId", iM10173Y);
            jSONObject.put("networkName", c4672n.m9529aL());
            jSONObject.put("networkVersion", c4672n.f13474y);
            jSONObject.put("networkUnit", c4672n.m10171X());
            if (c4672n.m10144J() == 1) {
                String strM14606a = C5201o.m14606a(c4672n.m10292k());
                if (!TextUtils.isEmpty(strM14606a)) {
                    jSONObject.put("isHB", "1 (" + strM14606a + ")");
                } else {
                    jSONObject.put("isHB", 1);
                }
            } else {
                jSONObject.put("isHB", 0);
            }
            jSONObject.put("msg", str3);
            jSONObject.put("hourly_frequency", c4672n.m10157Q());
            jSONObject.put("daily_frequency", c4672n.m10159R());
            jSONObject.put("network_list", c4672n.m10161S());
            jSONObject.put("request_network_num", c4672n.m10163T());
            jSONObject.put("handle_class", c4672n.m10345w());
        } catch (Throwable unused) {
        }
        m14277a("network", jSONObject.toString());
    }
}
