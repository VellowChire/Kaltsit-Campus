package com.kwad.sdk.core.webview.p1134b.p1137c;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.model.HybridLoadMsg;
import com.kwad.sdk.commercial.model.WebViewLoadMsg;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.p1134b.C15230a;
import com.kwad.sdk.p1152h.p1153a.C15351b;
import com.kwad.sdk.utils.C15548ac;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.b.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15237b {
    public static final Map<String, JSONObject> bcU = new HashMap();
    public static boolean bcV = true;

    /* JADX INFO: renamed from: com.kwad.sdk.core.webview.b.c.b$a */
    public static class a {
        public String msg;
    }

    /* JADX INFO: renamed from: a */
    public static void m69558a(C15351b c15351b, int i) {
        C14471c.m66777a(ILoggerReporter.Category.APM_LOG, new HybridLoadMsg().setSceneId(c15351b.bgG).setH5Version(c15351b.version).setLoadType(c15351b.loadType).setState(i).setPackageUrl(c15351b.packageUrl).setInterval(String.valueOf(System.currentTimeMillis() - c15351b.m69945Re())));
    }

    /* JADX INFO: renamed from: a */
    public static void m69559a(C15351b c15351b, int i, int i2, String str) {
        C14471c.m66777a(ILoggerReporter.Category.ERROR_LOG, new HybridLoadMsg().setSceneId(c15351b.bgG).setH5Version(c15351b.version).setLoadType(c15351b.loadType).setState(0).setPackageUrl(c15351b.packageUrl).setFailState(i2).setInterval(String.valueOf(System.currentTimeMillis() - c15351b.m69945Re())).setFailReason(str));
    }

    /* JADX INFO: renamed from: a */
    public static void m69561a(String str, String str2, int i, String str3, long j) {
        String str4;
        if (i != 2) {
            str4 = ILoggerReporter.Category.APM_LOG;
        } else {
            str4 = ILoggerReporter.Category.ERROR_LOG;
        }
        if (j > 60000 || j < 0) {
            j = -1;
        }
        C14471c.m66791b(str4, new HybridLoadMsg().setSceneId(str2).setUrl(str).setState(i).setInterval(String.valueOf(j)).setFailReason(str3));
    }

    /* JADX INFO: renamed from: fR */
    private static JSONObject m69568fR(String str) {
        Map<String, JSONObject> map = bcU;
        JSONObject jSONObject = map.get(str);
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        map.put(str, jSONObject2);
        return jSONObject2;
    }

    /* JADX INFO: renamed from: fS */
    private static void m69569fS(String str) {
        bcU.remove(str);
    }

    /* JADX INFO: renamed from: fT */
    public static void m69570fT(String str) {
        JSONObject jSONObjectM69568fR = m69568fR(str);
        long jM69531wN = C15230a.m69506PH().m69531wN();
        long jCurrentTimeMillis = jM69531wN <= 0 ? -1L : System.currentTimeMillis() - jM69531wN;
        C15548ac.putValue(jSONObjectM69568fR, "c_loadUrl", System.currentTimeMillis());
        C15548ac.putValue(jSONObjectM69568fR, "c_init_interval", jCurrentTimeMillis);
        C15548ac.putValue(jSONObjectM69568fR, "c_init_state", bcV ? 1 : 2);
        bcV = false;
    }

    /* JADX INFO: renamed from: ah */
    public static void m69563ah(String str, String str2) {
        C15548ac.putValue(m69568fR(str), "c_" + str2, System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: d */
    public static void m69566d(String str, String str2, String str3) {
        if (str3.contains("/")) {
            str3 = str3.substring(str3.lastIndexOf("/") + 1);
        }
        C15548ac.putValue(m69568fR(str), "c_responseStart_" + str2 + "_" + str3, System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: e */
    public static void m69567e(String str, String str2, String str3) {
        if (str3.contains("/")) {
            str3 = str3.substring(str3.lastIndexOf("/") + 1);
        }
        C15548ac.putValue(m69568fR(str), "c_responseEnd_" + str2 + "_" + str3, System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public static void m69562a(String str, String str2, String str3, String str4) {
        JSONObject jSONObjectM69568fR = m69568fR(str2);
        C15548ac.putValue(jSONObjectM69568fR, "c_" + str3, System.currentTimeMillis());
        if (str3.equals("pageStatus")) {
            try {
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str4);
                    int iOptInt = jSONObject.optInt("status");
                    String strOptString = jSONObject.optString(MediationConstant.KEY_ERROR_MSG, "");
                    String strOptString2 = jSONObject.optString("webViewCostParams", "");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        JSONObject jSONObject2 = new JSONObject(strOptString2);
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObjectM69568fR.put(next, jSONObject2.opt(next));
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        if (iOptInt == 1) {
                            m69564ai(str, str2);
                        } else {
                            m69565aj(str, strOptString);
                        }
                    }
                    m69569fS(str2);
                } catch (Exception e) {
                    C14994c.printStackTrace(e);
                    m69569fS(str2);
                }
            } catch (Throwable th) {
                m69569fS(str2);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ai */
    private static void m69564ai(String str, String str2) {
        m69560a(str, str2, 1, "");
    }

    /* JADX INFO: renamed from: aj */
    public static void m69565aj(String str, String str2) {
        m69560a(str, "", 2, str2);
    }

    /* JADX INFO: renamed from: a */
    private static void m69560a(String str, String str2, int i, String str3) {
        long jCurrentTimeMillis;
        String str4;
        JSONObject jSONObject = bcU.get(str2);
        if (jSONObject == null) {
            jCurrentTimeMillis = -3;
        } else {
            long jOptLong = jSONObject.optLong("c_loadUrl");
            if (jOptLong <= 0) {
                jCurrentTimeMillis = -2;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() - jOptLong;
                if (jCurrentTimeMillis > 100000 || jCurrentTimeMillis < 0) {
                    jCurrentTimeMillis = -1;
                }
            }
        }
        if (i != 2) {
            str4 = ILoggerReporter.Category.APM_LOG;
        } else {
            str4 = ILoggerReporter.Category.ERROR_LOG;
        }
        C14471c.m66779a(str4, new WebViewLoadMsg().setUrl(str).setState(i).setCostTime(jSONObject != null ? jSONObject.toString() : "").setInterval(String.valueOf(jCurrentTimeMillis)).setFailReason(str3));
        m69569fS(str2);
    }
}
