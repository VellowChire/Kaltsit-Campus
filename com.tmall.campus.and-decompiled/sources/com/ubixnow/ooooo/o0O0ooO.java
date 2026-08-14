package com.ubixnow.ooooo;

import android.content.Context;
import com.ubixnow.core.utils.error.ErrorInfo;

/* JADX INFO: compiled from: AbsBaseAdapter.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o0O0ooO extends o00oOoo {
    public int adFlowStatus;
    public String adsSlotid = "";
    public o000O00 loadListener;
    public o0000O mBaseAdConfig;
    public boolean showStart;

    public abstract void destory();

    public long getAdId(String str) {
        try {
            return Long.parseLong(str);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public void getBidToken(Context context, o0000O o0000o, Object... objArr) {
        this.mBaseAdConfig = o0000o;
        if (objArr != null && objArr.length > 0) {
            Object obj = objArr[0];
            if (obj instanceof o000O00) {
                this.loadListener = (o000O00) obj;
            }
        }
        this.adsSlotid = o0000o.OooO00o.OooO0o0;
        getServerBiddingToken(context, o0000o, objArr);
    }

    public int getIntegerValue(String str) {
        try {
            return (int) Double.parseDouble(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    public void getServerBiddingToken(Context context, o0000O o0000o, Object... objArr) {
        this.loadListener.getTokenFail(new ErrorInfo(o0O0o.o00O0o0O, o0O0o.o00O0o0o));
    }

    public abstract o000O00O getUbixInfo();

    public void innerLoad(Context context, o0000O o0000o, Object... objArr) {
        this.mBaseAdConfig = o0000o;
        o0OOOO00 o0oooo00 = o0000o.OooO00o;
        this.platformId = o0oooo00.OooO0OO;
        if (objArr != null && objArr.length > 0) {
            Object obj = objArr[0];
            if (obj instanceof o000O00) {
                this.loadListener = (o000O00) obj;
            }
        }
        this.adsSlotid = o0oooo00.OooO0o0;
        loadCustomAd(context, o0000o, objArr);
    }

    public boolean isValid() {
        return true;
    }

    public abstract void loadCustomAd(Context context, o0000O o0000o, Object... objArr);
}
