package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.baidu.mobads.sdk.internal.C5735bn;
import p007cj.mobile.p013jt.common.cryptor.C2148d;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.i1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2322i1 {

    /* JADX INFO: renamed from: b */
    public static C2322i1 f3281b;

    /* JADX INFO: renamed from: a */
    public String f3282a;

    /* JADX INFO: renamed from: a */
    public static String m1506a(C2322i1 c2322i1, Context context) {
        c2322i1.getClass();
        if (!TextUtils.isEmpty(context.getSharedPreferences("jutui_sp", 0).getString("userAgent_encode", "")) && System.currentTimeMillis() - context.getSharedPreferences("jutui_sp", 0).getLong("updateUserAgentTime", 0L) < C5735bn.f21294e) {
            return context.getSharedPreferences("jutui_sp", 0).getString("userAgent_encode", "");
        }
        try {
            String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
            if (C2310e1.m1476a(defaultUserAgent)) {
                defaultUserAgent = System.getProperty("http.agent");
            }
            c2322i1.f3282a = defaultUserAgent;
            String strM1316b = C2148d.m1316b(defaultUserAgent);
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("jutui_sp", 0).edit();
            editorEdit.putString("userAgent_encode", strM1316b);
            editorEdit.commit();
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences.Editor editorEdit2 = context.getSharedPreferences("jutui_sp", 0).edit();
            editorEdit2.putLong("updateUserAgentTime", jCurrentTimeMillis);
            editorEdit2.commit();
            return defaultUserAgent;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m1507b(C2322i1 c2322i1, Context context) {
        c2322i1.getClass();
        if (TextUtils.isEmpty(context.getSharedPreferences("jutui_sp", 0).getString("userAgent_encode", "")) || System.currentTimeMillis() - context.getSharedPreferences("jutui_sp", 0).getLong("updateUserAgentTime", 0L) >= C5735bn.f21294e) {
            try {
                String userAgentString = new WebView(context).getSettings().getUserAgentString();
                if (C2310e1.m1476a(userAgentString)) {
                    userAgentString = System.getProperty("http.agent");
                }
                c2322i1.f3282a = userAgentString;
                String strM1316b = C2148d.m1316b(userAgentString);
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("jutui_sp", 0).edit();
                editorEdit.putString("userAgent_encode", strM1316b);
                editorEdit.commit();
                long jCurrentTimeMillis = System.currentTimeMillis();
                SharedPreferences.Editor editorEdit2 = context.getSharedPreferences("jutui_sp", 0).edit();
                editorEdit2.putLong("updateUserAgentTime", jCurrentTimeMillis);
                editorEdit2.commit();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C2322i1 m1505a() {
        if (f3281b == null) {
            synchronized (C2322i1.class) {
                try {
                    if (f3281b == null) {
                        f3281b = new C2322i1();
                    }
                } finally {
                }
            }
        }
        return f3281b;
    }
}
