package com.bytedance.sdk.openadsdk;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationAdSlot;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_DROPPING_DTS_MAX_DIFF})
public class AdSlot implements SlotType {

    /* JADX INFO: renamed from: a */
    private int f51931a;

    /* JADX INFO: renamed from: c */
    private String f51932c;

    /* JADX INFO: renamed from: cp */
    private String f51933cp;

    /* JADX INFO: renamed from: cz */
    private int f51934cz;

    /* JADX INFO: renamed from: dt */
    private float f51935dt;

    /* JADX INFO: renamed from: e */
    private TTAdLoadType f51936e;

    /* JADX INFO: renamed from: fo */
    private String f51937fo;

    /* JADX INFO: renamed from: g */
    private boolean f51938g;

    /* JADX INFO: renamed from: h */
    private int f51939h;

    /* JADX INFO: renamed from: i */
    private float f51940i;

    /* JADX INFO: renamed from: jq */
    private String f51941jq;

    /* JADX INFO: renamed from: ju */
    private int f51942ju;

    /* JADX INFO: renamed from: l */
    private int f51943l;

    /* JADX INFO: renamed from: lg */
    private boolean f51944lg;

    /* JADX INFO: renamed from: mj */
    private boolean f51945mj;

    /* JADX INFO: renamed from: ot */
    private String f51946ot;

    /* JADX INFO: renamed from: p */
    private String f51947p;

    /* JADX INFO: renamed from: pw */
    private IMediationAdSlot f51948pw;

    /* JADX INFO: renamed from: qa */
    private int[] f51949qa;

    /* JADX INFO: renamed from: t */
    private int f51950t;

    /* JADX INFO: renamed from: td */
    private String f51951td;

    /* JADX INFO: renamed from: tn */
    private String f51952tn;

    /* JADX INFO: renamed from: vf */
    private String f51953vf;

    /* JADX INFO: renamed from: w */
    private int f51954w;

    /* JADX INFO: renamed from: ww */
    private int f51955ww;

    /* JADX INFO: renamed from: y */
    private boolean f51956y;

    /* JADX INFO: renamed from: z */
    private String f51957z;

    private AdSlot() {
        this.f51943l = 2;
        this.f51944lg = true;
    }

    public String getAdId() {
        return this.f51932c;
    }

    public String getCreativeId() {
        return this.f51946ot;
    }

    public String getExt() {
        return this.f51933cp;
    }

    public String getCodeId() {
        return this.f51953vf;
    }

    public boolean isAutoPlay() {
        return this.f51944lg;
    }

    public int getImgAcceptedWidth() {
        return this.f51931a;
    }

    public int getImgAcceptedHeight() {
        return this.f51950t;
    }

    public float getExpressViewAcceptedWidth() {
        return this.f51935dt;
    }

    public float getExpressViewAcceptedHeight() {
        return this.f51940i;
    }

    public boolean isSupportDeepLink() {
        return this.f51945mj;
    }

    public boolean isSupportRenderConrol() {
        return this.f51956y;
    }

    public int getAdCount() {
        return this.f51954w;
    }

    public void setAdCount(int i) {
        this.f51954w = i;
    }

    public String getMediaExtra() {
        return this.f51937fo;
    }

    public String getUserID() {
        return this.f51957z;
    }

    public int getOrientation() {
        return this.f51943l;
    }

    @Deprecated
    public int getNativeAdType() {
        return this.f51939h;
    }

    public void setNativeAdType(int i) {
        this.f51939h = i;
    }

    public int[] getExternalABVid() {
        return this.f51949qa;
    }

    public void setExternalABVid(int... iArr) {
        this.f51949qa = iArr;
    }

    public int getAdloadSeq() {
        return this.f51934cz;
    }

    public String getPrimeRit() {
        String str = this.f51941jq;
        return str == null ? "" : str;
    }

    public int getAdType() {
        return this.f51942ju;
    }

    public String getBidAdm() {
        return this.f51952tn;
    }

    public void setUserData(String str) {
        this.f51947p = str;
    }

    public String getUserData() {
        return this.f51947p;
    }

    public TTAdLoadType getAdLoadType() {
        return this.f51936e;
    }

    public void setAdLoadType(TTAdLoadType tTAdLoadType) {
        this.f51936e = tTAdLoadType;
    }

    public String getRewardName() {
        return this.f51951td;
    }

    public int getRewardAmount() {
        return this.f51955ww;
    }

    public boolean isSupportIconStyle() {
        return this.f51938g;
    }

