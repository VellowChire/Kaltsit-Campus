package com.meishu.sdk.core.p1175ad;

import android.content.Context;
import com.meishu.sdk.activity.MeishuRewardH5Activity;
import com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.loader.AbstractC15975c;
import com.meishu.sdk.core.loader.IAdLoadListener;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.C16233f.a;
import com.meishu.sdk.platform.p1179ms.C16475f;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.b */
/* JADX INFO: compiled from: BaseFullScreenVideoAdLoader.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15903b<T extends IAdLoadListener> extends AbstractC15975c<T> {
    private static final String TAG = "BaseFullScreenVideoAdLoader";
    private boolean isMute;
    private ArrayList<String> mediaViewIdList = new ArrayList<>();

    public void addRewardMediaViewLocalId(String str) {
        this.mediaViewIdList.add(str);
    }

    @Override // com.meishu.sdk.core.loader.AbstractC15975c
    public InterfaceC15986d createMeishuAdDelegate(Context context, MeishuAdInfo meishuAdInfo) {
        C16233f.a aderId = new C16233f().new a().setAppId(C16475f.m72225a().getAppId()).setWxAppId(meishuAdInfo.getWx_appid()).setScaleType(meishuAdInfo.getScale_type()).setEventUrl(meishuAdInfo.getEventUrl()).setWinUrl(meishuAdInfo.getWinUrl()).setLossUrl(meishuAdInfo.getLossUrl()).setActionDesc(meishuAdInfo.getAction_desc()).setScheme(meishuAdInfo.getScheme()).setDynamicMap(meishuAdInfo.getDynamicMap()).setFieldExport(meishuAdInfo.getFieldExport()).setAdg(meishuAdInfo.getAdg()).setAdp(meishuAdInfo.getAdp()).setDefImage(meishuAdInfo.getDefImage()).setDefaultCoord(meishuAdInfo.getDefault_coord()).setDpSign(meishuAdInfo.getDpsign()).setActExt(meishuAdInfo.getAct_ext()).setUob(meishuAdInfo.getUob()).setRs(meishuAdInfo.getRs()).setDPSIGN(meishuAdInfo.getDPSIGN()).setRewardTmpUrl(meishuAdInfo.getReward_tmp_url()).setRewardTmpType(meishuAdInfo.getReward_tmp_type()).setRewardTmpTime(meishuAdInfo.getReward_tmp_time()).setRewardTmpId(meishuAdInfo.getRewardTmpId()).setLoadedTime(meishuAdInfo.getLoadedTime()).setClickType(meishuAdInfo.getClk_type()).setPowerCount(meishuAdInfo.getPower_count()).setPowerDelay(meishuAdInfo.getPower_delay()).setClkArea(meishuAdInfo.getClk_area()).setPowerIndex(meishuAdInfo.getPower_index()).setPowerIndex2(meishuAdInfo.getPower_index2()).setExpireTimestamp(meishuAdInfo.getExpire_timestamp()).setEcpm(meishuAdInfo.getEcpm()).setDClickData(meishuAdInfo.getDclk()).setActType(meishuAdInfo.getAct_type()).setAdType(meishuAdInfo.getAd_type()).setCBC(meishuAdInfo.getCbc()).setNOP(meishuAdInfo.getNop()).setS_code(meishuAdInfo.getS_code()).setS_ext(meishuAdInfo.getS_ext()).setReqId(meishuAdInfo.getReq_id()).setFromId(meishuAdInfo.getFrom_id()).setDirectMarket(meishuAdInfo.getDirect_market()).setPackageName(meishuAdInfo.getPackage_name()).setPosId(meishuAdInfo.getPid()).setPermissionUrl(meishuAdInfo.getApp_permission_url()).setPermisssList(meishuAdInfo.getApp_permission()).setAppIntroUrl(meishuAdInfo.getApp_intor_url()).setCid(meishuAdInfo.getCid()).setCat(meishuAdInfo.getCat()).setAderId(meishuAdInfo.getAder_id());
        C16233f.this.title = meishuAdInfo.getTitle();
        C16233f.this.desc = meishuAdInfo.getContent();
        C16233f.this.iconUrl = meishuAdInfo.getIcon();
        C16233f.a interactionType = aderId.setInteractionType(meishuAdInfo.getTarget_type());
        C16233f.this.f60687a = meishuAdInfo.getWidth();
        C16233f.this.f60688b = meishuAdInfo.getHeight();
        C16233f.a video_cover = interactionType.setDUrl(meishuAdInfo.getdUrl()).setVideo_cover(meishuAdInfo.getVideo_cover());
        C16233f.this.f60694h = meishuAdInfo.getVideo_endcover();
        C16233f.this.f60695i = meishuAdInfo.getVideo_keep_time();
        C16233f.this.appName = meishuAdInfo.getApp_name();
        C16233f.a dp_succ = video_cover.setIcon(meishuAdInfo.getIcon()).setScore(meishuAdInfo.getScore()).setDeveloper(meishuAdInfo.getDeveloper()).setAppIntro(meishuAdInfo.getApp_intro()).setAppFeature(meishuAdInfo.getApp_feature()).setPaymentTypes(meishuAdInfo.getPayment_types()).setAppSize(meishuAdInfo.getApp_size()).setAppVer(meishuAdInfo.getApp_ver()).setAppPrivacy(meishuAdInfo.getApp_privacy()).setPrivacyAgreement(meishuAdInfo.getPrivacy_agreement()).setDeepLink(meishuAdInfo.getDeep_link()).setWx_username(meishuAdInfo.getWx_username()).setWx_path(meishuAdInfo.getWx_path()).setWxStart(meishuAdInfo.getWx_start()).setWxSuccess(meishuAdInfo.getWx_succ()).setWxFail(meishuAdInfo.getWx_fail()).setMonitorUrl(meishuAdInfo.getMonitorUrl()).setResponUrl(meishuAdInfo.getResponUrl()).setClickUrl(meishuAdInfo.getClickUrl()).setDn_start(meishuAdInfo.getDn_start()).setDn_succ(meishuAdInfo.getDn_succ()).setDn_inst_start(meishuAdInfo.getDn_inst_start()).setDn_inst_succ(meishuAdInfo.getDn_inst_succ()).setDn_active(meishuAdInfo.getDn_active()).setDp_start(meishuAdInfo.getDp_start()).setDp_fail(meishuAdInfo.getDp_fail()).setDp_succ(meishuAdInfo.getDp_succ());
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
        C16233f.a clickid = dp_succ.setImageUrls(meishuAdInfo.getSrcUrls()).setClickid(meishuAdInfo.getClickid());
        C16233f.this.f60690d = meishuAdInfo.getAction_text();
        C16233f.a drawing = clickid.setFromLogo(meishuAdInfo.getFrom_logo()).setDrawing(meishuAdInfo.getDrawing());
        C16233f.this.f60708v = meishuAdInfo.getClickable_range();
        C16233f.this.f60709w = meishuAdInfo.getClose_btn();
        C16233f.this.f60689c = meishuAdInfo.getContent();
        C16233f.a errorUrl = drawing.setErrorUrl(meishuAdInfo.getErrorUrl());
        C16233f.this.title = meishuAdInfo.getTitle();
        C16233f.this.desc = meishuAdInfo.getContent();
        C16233f.this.iconUrl = meishuAdInfo.getIcon();
        C16233f c16233f = C16233f.this;
        int creative_type = meishuAdInfo.getCreative_type();
        c16233f.adPatternType = creative_type;
        if (creative_type != 2) {
            c16233f.setImageUrls(meishuAdInfo.getSrcUrls());
            return createMeishuAdDelegateInternal(c16233f);
        }
        if (meishuAdInfo.getSrcUrls() != null && meishuAdInfo.getSrcUrls().length > 0) {
            c16233f.f60693g = meishuAdInfo.getSrcUrls()[0];
        }
        return createMeishuAdDelegateInternal(c16233f);
    }

    public abstract InterfaceC15986d createMeishuAdDelegateInternal(C16233f c16233f);

    @Override // com.meishu.sdk.core.loader.AbstractC15975c, com.meishu.sdk.core.loader.IAdLoader
    public void destroy() {
        MeishuRewardVideoPlayerActivity.clearRewardMediaView();
        MeishuRewardH5Activity.clear();
    }

    public boolean getVideoIsMute() {
        return this.isMute;
    }

    public void setVideoIsMute(boolean z) {
        this.isMute = z;
    }
}
