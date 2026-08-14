package com.kwad.components.p890ad.reward.page;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13965h;
import com.kwad.components.core.p974c.C13579f;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.proxy.AbstractC13916f;
import com.kwad.components.core.proxy.PageCreateStage;
import com.kwad.components.core.request.C13943f;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.reward.DialogFragmentC13294h;
import com.kwad.components.p890ad.reward.model.RewardCallBackRespInfo;
import com.kwad.components.p890ad.reward.monitor.C13349c;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.components.p890ad.reward.widget.HandSlideView;
import com.kwad.components.p890ad.reward.widget.RewardPreviewTopBarView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.AdWebViewActivity;
import com.kwad.sdk.commercial.convert.C14477c;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15598bx;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(AdWebViewActivity.class)
@Keep
public class AdRewardPreviewActivityProxy extends AbstractC13916f implements HandSlideView.InterfaceC13463a {
    private static final String KEY_URL = "key_langingpage_url";
    private static final String TAG = "AdRewardPreviewActivityProxy";
    public static KsRewardVideoAd.RewardAdInteractionListener mInteractionListener;
    private AdTemplate mAdTemplate;
    private KsAdWebView mAdWebView;
    public DialogFragmentC13294h mCloseDialog;
    private int mCount;
    private C13965h mCountdownHelper;
    private long mCurrentDuration;
    private View mHandSlideContainer;

    @Nullable
    private HandSlideView mHandSlideView;
    private long mLastDown;
    protected KsLogoView mLogoView;
    private int mSkipCount;
    private long mStartPlayTime;
    private C15598bx mTimerHelper;
    private RewardPreviewTopBarView mTopBarView;
    private String mUrl;
    private AdBaseFrameLayout mWebContainer;
    private boolean mHadAdClicked = false;
    private boolean mCheckExposureResult = true;
    private long mPageEnterTime = 0;
    private boolean mReportedPageShow = false;

