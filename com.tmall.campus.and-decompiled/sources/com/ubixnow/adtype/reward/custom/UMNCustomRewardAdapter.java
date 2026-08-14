package com.ubixnow.adtype.reward.custom;

import android.app.Activity;
import android.content.Context;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o000O0o;
import com.ubixnow.ooooo.o0O0ooO;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oo0o0Oo;

/* JADX INFO: loaded from: classes7.dex */
public abstract class UMNCustomRewardAdapter extends o0O0ooO {
    public oo0o0Oo eventListener;
    public String customTag = "----ubixReward_lm_";
    public o000O00O<UMNCustomRewardAdapter> absUbixInfo = new o000O00O<UMNCustomRewardAdapter>() { // from class: com.ubixnow.adtype.reward.custom.UMNCustomRewardAdapter.1
    };
    public boolean isLoadSuc = false;
    public boolean isMute = false;

    public void createADInfo(o0000O o0000o) {
        this.absUbixInfo.setAbsBaseAdapter(this);
        o000O00O<UMNCustomRewardAdapter> o000o00o = this.absUbixInfo;
        o000o00o.adType = o0OO000.OooO0OO.OooO0oo;
        o000o00o.setBaseAdConfig(o0000o);
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public o000O00O getUbixInfo() {
        return this.absUbixInfo;
    }

    public boolean getVideoPlayMute() {
        o000O0o o000o0o;
        o0000O o0000o = this.mBaseAdConfig;
        if (o0000o == null || (o000o0o = o0000o.OooOOOO) == null) {
            return false;
        }
        return o000o0o.Oooo0OO;
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void innerLoad(Context context, o0000O o0000o, Object... objArr) {
        super.innerLoad(context, o0000o, objArr);
        this.isMute = getVideoPlayMute();
        loadRewardAd(context, o0000o);
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void loadCustomAd(Context context, o0000O o0000o, Object... objArr) {
    }

    public abstract void loadRewardAd(Context context, o0000O o0000o);

    public void onAdDataLoadFailed(int i, String str) {
        showLog(this.customTag + getClass().getSimpleName(), "onAdDataLoaded " + str);
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) this.absUbixInfo));
        }
    }

    public void onAdDataLoaded() {
        showLog(this.customTag + getClass().getSimpleName(), "onAdDataLoaded");
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onAdDataLoaded(this.absUbixInfo);
        }
    }

    public void onAdRenderFail(String str, String str2) {
        showLog(this.customTag + getClass().getSimpleName(), "onRenderFail " + str2);
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onAdRenderFail(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, str, str2).setInfo((Object) this.absUbixInfo));
        }
    }

    public void setEventListener(oo0o0Oo oo0o0oo) {
        this.eventListener = oo0o0oo;
    }

    public abstract void show(Activity activity);
}
