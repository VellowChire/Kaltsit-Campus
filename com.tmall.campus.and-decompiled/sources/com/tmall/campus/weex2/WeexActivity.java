package com.tmall.campus.weex2;

import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.didi.drouter.annotation.Router;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.weex.WeexErrorType;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceListener;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.utils.StatusBarUtil;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WeexActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/weex/open")
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 +2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001+B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0016J&\u0010\u001a\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000eH\u0016J&\u0010\u001e\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u001f\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J.\u0010 \u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010!\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010#\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010!\u001a\u00020\"H\u0016J.\u0010$\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010%\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010&\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010%\u001a\u00020\"H\u0016J&\u0010'\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010(\u001a\u00020\u00102\b\u0010)\u001a\u0004\u0018\u00010*H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/weex2/WeexActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/taobao/android/weex_ability/page/WeexContainerFragment$OnDowngradeListener;", "Lcom/taobao/android/weex/WeexInstanceListener;", "()V", IAKPopRender.RenderType.FRAGMENT, "Lcom/taobao/android/weex_ability/page/WeexContainerFragment;", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "getTitleBar", "()Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleBar$delegate", "Lkotlin/Lazy;", "weexUrl", "", "addFragment", "", "getLayoutId", "", "getTrackPageName", WeexContainerFragment.KEY_INIT_DATA, "initView", "onDestroyed", MUSConfig.INSTANCE, "Lcom/taobao/android/weex/WeexInstance;", "onDowngrade", "onEngineException", "type", "Lcom/taobao/android/weex/WeexErrorType;", MediationConstant.KEY_ERROR_MSG, "onExecuteFailed", "onExecuteSuccess", "onInitFailed", "isCache", "", "onInitSuccess", "onRenderFailed", "isRefresh", "onRenderSuccess", "onScriptException", "processParam", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "Companion", "campus_weex2_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nWeexActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeexActivity.kt\ncom/tmall/campus/weex2/WeexActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,133:1\n29#2:134\n*S KotlinDebug\n*F\n+ 1 WeexActivity.kt\ncom/tmall/campus/weex2/WeexActivity\n*L\n45#1:134\n*E\n"})
public final class WeexActivity extends BaseActivity implements WeexContainerFragment.OnDowngradeListener, WeexInstanceListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static WeakReference<WeexInstance> weexInstanceRef;
    public WeexContainerFragment fragment;

    /* JADX INFO: renamed from: titleBar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleBar = LazyKt__LazyJVMKt.lazy(new Function0<CampusTitleBar>() { // from class: com.tmall.campus.weex2.WeexActivity$titleBar$2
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

    @Nullable
    public String weexUrl;

    /* JADX INFO: compiled from: WeexActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/weex2/WeexActivity$Companion;", "", "Ljava/lang/ref/WeakReference;", "Lcom/taobao/android/weex/WeexInstance;", "weexInstanceRef", "Ljava/lang/ref/WeakReference;", "getWeexInstanceRef", "()Ljava/lang/ref/WeakReference;", "setWeexInstanceRef", "(Ljava/lang/ref/WeakReference;)V", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "campus_weex2_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @Nullable
        public final WeakReference<WeexInstance> getWeexInstanceRef() {
            return WeexActivity.weexInstanceRef;
        }
    }

    private final CampusTitleBar getTitleBar() {
        return (CampusTitleBar) this.titleBar.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        String stringExtra = getIntent().getStringExtra("url");
        Logger.i$default(Logger.INSTANCE, "WeexActivity", "url: " + stringExtra, null, 4, null);
        if (stringExtra == null || StringsKt__StringsJVMKt.isBlank(stringExtra)) {
            finish();
        } else {
            this.weexUrl = stringExtra;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        Uri uri;
        super.initView();
        addFragment();
        String str = this.weexUrl;
        if (str != null) {
            uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        } else {
            uri = null;
        }
        processParam(uri);
    }

    private final void processParam(Uri uri) {
        if (uri == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter("hideNavigator");
        Boolean booleanStrictOrNull = queryParameter != null ? StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter) : null;
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(booleanStrictOrNull, bool)) {
            StatusBarUtil.setTranslucentStatus(this);
            ViewExtensionsKt.gone(getTitleBar());
        }
        String queryParameter2 = uri.getQueryParameter("closeable");
        if (Intrinsics.areEqual(queryParameter2 != null ? StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter2) : null, bool)) {
            getTitleBar().enableCloseBtn();
        }
        String queryParameter3 = uri.getQueryParameter("statusBarMode");
        if (queryParameter3 != null && queryParameter3.length() != 0) {
            StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, Intrinsics.areEqual(queryParameter3, "dark"));
        }
        String queryParameter4 = uri.getQueryParameter("hideTitleBar");
        Boolean booleanStrictOrNull2 = queryParameter4 != null ? StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter4) : null;
        if (Intrinsics.areEqual(booleanStrictOrNull2, bool)) {
            ViewExtensionsKt.gone(getTitleBar());
        } else if (Intrinsics.areEqual(booleanStrictOrNull2, Boolean.FALSE)) {
            ViewExtensionsKt.visible(getTitleBar());
        }
    }

    public final void addFragment() {
        HashMap map = new HashMap();
        String str = this.weexUrl;
        WeexContainerFragment weexContainerFragment = null;
        WeexContainerFragment weexContainerFragmentNewInstance = WeexContainerFragment.newInstance(str, str, null, null, map);
        Intrinsics.checkNotNullExpressionValue(weexContainerFragmentNewInstance, "newInstance(...)");
        this.fragment = weexContainerFragmentNewInstance;
        if (weexContainerFragmentNewInstance == null) {
            Intrinsics.throwUninitializedPropertyAccessException(IAKPopRender.RenderType.FRAGMENT);
            weexContainerFragmentNewInstance = null;
        }
        weexContainerFragmentNewInstance.setOnDowngradeListener(this);
        WeexContainerFragment weexContainerFragment2 = this.fragment;
        if (weexContainerFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(IAKPopRender.RenderType.FRAGMENT);
            weexContainerFragment2 = null;
        }
        weexContainerFragment2.setWeexInstanceListener(this);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R$id.container;
        WeexContainerFragment weexContainerFragment3 = this.fragment;
        if (weexContainerFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(IAKPopRender.RenderType.FRAGMENT);
        } else {
            weexContainerFragment = weexContainerFragment3;
        }
        fragmentTransactionBeginTransaction.add(i, weexContainerFragment).commitAllowingStateLoss();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_weex;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_weex";
    }

    @Override // com.taobao.android.weex_ability.page.WeexContainerFragment.OnDowngradeListener
    public void onDowngrade() {
        WeexTracker.INSTANCE.logDowngrade(this.weexUrl);
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onInitSuccess(@Nullable WeexInstance instance, boolean isCache) {
        WeexTracker.INSTANCE.logInitSuccess(this.weexUrl);
        if (instance != null) {
            weexInstanceRef = new WeakReference<>(instance);
        }
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onInitFailed(@Nullable WeexInstance instance, boolean isCache, @Nullable WeexErrorType type, @Nullable String errorMsg) {
        WeexTracker.INSTANCE.logInitFailed(this.weexUrl, type, errorMsg);
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onRenderSuccess(@Nullable WeexInstance instance, boolean isRefresh) {
        WeexTracker.INSTANCE.logRenderSuccess(this.weexUrl);
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onRenderFailed(@Nullable WeexInstance instance, boolean isRefresh, @Nullable WeexErrorType type, @Nullable String errorMsg) {
        WeexTracker.INSTANCE.logRenderFailed(this.weexUrl, type, errorMsg);
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onExecuteSuccess(@Nullable WeexInstance instance) {
        WeexTracker.INSTANCE.logExecuteSuccess(this.weexUrl);
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onExecuteFailed(@Nullable WeexInstance instance, @Nullable WeexErrorType type, @Nullable String errorMsg) {
        WeexTracker.INSTANCE.logExecuteFailed(this.weexUrl, type, errorMsg);
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onScriptException(@Nullable WeexInstance instance, @Nullable WeexErrorType type, @Nullable String errorMsg) {
        WeexTracker.INSTANCE.logScriptException(this.weexUrl, type, errorMsg);
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onEngineException(@Nullable WeexInstance instance, @Nullable WeexErrorType type, @Nullable String errorMsg) {
        WeexTracker.INSTANCE.logEngineException(this.weexUrl, type, errorMsg);
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onDestroyed(@Nullable WeexInstance instance) {
        WeexTracker.INSTANCE.logDestroyed(this.weexUrl);
        WeakReference<WeexInstance> weakReference = weexInstanceRef;
        if (weakReference != null) {
            weakReference.clear();
        }
        weexInstanceRef = null;
    }
}
