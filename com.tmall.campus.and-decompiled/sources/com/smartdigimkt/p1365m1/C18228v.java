package com.smartdigimkt.p1365m1;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.smartdigimkt.p1295b1.InterfaceC17531f;
import com.smartdigimkt.p1302c1.AbstractC17588c;
import com.smartdigimkt.sdk.basead.mraid.MraidBaseWebView;
import com.taobao.android.weex_framework.event.MUSEvent;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m1.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C18228v extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public final MraidBaseWebView f67669a;

    /* JADX INFO: renamed from: b */
    public InterfaceC17531f f67670b;

    public C18228v(MraidBaseWebView mraidBaseWebView) {
        this.f67669a = mraidBaseWebView;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0149 A[Catch: all -> 0x01e0, TryCatch #0 {all -> 0x01e0, blocks: (B:81:0x0143, B:84:0x0149, B:85:0x0151, B:110:0x0198, B:114:0x01a5, B:113:0x01a3, B:115:0x01a9, B:119:0x01b6, B:118:0x01b4, B:120:0x01ba, B:121:0x01c5, B:122:0x01d0, B:126:0x01dd, B:125:0x01db, B:87:0x0155, B:90:0x0160, B:93:0x016a, B:96:0x0174, B:99:0x017f), top: B:133:0x0143 }] */
    @Override // android.webkit.WebChromeClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        C18207a c18207a;
        Object jsObject;
        Set<String> setUnmodifiableSet;
        MraidBaseWebView mraidBaseWebView;
        String strEncode;
        C18208b signalCommunication = this.f67669a.getSignalCommunication();
        byte b = 0;
        if (signalCommunication != null && str3 != null) {
            String[] strArr = AbstractC17588c.f65241a;
            for (int i = 0; i < 4; i++) {
                if (strArr[i].equals(str3)) {
                    if ("wv_hybrid:".equals(str3) || "mraid:".equals(str3) || "ssp:".equals(str3) || "mvb_hybrid:".equals(str3)) {
                        String[] strArr2 = AbstractC17588c.f65241a;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        if (str2 == null) {
                            c18207a = null;
                            if (c18207a != null && (jsObject = signalCommunication.f67636a.getJsObject(null)) != null) {
                                try {
                                    if (!(jsObject instanceof C18221o)) {
                                        String str4 = c18207a.f67634a;
                                        switch (str4.hashCode()) {
                                            case -1289167206:
                                                b = str4.equals("expand") ? (byte) 4 : (byte) -1;
                                                break;
                                            case -840442113:
                                                if (str4.equals(MUSEvent.ON_UNLOAD)) {
                                                    b = 2;
                                                    break;
                                                }
                                                break;
                                            case 3417674:
                                                if (str4.equals("open")) {
                                                    break;
                                                }
                                                break;
                                            case 94756344:
                                                if (str4.equals("close")) {
                                                    b = 1;
                                                    break;
                                                }
                                                break;
                                            case 1614272768:
                                                if (str4.equals("useCustomClose")) {
                                                    b = 3;
                                                    break;
                                                }
                                                break;
                                            default:
                                                break;
                                        }
                                        String str5 = "{}";
                                        if (b == 0) {
                                            C18221o c18221o = (C18221o) jsObject;
                                            if (!TextUtils.isEmpty(c18207a.f67635b)) {
                                                str5 = c18207a.f67635b;
                                            }
                                            c18221o.m77285b(str5);
                                        } else if (b == 1) {
                                            TextUtils.isEmpty(c18207a.f67635b);
                                            ((C18221o) jsObject).m77282a();
                                        } else if (b == 2) {
                                            TextUtils.isEmpty(c18207a.f67635b);
                                            ((C18221o) jsObject).m77284b();
                                        } else if (b == 3) {
                                            C18221o c18221o2 = (C18221o) jsObject;
                                            if (!TextUtils.isEmpty(c18207a.f67635b)) {
                                                str5 = c18207a.f67635b;
                                            }
                                            c18221o2.m77286c(str5);
                                        } else if (b == 4) {
                                            C18221o c18221o3 = (C18221o) jsObject;
                                            if (!TextUtils.isEmpty(c18207a.f67635b)) {
                                                str5 = c18207a.f67635b;
                                            }
                                            c18221o3.m77283a(str5);
                                        }
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        } else {
                            c18207a = new C18207a();
                            Uri uri = Uri.parse(str2);
                            String scheme = uri.getScheme();
                            if (!TextUtils.isEmpty(scheme) && scheme.contains("mraid")) {
                                String host = uri.getHost();
                                c18207a.f67634a = host;
                                if (signalCommunication.f67637b.contains(host) || (mraidBaseWebView = signalCommunication.f67636a) == null) {
                                    String encodedQuery = uri.getEncodedQuery();
                                    if (encodedQuery == null) {
                                        setUnmodifiableSet = Collections.emptySet();
                                    } else {
                                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                                        int i2 = 0;
                                        do {
                                            int iIndexOf = encodedQuery.indexOf(38, i2);
                                            if (iIndexOf == -1) {
                                                iIndexOf = encodedQuery.length();
                                            }
                                            int iIndexOf2 = encodedQuery.indexOf(61, i2);
                                            if (iIndexOf2 > iIndexOf || iIndexOf2 == -1) {
                                                iIndexOf2 = iIndexOf;
                                            }
                                            linkedHashSet.add(Uri.decode(encodedQuery.substring(i2, iIndexOf2)));
                                            i2 = iIndexOf + 1;
                                        } while (i2 < encodedQuery.length());
                                        setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
                                    }
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        for (String str6 : setUnmodifiableSet) {
                                            jSONObject.put(str6, uri.getQueryParameter(str6));
                                        }
                                        c18207a.f67635b = jSONObject.toString();
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                    if (c18207a != null) {
                                        if (!(jsObject instanceof C18221o)) {
                                        }
                                    }
                                } else {
                                    try {
                                        strEncode = URLEncoder.encode(host, "UTF-8");
                                    } catch (Throwable unused2) {
                                        strEncode = host;
                                    }
                                    try {
                                        mraidBaseWebView.loadUrl("javascript:window.mraidbridge.nativeCallComplete('" + strEncode + "');");
                                    } catch (Throwable th) {
                                        th.printStackTrace();
                                    }
                                    MraidBaseWebView mraidBaseWebView2 = signalCommunication.f67636a;
                                    String strEncode2 = "Specified command is not implemented";
                                    try {
                                        strEncode2 = URLEncoder.encode("Specified command is not implemented", "UTF-8");
                                        host = URLEncoder.encode(host, "UTF-8");
                                    } catch (Throwable unused3) {
                                    }
                                    String str7 = String.format("javascript:window.mraidbridge.fireErrorEvent('%1s', '%2s');", strEncode2, host);
                                    if (mraidBaseWebView2 != null) {
                                        try {
                                            mraidBaseWebView2.loadUrl(str7);
                                        } catch (Throwable th2) {
                                            th2.printStackTrace();
                                        }
                                    }
                                    c18207a = null;
                                    if (c18207a != null) {
                                    }
                                }
                            }
                        }
                    }
                    jsPromptResult.confirm("");
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
    }
}
