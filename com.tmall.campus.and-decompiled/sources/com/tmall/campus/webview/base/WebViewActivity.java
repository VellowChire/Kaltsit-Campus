package com.tmall.campus.webview.base;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.webview.R$drawable;
import com.tmall.campus.webview.R$id;
import com.tmall.campus.webview.R$layout;
import com.tmall.campus.webview.R$string;
import com.unionpay.tsmservice.mini.data.Constant;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebViewActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\bD\u0010\bJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bJ)\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u0011J\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u000f¢\u0006\u0004\b#\u0010\u001bJ\u000f\u0010$\u001a\u00020\u001eH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010\u001bJ\u0017\u0010)\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u001eH\u0002¢\u0006\u0004\b,\u0010!R$\u0010&\u001a\u0004\u0018\u00010\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b&\u0010-\u001a\u0004\b.\u0010\u0011\"\u0004\b/\u0010\u001bR\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00109R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010>\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b>\u0010%\"\u0004\b@\u0010!R\u0014\u0010A\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u0014\u0010B\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010-R\u0014\u0010C\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010-¨\u0006E"}, m86443d2 = {"Lcom/tmall/campus/webview/base/WebViewActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "Lcom/tmall/campus/webview/base/IHistoryCleaner;", "", "getLayoutId", "()I", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "initView", "Landroid/net/Uri;", ContentProviderManager.PROVIDER_URI, "processParam", "(Landroid/net/Uri;)V", "startWork", "", "getTrackPageName", "()Ljava/lang/String;", "onBackPressed", "requestCode", Constant.KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "title", "setWebViewTitle", "(Ljava/lang/String;)V", "clean", "getTrackPageExtParams", "", "hidden", "setNaviBarHidden", "(Z)V", Constants.KEY_MODE, "setStatusBarMode", "shouldSkipTaskRegistration", "()Z", "url", "setupShoppingCart", "currentUrl", "shouldShowShoppingCart", "(Ljava/lang/String;)Z", "applyInsets", "applyWindowInsets", "Ljava/lang/String;", "getUrl", "setUrl", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleBar$delegate", "Lkotlin/Lazy;", "getTitleBar", "()Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleBar", "Landroid/view/View;", "root$delegate", "getRoot", "()Landroid/view/View;", ProtocolConst.KEY_ROOT, "Lcom/tmall/campus/webview/base/BrowserFragment;", "webViewFragment", "Lcom/tmall/campus/webview/base/BrowserFragment;", "isEmbedWebViewUrl", "Z", "setEmbedWebViewUrl", "showShoppingCart", "shoppingCartRegex", "shoppingCartUrl", "<init>", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWebViewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewActivity.kt\ncom/tmall/campus/webview/base/WebViewActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,186:1\n29#2:187\n*S KotlinDebug\n*F\n+ 1 WebViewActivity.kt\ncom/tmall/campus/webview/base/WebViewActivity\n*L\n46#1:187\n*E\n"})
public class WebViewActivity extends BaseScreenshotActivity implements IHistoryCleaner {
    public boolean isEmbedWebViewUrl;

    @Nullable
    public String url;
    public BrowserFragment webViewFragment;

    /* JADX INFO: renamed from: titleBar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleBar = LazyKt__LazyJVMKt.lazy(new Function0<CampusTitleBar>() { // from class: com.tmall.campus.webview.base.WebViewActivity$titleBar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CampusTitleBar invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.title_bar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (CampusTitleBar) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: root$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy root = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.webview.base.WebViewActivity$root$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.root);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });
    public final boolean showShoppingCart = ConfigUtils.readBoolConfig("show_shopping_cart", false);

    @NotNull
    public final String shoppingCartRegex = ConfigUtils.readStringConfig("shopping_cart_regex", "");

    @NotNull
    public final String shoppingCartUrl = ConfigUtils.readStringConfig("shopping_cart_url", "");

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public boolean shouldSkipTaskRegistration() {
        return true;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    private final CampusTitleBar getTitleBar() {
        return (CampusTitleBar) this.titleBar.getValue();
    }

    private final View getRoot() {
        return (View) this.root.getValue();
    }

    /* JADX INFO: renamed from: isEmbedWebViewUrl, reason: from getter */
    public final boolean getIsEmbedWebViewUrl() {
        return this.isEmbedWebViewUrl;
    }

    public final void setEmbedWebViewUrl(boolean z) {
        this.isEmbedWebViewUrl = z;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_webview;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        this.url = getIntent().getStringExtra("url");
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        BrowserFragment browserFragment;
        String str = this.url;
        BrowserFragment browserFragment2 = null;
        if (str == null || str.length() == 0) {
            String string = getString(R$string.web_invalid_url);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtils.showToast$default(string, 0, 2, null);
            finish();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", this.url);
        String str2 = this.url;
        Intrinsics.checkNotNull(str2);
        Uri uri = Uri.parse(str2);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        String queryParameter = uri.getQueryParameter("useNativeStack");
        if (Intrinsics.areEqual(queryParameter != null ? StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter) : null, Boolean.TRUE)) {
            browserFragment = new RootBrowserFragment();
        } else {
            browserFragment = new BrowserFragment();
        }
        this.webViewFragment = browserFragment;
        processParam(uri);
        BrowserFragment browserFragment3 = this.webViewFragment;
        if (browserFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewFragment");
            browserFragment3 = null;
        }
        browserFragment3.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R$id.container;
        BrowserFragment browserFragment4 = this.webViewFragment;
        if (browserFragment4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewFragment");
        } else {
            browserFragment2 = browserFragment4;
        }
        fragmentTransactionBeginTransaction.replace(i, browserFragment2).commitAllowingStateLoss();
    }