    public IMediationAdSlot getMediationAdSlot() {
        return this.f51948pw;
    }

    public String toString() {
        return "AdSlot{mCodeId='" + this.f51953vf + DinamicTokenizer.TokenSQ + ", mImgAcceptedWidth=" + this.f51931a + ", mImgAcceptedHeight=" + this.f51950t + ", mExpressViewAcceptedWidth=" + this.f51935dt + ", mExpressViewAcceptedHeight=" + this.f51940i + ", mAdCount=" + this.f51954w + ", mSupportDeepLink=" + this.f51945mj + ", mSupportRenderControl=" + this.f51956y + ", mSupportIconStyle=" + this.f51938g + ", mMediaExtra='" + this.f51937fo + DinamicTokenizer.TokenSQ + ", mUserID='" + this.f51957z + DinamicTokenizer.TokenSQ + ", mOrientation=" + this.f51943l + ", mNativeAdType=" + this.f51939h + ", mIsAutoPlay=" + this.f51944lg + ", mPrimeRit" + this.f51941jq + ", mAdloadSeq" + this.f51934cz + ", mAdId" + this.f51932c + ", mCreativeId" + this.f51946ot + ", mExt" + this.f51933cp + ", mUserData" + this.f51947p + ", mAdLoadType" + this.f51936e + DinamicTokenizer.TokenRBR;
    }

    public JSONObject toJsonObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mCodeId", this.f51953vf);
            jSONObject.put("mIsAutoPlay", this.f51944lg);
            jSONObject.put("mImgAcceptedWidth", this.f51931a);
            jSONObject.put("mImgAcceptedHeight", this.f51950t);
            jSONObject.put("mExpressViewAcceptedWidth", this.f51935dt);
            jSONObject.put("mExpressViewAcceptedHeight", this.f51940i);
            jSONObject.put("mAdCount", this.f51954w);
            jSONObject.put("mSupportDeepLink", this.f51945mj);
            jSONObject.put("mSupportRenderControl", this.f51956y);
            jSONObject.put("mSupportIconStyle", this.f51938g);
            jSONObject.put("mMediaExtra", this.f51937fo);
            jSONObject.put("mUserID", this.f51957z);
            jSONObject.put("mOrientation", this.f51943l);
            jSONObject.put("mNativeAdType", this.f51939h);
            jSONObject.put("mAdloadSeq", this.f51934cz);
            jSONObject.put("mPrimeRit", this.f51941jq);
            jSONObject.put("mAdId", this.f51932c);
            jSONObject.put("mCreativeId", this.f51946ot);
            jSONObject.put("mExt", this.f51933cp);
            jSONObject.put("mBidAdm", this.f51952tn);
            jSONObject.put("mUserData", this.f51947p);
            jSONObject.put("mAdLoadType", this.f51936e);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @InterfaceC10114vf(m49241vf = {0, 94, 95, 96, SecExceptionCode.SEC_ERROR_PKG_VALID_UNKNOWN_ERR})
    public static class Builder {

        /* JADX INFO: renamed from: c */
        private String f51959c;

        /* JADX INFO: renamed from: cp */
        private String f51960cp;

        /* JADX INFO: renamed from: cz */
        private int f51961cz;

        /* JADX INFO: renamed from: e */
        private String f51963e;

        /* JADX INFO: renamed from: h */
        private float f51966h;

        /* JADX INFO: renamed from: jq */
        private String f51968jq;

        /* JADX INFO: renamed from: ju */
        private float f51969ju;

        /* JADX INFO: renamed from: l */
        private int f51970l;

        /* JADX INFO: renamed from: p */
        private String f51974p;

        /* JADX INFO: renamed from: pw */
        private IMediationAdSlot f51975pw;

        /* JADX INFO: renamed from: qa */
        private int[] f51976qa;

        /* JADX INFO: renamed from: td */
        private String f51978td;

        /* JADX INFO: renamed from: tn */
        private String f51979tn;

        /* JADX INFO: renamed from: vf */
        private String f51980vf;

        /* JADX INFO: renamed from: ww */
        private int f51982ww;

        /* JADX INFO: renamed from: y */
        private String f51983y;

        /* JADX INFO: renamed from: z */
        private int f51984z;

        /* JADX INFO: renamed from: a */
        private int f51958a = 640;

        /* JADX INFO: renamed from: t */
        private int f51977t = 320;

        /* JADX INFO: renamed from: dt */
        private boolean f51962dt = true;

        /* JADX INFO: renamed from: i */
        private boolean f51967i = false;

        /* JADX INFO: renamed from: w */
        private boolean f51981w = false;

