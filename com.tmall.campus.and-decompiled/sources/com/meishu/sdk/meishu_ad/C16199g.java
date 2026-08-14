package com.meishu.sdk.meishu_ad;

import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.meishu_ad.splash.MeishuSplashRootView;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.g */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16199g extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MeishuSplashRootView f60522a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LinearLayout f60523b;

    public C16199g(C16276v c16276v, MeishuSplashRootView meishuSplashRootView, LinearLayout linearLayout) {
        this.f60522a = meishuSplashRootView;
        this.f60523b = linearLayout;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        int measuredHeight = this.f60522a.getMeasuredHeight();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f60523b.getLayoutParams();
        layoutParams.bottomMargin = (int) (((double) measuredHeight) * 0.1d);
        this.f60523b.setLayoutParams(layoutParams);
    }
}
