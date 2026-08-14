package com.byazt.p766xg;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.ali.user.mobile.login.action.LoginResActions;
import com.byazt.lrx.SSWebView;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xg.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 317, 88})
public class C10716fo {

    /* JADX INFO: renamed from: a */
    public static final AtomicBoolean f49045a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public static volatile String f49046vf = "";

    /* JADX INFO: renamed from: vf */
    public static String m52598vf() {
        String strConcat;
        try {
            strConcat = System.getProperty("http.agent");
        } catch (Exception unused) {
            strConcat = "unKnow";
        }
        StringBuilder sb = new StringBuilder();
        if (strConcat == null) {
            return "";
        }
        int iLastIndexOf = strConcat.lastIndexOf(";");
        if (iLastIndexOf != -1 && strConcat.length() > iLastIndexOf) {
            int i = iLastIndexOf + 1;
            String strSubstring = strConcat.substring(0, i);
            strConcat = strSubstring.concat(TextNode.PADDING_TEXT + Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry() + ";").concat(strConcat.substring(i));
        }
        int length = strConcat.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strConcat.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static String m52599vf(Context context, InterfaceC9827vf interfaceC9827vf, boolean z, boolean z2, int i) {
        if (!TextUtils.isEmpty(f49046vf)) {
            return f49046vf;
        }
        return m52601vf(z, context, interfaceC9827vf, z2, i);
    }

    /* JADX INFO: renamed from: vf */
    private static String m52601vf(boolean z, Context context, InterfaceC9827vf interfaceC9827vf, boolean z2, int i) {
        String string;
        long j;
        try {
            String strM52691a = C10723y.m52691a("sdk_local_web_ua", "", interfaceC9827vf);
            if (TextUtils.isEmpty(strM52691a)) {
                string = null;
                j = 0;
            } else {
                JSONObject jSONObject = new JSONObject(strM52691a);
                string = jSONObject.getString("value");
                j = jSONObject.getLong("time");
                f49046vf = string;
            }
        } catch (Throwable unused) {
        }
        if (!z && z2) {
            return f49046vf;
        }
        if (TextUtils.isEmpty(string)) {
            m52597t(context, interfaceC9827vf, i);
        } else if (System.currentTimeMillis() - j > 259200000 && f49045a.compareAndSet(false, true)) {
            m52595a(context, interfaceC9827vf, i);
        }
        return f49046vf;
    }

    /* JADX INFO: renamed from: a */
    private static void m52595a(final Context context, final InterfaceC9827vf interfaceC9827vf, final int i) {
        ((InterfaceC9804fj) C9619dt.getService("thread_service")).getIoExecutor().execute(new AbstractRunnableC10183mj("tt-webua") { // from class: com.byazt.xg.fo.1
            @Override // java.lang.Runnable
            public void run() {
                C10716fo.m52597t(context, interfaceC9827vf, i);
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.xg.fo$2, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 317, LoginResActions.LoginFailCode.UCC_LOGIN_EXCEPTION})
    public static class AnonymousClass2 implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC9827vf f49050a;

        /* JADX INFO: renamed from: t */
        public final /* synthetic */ int f49051t;

        /* JADX INFO: renamed from: vf */
        public final /* synthetic */ Context f49052vf;

        public AnonymousClass2(Context context, InterfaceC9827vf interfaceC9827vf, int i) {
            this.f49052vf = context;
            this.f49050a = interfaceC9827vf;
            this.f49051t = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String unused = C10716fo.f49046vf = C10716fo.m52596t(new SSWebView(this.f49052vf).getUserAgentString());
                C10723y.m52699vf("sdk_local_web_ua", C10716fo.f49046vf, this.f49050a, this.f49051t);
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m52597t(Context context, InterfaceC9827vf interfaceC9827vf, int i) {
        try {
            f49046vf = m52596t(WebSettings.getDefaultUserAgent(context));
            C10723y.m52699vf("sdk_local_web_ua", f49046vf, interfaceC9827vf, i);
            f49045a.set(false);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static String m52596t(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }
}
