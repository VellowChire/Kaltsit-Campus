package com.smartdigimkt.p1365m1;

import android.text.TextUtils;
import com.smartdigimkt.p1438y0.InterfaceC19215b;
import com.smartdigimkt.sdk.basead.mraid.MraidBaseWebView;
import com.taobao.android.weex_framework.event.MUSEvent;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m1.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C18221o {

    /* JADX INFO: renamed from: a */
    public MraidBaseWebView f67654a;

    /* JADX INFO: renamed from: b */
    public InterfaceC19215b f67655b;

    /* JADX INFO: renamed from: a */
    public final void m77282a() {
        MraidBaseWebView mraidBaseWebView = this.f67654a;
        String strEncode = "close";
        try {
            strEncode = URLEncoder.encode("close", "UTF-8");
        } catch (Throwable unused) {
        }
        String str = "javascript:window.mraidbridge.nativeCallComplete('" + strEncode + "');";
        if (mraidBaseWebView != null) {
            try {
                mraidBaseWebView.loadUrl(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        try {
            InterfaceC19215b interfaceC19215b = this.f67655b;
            if (interfaceC19215b != null) {
                interfaceC19215b.close();
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m77285b(String str) {
        MraidBaseWebView mraidBaseWebView = this.f67654a;
        String strEncode = "open";
        try {
            strEncode = URLEncoder.encode("open", "UTF-8");
        } catch (Throwable unused) {
        }
        String str2 = "javascript:window.mraidbridge.nativeCallComplete('" + strEncode + "');";
        if (mraidBaseWebView != null) {
            try {
                mraidBaseWebView.loadUrl(str2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        try {
            String strOptString = new JSONObject(str).optString("url");
            if (this.f67655b == null || TextUtils.isEmpty(strOptString)) {
                return;
            }
            this.f67655b.mo77278a(strOptString);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m77286c(String str) {
        MraidBaseWebView mraidBaseWebView = this.f67654a;
        String strEncode = "useCustomClose";
        try {
            strEncode = URLEncoder.encode("useCustomClose", "UTF-8");
        } catch (Throwable unused) {
        }
        String str2 = "javascript:window.mraidbridge.nativeCallComplete('" + strEncode + "');";
        if (mraidBaseWebView != null) {
            try {
                mraidBaseWebView.loadUrl(str2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        try {
            String strOptString = new JSONObject(str).optString("shouldUseCustomClose");
            if (TextUtils.isEmpty(strOptString) || this.f67655b == null) {
                return;
            }
            this.f67655b.mo77280a(strOptString.toLowerCase().equals("true"));
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77283a(String str) {
        MraidBaseWebView mraidBaseWebView = this.f67654a;
        String strEncode = "expand";
        try {
            strEncode = URLEncoder.encode("expand", "UTF-8");
        } catch (Throwable unused) {
        }
        String str2 = "javascript:window.mraidbridge.nativeCallComplete('" + strEncode + "');";
        if (mraidBaseWebView != null) {
            try {
                mraidBaseWebView.loadUrl(str2);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            String strOptString2 = jSONObject.optString("shouldUseCustomClose");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || this.f67655b == null) {
                return;
            }
            this.f67655b.mo77279a(strOptString, strOptString2.toLowerCase().equals("true"));
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m77284b() {
        MraidBaseWebView mraidBaseWebView = this.f67654a;
        String strEncode = MUSEvent.ON_UNLOAD;
        try {
            strEncode = URLEncoder.encode(MUSEvent.ON_UNLOAD, "UTF-8");
        } catch (Throwable unused) {
        }
        String str = "javascript:window.mraidbridge.nativeCallComplete('" + strEncode + "');";
        if (mraidBaseWebView != null) {
            try {
                mraidBaseWebView.loadUrl(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        try {
            InterfaceC19215b interfaceC19215b = this.f67655b;
            if (interfaceC19215b != null) {
                interfaceC19215b.mo77277a();
            }
        } catch (Throwable unused2) {
        }
    }
}
