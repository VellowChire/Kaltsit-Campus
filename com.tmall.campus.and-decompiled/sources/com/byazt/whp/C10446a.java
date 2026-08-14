package com.byazt.whp;

import android.os.Handler;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p595pw.C9530i;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10340vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.p809zf.C11065a;
import com.byazt.ryk.C9853a;
import com.byazt.xlh.InterfaceC10749i;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.whp.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 591, 63})
public class C10446a {

    /* JADX INFO: renamed from: vf */
    public static volatile Handler f47519vf;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static InterfaceC10749i m50991t(String str) {
        return C10726dt.m52705a(str, "feature_data");
    }

    /* JADX INFO: renamed from: vf */
    public static void m50995vf(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("url");
                String strOptString2 = jSONObjectOptJSONObject.optString("md5");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    m50994vf(strOptString2, strOptString, str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m50994vf(final String str, String str2, final String str3) {
        C10340vf c10340vfM53993i;
        if (m50996vf(str, str3) || (c10340vfM53993i = C9530i.m45672vf().m45673a().m53993i()) == null) {
            return;
        }
        c10340vfM53993i.m50510vf(str2);
        c10340vfM53993i.m50526vf(new AbstractC10149vf() { // from class: com.byazt.whp.a.1
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                if (c11065a != null) {
                    try {
                        if (c11065a.m53977g()) {
                            String str4 = new String(c11065a.m53988z());
                            C10446a.m50991t(str3).put(str, str4);
                            C9853a.m47333vf().m47339vf(new JSONObject(str4).optJSONArray("rules"));
                        }
                    } catch (Throwable th) {
                        C8826qa.m41128t("Tmee_TTFeatureUtils", "download rule error, md5:" + str, th);
                    }
                }
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                C8826qa.m41125dt("Tmee_TTFeatureUtils", "download rule failed error");
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m50996vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String str3 = m50991t(str2).get(str, "");
            if (TextUtils.isEmpty(str3)) {
                return false;
            }
            C9853a.m47333vf().m47339vf(new JSONObject(str3).optJSONArray("rules"));
            return true;
        } catch (Throwable th) {
            C8826qa.m41125dt("Tmee_TTFeatureUtils", "get feature rule error :" + th.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Handler m50992vf() {
        if (f47519vf == null) {
            synchronized (C10446a.class) {
                try {
                    if (f47519vf == null) {
                        f47519vf = ((InterfaceC9804fj) C9619dt.getService("thread_service")).obtainHandler("tt_csj_feature_handler");
                    }
                } finally {
                }
            }
        }
        return f47519vf;
    }

    /* JADX INFO: renamed from: vf */
    public static String m50993vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (str.startsWith("${") && str.endsWith(C3781i.f5608d)) ? str.substring(2, str.length() - 1) : str;
    }
}
