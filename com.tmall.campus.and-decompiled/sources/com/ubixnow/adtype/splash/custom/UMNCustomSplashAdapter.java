package com.ubixnow.adtype.splash.custom;

import android.view.ViewGroup;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000000O;
import com.ubixnow.ooooo.o00000OO;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o00O000;
import com.ubixnow.ooooo.o00O0O0;
import com.ubixnow.ooooo.oO00o00;

/* JADX INFO: loaded from: classes7.dex */
public abstract class UMNCustomSplashAdapter extends o00O000 {
    public o00000OO eventListener;
    public String customTag = "----ubixsplash_lm_";
    public o000000O<UMNCustomSplashAdapter> splashInfo = new o000000O<>();

    public void createSplashInfo(o0000O o0000o) {
        this.splashInfo.setAbsBaseAdapter(this);
        this.splashInfo.setBaseAdConfig(o0000o);
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public o000O00O getUbixInfo() {
        return this.splashInfo;
    }

    public void internalShow(o00O0O0 o00o0o0, o00000OO o00000oo) {
        this.eventListener = o00000oo;
        handle(o00o0o0);
        show(o00o0o0.OooO0O0());
    }

    public void onAdDataLoadFailed(String str, String str2) {
        showLog(this.customTag + getClass().getSimpleName(), "onAdDataLoadFailed code=" + str + " msg=" + str2);
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, str + "", str2).setInfo((Object) this.splashInfo));
        }
    }

    public void onAdDataLoadSuc() {
        showLog(this.customTag + getClass().getSimpleName(), "onAdDataLoaded");
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onAdDataLoaded(this.splashInfo);
        }
    }

    public void onAdDataLoaded() {
        showLog(this.customTag + getClass().getSimpleName(), "onAdDataLoaded");
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onAdDataLoaded(this.splashInfo);
        }
    }

    public void onRenderFail(int i, String str) {
        showLog(this.customTag + getClass().getSimpleName(), "onRenderFail code=" + i + " msg=" + str);
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onAdRenderFail(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) this.splashInfo));
        }
    }

    public void internalShow(ViewGroup viewGroup, o00000OO o00000oo) {
        this.eventListener = o00000oo;
        show(viewGroup);
    }
}
