package com.kwad.components.p890ad.reward;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.exception.KSAdPreCreateException;
import com.kwad.components.core.internal.api.C13760e;
import com.kwad.components.core.p1001j.C13764d;
import com.kwad.components.core.p1005n.AbstractC13774b;
import com.kwad.components.core.p1037t.C13960c;
import com.kwad.components.core.p974c.C13579f;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.p983g.C13623a;
import com.kwad.components.core.playable.C13907a;
import com.kwad.components.core.proxy.PageCreateStage;
import com.kwad.components.core.webview.tachikoma.p1046e.C14166c;
import com.kwad.components.offline.api.core.adlive.listener.OnAdLiveResumeInterceptor;
import com.kwad.components.p890ad.p932l.C13220a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.C13352n;
import com.kwad.components.p890ad.reward.model.C13345c;
import com.kwad.components.p890ad.reward.monitor.C13349c;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.p940c.C13262a;
import com.kwad.components.p890ad.reward.p940c.C13263b;
import com.kwad.components.p890ad.reward.p940c.InterfaceC13265d;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.C13278f;
import com.kwad.components.p890ad.reward.p942e.C13281i;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13276d;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13284l;
import com.kwad.components.p890ad.reward.p953m.C13342e;
import com.kwad.components.p890ad.reward.page.BackPressHandleResult;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.KSRewardLandScapeVideoActivity;
import com.kwad.sdk.api.proxy.app.KsRewardVideoActivity;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.convert.C14477c;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.local.C15069a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.core.videocache.p1131c.C15190a;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.p1079a.p1080a.C14391c;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15551af;
import com.kwad.sdk.utils.C15598bx;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15627o;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(KsRewardVideoActivity.class)
@Keep
public class KSRewardVideoActivityProxy extends AbstractC13774b<C13290g> implements C13290g.b, C13352n.a, C13960c.b, OnAdLiveResumeInterceptor {
    public static final String KEY_AD_RESULT_CACHE_IDX = "key_ad_result_cache_idx";
    public static final String KEY_REWARD_TYPE = "key_template_reward_type";
    public static final String KEY_TEMPLATE = "key_template_json";
    public static final String KEY_VIDEO_PLAY_CONFIG = "key_video_play_config";
    public static final String KEY_VIDEO_PLAY_CONFIG_JSON = "key_video_play_config_json";
    private static final String TAG = "RewardVideo";
    private String listenerKey;
    private boolean mIsBackEnable;
    private C13345c mModel;
    private boolean mPageDismissCalled;
    private long mPageEnterTime;
    private C13352n mRewardPresenter;
    private AdBaseFrameLayout mRootContainer;
    private C15598bx mTimerHelper;
    private boolean mReportedPageResume = false;
    private long mStartRenderTime = -1;
    private boolean mIsFinishVideoLookStep = false;
    private final InterfaceC13284l mRewardVerifyListener = new InterfaceC13284l() { // from class: com.kwad.components.ad.reward.KSRewardVideoActivityProxy.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13284l
        public final void onRewardVerify() {
            if (KSRewardVideoActivityProxy.this.mModel.m61318iG() && ((C13290g) KSRewardVideoActivityProxy.this.mCallerContext).mCheckExposureResult && ((C13290g) KSRewardVideoActivityProxy.this.mCallerContext).f56629sY != 2) {
                KSRewardVideoActivityProxy.this.markOpenNsCompleted();
                KSRewardVideoActivityProxy.this.notifyRewardVerify();
                KSRewardVideoActivityProxy.this.notifyRewardVerifyStepByStep();
            }
        }
    };
    private BroadcastReceiver mLiveBroadcastReceiver = new BroadcastReceiver() { // from class: com.kwad.components.ad.reward.KSRewardVideoActivityProxy.2
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            C14994c.m68256w(KSRewardVideoActivityProxy.TAG, "jky receive live broadcast:" + action);
            if ("REWARD_LIVE_ACTION_VERIFY".equals(action)) {
                if (KSRewardVideoActivityProxy.this.mAdOpenInteractionListener != null) {
                    KSRewardVideoActivityProxy.this.mAdOpenInteractionListener.onRewardVerify();
                }
                if (KSRewardVideoActivityProxy.this.mCallerContext != null) {
                    LiveDetailReward liveDetailReward = new LiveDetailReward();
                    liveDetailReward.success = true;
                    ((C13290g) KSRewardVideoActivityProxy.this.mCallerContext).m61063a(liveDetailReward);
                    return;
                }
                return;
            }
            if ("REWARD_LIVE_ACTION_PROGRESS".equals(action)) {
                long longExtra = intent.getLongExtra("countDownSecond", 0L);
                double doubleExtra = intent.getDoubleExtra("hasRewardTime", 0.0d);
                C14994c.m68256w(KSRewardVideoActivityProxy.TAG, "jky receive live broadcast progress:" + longExtra);
                if (KSRewardVideoActivityProxy.this.mCallerContext != null) {
                    LiveDetailReward liveDetailReward2 = new LiveDetailReward();
                    liveDetailReward2.success = false;
                    liveDetailReward2.countDownSecond = longExtra;
                    liveDetailReward2.hasRewardTime = doubleExtra;
                    ((C13290g) KSRewardVideoActivityProxy.this.mCallerContext).m61063a(liveDetailReward2);
                }
            }
        }
    };
    private C13281i mAdOpenInteractionListener = new C13281i() { // from class: com.kwad.components.ad.reward.KSRewardVideoActivityProxy.3
        @Override // com.kwad.components.p890ad.reward.p942e.C13281i, com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
        /* JADX INFO: renamed from: dc */
        public final void mo60066dc() {
            super.mo60066dc();
            ((C13290g) KSRewardVideoActivityProxy.this.mCallerContext).f56602jh = true;
            ((C13290g) KSRewardVideoActivityProxy.this.mCallerContext).m61088gZ();
        }

        @Override // com.kwad.components.p890ad.reward.p942e.C13281i, com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
        public final void onRewardVerify() {
            if (!((C13290g) KSRewardVideoActivityProxy.this.mCallerContext).mCheckExposureResult || ((C13290g) KSRewardVideoActivityProxy.this.mCallerContext).f56629sY == 2) {
                return;
            }
            KSRewardVideoActivityProxy.this.notifyRewardVerify();
            KSRewardVideoActivityProxy.this.notifyRewardVerifyStepByStep();
        }

        @Override // com.kwad.components.p890ad.reward.p942e.C13281i, com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
        /* JADX INFO: renamed from: i */
        public final void mo59969i(boolean z) {
            if (KSRewardVideoActivityProxy.this.notifyPageDismiss(z)) {
                C14391c.m66332Hl().m66354Ho();
                super.mo59969i(z);
            }
        }
    };
    private InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.reward.KSRewardVideoActivityProxy.4
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            KSRewardVideoActivityProxy.this.mIsBackEnable = true;
        }
    };
    private InterfaceC13276d mAdRewardStepListener = new InterfaceC13276d() { // from class: com.kwad.components.ad.reward.KSRewardVideoActivityProxy.5
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13276d
        /* JADX INFO: renamed from: gB */
        public final void mo60871gB() {
            KSRewardVideoActivityProxy.this.notifyRewardVerifyStepByStep();
        }
    };

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public boolean needAdaptionScreen() {
        return true;
    }

    private C15598bx getTimerHelper() {
        if (this.mTimerHelper == null) {
            C15598bx c15598bx = new C15598bx();
            this.mTimerHelper = c15598bx;
            c15598bx.startTiming();
        }
        return this.mTimerHelper;
    }

    public static void launch(Activity activity, AdResultData adResultData, @NonNull KsVideoPlayConfig ksVideoPlayConfig, KsRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener, C13764d c13764d, int i) {
        Intent intent;
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        C13350d.m61367i(true, adTemplateM69145r);
        AdGlobalConfigInfo adGlobalConfigInfo = adResultData.adGlobalConfigInfo;
        C15627o.m71407fq(adTemplateM69145r);
        if (adGlobalConfigInfo != null && adGlobalConfigInfo.neoPageType == 1) {
            ksVideoPlayConfig.setShowLandscape(false);
        }
        if (ksVideoPlayConfig.isShowLandscape()) {
            C15534c.putComponentProxy(KSRewardLandScapeVideoActivity.class, KSRewardLandScapeVideoActivityProxy.class);
            intent = new Intent(activity, (Class<?>) KSRewardLandScapeVideoActivity.class);
        } else {
            C15534c.putComponentProxy(KsRewardVideoActivity.class, KSRewardVideoActivityProxy.class);
            intent = new Intent(activity, (Class<?>) KsRewardVideoActivity.class);
        }
        intent.putExtra("key_ad_result_cache_idx", C13579f.m63023oU().m63027l(adResultData));
        intent.putExtra("key_video_play_config", ksVideoPlayConfig);
        intent.putExtra("key_video_play_config_json", C13760e.m63940a(ksVideoPlayConfig));
        intent.putExtra(KEY_REWARD_TYPE, i);
        String uniqueId = adTemplateM69145r.getUniqueId();
        C13278f.m60993a(uniqueId, rewardAdInteractionListener, c13764d);
        C13278f.m60990P(uniqueId);
        try {
            activity.startActivity(intent);
            C14391c.m66332Hl().m66356bB(true);
            C13350d.m61360c(true, adTemplateM69145r, PageCreateStage.END_LAUNCH.getStage());
        } catch (Throwable th) {
            C13350d.m61348a(true, adTemplateM69145r, PageCreateStage.ERROR_START_ACTIVITY.getStage(), th.getMessage());
            ServiceProvider.reportSdkCaughtException(new KSAdPreCreateException("ksad_pre_create_exception_error_start_activity", th));
            throw th;
        }
    }

    @InvokeBy(invokerClass = C15534c.class, methodId = "initComponentProxyForInvoker")
    public static void register() {
        C15534c.putComponentProxy(KsRewardVideoActivity.class, KSRewardVideoActivityProxy.class);
    }

    private void registerLiveBroadcastReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("REWARD_LIVE_ACTION_VERIFY");
        intentFilter.addAction("REWARD_LIVE_ACTION_PROGRESS");
        C15551af.m70832dj(getActivity()).m70834a(this.mLiveBroadcastReceiver, intentFilter);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        registerLiveBroadcastReceiver();
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onPreCreate(@Nullable Bundle bundle) {
        this.mStartRenderTime = SystemClock.elapsedRealtime();
        super.onPreCreate(bundle);
        try {
            getIntent().removeExtra("key_template");
        } catch (Throwable unused) {
        }
        reportSubPageCreate(PageCreateStage.END_CHILD_ON_PRE_CREATE.getStage());
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public boolean checkIntentData(@Nullable Intent intent) {
        C13345c c13345cM61312a = C13345c.m61312a(intent);
        this.mModel = c13345cM61312a;
        return c13345cM61312a != null;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void onCreateCaughtException(Throwable th) {
        super.onCreateCaughtException(th);
        C13345c c13345c = this.mModel;
        C13349c.m61329b(true, c13345c != null ? c13345c.getAdTemplate() : null);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public int getLayoutId() {
        C13345c c13345c = this.mModel;
        if (c13345c != null && c13345c.f56848jM) {
            return C14385R.layout.ksad_activity_reward_neo;
        }
        return C14385R.layout.ksad_activity_reward_video_legacy;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initData() {
        this.listenerKey = this.mModel.getAdTemplate().getUniqueId();
        this.mAdOpenInteractionListener.setAdTemplate(this.mModel.getAdTemplate());
        this.mAdOpenInteractionListener.m60996S(getUniqueId());
        this.mPageEnterTime = SystemClock.elapsedRealtime();
        C13350d.m61345a(true, this.mModel.getAdTemplate(), this.mPageEnterTime, this.mModel.m61323iL());
        C13350d.m61365g(true, this.mModel.getAdTemplate());
        C13960c.m64684wG().m64685a(this);
        C13257b.m60914gw().m60916a(this.mRewardVerifyListener);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b, com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        super.onPause();
        T t = this.mCallerContext;
        if (t != 0) {
            ((C13290g) t).mPageEnterTime = -1L;
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initView() {
        this.mRootContainer = (AdBaseFrameLayout) findViewById(C14385R.id.ksad_root_container);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b, com.kwad.components.core.proxy.AbstractC13916f
    public void onActivityCreate() {
        super.onActivityCreate();
        C14477c.m66872ch(this.mModel.getAdTemplate());
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.components.core.proxy.p1031a.InterfaceC13911c
    public void onCreateStageChange(PageCreateStage pageCreateStage) {
        super.onCreateStageChange(pageCreateStage);
        C14994c.m68247d(TAG, "onCreateStageChange: " + pageCreateStage.getStage());
        reportSubPageCreate(pageCreateStage.getStage());
    }

    private void reportSubPageCreate(String str) {
        C13345c c13345c = this.mModel;
        C13350d.m61360c(true, c13345c != null ? c13345c.getAdTemplate() : null, str);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b, com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        try {
            super.onResume();
            C13345c c13345c = this.mModel;
            if (c13345c != null) {
                AdTemplate adTemplate = c13345c.getAdTemplate();
                C15069a.m68549LY();
                C15069a.m68556cG(adTemplate);
            }
            if (!this.mReportedPageResume) {
                C13350d.m61364f(true, this.mModel.getAdTemplate());
                this.mReportedPageResume = true;
            }
            C13262a.m60954ih().m60956R(this.mContext);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b
    public Presenter onCreatePresenter() {
        C13345c c13345c = this.mModel;
        if (c13345c == null) {
            return null;
        }
        C13352n c13352n = new C13352n(this, this.mContext, this.mRootContainer, c13345c, (C13290g) this.mCallerContext);
        this.mRewardPresenter = c13352n;
        c13352n.m61389a(this);
        return this.mRewardPresenter;
    }

    private String getUniqueId() {
        return this.listenerKey;
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b
    public C13290g onCreateCallerContext() {
        long jM68833aq;
        AdResultData adResultDataM61319iH = this.mModel.m61319iH();
        AdTemplate adTemplate = this.mModel.getAdTemplate();
        AdInfo adInfoM61315da = this.mModel.m61315da();
        final C13290g c13290g = new C13290g(this);
        c13290g.mPageEnterTime = this.mPageEnterTime;
        c13290g.f56631sx = this.mModel.m61321iJ() == 2;
        c13290g.f56632sy = this.mAdOpenInteractionListener;
        c13290g.mAdRewardStepListener = this.mAdRewardStepListener;
        c13290g.mScreenOrientation = this.mModel.getScreenOrientation();
        c13290g.mVideoPlayConfig = this.mModel.m61320iI();
        c13290g.mReportExtData = this.mModel.m61322iK();
        c13290g.mRootContainer = this.mRootContainer;
        c13290g.mStartRenderTime = this.mStartRenderTime;
        c13290g.m61062a(adResultDataM61319iH);
        c13290g.f56653tt = C15133b.m69081eI(adInfoM61315da) ? LoadStrategy.FULL_TK : LoadStrategy.MULTI;
        c13290g.m61054a(this);
        if (C15132a.m68802aL(adInfoM61315da)) {
            c13290g.mApkDownloadHelper = new C13609d(adTemplate, this.mModel.m61322iK());
        }
        c13290g.f56606sB = new RewardActionBarControl(c13290g, this.mContext, adTemplate);
        c13290g.m61068b(this.mPlayEndPageListener);
        if (C15133b.m69057dk(adTemplate)) {
            C13300j c13300j = new C13300j(c13290g, this.mModel.m61322iK(), null);
            c13290g.f56607sC = c13300j;
            c13300j.m61165a(new InterfaceC13265d() { // from class: com.kwad.components.ad.reward.KSRewardVideoActivityProxy.6
                @Override // com.kwad.components.p890ad.reward.p940c.InterfaceC13265d
                /* JADX INFO: renamed from: a */
                public final void mo60872a(C13263b c13263b) {
                    c13290g.m61067b(c13263b);
                }
            });
        }
        if (C15132a.m68841ay(adInfoM61315da)) {
            c13290g.f56608sD = new C13220a().m60584ai(true);
        }
        c13290g.f56619sO = true;
        if (C15132a.m68861bQ(adInfoM61315da)) {
            c13290g.f56605sA = new C13907a((KsAdWebView) findViewById(C14385R.id.ksad_playable_webview));
        }
        c13290g.f56646tm = 0L;
        if (this.mModel.m61315da() != null) {
            if (C15132a.m68861bQ(this.mModel.m61315da())) {
                jM68833aq = C15132a.m68840ax(this.mModel.m61315da());
            } else {
                jM68833aq = C15132a.m68833aq(this.mModel.m61315da());
            }
            c13290g.f56646tm = jM68833aq;
        }
        c13290g.mTimerHelper = getTimerHelper();
        c13290g.f56633sz = new C13342e(c13290g);
        c13290g.f56601jM = this.mModel.f56848jM;
        return c13290g;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onBackPressed() {
        C13352n c13352n = this.mRewardPresenter;
        if (c13352n == null) {
            super.onBackPressed();
            return;
        }
        BackPressHandleResult backPressHandleResultM61390hJ = c13352n.m61390hJ();
        if (backPressHandleResultM61390hJ.equals(BackPressHandleResult.HANDLED)) {
            return;
        }
        if (backPressHandleResultM61390hJ.equals(BackPressHandleResult.HANDLED_CLOSE)) {
            super.onBackPressed();
            this.mAdOpenInteractionListener.mo59969i(false);
        } else if (this.mIsBackEnable) {
            this.mAdOpenInteractionListener.mo59969i(false);
            super.onBackPressed();
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void finish() {
        super.finish();
        this.mAdOpenInteractionListener.mo59969i(false);
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onPreDestroy() {
        super.onPreDestroy();
        C14166c.m65255zG().m65260zH();
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b, com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        try {
            C13257b.m60914gw().m60917b(this.mRewardVerifyListener);
            super.onDestroy();
            this.mAdOpenInteractionListener.mo59969i(false);
            if (this.mCallerContext != 0) {
                C13297i.m61161hE().m61162I(String.valueOf(((C13290g) this.mCallerContext).mAdTemplate));
                C13278f.m60992R(getUniqueId());
            }
            C13345c c13345c = this.mModel;
            if (c13345c != null) {
                String strM68775M = C15132a.m68775M(c13345c.m61315da());
                if (!TextUtils.isEmpty(strM68775M)) {
                    C15190a.m69351cm(this.mContext.getApplicationContext()).m69383fA(strM68775M);
                }
                C13623a.m63383a(C14484e.m66910bA(this.mModel.getAdTemplate()));
            }
            C13960c.m64684wG().m64686b(this);
            if (this.mLiveBroadcastReceiver != null) {
                C15551af.m70832dj(getActivity()).unregisterReceiver(this.mLiveBroadcastReceiver);
                this.mLiveBroadcastReceiver = null;
            }
            this.listenerKey = null;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public String getPageName() {
        return "KSRewardLandScapeVideoActivityProxy";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyRewardVerifyStepByStep() {
        if (this.mModel.m61317iF()) {
            notifyRewardStep(2, 0);
            if (isLaunchTaskCompleted()) {
                notifyRewardStep(2, 2);
                return;
            }
            return;
        }
        if (this.mModel.m61318iG()) {
            T t = this.mCallerContext;
            boolean z = ((C13290g) t).f56643tj != null && ((C13290g) t).f56643tj.isCompleted();
            notifyRewardStep(1, 0);
            if (z) {
                notifyRewardStep(1, 1);
                return;
            }
            return;
        }
        if (this.mIsFinishVideoLookStep) {
            return;
        }
        this.mIsFinishVideoLookStep = true;
        notifyRewardStep(0, 0);
    }

    private void notifyRewardStep(final int i, final int i2) {
        C13345c c13345c = this.mModel;
        if (c13345c == null || C15136e.m69179eZ(c13345c.getAdTemplate()) || ((C13290g) this.mCallerContext).f56626sV.contains(Integer.valueOf(i2))) {
            return;
        }
        ((C13290g) this.mCallerContext).f56626sV.add(Integer.valueOf(i2));
        C13372o.m61504a(i, i2, (C13290g) this.mCallerContext, this.mModel);
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.KSRewardVideoActivityProxy.7
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                try {
                    if (KSRewardVideoActivityProxy.this.mAdOpenInteractionListener.m60997i(i, i2)) {
                        C13350d.m61334a(KSRewardVideoActivityProxy.this.mModel.getAdTemplate(), i, i2, false);
                    }
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        });
    }

    private boolean isLaunchTaskCompleted() {
        T t = this.mCallerContext;
        return ((C13290g) t).f56642ti != null && ((C13290g) t).f56642ti.isCompleted();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void markOpenNsCompleted() {
        T t = this.mCallerContext;
        if (((C13290g) t).f56643tj != null) {
            ((C13290g) t).f56643tj.markOpenNsCompleted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyRewardVerify() {
        C13345c c13345c = this.mModel;
        if (c13345c == null || !((C13290g) this.mCallerContext).mCheckExposureResult || C15136e.m69179eZ(c13345c.getAdTemplate()) || ((C13290g) this.mCallerContext).m61097hi()) {
            return;
        }
        if (this.mModel.m61317iF()) {
            T t = this.mCallerContext;
            if (((C13290g) t).f56642ti == null || !((C13290g) t).f56642ti.isCompleted()) {
                return;
            }
            handleNotifyVerify(true);
            return;
        }
        if (this.mModel.m61318iG()) {
            T t2 = this.mCallerContext;
            if (((C13290g) t2).f56643tj == null || !((C13290g) t2).f56643tj.isCompleted()) {
                return;
            }
            handleNotifyVerify(true);
            return;
        }
        handleNotifyVerify(false);
    }

    private void handleNotifyVerify(boolean z) {
        this.mAdOpenInteractionListener.setCallerContext((C13290g) this.mCallerContext);
        ((C13290g) this.mCallerContext).m61045G(true);
        this.mModel.getAdTemplate().mRewardVerifyCalled = true;
        if (z || ((C13290g) this.mCallerContext).f56629sY == 0) {
            C13272e.m60979gK().m60980P(this.mModel.getAdTemplate());
        }
        C14552c.m67182k(this.mModel.getAdTemplate(), isNeoScan());
        if (!((C13290g) this.mCallerContext).mAdTemplate.converted) {
            C13262a.m60954ih().m60960ii().m60961ak(C13263b.f56556vh);
        }
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.KSRewardVideoActivityProxy.8
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (KSRewardVideoActivityProxy.this.mAdOpenInteractionListener.m60998in()) {
                    C13350d.m61334a(KSRewardVideoActivityProxy.this.mModel.getAdTemplate(), 0, -1, true);
                }
            }
        });
        if (C15132a.m68966df(this.mModel.m61315da())) {
            T t = this.mCallerContext;
            if (((C13290g) t).mAdTemplate.converted || ((C13290g) t).f56620sP || ((C13290g) t).m61095hg()) {
                return;
            }
            C13290g.m61019a(getActivity(), (C13290g) this.mCallerContext);
        }
    }

    private boolean isNeoScan() {
        return this.mModel.m61323iL() != null && this.mModel.m61323iL().neoPageType == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean notifyPageDismiss(boolean z) {
        C13345c c13345c;
        if (this.mPageDismissCalled || this.mCallerContext == 0 || (c13345c = this.mModel) == null) {
            return false;
        }
        this.mPageDismissCalled = true;
        if (!C15132a.m68926cZ(c13345c.m61315da()) || !((C13290g) this.mCallerContext).m61094hf()) {
            C14552c.m67196q(this.mModel.getAdTemplate(), (int) Math.ceil(getTimerHelper().getTime() / 1000.0f));
        }
        if (z) {
            if (this.mModel.m61323iL() == null || this.mModel.m61323iL().neoPageType != 1) {
                C14552c.m67121a(this.mModel.getAdTemplate(), 1, getTimerHelper().getTime(), ((C13290g) this.mCallerContext).mReportExtData);
            }
        } else if (this.mModel.m61323iL() == null || this.mModel.m61323iL().neoPageType != 1) {
            C14552c.m67121a(this.mModel.getAdTemplate(), 6, getTimerHelper().getTime(), this.mModel.m61322iK());
        }
        return true;
    }

    @Override // com.kwad.components.core.p1037t.C13960c.b
    public void onPageClose() {
        finish();
    }

    @Override // com.kwad.components.p890ad.reward.C13352n.a
    public void onUnbind() {
        this.mIsBackEnable = false;
        ((C13290g) this.mCallerContext).m61045G(false);
        ((C13290g) this.mCallerContext).f56624sT = false;
    }

    @Override // com.kwad.components.p890ad.reward.C13290g.b
    public boolean interceptPlayCardResume() {
        return needHandledOnResume();
    }

    @Override // com.kwad.components.offline.api.core.adlive.listener.OnAdLiveResumeInterceptor
    public boolean handledAdLiveOnResume() {
        return needHandledOnResume();
    }

    private boolean needHandledOnResume() {
        return ((C13290g) this.mCallerContext).m61096hh();
    }
}
