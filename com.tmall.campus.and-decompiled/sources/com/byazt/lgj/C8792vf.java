package com.byazt.lgj;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7109r;
import com.byazt.p404hb.C8107vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11194fo;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.lgj.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1531, 16})
public final class C8792vf {

    /* JADX INFO: renamed from: com.byazt.lgj.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        C8107vf mo34559vf(String str, C11194fo.vf vfVar, String str2);

        /* JADX INFO: renamed from: vf */
        boolean mo34560vf();
    }

    /* JADX INFO: renamed from: vf */
    public static C8107vf m40903vf(WebView webView, C7088k c7088k, String str, vf vfVar) {
        C7109r next;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C11194fo.vf vfVarM54931vf = C11194fo.m54931vf(str);
        boolean z = vfVar != null && vfVar.mo34560vf();
        if (vfVarM54931vf == C11194fo.vf.IMAGE || !z || c7088k == null) {
            next = null;
        } else {
            Iterator<C7109r> it = c7088k.m28346pv().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (!TextUtils.isEmpty(next.m28759vf()) && !TextUtils.isEmpty(str)) {
                    String strM28759vf = next.m28759vf();
                    if (strM28759vf.startsWith("https")) {
                        strM28759vf = strM28759vf.replaceFirst("https", "http");
                    }
                    if ((str.startsWith("https") ? str.replaceFirst("https", "http") : str).equals(strM28759vf)) {
                        break;
                    }
                }
            }
            next = null;
        }
        if (vfVarM54931vf == C11194fo.vf.IMAGE) {
            C8107vf c8107vf = new C8107vf();
            c8107vf.m36451vf(5);
            c8107vf.m36452vf(m40902vf(str, C8791a.m40888a(c7088k, str)));
            return c8107vf;
        }
        if (next == null) {
            if (vfVar == null) {
                return null;
            }
            return vfVar.mo34559vf(str, vfVarM54931vf, "");
        }
        C8107vf c8107vf2 = new C8107vf();
        c8107vf2.m36452vf(m40902vf(str, next.m28757mj()));
        c8107vf2.m36451vf(5);
        return c8107vf2;
    }

    /* JADX INFO: renamed from: vf */
    private static WebResourceResponse m40902vf(String str, String str2) {
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream inputStreamM40085vf = C8661a.m40085vf(str, str2);
            if (inputStreamM40085vf == null) {
                return null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(C11194fo.vf.IMAGE.getType(), SymbolExpUtil.CHARSET_UTF8, inputStreamM40085vf);
            try {
                Map<String, String> responseHeaders = webResourceResponse2.getResponseHeaders();
                if (responseHeaders == null) {
                    responseHeaders = new HashMap<>();
                }
                responseHeaders.put("Access-Control-Allow-Origin", AtomString.ATOM__star_);
                webResourceResponse2.setResponseHeaders(responseHeaders);
                return webResourceResponse2;
            } catch (Throwable th) {
                th = th;
                webResourceResponse = webResourceResponse2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        C8826qa.m41128t("CacheInterceptUtil", "get image WebResourceResponse error", th);
        return webResourceResponse;
    }
}