        /* JADX INFO: renamed from: mj */
        private int f51972mj = 1;

        /* JADX INFO: renamed from: g */
        private String f51965g = "defaultUser";

        /* JADX INFO: renamed from: fo */
        private int f51964fo = 2;

        /* JADX INFO: renamed from: lg */
        private boolean f51971lg = true;

        /* JADX INFO: renamed from: ot */
        private TTAdLoadType f51973ot = TTAdLoadType.UNKNOWN;

        public Builder setAdType(int i) {
            this.f51970l = i;
            return this;
        }

        public Builder setAdId(String str) {
            this.f51960cp = str;
            return this;
        }

        public Builder setCreativeId(String str) {
            this.f51974p = str;
            return this;
        }

        public Builder setExt(String str) {
            this.f51963e = str;
            return this;
        }

        public Builder setIsAutoPlay(boolean z) {
            this.f51971lg = z;
            return this;
        }

        public Builder setCodeId(String str) {
            this.f51980vf = str;
            return this;
        }

        public Builder setImageAcceptedSize(int i, int i2) {
            this.f51958a = i;
            this.f51977t = i2;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float f, float f2) {
            this.f51969ju = f;
            this.f51966h = f2;
            return this;
        }

        public Builder setSupportDeepLink(boolean z) {
            this.f51962dt = z;
            return this;
        }

        public Builder supportRenderControl() {
            this.f51967i = true;
            return this;
        }

        public Builder supportIconStyle() {
            this.f51981w = true;
            return this;
        }

        public Builder setAdCount(int i) {
            if (i <= 0) {
                i = 1;
            }
            if (i > 20) {
                i = 20;
            }
            this.f51972mj = i;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.f51983y = str;
            return this;
        }

        public Builder setUserID(String str) {
            this.f51965g = str;
            return this;
        }

        public Builder setOrientation(int i) {
            this.f51964fo = i;
            return this;
        }

        @Deprecated
        public Builder setNativeAdType(int i) {
            this.f51984z = i;
            return this;
        }

        public Builder setAdloadSeq(int i) {
            this.f51961cz = i;
            return this;
        }

        public Builder setPrimeRit(String str) {
            this.f51968jq = str;
            return this;
        }

        public Builder setExternalABVid(int... iArr) {
            this.f51976qa = iArr;
            return this;
        }

        public Builder setUserData(String str) {
            this.f51959c = str;
            return this;
        }

        public Builder setAdLoadType(TTAdLoadType tTAdLoadType) {
            this.f51973ot = tTAdLoadType;
            return this;
        }

        public Builder withBid(String str) {
            if (str == null) {
                return this;
            }
            this.f51979tn = str;
            return this;
        }

        public Builder setMediationAdSlot(IMediationAdSlot iMediationAdSlot) {
            this.f51975pw = iMediationAdSlot;
            return this;
        }

        public Builder setRewardName(String str) {
            this.f51978td = str;
            return this;
        }

        public Builder setRewardAmount(int i) {
            this.f51982ww = i;
            return this;
        }

        public AdSlot build() {
            AdSlot adSlot = new AdSlot();
            adSlot.f51953vf = this.f51980vf;
            adSlot.f51954w = this.f51972mj;
            adSlot.f51945mj = this.f51962dt;
            adSlot.f51956y = this.f51967i;
            adSlot.f51938g = this.f51981w;
            adSlot.f51931a = this.f51958a;
            adSlot.f51950t = this.f51977t;
            adSlot.f51935dt = this.f51969ju;
            adSlot.f51940i = this.f51966h;
            adSlot.f51937fo = this.f51983y;
            adSlot.f51957z = this.f51965g;
            adSlot.f51943l = this.f51964fo;
            adSlot.f51939h = this.f51984z;
            adSlot.f51944lg = this.f51971lg;
            adSlot.f51949qa = this.f51976qa;
            adSlot.f51934cz = this.f51961cz;
            adSlot.f51941jq = this.f51968jq;
            adSlot.f51932c = this.f51960cp;
            adSlot.f51946ot = this.f51974p;
            adSlot.f51933cp = this.f51963e;
            adSlot.f51942ju = this.f51970l;
            adSlot.f51952tn = this.f51979tn;
            adSlot.f51947p = this.f51959c;
            adSlot.f51936e = this.f51973ot;
            adSlot.f51951td = this.f51978td;
            adSlot.f51955ww = this.f51982ww;
            adSlot.f51948pw = this.f51975pw;
            return adSlot;
        }
    }
}
