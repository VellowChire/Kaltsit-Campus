package com.meishu.sdk.platform.p1179ms;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.meishu.sdk.activity.MeishuRewardH5Activity;
import com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.loader.IAdLoadListener;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenMediaListener;
import com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd;
import com.meishu.sdk.core.p1175ad.reward.InterfaceC15932a;
import com.meishu.sdk.core.p1175ad.reward.RewardAdMediaListener;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoAd;
import com.meishu.sdk.core.safe.SafeBroadcastReceiver;
import com.meishu.sdk.core.utils.C16062a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16077e1;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16084h;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.core.utils.DownloadDialogBean;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.ResultBean;
import com.meishu.sdk.core.webview.C16179o;
import com.meishu.sdk.meishu_ad.InterfaceC16223n0;
import com.meishu.sdk.meishu_ad.nativ.C16231d;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.platform.p1179ms.fullscreenvideo.C16476a;
import com.meishu.sdk.platform.p1179ms.reward.AbstractC16505a;
import com.meishu.sdk.platform.p1179ms.reward.C16506b;
import com.meishu.sdk.platform.p1179ms.splash.ShakeResult;
import com.meishu.sdk.platform.p1179ms.splash.ShakeUtil;
import java.util.Map;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.a */
/* JADX INFO: compiled from: BaseFullScreenVideoAd.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16460a extends AbstractC15902a implements RewardVideoAd, IFullScreenVideoAd {

    /* JADX INFO: renamed from: a */
    public InterfaceC16465c f61140a;

    /* JADX INFO: renamed from: b */
    public AbstractC16477g f61141b;

    /* JADX INFO: renamed from: c */
    public InteractionListener f61142c;

    /* JADX INFO: renamed from: d */
    public RewardAdMediaListener f61143d;

    /* JADX INFO: renamed from: e */
    public C16233f f61144e;

    /* JADX INFO: renamed from: f */
    public AbstractC16505a f61145f;

    /* JADX INFO: renamed from: g */
    public boolean f61146g;

    /* JADX INFO: renamed from: h */
    public boolean f61147h;

    /* JADX INFO: renamed from: i */
    public long f61148i;

    /* JADX INFO: renamed from: j */
    public long f61149j;

    /* JADX INFO: renamed from: k */
    public long f61150k;

    /* JADX INFO: renamed from: l */
    public volatile boolean f61151l;

    /* JADX INFO: renamed from: m */
    public BroadcastReceiver f61152m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f61153n;

    /* JADX INFO: renamed from: o */
    public IFullScreenMediaListener f61154o;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.a$a */
    /* JADX INFO: compiled from: BaseFullScreenVideoAd.java */
    public class a extends SafeBroadcastReceiver {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:114:0x0221 A[Catch: all -> 0x021f, TryCatch #5 {all -> 0x021f, blocks: (B:105:0x0206, B:107:0x020c, B:109:0x0214, B:114:0x0221, B:116:0x0230), top: B:155:0x0206, outer: #4 }] */
        /* JADX WARN: Type inference failed for: r10v26, types: [com.meishu.sdk.core.loader.IAdLoadListener] */
        /* JADX WARN: Type inference failed for: r10v34, types: [com.meishu.sdk.core.loader.c] */
        @Override // com.meishu.sdk.core.safe.SafeBroadcastReceiver
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo71691a(Context context, Intent intent) {
            InteractionListener interactionListener;
            try {
                if ("broadcast_onclick".equalsIgnoreCase(intent.getAction())) {
                    C16233f c16233f = C16460a.this.f61144e;
                    if (c16233f != null && c16233f.getCbc() == 0 && (interactionListener = C16460a.this.f61142c) != null) {
                        interactionListener.onAdClicked();
                    }
                    boolean booleanExtra = intent.getBooleanExtra("open_loading_page_browser", false);
                    if (C16460a.this.f61140a.mo72070a() instanceof BaseAdSlot) {
                        ((BaseAdSlot) C16460a.this.f61140a.mo72070a()).setRewardBrowserOpenLandingPage(booleanExtra);
                    }
                    int intExtra = intent.hasExtra("clk_power") ? intent.getIntExtra("clk_power", 0) : 0;
                    int intExtra2 = intent.hasExtra("clk_act_type") ? intent.getIntExtra("clk_act_type", 2) : 2;
                    if (C16460a.this.f61140a.mo72070a() instanceof BaseAdSlot) {
                        ((BaseAdSlot) C16460a.this.f61140a.mo72070a()).setClkActType(intExtra2);
                        if (intExtra >= 0) {
                            ((BaseAdSlot) C16460a.this.f61140a.mo72070a()).setClkPower(intExtra);
                        }
                    }
                    if (intent.hasExtra("shake_result")) {
                        try {
                            ((BaseAdSlot) C16460a.this.f61140a.mo72070a()).setShakeResult((ShakeResult) intent.getSerializableExtra("shake_result"));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    if (intent.hasExtra("click_reward_tmp_id")) {
                        int intExtra3 = intent.getIntExtra("click_reward_tmp_id", 0);
                        InterfaceC16465c interfaceC16465c = C16460a.this.f61140a;
                        Map<Integer, Integer> map = C16084h.f60197a;
                        if (interfaceC16465c != null) {
                            try {
                                if (interfaceC16465c.mo72070a() != null) {
                                    BaseAdSlot baseAdSlot = interfaceC16465c.mo72070a() instanceof BaseAdSlot ? (BaseAdSlot) interfaceC16465c.mo72070a() : null;
                                    if (baseAdSlot != null) {
                                        baseAdSlot.getAppendInfo().getClickExtInfo().setRewardTempId(intExtra3);
                                    }
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        InterfaceC16465c interfaceC16465c2 = C16460a.this.f61140a;
                        if (interfaceC16465c2 != null) {
                            try {
                                if (interfaceC16465c2.mo72070a() != null) {
                                    BaseAdSlot baseAdSlot2 = interfaceC16465c2.mo72070a() instanceof BaseAdSlot ? (BaseAdSlot) interfaceC16465c2.mo72070a() : null;
                                    if (baseAdSlot2 != null) {
                                        baseAdSlot2.getAppendInfo().getClickExtInfo().setWebTempId(intExtra3, false);
                                    }
                                }
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                    }
                    try {
                        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                        String[] clickUrl = C16460a.this.f61140a.mo72070a().getClickUrl();
                        for (int i = 0; i < clickUrl.length; i++) {
                            clickUrl[i] = C16088i0.m71903a(clickUrl[i], displayMetrics.widthPixels, displayMetrics.heightPixels);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    C16078f.m71862a(C16460a.this.f61140a, intExtra == 0 || intExtra >= 50);
                    return;
                }
                if ("broadcast_onreward".equalsIgnoreCase(intent.getAction())) {
                    IAdLoadListener loaderListener = C16460a.this.f61141b.getAdLoader().getLoaderListener();
                    if (loaderListener == null || !(loaderListener instanceof InterfaceC15932a)) {
                        return;
                    }
                    ((InterfaceC15932a) loaderListener).onReward(null);
                    return;
                }
                if ("broadcast_onclosed".equalsIgnoreCase(intent.getAction())) {
                    C16460a.m72216b(C16460a.this);
                    return;
                }
                if ("broadcast_on_video_complete".equalsIgnoreCase(intent.getAction())) {
                    RewardAdMediaListener rewardAdMediaListener = C16460a.this.f61143d;
                    if (rewardAdMediaListener != null) {
                        rewardAdMediaListener.onVideoCompleted();
                    }
                    IFullScreenMediaListener iFullScreenMediaListener = C16460a.this.f61154o;
                    if (iFullScreenMediaListener != null) {
                        iFullScreenMediaListener.onVideoCompleted();
                        return;
                    }
                    return;
                }
                if (!"broadcast_on_video_start".equalsIgnoreCase(intent.getAction())) {
                    if ("broadcast_on_video_pause".equalsIgnoreCase(intent.getAction())) {
                        RewardAdMediaListener rewardAdMediaListener2 = C16460a.this.f61143d;
                        if (rewardAdMediaListener2 != null) {
                            rewardAdMediaListener2.onVideoPause();
                            return;
                        }
                        return;
                    }
                    if ("broadcast_on_video_resume".equalsIgnoreCase(intent.getAction())) {
                        RewardAdMediaListener rewardAdMediaListener3 = C16460a.this.f61143d;
                        if (rewardAdMediaListener3 != null) {
                            rewardAdMediaListener3.onVideoResume();
                            return;
                        }
                        return;
                    }
                    if ("broadcast_on_video_error".equalsIgnoreCase(intent.getAction())) {
                        C16460a.this.f61149j = System.currentTimeMillis();
                        RewardAdMediaListener rewardAdMediaListener4 = C16460a.this.f61143d;
                        if (rewardAdMediaListener4 != null) {
                            rewardAdMediaListener4.onVideoError();
                        }
                        AbstractC16505a abstractC16505a = C16460a.this.f61145f;
                        if (abstractC16505a != null) {
                            abstractC16505a.onAdRenderFail("激励视频渲染失败", ErrorCodeUtil.RES_LOAD_ERROR.intValue());
                        }
                        if (C16460a.this.f61151l) {
                            LocalBroadcastManager.getInstance(context).unregisterReceiver(C16460a.this.f61152m);
                            LogUtil.m71801d("RewardVideoAdAdapter", "onVideoActivityClosed: 激励视频广告回收资源");
                            return;
                        }
                        return;
                    }
                    return;
                }
                C16460a.this.f61150k = System.currentTimeMillis();
                boolean zHasExtra = intent.hasExtra("report_exposure");
                C16233f c16233f2 = C16460a.this.f61144e;
                c16233f2.setMonitorUrl(C16088i0.m71916b(c16233f2.getMonitorUrl(), C16460a.this.f61148i + "." + C16460a.this.f61149j + "." + C16460a.this.f61150k));
                RewardAdMediaListener rewardAdMediaListener5 = C16460a.this.f61143d;
                if (rewardAdMediaListener5 != null) {
                    rewardAdMediaListener5.onVideoStart();
                }
                if (!zHasExtra) {
                    try {
                        C16460a c16460a = C16460a.this;
                        if (c16460a.f61147h || (c16460a.f61144e.getAdPatternType() != 2 && C16460a.this.f61144e.getImageUrls() != null)) {
                            C16460a.m72215a(C16460a.this);
                            if (C16460a.this.f61141b.getLoaderListener() != 0) {
                                C16460a.this.f61141b.getLoaderListener().onAdExposure();
                            }
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
                InteractionListener interactionListener2 = C16460a.this.f61142c;
                if (interactionListener2 != null) {
                    interactionListener2.onAdExposure();
                    return;
                }
                return;
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            th3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.a$b */
    /* JADX INFO: compiled from: BaseFullScreenVideoAd.java */
    public class b implements C16063a0.i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f61156a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16223n0 f61157b;

        public b(Context context, InterfaceC16223n0 interfaceC16223n0) {
            this.f61156a = context;
            this.f61157b = interfaceC16223n0;
        }

        @Override // com.meishu.sdk.core.utils.C16063a0.i
        /* JADX INFO: renamed from: a */
        public void mo71827a() {
            AbstractC16505a abstractC16505a = C16460a.this.f61145f;
            if (abstractC16505a != null) {
                abstractC16505a.onAdRenderFail("视频加载失败", ErrorCodeUtil.RES_LOAD_ERROR.intValue());
            }
        }

        @Override // com.meishu.sdk.core.utils.C16063a0.i
        public void success() {
            C16460a.this.m72218a(this.f61156a, this.f61157b);
        }
    }

    public C16460a(AbstractC16477g abstractC16477g, InterfaceC16465c interfaceC16465c, C16233f c16233f, AbstractC16505a abstractC16505a) {
        super(null, "MS");
        this.f61147h = false;
        this.f61152m = new a();
        this.f61141b = abstractC16477g;
        this.f61140a = interfaceC16465c;
        this.f61144e = c16233f;
        this.f61145f = abstractC16505a;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.meishu.sdk.core.loader.c] */
    /* JADX INFO: renamed from: a */
    public static void m72215a(C16460a c16460a) {
        c16460a.getClass();
        try {
            if (C16062a.m71811a((AdSlot) c16460a.f61144e)) {
                LogUtil.dev("RewardVideoAdAdapter", "has exp. return");
                return;
            }
            if (c16460a.f61153n) {
                return;
            }
            c16460a.f61153n = true;
            C16233f c16233f = c16460a.f61144e;
            if (c16233f != null) {
                c16233f.setHasExposed(true);
            }
            C16127v0.m71994a(c16460a.f61141b.getAdLoader().getPosId(), 3);
            String[] strArrM71916b = C16088i0.m71916b(c16460a.f61141b.f61198a.getMonitorUrl(), c16460a.f61148i + "." + c16460a.f61149j + "." + c16460a.f61150k);
            C16088i0.m71909a(strArrM71916b);
            if (strArrM71916b != null) {
                LogUtil.m71801d("RewardVideoAdAdapter", "send onAdExposure");
                for (String str : strArrM71916b) {
                    if (!TextUtils.isEmpty(str)) {
                        AbstractC16477g abstractC16477g = c16460a.f61141b;
                        C16063a0.m71815a(c16460a.f61141b.getContext(), C16088i0.m71902a(C16088i0.m71904a(str, ((C16233f) abstractC16477g.f61198a).getAct_type(), abstractC16477g instanceof C16506b ? AdType.REWARD : AdType.FULL_SCREEN_VIDEO)), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0 A[Catch: all -> 0x001c, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x0012, B:13:0x0021, B:15:0x002d, B:18:0x0035, B:20:0x003d, B:22:0x004f, B:23:0x0053, B:25:0x005f, B:27:0x0077, B:28:0x007c, B:31:0x0081, B:33:0x0087, B:36:0x008c, B:37:0x00a0, B:39:0x00a6, B:40:0x00af), top: B:46:0x0001 }] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m72219b(Context context) {
        if (this.f61146g) {
            LogUtil.m71801d("RewardVideoAdAdapter", "同一个激励视频只能展示一次");
            AbstractC16505a abstractC16505a = this.f61145f;
            if (abstractC16505a != null) {
                abstractC16505a.onAdRenderFail("同一个激励视频只能展示一次", ErrorCodeUtil.RES_LOAD_ERROR.intValue());
            }
            return;
        }
        this.f61148i = System.currentTimeMillis();
        InterfaceC16465c interfaceC16465c = this.f61140a;
        InterfaceC16223n0 interfaceC16223n0 = interfaceC16465c instanceof C16231d ? ((C16231d) interfaceC16465c).f60676h : null;
        if (interfaceC16223n0 != null) {
            T t = this.f61141b.f61198a;
            if (t instanceof C16233f) {
                C16110p1.m71953b(((C16233f) t).getEventUrl());
                this.f61146g = true;
                InterfaceC16465c interfaceC16465c2 = this.f61140a;
                if (interfaceC16465c2 instanceof C16231d) {
                    ((C16231d) interfaceC16465c2).f60680l = true;
                }
                try {
                    if (MeishuRewardH5Activity.isValid(this.f61144e.getReq_id())) {
                        this.f61147h = true;
                        m72217a(context);
                        Intent intent = new Intent();
                        intent.setClass(context, MeishuRewardH5Activity.class);
                        intent.setFlags(TTAdConstant.KEY_CLICK_AREA);
                        if (!(context instanceof Activity)) {
                            intent.addFlags(268435456);
                        }
                        context.startActivity(intent);
                        return;
                    }
                } catch (Exception unused) {
                }
                AbstractC16477g abstractC16477g = this.f61141b;
                if (abstractC16477g instanceof C16506b) {
                    m72218a(context, interfaceC16223n0);
                    return;
                }
                C16063a0.m71817a(((C16233f) abstractC16477g.f61198a).getImageUrls()[0], new b(context, interfaceC16223n0));
            } else {
                AbstractC16505a abstractC16505a2 = this.f61145f;
                if (abstractC16505a2 != null) {
                    abstractC16505a2.onAdRenderFail("视频加载失败", ErrorCodeUtil.RES_LOAD_ERROR.intValue());
                }
                LogUtil.m71802e("RewardVideoAdAdapter", "showAd: 请先加载视频");
            }
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void destroy() {
        MeishuRewardVideoPlayerActivity.clearRewardMediaView();
        this.f61140a = null;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public ResultBean getData() {
        ResultBean resultBean = new ResultBean();
        resultBean.setCid(this.f61144e.getCid());
        resultBean.setCat(this.f61144e.getCat());
        resultBean.setAderId(this.f61144e.getAder_id());
        resultBean.setFromId(this.f61144e.getFromId());
        resultBean.setDrawing(this.f61144e.getDrawing());
        resultBean.setPid(this.f61144e.getPosId());
        resultBean.setReqId(this.f61144e.getReq_id());
        resultBean.setPrice(this.f61144e.getEcpm());
        resultBean.setEcpm(String.valueOf(this.f61144e.getEcpm()));
        resultBean.setS_ext(this.f61144e.getS_ext());
        resultBean.setS_code(this.f61144e.getS_code());
        resultBean.setSdkName("MS");
        resultBean.setAdInfo(C16062a.m71810a((BaseAdSlot) this.f61144e));
        return resultBean;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public boolean isAdValid() {
        int expire_timestamp = this.f61144e.getExpire_timestamp();
        return SystemClock.uptimeMillis() - this.f61144e.getLoadedTime() < (expire_timestamp <= 0 ? 1740000L : (long) (expire_timestamp * 1000));
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.s2s.ISBidding
    public void sendLossNotification(Map map) {
        C16063a0.m71816a(this.f61141b.getContext(), this.f61144e.getLossUrl(), (Map<String, Object>) map);
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.s2s.ISBidding
    public void sendWinNotification(Map map) {
        C16063a0.m71826b(this.f61141b.getContext(), this.f61144e.getWinUrl(), map);
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public void setInteractionListener(InteractionListener interactionListener) {
        try {
            this.f61142c = interactionListener;
            this.f61140a.setInteractionListener(interactionListener);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void setMediaListener(RewardAdMediaListener rewardAdMediaListener) {
        this.f61143d = rewardAdMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void showAd() {
        try {
            m72219b(this.f61141b.getContext());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.fullscreenvideo.IFullScreenVideoAd
    public void setMediaListener(IFullScreenMediaListener iFullScreenMediaListener) {
        this.f61154o = iFullScreenMediaListener;
    }

    @Override // com.meishu.sdk.core.p1175ad.reward.RewardVideoAd
    public void showAd(Activity activity) {
        try {
            InterfaceC16465c interfaceC16465c = this.f61140a;
            if (interfaceC16465c instanceof C16231d) {
                ((C16231d) interfaceC16465c).f60678j = activity;
            }
            m72219b(activity);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72218a(Context context, InterfaceC16223n0 interfaceC16223n0) {
        try {
            C16233f c16233f = (C16233f) this.f61141b.f61198a;
            int i = context.getResources().getConfiguration().orientation;
            Intent intent = new Intent();
            intent.setClass(context, MeishuRewardVideoPlayerActivity.class);
            intent.setFlags(TTAdConstant.KEY_CLICK_AREA);
            intent.putExtra(MeishuRewardVideoPlayerActivity.orientation_key, i);
            intent.putExtra(MeishuRewardVideoPlayerActivity.local_ad_id_key, this.f61141b.f61198a.hashCode() + "");
            ShakeUtil.getInstance().m72286a(c16233f.getPosId(), c16233f.getLoadedTime(), c16233f.getDclk());
            if (c16233f.getAdPatternType() != 2 && c16233f.getImageUrls() != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Image_src, c16233f.getImageUrls()[0]);
            }
            String[] strArr = c16233f.f60696j;
            if (strArr != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Video_start_key, strArr);
            }
            String[] strArr2 = c16233f.f60697k;
            if (strArr2 != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Video_one_quarter_key, strArr2);
            }
            String[] strArr3 = c16233f.f60698l;
            if (strArr3 != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Video_one_half_key, strArr3);
            }
            String[] strArr4 = c16233f.f60699m;
            if (strArr4 != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Video_three_quarter_key, strArr4);
            }
            String[] strArr5 = c16233f.f60700n;
            if (strArr5 != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Video_complete_key, strArr5);
            }
            String[] strArr6 = c16233f.f60701o;
            if (strArr6 != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Video_pause_key, strArr6);
            }
            String[] strArr7 = c16233f.f60702p;
            if (strArr7 != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Video_resume_key, strArr7);
            }
            String[] strArr8 = c16233f.f60704r;
            if (strArr8 != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Video_mute_key, strArr8);
            }
            String[] strArr9 = c16233f.f60705s;
            if (strArr9 != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Video_unmute_key, strArr9);
            }
            if (c16233f.getVideo_cover() != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Video_cover, c16233f.getVideo_cover());
            }
            String str = c16233f.f60694h;
            if (str != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Video_endcover, str);
            }
            long j = c16233f.f60695i;
            if (j != 0) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Video_keep_time, j);
            }
            if (!TextUtils.isEmpty(c16233f.title)) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Ad_title, c16233f.title);
            }
            if (!TextUtils.isEmpty(c16233f.desc)) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Ad_content, c16233f.desc);
            }
            if (!TextUtils.isEmpty(c16233f.getFromLogo())) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.From_logo, c16233f.getFromLogo());
            }
            String str2 = c16233f.iconUrl;
            if (str2 != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Ad_icon_url, str2);
            }
            if (c16233f.getEventUrl() != null) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Event_url, c16233f.getEventUrl());
            }
            String str3 = c16233f.f60690d;
            if (TextUtils.isEmpty(str3)) {
                if (c16233f.getInteractionType() == 0) {
                    str3 = "查看详情";
                } else {
                    str3 = "点击下载";
                }
            }
            intent.putExtra(MeishuRewardVideoPlayerActivity.Action_text, str3);
            intent.putExtra(MeishuRewardVideoPlayerActivity.Clickable_range, c16233f.f60708v);
            intent.putExtra(MeishuRewardVideoPlayerActivity.Close_btn, c16233f.f60709w);
            intent.putExtra(MeishuRewardVideoPlayerActivity.Clk_type, c16233f.getAct_type());
            intent.putExtra(MeishuRewardVideoPlayerActivity.Power_index, c16233f.getPower_index());
            intent.putExtra(MeishuRewardVideoPlayerActivity.Power_index2, c16233f.getPower_index2());
            intent.putExtra(MeishuRewardVideoPlayerActivity.Power_count, c16233f.getPower_count());
            intent.putExtra(MeishuRewardVideoPlayerActivity.Power_delay, c16233f.getPower_delay());
            intent.putExtra(MeishuRewardVideoPlayerActivity.Interaction_type, c16233f.getInteractionType());
            AbstractC16477g abstractC16477g = this.f61141b;
            if (abstractC16477g instanceof C16506b) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Ad_type, AdType.REWARD.value());
                if (C16077e1.m71849b(context) && C16179o.m72063a(c16233f.getWebTempUrl()) && c16233f.getWebTempId() > 0) {
                    intent.putExtra(MeishuRewardVideoPlayerActivity.Web_temp_url, c16233f.getWebTempUrl());
                    intent.putExtra(MeishuRewardVideoPlayerActivity.Web_temp_id, c16233f.getWebTempId());
                }
                if (C16077e1.m71848a(context, c16233f)) {
                    intent.putExtra(MeishuRewardVideoPlayerActivity.Reward_tmp_url, c16233f.getReward_tmp_url());
                    intent.putExtra(MeishuRewardVideoPlayerActivity.Reward_tmp_type, c16233f.getReward_tmp_type());
                    intent.putExtra(MeishuRewardVideoPlayerActivity.Reward_tmp_time, c16233f.getReward_tmp_time());
                    intent.putExtra(MeishuRewardVideoPlayerActivity.Reward_tmp_id, c16233f.getRewardTmpId());
                }
            } else if (abstractC16477g instanceof C16476a) {
                intent.putExtra(MeishuRewardVideoPlayerActivity.Ad_type, AdType.FULL_SCREEN_VIDEO.value());
            }
            InterfaceC16465c interfaceC16465c = this.f61140a;
            if (interfaceC16465c instanceof C16231d) {
                MeishuRewardVideoPlayerActivity.setVideoMute(((C16231d) interfaceC16465c).f60679k);
            }
            MeishuRewardVideoPlayerActivity.setFullScreenAd(this.f61140a);
            DownloadDialogBean downloadDialogBean = new DownloadDialogBean();
            downloadDialogBean.setApp_name(c16233f.getAppName());
            downloadDialogBean.setApp_feature(c16233f.getApp_feature());
            downloadDialogBean.setApp_intro(c16233f.getApp_intro());
            downloadDialogBean.setApp_privacy(c16233f.getApp_privacy());
            downloadDialogBean.setApp_size(c16233f.getApp_size());
            downloadDialogBean.setDeveloper(c16233f.getDeveloper());
            downloadDialogBean.setPayment_types(c16233f.getPayment_types());
            downloadDialogBean.setApp_permission(c16233f.getApp_permission());
            downloadDialogBean.setApp_permission_url(c16233f.getApp_permission_url());
            downloadDialogBean.setApp_intor_url(c16233f.getApp_intor_url());
            downloadDialogBean.setApp_private_agreement(c16233f.getPrivacy_agreement());
            MeishuRewardVideoPlayerActivity.setDownloadDialogBean(downloadDialogBean);
            m72217a(context);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            MeishuRewardVideoPlayerActivity.setMediaView(interfaceC16223n0);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            AbstractC16505a abstractC16505a = this.f61145f;
            if (abstractC16505a != null) {
                abstractC16505a.onAdRenderFail("视频加载失败", ErrorCodeUtil.RES_LOAD_ERROR.intValue());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.meishu.sdk.core.loader.c] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.meishu.sdk.core.loader.c] */
    /* JADX INFO: renamed from: b */
    public static void m72216b(C16460a c16460a) {
        if (c16460a.f61151l) {
            LocalBroadcastManager.getInstance(c16460a.f61141b.getContext()).unregisterReceiver(c16460a.f61152m);
            LogUtil.m71801d("RewardVideoAdAdapter", "onVideoActivityClosed: 激励视频广告回收资源");
        }
        if (c16460a.f61141b.getAdLoader().getLoaderListener() != null) {
            c16460a.f61141b.getAdLoader().getLoaderListener().onAdClosed();
        }
        InteractionListener interactionListener = c16460a.f61142c;
        if (interactionListener != null) {
            interactionListener.onAdClosed();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72217a(Context context) {
        try {
            this.f61151l = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("broadcast_onclick");
            intentFilter.addAction("broadcast_onreward");
            intentFilter.addAction("broadcast_onclosed");
            intentFilter.addAction("broadcast_on_video_complete");
            LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(context);
            intentFilter.addAction("broadcast_on_video_start");
            intentFilter.addAction("broadcast_on_video_pause");
            intentFilter.addAction("broadcast_on_video_resume");
            intentFilter.addAction("broadcast_on_video_error");
            localBroadcastManager.registerReceiver(this.f61152m, intentFilter);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
