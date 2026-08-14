package android.taobao.windvane.extra.p001uc.preRender;

import android.content.Context;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.webview.IPreRenderWebView;
import android.text.TextUtils;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class PreRenderWebView extends WVUCWebView implements IPreRenderWebView {
    public long expireTime;
    public boolean isPreRender;
    public boolean preRenderSuccess;
    public String realUrl;

    public PreRenderWebView(Context context) {
        super(context);
        this.isPreRender = false;
        this.preRenderSuccess = false;
        this.expireTime = 0L;
        this.realUrl = null;
    }

    public PreRenderWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isPreRender = false;
        this.preRenderSuccess = false;
        this.expireTime = 0L;
        this.realUrl = null;
    }

    public PreRenderWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isPreRender = false;
        this.preRenderSuccess = false;
        this.expireTime = 0L;
        this.realUrl = null;
    }

    private String getAttachData() {
        if (TextUtils.isEmpty(this.realUrl)) {
            return "{}";
        }
        return "{ \"url\": \"" + this.realUrl + "\" }";
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebView, com.p1574uc.webview.export.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.isPreRender) {
            fireEvent("WV.Event.Preload.Attach", getAttachData());
            if (getUCExtension() != null) {
                post(new Runnable() { // from class: android.taobao.windvane.extra.uc.preRender.PreRenderWebView.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PreRenderWebView.this.getUCExtension() != null) {
                            PreRenderWebView.this.getUCExtension().setIsPreRender(false);
                        }
                    }
                });
            }
            try {
                getWebViewContext().getWebViewPageModel().onProperty("H5_PreRender", Boolean.TRUE);
                getWebViewContext().getWebViewPageModel().onProperty("H5_URL", getUrl());
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.isPreRender = false;
        }
    }

    public boolean isPreRenderSuccess() {
        return this.preRenderSuccess;
    }

    public void setPreRenderSuccess(boolean z) {
        this.preRenderSuccess = z;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public void setExpireTime(long j) {
        this.expireTime = j;
    }

    public void setRealUrl(String str) {
        this.realUrl = str;
    }

    @Override // android.taobao.windvane.webview.IPreRenderWebView
    public boolean isPreRender() {
        return this.isPreRender;
    }
}
