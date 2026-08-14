package com.meishu.sdk.core.p1175ad.recycler;

import android.content.Context;
import android.text.TextUtils;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.C15901a;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AbstractC15975c;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.MsAdSlot;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.C16233f.a;
import com.meishu.sdk.platform.p1179ms.C16475f;
import com.meishu.sdk.platform.p1179ms.recycler.C16486c;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class RecyclerMixAdLoader extends AbstractC15975c<InterfaceC15928a> {
    private static final String TAG = "RecyclerMixAdLoader";
    private int fetchCount;
    private int fixedHeight;
    private boolean isNativeFeedUseShake;
    private boolean isVideoAutoPlay;
    private C15929b recyclerAdListenerAdapter;
    public boolean showDetail;

    public RecyclerMixAdLoader(Context context, MsAdSlot msAdSlot, RecyclerAdEventListener recyclerAdEventListener) {
        this.fetchCount = 1;
        this.isVideoAutoPlay = true;
        if (msAdSlot == null) {
            LogUtil.m71802e(TAG, "MsAdSlot is null");
            return;
        }
        this.accept_ad_width = Integer.valueOf(msAdSlot.getWidth());
        this.accept_ad_height = Integer.valueOf(msAdSlot.getHeight());
        this.showDetail = msAdSlot.getIsShowDetail();
        this.isVideoAutoPlay = msAdSlot.getIsVideoAutoPlay();
        this.fixedHeight = msAdSlot.getFixedHeight();
        this.fetchCount = msAdSlot.getFetchCount() > 0 ? msAdSlot.getFetchCount() : 1;
        this.channel = msAdSlot.getChannel();
        this.recyclerAdListenerAdapter = new C15929b(this, recyclerAdEventListener);
        init(context, msAdSlot.getPid(), this.recyclerAdListenerAdapter);
    }

    private C16486c newMeishuAdNativeWarapper(C16233f c16233f, MeishuAdInfo meishuAdInfo) {
        c16233f.setImageUrls(meishuAdInfo.getSrcUrls());
        return new C16486c(this, c16233f);
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public void clearErrorState() {
        C15929b c15929b = this.recyclerAdListenerAdapter;
        if (c15929b != null) {
            c15929b.f59791b = false;
            c15929b.f59792c = false;
        }
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public InterfaceC15986d createDelegate(SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        if (AdSdk.isTestMode) {
            this.isVideoAutoPlay = meishuAdInfo.isVideoAutoPlay();
        }
        if (sdkAdInfo != null) {
            return !TextUtils.isEmpty(sdkAdInfo.getCls()) ? C15901a.m71656a("CUSTOM").recyclerLoader(this, sdkAdInfo, meishuAdInfo) : C15901a.m71656a(sdkAdInfo.getSdk()).recyclerLoader(this, sdkAdInfo, meishuAdInfo);
        }
        return null;
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public InterfaceC15986d createMeishuAdDelegate(Context context, MeishuAdInfo meishuAdInfo) {
        C16233f.a nop = new C16233f().new a().setAppId(C16475f.m72225a().getAppId()).setWxAppId(meishuAdInfo.getWx_appid()).setScaleType(meishuAdInfo.getScale_type()).setEventUrl(meishuAdInfo.getEventUrl()).setWinUrl(meishuAdInfo.getWinUrl()).setLossUrl(meishuAdInfo.getLossUrl()).setActionDesc(meishuAdInfo.getAction_desc()).setScheme(meishuAdInfo.getScheme()).setDynamicMap(meishuAdInfo.getDynamicMap()).setFieldExport(meishuAdInfo.getFieldExport()).setAdg(meishuAdInfo.getAdg()).setAdp(meishuAdInfo.getAdp()).setDefImage(meishuAdInfo.getDefImage()).setDefaultCoord(meishuAdInfo.getDefault_coord()).setDpSign(meishuAdInfo.getDpsign()).setActExt(meishuAdInfo.getAct_ext()).setUob(meishuAdInfo.getUob()).setRs(meishuAdInfo.getRs()).setDPSIGN(meishuAdInfo.getDPSIGN()).setNativeSE(meishuAdInfo.getNative_s_e()).setLoadedTime(meishuAdInfo.getLoadedTime()).setClickType(meishuAdInfo.getClk_type()).setClkArea(meishuAdInfo.getClk_area()).setPowerIndex(meishuAdInfo.getPower_index()).setPowerIndex2(meishuAdInfo.getPower_index2()).setPowerDelay(meishuAdInfo.getPower_delay()).setPowerCount(meishuAdInfo.getPower_count()).setExpireTimestamp(meishuAdInfo.getExpire_timestamp()).setEcpm(meishuAdInfo.getEcpm()).setDClickData(meishuAdInfo.getDclk()).setActType(meishuAdInfo.getAct_type()).setExtend_up(meishuAdInfo.getExtend_up()).setExtend_down(meishuAdInfo.getExtend_down()).setExtend_left(meishuAdInfo.getExtend_left()).setExtend_right(meishuAdInfo.getExtend_right()).setExtend_interval(meishuAdInfo.getExtend_interval()).setExtend_max_count(meishuAdInfo.getExtend_max_count()).setAdType(meishuAdInfo.getAd_type()).setCBC(meishuAdInfo.getCbc()).setNOP(meishuAdInfo.getNop());
        C16233f.this.f60711y = meishuAdInfo.getVideo_duration();
        C16233f.a appIntroUrl = nop.setS_code(meishuAdInfo.getS_code()).setS_ext(meishuAdInfo.getS_ext()).setReqId(meishuAdInfo.getReq_id()).setFromId(meishuAdInfo.getFrom_id()).setDirectMarket(meishuAdInfo.getDirect_market()).setPackageName(meishuAdInfo.getPackage_name()).setPosId(meishuAdInfo.getPid()).setPermissionUrl(meishuAdInfo.getApp_permission_url()).setPermisssList(meishuAdInfo.getApp_permission()).setAppIntroUrl(meishuAdInfo.getApp_intor_url());
        C16233f.this.f60710x = meishuAdInfo.getStyle_id();
        C16233f.a aderId = appIntroUrl.setCid(meishuAdInfo.getCid()).setCat(meishuAdInfo.getCat()).setAderId(meishuAdInfo.getAder_id());
        C16233f.this.title = meishuAdInfo.getTitle();
        C16233f.this.desc = meishuAdInfo.getContent();
        C16233f.a interactionType = aderId.setInteractionType(meishuAdInfo.getTarget_type());
        C16233f.this.f60687a = meishuAdInfo.getWidth();
        C16233f.this.f60688b = meishuAdInfo.getHeight();
        C16233f.a drawing = interactionType.setDrawing(meishuAdInfo.getDrawing());
        C16233f.this.f60712z = meishuAdInfo.isVideoAutoPlay();
        C16233f.this.f60683A = meishuAdInfo.isVideoMute();
        C16233f.this.getClass();
        C16233f.a dUrl = drawing.setDUrl(meishuAdInfo.getdUrl());
        C16233f.this.appName = meishuAdInfo.getApp_name();
        C16233f.a dp_succ = dUrl.setIcon(meishuAdInfo.getIcon()).setScore(meishuAdInfo.getScore()).setDeveloper(meishuAdInfo.getDeveloper()).setAppIntro(meishuAdInfo.getApp_intro()).setAppFeature(meishuAdInfo.getApp_feature()).setPaymentTypes(meishuAdInfo.getPayment_types()).setAppSize(meishuAdInfo.getApp_size()).setAppVer(meishuAdInfo.getApp_ver()).setAppPrivacy(meishuAdInfo.getApp_privacy()).setPrivacyAgreement(meishuAdInfo.getPrivacy_agreement()).setDeepLink(meishuAdInfo.getDeep_link()).setWx_username(meishuAdInfo.getWx_username()).setWx_path(meishuAdInfo.getWx_path()).setWxStart(meishuAdInfo.getWx_start()).setWxSuccess(meishuAdInfo.getWx_succ()).setWxFail(meishuAdInfo.getWx_fail()).setMonitorUrl(meishuAdInfo.getMonitorUrl()).setResponUrl(meishuAdInfo.getResponUrl()).setClickUrl(meishuAdInfo.getClickUrl()).setDn_start(meishuAdInfo.getDn_start()).setDn_succ(meishuAdInfo.getDn_succ()).setDn_inst_start(meishuAdInfo.getDn_inst_start()).setDn_inst_succ(meishuAdInfo.getDn_inst_succ()).setDn_active(meishuAdInfo.getDn_active()).setDp_start(meishuAdInfo.getDp_start()).setDp_fail(meishuAdInfo.getDp_fail()).setDp_succ(meishuAdInfo.getDp_succ());
        C16233f.this.f60696j = meishuAdInfo.getVideo_start();
        C16233f.this.f60697k = meishuAdInfo.getVideo_one_quarter();
        C16233f.this.f60698l = meishuAdInfo.getVideo_one_half();
        C16233f.this.f60699m = meishuAdInfo.getVideo_three_quarter();
        C16233f.this.f60700n = meishuAdInfo.getVideo_complete();
        C16233f.this.f60701o = meishuAdInfo.getVideo_pause();
        C16233f.this.f60702p = meishuAdInfo.getVideo_resume();
        C16233f.this.f60703q = meishuAdInfo.getVideo_skip();
        C16233f.this.f60707u = meishuAdInfo.getVideo_close();
        C16233f.this.f60704r = meishuAdInfo.getVideo_mute();
        C16233f.this.f60705s = meishuAdInfo.getVideo_unmute();
        C16233f.this.f60706t = meishuAdInfo.getVideo_replay();
        C16233f.a packageName = dp_succ.setImageUrls(meishuAdInfo.getSrcUrls()).setVideo_cover(meishuAdInfo.getVideo_cover()).setClickid(meishuAdInfo.getClickid()).setPackageName(meishuAdInfo.getPackage_name());
        C16233f.this.f60689c = meishuAdInfo.getContent();
        C16233f.this.f60690d = meishuAdInfo.getAction_text();
        C16233f.this.iconUrl = meishuAdInfo.getIcon();
        C16233f.this.f60691e = meishuAdInfo.getIcon_title();
        C16233f.a fromLogo = packageName.setFromLogo(meishuAdInfo.getFrom_logo());
        C16233f.this.f60692f = meishuAdInfo.getFrom();
        C16233f c16233f = C16233f.this;
        int creative_type = meishuAdInfo.getCreative_type();
        c16233f.adPatternType = creative_type;
        if (creative_type == 1 || creative_type == 11 || creative_type == 12 || creative_type == 13) {
            return newMeishuAdNativeWarapper(c16233f, meishuAdInfo);
        }
        if (creative_type == 2) {
            if (meishuAdInfo.getSrcUrls() != null && meishuAdInfo.getSrcUrls().length > 0) {
                c16233f.f60693g = meishuAdInfo.getSrcUrls()[0];
            }
            return new C16486c(this, c16233f);
        }
        LogUtil.m71802e(TAG, "不支持的创意类型，类型标识为[" + creative_type + "]");
        return newMeishuAdNativeWarapper(c16233f, meishuAdInfo);
    }

    public int getAdPatternType() {
        return 200000;
    }

    public int getFetchCount() {
        return this.fetchCount;
    }

    public int getFixedHeight() {
        return this.fixedHeight;
    }

    public boolean getIsVideoAutoPlay() {
        return this.isVideoAutoPlay;
    }

    public boolean isNativeFeedUseShake() {
        return this.isNativeFeedUseShake;
    }

    public boolean isShowDetail() {
        return this.showDetail;
    }

    public void loadAd(String str) {
        HashMap map = new HashMap();
        map.put(AbstractC15975c.KEY_TOKEN, str);
        super.loadAd(map);
    }
}
