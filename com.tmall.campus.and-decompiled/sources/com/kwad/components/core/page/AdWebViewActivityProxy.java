package com.kwad.components.core.page;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.innerEc.p986a.InterfaceC13631a;
import com.kwad.components.core.p1033r.C13935a;
import com.kwad.components.core.p1033r.DialogFragmentC13936b;
import com.kwad.components.core.p974c.C13579f;
import com.kwad.components.core.p974c.InterfaceC13581h;
import com.kwad.components.core.page.p1022a.InterfaceC13847a;
import com.kwad.components.core.page.p1022a.InterfaceC13848b;
import com.kwad.components.core.page.widget.DialogC13885a;
import com.kwad.components.core.proxy.AbstractC13916f;
import com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.AdWebViewActivity;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.commercial.p1093f.C14488a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15250b;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15617e;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(AdWebViewActivity.class)
@Keep
public class AdWebViewActivityProxy extends AbstractC13916f {
    public static final String KEY_AD_RESULT_CACHE_IDX = "key_ad_result_cache_idx";
    public static final String KEY_AUTH_INNER_EC_CACHE_LISTENER_IDX = "key_auth_inner_ec_cache_listener_idx";
    private static final String KEY_H5_AUTH_URL = "key_h5_auth_url";
    public static final String KEY_IS_AUTO_SHOW = "key_is_auto_show";
    public static final String KEY_IS_HALF_PAGE = "key_is_half_page";
    public static final String KEY_LANDING_PAGE_TYPE = "key_landing_page_type";
    public static final String KEY_PAGE_TITLE = "key_page_title";
    public static final String KEY_PAGE_URL = "key_page_url";
    public static final String KEY_SHOW_PERMISSION = "key_show_permission";
    private static final String KEY_SHOW_TK_CONFIRM_DIALOG = "key_show_tk_confirm_dialog";
    public static final String KEY_TEMPLATE = "key_template_json";
    private static final String TAG = "AdWebViewActivityProxy";
    private AdResultData mAdResultData;
    private AdTemplate mAdTemplate;
    private InterfaceC13581h mAuthInnerEcCacheListener;
    private boolean mAutoShow;
    private DialogFragmentC13936b mDialogFragment;
    private boolean mDisableShowConfirmDialog;
    private View mFinalLandingView;
    private String mH5AuthUrl;
    private C13851c mH5LoginPageView;
    private boolean mHasShowShowConfirmDialog;
    private boolean mIsHalfPage;
    private Dialog mKsExitInterceptDialog;
    private Dialog mKsExitInterceptDialogV2;
    private int mLandingPageType;
    private C13853d mLandingPageView;
    private C13870f mMerchantLandingPageView;
    private String mPageTitle;
    private String mPageUrl;
    private ViewGroup mRootContainer;
    private boolean mShowPermission;
    private volatile boolean destroyed = false;
    private InterfaceC15250b mWebCardCloseListener = new InterfaceC15250b() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.4
        @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15250b
        /* JADX INFO: renamed from: b */
        public final void mo64152b(WebCloseStatus webCloseStatus) {
            AdWebViewActivityProxy.this.finish();
        }
    };
    private InterfaceC13848b mLandPageViewListener = new InterfaceC13848b() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.5
        @Override // com.kwad.components.core.page.p1022a.InterfaceC13848b
        /* JADX INFO: renamed from: tQ */
        public final void mo64153tQ() {
            AdWebViewActivityProxy.this.onBackPressed();
        }

        @Override // com.kwad.components.core.page.p1022a.InterfaceC13848b
        /* JADX INFO: renamed from: tR */
        public final void mo64154tR() {
            if (AdWebViewActivityProxy.this.mLandingPageView == null || !AdWebViewActivityProxy.this.mLandingPageView.getCanInterceptBackClick()) {
                if (!AdWebViewActivityProxy.this.mDisableShowConfirmDialog) {
                    if (AdWebViewActivityProxy.this.handleMiddlePageDialog()) {
                        return;
                    }
                    if (AdWebViewActivityProxy.this.mAdTemplate == null || !AdWebViewActivityProxy.this.mAdTemplate.mIsForceJumpLandingPage) {
                        if (AdWebViewActivityProxy.this.mAdTemplate == null || !C15132a.m68811aU(C15136e.m69168eO(AdWebViewActivityProxy.this.mAdTemplate)) || C13935a.m64598wm().m64605wn() != 1 || !C13935a.m64598wm().m64610ws() || C13935a.m64598wm().m64607wp()) {
                            if (AdWebViewActivityProxy.this.isFormAdExitInterceptEnable()) {
                                AdWebViewActivityProxy.this.showDialog();
                                return;
                            } else {
                                AdWebViewActivityProxy.this.finish();
                                return;
                            }
                        }
                        if (C13935a.m64598wm().m64606wo() || !C14969e.m68118JM()) {
                            AdWebViewActivityProxy.this.finish();
                            return;
                        }
                        AdWebViewActivityProxy adWebViewActivityProxy = AdWebViewActivityProxy.this;
                        adWebViewActivityProxy.mDialogFragment = adWebViewActivityProxy.getTkDialogFragment();
                        DialogFragmentC13936b.m64612a(AdWebViewActivityProxy.this.mDialogFragment, AdWebViewActivityProxy.this.getActivity(), AdWebViewActivityProxy.this.mBaseDialogListener);
                        return;
                    }
                    AdWebViewActivityProxy.this.finish();
                    return;
                }
                AdWebViewActivityProxy.this.finish();
                return;
            }
            AdWebViewActivityProxy.this.mLandingPageView.m64202uc();
        }
    };
    private InterfaceC14170c mBaseDialogListener = new InterfaceC14170c() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.6
        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
        /* JADX INFO: renamed from: H */
        public final void mo61135H(boolean z) {
        }

        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
        /* JADX INFO: renamed from: hv */
        public final void mo61137hv() {
        }

        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
        /* JADX INFO: renamed from: hm */
        public final void mo61105hm() {
            C13935a.m64598wm().m64603bb(true);
        }

        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
        /* JADX INFO: renamed from: hu */
        public final void mo61136hu() {
            C13935a.m64598wm().m64603bb(false);
        }
    };

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public int getLayoutId() {
        return 0;
    }

    @InvokeBy(invokerClass = C15534c.class, methodId = "initComponentProxyForInvoker")
    public static void register() {
        C15534c.putComponentProxy(AdWebViewActivity.class, AdWebViewActivityProxy.class);
    }

    public static void launch(Context context, C13832a c13832a) {
        C14994c.m68247d(TAG, "launch: pageUrl: " + c13832a.ado);
        boolean z = TextUtils.isEmpty(c13832a.ado) && TextUtils.isEmpty(c13832a.adu);
        if (context == null || z) {
            return;
        }
        try {
            C14488a.m66935k(c13832a.getAdTemplate(), c13832a.m64169tU(), c13832a.m64168tT());
            C15534c.putComponentProxy(AdWebViewActivity.class, AdWebViewActivityProxy.class);
            Intent intent = new Intent(context, (Class<?>) AdWebViewActivity.class);
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            intent.putExtra(KEY_PAGE_TITLE, c13832a.adn);
            intent.putExtra(KEY_LANDING_PAGE_TYPE, c13832a.ads);
            intent.putExtra(KEY_PAGE_URL, c13832a.ado);
            intent.putExtra(KEY_H5_AUTH_URL, c13832a.adu);
            intent.putExtra(KEY_IS_HALF_PAGE, c13832a.adv);
            intent.putExtra(KEY_IS_AUTO_SHOW, c13832a.adr);
            intent.putExtra(KEY_SHOW_PERMISSION, c13832a.adq);
            intent.putExtra(KEY_SHOW_TK_CONFIRM_DIALOG, c13832a.m64171tW());
            final InterfaceC13631a interfaceC13631aM64174tZ = c13832a.m64174tZ();
            if (interfaceC13631aM64174tZ != null) {
                intent.putExtra(KEY_AUTH_INNER_EC_CACHE_LISTENER_IDX, C13579f.m63023oU().m63024a(new InterfaceC13581h() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.1
                    @Override // com.kwad.components.core.p974c.InterfaceC13581h
                    /* JADX INFO: renamed from: l */
                    public final void mo63033l(int i, String str) {
                        interfaceC13631aM64174tZ.mo63428rn();
                    }

                    @Override // com.kwad.components.core.p974c.InterfaceC13581h
                    /* JADX INFO: renamed from: oW */
                    public final void mo63034oW() {
                        interfaceC13631aM64174tZ.mo63427oW();
                    }
                }));
            }
            AdResultData adResultDataM69144ez = c13832a.adp;
            if (adResultDataM69144ez == null) {
                adResultDataM69144ez = C15134c.m69144ez(c13832a.adTemplate);
            }
            intent.putExtra("key_ad_result_cache_idx", C13579f.m63023oU().m63027l(adResultDataM69144ez));
            context.startActivity(intent);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            C14488a.m66930a(c13832a.getAdTemplate(), c13832a.m64169tU(), c13832a.m64168tT(), C15599by.m71284y(th));
            if (C15472o.m70427Gs().m70445Fu()) {
                ServiceProvider.reportSdkCaughtException(th);
                return;
            }
            throw th;
        }
    }

    public static void launch(Context context, AdTemplate adTemplate) {
        launch(context, new C13832a.a().m64180aZ(C15133b.m69059dm(adTemplate)).m64178aY(adTemplate).m64184ua());
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onPreCreate(@Nullable Bundle bundle) {
        super.onPreCreate(bundle);
        try {
            getIntent().removeExtra("key_template");
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (isMerchantH5()) {
            C13868e.m64302b(getWindow());
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void onActivityCreate() {
        super.onActivityCreate();
        if (isMerchantH5()) {
            getActivity().setTheme(R.style.Theme.Light.NoTitleBar);
        }
        C14488a.m66936l(this.mAdTemplate, this.mLandingPageType, this.mPageUrl);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public boolean checkIntentData(@Nullable Intent intent) {
        AdResultData adResultDataM63025d = C13579f.m63023oU().m63025d(getIntent().getIntExtra("key_ad_result_cache_idx", 0), true);
        this.mAdResultData = adResultDataM63025d;
        if (adResultDataM63025d == null) {
            return false;
        }
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultDataM63025d);
        this.mAdTemplate = adTemplateM69145r;
        return adTemplateM69145r != null;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public int onSetActivityTheme() {
        if (isMerchantH5()) {
            return -1;
        }
        return super.onSetActivityTheme();
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initView() {
        int i;
        if (isMerchantH5()) {
            i = C14385R.layout.ksad_activity_merchant;
        } else {
            i = C14385R.layout.ksad_activity_landpage;
        }
        setContentView(i);
        initContentView();
        if (isMerchantH5() && this.mRootView != null && isNeedAndroid15Adapt(this.mContext)) {
            this.mRootView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.2
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (C15617e.m71335r(AdWebViewActivityProxy.this.getActivity())) {
                        AdWebViewActivityProxy.this.mRootView.setPadding(0, 0, 0, C15617e.m71334q(AdWebViewActivityProxy.this.getActivity()));
                    }
                }
            });
        }
    }

    private boolean isNeedAndroid15Adapt(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 35) {
                if (context.getApplicationInfo().targetSdkVersion >= 35) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initData() {
        this.destroyed = false;
        this.mPageTitle = getIntent().getStringExtra(KEY_PAGE_TITLE);
        this.mLandingPageType = getIntent().getIntExtra(KEY_LANDING_PAGE_TYPE, 0);
        this.mPageUrl = getIntent().getStringExtra(KEY_PAGE_URL);
        this.mAutoShow = getIntent().getBooleanExtra(KEY_IS_AUTO_SHOW, false);
        this.mShowPermission = getIntent().getBooleanExtra(KEY_SHOW_PERMISSION, false);
        this.mDisableShowConfirmDialog = getIntent().getBooleanExtra(KEY_SHOW_TK_CONFIRM_DIALOG, false);
        this.mH5AuthUrl = getIntent().getStringExtra(KEY_H5_AUTH_URL);
        this.mIsHalfPage = getIntent().getBooleanExtra(KEY_IS_HALF_PAGE, false);
        this.mAuthInnerEcCacheListener = C13579f.m63023oU().m63026e(getIntent().getIntExtra(KEY_AUTH_INNER_EC_CACHE_LISTENER_IDX, 0), true);
    }

    private boolean isMerchantH5() {
        int landingPageTypeFromIntent = getLandingPageTypeFromIntent();
        C14994c.m68247d(TAG, "isMerchantH5: " + landingPageTypeFromIntent);
        return landingPageTypeFromIntent == 2;
    }

    private int getLandingPageTypeFromIntent() {
        return getIntent().getIntExtra(KEY_LANDING_PAGE_TYPE, 0);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public boolean needAdaptionScreen() {
        return isMerchantH5();
    }

    private void initContentView() {
        C14994c.m68247d(TAG, "initContentView call mLandingPageType: " + this.mLandingPageType);
        this.mRootContainer = (ViewGroup) findViewById(C14385R.id.ksad_land_page_root);
        int i = this.mLandingPageType;
        boolean z = i == 2 || i == 3;
        C13832a c13832aM64184ua = new C13832a.a().m64179aY(this.mPageTitle).m64180aZ(this.mPageUrl).m64181ba(this.mH5AuthUrl).m64178aY(this.mAdTemplate).m64175aQ(this.mShowPermission).m64176aR(this.mAutoShow).m64182bv(this.mLandingPageType).m64177aS(this.mDisableShowConfirmDialog).m64184ua();
        if (z) {
            C13870f c13870f = new C13870f(this.mContext);
            c13870f.m64314c(this.mContext, c13832aM64184ua);
            c13870f.m64313b(getActivity());
            this.mFinalLandingView = c13870f;
            this.mMerchantLandingPageView = c13870f;
        } else {
            C13853d c13853dM64200b = C13853d.m64200b(this.mContext, c13832aM64184ua);
            this.mLandingPageView = c13853dM64200b;
            c13853dM64200b.setLandPageViewListener(this.mLandPageViewListener);
            this.mLandingPageView.setWebCardCloseListener(this.mWebCardCloseListener);
            this.mFinalLandingView = this.mLandingPageView;
        }
        if (this.mLandingPageType == 3) {
            C13851c c13851cM64198a = C13851c.m64198a(this.mContext, c13832aM64184ua);
            this.mH5LoginPageView = c13851cM64198a;
            c13851cM64198a.setH5AuthListener(new InterfaceC13847a() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.3
                @Override // com.kwad.components.core.page.p1022a.InterfaceC13847a
                /* JADX INFO: renamed from: tN */
                public final void mo64149tN() {
                    C14994c.m68247d(AdWebViewActivityProxy.TAG, "mH5LoginPageView onGetCodeSuccess");
                    if (AdWebViewActivityProxy.this.mAuthInnerEcCacheListener != null) {
                        InterfaceC13581h unused = AdWebViewActivityProxy.this.mAuthInnerEcCacheListener;
                    }
                }

                @Override // com.kwad.components.core.page.p1022a.InterfaceC13847a
                /* JADX INFO: renamed from: tO */
                public final void mo64150tO() {
                    C14994c.m68247d(AdWebViewActivityProxy.TAG, "mH5LoginPageView onGetUserInfoSuccess");
                    AdWebViewActivityProxy.this.mAdTemplate.isDoAuth = true;
                    if (AdWebViewActivityProxy.this.mAuthInnerEcCacheListener != null) {
                        InterfaceC13581h unused = AdWebViewActivityProxy.this.mAuthInnerEcCacheListener;
                    }
                    if (!TextUtils.isEmpty(AdWebViewActivityProxy.this.mPageUrl)) {
                        AdWebViewActivityProxy.this.mH5LoginPageView.setVisibility(8);
                        AdWebViewActivityProxy.this.mRootContainer.removeView(AdWebViewActivityProxy.this.mH5LoginPageView);
                        C14994c.m68247d(AdWebViewActivityProxy.TAG, "after loading auth load landingView :" + AdWebViewActivityProxy.this.mFinalLandingView);
                        AdWebViewActivityProxy adWebViewActivityProxy = AdWebViewActivityProxy.this;
                        adWebViewActivityProxy.addLandingPageView(adWebViewActivityProxy.mFinalLandingView);
                        return;
                    }
                    AdWebViewActivityProxy.this.finish();
                }

                @Override // com.kwad.components.core.page.p1022a.InterfaceC13847a
                /* JADX INFO: renamed from: aP */
                public final void mo64148aP(boolean z2) {
                    C14994c.m68247d(AdWebViewActivityProxy.TAG, "mH5LoginPageView onGetUserInfoFail");
                    if (AdWebViewActivityProxy.this.mAuthInnerEcCacheListener != null) {
                        AdWebViewActivityProxy.this.mAuthInnerEcCacheListener.mo63033l(z2 ? 2001 : 2000, "h5 get code error");
                    }
                }

                @Override // com.kwad.components.core.page.p1022a.InterfaceC13847a
                /* JADX INFO: renamed from: tP */
                public final void mo64151tP() {
                    C14994c.m68247d(AdWebViewActivityProxy.TAG, "mH5LoginPageView onGetUserInfoCancel");
                    if (AdWebViewActivityProxy.this.mAuthInnerEcCacheListener != null) {
                        AdWebViewActivityProxy.this.mAuthInnerEcCacheListener.mo63034oW();
                    }
                }
            });
            this.mRootContainer.addView(this.mH5LoginPageView);
            return;
        }
        C14994c.m68247d(TAG, "direct add landingView :" + this.mFinalLandingView);
        addLandingPageView(this.mFinalLandingView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLandingPageView(View view) {
        ViewGroup viewGroup = this.mRootContainer;
        if (viewGroup == null || view == null) {
            return;
        }
        viewGroup.addView(view);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        super.onPause();
        overridePendingTransition(0, 0);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        try {
            this.destroyed = true;
            DialogFragmentC13936b dialogFragmentC13936b = this.mDialogFragment;
            if (dialogFragmentC13936b != null) {
                dialogFragmentC13936b.dismiss();
                this.mDialogFragment = null;
            }
            Dialog dialog = this.mKsExitInterceptDialog;
            if (dialog != null && dialog.isShowing()) {
                this.mKsExitInterceptDialog.dismiss();
            }
            Dialog dialog2 = this.mKsExitInterceptDialogV2;
            if (dialog2 != null && dialog2.isShowing()) {
                this.mKsExitInterceptDialogV2.dismiss();
            }
            super.onDestroy();
            AdTemplate adTemplate = this.mAdTemplate;
            if (adTemplate != null) {
                adTemplate.interactLandingPageShowing = false;
                adTemplate.mIsForceJumpLandingPage = false;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onBackPressed() {
        C13851c c13851c = this.mH5LoginPageView;
        if (c13851c != null && c13851c.getVisibility() == 0) {
            finish();
            return;
        }
        int i = this.mLandingPageType;
        if (i == 2 || i == 3) {
            finish();
            return;
        }
        C13853d c13853d = this.mLandingPageView;
        if (c13853d != null && c13853d.getCanInterceptBackClick()) {
            this.mLandingPageView.m64202uc();
            return;
        }
        if (this.mDisableShowConfirmDialog) {
            finish();
            return;
        }
        if (handleMiddlePageDialog()) {
            return;
        }
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null || adTemplate.mIsForceJumpLandingPage) {
            super.onBackPressed();
            return;
        }
        if (C15132a.m68811aU(C15136e.m69168eO(adTemplate)) && C13935a.m64598wm().m64605wn() == 1 && C13935a.m64598wm().m64610ws() && !C13935a.m64598wm().m64607wp()) {
            if (C13935a.m64598wm().m64606wo() || !C14969e.m68118JM()) {
                super.onBackPressed();
                return;
            }
            DialogFragmentC13936b tkDialogFragment = getTkDialogFragment();
            this.mDialogFragment = tkDialogFragment;
            DialogFragmentC13936b.m64612a(tkDialogFragment, getActivity(), this.mBaseDialogListener);
            return;
        }
        if (isFormAdExitInterceptEnable()) {
            try {
                if (this.mKsExitInterceptDialogV2 == null) {
                    this.mKsExitInterceptDialogV2 = new DialogC13885a(getActivity(), new DialogC13885a.a() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.7
                        @Override // com.kwad.components.core.page.widget.DialogC13885a.a
                        /* JADX INFO: renamed from: a */
                        public final void mo60444a(DialogInterface dialogInterface) {
                            C14552c.m67200t(AdWebViewActivityProxy.this.mAdTemplate, 104);
                            dialogInterface.dismiss();
                        }

                        @Override // com.kwad.components.core.page.widget.DialogC13885a.a
                        /* JADX INFO: renamed from: b */
                        public final void mo60445b(DialogInterface dialogInterface) {
                            if (!AdWebViewActivityProxy.this.destroyed) {
                                try {
                                    AdWebViewActivityProxy.super.onBackPressed();
                                } catch (Throwable th) {
                                    C14994c.printStackTrace(th);
                                }
                            }
                            C14552c.m67200t(AdWebViewActivityProxy.this.mAdTemplate, 105);
                        }

                        @Override // com.kwad.components.core.page.widget.DialogC13885a.a
                        /* JADX INFO: renamed from: c */
                        public final void mo60446c(DialogInterface dialogInterface) {
                            C14552c.m67200t(AdWebViewActivityProxy.this.mAdTemplate, 106);
                            dialogInterface.dismiss();
                        }
                    });
                }
                C14552c.m67139b(this.mAdTemplate, 103, (JSONObject) null);
                this.mKsExitInterceptDialogV2.show();
                return;
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleMiddlePageDialog() {
        boolean z = false;
        if (this.mAdTemplate == null || !C14969e.m68118JM()) {
            return false;
        }
        if (!C15592br.isNullString(C15132a.m68911cM(this.mAdTemplate)) && C15132a.m68910cL(this.mAdTemplate)) {
            z = true;
            if (this.mHasShowShowConfirmDialog) {
                try {
                    super.onBackPressed();
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            } else {
                DialogFragmentC13936b tkDialogFragment = getTkDialogFragment();
                this.mDialogFragment = tkDialogFragment;
                DialogFragmentC13936b.m64612a(tkDialogFragment, getActivity(), this.mBaseDialogListener);
                this.mHasShowShowConfirmDialog = true;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFormAdExitInterceptEnable() {
        AdTemplate adTemplate;
        if (this.mShowPermission || (adTemplate = this.mAdTemplate) == null || C15136e.m69156S(adTemplate)) {
            return false;
        }
        if (C14969e.m68126JU() && this.mAdTemplate.mIsFromContent) {
            return true;
        }
        return C14969e.m68127JV() && !this.mAdTemplate.mIsFromContent;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public String getPageName() {
        return TAG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDialog() {
        if (this.mKsExitInterceptDialog == null) {
            this.mKsExitInterceptDialog = buildDialog();
        }
        C14552c.m67139b(this.mAdTemplate, 103, (JSONObject) null);
        this.mKsExitInterceptDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DialogFragmentC13936b getTkDialogFragment() {
        DialogFragmentC14162e.b bVar = new DialogFragmentC14162e.b();
        bVar.m65223a(this.mAdResultData);
        bVar.m65224bP(C15133b.m69122es(this.mAdTemplate));
        bVar.m65225bo(false);
        bVar.m65226bp(true);
        return DialogFragmentC13936b.m64613a(bVar);
    }

    private DialogC13885a buildDialog() {
        return new DialogC13885a(getActivity(), new DialogC13885a.a() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.8
            @Override // com.kwad.components.core.page.widget.DialogC13885a.a
            /* JADX INFO: renamed from: a */
            public final void mo60444a(DialogInterface dialogInterface) {
                C14552c.m67200t(AdWebViewActivityProxy.this.mAdTemplate, 104);
                dialogInterface.dismiss();
            }

            @Override // com.kwad.components.core.page.widget.DialogC13885a.a
            /* JADX INFO: renamed from: b */
            public final void mo60445b(DialogInterface dialogInterface) {
                try {
                    AdWebViewActivityProxy.super.onBackPressed();
                } catch (Throwable unused) {
                }
                C14552c.m67200t(AdWebViewActivityProxy.this.mAdTemplate, 105);
            }

            @Override // com.kwad.components.core.page.widget.DialogC13885a.a
            /* JADX INFO: renamed from: c */
            public final void mo60446c(DialogInterface dialogInterface) {
                C14552c.m67200t(AdWebViewActivityProxy.this.mAdTemplate, 106);
                dialogInterface.dismiss();
            }
        });
    }

    /* JADX INFO: renamed from: com.kwad.components.core.page.AdWebViewActivityProxy$a */
    public static class C13832a {
        private AdTemplate adTemplate;
        private String adn;
        private String ado;
        private AdResultData adp;
        private boolean adq;
        private boolean adr;
        private int ads;
        private boolean adt;
        private String adu;
        private boolean adv;
        private InterfaceC13631a adw;

        public /* synthetic */ C13832a(String str, String str2, AdResultData adResultData, boolean z, boolean z2, boolean z3, int i, byte b) {
            this(str, str2, adResultData, z, z2, z3, i);
        }

        public /* synthetic */ C13832a(String str, String str2, AdTemplate adTemplate, boolean z, boolean z2, boolean z3, int i, byte b) {
            this(str, str2, adTemplate, z, z2, z3, i);
        }

        private C13832a(String str, String str2, AdTemplate adTemplate, boolean z, boolean z2, boolean z3, int i) {
            this(str, str2, z, z2, z3, i);
            this.adTemplate = adTemplate;
        }

        private C13832a(String str, String str2, AdResultData adResultData, boolean z, boolean z2, boolean z3, int i) {
            this(str, str2, z, z2, z3, i);
            this.adp = adResultData;
            this.adTemplate = C15134c.m69145r(adResultData);
        }

        private C13832a(String str, String str2, boolean z, boolean z2, boolean z3, int i) {
            this.adn = str;
            this.ado = str2;
            this.adq = z;
            this.adr = z2;
            this.adt = z3;
            this.ads = i;
        }

        /* JADX INFO: renamed from: tS */
        public final String m64167tS() {
            return this.adn;
        }

        /* JADX INFO: renamed from: tT */
        public final String m64168tT() {
            return this.ado;
        }

        public final AdTemplate getAdTemplate() {
            return this.adTemplate;
        }

        /* JADX INFO: renamed from: tU */
        public final int m64169tU() {
            return this.ads;
        }

        /* JADX INFO: renamed from: tV */
        public final boolean m64170tV() {
            return this.adq;
        }

        /* JADX INFO: renamed from: tW */
        public final boolean m64171tW() {
            return this.adt;
        }

        /* JADX INFO: renamed from: tX */
        public final boolean m64172tX() {
            return this.adr;
        }

        /* JADX INFO: renamed from: tY */
        public final String m64173tY() {
            return this.adu;
        }

        /* JADX INFO: renamed from: tZ */
        public final InterfaceC13631a m64174tZ() {
            return this.adw;
        }

        /* JADX INFO: renamed from: a */
        public final void m64166a(InterfaceC13631a interfaceC13631a) {
            this.adw = interfaceC13631a;
        }

        /* JADX INFO: renamed from: com.kwad.components.core.page.AdWebViewActivityProxy$a$a */
        public static class a {
            private AdTemplate adTemplate;
            private String adn;
            private String ado;
            private AdResultData adp;
            private boolean adr;
            private int ads = 0;
            private boolean adt;
            private String adu;
            private boolean adv;
            private InterfaceC13631a adw;
            private boolean adx;

            /* JADX INFO: renamed from: aQ */
            public final a m64175aQ(boolean z) {
                this.adx = z;
                return this;
            }

            /* JADX INFO: renamed from: bv */
            public final a m64182bv(int i) {
                this.ads = i;
                return this;
            }

            /* JADX INFO: renamed from: aY */
            public final a m64179aY(String str) {
                this.adn = str;
                return this;
            }

            /* JADX INFO: renamed from: aZ */
            public final a m64180aZ(String str) {
                this.ado = str;
                return this;
            }

            /* JADX INFO: renamed from: q */
            public final a m64183q(AdResultData adResultData) {
                this.adp = adResultData;
                return this;
            }

            /* JADX INFO: renamed from: aY */
            public final a m64178aY(AdTemplate adTemplate) {
                this.adTemplate = adTemplate;
                return this;
            }

            /* JADX INFO: renamed from: aR */
            public final a m64176aR(boolean z) {
                this.adr = z;
                return this;
            }

            /* JADX INFO: renamed from: aS */
            public final a m64177aS(boolean z) {
                this.adt = z;
                return this;
            }

            /* JADX INFO: renamed from: ba */
            public final a m64181ba(String str) {
                this.adu = str;
                return this;
            }

            /* JADX INFO: renamed from: ua */
            public final C13832a m64184ua() {
                C13832a c13832a;
                AdResultData adResultData = this.adp;
                if (adResultData != null) {
                    c13832a = new C13832a(this.adn, this.ado, adResultData, this.adx, this.adr, this.adt, this.ads, (byte) 0);
                } else {
                    c13832a = new C13832a(this.adn, this.ado, this.adTemplate, this.adx, this.adr, this.adt, this.ads, (byte) 0);
                }
                c13832a.adu = this.adu;
                c13832a.adv = this.adv;
                InterfaceC13631a interfaceC13631a = this.adw;
                if (interfaceC13631a != null) {
                    c13832a.m64166a(interfaceC13631a);
                }
                return c13832a;
            }
        }
    }
}
