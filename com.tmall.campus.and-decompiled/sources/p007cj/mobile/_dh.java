package p007cj.mobile;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;

/* JADX INFO: loaded from: classes.dex */
public final class _dh implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _di f716_a;

    public _dh(_di _diVar) {
        this.f716_a = _diVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.f716_a.f717_a.getContentHeight() > 0) {
            this.f716_a.f717_a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            _di _diVar = this.f716_a;
            int screenRealWidth = ScreenUtils.getScreenRealWidth(_diVar.getContext());
            int screenRealHeight = ScreenUtils.getScreenRealHeight(_diVar.getContext());
            int contentHeight = _diVar.f717_a.getContentHeight();
            int width = _diVar.f717_a.getWidth();
            Logger.m1203d("FeedBackWebView", "adjustWebViewSize contentWidth=" + width + ", contentHeight=" + contentHeight);
            double d = (double) screenRealWidth;
            int i = (int) (d * 0.9d);
            double d2 = (double) screenRealHeight;
            int i2 = (int) (0.9d * d2);
            if (width > 0) {
                screenRealWidth = width;
            }
            int iMin = Math.min(screenRealWidth, i);
            int iMin2 = Math.min(contentHeight, i2);
            int iMax = Math.max(iMin, (int) (d * 0.5d));
            int iMax2 = Math.max(iMin2, (int) (d2 * 0.5d));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) _diVar.f717_a.getLayoutParams();
            layoutParams.width = iMax;
            layoutParams.height = iMax2;
            layoutParams.gravity = 17;
            _diVar.f717_a.setLayoutParams(layoutParams);
            Logger.m1203d("FeedBackWebView", "WebView size adjusted: " + iMax + "x" + iMax2);
        }
    }
}
