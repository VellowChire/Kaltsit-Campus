package com.bytedance.sdk.openadsdk.mediation.p831ad;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, SecExceptionCode.SEC_ERROR_SECURITYBODY_ZIP_FAILED})
public class MediationViewBinder implements IMediationViewBinder {
    public final int callToActionId;
    public final int decriptionTextId;
    public final Map<String, Integer> extras;
    public final int groupImage1Id;
    public final int groupImage2Id;
    public final int groupImage3Id;
    public final int iconImageId;
    public final int layoutId;
    public final int logoLayoutId;
    public final int mainImageId;
    public final int mediaViewId;
    public final int shakeViewContainerId;
    public final int sourceId;
    public final int titleId;

    @InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, 1562})
    public static class Builder {

        /* JADX INFO: renamed from: a */
        protected int f52318a;

        /* JADX INFO: renamed from: dt */
        protected int f52319dt;

        /* JADX INFO: renamed from: fo */
        protected int f52320fo;

        /* JADX INFO: renamed from: g */
        protected int f52321g;

        /* JADX INFO: renamed from: h */
        protected Map<String, Integer> f52322h;

        /* JADX INFO: renamed from: i */
        protected int f52323i;

        /* JADX INFO: renamed from: ju */
        protected int f52324ju;

        /* JADX INFO: renamed from: l */
        protected int f52325l;

        /* JADX INFO: renamed from: mj */
        protected int f52326mj;

        /* JADX INFO: renamed from: t */
        protected int f52327t;

        /* JADX INFO: renamed from: vf */
        protected int f52328vf;

        /* JADX INFO: renamed from: w */
        protected int f52329w;

        /* JADX INFO: renamed from: y */
        protected int f52330y;

        /* JADX INFO: renamed from: z */
        protected int f52331z;

        public Builder(int i) {
            this.f52322h = Collections.emptyMap();
            this.f52328vf = i;
            this.f52322h = new HashMap();
        }

        public Builder titleId(int i) {
            this.f52318a = i;
            return this;
        }

        public Builder logoLayoutId(int i) {
            this.f52321g = i;
            return this;
        }

        public Builder groupImage1Id(int i) {
            this.f52320fo = i;
            return this;
        }

        public Builder groupImage2Id(int i) {
            this.f52331z = i;
            return this;
        }

        public Builder groupImage3Id(int i) {
            this.f52325l = i;
            return this;
        }

        public Builder mainImageId(int i) {
            this.f52329w = i;
            return this;
        }

        public Builder sourceId(int i) {
            this.f52330y = i;
            return this;
        }

        public Builder mediaViewIdId(int i) {
            this.f52326mj = i;
            return this;
        }

        public Builder descriptionTextId(int i) {
            this.f52327t = i;
            return this;
        }

        public Builder callToActionId(int i) {
            this.f52319dt = i;
            return this;
        }

        public Builder iconImageId(int i) {
            this.f52323i = i;
            return this;
        }

        public Builder addExtras(Map<String, Integer> map) {
            this.f52322h = new HashMap(map);
            return this;
        }

        public Builder addExtra(String str, int i) {
            this.f52322h.put(str, Integer.valueOf(i));
            return this;
        }

        public Builder shakeViewContainerId(int i) {
            this.f52324ju = i;
            return this;
        }

        public MediationViewBinder build() {
            return new MediationViewBinder(this);
        }
    }

    public MediationViewBinder(Builder builder) {
        this.layoutId = builder.f52328vf;
        this.titleId = builder.f52318a;
        this.decriptionTextId = builder.f52327t;
        this.callToActionId = builder.f52319dt;
        this.iconImageId = builder.f52323i;
        this.mainImageId = builder.f52329w;
        this.mediaViewId = builder.f52326mj;
        this.sourceId = builder.f52330y;
        this.extras = builder.f52322h;
        this.groupImage1Id = builder.f52320fo;
        this.groupImage2Id = builder.f52331z;
        this.groupImage3Id = builder.f52325l;
        this.logoLayoutId = builder.f52321g;
        this.shakeViewContainerId = builder.f52324ju;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getLayoutId() {
        return this.layoutId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getTitleId() {
        return this.titleId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getDecriptionTextId() {
        return this.decriptionTextId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getCallToActionId() {
        return this.callToActionId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getIconImageId() {
        return this.iconImageId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getMainImageId() {
        return this.mainImageId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getMediaViewId() {
        return this.mediaViewId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getSourceId() {
        return this.sourceId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getGroupImage1Id() {
        return this.groupImage1Id;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getGroupImage2Id() {
        return this.groupImage2Id;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getGroupImage3Id() {
        return this.groupImage3Id;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getLogoLayoutId() {
        return this.logoLayoutId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public int getShakeViewContainerId() {
        return this.shakeViewContainerId;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder
    public Map<String, Integer> getExtras() {
        return this.extras;
    }
}
