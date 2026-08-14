package android.taobao.windvane.extra.p001uc;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.export.prerender.IPrerenderAttachListener;
import android.taobao.windvane.export.prerender.IPrerenderSuccessListener;
import android.taobao.windvane.export.webview.IWebViewContext;
import android.taobao.windvane.export.webview.IWebViewPageModel;
import android.taobao.windvane.export.webview.ResponseInfo;
import android.taobao.windvane.extra.p001uc.pool.PreCreateInfo;
import android.taobao.windvane.extra.performance.BuiltinWebViewPageModel;
import android.taobao.windvane.extra.performance.WVWebViewPageModel;
import android.taobao.windvane.util.TaoLog;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p1574uc.webview.export.extension.UCExtension;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class WebViewContext implements IWebViewContext {
    public String customMegaBizId;
    public String customMegaNamespace;
    public PreCreateInfo mPreCreateInfo;
    public String mRealUrl;
    public ResponseInfo mResponseInfo;

    @NonNull
    public final WVUCWebView mWebView;
    public final List<IPrerenderAttachListener> prerenderAttachEventListeners = new CopyOnWriteArrayList();
    public final List<IPrerenderSuccessListener> prerenderSuccessEventListeners = new CopyOnWriteArrayList();
    public boolean mIsClientPrerender = false;
    public boolean mHitSnapshot = false;
    public boolean mEnableAsyncJSAPIChannel = false;
    public boolean mIsThemis = false;
    public final WVWebViewPageModel webViewPageModel = new WVWebViewPageModel();

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public IWebViewContext.IMegaHandler getMegaHandler() {
        return null;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void setMegaHandler(IWebViewContext.IMegaHandler iMegaHandler) {
    }

    public WebViewContext(@NonNull final WVUCWebView wVUCWebView) {
        this.mWebView = wVUCWebView;
        if (WVCommonConfig.commonConfig.enableFixAPMDataLost) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            wVUCWebView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: android.taobao.windvane.extra.uc.WebViewContext.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(@NonNull View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(@NonNull View view) {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        TaoLog.m22i("WebViewContext", "addBuiltinPageModel");
                        WebViewContext.this.addWebViewPageModel(new BuiltinWebViewPageModel(wVUCWebView));
                        if (WebViewContext.this.mIsClientPrerender) {
                            UCExtension uCExtension = wVUCWebView.getUCExtension();
                            if (uCExtension != null) {
                                uCExtension.setIsPreRender(false);
                                WebViewContext.this.getWebViewPageModel().onProperty("H5_PreRender", Boolean.TRUE);
                                WebViewContext.this.getWebViewPageModel().onProperty("H5_URL", wVUCWebView.getUrl());
                            }
                            for (IPrerenderAttachListener iPrerenderAttachListener : WebViewContext.this.prerenderAttachEventListeners) {
                                if (iPrerenderAttachListener != null) {
                                    iPrerenderAttachListener.onAttach(wVUCWebView.getWebViewContext().getRealUrl());
                                }
                            }
                        }
                        wVUCWebView.removeOnAttachStateChangeListener(this);
                    }
                }
            });
        } else {
            addWebViewPageModel(new BuiltinWebViewPageModel(wVUCWebView));
        }
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    @Nullable
    public PreCreateInfo getPreCreateInfo() {
        return this.mPreCreateInfo;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void setPreCreateInfo(PreCreateInfo preCreateInfo) {
        this.mPreCreateInfo = preCreateInfo;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public boolean isHitSnapshot() {
        return this.mHitSnapshot;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void setHitSnapshot(boolean z) {
        this.mHitSnapshot = z;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void setRealUrl(String str) {
        this.mRealUrl = str;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public String getRealUrl() {
        return this.mRealUrl;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void setMainFrameResponseInfo(ResponseInfo responseInfo) {
        this.mResponseInfo = responseInfo;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    @NonNull
    public IWebViewPageModel getWebViewPageModel() {
        return this.webViewPageModel;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void addWebViewPageModel(IWebViewPageModel iWebViewPageModel) {
        this.webViewPageModel.addWebViewPageModel(iWebViewPageModel);
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void addPrerenderAttachEventListener(IPrerenderAttachListener iPrerenderAttachListener) {
        this.prerenderAttachEventListeners.add(iPrerenderAttachListener);
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void removePrerenderAttachEventListener() {
        this.prerenderAttachEventListeners.clear();
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void addPrerenderSuccessEventListener(IPrerenderSuccessListener iPrerenderSuccessListener) {
        this.prerenderSuccessEventListeners.add(iPrerenderSuccessListener);
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void notifyPrerenderSuccess() {
        for (IPrerenderSuccessListener iPrerenderSuccessListener : this.prerenderSuccessEventListeners) {
            if (iPrerenderSuccessListener != null) {
                iPrerenderSuccessListener.onSuccess();
            }
        }
        this.prerenderSuccessEventListeners.clear();
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void setIsClientPrerender(boolean z) {
        UCExtension uCExtension;
        this.mIsClientPrerender = z;
        if (!z || (uCExtension = this.mWebView.getUCExtension()) == null) {
            return;
        }
        uCExtension.setIsPreRender(true);
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public boolean isClientPrerender() {
        return this.mIsClientPrerender;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public boolean isThemis() {
        return this.mIsThemis;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void setThemis(boolean z) {
        this.mIsThemis = z;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public String getCustomMegaBizId() {
        return this.customMegaBizId;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void setCustomMegaBizId(String str) {
        this.customMegaBizId = str;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public String getCustomMegaNamespace() {
        return this.customMegaNamespace;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void setCustomMegaNamespace(String str) {
        this.customMegaNamespace = str;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public boolean getEnableAsyncJSAPIChannel() {
        return this.mEnableAsyncJSAPIChannel;
    }

    @Override // android.taobao.windvane.export.webview.IWebViewContext
    public void setEnableAsyncJSAPIChannel(boolean z) {
        this.mEnableAsyncJSAPIChannel = z;
    }
}
