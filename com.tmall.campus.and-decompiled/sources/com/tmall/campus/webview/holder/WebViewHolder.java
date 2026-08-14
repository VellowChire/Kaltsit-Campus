package com.tmall.campus.webview.holder;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.webview.IWVWebView;
import android.taobao.windvane.webview.WVUIModel;
import android.taobao.windvane.webview.WVWebView;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.webview.WVBridgeContainer;
import com.tmall.campus.webview.WVBridgeEngineDelegate;
import com.tmall.campus.webview.WebkitType;
import com.tmall.campus.webview.monitor.WVBridgeMonitor;
import com.unionpay.tsmservice.mini.data.Constant;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebViewHolder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 j2\u00020\u00012\u00020\u0002:\u0001jB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\bc\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010d\u001a\u00020\u0005¢\u0006\u0004\bc\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010f\u001a\u0004\u0018\u00010e¢\u0006\u0004\bc\u0010gB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010f\u001a\u0004\u0018\u00010e\u0012\u0006\u0010h\u001a\u00020(¢\u0006\u0004\bc\u0010iJ\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u0015\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0007¢\u0006\u0004\b%\u0010\rJ\r\u0010&\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\rJ\r\u0010'\u001a\u00020\u0007¢\u0006\u0004\b'\u0010\rJ'\u0010-\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J\r\u00100\u001a\u00020/¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b5\u0010\u0011J\u0019\u00108\u001a\u00020\u001d2\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010\rJ\u000f\u0010;\u001a\u00020\u000eH\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b=\u0010\u0011J)\u0010=\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010>H\u0016¢\u0006\u0004\b=\u0010@J\u000f\u0010A\u001a\u00020\u001dH\u0016¢\u0006\u0004\bA\u0010\u001fJ#\u0010C\u001a\u00020\u00072\b\u0010B\u001a\u0004\u0018\u00010\u000e2\b\u0010,\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u000eH\u0016¢\u0006\u0004\bE\u0010<J\u0019\u0010F\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bF\u0010\u0011J\u000f\u0010G\u001a\u00020/H\u0016¢\u0006\u0004\bG\u00101J\u000f\u0010H\u001a\u00020\u0007H\u0016¢\u0006\u0004\bH\u0010\rJ\u000f\u0010I\u001a\u00020\u0007H\u0016¢\u0006\u0004\bI\u0010\rJ\u000f\u0010J\u001a\u00020\u0007H\u0016¢\u0006\u0004\bJ\u0010\rJ#\u0010L\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u000e2\b\u0010K\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\bL\u0010MJ\u0019\u0010N\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0003H\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u000eH\u0016¢\u0006\u0004\bR\u0010<J\u0019\u0010T\u001a\u00020\u00072\b\u0010S\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bT\u0010\u0011R\"\u0010U\u001a\u00020\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001b\u0010b\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010\u001f¨\u0006k"}, m86443d2 = {"Lcom/tmall/campus/webview/holder/WebViewHolder;", "Landroid/widget/FrameLayout;", "Landroid/taobao/windvane/webview/IWVWebView;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/tmall/campus/webview/WebkitType;", "type", "", "initWebView", "(Landroid/content/Context;Lcom/tmall/campus/webview/WebkitType;)V", "init", "(Landroid/content/Context;)V", "setDownloadListener", "()V", "", "url", "downloadBySystemBrowser", "(Ljava/lang/String;)V", "setWebViewSettings", "script", "onJavaScriptEvaluated", "Lcom/tmall/campus/webview/holder/WebViewClientHolder;", "webViewClientHolder", "setWebViewClient", "(Lcom/tmall/campus/webview/holder/WebViewClientHolder;)V", "Lcom/tmall/campus/webview/holder/WebChromeClientHolder;", "webChromeClientHolder", "setWebChromeClient", "(Lcom/tmall/campus/webview/holder/WebChromeClientHolder;)V", "", "canGoBack", "()Z", "", "obj", "name", "addJavaScriptInterface", "(Ljava/lang/Object;Ljava/lang/String;)V", MessageID.onPause, "onResume", "destroy", "", "requestCode", Constant.KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/View;", "getCoreView", "()Landroid/view/View;", "Landroid/taobao/windvane/webview/WVUIModel;", "getWVUIModel", "()Landroid/taobao/windvane/webview/WVUIModel;", "loadUrl", "Ljava/lang/Runnable;", "runnable", "_post", "(Ljava/lang/Runnable;)Z", "refresh", "getUrl", "()Ljava/lang/String;", "evaluateJavascript", "Landroid/webkit/ValueCallback;", "resultCallback", "(Ljava/lang/String;Landroid/webkit/ValueCallback;)V", C3793d.f5690u, "event", IMUSWeexWatchAdapter.RECORD_FIREEVENT, "(Ljava/lang/String;Ljava/lang/String;)V", "getDataOnActive", "setDataOnActive", "getView", "showLoadingView", "hideLoadingView", "clearCache", MUSConfig.INSTANCE, "addJsObject", "(Ljava/lang/String;Ljava/lang/Object;)V", "getJsObject", "(Ljava/lang/String;)Ljava/lang/Object;", "_getContext", "()Landroid/content/Context;", "getUserAgentString", "ua", "setUserAgentString", "mWebView", "Landroid/taobao/windvane/webview/IWVWebView;", "getMWebView", "()Landroid/taobao/windvane/webview/IWVWebView;", "setMWebView", "(Landroid/taobao/windvane/webview/IWVWebView;)V", "mWebViewClient", "Lcom/tmall/campus/webview/holder/WebViewClientHolder;", "mWebChromeClient", "Lcom/tmall/campus/webview/holder/WebChromeClientHolder;", "useTaoBaoNetwork$delegate", "Lkotlin/Lazy;", "getUseTaoBaoNetwork", "useTaoBaoNetwork", "<init>", "webkitType", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class WebViewHolder extends FrameLayout implements IWVWebView {

    @Nullable
    public WebChromeClientHolder mWebChromeClient;
    public IWVWebView mWebView;

    @Nullable
    public WebViewClientHolder mWebViewClient;

    /* JADX INFO: renamed from: useTaoBaoNetwork$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy useTaoBaoNetwork;

    /* JADX INFO: compiled from: WebViewHolder.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WebkitType.values().length];
            try {
                iArr[WebkitType.f71544UC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WebkitType.CHROMIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final IWVWebView getMWebView() {
        IWVWebView iWVWebView = this.mWebView;
        if (iWVWebView != null) {
            return iWVWebView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mWebView");
        return null;
    }

    public final void setMWebView(@NotNull IWVWebView iWVWebView) {
        Intrinsics.checkNotNullParameter(iWVWebView, "<set-?>");
        this.mWebView = iWVWebView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getUseTaoBaoNetwork() {
        return ((Boolean) this.useTaoBaoNetwork.getValue()).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebViewHolder(@NotNull Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebViewHolder(@NotNull Context context, @NotNull WebkitType webkitType) {
        this(context, (AttributeSet) null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webkitType, "webkitType");
        initWebView(context, webkitType);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebViewHolder(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewHolder(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.useTaoBaoNetwork = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.tmall.campus.webview.holder.WebViewHolder$useTaoBaoNetwork$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConfigUtils.readBoolConfig("windvane_use_taobao_network", false));
            }
        });
    }

    public final void initWebView(Context context, WebkitType type) {
        IWVWebView iWVWebView;
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            iWVWebView = new WVUCWebView(context) { // from class: com.tmall.campus.webview.holder.WebViewHolder.initWebView.1
                {
                    getSettings().setLowPriWpkBid(AppInfo.INSTANCE.getUCH5AppBid());
                    setLongPressSaveImage(false);
                    if (WebViewHolder.this.getUseTaoBaoNetwork()) {
                        return;
                    }
                    WVUCWebView.setUseTaobaoNetwork(false);
                }

                @Override // android.taobao.windvane.extra.p001uc.WVUCWebView, android.taobao.windvane.webview.IWVWebView
                public void evaluateJavascript(@Nullable String script) {
                    super.evaluateJavascript(script);
                    WebViewHolder.this.onJavaScriptEvaluated(script);
                }
            };
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iWVWebView = new WVWebView(context) { // from class: com.tmall.campus.webview.holder.WebViewHolder.initWebView.2
                @Override // android.taobao.windvane.webview.WVWebView, android.taobao.windvane.webview.IWVWebView
                public void evaluateJavascript(@Nullable String script) {
                    super.evaluateJavascript(script);
                }
            };
        }
        setMWebView(iWVWebView);
        Object mWebView = getMWebView();
        Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.view.View");
        addView((View) mWebView, new ViewGroup.LayoutParams(-1, -1));
        init(context);
    }

    public final void init(Context context) {
        addJavaScriptInterface(new WVBridgeEngineDelegate(getMWebView()), "__windvane__");
        addJavaScriptInterface(new WVBridgeContainer(getMWebView()), "__container__");
        setWebViewClient(new WebViewClientHolder(context));
        setWebChromeClient(new WebChromeClientHolder(context));
        setWebViewSettings();
        setDownloadListener();
    }

    public final void setDownloadListener() {
        if (getMWebView() instanceof WVWebView) {
            IWVWebView mWebView = getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.taobao.windvane.webview.WVWebView");
            ((WVWebView) mWebView).setDownloadListener(new DownloadListener() { // from class: com.tmall.campus.webview.holder.WebViewHolder$$ExternalSyntheticLambda0
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    WebViewHolder.setDownloadListener$lambda$0(this.f$0, str, str2, str3, str4, j);
                }
            });
        } else {
            IWVWebView mWebView2 = getMWebView();
            Intrinsics.checkNotNull(mWebView2, "null cannot be cast to non-null type android.taobao.windvane.extra.uc.WVUCWebView");
            ((WVUCWebView) mWebView2).setDownloadListener(new com.p1574uc.webview.export.DownloadListener() { // from class: com.tmall.campus.webview.holder.WebViewHolder$$ExternalSyntheticLambda1
                @Override // com.p1574uc.webview.export.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    WebViewHolder.setDownloadListener$lambda$1(this.f$0, str, str2, str3, str4, j);
                }
            });
        }
    }

    public static final void setDownloadListener$lambda$0(WebViewHolder this$0, String str, String str2, String str3, String str4, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        this$0.downloadBySystemBrowser(str);
    }

    public static final void setDownloadListener$lambda$1(WebViewHolder this$0, String str, String str2, String str3, String str4, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        this$0.downloadBySystemBrowser(str);
    }

    public final void downloadBySystemBrowser(String url) {
        if (new Regex(ConfigUtils.readStringConfig("web_download_file_rule", "")).matches(url)) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            RouterExtensionsKt.openSystemBrowser(context, url);
        }
    }

    public final void setWebViewClient(@NotNull WebViewClientHolder webViewClientHolder) {
        Intrinsics.checkNotNullParameter(webViewClientHolder, "webViewClientHolder");
        if (getMWebView() instanceof WVWebView) {
            IWVWebView mWebView = getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.taobao.windvane.webview.WVWebView");
            ((WVWebView) mWebView).setWebViewClient(webViewClientHolder.getWVWebViewClient());
        } else {
            IWVWebView mWebView2 = getMWebView();
            Intrinsics.checkNotNull(mWebView2, "null cannot be cast to non-null type android.taobao.windvane.extra.uc.WVUCWebView");
            ((WVUCWebView) mWebView2).setWebViewClient(webViewClientHolder.getWVUCWebViewClient());
        }
        this.mWebViewClient = webViewClientHolder;
    }

    public final void setWebChromeClient(@NotNull WebChromeClientHolder webChromeClientHolder) {
        Intrinsics.checkNotNullParameter(webChromeClientHolder, "webChromeClientHolder");
        if (getMWebView() instanceof WVWebView) {
            IWVWebView mWebView = getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.taobao.windvane.webview.WVWebView");
            ((WVWebView) mWebView).setWebChromeClient(webChromeClientHolder.getWVWebChromeClient());
        } else {
            IWVWebView mWebView2 = getMWebView();
            Intrinsics.checkNotNull(mWebView2, "null cannot be cast to non-null type android.taobao.windvane.extra.uc.WVUCWebView");
            ((WVUCWebView) mWebView2).setWebChromeClient(webChromeClientHolder.getWVUCWebChromeClient());
        }
        this.mWebChromeClient = webChromeClientHolder;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void setWebViewSettings() {
        WebSettingsHolder webSettingsHolder;
        if (getMWebView() instanceof WVWebView) {
            IWVWebView mWebView = getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.taobao.windvane.webview.WVWebView");
            WebSettings settings = ((WVWebView) mWebView).getSettings();
            Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
            webSettingsHolder = new WebSettingsHolder(settings);
        } else {
            IWVWebView mWebView2 = getMWebView();
            Intrinsics.checkNotNull(mWebView2, "null cannot be cast to non-null type android.taobao.windvane.extra.uc.WVUCWebView");
            com.p1574uc.webview.export.WebSettings settings2 = ((WVUCWebView) mWebView2).getSettings();
            Intrinsics.checkNotNullExpressionValue(settings2, "getSettings(...)");
            webSettingsHolder = new WebSettingsHolder(settings2);
        }
        webSettingsHolder.setJavaScriptEnabled(true);
        webSettingsHolder.setSupportZoom(false);
        webSettingsHolder.useWideViewPort(true);
        webSettingsHolder.loadWithOverviewMode(true);
        webSettingsHolder.setMediaPlaybackRequiresUserGesture(false);
        webSettingsHolder.setBuiltInZoomControls(false);
        webSettingsHolder.setAllowFileAccess(true);
        webSettingsHolder.setAllowContentAccess(true);
    }

    public final void onJavaScriptEvaluated(String script) {
        int iIndexOf$default;
        String strSubstring;
        if (script == null || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) script, "(", 0, false, 6, (Object) null)) == -1) {
            return;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(script, "javascript:window.__windvane__&&window.__windvane__.onSuccess&&window.__windvane__.onSuccess", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(script, "javascript:window.WindVane&&window.WindVane.onSuccess", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(script, "javascript:window.__windvane__&&window.__windvane__.onFailure&&window.__windvane__.onFailure", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(script, "javascript:window.WindVane&&window.WindVane.onFailure", false, 2, null)) {
            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) script, SymbolExpUtil.SYMBOL_COMMA, 0, false, 6, (Object) null);
            int i = iIndexOf$default + 1;
            int i2 = iIndexOf$default + 2;
            try {
                String strSubstring2 = script.substring(i, i2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                if (Intrinsics.areEqual(strSubstring2, DXBindingXConstant.SINGLE_QUOTE)) {
                    strSubstring = script.substring(i2, iIndexOf$default2 - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = script.substring(i, iIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                String strSubstring3 = script.substring(iIndexOf$default2 + 2, script.length() - 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                WVBridgeMonitor.INSTANCE.onBridgeCallback(strSubstring, strSubstring3, StringsKt__StringsJVMKt.startsWith$default(script, "javascript:window.__windvane__&&window.__windvane__.onSuccess&&window.__windvane__.onSuccess", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(script, "javascript:window.WindVane&&window.WindVane.onSuccess", false, 2, null));
            } catch (Exception unused) {
            }
        }
    }

    public final boolean canGoBack() {
        if (getMWebView() instanceof WVWebView) {
            IWVWebView mWebView = getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.taobao.windvane.webview.WVWebView");
            return ((WVWebView) mWebView).canGoBack();
        }
        IWVWebView mWebView2 = getMWebView();
        Intrinsics.checkNotNull(mWebView2, "null cannot be cast to non-null type android.taobao.windvane.extra.uc.WVUCWebView");
        return ((WVUCWebView) mWebView2).canGoBack();
    }

    public final void addJavaScriptInterface(@NotNull Object obj, @NotNull String name) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(name, "name");
        if (getMWebView() instanceof WVWebView) {
            IWVWebView mWebView = getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.taobao.windvane.webview.WVWebView");
            ((WVWebView) mWebView).addJavascriptInterface(obj, name);
        } else {
            IWVWebView mWebView2 = getMWebView();
            Intrinsics.checkNotNull(mWebView2, "null cannot be cast to non-null type android.taobao.windvane.extra.uc.WVUCWebView");
            ((WVUCWebView) mWebView2).addJavascriptInterface(obj, name);
        }
    }

    public final void onPause() {
        if (getMWebView() instanceof WVWebView) {
            IWVWebView mWebView = getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.taobao.windvane.webview.WVWebView");
            ((WVWebView) mWebView).onPause();
        } else {
            IWVWebView mWebView2 = getMWebView();
            Intrinsics.checkNotNull(mWebView2, "null cannot be cast to non-null type android.taobao.windvane.extra.uc.WVUCWebView");
            ((WVUCWebView) mWebView2).onPause();
        }
    }

    public final void onResume() {
        if (getMWebView() instanceof WVWebView) {
            IWVWebView mWebView = getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.taobao.windvane.webview.WVWebView");
            ((WVWebView) mWebView).onResume();
        } else {
            IWVWebView mWebView2 = getMWebView();
            Intrinsics.checkNotNull(mWebView2, "null cannot be cast to non-null type android.taobao.windvane.extra.uc.WVUCWebView");
            ((WVUCWebView) mWebView2).onResume();
        }
    }

    public final void destroy() {
        if (getMWebView() instanceof WVWebView) {
            IWVWebView mWebView = getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.taobao.windvane.webview.WVWebView");
            ((WVWebView) mWebView).destroy();
        } else {
            IWVWebView mWebView2 = getMWebView();
            Intrinsics.checkNotNull(mWebView2, "null cannot be cast to non-null type android.taobao.windvane.extra.uc.WVUCWebView");
            ((WVUCWebView) mWebView2).destroy();
        }
    }

    public final void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (getMWebView() instanceof WVWebView) {
            IWVWebView mWebView = getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.taobao.windvane.webview.WVWebView");
            ((WVWebView) mWebView).onActivityResult(requestCode, resultCode, data);
        } else {
            IWVWebView mWebView2 = getMWebView();
            Intrinsics.checkNotNull(mWebView2, "null cannot be cast to non-null type android.taobao.windvane.extra.uc.WVUCWebView");
            ((WVUCWebView) mWebView2).onActivityResult(requestCode, resultCode, data);
        }
    }

    @NotNull
    public final View getCoreView() {
        if (getMWebView() instanceof WVWebView) {
            IWVWebView mWebView = getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.taobao.windvane.webview.WVWebView");
            return (WVWebView) mWebView;
        }
        IWVWebView mWebView2 = getMWebView();
        Intrinsics.checkNotNull(mWebView2, "null cannot be cast to non-null type android.taobao.windvane.extra.uc.WVUCWebView");
        View coreView = ((WVUCWebView) mWebView2).getCoreView();
        Intrinsics.checkNotNull(coreView);
        return coreView;
    }

    @Nullable
    public final WVUIModel getWVUIModel() {
        if (getMWebView() instanceof WVWebView) {
            IWVWebView mWebView = getMWebView();
            Intrinsics.checkNotNull(mWebView, "null cannot be cast to non-null type android.taobao.windvane.webview.WVWebView");
            return ((WVWebView) mWebView).getWvUIModel();
        }
        if (getMWebView() instanceof WVUCWebView) {
            IWVWebView mWebView2 = getMWebView();
            Intrinsics.checkNotNull(mWebView2, "null cannot be cast to non-null type android.taobao.windvane.extra.uc.WVUCWebView");
            return ((WVUCWebView) mWebView2).getWvUIModel();
        }
        throw null;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void loadUrl(@Nullable String url) {
        getMWebView().loadUrl(url);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public boolean _post(@Nullable Runnable runnable) {
        return getMWebView()._post(runnable);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void refresh() {
        getMWebView().refresh();
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    @NotNull
    public String getUrl() {
        String url = getMWebView().getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        return url;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void evaluateJavascript(@Nullable String script) {
        getMWebView().evaluateJavascript(script);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void evaluateJavascript(@Nullable String script, @Nullable ValueCallback<String> resultCallback) {
        getMWebView().evaluateJavascript(script, resultCallback);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public boolean back() {
        return getMWebView().back();
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void fireEvent(@Nullable String event, @Nullable String data) {
        getMWebView().fireEvent(event, data);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    @NotNull
    public String getDataOnActive() {
        String dataOnActive = getMWebView().getDataOnActive();
        Intrinsics.checkNotNullExpressionValue(dataOnActive, "getDataOnActive(...)");
        return dataOnActive;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void setDataOnActive(@Nullable String data) {
        getMWebView().setDataOnActive(data);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    @NotNull
    public View getView() {
        View view = getMWebView().getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void showLoadingView() {
        getMWebView().showLoadingView();
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void hideLoadingView() {
        getMWebView().hideLoadingView();
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void clearCache() {
        getMWebView().clearCache();
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void addJsObject(@Nullable String name, @Nullable Object instance) {
        getMWebView().addJsObject(name, instance);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    @NotNull
    public Object getJsObject(@Nullable String name) {
        Object jsObject = getMWebView().getJsObject(name);
        Intrinsics.checkNotNullExpressionValue(jsObject, "getJsObject(...)");
        return jsObject;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    @NotNull
    public Context _getContext() {
        Context context = getMWebView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    @NotNull
    public String getUserAgentString() {
        String userAgentString = getMWebView().getUserAgentString();
        Intrinsics.checkNotNullExpressionValue(userAgentString, "getUserAgentString(...)");
        return userAgentString;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void setUserAgentString(@Nullable String ua) {
        getMWebView().setUserAgentString(ua);
    }
}
