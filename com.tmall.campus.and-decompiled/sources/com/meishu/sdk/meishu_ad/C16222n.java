package com.meishu.sdk.meishu_ad;

import android.util.DisplayMetrics;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16099m;
import com.meishu.sdk.core.view.DownloadView;
import com.meishu.sdk.meishu_ad.splash.C16264c;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.n */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16222n extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16264c f60601a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RelativeLayout f60602b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ImageView f60603c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ImageView f60604d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ RelativeLayout f60605e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ImageView f60606f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ TextView f60607g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ TextView f60608h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ TextView f60609i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ImageView f60610j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C16276v f60611k;

    public C16222n(C16276v c16276v, C16264c c16264c, RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, ImageView imageView3, TextView textView, TextView textView2, TextView textView3, ImageView imageView4) {
        this.f60611k = c16276v;
        this.f60601a = c16264c;
        this.f60602b = relativeLayout;
        this.f60603c = imageView;
        this.f60604d = imageView2;
        this.f60605e = relativeLayout2;
        this.f60606f = imageView3;
        this.f60607g = textView;
        this.f60608h = textView2;
        this.f60609i = textView3;
        this.f60610j = imageView4;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        int iM71930a = C16099m.m71930a(this.f60611k.f60867a);
        C16264c c16264c = this.f60601a;
        boolean z = c16264c != null && DownloadView.isDownloadStyleAd(c16264c.f60813b);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f60602b.getLayoutParams();
        double d = iM71930a;
        double d2 = d * 13.7d;
        int i = ((int) d2) / 100;
        layoutParams.width = i;
        layoutParams.height = i;
        layoutParams.bottomMargin = ((int) (3.8d * d)) / 100;
        this.f60602b.setLayoutParams(layoutParams);
        this.f60603c.setLayoutParams(layoutParams);
        int i2 = ((int) (d2 * 0.592d)) / 100;
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f60604d.getLayoutParams();
        layoutParams2.width = i2;
        layoutParams2.height = i2;
        layoutParams2.addRule(13);
        this.f60604d.setLayoutParams(layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f60605e.getLayoutParams();
        layoutParams3.bottomMargin = ((int) (2.8d * d)) / 100;
        layoutParams3.topMargin = i;
        layoutParams3.width = i;
        layoutParams3.height = i;
        this.f60605e.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f60606f.getLayoutParams();
        layoutParams4.addRule(12);
        layoutParams4.addRule(14);
        this.f60606f.setLayoutParams(layoutParams4);
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.f60607g.getLayoutParams();
        layoutParams5.bottomMargin = ((int) (0.9d * d)) / 100;
        this.f60607g.setLayoutParams(layoutParams5);
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) this.f60608h.getLayoutParams();
        layoutParams6.bottomMargin = ((int) (4.9d * d)) / 100;
        if (z) {
            layoutParams6.bottomMargin = ((int) (6.9d * d)) / 100;
        }
        this.f60608h.setLayoutParams(layoutParams6);
        DisplayMetrics displayMetrics = this.f60611k.f60867a.getResources().getDisplayMetrics();
        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) this.f60609i.getLayoutParams();
        int i3 = ((int) (((double) displayMetrics.widthPixels) * 13.7d)) / 100;
        layoutParams7.leftMargin = i3;
        layoutParams7.rightMargin = i3;
        layoutParams7.bottomMargin = ((int) (5.7d * d)) / 100;
        if (z) {
            layoutParams7.bottomMargin = ((int) (6.7d * d)) / 100;
        }
        layoutParams7.height = (iM71930a * 6) / 100;
        this.f60609i.setLayoutParams(layoutParams7);
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) this.f60610j.getLayoutParams();
        layoutParams8.bottomMargin = ((int) (d * 1.8d)) / 100;
        layoutParams8.rightMargin = ((int) (((double) displayMetrics.widthPixels) * 3.6d)) / 100;
        this.f60610j.setLayoutParams(layoutParams8);
    }
}
