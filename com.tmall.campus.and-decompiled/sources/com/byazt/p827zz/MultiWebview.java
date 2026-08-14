package com.byazt.p827zz;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import com.byazt.lrx.C8862a;
import com.byazt.lrx.InterfaceC8863vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p542nh.InterfaceC9138a;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p542nh.InterfaceC9140t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_OPEN_VIDEO_FIRST, 741})
public class MultiWebview extends FrameLayout implements InterfaceC9138a {

    /* JADX INFO: renamed from: dt */
    public static InterfaceC8863vf f51555dt = null;

    /* JADX INFO: renamed from: i */
    public static int f51556i = 1;

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9139dt f51557a;

    /* JADX INFO: renamed from: g */
    public Map<InterfaceC9139dt, Set<String>> f51558g;

    /* JADX INFO: renamed from: mj */
    public InterfaceC9138a.vf f51559mj;

    /* JADX INFO: renamed from: t */
    public WebViewImpl f51560t;

    /* JADX INFO: renamed from: vf */
    public final AtomicInteger f51561vf;

    /* JADX INFO: renamed from: w */
    public long f51562w;

    /* JADX INFO: renamed from: y */
    public Deque<InterfaceC9139dt> f51563y;

    public static void setMaxWebViewCount(int i) {
        f51556i = i + 1;
    }

    public static void setExceptionReport(InterfaceC8863vf interfaceC8863vf) {
        f51555dt = interfaceC8863vf;
    }

    public MultiWebview(Context context) {
        this(context, null);
    }

