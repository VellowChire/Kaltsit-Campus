package com.taobao.android.abilitykit.ability.pop.render;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.utils.LoggingUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTTracker;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.model.AKNativeParams;
import com.taobao.android.abilitykit.ability.pop.render.AKFragmentPopRender;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.abilitykit.utils.AbilityUtils;
import com.taobao.android.megautils.DataAssemblyUtils;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AKFragmentPopRender.kt */
/* JADX INFO: loaded from: classes6.dex */
public class AKFragmentPopRender<P extends AKNativeParams, CONTEXT extends AKUIAbilityRuntimeContext> extends BaseRender<P, CONTEXT> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String UT_PAGE_FLAG_KEY = "__fragment_as_ut_page__";
    private final Fragment fragment;

    @Nullable
    private ViewGroup mContentView;

    @Nullable
    private FragmentActivity mFragmentActivity;
    private FragmentManager.FragmentLifecycleCallbacks mFragmentLifeCycleCb;
    private Fragment mShowingFragment;

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public boolean canContentViewScrollVertically(@NotNull View contentView, int i) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        return false;
    }

    public AKFragmentPopRender(@Nullable Fragment fragment) {
        this.fragment = fragment;
    }

    @Nullable
    public final FragmentActivity getMFragmentActivity() {
        return this.mFragmentActivity;
    }

    public final void setMFragmentActivity(@Nullable FragmentActivity fragmentActivity) {
        this.mFragmentActivity = fragmentActivity;
    }

    @Nullable
    public final ViewGroup getMContentView() {
        return this.mContentView;
    }

    public final void setMContentView(@Nullable ViewGroup viewGroup) {
        this.mContentView = viewGroup;
    }

    /* JADX INFO: compiled from: AKFragmentPopRender.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.BaseRender, com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    @Nullable
    public String renderType(@Nullable String str) {
        return IAKPopRender.RenderType.FRAGMENT;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.BaseRender
    public void onCreateView(@NotNull CONTEXT abilityRuntimeContext, @NotNull P params, @Nullable View view, @NotNull IAKPopRenderCallback callback) {
        Intrinsics.checkNotNullParameter(abilityRuntimeContext, "abilityRuntimeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.onCreateView((AKUIAbilityRuntimeContext) abilityRuntimeContext, params, view, callback);
        Context context = abilityRuntimeContext.getContext();
        if (context instanceof FragmentActivity) {
            MegaUtils.runOnMain(new RunnableC196141(callback, context, View.generateViewId(), params), -1L);
        } else {
            release();
            callback.onRenderFailed(new AKAbilityError(AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR, "Not FragmentActivity"), context != null ? new PopErrorView(context, this.mParams) : null);
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.abilitykit.ability.pop.render.AKFragmentPopRender$onCreateView$1 */
    /* JADX INFO: compiled from: AKFragmentPopRender.kt */
    public static final class RunnableC196141 implements Runnable {
        final /* synthetic */ IAKPopRenderCallback $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ AKNativeParams $params;
        final /* synthetic */ int $wrapperId;

        public RunnableC196141(IAKPopRenderCallback iAKPopRenderCallback, Context context, int i, AKNativeParams aKNativeParams) {
            this.$callback = iAKPopRenderCallback;
            this.$context = context;
            this.$wrapperId = i;
            this.$params = aKNativeParams;
        }

        @Override // java.lang.Runnable
        public final void run() {
            IAKPopRenderCallback iAKPopRenderCallback = this.$callback;
            FrameLayout frameLayout = new FrameLayout(this.$context);
            frameLayout.setId(this.$wrapperId);
            AKFragmentPopRender.this.setMContentView(frameLayout);
            Unit unit = Unit.INSTANCE;
            iAKPopRenderCallback.onRenderSuccess(frameLayout);
            if (((FragmentActivity) this.$context).findViewById(this.$wrapperId) == null) {
                return;
            }
            try {
                final Fragment fragment = AKFragmentPopRender.this.fragment;
                if (fragment == null) {
                    Object objNewInstance = Class.forName(this.$params.getFragmentClass()).newInstance();
                    if (objNewInstance == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.support.v4.app.Fragment");
                    }
                    fragment = (Fragment) objNewInstance;
                }
                Bundle bundleAddJson2Bundle = DataAssemblyUtils.addJson2Bundle(fragment.getArguments(), this.$params.content);
                String str = this.$params.url;
                if (str != null && !StringsKt__StringsJVMKt.isBlank(str)) {
                    bundleAddJson2Bundle.putString("url", this.$params.url);
                }
                bundleAddJson2Bundle.putBoolean(AKFragmentPopRender.UT_PAGE_FLAG_KEY, true);
                fragment.setArguments(bundleAddJson2Bundle);
                AKFragmentPopRender.this.mShowingFragment = fragment;
                AKFragmentPopRender.this.setMFragmentActivity((FragmentActivity) this.$context);
                FragmentManager supportFragmentManager = ((FragmentActivity) this.$context).getSupportFragmentManager();
                if (!this.$params.popConfig.isSkipPage()) {
                    new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.taobao.android.abilitykit.ability.pop.render.AKFragmentPopRender$onCreateView$1$$special$$inlined$also$lambda$1
                        private String lastSpmCnt;
                        private String lastSpmUrl;

                        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                        public void onFragmentAttached(@Nullable FragmentManager fragmentManager, @Nullable Fragment fragment2, @Nullable Context context) throws IllegalAccessException, InstantiationException {
                            if (Intrinsics.areEqual(fragment2, fragment)) {
                                UTAnalytics uTAnalytics = UTAnalytics.getInstance();
                                Intrinsics.checkNotNullExpressionValue(uTAnalytics, "UTAnalytics.getInstance()");
                                UTTracker defaultTracker = uTAnalytics.getDefaultTracker();
                                AKFragmentPopRender aKFragmentPopRender = AKFragmentPopRender.this;
                                if (!(context instanceof FragmentActivity)) {
                                    context = null;
                                }
                                Object objFindCurrentPageObject = aKFragmentPopRender.findCurrentPageObject((FragmentActivity) context);
                                Map<String, String> pageProperties = defaultTracker.getPageProperties(objFindCurrentPageObject);
                                this.lastSpmCnt = pageProperties != null ? pageProperties.get("spm-cnt") : null;
                                Map<String, String> pageProperties2 = defaultTracker.getPageProperties(objFindCurrentPageObject);
                                this.lastSpmUrl = pageProperties2 != null ? pageProperties2.get("spm-url") : null;
                                defaultTracker.pageDisAppear(objFindCurrentPageObject);
                            }
                        }

                        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                        public void onFragmentResumed(@Nullable FragmentManager fragmentManager, @Nullable Fragment fragment2) throws IllegalAccessException, InstantiationException {
                            Uri uri;
                            String tag;
                            String queryParameter;
                            String queryParameter2;
                            if (Intrinsics.areEqual(fragment2, fragment)) {
                                try {
                                    uri = Uri.parse(this.this$0.$params.url);
                                } catch (Throwable unused) {
                                    uri = null;
                                }
                                UTAnalytics uTAnalytics = UTAnalytics.getInstance();
                                Intrinsics.checkNotNullExpressionValue(uTAnalytics, "UTAnalytics.getInstance()");
                                UTTracker defaultTracker = uTAnalytics.getDefaultTracker();
                                Fragment fragment3 = fragment;
                                if (uri == null || (tag = uri.getQueryParameter("pageName")) == null) {
                                    tag = fragment.getTag();
                                }
                                defaultTracker.pageAppearDonotSkip(fragment3, tag);
                                Fragment fragment4 = fragment;
                                Pair[] pairArr = new Pair[3];
                                pairArr[0] = TuplesKt.m86450to("spm-cnt", uri != null ? uri.getQueryParameter("spm-cnt") : null);
                                if (uri == null || (queryParameter = uri.getQueryParameter("spm-url")) == null) {
                                    queryParameter = this.lastSpmCnt;
                                }
                                pairArr[1] = TuplesKt.m86450to("spm-url", queryParameter);
                                if (uri == null || (queryParameter2 = uri.getQueryParameter("spm-pre")) == null) {
                                    queryParameter2 = this.lastSpmUrl;
                                }
                                pairArr[2] = TuplesKt.m86450to("spm-pre", queryParameter2);
                                defaultTracker.updatePageProperties(fragment4, MapsKt__MapsKt.mapOf(pairArr));
                            }
                        }

                        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                        public void onFragmentPaused(@Nullable FragmentManager fragmentManager, @Nullable Fragment fragment2) {
                            if (Intrinsics.areEqual(fragment2, fragment)) {
                                UTAnalytics uTAnalytics = UTAnalytics.getInstance();
                                Intrinsics.checkNotNullExpressionValue(uTAnalytics, "UTAnalytics.getInstance()");
                                uTAnalytics.getDefaultTracker().pageDisAppear(fragment);
                            }
                        }

                        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                        public void onFragmentDetached(@Nullable FragmentManager fragmentManager, @Nullable Fragment fragment2) throws IllegalAccessException, InstantiationException {
                            if (Intrinsics.areEqual(fragment2, fragment)) {
                                UTAnalytics uTAnalytics = UTAnalytics.getInstance();
                                Intrinsics.checkNotNullExpressionValue(uTAnalytics, "UTAnalytics.getInstance()");
                                UTTracker defaultTracker = uTAnalytics.getDefaultTracker();
                                AKFragmentPopRender.RunnableC196141 runnableC196141 = this.this$0;
                                AKFragmentPopRender aKFragmentPopRender = AKFragmentPopRender.this;
                                Context context = runnableC196141.$context;
                                if (!(context instanceof FragmentActivity)) {
                                    context = null;
                                }
                                defaultTracker.pageAppear(aKFragmentPopRender.findCurrentPageObject((FragmentActivity) context));
                            }
                        }
                    };
                }
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                int i = this.$wrapperId;
                String droidFragmentTag = this.$params.getDroidFragmentTag();
                if (droidFragmentTag == null) {
                    droidFragmentTag = "StdPopFragment-" + this.$params.bizId;
                }
                fragmentTransactionBeginTransaction.replace(i, fragment, droidFragmentTag).commitNowAllowingStateLoss();
            } catch (Throwable th) {
                AKFragmentPopRender.this.release();
                this.$callback.onRenderFailed(new AKAbilityError(10000, "FragmentPop exp:" + AbilityUtils.getStackTrace(th)), new PopErrorView(this.$context, AKFragmentPopRender.this.mParams));
            }
        }
    }

    private final boolean isPageObjectFragment(Fragment fragment) {
        Bundle arguments = fragment.getArguments();
        return arguments != null && arguments.getBoolean(UT_PAGE_FLAG_KEY, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object findCurrentPageObject(FragmentActivity fragmentActivity) {
        FragmentManager supportFragmentManager;
        if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            return null;
        }
        List<Fragment> fragments = supportFragmentManager.getFragments();
        if (fragments.isEmpty()) {
            return fragmentActivity;
        }
        Intrinsics.checkNotNullExpressionValue(fragments, "fragments");
        for (Fragment it : fragments) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            if (isPageObjectFragment(it)) {
                return it;
            }
        }
        return fragmentActivity;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onSizeChanged(int i, int i2) {
        ViewGroup viewGroup = this.mContentView;
        if (viewGroup != null) {
            viewGroup.requestLayout();
        }
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onViewDetached(@Nullable View view) {
        release();
    }

    public final void release() {
        FragmentActivity fragmentActivity = this.mFragmentActivity;
        if (fragmentActivity != null) {
            Fragment fragment = this.mShowingFragment;
            if (fragment != null) {
                try {
                    fragmentActivity.getSupportFragmentManager().beginTransaction().remove(fragment).commitNowAllowingStateLoss();
                    this.mShowingFragment = null;
                } catch (Throwable th) {
                    LoggingUtils.INSTANCE.logE(AKConst.STD_POP_TAG, "onFragmentRelease exp:" + AbilityUtils.getStackTrace(th));
                    AppMonitor.Alarm.commitFail("AbilityKit", "ExecuteException", "fragmentPopReleaseError", AbilityUtils.getStackTrace(th));
                }
            }
            this.mFragmentActivity = null;
            this.mContentView = null;
        }
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.BaseRender, com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onViewAttached(@Nullable View view) {
        super.onViewAttached(view);
        if (!(view instanceof ViewGroup)) {
            view = null;
        }
        this.mContentView = (ViewGroup) view;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.BaseRender, com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onLifecycleCallback(@NotNull String type, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(type, "type");
        super.onLifecycleCallback(type, jSONObject);
        FragmentActivity fragmentActivity = this.mFragmentActivity;
        if (fragmentActivity != null) {
            Intent intent = new Intent(type);
            intent.replaceExtras(DataAssemblyUtils.addJson2Bundle(intent.getExtras(), jSONObject));
            LocalBroadcastManager.getInstance(fragmentActivity.getApplicationContext()).sendBroadcast(intent);
        }
    }
}
