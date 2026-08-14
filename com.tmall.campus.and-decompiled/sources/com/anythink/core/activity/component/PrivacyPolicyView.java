package com.anythink.core.activity.component;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.anythink.core.api.ATSDK;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5202p;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes2.dex */
public class PrivacyPolicyView extends RelativeLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: n */
    private static String f10355n = "PrivacyPolicyView";

    /* JADX INFO: renamed from: a */
    ViewGroup f10356a;

    /* JADX INFO: renamed from: b */
    LinearLayout f10357b;

    /* JADX INFO: renamed from: c */
    LoadingView f10358c;

    /* JADX INFO: renamed from: d */
    TextView f10359d;

    /* JADX INFO: renamed from: e */
    FrameLayout f10360e;

    /* JADX INFO: renamed from: f */
    WebView f10361f;

    /* JADX INFO: renamed from: g */
    CheckBox f10362g;

    /* JADX INFO: renamed from: h */
    View f10363h;

    /* JADX INFO: renamed from: i */
    TextView f10364i;

    /* JADX INFO: renamed from: j */
    boolean f10365j;

    /* JADX INFO: renamed from: k */
    boolean f10366k;

    /* JADX INFO: renamed from: l */
    String f10367l;

    /* JADX INFO: renamed from: m */
    InterfaceC4448a f10368m;

    /* JADX INFO: renamed from: com.anythink.core.activity.component.PrivacyPolicyView$a */
    public interface InterfaceC4448a {
        void onLevelSelect(int i);

        void onPageLoadFail();

        void onPageLoadSuccess();
    }

    public PrivacyPolicyView(Context context) {
        super(context);
        this.f10365j = true;
        this.f10366k = false;
        LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "privace_policy_layout", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f10356a = (ViewGroup) findViewById(C5202p.m14641a(getContext(), "policy_content_view", "id"));
        this.f10357b = (LinearLayout) findViewById(C5202p.m14641a(getContext(), "policy_loading_view", "id"));
        this.f10358c = new LoadingView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C5202p.m14640a(getContext(), 30.0f), C5202p.m14640a(getContext(), 30.0f));
        layoutParams.gravity = 1;
        this.f10358c.setLayoutParams(layoutParams);
        this.f10359d = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = C5202p.m14640a(getContext(), 5.0f);
        this.f10359d.setLayoutParams(layoutParams2);
        this.f10359d.setText("Page failed to load, please try again later.");
        this.f10359d.setTextColor(-8947849);
        this.f10359d.setTextSize(1, 12.0f);
        this.f10357b.addView(this.f10358c);
        this.f10357b.addView(this.f10359d);
        this.f10357b.setOnClickListener(new ViewOnClickListenerC44451());
        this.f10360e = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "policy_webview_area", "id"));
        WebView webView = new WebView(getContext());
        this.f10361f = webView;
        C5201o.m14613a(webView);
        this.f10360e.addView(this.f10361f, new FrameLayout.LayoutParams(-1, -1));
        WebSettings settings = this.f10361f.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(false);
            settings.setCacheMode(-1);
            settings.setBuiltInZoomControls(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setDomStorageEnabled(true);
            settings.setSupportZoom(false);
            settings.setSavePassword(false);
            settings.setDatabaseEnabled(false);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            settings.setPluginState(WebSettings.PluginState.ON);
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
        }
        this.f10361f.setWebViewClient(new C44462());
        this.f10361f.setWebChromeClient(new C44473());
        this.f10362g = (CheckBox) findViewById(C5202p.m14641a(getContext(), "policy_check_box", "id"));
        this.f10363h = findViewById(C5202p.m14641a(getContext(), "policy_agree_view", "id"));
        this.f10364i = (TextView) findViewById(C5202p.m14641a(getContext(), "policy_reject_view", "id"));
        this.f10363h.setOnClickListener(this);
        this.f10364i.setOnClickListener(this);
        int iM14640a = C5202p.m14640a(getContext(), 20.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-13472268);
        gradientDrawable.setCornerRadius(iM14640a);
        this.f10363h.setBackgroundDrawable(gradientDrawable);
        this.f10364i.setText(Html.fromHtml("<u>No,Thanks</u>"));
    }

    /* JADX INFO: renamed from: b */
    private void m7388b() {
        LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "privace_policy_layout", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f10356a = (ViewGroup) findViewById(C5202p.m14641a(getContext(), "policy_content_view", "id"));
        this.f10357b = (LinearLayout) findViewById(C5202p.m14641a(getContext(), "policy_loading_view", "id"));
        this.f10358c = new LoadingView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C5202p.m14640a(getContext(), 30.0f), C5202p.m14640a(getContext(), 30.0f));
        layoutParams.gravity = 1;
        this.f10358c.setLayoutParams(layoutParams);
        this.f10359d = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = C5202p.m14640a(getContext(), 5.0f);
        this.f10359d.setLayoutParams(layoutParams2);
        this.f10359d.setText("Page failed to load, please try again later.");
        this.f10359d.setTextColor(-8947849);
        this.f10359d.setTextSize(1, 12.0f);
        this.f10357b.addView(this.f10358c);
        this.f10357b.addView(this.f10359d);
        this.f10357b.setOnClickListener(new ViewOnClickListenerC44451());
        this.f10360e = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "policy_webview_area", "id"));
        WebView webView = new WebView(getContext());
        this.f10361f = webView;
        C5201o.m14613a(webView);
        this.f10360e.addView(this.f10361f, new FrameLayout.LayoutParams(-1, -1));
        WebSettings settings = this.f10361f.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(false);
            settings.setCacheMode(-1);
            settings.setBuiltInZoomControls(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setDomStorageEnabled(true);
            settings.setSupportZoom(false);
            settings.setSavePassword(false);
            settings.setDatabaseEnabled(false);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            settings.setPluginState(WebSettings.PluginState.ON);
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
        }
        this.f10361f.setWebViewClient(new C44462());
        this.f10361f.setWebChromeClient(new C44473());
        this.f10362g = (CheckBox) findViewById(C5202p.m14641a(getContext(), "policy_check_box", "id"));
        this.f10363h = findViewById(C5202p.m14641a(getContext(), "policy_agree_view", "id"));
        this.f10364i = (TextView) findViewById(C5202p.m14641a(getContext(), "policy_reject_view", "id"));
        this.f10363h.setOnClickListener(this);
        this.f10364i.setOnClickListener(this);
        int iM14640a = C5202p.m14640a(getContext(), 20.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-13472268);
        gradientDrawable.setCornerRadius(iM14640a);
        this.f10363h.setBackgroundDrawable(gradientDrawable);
        this.f10364i.setText(Html.fromHtml("<u>No,Thanks</u>"));
    }

    /* JADX INFO: renamed from: com.anythink.core.activity.component.PrivacyPolicyView$1 */
    public class ViewOnClickListenerC44451 implements View.OnClickListener {
        public ViewOnClickListenerC44451() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            try {
                PrivacyPolicyView privacyPolicyView = PrivacyPolicyView.this;
                if (privacyPolicyView.f10361f == null || privacyPolicyView.f10366k) {
                    return;
                }
                privacyPolicyView.f10365j = true;
                Log.d(PrivacyPolicyView.f10355n, "reload.......");
                PrivacyPolicyView privacyPolicyView2 = PrivacyPolicyView.this;
                privacyPolicyView2.loadPolicyUrl(privacyPolicyView2.f10367l);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m7390c() {
        WebSettings settings = this.f10361f.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(false);
            settings.setCacheMode(-1);
            settings.setBuiltInZoomControls(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setDomStorageEnabled(true);
            settings.setSupportZoom(false);
            settings.setSavePassword(false);
            settings.setDatabaseEnabled(false);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
            settings.setPluginState(WebSettings.PluginState.ON);
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
        }
        this.f10361f.setWebViewClient(new C44462());
        this.f10361f.setWebChromeClient(new C44473());
    }

    /* JADX INFO: renamed from: com.anythink.core.activity.component.PrivacyPolicyView$2 */
    public class C44462 extends WebViewClient {
        public C44462() {
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Log.d(PrivacyPolicyView.f10355n, "onPageStarted:".concat(String.valueOf(str)));
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            try {
                Log.d(PrivacyPolicyView.f10355n, "onPageFinished:" + str + "   mIsWebViewloadSuccess:" + PrivacyPolicyView.this.f10365j);
                if (PrivacyPolicyView.this.f10367l.equals(str)) {
                    PrivacyPolicyView privacyPolicyView = PrivacyPolicyView.this;
                    if (privacyPolicyView.f10365j) {
                        privacyPolicyView.f10357b.setVisibility(4);
                        PrivacyPolicyView.this.f10356a.setVisibility(0);
                        PrivacyPolicyView.this.f10357b.setVisibility(8);
                        PrivacyPolicyView.this.f10358c.clearAnimation();
                        InterfaceC4448a interfaceC4448a = PrivacyPolicyView.this.f10368m;
                        if (interfaceC4448a != null) {
                            interfaceC4448a.onPageLoadSuccess();
                        }
                    } else {
                        privacyPolicyView.f10357b.setVisibility(0);
                        PrivacyPolicyView.this.f10358c.clearAnimation();
                        PrivacyPolicyView.this.f10359d.setVisibility(0);
                        PrivacyPolicyView.this.f10356a.setVisibility(8);
                        InterfaceC4448a interfaceC4448a2 = PrivacyPolicyView.this.f10368m;
                        if (interfaceC4448a2 != null) {
                            interfaceC4448a2.onPageLoadFail();
                        }
                    }
                    PrivacyPolicyView.this.f10366k = false;
                    super.onPageFinished(webView, str);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Log.d(PrivacyPolicyView.f10355n, "shouldOverrideUrlLoading:".concat(String.valueOf(str)));
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            PrivacyPolicyView.m7387a(PrivacyPolicyView.this.getContext(), str);
            return true;
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            PrivacyPolicyView.this.f10365j = false;
            Log.d(PrivacyPolicyView.f10355n, "onPageFinished:" + webResourceError.getErrorCode());
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.activity.component.PrivacyPolicyView$3 */
    public class C44473 extends WebChromeClient {
        public C44473() {
        }

        @Override // android.webkit.WebChromeClient
        public final void onReceivedTitle(WebView webView, String str) {
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("error")) {
                PrivacyPolicyView.this.f10365j = false;
            }
            super.onReceivedTitle(webView, str);
        }
    }

    public void loadPolicyUrl(String str) {
        if (this.f10366k) {
            return;
        }
        this.f10367l = str;
        if (C5202p.m14652a(getContext())) {
            this.f10365j = true;
            this.f10357b.setVisibility(0);
            this.f10358c.clearAnimation();
            this.f10358c.startAnimation();
            this.f10359d.setVisibility(8);
            this.f10366k = true;
            if (this.f10367l.equals(this.f10361f.getUrl())) {
                this.f10361f.reload();
                return;
            } else {
                this.f10361f.loadUrl(this.f10367l);
                return;
            }
        }
        this.f10365j = false;
        this.f10357b.setVisibility(0);
        this.f10358c.clearAnimation();
        this.f10359d.setVisibility(0);
        this.f10356a.setVisibility(8);
        InterfaceC4448a interfaceC4448a = this.f10368m;
        if (interfaceC4448a != null) {
            interfaceC4448a.onPageLoadFail();
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m7389b(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    public void destory() {
        try {
            removeAllViews();
            ViewGroup viewGroup = this.f10356a;
            if (viewGroup != null) {
                viewGroup.removeAllViews();
            }
            FrameLayout frameLayout = this.f10360e;
            if (frameLayout != null) {
                frameLayout.removeView(this.f10361f);
                this.f10361f.removeAllViews();
            }
            WebView webView = this.f10361f;
            if (webView != null) {
                webView.clearHistory();
                this.f10361f.clearCache(true);
                this.f10361f.destroy();
                this.f10361f = null;
            }
        } catch (Throwable unused) {
        }
    }

    public void setResultCallbackListener(InterfaceC4448a interfaceC4448a) {
        this.f10368m = interfaceC4448a;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f10363h) {
            ATSDK.setGDPRUploadDataLevel(getContext(), 0);
            view.setTag(0);
            InterfaceC4448a interfaceC4448a = this.f10368m;
            if (interfaceC4448a != null) {
                interfaceC4448a.onLevelSelect(0);
                return;
            }
            return;
        }
        if (view == this.f10364i) {
            ATSDK.setGDPRUploadDataLevel(getContext(), 1);
            view.setTag(1);
            InterfaceC4448a interfaceC4448a2 = this.f10368m;
            if (interfaceC4448a2 != null) {
                interfaceC4448a2.onLevelSelect(1);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7387a(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.setFlags(268435456);
        context.startActivity(intent);
    }
}
