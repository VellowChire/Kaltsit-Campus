package com.byazt.p827zz;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.byazt.p505ln.C8811fo;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p542nh.InterfaceC9140t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_OPEN_VIDEO_FIRST, 2281})
public class BizWebView extends MultiWebview implements InterfaceC9139dt {
    @Override // com.byazt.p542nh.InterfaceC9139dt
    public View getView() {
        return this;
    }

    public BizWebView(Context context) {
        super(context);
    }

    @Override // com.byazt.p827zz.MultiWebview
    /* JADX INFO: renamed from: M_ */
    public void mo41252M_() {
        super.mo41252M_();
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setNetworkAvailable(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setNetworkAvailable(z);
            return;
        }
        AtomicInteger atomicInteger = this.f51561vf;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.1
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.f51557a != null) {
                    BizWebView.this.f51557a.setNetworkAvailable(z);
                }
            }
        });
    }

    public void loadUrl(final String str) {
        if (this.f51557a != null) {
            this.f51557a.loadUrl(str);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.22
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.loadUrl(str);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public boolean canGoBack() {
        if (this.f51557a != null) {
            if (this.f51557a.canGoBack()) {
                return true;
            }
            if (getWebViewCount() > 1 && mo42899vf() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void goBack() {
        if (this.f51557a != null) {
            this.f51557a.goBack();
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public String getUrl() {
        if (this.f51557a != null) {
            return this.f51557a.getUrl();
        }
        return "";
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public int getProgress() {
        if (this.f51557a != null) {
            return this.f51557a.getProgress();
        }
        return 0;
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public int getContentHeight() {
        if (this.f51557a != null) {
            return this.f51557a.getContentHeight();
        }
        return 0;
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public String getUserAgentString() {
        if (this.f51557a != null) {
            return this.f51557a.getUserAgentString();
        }
        return "";
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setUserAgentString(final String str) {
        if (this.f51557a != null) {
            this.f51557a.setUserAgentString(str);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.35
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setUserAgentString(str);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void onResume() {
        if (this.f51557a != null) {
            this.f51557a.onResume();
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void clearCache(boolean z) {
        if (this.f51557a != null) {
            this.f51557a.clearCache(z);
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void clearHistory() {
        if (this.f51557a != null) {
            this.f51557a.clearHistory();
        }
    }

    public void setWebViewClient(final WebViewClient webViewClient) {
        if (this.f51557a != null) {
            this.f51557a.setWebViewClient(webViewClient);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.36
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setWebViewClient(webViewClient);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setDownloadListener(final DownloadListener downloadListener) {
        if (this.f51557a != null) {
            this.f51557a.setDownloadListener(downloadListener);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.37
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setDownloadListener(downloadListener);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setWebChromeClient(final WebChromeClient webChromeClient) {
        if (this.f51557a != null) {
            this.f51557a.setWebChromeClient(webChromeClient);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.2
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setWebChromeClient(webChromeClient);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void addJavascriptInterface(final Object obj, final String str) {
        if (this.f51557a != null) {
            this.f51557a.addJavascriptInterface(obj, str);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.3
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.addJavascriptInterface(obj, str);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setJavaScriptEnabled(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setJavaScriptEnabled(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.4
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setJavaScriptEnabled(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setDisplayZoomControls(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setDisplayZoomControls(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.5
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setDisplayZoomControls(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setCacheMode(final int i) {
        if (this.f51557a != null) {
            this.f51557a.setCacheMode(i);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.6
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setCacheMode(i);
                    }
                }
            });
        }
    }

    public void onPause() {
        if (this.f51557a != null) {
            this.f51557a.onPause();
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void evaluateJavascript(final String str, final ValueCallback<String> valueCallback) {
        if (this.f51557a != null) {
            this.f51557a.evaluateJavascript(str, valueCallback);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.7
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.evaluateJavascript(str, valueCallback);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public WebView getWebView() {
        if (this.f51557a != null) {
            return this.f51557a.getWebView();
        }
        if (m55099i()) {
            return null;
        }
        long j = 500;
        while (this.f51561vf.get() < 3 && j > 0) {
            try {
                Thread.sleep(10L);
                j -= 10;
            } catch (Exception unused) {
            }
        }
        if (this.f51557a != null) {
            return this.f51557a.getWebView();
        }
        return null;
    }

    @Override // com.byazt.p827zz.MultiWebview, com.byazt.p542nh.InterfaceC9139dt
    public void destroy() {
        super.destroy();
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void removeJavascriptInterface(String str) {
        InterfaceC9139dt interfaceC9139dt = this.f51557a;
        if (interfaceC9139dt != null) {
            interfaceC9139dt.removeJavascriptInterface(str);
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setAppCacheEnabled(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setAppCacheEnabled(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.8
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setAppCacheEnabled(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setSupportZoom(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setSupportZoom(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.9
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setSupportZoom(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setUseWideViewPort(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setUseWideViewPort(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.10
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setUseWideViewPort(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setJavaScriptCanOpenWindowsAutomatically(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setJavaScriptCanOpenWindowsAutomatically(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.11
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setJavaScriptCanOpenWindowsAutomatically(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setDomStorageEnabled(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setDomStorageEnabled(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.12
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setDomStorageEnabled(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setBuiltInZoomControls(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setBuiltInZoomControls(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.13
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setBuiltInZoomControls(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setLayoutAlgorithm(final WebSettings.LayoutAlgorithm layoutAlgorithm) {
        if (this.f51557a != null) {
            this.f51557a.setLayoutAlgorithm(layoutAlgorithm);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.14
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setLayoutAlgorithm(layoutAlgorithm);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setLoadWithOverviewMode(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setLoadWithOverviewMode(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.15
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setLoadWithOverviewMode(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setDefaultTextEncodingName(final String str) {
        if (this.f51557a != null) {
            this.f51557a.setDefaultTextEncodingName(str);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.16
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setDefaultTextEncodingName(str);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setDefaultFontSize(final int i) {
        if (this.f51557a != null) {
            this.f51557a.setDefaultFontSize(i);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.17
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setDefaultFontSize(i);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setMixedContentMode(final int i) {
        if (this.f51557a != null) {
            this.f51557a.setMixedContentMode(i);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.18
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setMixedContentMode(i);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setDatabaseEnabled(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setDatabaseEnabled(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.19
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setDatabaseEnabled(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setAllowFileAccess(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setAllowFileAccess(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.20
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setAllowFileAccess(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void clearView() {
        if (this.f51557a != null) {
            this.f51557a.clearView();
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void pauseTimers() {
        if (this.f51557a != null) {
            this.f51557a.pauseTimers();
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void resumeTimers() {
        if (this.f51557a != null) {
            this.f51557a.resumeTimers();
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setBlockNetworkImage(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setBlockNetworkImage(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.21
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setBlockNetworkImage(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setAllowFileAccessFromFileURLs(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setAllowFileAccessFromFileURLs(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.23
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setAllowFileAccessFromFileURLs(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setAllowUniversalAccessFromFileURLs(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setAllowUniversalAccessFromFileURLs(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.24
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setAllowFileAccessFromFileURLs(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setSavePassword(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setSavePassword(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.25
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setSavePassword(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setMediaPlaybackRequiresUserGesture(final boolean z) {
        if (this.f51557a != null) {
            this.f51557a.setMediaPlaybackRequiresUserGesture(z);
        } else if (this.f51561vf.get() < 3) {
            m55085a(new Runnable() { // from class: com.byazt.zz.BizWebView.26
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.f51557a != null) {
                        BizWebView.this.f51557a.setMediaPlaybackRequiresUserGesture(z);
                    }
                }
            });
        }
    }

    @Override // android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setBackgroundColor(final int i) {
        super.setBackgroundColor(i);
        if (this.f51557a != null) {
            this.f51557a.setBackgroundColor(i);
            return;
        }
        AtomicInteger atomicInteger = this.f51561vf;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.zz.BizWebView.27
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.f51557a != null) {
                    BizWebView.this.f51557a.setBackgroundColor(i);
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void computeScroll() {
        if (this.f51557a != null) {
            this.f51557a.computeScroll();
            return;
        }
        AtomicInteger atomicInteger = this.f51561vf;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.zz.BizWebView.28
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.f51557a != null) {
                    BizWebView.this.f51557a.computeScroll();
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setLayerType(final int i, final Paint paint) {
        if (this.f51557a != null) {
            this.f51557a.setLayerType(i, paint);
            return;
        }
        AtomicInteger atomicInteger = this.f51561vf;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.zz.BizWebView.29
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.f51557a != null) {
                    BizWebView.this.f51557a.setLayerType(i, paint);
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setOverScrollMode(final int i) {
        super.setOverScrollMode(i);
        if (this.f51557a != null) {
            this.f51557a.setOverScrollMode(i);
            return;
        }
        AtomicInteger atomicInteger = this.f51561vf;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.zz.BizWebView.30
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.f51557a != null) {
                    BizWebView.this.f51557a.setOverScrollMode(i);
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setVisibility(final int i) {
        super.setVisibility(i);
        if (this.f51557a != null) {
            this.f51557a.setVisibility(i);
            return;
        }
        AtomicInteger atomicInteger = this.f51561vf;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.zz.BizWebView.31
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.f51557a != null) {
                    BizWebView.this.f51557a.setVisibility(i);
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setAlpha(final float f) {
        super.setAlpha(f);
        if (this.f51557a != null) {
            this.f51557a.setAlpha(f);
            return;
        }
        AtomicInteger atomicInteger = this.f51561vf;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.zz.BizWebView.32
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.f51557a != null) {
                    BizWebView.this.f51557a.setAlpha(f);
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setOnScrollChangeListener(final View.OnScrollChangeListener onScrollChangeListener) {
        if (this.f51557a != null) {
            this.f51557a.setOnScrollChangeListener(onScrollChangeListener);
            return;
        }
        AtomicInteger atomicInteger = this.f51561vf;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.zz.BizWebView.33
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.f51557a != null) {
                    BizWebView.this.f51557a.setOnScrollChangeListener(onScrollChangeListener);
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9140t
    public void setTouchEventListener(final InterfaceC9140t.vf vfVar) {
        if (this.f51557a != null) {
            this.f51557a.setTouchEventListener(vfVar);
            return;
        }
        AtomicInteger atomicInteger = this.f51561vf;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.byazt.zz.BizWebView.34
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.f51557a != null) {
                    BizWebView.this.f51557a.setTouchEventListener(vfVar);
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    /* JADX INFO: renamed from: vf */
    public void mo42902vf(String str, String str2, Object obj) {
        if (this.f51557a != null) {
            this.f51557a.mo42902vf(str, str2, obj);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55085a(Runnable runnable) {
        C8811fo.m40998a().post(runnable);
    }
}
