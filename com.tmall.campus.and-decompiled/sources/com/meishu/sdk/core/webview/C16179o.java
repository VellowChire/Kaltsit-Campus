package com.meishu.sdk.core.webview;

import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.utils.C16074d1;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16115r0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.core.webview.C16155b;
import com.meishu.sdk.core.webview.listener.InterfaceC16170a;
import com.meishu.sdk.core.webview.listener.InterfaceC16172c;
import com.meishu.sdk.core.webview.listener.InterfaceC16173d;
import com.meishu.sdk.core.webview.listener.InterfaceC16176g;
import com.meishu.sdk.meishu_ad.nativ.C16231d;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.o */
/* JADX INFO: compiled from: WebViewMaker.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16179o {

    /* JADX INFO: renamed from: com.meishu.sdk.core.webview.o$a */
    /* JADX INFO: compiled from: WebViewMaker.java */
    public class a implements InterfaceC16176g {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16155b f60435a;

        public a(C16155b c16155b) {
            this.f60435a = c16155b;
        }

        @Override // com.meishu.sdk.core.webview.listener.InterfaceC16176g
        public boolean onPageFinished(String str, boolean z, boolean z2, int i) {
            if (z && !z2) {
                C16155b c16155b = this.f60435a;
                c16155b.getClass();
                SdkHandler.runOnMainThread(new C16156c(c16155b, false, 1));
            }
            return false;
        }

        @Override // com.meishu.sdk.core.webview.listener.InterfaceC16176g
        public void onPageStarted(String str) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C16183s m72058a(Context context, String str, final InterfaceC16465c interfaceC16465c, C16178n c16178n, InterfaceC16170a interfaceC16170a, InterfaceC16173d interfaceC16173d) {
        Integer num;
        try {
            final boolean z = (interfaceC16465c instanceof C16231d) && AdType.REWARD.value() == ((C16231d) interfaceC16465c).f60669a;
            final C16155b c16155b = new C16155b(new C16155b.b() { // from class: com.meishu.sdk.core.webview.o$$ExternalSyntheticLambda0
                @Override // com.meishu.sdk.core.webview.C16155b.b
                /* JADX INFO: renamed from: a */
                public final void mo72043a(boolean z2, int i) {
                    C16179o.m72062a(interfaceC16465c, z, z2, i);
                }
            });
            WebView webView = new WebView(new ContextWrapper(context));
            webView.setScrollBarStyle(0);
            WebSettings settings = webView.getSettings();
            settings.setSavePassword(false);
            settings.setCacheMode(-1);
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setAllowFileAccess(false);
            settings.setAppCachePath(context.getCacheDir().getAbsolutePath());
            settings.setAppCacheEnabled(true);
            settings.setMixedContentMode(0);
            C16160g c16160g = new C16160g(str);
            c16160g.m72048a(interfaceC16170a);
            c16160g.m72048a(new a(c16155b));
            webView.setDownloadListener(C16157d.m72044a(context));
            C16159f c16159f = new C16159f(context, str, c16160g);
            c16159f.f60412f = false;
            webView.setWebViewClient(c16159f);
            webView.setWebChromeClient(new C16158e(str, c16160g));
            if (c16178n != null && (num = c16178n.f60434a) != null) {
                webView.setBackgroundColor(num.intValue());
            }
            C16154a c16154a = new C16154a(interfaceC16465c, webView, c16160g, z);
            c16154a.f60390g = interfaceC16173d;
            c16154a.f60389f = new InterfaceC16172c() { // from class: com.meishu.sdk.core.webview.o$$ExternalSyntheticLambda1
                @Override // com.meishu.sdk.core.webview.listener.InterfaceC16172c
                /* JADX INFO: renamed from: a */
                public final void mo72056a(boolean z2) {
                    C16179o.m72060a(c16155b, z2);
                }
            };
            webView.addJavascriptInterface(c16154a, "ADMateJSBridge");
            m72061a(interfaceC16465c, z, 26, 0);
            m72059a(webView, str);
            return new C16183s(webView, c16159f, c16160g, c16155b);
        } catch (Throwable th) {
            th.printStackTrace();
            if (!(interfaceC16170a instanceof InterfaceC16176g)) {
                return null;
            }
            ((InterfaceC16176g) interfaceC16170a).onPageFinished(str, true, false, -1);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m72062a(InterfaceC16465c interfaceC16465c, boolean z, boolean z2, int i) {
        if (z2) {
            return;
        }
        m72061a(interfaceC16465c, z, 28, i);
    }

    /* JADX INFO: renamed from: a */
    public static void m72060a(C16155b c16155b, boolean z) {
        int i = z ? 0 : 2;
        c16155b.getClass();
        SdkHandler.runOnMainThread(new C16156c(c16155b, z, i));
    }

    /* JADX INFO: renamed from: a */
    public static void m72061a(InterfaceC16465c interfaceC16465c, boolean z, int i, int i2) {
        try {
            BaseAdSlot baseAdSlot = (BaseAdSlot) interfaceC16465c.mo72070a();
            int webTempId = baseAdSlot.getWebTempId();
            if (z && webTempId <= 0) {
                webTempId = baseAdSlot.getRewardTmpId();
            }
            C16110p1.m71948a(baseAdSlot.getEventUrl(), i, i2, "{\"web_temp_id\":" + webTempId + C3781i.f5608d);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m72059a(@NotNull WebView webView, @NotNull String str) throws Throwable {
        String string;
        String str2;
        String strM71844a;
        try {
            strM71844a = C16074d1.m71844a(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!TextUtils.isEmpty(strM71844a)) {
            File file = new File(C16074d1.m71843a(), strM71844a);
            if (file.exists()) {
                StringBuilder sb = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append("\n");
                }
                bufferedReader.close();
                string = sb.toString();
            }
            str2 = string;
            if (TextUtils.isEmpty(str2)) {
                LogUtil.dev("o", "use local webView");
                webView.loadDataWithBaseURL(str, str2, "text/html", "UTF-8", null);
                return;
            } else {
                webView.loadUrl(str);
                return;
            }
        }
        string = null;
        str2 = string;
        if (TextUtils.isEmpty(str2)) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72063a(String str) {
        List<String> list;
        try {
            if (!TextUtils.isEmpty(str) && (list = C16115r0.f60281p) != null && !list.isEmpty()) {
                for (String str2 : list) {
                    if (!TextUtils.isEmpty(str2) && str.toLowerCase().startsWith(str2.toLowerCase())) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
