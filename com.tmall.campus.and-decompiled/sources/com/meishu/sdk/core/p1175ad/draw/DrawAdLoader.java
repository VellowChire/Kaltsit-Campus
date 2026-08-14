package com.meishu.sdk.core.p1175ad.draw;

import android.content.Context;
import android.text.TextUtils;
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
import com.meishu.sdk.platform.p1179ms.draw.C16473g;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class DrawAdLoader extends AbstractC15975c<InterfaceC15908a> {
    private static final String TAG = "DrawAdLoader";
    private C15909b drawAdListenerAdapter;

    public DrawAdLoader(Context context, MsAdSlot msAdSlot, DrawAdEventListener drawAdEventListener) {
        if (msAdSlot == null) {
            LogUtil.m71802e(TAG, "MsAdSlot is null");
            return;
        }
        this.accept_ad_width = Integer.valueOf(msAdSlot.getWidth());
        this.accept_ad_height = Integer.valueOf(msAdSlot.getHeight());
        this.channel = msAdSlot.getChannel();
        this.drawAdListenerAdapter = new C15909b(this, drawAdEventListener);
        init(context, msAdSlot.getPid(), this.drawAdListenerAdapter);
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public void clearErrorState() {
        C15909b c15909b = this.drawAdListenerAdapter;
        if (c15909b != null) {
            c15909b.f59777b = false;
            c15909b.f59778c = false;
        }
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public InterfaceC15986d createDelegate(SdkAdInfo sdkAdInfo, MeishuAdInfo meishuAdInfo) {
        if (sdkAdInfo != null) {
            return !TextUtils.isEmpty(sdkAdInfo.getCls()) ? C15901a.m71656a("CUSTOM").drawLoader(this, sdkAdInfo, meishuAdInfo) : C15901a.m71656a(sdkAdInfo.getSdk()).drawLoader(this, sdkAdInfo, meishuAdInfo);
        }
        return null;
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public InterfaceC15986d createMeishuAdDelegate(Context context, MeishuAdInfo meishuAdInfo) {
        C16233f.a aderId = new C16233f().new a().setAppId(C16475f.m72225a().getAppId()).setWxAppId(meishuAdInfo.getWx_appid()).setScaleType(meishuAdInfo.getScale_type()).setEventUrl(meishuAdInfo.getEventUrl()).setWinUrl(meishuAdInfo.getWinUrl()).setLossUrl(meishuAdInfo.getLossUrl()).setActionDesc(meishuAdInfo.getAction_desc()).setScheme(meishuAdInfo.getScheme()).setDynamicMap(meishuAdInfo.getDynamicMap()).setFieldExport(meishuAdInfo.getFieldExport()).setAdg(meishuAdInfo.getAdg()).setAdp(meishuAdInfo.getAdp()).setDefImage(meishuAdInfo.getDefImage()).setDefaultCoord(meishuAdInfo.getDefault_coord()).setDpSign(meishuAdInfo.getDpsign()).setActExt(meishuAdInfo.getAct_ext()).setUob(meishuAdInfo.getUob()).setRs(meishuAdInfo.getRs()).setDPSIGN(meishuAdInfo.getDPSIGN()).setLoadedTime(meishuAdInfo.getLoadedTime()).setClickType(meishuAdInfo.getClk_type()).setClkArea(meishuAdInfo.getClk_area()).setPowerIndex(meishuAdInfo.getPower_index()).setPowerIndex2(meishuAdInfo.getPower_index2()).setExpireTimestamp(meishuAdInfo.getExpire_timestamp()).setEcpm(meishuAdInfo.getEcpm()).setDClickData(meishuAdInfo.getDclk()).setActType(meishuAdInfo.getAct_type()).setAdType(meishuAdInfo.getAd_type()).setCBC(meishuAdInfo.getCbc()).setNOP(meishuAdInfo.getNop()).setS_code(meishuAdInfo.getS_code()).setS_ext(meishuAdInfo.getS_ext()).setReqId(meishuAdInfo.getReq_id()).setFromId(meishuAdInfo.getFrom_id()).setDirectMarket(meishuAdInfo.getDirect_market()).setPackageName(meishuAdInfo.getPackage_name()).setPosId(meishuAdInfo.getPid()).setPermissionUrl(meishuAdInfo.getApp_permission_url()).setPermisssList(meishuAdInfo.getApp_permission()).setAppIntroUrl(meishuAdInfo.getApp_intor_url()).setCid(meishuAdInfo.getCid()).setCat(meishuAdInfo.getCat()).setAderId(meishuAdInfo.getAder_id());
        C16233f.this.title = meishuAdInfo.getTitle();
        C16233f.this.desc = meishuAdInfo.getContent();
        C16233f.a interactionType = aderId.setInteractionType(meishuAdInfo.getTarget_type());
        C16233f.this.f60687a = meishuAdInfo.getWidth();
        C16233f.this.f60688b = meishuAdInfo.getHeight();
        C16233f.a dUrl = interactionType.setDUrl(meishuAdInfo.getdUrl());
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
        C16233f.a adPatternType = dp_succ.setImageUrls(meishuAdInfo.getSrcUrls()).setVideo_cover(meishuAdInfo.getVideo_cover()).setClickid(meishuAdInfo.getClickid()).setAdPatternType(meishuAdInfo.getCreative_type());
        C16233f.this.f60690d = meishuAdInfo.getAction_text();
        C16233f.a fromLogo = adPatternType.setFromLogo(meishuAdInfo.getFrom_logo());
        C16233f.this.f60689c = meishuAdInfo.getContent();
        C16233f c16233f = C16233f.this;
        int creative_type = meishuAdInfo.getCreative_type();
        if (creative_type == 2 && meishuAdInfo.getSrcUrls() != null && meishuAdInfo.getSrcUrls().length > 0) {
            c16233f.f60693g = meishuAdInfo.getSrcUrls()[0];
        }
        if (creative_type == 1) {
            c16233f.setImageUrls(meishuAdInfo.getSrcUrls());
        } else if (creative_type == 2 && meishuAdInfo.getSrcUrls() != null && meishuAdInfo.getSrcUrls().length > 0) {
            c16233f.f60693g = meishuAdInfo.getSrcUrls()[0];
        }
        return new C16473g(this, c16233f);
    }

    public void loadAd(String str) {
        HashMap map = new HashMap();
        map.put(AbstractC15975c.KEY_TOKEN, str);
        super.loadAd(map);
    }
}
