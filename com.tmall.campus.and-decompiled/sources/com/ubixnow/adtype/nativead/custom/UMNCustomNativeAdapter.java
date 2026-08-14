package com.ubixnow.adtype.nativead.custom;

import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o0O0ooO;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00o00O;

/* JADX INFO: loaded from: classes7.dex */
public abstract class UMNCustomNativeAdapter extends o0O0ooO {
    public UMNCustomNativeAd customNativeAd;
    public String customTag = "----ubixnative_lm_";
    public o0OoOo0<UMNCustomNativeAdapter> nativeInfo = new o0OoOo0<>();

    public void createNativeInfo(o0000O o0000o) {
        this.nativeInfo.setAbsBaseAdapter(this);
        o0OoOo0<UMNCustomNativeAdapter> o0oooo0 = this.nativeInfo;
        o0oooo0.adType = "3";
        o0oooo0.setBaseAdConfig(o0000o);
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void destory() {
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public o000O00O getUbixInfo() {
        return this.nativeInfo;
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        UMNCustomNativeAd uMNCustomNativeAd = this.customNativeAd;
        if (uMNCustomNativeAd != null) {
            return uMNCustomNativeAd.isValid();
        }
        return true;
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyClick() {
        try {
            UMNCustomNativeAd uMNCustomNativeAd = this.customNativeAd;
            if (uMNCustomNativeAd != null) {
                uMNCustomNativeAd.notifyClick();
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
        try {
            UMNCustomNativeAd uMNCustomNativeAd = this.customNativeAd;
            if (uMNCustomNativeAd != null) {
                uMNCustomNativeAd.notifyLoss(o00o00);
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyShow() {
        try {
            UMNCustomNativeAd uMNCustomNativeAd = this.customNativeAd;
            if (uMNCustomNativeAd != null) {
                uMNCustomNativeAd.notifyShow();
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
        try {
            UMNCustomNativeAd uMNCustomNativeAd = this.customNativeAd;
            if (uMNCustomNativeAd != null) {
                uMNCustomNativeAd.notifyWin(o00o00);
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }
}
