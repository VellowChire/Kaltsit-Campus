package com.byazt.ogx;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.byazt.lrx.SSWebView;
import com.byazt.p399gv.C8075y;
import com.byazt.p575oy.C9390c;
import com.byazt.p615qt.C9665i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10663a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEBUG_UI_NOTIFY, 2343})
public class EcBackUpWebView extends SSWebView {
    public EcBackUpWebView(Context context) {
        super(context);
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.ogx.EcBackUpWebView.1
            @Override // java.lang.Runnable
            public void run() {
                EcBackUpWebView.this.m43848w();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m43848w() {
        setWebViewClient(new WebViewClient() { // from class: com.byazt.ogx.EcBackUpWebView.2
            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                if (renderProcessGoneDetail.didCrash()) {
                    if (webView != null) {
                        ViewGroup viewGroup = (ViewGroup) webView.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(webView);
                        }
                        webView.destroy();
                        C9665i.m46183vf().m46186a();
                    }
                    return true;
                }
                if (webView != null) {
                    ViewGroup viewGroup2 = (ViewGroup) webView.getParent();
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(webView);
                    }
                    webView.destroy();
                    C9665i.m46183vf().m46186a();
                }
                return true;
            }
        });
        setWebChromeClient(new WebChromeClient());
        C10663a c10663aM52358qh = C9390c.m44357a().m52358qh();
        if (c10663aM52358qh != null) {
            String strM52098dt = c10663aM52358qh.m52098dt();
            if (!TextUtils.isEmpty(strM52098dt)) {
                loadUrl(strM52098dt);
                return;
            }
        }
        loadUrl("https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/pattern-aggregation/pattern-aggregation-eCommerce-abtest/shoppingMall-defaultPage/index.html");
    }

    @Override // com.byazt.lrx.SSWebView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        super.destroy();
    }
}
