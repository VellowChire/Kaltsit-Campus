package com.beizi.fusion.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6193f9;
import com.beizi.fusion.AbstractC6449nq;
import com.beizi.fusion.AbstractC6828zp;
import com.beizi.fusion.C5985R;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BZLpView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private WebView f27124a;

    /* JADX INFO: renamed from: b */
    private ProgressBar f27125b;

    /* JADX INFO: renamed from: c */
    private InterfaceC6701d f27126c;

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZLpView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6699b extends AbstractC6828zp {
        public C6699b(Activity activity) {
            super(activity);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            jsResult.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (BZLpView.this.f27125b == null) {
                return;
            }
            if (i < 100 && BZLpView.this.f27125b.getVisibility() == 8) {
                BZLpView.this.f27125b.setVisibility(0);
            }
            BZLpView.this.f27125b.setProgress(i);
            if (i == 100) {
                BZLpView.this.f27125b.setVisibility(8);
            }
        }

        @Override // com.beizi.fusion.AbstractC6828zp, android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            super.onShowCustomView(view, customViewCallback);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZLpView$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC6700c implements View.OnClickListener {
        public ViewOnClickListenerC6700c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                BZLpView.this.removeAllViews();
                BZLpView.this.detachedFromWindow();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZLpView$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface InterfaceC6701d {
        void onDetachedFromWindow();
    }

    public BZLpView(@NonNull Context context) {
        super(context);
        m25336a();
    }

    public void detachedFromWindow() {
        try {
            InterfaceC6701d interfaceC6701d = this.f27126c;
            if (interfaceC6701d != null) {
                interfaceC6701d.onDetachedFromWindow();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setData(String str) {
        WebView webView;
        try {
            if (TextUtils.isEmpty(str) || (webView = this.f27124a) == null) {
                return;
            }
            webView.loadUrl(str, AbstractC6193f9.m21180a());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setOnDetachedFromWindowListener(InterfaceC6701d interfaceC6701d) {
        this.f27126c = interfaceC6701d;
    }

    /* JADX INFO: renamed from: a */
    private void m25336a() {
        try {
            View viewInflate = LayoutInflater.from(getContext()).inflate(C5985R.layout.activtiy_beizi_landingpage, (ViewGroup) null);
            viewInflate.setBackgroundColor(Color.parseColor("#FFFFFF"));
            this.f27124a = (WebView) viewInflate.findViewById(C5985R.id.lp_web_view);
            this.f27125b = (ProgressBar) findViewById(C5985R.id.lp_progress_bar);
            AbstractC6449nq.m23449c(this.f27124a);
            this.f27124a.setWebViewClient(new C6698a());
            if (getContext() instanceof Activity) {
                this.f27124a.setWebChromeClient(new C6699b((Activity) getContext()));
            }
            ((ImageView) viewInflate.findViewById(C5985R.id.lp_close_iv)).setOnClickListener(new ViewOnClickListenerC6700c());
            addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
        } catch (Exception unused) {
        }
    }

    public BZLpView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m25336a();
    }

    public BZLpView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m25336a();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZLpView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6698a extends WebViewClient {
        public C6698a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                Uri url = webResourceRequest.getUrl();
                if (url == null) {
                    return false;
                }
                return !url.toString().startsWith("http");
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return !str.startsWith("http");
        }
    }
}