    public final void processParam(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("hideNavigator");
        Boolean booleanStrictOrNull = queryParameter != null ? StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter) : null;
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(booleanStrictOrNull, bool)) {
            applyWindowInsets(false);
            StatusBarUtil.setTranslucentStatus(this);
            ViewExtensionsKt.gone(getTitleBar());
        } else {
            applyWindowInsets(true);
            StatusBarUtil statusBarUtil = StatusBarUtil.INSTANCE;
            statusBarUtil.setStatusBarColor(this, -1);
            statusBarUtil.setStatusBarDarkTheme(this, true);
            ViewExtensionsKt.visible(getTitleBar());
        }
        String queryParameter2 = uri.getQueryParameter("closeable");
        if (Intrinsics.areEqual(queryParameter2 != null ? StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter2) : null, bool)) {
            getTitleBar().enableCloseBtn();
        }
        String queryParameter3 = uri.getQueryParameter("statusBarMode");
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, queryParameter3 == null || queryParameter3.length() == 0 || Intrinsics.areEqual(queryParameter3, "dark"));
        String queryParameter4 = uri.getQueryParameter("hideTitleBar");
        Boolean booleanStrictOrNull2 = queryParameter4 != null ? StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter4) : null;
        if (Intrinsics.areEqual(booleanStrictOrNull2, bool)) {
            ViewExtensionsKt.gone(getTitleBar());
        } else if (Intrinsics.areEqual(booleanStrictOrNull2, Boolean.FALSE)) {
            ViewExtensionsKt.visible(getTitleBar());
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        setupShoppingCart(string);
    }

    public final void setupShoppingCart(String url) {
        if (!this.showShoppingCart || this.shoppingCartUrl.length() == 0 || url.length() == 0) {
            return;
        }
        if (shouldShowShoppingCart(url)) {
            getTitleBar().setRightIcon(R$drawable.ic_cart);
            getTitleBar().setOnRightClickListener(new View.OnClickListener() { // from class: com.tmall.campus.webview.base.WebViewActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WebViewActivity.setupShoppingCart$lambda$0(this.f$0, view);
                }
            });
        } else {
            getTitleBar().disableRightIcon();
        }
    }

    public static final void setupShoppingCart$lambda$0(WebViewActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RouterExtensionsKt.navigateToWebView(this$0, this$0.shoppingCartUrl);
    }

    public final boolean shouldShowShoppingCart(String currentUrl) {
        try {
            return new Regex(this.shoppingCartRegex).matches(currentUrl);
        } catch (Exception unused) {
            return false;
        }
    }

    public final void applyWindowInsets(final boolean applyInsets) {
        getRoot().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.tmall.campus.webview.base.WebViewActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return WebViewActivity.applyWindowInsets$lambda$1(applyInsets, view, windowInsets);
            }
        });
        getRoot().requestApplyInsets();
    }

    public static final WindowInsets applyWindowInsets$lambda$1(boolean z, View view, WindowInsets windowInsets) {
        if (z) {
            view.setPadding(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        } else {
            view.setPadding(windowInsets.getSystemWindowInsetLeft(), 0, windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return windowInsets;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BrowserFragment browserFragment = this.webViewFragment;
        if (browserFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewFragment");
            browserFragment = null;
        }
        if (browserFragment.goBack()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        BrowserFragment browserFragment = this.webViewFragment;
        if (browserFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewFragment");
            browserFragment = null;
        }
        browserFragment.onActivityResult(requestCode, resultCode, data);
    }

    public final void setWebViewTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getTitleBar().setTitle(title);
    }

    @Override // com.tmall.campus.webview.base.IHistoryCleaner
    public void clean() {
        BrowserFragment browserFragment = this.webViewFragment;
        if (browserFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewFragment");
            browserFragment = null;
        }
        browserFragment.setClearHistoryCache(true);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    /* JADX INFO: renamed from: getTrackPageExtParams, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public final void setNaviBarHidden(boolean hidden) {
        if (hidden) {
            applyWindowInsets(false);
            StatusBarUtil.setTranslucentStatus(this);
            ViewExtensionsKt.gone(getTitleBar());
        } else {
            applyWindowInsets(true);
            StatusBarUtil statusBarUtil = StatusBarUtil.INSTANCE;
            statusBarUtil.setStatusBarColor(this, -1);
            statusBarUtil.setStatusBarDarkTheme(this, true);
            ViewExtensionsKt.visible(getTitleBar());
        }
    }

    public final void setStatusBarMode(@NotNull String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (Intrinsics.areEqual(mode, "dark")) {
            StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        } else if (Intrinsics.areEqual(mode, AtomString.ATOM_EXT_light)) {
            StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, false);
        }
    }
}
