package p007cj.mobile.p013jt.core.p014ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.p013jt.common.utils.C2356x;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.i */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC2570i extends WebView implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final Context f4012a;

    public ViewOnTouchListenerC2570i(Context context) {
        this(context, null);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            motionEvent.getX();
            motionEvent.getY();
            return false;
        }
        if (action != 1 && action != 2) {
            return false;
        }
        motionEvent.getX();
        motionEvent.getY();
        return false;
    }

    public ViewOnTouchListenerC2570i(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewOnTouchListenerC2570i(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4012a = context;
        m1767a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1767a() {
        WebView.setWebContentsDebuggingEnabled(false);
        setAnimationCacheEnabled(true);
        setDrawingCacheEnabled(true);
        setOverScrollMode(2);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        CookieManager.getInstance().setAcceptCookie(true);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName(SymbolExpUtil.CHARSET_UTF8);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setGeolocationEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setSavePassword(false);
        settings.setSaveFormData(true);
        settings.setAppCacheEnabled(true);
        if (getContext() != null) {
            try {
                settings.setAppCachePath(C2356x.m1551a(getContext()).getAbsolutePath());
            } catch (Exception unused) {
            }
        }
        settings.setCacheMode(-1);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setLoadsImagesAutomatically(true);
        settings.setBlockNetworkImage(false);
        settings.setBlockNetworkLoads(false);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDatabaseEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setSaveFormData(true);
        settings.setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus(130);
        setEnabled(true);
    }
}
