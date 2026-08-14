package com.byazt.p505ln;

import android.annotation.TargetApi;
import android.os.Looper;
import android.webkit.WebView;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ln.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 417})
public class C8814h {

    /* JADX INFO: renamed from: vf */
    public static final vf f39082vf = new a();

    /* JADX INFO: renamed from: com.byazt.ln.h$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 236, MediaPlayer.MEDIA_PLAYER_OPTION_FORCE_CLOSE_CODEC})
    public static class vf {
        private vf() {
        }

        /* JADX INFO: renamed from: vf */
        public void mo41005vf(final WebView webView, final String str) {
            if (webView == null) {
                return;
            }
            C8814h.m41001a(new Runnable() { // from class: com.byazt.ln.h.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        webView.loadUrl(str);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.byazt.ln.h$a */
    @TargetApi(19)
    @InterfaceC10114vf(m49241vf = {0, 1, 236, 1214})
    public static class a extends vf {
        private a() {
            super();
        }

        @Override // com.byazt.p505ln.C8814h.vf
        /* JADX INFO: renamed from: vf */
        public void mo41005vf(final WebView webView, final String str) {
            if (webView == null) {
                return;
            }
            C8814h.m41001a(new Runnable() { // from class: com.byazt.ln.h.a.1
                @Override // java.lang.Runnable
                public void run() {
                    String str2 = str;
                    if (str2 != null && str2.startsWith("javascript:")) {
                        try {
                            webView.evaluateJavascript(str, null);
                            return;
                        } catch (Throwable th) {
                            boolean z = th instanceof IllegalStateException;
                        }
                    }
                    try {
                        webView.loadUrl(str);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: vf */
    public static void m41002vf(WebView webView, String str) {
        f39082vf.mo41005vf(webView, str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m41003vf(InterfaceC9139dt interfaceC9139dt, String str) {
        f39082vf.mo41005vf(interfaceC9139dt.getWebView(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m41001a(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            C8811fo.m40998a().post(runnable);
        }
    }
}
