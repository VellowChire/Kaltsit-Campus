package com.byazt.p817zn;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.anythink.core.p109c.p113d.C4515c;
import com.byazt.cxp.C7465w;
import com.byazt.p271az.C7088k;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import java.net.URL;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.mg */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 1719})
public class C11130mg {
    /* JADX INFO: renamed from: vf */
    public static void m54433vf(final C7088k c7088k, final Double d) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            C10182i.m49719a(new AbstractRunnableC10183mj("win") { // from class: com.byazt.zn.mg.1
                @Override // java.lang.Runnable
                public void run() {
                    C11130mg.m54430t(c7088k, d);
                }
            });
        } else {
            m54430t(c7088k, d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m54430t(C7088k c7088k, Double d) {
        if (c7088k == null || c7088k.m28372rm() == null) {
            return;
        }
        c7088k.m28192fa().m27615t(1);
        try {
            Object obj = c7088k.m28372rm().get("sdk_bidding_type");
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) c7088k.m28372rm().get("nurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace(C4515c.f10824f, String.valueOf(d));
                }
                C9390c.m44358vf().mo44460vf(m54432vf(c7088k, strReplace, "${AUCTION_EXT}"));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54434vf(final C7088k c7088k, final Double d, final String str, final String str2) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            C10182i.m49719a(new AbstractRunnableC10183mj("loss") { // from class: com.byazt.zn.mg.2
                @Override // java.lang.Runnable
                public void run() {
                    C11130mg.m54431t(c7088k, d, str, str2);
                }
            });
        } else {
            m54431t(c7088k, d, str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m54431t(C7088k c7088k, Double d, String str, String str2) {
        if (c7088k == null || c7088k.m28372rm() == null) {
            return;
        }
        try {
            c7088k.m28192fa().m27615t(2);
            Object obj = c7088k.m28372rm().get("sdk_bidding_type");
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) c7088k.m28372rm().get("lurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace(C4515c.f10820b, String.valueOf(d));
                }
                if (str != null) {
                    strReplace = strReplace.replace(C4515c.f10822d, str);
                }
                if (str2 != null) {
                    strReplace = strReplace.replace("${AUCTION_WINNER}", str2);
                }
                C9390c.m44358vf().mo44460vf(m54432vf(c7088k, strReplace, "${AUCTION_EXT}"));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[PHI: r0
  0x0035: PHI (r0v3 java.lang.String) = (r0v2 java.lang.String), (r0v5 java.lang.String) binds: [B:8:0x001c, B:13:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m54432vf(C7088k c7088k, String str, String str2) throws Exception {
        String strOptString;
        int iIntValue;
        if (c7088k == null || str == null || !str.contains(str2)) {
            return str;
        }
        Pair<Integer, JSONObject> pairM31848vf = C7465w.m31838vf().m31848vf(c7088k.mo28488w_(), false);
        strOptString = "";
        if (pairM31848vf == null) {
            iIntValue = 3;
        } else {
            Object obj = pairM31848vf.second;
            strOptString = obj != null ? ((JSONObject) obj).optString("message") : "";
            Object obj2 = pairM31848vf.first;
            if (obj2 != null) {
                iIntValue = ((Integer) obj2).intValue();
            }
        }
        if (iIntValue != 3) {
            try {
                if (TextUtils.isEmpty(new URL(str).getQuery())) {
                    str = str + "?abort_aes=1";
                } else {
                    str = str + "&abort_aes=1";
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return str.replace(str2, URLEncoder.encode(strOptString, "UTF-8"));
    }
}
