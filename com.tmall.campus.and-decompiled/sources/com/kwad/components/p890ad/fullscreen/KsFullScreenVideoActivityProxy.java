package com.kwad.components.p890ad.fullscreen;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.internal.api.C13760e;
import com.kwad.components.core.p1005n.AbstractC13774b;
import com.kwad.components.core.p974c.C13579f;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.p983g.C13623a;
import com.kwad.components.core.playable.C13907a;
import com.kwad.components.core.proxy.PageCreateStage;
import com.kwad.components.offline.api.core.adlive.listener.OnAdLiveResumeInterceptor;
import com.kwad.components.p890ad.fullscreen.p912c.C13150b;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.C13300j;
import com.kwad.components.p890ad.reward.monitor.C13349c;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p953m.C13342e;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.FeedDownloadActivity;
import com.kwad.sdk.api.proxy.app.KsFullScreenLandScapeVideoActivity;
import com.kwad.sdk.api.proxy.app.KsFullScreenVideoActivity;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.convert.C14477c;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.videocache.p1131c.C15190a;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.p1079a.p1080a.C14391c;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15598bx;
import com.kwad.sdk.utils.C15627o;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(FeedDownloadActivity.class)
@Keep
public class KsFullScreenVideoActivityProxy extends AbstractC13774b<C13290g> implements OnAdLiveResumeInterceptor {
    public static final String KEY_AD_RESULT_CACHE_IDX = "key_ad_result_cache_idx";
    public static final String KEY_TEMPLATE = "key_template_json";
    public static final String KEY_VIDEO_PLAY_CONFIG = "key_video_play_config";
    public static final String KEY_VIDEO_PLAY_CONFIG_JSON = "key_video_play_config_json";
    private static final String TAG = "FullScreenVideo";
    private static final HashMap<String, C13142c> sHashMap = new HashMap<>();
    private AdInfo mAdInfo;
    private AdResultData mAdResultData;
    private AdTemplate mAdTemplate;
    private C13150b mFullScreenPresenter;
    private C13142c mInteractionListener;
    private boolean mIsBackEnable;
    private boolean mPageDismissCalled;
    public long mPageEnterTime;
    private JSONObject mReportExtData;
    private AdBaseFrameLayout mRootContainer;
    public int mScreenOrientation;
    private C15598bx mTimerHelper;
    private KsVideoPlayConfig mVideoPlayConfig;
    private C13139b model;
    private long mStartRenderTime = -1;
    private boolean mReportedPageResume = false;
    private InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.fullscreen.KsFullScreenVideoActivityProxy.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            KsFullScreenVideoActivityProxy.this.mIsBackEnable = true;
        }
    };
    private C13156d mAdOpenInteractionListener = new C13156d() { // from class: com.kwad.components.ad.fullscreen.KsFullScreenVideoActivityProxy.2
        @Override // com.kwad.components.p890ad.fullscreen.C13156d, com.kwad.components.p890ad.reward.p942e.C13275c, com.kwad.components.p890ad.reward.p942e.InterfaceC13274b
        /* JADX INFO: renamed from: i */
        public final void mo59969i(boolean z) {
            if (KsFullScreenVideoActivityProxy.this.notifyPageDismiss()) {
                super.mo59969i(z);
            }
        }
    };

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public boolean needAdaptionScreen() {
        return true;
    }

    public static void launch(@NonNull Context context, @NonNull AdResultData adResultData, @NonNull KsVideoPlayConfig ksVideoPlayConfig, C13142c c13142c) {
        Intent intent;
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        C13350d.m61367i(false, adTemplateM69145r);
        C15627o.m71407fq(adTemplateM69145r);
        if (ksVideoPlayConfig.isShowLandscape()) {
            C15534c.putComponentProxy(KsFullScreenLandScapeVideoActivity.class, KsFullScreenLandScapeVideoActivityProxy.class);
            intent = new Intent(context, (Class<?>) KsFullScreenLandScapeVideoActivity.class);
        } else {
            C15534c.putComponentProxy(FeedDownloadActivity.class, KsFullScreenVideoActivityProxy.class);
            intent = new Intent(context, (Class<?>) FeedDownloadActivity.class);
        }
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        intent.putExtra("key_ad_result_cache_idx", C13579f.m63023oU().m63027l(adResultData));
        intent.putExtra("key_video_play_config", ksVideoPlayConfig);
        intent.putExtra("key_video_play_config_json", C13760e.m63940a(ksVideoPlayConfig));
        sHashMap.put(getListenerKey(adTemplateM69145r), c13142c);
        try {
            context.startActivity(intent);
            C14391c.m66332Hl().m66356bB(true);
            reportSubPageCreate(PageCreateStage.END_LAUNCH.getStage(), adTemplateM69145r);
        } catch (Throwable th) {
            C13350d.m61348a(false, adTemplateM69145r, PageCreateStage.ERROR_START_ACTIVITY.getStage(), th.getMessage());
            throw th;
        }
    }

    private static String getListenerKey(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return "";
        }
        return String.valueOf(C15136e.m69168eO(adTemplate).adBaseInfo.creativeId);
    }

    @InvokeBy(invokerClass = C15534c.class, methodId = "initComponentProxyForInvoker")
    public static void register() {
        C15534c.putComponentProxy(KsFullScreenVideoActivity.class, KsFullScreenVideoActivityProxy.class);
        C15534c.putComponentProxy(FeedDownloadActivity.class, KsFullScreenVideoActivityProxy.class);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b, com.kwad.components.core.proxy.AbstractC13916f
    public void onActivityCreate() {
        super.onActivityCreate();
        C14477c.m66872ch(this.mAdTemplate);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void onCreateCaughtException(Throwable th) {
        super.onCreateCaughtException(th);
        C13349c.m61329b(false, this.mAdTemplate);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.components.core.proxy.p1031a.InterfaceC13911c
    public void onCreateStageChange(PageCreateStage pageCreateStage) {
        super.onCreateStageChange(pageCreateStage);
        reportSubPageCreate(pageCreateStage.getStage(), this.mAdTemplate);
    }

    private static void reportSubPageCreate(String str, AdTemplate adTemplate) {
        C13350d.m61360c(false, adTemplate, str);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b, com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        try {
            super.onPause();
            getTimerHelper().m71273Xf();
            T t = this.mCallerContext;
            if (t != 0) {
                ((C13290g) t).mPageEnterTime = -1L;
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b, com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        try {
            super.onResume();
            getTimerHelper().m71272Xe();
            if (this.mReportedPageResume) {
                return;
            }
            C13350d.m61364f(false, this.mAdTemplate);
            this.mReportedPageResume = true;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onPreCreate(@Nullable Bundle bundle) {
        this.mStartRenderTime = SystemClock.elapsedRealtime();
        super.onPreCreate(bundle);
        try {
            getIntent().removeExtra("key_template");
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public boolean checkIntentData(@Nullable Intent intent) {
        if (C14969e.m68151KC()) {
            this.mVideoPlayConfig = C13760e.m63941b(getIntent().getStringExtra("key_video_play_config_json"), true);
        } else {
            Serializable serializableExtra = getIntent().getSerializableExtra("key_video_play_config");
            if (serializableExtra instanceof KsVideoPlayConfig) {
                this.mVideoPlayConfig = (KsVideoPlayConfig) serializableExtra;
            }
        }
        AdResultData adResultDataM63025d = C13579f.m63023oU().m63025d(getIntent().getIntExtra("key_ad_result_cache_idx", 0), true);
        this.mAdResultData = adResultDataM63025d;
        if (adResultDataM63025d == null) {
            return false;
        }
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultDataM63025d);
        this.mAdTemplate = adTemplateM69145r;
        this.model = new C13139b(adTemplateM69145r);
        this.mAdOpenInteractionListener.setAdTemplate(this.mAdTemplate);
        return (this.mVideoPlayConfig == null || this.mAdTemplate == null) ? false : true;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public int getLayoutId() {
        C13139b c13139b = this.model;
        if (c13139b != null && c13139b.f55681jM) {
            return C14385R.layout.ksad_activity_fullscreen_tk;
        }
        return C14385R.layout.ksad_activity_fullscreen_video_legacy;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initData() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mPageEnterTime = jElapsedRealtime;
        C13350d.m61343a(false, this.mAdTemplate, jElapsedRealtime);
        C13350d.m61365g(false, this.mAdTemplate);
        C13142c c13142c = sHashMap.get(getListenerKey(this.mAdTemplate));
        this.mInteractionListener = c13142c;
        this.mAdOpenInteractionListener.m60065a(c13142c);
        this.mAdInfo = C15136e.m69168eO(this.mAdTemplate);
        this.mScreenOrientation = this.mVideoPlayConfig.isShowLandscape() ? 1 : 0;
        this.mAdTemplate.mInitVoiceStatus = this.mVideoPlayConfig.isVideoSoundEnable() ? 2 : 1;
        initVideoPlayConfig(this.mVideoPlayConfig);
    }

    private void initVideoPlayConfig(@NonNull KsVideoPlayConfig ksVideoPlayConfig) {
        if (TextUtils.isEmpty(ksVideoPlayConfig.getShowScene())) {
            return;
        }
        this.mReportExtData = null;
        JSONObject jSONObject = new JSONObject();
        this.mReportExtData = jSONObject;
        C15548ac.putValue(jSONObject, "ext_showscene", ksVideoPlayConfig.getShowScene());
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initView() {
        this.mRootContainer = (AdBaseFrameLayout) findViewById(C14385R.id.ksad_root_container);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b
    public C13290g onCreateCallerContext() {
        long jM68833aq;
        C13290g c13290g = new C13290g(this);
        c13290g.m61062a(this.mAdResultData);
        c13290g.mPageEnterTime = this.mPageEnterTime;
        c13290g.f56631sx = false;
        c13290g.f56632sy = this.mAdOpenInteractionListener;
        c13290g.mScreenOrientation = this.mScreenOrientation;
        c13290g.mVideoPlayConfig = this.mVideoPlayConfig;
        c13290g.mReportExtData = this.mReportExtData;
        c13290g.mRootContainer = this.mRootContainer;
        c13290g.mStartRenderTime = this.mStartRenderTime;
        if (C15132a.m68802aL(this.mAdInfo)) {
            c13290g.mApkDownloadHelper = new C13609d(this.mAdTemplate, this.mReportExtData);
        }
        c13290g.f56606sB = new RewardActionBarControl(c13290g, this.mContext, this.mAdTemplate);
        c13290g.m61068b(this.mPlayEndPageListener);
        if (C15133b.m69057dk(this.mAdTemplate)) {
            c13290g.f56607sC = new C13300j(c13290g, this.mReportExtData, null);
        }
        if (C15132a.m68861bQ(this.mAdInfo)) {
            c13290g.f56605sA = new C13907a((KsAdWebView) findViewById(C14385R.id.ksad_playable_webview));
        }
        c13290g.f56619sO = false;
        if (C15132a.m68861bQ(this.mAdInfo)) {
            jM68833aq = C15132a.m68840ax(this.mAdInfo);
        } else {
            jM68833aq = C15132a.m68833aq(this.mAdInfo);
        }
        c13290g.f56646tm = jM68833aq;
        c13290g.mTimerHelper = getTimerHelper();
        c13290g.f56633sz = new C13342e(c13290g);
        return c13290g;
    }

    private C15598bx getTimerHelper() {
        if (this.mTimerHelper == null) {
            C15598bx c15598bx = new C15598bx();
            this.mTimerHelper = c15598bx;
            c15598bx.startTiming();
        }
        return this.mTimerHelper;
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b
    public Presenter onCreatePresenter() {
        getActivity();
        C13150b c13150b = new C13150b(this, this.mRootContainer, this.model, (C13290g) this.mCallerContext);
        this.mFullScreenPresenter = c13150b;
        return c13150b;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onBackPressed() {
        C13150b c13150b = this.mFullScreenPresenter;
        if ((c13150b == null || !c13150b.onBackPressed()) && this.mIsBackEnable) {
            super.onBackPressed();
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void finish() {
        super.finish();
        this.mAdOpenInteractionListener.mo59969i(false);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13774b, com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        try {
            super.onDestroy();
            this.mAdOpenInteractionListener.mo59969i(false);
            AdInfo adInfo = this.mAdInfo;
            if (adInfo != null) {
                String strM68775M = C15132a.m68775M(adInfo);
                if (!TextUtils.isEmpty(strM68775M)) {
                    C15190a.m69351cm(this.mContext.getApplicationContext()).m69383fA(strM68775M);
                }
            }
            T t = this.mCallerContext;
            if (t != 0 && ((C13290g) t).f56633sz != null && ((C13290g) t).f56633sz.m61287ls()) {
                ((C13290g) this.mCallerContext).f56633sz.m61288lt().removeInterceptor(this);
            }
            sHashMap.remove(getListenerKey(this.mAdTemplate));
            this.mInteractionListener = null;
            C13623a.m63383a(C14484e.m66910bA(this.mAdTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public String getPageName() {
        return "KsFullScreenVideoActivityProxy";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean notifyPageDismiss() {
        if (this.mPageDismissCalled) {
            return false;
        }
        this.mPageDismissCalled = true;
        if (this.mAdTemplate != null && this.mAdInfo != null) {
            long time = getTimerHelper().getTime();
            C14391c.m66332Hl().m66354Ho();
            C14552c.m67121a(this.mAdTemplate, 6, time, this.mReportExtData);
            if (C15132a.m68926cZ(this.mAdInfo) && !((C13290g) this.mCallerContext).f56604na) {
                C14552c.m67196q(this.model.getAdTemplate(), (int) Math.ceil(time / 1000.0f));
            }
        }
        return true;
    }

    @Override // com.kwad.components.offline.api.core.adlive.listener.OnAdLiveResumeInterceptor
    public boolean handledAdLiveOnResume() {
        return ((C13290g) this.mCallerContext).m61083gS();
    }
}
