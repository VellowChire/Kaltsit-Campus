package p007cj.mobile;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.activity.PtgBaseVideoActivity;
import p007cj.mobile.p012fw.widget.web.AdTemplateWebView;

/* JADX INFO: loaded from: classes.dex */
public final class _di extends FrameLayout {

    /* JADX INFO: renamed from: _a */
    public AdTemplateWebView f717_a;

    /* JADX INFO: renamed from: _b */
    public View f718_b;

    /* JADX INFO: renamed from: _c */
    public FrameLayout f719_c;

    /* JADX INFO: renamed from: _d */
    public boolean f720_d;

    public _di(PtgBaseVideoActivity ptgBaseVideoActivity) {
        super(ptgBaseVideoActivity);
        this.f720_d = false;
        m564_a(ptgBaseVideoActivity);
    }

    /* JADX INFO: renamed from: _a */
    public final void m563_a() {
        if (this.f720_d) {
            Logger.m1203d("FeedBackWebView", "dismiss");
            AdTemplateWebView adTemplateWebView = this.f717_a;
            if (adTemplateWebView != null) {
                adTemplateWebView.stopLoading();
                this.f717_a.destroy();
            }
            setVisibility(8);
            this.f720_d = false;
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this);
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m564_a(PtgBaseVideoActivity ptgBaseVideoActivity) {
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setVisibility(8);
        this.f718_b = new View(getContext());
        this.f718_b.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f718_b.setBackgroundColor(Color.parseColor("#80000000"));
        this.f718_b.setOnClickListener(new _dg(this));
        this.f719_c = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.f719_c.setLayoutParams(layoutParams);
        this.f717_a = new AdTemplateWebView(getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        this.f717_a.setLayoutParams(layoutParams2);
        this.f717_a.setBackgroundColor(-1);
        this.f717_a.getViewTreeObserver().addOnGlobalLayoutListener(new _dh(this));
        this.f719_c.addView(this.f717_a);
        addView(this.f718_b);
        addView(this.f719_c);
    }

    /* JADX INFO: renamed from: _a */
    public final void m565_a(String str, FrameLayout frameLayout) {
        Logger.m1203d("FeedBackWebView", "show: " + str);
        frameLayout.addView(this);
        setVisibility(0);
        this.f720_d = true;
        if (str == null || str.isEmpty()) {
            Logger.m1206e("FeedBackWebView", "feedbackUrl is empty");
        } else {
            this.f717_a.loadUrl(str);
        }
    }

    public AdTemplateWebView getWebView() {
        return this.f717_a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m563_a();
        this.f719_c = null;
        this.f718_b = null;
    }

    public void setWebViewBridgeListener(_p4 _p4Var) {
        AdTemplateWebView adTemplateWebView = this.f717_a;
        if (adTemplateWebView != null) {
            adTemplateWebView.setWebViewBridgeListener(_p4Var);
        }
    }
}
