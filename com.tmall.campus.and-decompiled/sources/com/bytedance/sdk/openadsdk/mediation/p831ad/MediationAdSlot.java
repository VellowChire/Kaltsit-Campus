package com.bytedance.sdk.openadsdk.mediation.p831ad;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, 1568})
public class MediationAdSlot implements IMediationAdSlot {

    /* JADX INFO: renamed from: a */
    private boolean f52272a;

    /* JADX INFO: renamed from: dt */
    private int f52273dt;

    /* JADX INFO: renamed from: fo */
    private String f52274fo;

    /* JADX INFO: renamed from: g */
    private boolean f52275g;

    /* JADX INFO: renamed from: h */
    private float f52276h;

    /* JADX INFO: renamed from: i */
    private float f52277i;

    /* JADX INFO: renamed from: ju */
    private float f52278ju;

    /* JADX INFO: renamed from: l */
    private MediationNativeToBannerListener f52279l;

    /* JADX INFO: renamed from: lg */
    private String f52280lg;

    /* JADX INFO: renamed from: mj */
    private boolean f52281mj;

    /* JADX INFO: renamed from: qa */
    private MediationSplashRequestInfo f52282qa;

    /* JADX INFO: renamed from: t */
    private String f52283t;

    /* JADX INFO: renamed from: vf */
    private boolean f52284vf;

    /* JADX INFO: renamed from: w */
    private boolean f52285w;

    /* JADX INFO: renamed from: y */
    private Map<String, Object> f52286y;

    /* JADX INFO: renamed from: z */
    private boolean f52287z;

    private MediationAdSlot() {
        this.f52283t = "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public boolean isSplashShakeButton() {
        return this.f52284vf;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public boolean isAllowShowCloseBtn() {
        return this.f52287z;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public MediationNativeToBannerListener getMediationNativeToBannerListener() {
        return this.f52279l;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public float getShakeViewWidth() {
        return this.f52278ju;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public float getShakeViewHeight() {
        return this.f52276h;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public String getWxAppId() {
        return this.f52280lg;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public MediationSplashRequestInfo getMediationSplashRequestInfo() {
        return this.f52282qa;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public boolean isSplashPreLoad() {
        return this.f52272a;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public boolean isMuted() {
        return this.f52281mj;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public float getVolume() {
        return this.f52277i;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public boolean isUseSurfaceView() {
        return this.f52285w;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public Map<String, Object> getExtraObject() {
        return this.f52286y;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public boolean isBidNotify() {
        return this.f52275g;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public String getScenarioId() {
        return this.f52274fo;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public String getRewardName() {
        return this.f52283t;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot
    public int getRewardAmount() {
        return this.f52273dt;
    }

    @InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, 1065})
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private boolean f52288a;

        /* JADX INFO: renamed from: dt */
        private float f52289dt;

        /* JADX INFO: renamed from: fo */
        private int f52290fo;

        /* JADX INFO: renamed from: i */
        private boolean f52293i;

        /* JADX INFO: renamed from: l */
        private MediationNativeToBannerListener f52295l;

        /* JADX INFO: renamed from: lg */
        private String f52296lg;

        /* JADX INFO: renamed from: mj */
        private boolean f52297mj;

        /* JADX INFO: renamed from: qa */
        private MediationSplashRequestInfo f52298qa;

        /* JADX INFO: renamed from: t */
        private boolean f52299t;

        /* JADX INFO: renamed from: vf */
        private boolean f52300vf;

        /* JADX INFO: renamed from: y */
        private String f52302y;

        /* JADX INFO: renamed from: z */
        private boolean f52303z;

        /* JADX INFO: renamed from: w */
        private Map<String, Object> f52301w = new HashMap();

        /* JADX INFO: renamed from: g */
        private String f52291g = "";

        /* JADX INFO: renamed from: ju */
        private float f52294ju = 80.0f;

        /* JADX INFO: renamed from: h */
        private float f52292h = 80.0f;

        public Builder setSplashShakeButton(boolean z) {
            this.f52300vf = z;
            return this;
        }

        public Builder setSplashPreLoad(boolean z) {
            this.f52288a = z;
            return this;
        }

        public Builder setMuted(boolean z) {
            this.f52299t = z;
            return this;
        }

        public Builder setVolume(float f) {
            this.f52289dt = f;
            return this;
        }

        public Builder setUseSurfaceView(boolean z) {
            this.f52293i = z;
            return this;
        }

        public Builder setExtraObject(String str, Object obj) {
            Map<String, Object> map = this.f52301w;
            if (map != null) {
                map.put(str, obj);
            }
            return this;
        }

        public Builder setBidNotify(boolean z) {
            this.f52297mj = z;
            return this;
        }

        public Builder setScenarioId(String str) {
            this.f52302y = str;
            return this;
        }

        public Builder setAllowShowCloseBtn(boolean z) {
            this.f52303z = z;
            return this;
        }

        public Builder setMediationNativeToBannerListener(MediationNativeToBannerListener mediationNativeToBannerListener) {
            this.f52295l = mediationNativeToBannerListener;
            return this;
        }

        public Builder setShakeViewSize(float f, float f2) {
            this.f52294ju = f;
            this.f52292h = f2;
            return this;
        }

        public Builder setWxAppId(String str) {
            this.f52296lg = str;
            return this;
        }

        public Builder setMediationSplashRequestInfo(MediationSplashRequestInfo mediationSplashRequestInfo) {
            this.f52298qa = mediationSplashRequestInfo;
            return this;
        }

        @Deprecated
        public Builder setRewardName(String str) {
            this.f52291g = str;
            return this;
        }

        @Deprecated
        public Builder setRewardAmount(int i) {
            this.f52290fo = i;
            return this;
        }

        public MediationAdSlot build() {
            MediationAdSlot mediationAdSlot = new MediationAdSlot();
            mediationAdSlot.f52284vf = this.f52300vf;
            mediationAdSlot.f52272a = this.f52288a;
            mediationAdSlot.f52281mj = this.f52299t;
            mediationAdSlot.f52277i = this.f52289dt;
            mediationAdSlot.f52285w = this.f52293i;
            mediationAdSlot.f52286y = this.f52301w;
            mediationAdSlot.f52275g = this.f52297mj;
            mediationAdSlot.f52274fo = this.f52302y;
            mediationAdSlot.f52283t = this.f52291g;
            mediationAdSlot.f52273dt = this.f52290fo;
            mediationAdSlot.f52287z = this.f52303z;
            mediationAdSlot.f52279l = this.f52295l;
            mediationAdSlot.f52278ju = this.f52294ju;
            mediationAdSlot.f52276h = this.f52292h;
            mediationAdSlot.f52280lg = this.f52296lg;
            mediationAdSlot.f52282qa = this.f52298qa;
            return mediationAdSlot;
        }
    }
}
