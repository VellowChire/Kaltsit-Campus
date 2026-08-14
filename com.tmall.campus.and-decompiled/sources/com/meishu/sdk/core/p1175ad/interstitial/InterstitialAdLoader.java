package com.meishu.sdk.core.p1175ad.interstitial;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.meishu.sdk.core.C15901a;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AbstractC15975c;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.MsAdSlot;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.interstitial.C16206b;
import com.meishu.sdk.meishu_ad.interstitial.C16206b.a;
import com.meishu.sdk.platform.p1179ms.C16475f;
import com.meishu.sdk.platform.p1179ms.interstitial.C16479b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class InterstitialAdLoader extends AbstractC15975c<InterfaceC15919b> {
    public static final String KEY_HEIGHT = "KEY_HEIGHT";
    public static final String KEY_WIDTH = "KEY_WIDTH";
    private static final String TAG = "InterstitialAdLoader";
    private C15918a insterstitialAdListenerAdapter;
    private boolean isClickToClose;
    private boolean isVideoAutoPlay;

    public InterstitialAdLoader(Activity activity, MsAdSlot msAdSlot, InterstitialAdEventListener interstitialAdEventListener) {
        if (msAdSlot == null) {
            LogUtil.m71802e(TAG, "MsAdSlot is null");
            return;
        }
        this.accept_ad_width = Integer.valueOf(msAdSlot.getWidth());
        this.accept_ad_height = Integer.valueOf(msAdSlot.getHeight());
        this.isClickToClose = msAdSlot.getIsClickToClose();
        this.isVideoAutoPlay = msAdSlot.getIsVideoAutoPlay();
        this.channel = msAdSlot.getChannel();
        this.insterstitialAdListenerAdapter = new C15918a(this, interstitialAdEventListener);
        init(activity, msAdSlot.getPid(), this.insterstitialAdListenerAdapter);
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public void clearErrorState() {
        C15918a c15918a = this.insterstitialAdListenerAdapter;
        if (c15918a != null) {
            c15918a.f59783b = false;
            c15918a.f59784c = false;
        }
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public InterfaceC15986d createDelegate(SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        if (sdkAdInfo != null) {
            return !TextUtils.isEmpty(sdkAdInfo.getCls()) ? C15901a.m71656a("CUSTOM").interstitialLoader(this, sdkAdInfo, meishuAdInfo) : C15901a.m71656a(sdkAdInfo.getSdk()).interstitialLoader(this, sdkAdInfo, meishuAdInfo);
        }
        return null;
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public InterfaceC15986d createMeishuAdDelegate(Context context, MeishuAdInfo meishuAdInfo) {
        C16206b.a interactionType = new C16206b().new a().setAppId(C16475f.m72225a().getAppId()).setWxAppId(meishuAdInfo.getWx_appid()).setScaleType(meishuAdInfo.getScale_type()).setEventUrl(meishuAdInfo.getEventUrl()).setWinUrl(meishuAdInfo.getWinUrl()).setLossUrl(meishuAdInfo.getLossUrl()).setActionDesc(meishuAdInfo.getAction_desc()).setScheme(meishuAdInfo.getScheme()).setVideo_cover(meishuAdInfo.getVideo_cover()).setDynamicMap(meishuAdInfo.getDynamicMap()).setFieldExport(meishuAdInfo.getFieldExport()).setAdg(meishuAdInfo.getAdg()).setAdp(meishuAdInfo.getAdp()).setDefImage(meishuAdInfo.getDefImage()).setDefaultCoord(meishuAdInfo.getDefault_coord()).setDpSign(meishuAdInfo.getDpsign()).setActExt(meishuAdInfo.getAct_ext()).setUob(meishuAdInfo.getUob()).setRs(meishuAdInfo.getRs()).setDPSIGN(meishuAdInfo.getDPSIGN()).setLoadedTime(meishuAdInfo.getLoadedTime()).setClickType(meishuAdInfo.getClk_type()).setClkArea(meishuAdInfo.getClk_area()).setPowerIndex(meishuAdInfo.getPower_index()).setPowerIndex2(meishuAdInfo.getPower_index2()).setPowerDelay(meishuAdInfo.getPower_delay()).setPowerCount(meishuAdInfo.getPower_count()).setExpireTimestamp(meishuAdInfo.getExpire_timestamp()).setEcpm(meishuAdInfo.getEcpm()).setDClickData(meishuAdInfo.getDclk()).setActType(meishuAdInfo.getAct_type()).setAdType(meishuAdInfo.getAd_type()).setCBC(meishuAdInfo.getCbc()).setNOP(meishuAdInfo.getNop()).setS_code(meishuAdInfo.getS_code()).setS_ext(meishuAdInfo.getS_ext()).setReqId(meishuAdInfo.getReq_id()).setFromId(meishuAdInfo.getFrom_id()).setDirectMarket(meishuAdInfo.getDirect_market()).setPackageName(meishuAdInfo.getPackage_name()).setPosId(meishuAdInfo.getPid()).setPermissionUrl(meishuAdInfo.getApp_permission_url()).setPermisssList(meishuAdInfo.getApp_permission()).setAppIntroUrl(meishuAdInfo.getApp_intor_url()).setCid(meishuAdInfo.getCid()).setCat(meishuAdInfo.getCat()).setAderId(meishuAdInfo.getAder_id()).setImageUrls(meishuAdInfo.getSrcUrls()).setInteractionType(meishuAdInfo.getTarget_type());
        meishuAdInfo.getWidth();
        C16206b.this.getClass();
        meishuAdInfo.getHeight();
        C16206b.this.getClass();
        meishuAdInfo.getInsert_style();
        C16206b.this.getClass();
        C16206b.a errorUrl = interactionType.setDUrl(meishuAdInfo.getdUrl()).setAppName(meishuAdInfo.getApp_name()).setIcon(meishuAdInfo.getIcon()).setScore(meishuAdInfo.getScore()).setDeveloper(meishuAdInfo.getDeveloper()).setAppIntro(meishuAdInfo.getApp_intro()).setAppFeature(meishuAdInfo.getApp_feature()).setPaymentTypes(meishuAdInfo.getPayment_types()).setAppSize(meishuAdInfo.getApp_size()).setAppVer(meishuAdInfo.getApp_ver()).setAppPrivacy(meishuAdInfo.getApp_privacy()).setPrivacyAgreement(meishuAdInfo.getPrivacy_agreement()).setDeepLink(meishuAdInfo.getDeep_link()).setWx_username(meishuAdInfo.getWx_username()).setWx_path(meishuAdInfo.getWx_path()).setWxStart(meishuAdInfo.getWx_start()).setWxSuccess(meishuAdInfo.getWx_succ()).setWxFail(meishuAdInfo.getWx_fail()).setMonitorUrl(meishuAdInfo.getMonitorUrl()).setResponUrl(meishuAdInfo.getResponUrl()).setClickUrl(meishuAdInfo.getClickUrl()).setDn_start(meishuAdInfo.getDn_start()).setDn_succ(meishuAdInfo.getDn_succ()).setDn_inst_start(meishuAdInfo.getDn_inst_start()).setDn_inst_succ(meishuAdInfo.getDn_inst_succ()).setDn_active(meishuAdInfo.getDn_active()).setDp_start(meishuAdInfo.getDp_start()).setDp_fail(meishuAdInfo.getDp_fail()).setDp_succ(meishuAdInfo.getDp_succ()).setClickid(meishuAdInfo.getClickid()).setFromLogo(meishuAdInfo.getFrom_logo()).setDrawing(meishuAdInfo.getDrawing()).setAdPatternType(meishuAdInfo.getCreative_type()).setErrorUrl(meishuAdInfo.getErrorUrl());
        meishuAdInfo.getAction_text();
        C16206b.this.getClass();
        C16206b.this.f60543a = meishuAdInfo.getTitle();
        return new C16479b(this, C16206b.this);
    }

    public boolean getIsClickToClose() {
        return this.isClickToClose;
    }

    public boolean getIsVideoAutoPlay() {
        return this.isVideoAutoPlay;
    }

    public void loadAd(float f, float f2) {
        HashMap map = new HashMap();
        map.put("KEY_WIDTH", Float.valueOf(f));
        map.put("KEY_HEIGHT", Float.valueOf(f2));
        loadAd(map);
    }

    public void loadAd(String str) {
        HashMap map = new HashMap();
        map.put(AbstractC15975c.KEY_TOKEN, str);
        super.loadAd(map);
    }
}
