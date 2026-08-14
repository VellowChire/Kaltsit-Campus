package com.ubixnow.ooooo;

import android.content.Context;
import android.os.SystemClock;
import com.ubixnow.ooooo.o0OO000;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: compiled from: BaseInitManager.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o000O0O0 {
    public long OooO00o;
    public boolean OooO0O0;
    public int OooO0OO;
    public o0000O OooO0Oo;

    public List getActivityStatus() {
        return null;
    }

    public void getAdsMap(HashMap<String, String> map, o0000O o0000o) {
        map.put(o0O0o.o000Oo0O, o0000o.OooO00o.OooO0OO + "");
        map.put(o0O0o.o000Oo, o0000o.OooO00o.OooO0o0);
        map.put(o0O0o.o000o0o, getVersion());
        if (o0000o.OooO > 0) {
            map.put(o0O0o.o000o00o, o0000o.OooO + "");
        }
        map.put("bid_type", o0000o.OooO00o.OooOO0O + "");
    }

    public List getMetaValutStatus() {
        return null;
    }

    public String getNetworkSDKClass() {
        return "";
    }

    public List getProviderStatus() {
        return null;
    }

    public List getServiceStatus() {
        return null;
    }

    public String getVersion() {
        return "";
    }

    public void initSDK(Context context, o0000O o0000o) {
        this.OooO0Oo = o0000o;
    }

    public boolean isNeedInit(o0000O o0000o) {
        o000O0o o000o0o;
        return (!this.OooO0O0 || ((o000o0o = o0000o.OooOOOO) != null && o000o0o.OooOooo == o0OO000.o000oOoO.OooOOO0)) && o0000o.OooOOOO.OooOooo != 0;
    }

    public synchronized void trackRedirectStart() {
        try {
            o0000O o0000o = this.OooO0Oo;
            if (o0000o.OooO0Oo == 2) {
                return;
            }
            C23653o0 c23653o0 = o0000o.OooOOO;
            oO00o00O.OooO0O0(o00O0OO0.OooO00o, "----trackRedirectStart ");
            c23653o0.OooOo.OooO0o0.put(this.OooO0Oo.OooO00o.OooO0Oo + this.OooO0Oo.OooO00o.OooO0o0, Long.valueOf(SystemClock.elapsedRealtime()));
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(c23653o0, o0O0o.o00O0O);
            getAdsMap(mapOooO00o, this.OooO0Oo);
            mapOooO00o.put("duration", (System.currentTimeMillis() - c23653o0.OooOo.OooO0O0) + "");
            if (this.OooO0Oo.OooO00o.OooOO0O == 0) {
                mapOooO00o.put(o0O0o.o000OoOo, this.OooO0Oo.OooO00o.OooOOO + "");
            }
            o0oOOo.OooO00o(o0O0o.ooOO, mapOooO00o);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void trackSdkInitStart(o0000O o0000o) {
        this.OooO00o = System.currentTimeMillis();
        HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o0000o.OooOOO, o0O0o.OooooOO);
        getAdsMap(mapOooO00o, o0000o);
        o0oOOo.OooO00o(o0O0o.OooooO0, mapOooO00o);
    }

    public void trackingAdsInitFail(o0000O o0000o, String str, String str2) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o0000o.OooOOO, o0O0o.OoooooO);
            getAdsMap(mapOooO00o, o0000o);
            mapOooO00o.put(o0O0o.o000o0O0, o0O0o.Ooooooo);
            mapOooO00o.put(o0O0o.o000o000, "500041");
            new JSONObject();
            if (BiddingConst.ADN_ID.OTHER.equals(str)) {
                mapOooO00o.put(o0O0o.o000o0Oo, BiddingConst.ADN_ID.OTHER);
                mapOooO00o.put(o0O0o.o000o0o0, str2 + "");
            } else {
                mapOooO00o.put(o0O0o.o000o0Oo, str);
                mapOooO00o.put(o0O0o.o000o0o0, str2 + "");
            }
            o0oOOo.OooO00o(o0O0o.Oooooo, mapOooO00o);
        } catch (Exception unused) {
        }
    }

    public void trackingAdsInitSucc(o0000O o0000o) {
        HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o0000o.OooOOO, o0O0o.Oooooo0);
        getAdsMap(mapOooO00o, o0000o);
        mapOooO00o.put("duration", (System.currentTimeMillis() - this.OooO00o) + "");
        o0oOOo.OooO00o(o0O0o.OooooOo, mapOooO00o);
    }

    public void initSDK(Context context, o0000O o0000o, o000O o000o) {
        this.OooO0Oo = o0000o;
    }

    public synchronized void trackRedirectStart(o0000O o0000o) {
        try {
            if (o0000o.OooO0Oo == 2) {
                return;
            }
            C23653o0 c23653o0 = o0000o.OooOOO;
            oO00o00O.OooO0O0(o00O0OO0.OooO00o, "----trackRedirectStart mBaseAdConfig ");
            c23653o0.OooOo.OooO0o0.put(o0000o.OooO00o.OooO0Oo + o0000o.OooO00o.OooO0o0, Long.valueOf(SystemClock.elapsedRealtime()));
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(c23653o0, o0O0o.o00O0O);
            getAdsMap(mapOooO00o, o0000o);
            mapOooO00o.put("duration", (System.currentTimeMillis() - c23653o0.OooOo.OooO0O0) + "");
            if (o0000o.OooO00o.OooOO0O == 0) {
                mapOooO00o.put(o0O0o.o000OoOo, o0000o.OooO00o.OooOOO + "");
            }
            o0oOOo.OooO00o(o0O0o.ooOO, mapOooO00o);
        } catch (Throwable th) {
            throw th;
        }
    }
}
