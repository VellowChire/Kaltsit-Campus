package com.p1574uc.webview.export;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.Rect;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.print.PrintDocumentAdapter;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.p1574uc.webview.base.C23688b;
import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.base.p1576io.C23699c;
import com.p1574uc.webview.base.task.C23709d;
import com.p1574uc.webview.base.timing.C23712a;
import com.p1574uc.webview.base.timing.TraceEvent;
import com.p1574uc.webview.export.extension.Sdk2CoreHost;
import com.p1574uc.webview.export.extension.StorageUtils;
import com.p1574uc.webview.export.extension.UCExtension;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.C23767f;
import com.p1574uc.webview.internal.android.WebViewAndroid;
import com.p1574uc.webview.internal.interfaces.IPlatformPort;
import com.p1574uc.webview.internal.interfaces.IWebView;
import com.p1574uc.webview.internal.interfaces.IWebViewExtension;
import com.p1574uc.webview.internal.interfaces.IWebViewOverride;
import com.p1574uc.webview.internal.setup.C23808l;
import com.p1574uc.webview.internal.setup.C23811o;
import com.p1574uc.webview.internal.stats.C23822b;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class WebView extends FrameLayout implements IWebViewOverride {
    public static final int CORE_TYPE_ANDROID = 2;
    public static final int CORE_TYPE_INVALID = 0;
    public static final int CORE_TYPE_U3 = 1;
    public static final int CORE_TYPE_U4 = 3;
    public static final int CREATE_FLAG_FORCE_USING_SYSTEM = 2;
    public static final int CREATE_FLAG_QUICK = 1;

    @Deprecated
    public static final int CREATE_FLAG_USE_BACKUP_RENDER = 1024;

    @Deprecated
    public static final int CREATE_FLAG_USE_BACKUP_RENDER_IF_READY = 2048;

    @Deprecated
    public static final int CREATE_FLAG_USE_ISOLATE_RENDER = 4096;
    public static final int DEFAULT_CORE_TYPE = 1;
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_TEL = "tel:";
    private static final String TAG = "WebView";
    private static final int UPLOAD_SAMPLING_RATE = 1;
    private static boolean sIsFirstU4Created = false;
    private static Boolean sIsSupportWebViewCoreDraw;
    private static final Random sRandom = new Random();
    private int mCoreType;
    private boolean mDestroied;
    private RuntimeException mDestroyException;
    private boolean mIsDraw;
    private WebSettings mSettings;
    private C23767f mStatusMonitor;
    private UCExtension mUCExtension;
    protected IWebView mWebView;
    private final Looper mWebViewThread;

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface FindListener {
        void onFindResultReceived(int i, int i2, boolean z);
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static abstract class VisualStateCallback {
        public abstract void onComplete(long j);
    }

    @Deprecated
    private static int calcRenderStrategy(int i) {
        int i2 = (i & 2048) == 2048 ? 3 : (i & 1024) == 1024 ? 2 : 0;
        return (i & 4096) == 4096 ? i2 | 256 : i2;
    }

    public static int createAdditionFlags(boolean z, boolean z2, int i) {
        int i2 = z ? 2 : 0;
        if (z2) {
            i2 |= 1;
        }
        return i2 | i;
    }

    public boolean isPrivateBrowsingEnabled() {
        return false;
    }

    public static int createAdditionFlags(boolean z, boolean z2) {
        return createAdditionFlags(z, z2, 0);
    }

    @Deprecated
    private Map<String, Object> createAdditionalParams(int i) {
        HashMap map = new HashMap();
        map.put("renderProcStrategy", Integer.valueOf(calcRenderStrategy(i)));
        return map;
    }

    public UCExtension getUCExtension() {
        return this.mUCExtension;
    }

    private void updateContext(Context context) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.updateContext(context);
        }
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public class WebViewTransport {
        private WebView mWebview;

        public WebViewTransport() {
        }

        public synchronized void setWebView(WebView webView) {
            this.mWebview = webView;
        }

        public synchronized WebView getWebView() {
            return this.mWebview;
        }
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public class HitTestResult {

        @Deprecated
        public static final int ANCHOR_TYPE = 1;
        public static final int EDIT_TEXT_TYPE = 9;
        public static final int EMAIL_TYPE = 4;
        public static final int GEO_TYPE = 3;

        @Deprecated
        public static final int IMAGE_ANCHOR_TYPE = 6;
        public static final int IMAGE_TYPE = 5;
        public static final int PHONE_TYPE = 2;
        public static final int SRC_ANCHOR_TYPE = 7;
        public static final int SRC_IMAGE_ANCHOR_TYPE = 8;
        public static final int UNKNOWN_TYPE = 0;
        private IWebView.IHitTestResult mHitTestResult;

        public HitTestResult() {
        }

        private HitTestResult(IWebView.IHitTestResult iHitTestResult) {
            this.mHitTestResult = iHitTestResult;
        }

        public int getType() {
            return this.mHitTestResult.getType();
        }

        public String getExtra() {
            return this.mHitTestResult.getExtra();
        }

        public IWebView.IHitTestResult innerResult() {
            return this.mHitTestResult;
        }
    }

    public WebView(Context context) throws RuntimeException {
        this(context, null, R.attr.webViewStyle, false, false, false);
    }

    public WebView(Context context, boolean z) throws RuntimeException {
        this(context, null, R.attr.webViewStyle, false, z, false);
    }

    public WebView(Context context, int i) {
        this(context, null, R.attr.webViewStyle, false, i);
    }

    public WebView(Context context, AttributeSet attributeSet) throws RuntimeException {
        this(context, attributeSet, R.attr.webViewStyle, false, false, false);
    }

    public WebView(Context context, AttributeSet attributeSet, boolean z) throws RuntimeException {
        this(context, attributeSet, R.attr.webViewStyle, false, z, false);
    }

    public WebView(Context context, AttributeSet attributeSet, int i) throws RuntimeException {
        this(context, attributeSet, i, false, false, false);
    }

    public WebView(Context context, AttributeSet attributeSet, boolean z, int i) throws RuntimeException {
        this(context, attributeSet, i, false, z, false);
    }

    @Deprecated
    public WebView(Context context, AttributeSet attributeSet, int i, boolean z) throws RuntimeException {
        this(context, attributeSet, i, false, false, false);
    }

    private WebView(Context context, AttributeSet attributeSet, int i, boolean z, boolean z2, boolean z3) throws RuntimeException {
        this(context, attributeSet, i, z, createAdditionFlags(z2, z3));
    }

    private WebView(Context context, AttributeSet attributeSet, int i, boolean z, int i2) throws RuntimeException {
        C23712a.c cVarM81700a;
        super(context, attributeSet, i);
        this.mDestroied = false;
        this.mWebViewThread = Looper.myLooper();
        this.mDestroyException = null;
        this.mIsDraw = false;
        TraceEvent traceEventScoped = TraceEvent.scoped("export.WebView.<init>");
        try {
            if (sIsFirstU4Created) {
                cVarM81700a = null;
            } else {
                Log.rInfo("startup", "FIRST_EXPORT_WEBVIEW start");
                cVarM81700a = new C23712a.c().m81700a();
            }
            boolean z2 = (i2 & 2) != 0;
            boolean z3 = (i2 & 1) != 0;
            Map<String, Object> mapCreateAdditionalParams = createAdditionalParams(i2);
            mapCreateAdditionalParams.put("createFlags", Integer.valueOf(i2));
            if (context == null) {
                throw new IllegalArgumentException("Invalid context argument");
            }
            C23766e.b bVarM81796a = C23766e.m81796a(context, this, attributeSet, z2, z3, mapCreateAdditionalParams);
            this.mWebView = bVarM81796a.f74328b;
            this.mSettings = bVarM81796a.f74330d;
            this.mStatusMonitor = bVarM81796a.f74329c;
            UCExtension uCExtension = bVarM81796a.f74331e;
            this.mUCExtension = uCExtension;
            this.mCoreType = bVarM81796a.f74327a;
            if (sIsSupportWebViewCoreDraw == null) {
                if (uCExtension != null) {
                    Boolean bool = (Boolean) uCExtension.impl().invoke(3, null);
                    sIsSupportWebViewCoreDraw = bool;
                    if (bool == null) {
                        sIsSupportWebViewCoreDraw = Boolean.FALSE;
                    }
                } else {
                    sIsSupportWebViewCoreDraw = Boolean.TRUE;
                }
            }
            if (attributeSet == null) {
                addView(this.mWebView.getView(), new FrameLayout.LayoutParams(-1, -1));
            } else {
                addView(this.mWebView.getView());
            }
            UCExtension uCExtension2 = this.mUCExtension;
            if (uCExtension2 != null) {
                uCExtension2.impl().placeRenderView(this);
                this.mUCExtension.getUCSettings().setExportWebViewHashCode(hashCode());
            }
            if (!EnvInfo.m81481b()) {
                setWillNotDraw(false);
            }
            C23767f c23767f = this.mStatusMonitor;
            Log.m81515d("WebViewStatusMonitor", "onCreate webview: " + C23767f.m81811a(this.mWebView));
            (c23767f.f74340c ? C23767f.f74333b : C23767f.f74332a).incrementAndGet();
            C23767f.m81813b();
            if (c23767f.f74340c) {
                final C23767f.a aVar = C23767f.f74334f;
                if (!aVar.f74344a.getAndSet(true)) {
                    Log.m81515d("WebViewStatusMonitor", "onFirstCreateU4WebViewFinished");
                    C23709d.m81680a("fU4Wv", new Runnable() { // from class: com.uc.webview.internal.f.a.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C23811o c23811oM82213b = C23811o.m82213b();
                            if (c23811oM82213b.f74770a.m82124a(16384, "FIRST_U4WV", false)) {
                                C23822b.m82309a(false);
                            }
                            try {
                                C23808l c23808lM82224g = c23811oM82213b.m82224g();
                                C23699c c23699cM82192v = c23808lM82224g != null ? c23808lM82224g.m82192v() : null;
                                if (c23699cM82192v != null) {
                                    c23699cM82192v.m81630a();
                                }
                            } catch (Throwable th) {
                                Log.m81516d("WebViewStatusMonitor", "markFirstU4WvFin failed", th);
                            }
                        }
                    });
                }
            }
            if (!sIsFirstU4Created) {
                boolean z4 = 3 == this.mCoreType;
                if (z4) {
                    sIsFirstU4Created = true;
                    if (cVarM81700a != null) {
                        C23712a.m81693a(cVarM81700a.m81701b());
                    }
                }
                StringBuilder sb = new StringBuilder("FIRST_EXPORT_WEBVIEW finish ");
                sb.append(z4 ? "u4" : NotificationCompat.CATEGORY_SYSTEM);
                Log.rInfo("startup", sb.toString());
            }
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped == null) {
                throw th;
            }
            try {
                traceEventScoped.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public void addJavascriptInterface(Object obj, String str) {
        checkIfDestroyed();
        this.mWebView.addJavascriptInterface(obj, str);
    }

    public boolean canGoBack() {
        checkIfDestroyed();
        return this.mWebView.canGoBack();
    }

    public boolean canGoBackOrForward(int i) {
        checkIfDestroyed();
        return this.mWebView.canGoBackOrForward(i);
    }

    public boolean canGoForward() {
        checkIfDestroyed();
        return this.mWebView.canGoForward();
    }

    public void clearCache(boolean z) {
        checkIfDestroyed();
        this.mWebView.clearCache(z);
    }

    public static void clearClientCertPreferences(Runnable runnable) {
        if (getCoreType() == 2) {
            try {
                android.webkit.WebView.clearClientCertPreferences(runnable);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        Sdk2CoreHost.impl().clearClientCertPreferences(runnable);
    }

    public void clearFormData() {
        checkIfDestroyed();
        this.mWebView.clearFormData();
    }

    public void clearHistory() {
        checkIfDestroyed();
        this.mWebView.clearHistory();
    }

    public void clearMatches() {
        checkIfDestroyed();
        this.mWebView.clearMatches();
    }

    public void clearSslPreferences() {
        checkIfDestroyed();
        this.mWebView.clearSslPreferences();
    }

    public WebBackForwardList copyBackForwardList() {
        checkIfDestroyed();
        return this.mWebView.copyBackForwardListInner();
    }

    private void checkIfDestroyed() {
        if (this.mWebView == null) {
            if (this.mDestroyException != null) {
                throw new IllegalStateException("WebView had destroyed,forbid it's interfaces to be called.", this.mDestroyException);
            }
            throw new IllegalStateException("WebView had destroyed,forbid it's interfaces to be called.");
        }
    }

    public boolean isDestroied() {
        return this.mDestroied || this.mWebView == null;
    }

    public void destroy() {
        synchronized (this) {
            try {
                if (this.mDestroied) {
                    android.util.Log.e(TAG, "Webview.destroy again", new RuntimeException("Webview.destroy() already called."));
                    return;
                }
                this.mDestroied = true;
                this.mDestroyException = new RuntimeException("This is the stack of destroying WebView, isAttachedToWindow:".concat(String.valueOf(isAttachedToWindow())));
                C23767f c23767f = this.mStatusMonitor;
                Log.m81515d("WebViewStatusMonitor", "onDestroy webview: " + C23767f.m81811a(this.mWebView));
                (c23767f.f74340c ? C23767f.f74333b : C23767f.f74332a).decrementAndGet();
                C23767f.m81813b();
                this.mStatusMonitor = null;
                this.mWebView.destroy();
                this.mWebView = null;
                this.mSettings = null;
                this.mUCExtension = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void documentHasImages(Message message) {
        checkIfDestroyed();
        this.mWebView.documentHasImages(message);
    }

    public void findAllAsync(String str) {
        checkIfDestroyed();
        this.mWebView.findAllAsync(str);
    }

    public void findNext(boolean z) {
        checkIfDestroyed();
        this.mWebView.findNext(z);
    }

    public void setFindListener(FindListener findListener) {
        checkIfDestroyed();
        this.mWebView.setFindListener(findListener);
    }

    public static void enableSlowWholeDocumentDraw() {
        String str;
        if (C23766e.m81802e()) {
            str = "android.webkit.WebView";
        } else {
            str = "com.uc.aosp.android.webkit.WebView";
        }
        C23693f.m81562a(str, "enableSlowWholeDocumentDraw");
    }

    public void flingScroll(int i, int i2) {
        checkIfDestroyed();
        this.mWebView.flingScroll(i, i2);
    }

    public SslCertificate getCertificate() {
        checkIfDestroyed();
        return this.mWebView.getCertificate();
    }

    public int getContentHeight() {
        checkIfDestroyed();
        return this.mWebView.getContentHeight();
    }

    public Bitmap getFavicon() {
        checkIfDestroyed();
        return this.mWebView.getFavicon();
    }

    public HitTestResult getHitTestResult() {
        checkIfDestroyed();
        if (this.mWebView.getHitTestResultInner() != null) {
            return new HitTestResult(this.mWebView.getHitTestResultInner());
        }
        return null;
    }

    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        checkIfDestroyed();
        return this.mWebView.getHttpAuthUsernamePassword(str, str2);
    }

    public String getOriginalUrl() {
        checkIfDestroyed();
        return this.mWebView.getOriginalUrl();
    }

    public int getProgress() {
        checkIfDestroyed();
        return this.mWebView.getProgress();
    }

    @Deprecated
    public float getScale() {
        checkIfDestroyed();
        return this.mWebView.getScale();
    }

    public String getTitle() {
        checkIfDestroyed();
        return this.mWebView.getTitle();
    }

    public String getUrl() {
        checkIfDestroyed();
        checkThread();
        return this.mWebView.getUrl();
    }

    public void goBack() {
        checkIfDestroyed();
        this.mWebView.goBack();
    }

    public void goBackOrForward(int i) {
        checkIfDestroyed();
        this.mWebView.goBackOrForward(i);
    }

    public void goForward() {
        checkIfDestroyed();
        this.mWebView.goForward();
    }

    public void invokeZoomPicker() {
        checkIfDestroyed();
        this.mWebView.invokeZoomPicker();
    }

    public void loadData(String str, String str2, String str3) {
        TraceEvent traceEventScoped = TraceEvent.scoped("export.WebView.loadData");
        try {
            checkIfDestroyed();
            this.mWebView.loadData(str, str2, str3);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        TraceEvent traceEventScoped = TraceEvent.scoped("export.WebView.loadDataWithBaseURL");
        try {
            checkIfDestroyed();
            this.mWebView.loadDataWithBaseURL(str, str2, str3, str4, str5);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void loadUrl(String str) {
        TraceEvent traceEventScoped = TraceEvent.scoped("export.WebView.loadUrl");
        try {
            checkIfDestroyed();
            checkThread();
            this.mWebView.loadUrl(str);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void loadUrl(String str, Map<String, String> map) {
        TraceEvent traceEventScoped = TraceEvent.scoped("export.WebView.loadUrlWithHeaders");
        try {
            checkIfDestroyed();
            this.mWebView.loadUrl(str, map);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void onPause() {
        checkIfDestroyed();
        this.mWebView.onPause();
    }

    public void onResume() {
        checkIfDestroyed();
        this.mWebView.onResume();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        checkIfDestroyed();
        if (onLongClickListener != null) {
            this.mWebView.setOnLongClickListener(new View.OnLongClickListener(onLongClickListener) { // from class: com.uc.webview.export.WebView.1

                /* JADX INFO: renamed from: a */
                final /* synthetic */ View.OnLongClickListener f74177a;

                /* JADX INFO: renamed from: c */
                private View.OnLongClickListener f74179c;

                {
                    this.f74177a = onLongClickListener;
                    this.f74179c = onLongClickListener;
                }

                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (this.f74179c == null) {
                        return false;
                    }
                    if (GlobalSettings.getBoolValue(101)) {
                        return this.f74179c.onLongClick(WebView.this);
                    }
                    return this.f74179c.onLongClick(view);
                }
            });
        } else {
            this.mWebView.setOnLongClickListener(null);
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        checkIfDestroyed();
        if (onTouchListener != null) {
            this.mWebView.setOnTouchListener(new View.OnTouchListener(onTouchListener) { // from class: com.uc.webview.export.WebView.2

                /* JADX INFO: renamed from: a */
                final /* synthetic */ View.OnTouchListener f74180a;

                /* JADX INFO: renamed from: c */
                private View.OnTouchListener f74182c;

                {
                    this.f74180a = onTouchListener;
                    this.f74182c = onTouchListener;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (this.f74182c == null) {
                        return false;
                    }
                    if (GlobalSettings.getBoolValue(101)) {
                        return this.f74182c.onTouch(WebView.this, motionEvent);
                    }
                    return this.f74182c.onTouch(view, motionEvent);
                }
            });
        } else {
            this.mWebView.setOnTouchListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (motionEvent == null || (motionEvent.getSource() & 8194) != 8194) {
            return zOnInterceptTouchEvent;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnKeyListener(View.OnKeyListener onKeyListener) {
        checkIfDestroyed();
        if (onKeyListener != null) {
            this.mWebView.setOnKeyListener(new View.OnKeyListener(onKeyListener) { // from class: com.uc.webview.export.WebView.3

                /* JADX INFO: renamed from: a */
                final /* synthetic */ View.OnKeyListener f74183a;

                /* JADX INFO: renamed from: c */
                private View.OnKeyListener f74185c;

                {
                    this.f74183a = onKeyListener;
                    this.f74185c = onKeyListener;
                }

                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    if (this.f74185c == null) {
                        return false;
                    }
                    if (GlobalSettings.getBoolValue(101)) {
                        return this.f74185c.onKey(WebView.this, i, keyEvent);
                    }
                    return this.f74185c.onKey(view, i, keyEvent);
                }
            });
        } else {
            this.mWebView.setOnKeyListener(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        checkIfDestroyed();
        return this.mWebView.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public boolean isVerticalScrollBarEnabled() {
        checkIfDestroyed();
        return this.mWebView.isVerticalScrollBarEnabled();
    }

    @Override // android.view.View
    public void setVerticalScrollBarEnabled(boolean z) {
        checkIfDestroyed();
        this.mWebView.setVerticalScrollBarEnabled(z);
    }

    @Override // android.view.View
    public boolean isHorizontalScrollBarEnabled() {
        checkIfDestroyed();
        return this.mWebView.isHorizontalScrollBarEnabled();
    }

    @Override // android.view.View
    public void setHorizontalScrollBarEnabled(boolean z) {
        checkIfDestroyed();
        this.mWebView.setHorizontalScrollBarEnabled(z);
    }

    public boolean pageDown(boolean z) {
        checkIfDestroyed();
        return this.mWebView.pageDown(z);
    }

    public boolean pageUp(boolean z) {
        checkIfDestroyed();
        return this.mWebView.pageUp(z);
    }

    public void postVisualStateCallback(long j, VisualStateCallback visualStateCallback) {
        this.mWebView.postVisualStateCallback(j, visualStateCallback);
    }

    public void pauseTimers() {
        checkIfDestroyed();
        this.mWebView.pauseTimers();
    }

    public void postUrl(String str, byte[] bArr) {
        checkIfDestroyed();
        this.mWebView.postUrl(str, bArr);
    }

    public void reload() {
        checkIfDestroyed();
        this.mWebView.reload();
    }

    public void removeJavascriptInterface(String str) {
        checkIfDestroyed();
        try {
            this.mWebView.removeJavascriptInterface(str);
        } catch (Throwable unused) {
        }
    }

    public WebMessagePort[] createWebMessageChannel() {
        checkIfDestroyed();
        Object objCreateWebMessageChannelInner = this.mWebView.createWebMessageChannelInner();
        if (objCreateWebMessageChannelInner instanceof WebMessagePort[]) {
            return (WebMessagePort[]) objCreateWebMessageChannelInner;
        }
        return null;
    }

    public void postWebMessage(WebMessage webMessage, Uri uri) {
        checkIfDestroyed();
        this.mWebView.postWebMessageInner(webMessage, uri);
    }

    public WebSettings getSettings() {
        checkIfDestroyed();
        return this.mSettings;
    }

    public void requestFocusNodeHref(Message message) {
        checkIfDestroyed();
        this.mWebView.requestFocusNodeHref(message);
    }

    public void requestImageRef(Message message) {
        checkIfDestroyed();
        this.mWebView.requestImageRef(message);
    }

    public WebBackForwardList restoreState(Bundle bundle) {
        checkIfDestroyed();
        return this.mWebView.restoreStateInner(bundle);
    }

    public void resumeTimers() {
        checkIfDestroyed();
        this.mWebView.resumeTimers();
    }

    public WebBackForwardList saveState(Bundle bundle) {
        checkIfDestroyed();
        return this.mWebView.saveStateInner(bundle);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.setBackgroundColor(i);
        }
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        checkIfDestroyed();
        this.mWebView.setDownloadListener(downloadListener);
    }

    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        checkIfDestroyed();
        this.mWebView.setHttpAuthUsernamePassword(str, str2, str3, str4);
    }

    public void setInitialScale(int i) {
        checkIfDestroyed();
        this.mWebView.setInitialScale(i);
    }

    public void setNetworkAvailable(boolean z) {
        checkIfDestroyed();
        this.mWebView.setNetworkAvailable(z);
    }

    @Override // android.view.View
    public final void setOverScrollMode(int i) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.setOverScrollMode(i);
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (getCoreView() == null || layoutParams.height >= 0) {
            return;
        }
        getCoreView().setLayoutParams(new FrameLayout.LayoutParams(layoutParams));
    }

    public void setVerticalScrollbarOverlay(boolean z) {
        checkIfDestroyed();
        this.mWebView.setVerticalScrollbarOverlay(z);
    }

    public void saveWebArchive(String str) {
        checkIfDestroyed();
        this.mWebView.saveWebArchive(str);
    }

    public void saveWebArchive(String str, boolean z, ValueCallback<String> valueCallback) {
        checkIfDestroyed();
        this.mWebView.saveWebArchive(str, z, valueCallback);
    }

    public void stopLoading() {
        checkIfDestroyed();
        this.mWebView.stopLoading();
    }

    public boolean zoomIn() {
        checkIfDestroyed();
        return this.mWebView.zoomIn();
    }

    public boolean zoomOut() {
        checkIfDestroyed();
        return this.mWebView.zoomOut();
    }

    public void zoomBy(float f) {
        checkIfDestroyed();
        double d = f;
        if (d < 0.01d) {
            throw new IllegalArgumentException("zoomFactor must be greater than 0.01.");
        }
        if (d > 100.0d) {
            throw new IllegalArgumentException("zoomFactor must be less than 100.");
        }
        if (getCurrentViewCoreType() == 2) {
            try {
                C23693f.m81568b(getCoreView(), "zoomBy", new Class[]{Float.TYPE}, new Object[]{Float.valueOf(f)});
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        this.mWebView.zoomBy(f);
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        checkIfDestroyed();
        this.mWebView.setWebViewClient(webViewClient);
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        checkIfDestroyed();
        this.mWebView.setWebChromeClient(webChromeClient);
    }

    public static void setWebContentsDebuggingEnabled(boolean z) {
        if (getCoreType() == 2) {
            try {
                android.webkit.WebView.setWebContentsDebuggingEnabled(z);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        Sdk2CoreHost.impl().setWebContentsDebuggingEnabled(z);
    }

    @Override // android.view.View
    public void setScrollBarStyle(int i) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.setScrollBarStyle(i);
        }
        super.setScrollBarStyle(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mStatusMonitor != null) {
            C23767f.m81814b(this.mWebView);
        }
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        checkIfDestroyed();
        this.mWebView.evaluateJavascript(str, valueCallback);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mStatusMonitor != null) {
            C23767f.m81816c(this.mWebView);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.mStatusMonitor != null) {
            C23767f.m81812a(this.mWebView, i);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        IPlatformPort iPlatformPortM81810a;
        super.onSizeChanged(i, i2, i3, i4);
        C23767f c23767f = this.mStatusMonitor;
        if (c23767f != null) {
            IWebView iWebView = this.mWebView;
            if (c23767f.f74341d == i && c23767f.f74342e == i2) {
                return;
            }
            Log.m81515d("WebViewStatusMonitor", "onSizeChanged webview: " + C23767f.m81811a(iWebView));
            c23767f.f74341d = i;
            c23767f.f74342e = i2;
            if (!c23767f.f74340c || (iPlatformPortM81810a = C23767f.m81810a()) == null) {
                return;
            }
            iPlatformPortM81810a.onWindowSizeChanged();
        }
    }

    @Deprecated
    public Picture capturePicture() {
        checkIfDestroyed();
        return this.mWebView.capturePicture();
    }

    @TargetApi(19)
    public PrintDocumentAdapter createPrintDocumentAdapter(String str) {
        UCExtension uCExtension;
        if (!C23766e.m81803f() || (uCExtension = this.mUCExtension) == null) {
            return null;
        }
        return uCExtension.impl().createPrintDocumentAdapter(str);
    }

    public static int getCoreType() {
        return C23766e.m81795a();
    }

    public int getCurrentViewCoreType() {
        return this.mCoreType;
    }

    public View getCoreView() {
        checkIfDestroyed();
        return this.mWebView.getView();
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public void coreComputeScroll() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superComputeScroll();
        }
    }

    public boolean coreOnTouchEvent(MotionEvent motionEvent) {
        try {
            UCExtension uCExtension = this.mUCExtension;
            if (uCExtension != null) {
                return ((Boolean) uCExtension.impl().invoke(IWebViewExtension.IExtenderID.WEBVIEW_ON_TOUCH_EVENT, new Object[]{motionEvent})).booleanValue();
            }
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof WebViewAndroid) {
                return ((WebViewAndroid) iWebView).onTouchEvent(motionEvent);
            }
            return false;
        } catch (Throwable th) {
            Log.m81516d(TAG, "coreOnTouchEvent failed", th);
            return false;
        }
    }

    public boolean coreOnInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            UCExtension uCExtension = this.mUCExtension;
            if (uCExtension != null) {
                return ((Boolean) uCExtension.impl().invoke(IWebViewExtension.IExtenderID.WEBVIEW_ON_INTERCEPT_TOUCH_EVENT, new Object[]{motionEvent})).booleanValue();
            }
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof WebViewAndroid) {
                return ((WebViewAndroid) iWebView).onInterceptTouchEvent(motionEvent);
            }
            return false;
        } catch (Throwable th) {
            Log.m81516d(TAG, "coreOnInterceptTouchEvent failed", th);
            return false;
        }
    }

    public void coreOnOverScrolled(int i, int i2, boolean z, boolean z2) {
        try {
            UCExtension uCExtension = this.mUCExtension;
            if (uCExtension != null) {
                uCExtension.impl().invoke(IWebViewExtension.IExtenderID.WEBVIEW_ON_OVER_SCROLLED, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2)});
                return;
            }
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof WebViewAndroid) {
                ((WebViewAndroid) iWebView).superOnOverScrolled(i, i2, z, z2);
            }
        } catch (Throwable th) {
            Log.m81516d(TAG, "coreOnOverScrolled failed", th);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public void coreOnConfigurationChanged(Configuration configuration) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superOnConfigurationChanged(configuration);
        }
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.onCreateInputConnection(editorInfo);
        }
        return null;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    public void coreOnVisibilityChanged(View view, int i) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superOnVisibilityChanged(view, i);
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    public void coreOnScrollChanged(int i, int i2, int i3, int i4) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superOnScrollChanged(i, i2, i3, i4);
        }
    }

    public boolean coreDispatchTouchEvent(MotionEvent motionEvent) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.superDispatchTouchEvent(motionEvent);
        }
        return false;
    }

    private void printStackTraceIfInDraw() {
        if (this.mIsDraw) {
            new RuntimeException("add or remove view in export.WebView.draw").printStackTrace();
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        printStackTraceIfInDraw();
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        printStackTraceIfInDraw();
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        printStackTraceIfInDraw();
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        printStackTraceIfInDraw();
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        printStackTraceIfInDraw();
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i, int i2) {
        printStackTraceIfInDraw();
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i, int i2) {
        printStackTraceIfInDraw();
        super.removeViewsInLayout(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        printStackTraceIfInDraw();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        printStackTraceIfInDraw();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        printStackTraceIfInDraw();
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        printStackTraceIfInDraw();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        printStackTraceIfInDraw();
        super.addView(view, i, i2);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isDestroied()) {
            return;
        }
        try {
            if (sIsSupportWebViewCoreDraw == Boolean.TRUE) {
                coreDraw(canvas);
            }
            this.mIsDraw = true;
            super.draw(canvas);
            this.mIsDraw = false;
        } finally {
        }
    }

    private static void dumpChildTree(View view, String str) {
        android.util.Log.e(TAG, str + view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            try {
                int childCount = viewGroup.getChildCount();
                android.util.Log.e(TAG, str + " [child count " + childCount + "]");
                for (int i = 0; i < childCount; i++) {
                    dumpChildTree(viewGroup.getChildAt(i), "  ".concat(String.valueOf(str)));
                }
            } catch (Throwable th) {
                android.util.Log.e(TAG, str + "exception " + th);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        invalidate();
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        invalidate();
        super.onDescendantInvalidated(view, view2);
    }

    public void coreDraw(Canvas canvas) {
        IWebView iWebView;
        if (sIsSupportWebViewCoreDraw != Boolean.FALSE || (iWebView = this.mWebView) == null) {
            return;
        }
        iWebView.superDraw(canvas);
    }

    public void coreDestroy() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superDestroy();
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public void coreSetVisibility(int i) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superSetVisibility(i);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public void coreRequestLayout() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superRequestLayout();
        }
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    public boolean coreOverScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.superOverScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
        return false;
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public void coreOnInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public void coreOnInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public boolean corePerformAccessibilityAction(int i, Bundle bundle) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.performAccessibilityAction(i, bundle);
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return WebView.class.getName();
    }

    public static <T extends WebView> void asyncNew(final Class<T> cls, final Class<?>[] clsArr, final Object[] objArr, final ValueCallback<Pair<T, Throwable>> valueCallback) {
        C23709d.m81680a("asyncNew", new Runnable() { // from class: com.uc.webview.export.WebView.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    final Constructor declaredConstructor = cls.getDeclaredConstructor(clsArr);
                    declaredConstructor.setAccessible(true);
                    Handler handler = new Handler(Looper.getMainLooper());
                    Runnable runnable = new Runnable() { // from class: com.uc.webview.export.WebView.4.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                valueCallback.onReceiveValue(new Pair((WebView) declaredConstructor.newInstance(objArr), null));
                            } catch (Throwable th) {
                                valueCallback.onReceiveValue(new Pair(null, th));
                            }
                        }
                    };
                    if (C23811o.m82213b().m82223f() && WebView.getCoreType() == 0) {
                        throw new RuntimeException("coreType is not valid. init maybe failed.");
                    }
                    handler.postAtFrontOfQueue(runnable);
                } catch (Throwable th) {
                    valueCallback.onReceiveValue(new Pair(null, th));
                }
            }
        });
    }

    @Deprecated
    public boolean canZoomOut() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.canZoomOut();
        }
        return false;
    }

    @Deprecated
    public boolean canZoomIn() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.canZoomIn();
        }
        return false;
    }

    public void loadHtmlData(String str, String str2) {
        if (str2 == null || str == null || str2.isEmpty() || str.isEmpty()) {
            return;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("text/html", SymbolExpUtil.CHARSET_UTF8, new ByteArrayInputStream(str.getBytes()));
        HashMap map = new HashMap();
        map.put(str2, webResourceResponse);
        HashMap map2 = new HashMap();
        map2.put("maxAge", "3600");
        map2.put("isMainRes", "1");
        map2.put("ignoreQuery", "2");
        map2.put("useOnce", "1");
        StorageUtils.precacheResources(map, map2);
        HashMap map3 = new HashMap();
        map3.put("ignoreWebviewCache", "1");
        loadUrl(str2, map3);
    }

    private void checkThread() {
        if (GlobalSettings.getBoolValue(82) && this.mWebViewThread != null && Looper.myLooper() != this.mWebViewThread && sRandom.nextInt(100) <= 0) {
            final Throwable th = new Throwable("WebView Method was called on invalid thread");
            C23709d.m81681a("wvcit", new Runnable() { // from class: com.uc.webview.export.WebView.5
                @Override // java.lang.Runnable
                public final void run() {
                    C23688b.a aVar = new C23688b.a("ucbsinit", th);
                    aVar.f74070a = false;
                    C23688b.m81544a(aVar);
                }
            }, 2000L);
        }
    }
}
