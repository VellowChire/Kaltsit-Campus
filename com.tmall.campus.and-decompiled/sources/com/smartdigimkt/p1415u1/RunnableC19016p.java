package com.smartdigimkt.p1415u1;

import android.content.Context;
import android.view.animation.TranslateAnimation;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1372n2.AbstractC18344z;
import com.smartdigimkt.p1378o2.C18398c;
import com.smartdigimkt.p1378o2.InterfaceC18397b;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.WebLandpagePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.web.BaseWebView;

/* JADX INFO: renamed from: com.smartdigimkt.u1.p */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19016p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f70163a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WebLandpagePlayerView f70164b;

    public RunnableC19016p(WebLandpagePlayerView webLandpagePlayerView, Context context) {
        this.f70164b = webLandpagePlayerView;
        this.f70163a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebLandpagePlayerView webLandpagePlayerView = this.f70164b;
        Context context = this.f70163a;
        int i = WebLandpagePlayerView.f69533S;
        webLandpagePlayerView.getClass();
        try {
            webLandpagePlayerView.f69538F = new BaseWebView(context);
            webLandpagePlayerView.f69542J = new C18398c(webLandpagePlayerView.f69523p);
            webLandpagePlayerView.f69538F.setBackgroundColor(-1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, webLandpagePlayerView.getMeasuredHeight());
            webLandpagePlayerView.f69538F.setVisibility(8);
            webLandpagePlayerView.addView(webLandpagePlayerView.f69538F, layoutParams);
            AbstractC18344z.m77355a(context);
            AbstractC18344z.m77358a((WebView) webLandpagePlayerView.f69538F, (InterfaceC18397b) webLandpagePlayerView, false);
            webLandpagePlayerView.f69538F.setDownloadListener(new C19018r(webLandpagePlayerView, context));
            webLandpagePlayerView.f69546N = true;
        } catch (Throwable unused) {
            webLandpagePlayerView.f69546N = false;
        }
        WebLandpagePlayerView webLandpagePlayerView2 = this.f70164b;
        if (webLandpagePlayerView2.f69536D == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -webLandpagePlayerView2.getMeasuredHeight());
            webLandpagePlayerView2.f69536D = translateAnimation;
            translateAnimation.setFillAfter(true);
            webLandpagePlayerView2.f69536D.setDuration(1200L);
        }
        if (webLandpagePlayerView2.f69537E == null) {
            TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, webLandpagePlayerView2.getMeasuredHeight(), 0.0f);
            webLandpagePlayerView2.f69537E = translateAnimation2;
            translateAnimation2.setFillAfter(true);
            webLandpagePlayerView2.f69537E.setDuration(1200L);
            webLandpagePlayerView2.f69537E.setAnimationListener(new AnimationAnimationListenerC19017q(webLandpagePlayerView2));
        }
    }
}
