package com.ubixnow.adtype.interstital.custom;

import android.app.Activity;
import android.content.Context;
import com.ubixnow.adtype.interstital.api.UMNInterstitalParams;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.OooOo00;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o000O0o;
import com.ubixnow.ooooo.o0O0ooO;
import com.ubixnow.ooooo.oO00o00;

/* JADX INFO: loaded from: classes7.dex */
public abstract class UMNCustomInterstitalAdapter extends o0O0ooO {
    public OooOo00 eventListener;
    public Context mContext;
    public UMNInterstitalParams mParams;
    public String customTag = "----ubixInterstital_lm_";
    public o000O00O<UMNCustomInterstitalAdapter> absUbixInfo = new o000O00O<UMNCustomInterstitalAdapter>() { // from class: com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter.1
    };
    public boolean isMute = true;

    public void createADInfo(o0000O o0000o) {
        this.absUbixInfo.setAbsBaseAdapter(this);
        o000O00O<UMNCustomInterstitalAdapter> o000o00o = this.absUbixInfo;
        o000o00o.adType = "5";
        o000o00o.setBaseAdConfig(o0000o);
    }

    public boolean getInterstitialType() {
        o000O0o o000o0o;
        o0000O o0000o = this.mBaseAdConfig;
        if (o0000o == null || (o000o0o = o0000o.OooOOOO) == null) {
            return false;
        }
        return o000o0o.Oooo0O0;
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public o000O00O getUbixInfo() {
        return this.absUbixInfo;
    }

    public boolean getVideoPlayMute() {
        o000O0o o000o0o;
        o0000O o0000o = this.mBaseAdConfig;
        if (o0000o == null || (o000o0o = o0000o.OooOOOO) == null) {
            return true;
        }
        return o000o0o.Oooo0OO;
    }

    public String getVideoPlayPolicy() {
        o000O0o o000o0o;
        o0000O o0000o = this.mBaseAdConfig;
        return (o0000o == null || (o000o0o = o0000o.OooOOOO) == null) ? "" : o000o0o.Oooo0;
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void innerLoad(Context context, o0000O o0000o, Object... objArr) {
        super.innerLoad(context, o0000o, objArr);
        this.isMute = getVideoPlayMute();
        this.mContext = context;
        loadInterstitalAd(context, o0000o);
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void loadCustomAd(Context context, o0000O o0000o, Object... objArr) {
    }

    public abstract void loadInterstitalAd(Context context, o0000O o0000o);

    public void onAdDataLoadFailed(int i, String str) {
        showLog(this.customTag + getClass().getSimpleName(), "onAdDataLoadFailed");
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
        showLog(this.customTag + getClass().getSimpleName(), "onRenderFail");
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onAdRenderFail(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, str + "", str2).setInfo((Object) this.absUbixInfo));
        }
    }

    public void setEventListener(OooOo00 oooOo00) {
        this.eventListener = oooOo00;
    }

    public abstract void show(Activity activity);
}