    public static void launch(Activity activity, AdResultData adResultData, AdTemplate adTemplate, String str, KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        C13350d.m61367i(true, adTemplate);
        mInteractionListener = rewardAdInteractionListener;
        C15534c.putComponentProxy(AdWebViewActivity.class, AdRewardPreviewActivityProxy.class);
        Intent intent = new Intent(activity, (Class<?>) AdWebViewActivity.class);
        intent.putExtra(KEY_URL, str);
        intent.putExtra("key_ad_result_cache_idx", C13579f.m63023oU().m63027l(adResultData));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            ServiceProvider.reportSdkCaughtException(e);
            C13350d.m61348a(true, adTemplate, PageCreateStage.ERROR_START_ACTIVITY.getStage(), e.getMessage());
        }
        C13350d.m61360c(true, adTemplate, PageCreateStage.END_LAUNCH.getStage());
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(@Nullable Bundle bundle) {
        try {
            super.onCreate(bundle);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.mPageEnterTime = jElapsedRealtime;
            C13350d.m61343a(true, this.mAdTemplate, jElapsedRealtime);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void onCreateCaughtException(Throwable th) {
        super.onCreateCaughtException(th);
        C13349c.m61329b(true, this.mAdTemplate);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.components.core.proxy.p1031a.InterfaceC13911c
    public void onCreateStageChange(PageCreateStage pageCreateStage) {
        super.onCreateStageChange(pageCreateStage);
        reportSubPageCreate(pageCreateStage.getStage());
    }

    private void reportSubPageCreate(String str) {
        C13350d.m61360c(true, this.mAdTemplate, str);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    @SuppressLint({"SetTextI18n"})
    public void initView() {
        KsAdWebView ksAdWebView = (KsAdWebView) findViewById(C14385R.id.ksad_video_webview);
        this.mAdWebView = ksAdWebView;
        this.mAdWebView.setClientConfig(ksAdWebView.getClientConfig().m69495fo(this.mAdTemplate).m69488bR(true).m69492bV(true).m69486bP(true).m69485b(getWebErrorListener()));
        this.mAdWebView.onActivityCreate();
        this.mWebContainer = (AdBaseFrameLayout) findViewById(C14385R.id.ksad_preview_webview_container);
        KsLogoView ksLogoView = (KsLogoView) findViewById(C14385R.id.ksad_reward_preview_logo);
        this.mLogoView = ksLogoView;
        ksLogoView.m65454bl(this.mAdTemplate);
        this.mHandSlideContainer = findViewById(C14385R.id.ksad_reward_preview_hand_slide_container);
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        if (this.mUrl != null) {
            C13609d c13609d = new C13609d(this.mAdTemplate);
            if (C15132a.m68802aL(adInfoM69168eO) && C14969e.m68114JI() && C15562aq.isWifiConnected(getActivity())) {
                c13609d.m63323v(new C13606a.a(getActivity()).m63221as(false).m63222at(false).m63206aJ(this.mAdTemplate).m63224av(false));
            }
        }
        this.mAdWebView.loadUrl(!TextUtils.isEmpty(this.mUrl) ? this.mUrl : C15132a.m68815aY(C15136e.m69168eO(this.mAdTemplate)));
        getTimerHelper().startTiming();
        this.mWebContainer.m69425a(new View.OnTouchListener() { // from class: com.kwad.components.ad.reward.page.AdRewardPreviewActivityProxy.1
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    AdRewardPreviewActivityProxy.this.mLastDown = SystemClock.elapsedRealtime();
                    return false;
                }
                if (motionEvent.getAction() != 1) {
                    return false;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime() - AdRewardPreviewActivityProxy.this.mLastDown;
                if (AdRewardPreviewActivityProxy.this.mLastDown > 0 && jElapsedRealtime > 60 && jElapsedRealtime < 500) {
                    AdRewardPreviewActivityProxy.this.handleAdClick();
                }
                AdRewardPreviewActivityProxy.this.mLastDown = 0L;
                return false;
            }
        });
        this.mHandSlideView = (HandSlideView) findViewById(C14385R.id.ksad_reward_preview_hand_slide);
        C13965h c13965h = new C13965h(((long) this.mCount) * 1000);
        this.mCountdownHelper = c13965h;
        c13965h.m64700a(new C13965h.a() { // from class: com.kwad.components.ad.reward.page.AdRewardPreviewActivityProxy.2
            @Override // com.kwad.components.core.p1037t.C13965h.a
            public final void onProgress(long j, long j2) {
                C14994c.m68247d(AdRewardPreviewActivityProxy.TAG, "onProgress currentDuration: " + j + " , totalDuration: " + j2);
                AdRewardPreviewActivityProxy.this.mCurrentDuration = j;
                AdRewardPreviewActivityProxy.this.mTopBarView.m62189v(j);
            }
        });
        this.mCountdownHelper.start();
        RewardPreviewTopBarView rewardPreviewTopBarView = (RewardPreviewTopBarView) findViewById(C14385R.id.ksad_reward_preview_topbar);
        this.mTopBarView = rewardPreviewTopBarView;
        rewardPreviewTopBarView.setTotalCountDuration(this.mCount * 1000);
        this.mTopBarView.setRewardTips(C15132a.m68940cn(adInfoM69168eO));
        this.mTopBarView.setCloseBtnDelayShowDuration(this.mSkipCount * 1000);
        this.mTopBarView.setTopBarListener(new RewardPreviewTopBarView.InterfaceC13467a() { // from class: com.kwad.components.ad.reward.page.AdRewardPreviewActivityProxy.3
            @Override // com.kwad.components.p890ad.reward.widget.RewardPreviewTopBarView.InterfaceC13467a
            /* JADX INFO: renamed from: H */
            public final void mo61509H(boolean z) {
                if (z) {
                    AdRewardPreviewActivityProxy.this.handleEndClose();
                } else {
                    AdRewardPreviewActivityProxy.this.showCloseDialog();
                }
            }

            @Override // com.kwad.components.p890ad.reward.widget.RewardPreviewTopBarView.InterfaceC13467a
            /* JADX INFO: renamed from: I */
            public final void mo61510I(boolean z) {
                if (z) {
                    return;
                }
                AdRewardPreviewActivityProxy.this.handleCountdownEnd();
            }
        });
    }

    public C15598bx getTimerHelper() {
        if (this.mTimerHelper == null) {
            this.mTimerHelper = new C15598bx();
        }
        return this.mTimerHelper;
    }

    private KsAdWebView.InterfaceC15224e getWebErrorListener() {
        return new KsAdWebView.InterfaceC15224e() { // from class: com.kwad.components.ad.reward.page.AdRewardPreviewActivityProxy.4
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onReceivedHttpError(int i, String str, String str2) {
                C13350d.m61357c(AdRewardPreviewActivityProxy.this.mAdTemplate, i, str);
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageStart() {
                C13350d.m61332X(AdRewardPreviewActivityProxy.this.mAdTemplate);
                if (!AdRewardPreviewActivityProxy.this.mAdTemplate.mPvReported) {
                    AdRewardPreviewActivityProxy.this.checkExposure();
                }
                if (!AdRewardPreviewActivityProxy.this.mHadAdClicked) {
                    AdRewardPreviewActivityProxy.this.showHandSlideMask();
                }
                C14543a.a aVar = new C14543a.a();
                aVar.aLl = "award_view";
                C13302b.m61172a(true, AdRewardPreviewActivityProxy.this.mAdTemplate, null, new C14554b().m67223b(aVar));
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageFinished() {
                C13350d.m61353b(true, AdRewardPreviewActivityProxy.this.mAdTemplate, AdRewardPreviewActivityProxy.this.mPageEnterTime);
                C13350d.m61333Y(AdRewardPreviewActivityProxy.this.mAdTemplate);
            }
        };
    }

    public void checkExposure() {
        long j = C15136e.m69168eO(this.mAdTemplate).adRewardInfo.callBackStrategyInfo.impressionCheckMs;
        if (j <= 0 || C15132a.m68827ak(C15136e.m69168eO(this.mAdTemplate)) <= 5000) {
            return;
        }
        C15599by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.ad.reward.page.AdRewardPreviewActivityProxy.5
            @Override // java.lang.Runnable
            public final void run() {
                AdRewardPreviewActivityProxy.this.checkRequest(1);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkRequest(final int i) {
        new AbstractC15096l<C13943f, RewardCallBackRespInfo>() { // from class: com.kwad.components.ad.reward.page.AdRewardPreviewActivityProxy.6
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m61511K(str);
            }

            @NonNull
            /* JADX INFO: renamed from: K */
            private static RewardCallBackRespInfo m61511K(String str) {
                JSONObject jSONObject = new JSONObject(str);
                RewardCallBackRespInfo rewardCallBackRespInfo = new RewardCallBackRespInfo();
                rewardCallBackRespInfo.parseJson(jSONObject);
                return rewardCallBackRespInfo;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: hH, reason: merged with bridge method [inline-methods] */
            public C13943f createRequest() {
                return new C13943f(i, AdRewardPreviewActivityProxy.this.mAdTemplate);
            }
        }.request(exposureRequest());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAdClick() {
        this.mHadAdClicked = true;
        C14543a.a aVar = new C14543a.a();
        aVar.aLl = "award_view";
        C13302b.m61171a(this.mAdTemplate, (String) null, "nativePreview", new C14554b().m67225ec(72).m67223b(aVar).m67245f(this.mWebContainer.getTouchCoords()), (JSONObject) null);
        closeHandSlideMask();
        C13382a.m61519f(mInteractionListener);
    }

    private AbstractC15099o<C13943f, RewardCallBackRespInfo> exposureRequest() {
        return new AbstractC15099o<C13943f, RewardCallBackRespInfo>() { // from class: com.kwad.components.ad.reward.page.AdRewardPreviewActivityProxy.7
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* bridge */ /* synthetic */ void onStartRequest(@NonNull InterfaceC15086f interfaceC15086f) {
            }

            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m61513a((RewardCallBackRespInfo) baseResultData);
            }

            /* JADX INFO: renamed from: a */
            private void m61513a(@NonNull RewardCallBackRespInfo rewardCallBackRespInfo) {
                AdRewardPreviewActivityProxy.this.mCheckExposureResult = rewardCallBackRespInfo.result == 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13943f c13943f, int i, String str) {
                super.onError(c13943f, i, str);
                AdRewardPreviewActivityProxy.this.mCheckExposureResult = false;
            }
        };
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public boolean checkIntentData(@Nullable Intent intent) {
        if (intent != null) {
            try {
                if (intent.hasExtra("key_ad_result_cache_idx")) {
                    this.mAdTemplate = C13579f.m63023oU().m63025d(intent.getIntExtra("key_ad_result_cache_idx", 0), true).getFirstAdTemplate();
                }
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
            }
        }
        return this.mAdTemplate != null;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public int getLayoutId() {
        return C14385R.layout.ksad_activity_reward_preview;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initData() {
        this.mUrl = getIntent().getStringExtra(KEY_URL);
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        int i = adInfoM69168eO.adStyleInfo.adBrowseInfo.adBrowseDuration;
        int iM68825ai = C15132a.m68825ai(adInfoM69168eO);
        this.mCount = i;
        this.mSkipCount = Math.min(iM68825ai, i);
        this.mStartPlayTime = System.currentTimeMillis();
        KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener = mInteractionListener;
        if (rewardAdInteractionListener != null) {
            try {
                rewardAdInteractionListener.onVideoPlayStart();
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void onActivityCreate() {
        super.onActivityCreate();
        C14477c.m66872ch(this.mAdTemplate);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
        getTimerHelper().m71272Xe();
        C13965h c13965h = this.mCountdownHelper;
        if (c13965h != null) {
            c13965h.resume();
        }
        if (this.mReportedPageShow) {
            return;
        }
        C13350d.m61364f(true, this.mAdTemplate);
        this.mReportedPageShow = true;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        super.onPause();
        overridePendingTransition(0, 0);
        getTimerHelper().m71273Xf();
        C13965h c13965h = this.mCountdownHelper;
        if (c13965h != null) {
            c13965h.pause();
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        C13382a.m61518e(mInteractionListener);
        mInteractionListener = null;
        KsAdWebView ksAdWebView = this.mAdWebView;
        if (ksAdWebView != null) {
            ksAdWebView.onActivityDestroy();
            this.mAdWebView = null;
        }
        C13965h c13965h = this.mCountdownHelper;
        if (c13965h != null) {
            c13965h.stop();
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showHandSlideMask() {
        HandSlideView handSlideView = this.mHandSlideView;
        if (handSlideView == null || handSlideView.isStarted()) {
            return;
        }
        this.mHandSlideContainer.setVisibility(0);
        this.mHandSlideView.m62162a(this);
    }

    private void closeHandSlideMask() {
        HandSlideView handSlideView = this.mHandSlideView;
        if (handSlideView != null) {
            handSlideView.destroy();
            this.mHandSlideView = null;
        }
        View view = this.mHandSlideContainer;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public String getPageName() {
        return TAG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleEndClose() {
        C13382a.m61517d(mInteractionListener);
        C14552c.m67121a(this.mAdTemplate, 1, getTimerHelper().getTime(), (JSONObject) null);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCloseDialog() {
        DialogFragmentC13294h dialogFragmentC13294h = this.mCloseDialog;
        if (dialogFragmentC13294h == null || !dialogFragmentC13294h.isShowing()) {
            int iCeil = (int) Math.ceil(this.mCurrentDuration / 1000.0f);
            this.mCloseDialog = DialogFragmentC13294h.m61127a(getActivity(), this.mAdTemplate, DialogFragmentC13294h.m61132g("还差" + iCeil + "秒就可以获取奖励", iCeil), new DialogFragmentC13294h.b() { // from class: com.kwad.components.ad.reward.page.AdRewardPreviewActivityProxy.8
                @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
                /* JADX INFO: renamed from: hm */
                public final void mo61105hm() {
                    if (AdRewardPreviewActivityProxy.this.mCountdownHelper != null) {
                        AdRewardPreviewActivityProxy.this.mCountdownHelper.pause();
                    }
                }

                @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
                /* JADX INFO: renamed from: H */
                public final void mo61135H(boolean z) {
                    C13382a.m61515a(AdRewardPreviewActivityProxy.mInteractionListener, System.currentTimeMillis() - AdRewardPreviewActivityProxy.this.mStartPlayTime);
                    C14552c.m67121a(AdRewardPreviewActivityProxy.this.mAdTemplate, 1, AdRewardPreviewActivityProxy.this.getTimerHelper().getTime(), (JSONObject) null);
                    AdRewardPreviewActivityProxy.this.finish();
                }

                @Override // com.kwad.components.p890ad.reward.DialogFragmentC13294h.b, com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c
                /* JADX INFO: renamed from: hv */
                public final void mo61137hv() {
                    if (AdRewardPreviewActivityProxy.this.mCountdownHelper != null) {
                        AdRewardPreviewActivityProxy.this.mCountdownHelper.resume();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCountdownEnd() {
        if (this.mCheckExposureResult) {
            C13382a.m61516c(mInteractionListener);
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onBackPressed() {
        try {
            KsAdWebView ksAdWebView = this.mAdWebView;
            if (ksAdWebView != null && ksAdWebView.canGoBack()) {
                this.mAdWebView.goBack();
                C14552c.m67162cv(this.mAdTemplate);
                return;
            }
            RewardPreviewTopBarView rewardPreviewTopBarView = this.mTopBarView;
            if (rewardPreviewTopBarView != null && rewardPreviewTopBarView.m62188lJ()) {
                super.onBackPressed();
                C13382a.m61517d(mInteractionListener);
                C14552c.m67121a(this.mAdTemplate, 11, getTimerHelper().getTime(), (JSONObject) null);
                return;
            }
            showCloseDialog();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.p890ad.reward.widget.HandSlideView.InterfaceC13463a
    public void onHandSlideLoopEnd() {
        closeHandSlideMask();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.page.AdRewardPreviewActivityProxy$a */
    public static class C13382a {
        /* JADX INFO: renamed from: c */
        public static void m61516c(KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
            if (rewardAdInteractionListener != null) {
                rewardAdInteractionListener.onRewardVerify();
                try {
                    rewardAdInteractionListener.onRewardStepVerify(0, 0);
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m61515a(KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener, long j) {
            if (rewardAdInteractionListener != null) {
                try {
                    rewardAdInteractionListener.onVideoSkipToEnd(j);
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public static void m61517d(KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
            if (rewardAdInteractionListener != null) {
                try {
                    rewardAdInteractionListener.onVideoPlayEnd();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public static void m61518e(KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
            if (rewardAdInteractionListener != null) {
                try {
                    rewardAdInteractionListener.onPageDismiss();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public static void m61519f(KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
            if (rewardAdInteractionListener != null) {
                try {
                    rewardAdInteractionListener.onAdClicked();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }
    }
}