    public MultiWebview(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MultiWebview(final Context context, final AttributeSet attributeSet, final int i) {
        super(context, attributeSet, i);
        AtomicInteger atomicInteger = new AtomicInteger();
        this.f51561vf = atomicInteger;
        this.f51563y = new LinkedList();
        this.f51558g = new ConcurrentHashMap();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        atomicInteger.set(1);
        if (m55099i()) {
            this.f51560t = m55094vf(context, attributeSet, i);
            m55088dt();
            this.f51562w = System.currentTimeMillis() - jCurrentTimeMillis;
            return;
        }
        m55101vf(new Runnable() { // from class: com.byazt.zz.MultiWebview.1
            @Override // java.lang.Runnable
            public void run() {
                MultiWebview multiWebview = MultiWebview.this;
                multiWebview.f51560t = multiWebview.m55094vf(context, attributeSet, i);
                MultiWebview.this.m55088dt();
                MultiWebview.this.f51562w = System.currentTimeMillis() - jCurrentTimeMillis;
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public WebViewImpl m55094vf(Context context, AttributeSet attributeSet, int i) {
        WebViewImpl webViewImpl;
        try {
            this.f51561vf.set(2);
            if (i == 0) {
                webViewImpl = new WebViewImpl(this, context, attributeSet);
            } else {
                webViewImpl = new WebViewImpl(this, context, attributeSet, i);
            }
            this.f51561vf.set(3);
            return webViewImpl;
        } catch (Throwable th) {
            this.f51561vf.set(4);
            if (f51555dt == null) {
                return null;
            }
            f51555dt.mo33300vf(Thread.currentThread().getName(), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private InterfaceC9139dt m55090t() {
        String name = Thread.currentThread().getName();
        try {
            return new WebViewImpl(this, getContext());
        } catch (Throwable th) {
            InterfaceC8863vf interfaceC8863vf = f51555dt;
            if (interfaceC8863vf == null) {
                return null;
            }
            interfaceC8863vf.mo33300vf(name, th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m55088dt() {
        if (this.f51560t == null) {
            return;
        }
        removeAllViews();
        setBackground(null);
        try {
            this.f51560t.getView().setId(2064056317);
        } catch (Throwable unused) {
        }
        addView(this.f51560t.getView(), new FrameLayout.LayoutParams(-1, -1));
        this.f51563y.add(this.f51560t);
        this.f51557a = this.f51560t;
    }

    /* JADX INFO: renamed from: M_ */
    public void mo41252M_() {
        this.f51558g.clear();
        this.f51559mj = null;
        m55100vf(new Runnable() { // from class: com.byazt.zz.MultiWebview.2
            @Override // java.lang.Runnable
            public void run() {
                MultiWebview.this.m55098w();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m55098w() {
        while (true) {
            InterfaceC9139dt interfaceC9139dtMo42899vf = mo42899vf();
            if (interfaceC9139dtMo42899vf == null) {
                break;
            } else {
                removeView(interfaceC9139dtMo42899vf.getView());
            }
        }
        WebViewImpl webViewImpl = this.f51560t;
        if (webViewImpl != null) {
            webViewImpl.mo55080a();
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9138a
    /* JADX INFO: renamed from: vf */
    public int mo42898vf(final String str) {
        InterfaceC9139dt interfaceC9139dtM55086a;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (f51556i == 1) {
            return 2;
        }
        if (getWebViewCount() >= f51556i) {
            return 1;
        }
        if (m55099i()) {
            interfaceC9139dtM55086a = m55086a(str);
        } else {
            final InterfaceC9139dt[] interfaceC9139dtArr = new InterfaceC9139dt[1];
            final Object obj = new Object();
            m55100vf(new Runnable() { // from class: com.byazt.zz.MultiWebview.3
                @Override // java.lang.Runnable
                public void run() {
                    interfaceC9139dtArr[0] = MultiWebview.this.m55086a(str);
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            });
            try {
                if (interfaceC9139dtArr[0] == null) {
                    synchronized (obj) {
                        obj.wait(2500L);
                    }
                }
            } catch (InterruptedException unused) {
            }
            interfaceC9139dtM55086a = interfaceC9139dtArr[0];
        }
        return interfaceC9139dtM55086a != null ? 0 : -999;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public InterfaceC9139dt m55086a(String str) {
        InterfaceC9139dt interfaceC9139dtM55090t = m55090t();
        if (interfaceC9139dtM55090t != null) {
            InterfaceC9139dt interfaceC9139dt = this.f51557a;
            this.f51563y.add(interfaceC9139dtM55090t);
            this.f51557a = interfaceC9139dtM55090t;
            addView(interfaceC9139dtM55090t.getView(), new FrameLayout.LayoutParams(-1, -1));
            m55096vf(interfaceC9139dtM55090t);
            interfaceC9139dtM55090t.loadUrl(str);
            if (interfaceC9139dt != null) {
                interfaceC9139dt.onPause();
                interfaceC9139dt.setVisibility(8);
            }
        }
        return interfaceC9139dtM55090t;
    }

    /* JADX INFO: renamed from: vf */
    private void m55096vf(InterfaceC9139dt interfaceC9139dt) {
        AbstractC11322vf abstractC11322vf;
        Object objM55161vf;
        WebViewImpl webViewImpl = this.f51560t;
        if (webViewImpl == null || interfaceC9139dt == null) {
            return;
        }
        Integer backgroundColor = webViewImpl.getBackgroundColor();
        if (backgroundColor != null) {
            interfaceC9139dt.setBackgroundColor(backgroundColor.intValue());
        }
        Boolean allowFileAccess = webViewImpl.getAllowFileAccess();
        if (allowFileAccess != null) {
            interfaceC9139dt.setAllowFileAccess(allowFileAccess.booleanValue());
        }
        Boolean databaseEnabled = webViewImpl.getDatabaseEnabled();
        if (databaseEnabled != null) {
            interfaceC9139dt.setDatabaseEnabled(databaseEnabled.booleanValue());
        }
        Boolean appCacheEnabled = webViewImpl.getAppCacheEnabled();
        if (appCacheEnabled != null) {
            interfaceC9139dt.setAppCacheEnabled(appCacheEnabled.booleanValue());
        }
        Boolean domStorageEnabled = webViewImpl.getDomStorageEnabled();
        if (domStorageEnabled != null) {
            interfaceC9139dt.setDomStorageEnabled(domStorageEnabled.booleanValue());
        }
        Boolean supportZoom = webViewImpl.getSupportZoom();
        if (supportZoom != null) {
            interfaceC9139dt.setSupportZoom(supportZoom.booleanValue());
        }
        Boolean builtInZoomControls = webViewImpl.getBuiltInZoomControls();
        if (builtInZoomControls != null) {
            interfaceC9139dt.setBuiltInZoomControls(builtInZoomControls.booleanValue());
        }
        Boolean useWideViewPort = webViewImpl.getUseWideViewPort();
        if (useWideViewPort != null) {
            interfaceC9139dt.setUseWideViewPort(useWideViewPort.booleanValue());
        }
        WebSettings.LayoutAlgorithm layoutAlgorithm = webViewImpl.getLayoutAlgorithm();
        if (layoutAlgorithm != null) {
            interfaceC9139dt.setLayoutAlgorithm(layoutAlgorithm);
        }
        Boolean javaScriptEnabled = webViewImpl.getJavaScriptEnabled();
        if (javaScriptEnabled != null) {
            interfaceC9139dt.setJavaScriptEnabled(javaScriptEnabled.booleanValue());
        }
        Boolean javaScriptCanOpenWindowsAutomatically = webViewImpl.getJavaScriptCanOpenWindowsAutomatically();
        if (javaScriptCanOpenWindowsAutomatically != null) {
            interfaceC9139dt.setJavaScriptCanOpenWindowsAutomatically(javaScriptCanOpenWindowsAutomatically.booleanValue());
        }
        View.OnScrollChangeListener onScrollChangeListener = webViewImpl.getOnScrollChangeListener();
        if (onScrollChangeListener != null) {
            interfaceC9139dt.setOnScrollChangeListener(onScrollChangeListener);
        }
        Boolean mediaPlaybackRequiresUserGesture = webViewImpl.getMediaPlaybackRequiresUserGesture();
        if (mediaPlaybackRequiresUserGesture != null) {
            interfaceC9139dt.setMediaPlaybackRequiresUserGesture(mediaPlaybackRequiresUserGesture.booleanValue());
        }
        Boolean savePassword = webViewImpl.getSavePassword();
        if (savePassword != null) {
            interfaceC9139dt.setSavePassword(savePassword.booleanValue());
        }
        Boolean allowFileAccessFromFileURLs = webViewImpl.getAllowFileAccessFromFileURLs();
        if (allowFileAccessFromFileURLs != null) {
            interfaceC9139dt.setAllowFileAccessFromFileURLs(allowFileAccessFromFileURLs.booleanValue());
        }
        Boolean allowUniversalAccessFromFileURLs = webViewImpl.getAllowUniversalAccessFromFileURLs();
        if (allowUniversalAccessFromFileURLs != null) {
            interfaceC9139dt.setAllowUniversalAccessFromFileURLs(allowUniversalAccessFromFileURLs.booleanValue());
        }
        Boolean blockNetworkImage = webViewImpl.getBlockNetworkImage();
        if (blockNetworkImage != null) {
            interfaceC9139dt.setBlockNetworkImage(blockNetworkImage.booleanValue());
        }
        Integer defaultFontSize = webViewImpl.getDefaultFontSize();
        if (defaultFontSize != null) {
            interfaceC9139dt.setDefaultFontSize(defaultFontSize.intValue());
        }
        String defaultTextEncodingName = webViewImpl.getDefaultTextEncodingName();
        if (defaultTextEncodingName != null) {
            interfaceC9139dt.setDefaultTextEncodingName(defaultTextEncodingName);
        }
        Integer cacheMode = webViewImpl.getCacheMode();
        if (cacheMode != null) {
            interfaceC9139dt.setCacheMode(cacheMode.intValue());
        }
        Boolean displayZoomControls = webViewImpl.getDisplayZoomControls();
        if (displayZoomControls != null) {
            interfaceC9139dt.setDisplayZoomControls(displayZoomControls.booleanValue());
        }
        Boolean loadWithOverviewMod = webViewImpl.getLoadWithOverviewMod();
        if (loadWithOverviewMod != null) {
            interfaceC9139dt.setLoadWithOverviewMode(loadWithOverviewMod.booleanValue());
        }
        String userAgentString = webViewImpl.getUserAgentString();
        if (userAgentString != null) {
            interfaceC9139dt.setUserAgentString(userAgentString);
        }
        InterfaceC9140t.vf onTouchEventListener = webViewImpl.getOnTouchEventListener();
        if (onTouchEventListener != null) {
            interfaceC9139dt.setTouchEventListener(onTouchEventListener);
        }
        DownloadListener downloadListener = webViewImpl.getDownloadListener();
        if (downloadListener != null) {
            interfaceC9139dt.setDownloadListener(downloadListener);
        }
        WebChromeClient chromeClient = webViewImpl.getChromeClient();
        if (chromeClient != null) {
            interfaceC9139dt.setWebChromeClient(chromeClient);
        }
        C8862a client = webViewImpl.getClient();
        if (client != null) {
            interfaceC9139dt.setWebViewClient(client.m41261vf());
        }
        Map<String, AbstractC11322vf> javascriptInterfaces = webViewImpl.getJavascriptInterfaces();
        if (javascriptInterfaces != null) {
            for (String str : javascriptInterfaces.keySet()) {
                if (str != null && (abstractC11322vf = javascriptInterfaces.get(str)) != null && (objM55161vf = abstractC11322vf.m55161vf()) != null) {
                    interfaceC9139dt.addJavascriptInterface(objM55161vf, str);
                }
            }
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9138a
    /* JADX INFO: renamed from: vf */
    public InterfaceC9139dt mo42899vf() {
        if (m55099i()) {
            return m55089mj();
        }
        final InterfaceC9139dt[] interfaceC9139dtArr = new InterfaceC9139dt[1];
        final Object obj = new Object();
        m55100vf(new Runnable() { // from class: com.byazt.zz.MultiWebview.4
            @Override // java.lang.Runnable
            public void run() {
                interfaceC9139dtArr[0] = MultiWebview.this.m55089mj();
                synchronized (obj) {
                    obj.notifyAll();
                }
            }
        });
        try {
            if (interfaceC9139dtArr[0] == null) {
                synchronized (obj) {
                    obj.wait(2500L);
                }
            }
        } catch (InterruptedException unused) {
        }
        return interfaceC9139dtArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public InterfaceC9139dt m55089mj() {
        if (this.f51563y.size() < 2) {
            this.f51557a = this.f51560t;
            return null;
        }
        InterfaceC9139dt interfaceC9139dtPollLast = this.f51563y.pollLast();
        if (interfaceC9139dtPollLast != null) {
            removeView(interfaceC9139dtPollLast.getView());
            interfaceC9139dtPollLast.destroy();
            this.f51558g.remove(interfaceC9139dtPollLast);
        }
        InterfaceC9139dt last = this.f51563y.getLast();
        if (last != null) {
            last.setVisibility(0);
            last.onResume();
            this.f51557a = last;
        }
        return interfaceC9139dtPollLast;
    }

    public void destroy() {
        while (true) {
            InterfaceC9139dt interfaceC9139dtPollLast = this.f51563y.pollLast();
            if (interfaceC9139dtPollLast != null) {
                interfaceC9139dtPollLast.destroy();
            } else {
                this.f51560t = null;
                this.f51557a = null;
                this.f51558g.clear();
                this.f51559mj = null;
                return;
            }
        }
    }

    public InterfaceC9139dt getCurrentWebView() {
        return this.f51557a;
    }

    public int getWebViewCount() {
        return this.f51563y.size();
    }

    @Override // com.byazt.p542nh.InterfaceC9138a
    /* JADX INFO: renamed from: vf */
    public void mo42901vf(InterfaceC9139dt interfaceC9139dt, String str, String str2, Object obj) {
        Set<String> set;
        if (str2 == null || interfaceC9139dt == null) {
            return;
        }
        for (InterfaceC9139dt interfaceC9139dt2 : this.f51558g.keySet()) {
            if (interfaceC9139dt2 != null && interfaceC9139dt != interfaceC9139dt2 && (set = this.f51558g.get(interfaceC9139dt2)) != null && set.contains(str2)) {
                interfaceC9139dt2.mo42902vf(str, str2, obj);
            }
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9138a
    /* JADX INFO: renamed from: vf */
    public void mo42900vf(InterfaceC9139dt interfaceC9139dt, String str) {
        if (interfaceC9139dt == null || str == null) {
            return;
        }
        Set<String> hashSet = this.f51558g.get(interfaceC9139dt);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.f51558g.put(interfaceC9139dt, hashSet);
        }
        hashSet.add(str);
    }

    @Override // com.byazt.p542nh.InterfaceC9138a
    /* JADX INFO: renamed from: a */
    public void mo42897a(InterfaceC9139dt interfaceC9139dt, String str) {
        if (interfaceC9139dt == null) {
            return;
        }
        if (str == null) {
            this.f51558g.remove(interfaceC9139dt);
            return;
        }
        Set<String> set = this.f51558g.get(interfaceC9139dt);
        if (set != null) {
            set.remove(str);
            if (set.isEmpty()) {
                this.f51558g.remove(interfaceC9139dt);
            }
        }
    }

    public long getCreateDuration() {
        return this.f51562w;
    }

    /* JADX INFO: renamed from: vf */
    public void m55100vf(Runnable runnable) {
        m55101vf(runnable, false);
    }

    /* JADX INFO: renamed from: vf */
    public void m55101vf(final Runnable runnable, boolean z) {
        if (m55099i()) {
            runnable.run();
        } else if (z) {
            post(new Runnable() { // from class: com.byazt.zz.MultiWebview.5
                @Override // java.lang.Runnable
                public void run() {
                    if (MultiWebview.this.m55099i()) {
                        runnable.run();
                    } else {
                        C8811fo.m40998a().post(runnable);
                    }
                }
            });
        } else {
            C8811fo.m40998a().post(runnable);
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m55099i() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
