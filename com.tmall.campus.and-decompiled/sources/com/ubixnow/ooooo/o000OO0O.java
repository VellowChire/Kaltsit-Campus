package com.ubixnow.ooooo;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseExportCallBack.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o000OO0O {
    public static final int OooO = 9;
    public static final int OooO00o = 1;
    public static final int OooO0O0 = 2;
    public static final int OooO0OO = 3;
    public static final int OooO0Oo = 4;
    public static final int OooO0o = 6;
    public static final int OooO0o0 = 5;
    public static final int OooO0oO = 7;
    public static final int OooO0oo = 8;
    public static final int OooOO0 = 10;
    private HashMap<String, String> OooOO0O = new HashMap<>();
    public String OooOO0o = "";
    public HashSet<Integer> OooOOO0 = new HashSet<>();
    public HashMap<String, String> OooOOO = new HashMap<>();

    public abstract void OooO00o(o000O0 o000o0, ErrorInfo errorInfo);

    public abstract void OooO00o(o000O0 o000o0, o000O00O o000o00o);

    public boolean OooO00o(int i) {
        return this.OooOOO0.contains(Integer.valueOf(i));
    }

    public void OooO0O0(int i) {
        this.OooOOO0.remove(Integer.valueOf(i));
    }

    public void OooO0OO(C23653o0 c23653o0, o000O00O o000o00o) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(c23653o0, o0O0o.o0000Oo0);
            if (o000o00o != null && o000o00o.getBaseAdConfig() != null) {
                OooO00o(o000o00o.getBaseAdConfig().OooO00o);
            }
            OooO00o(mapOooO00o, c23653o0, o000o00o);
            if (o000o00o.getBaseAdConfig().OooO0Oo == 2) {
                mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - c23653o0.OooOo.OooOO0o) + "");
            } else {
                mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - c23653o0.OooOo.OooO0Oo) + "");
            }
            o0oOOo.OooO00o(o0O0o.o0000OOo, mapOooO00o);
            c23653o0.OooOo.OooO0o = System.currentTimeMillis();
        } catch (Exception unused) {
        }
    }

    public void OooO00o(C23653o0 c23653o0, ErrorInfo errorInfo) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(c23653o0, "");
            mapOooO00o.put(o0O0o.oooo00o, o0oO0Ooo.OooO0O0 + "");
            mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - c23653o0.OooOo.OooO00o) + "");
            if (o0OO000.o000oOoO.OooO00o != 0) {
                mapOooO00o.put(o0O0o.o000o0O0, o0O0o.o0000OOO);
                mapOooO00o.put(o0O0o.o000o000, o0O0o.o0000OO);
            } else if (o0O0o.o0000oO.equals(errorInfo.code)) {
                mapOooO00o.put(o0O0o.o000o0O0, o0O0o.o0000O0);
                mapOooO00o.put(o0O0o.o000o000, o0O0o.o0000oO);
            } else if (o0O0o.o0000O.equals(errorInfo.code)) {
                mapOooO00o.put(o0O0o.o000o0O0, o0O0o.o0000OO0);
                mapOooO00o.put(o0O0o.o000o000, o0O0o.o0000O);
            } else {
                mapOooO00o.put(o0O0o.o000o0O0, o0O0o.o000OO);
                mapOooO00o.put(o0O0o.o000o000, o0O0o.o0000O0O);
            }
            mapOooO00o.remove(o0O0o.o000o00o);
            if (c23653o0.OooOOo0 != 2) {
                o0oOOo.OooO00o(o0O0o.o0000oo, mapOooO00o);
            }
        } catch (Exception unused) {
        }
    }

    public void OooO0O0(C23653o0 c23653o0, o000O00O o000o00o) {
        c23653o0.OooO0oo = o000o00o.getBaseAdConfig().OooO0oO;
        HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(c23653o0, "600000");
        OooO00o(mapOooO00o, c23653o0, o000o00o);
        o0oOOo.OooO00o(mapOooO00o, o000o00o);
        mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - c23653o0.OooOo.OooO00o) + "");
        if (!TextUtils.isEmpty(o000o00o.csjPriceMethod)) {
            mapOooO00o.put(o0O0o.o00O00o, o000o00o.csjPriceMethod);
        }
        c23653o0.OooOo.OooO0Oo = SystemClock.elapsedRealtime();
        if (c23653o0.OooOOo0 != 2) {
            o0oOOo.OooO00o(o0O0o.o0000, mapOooO00o);
        }
    }

    public void OooO0O0(C23653o0 c23653o0, o000O00O o000o00o, boolean z) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(c23653o0, o0O0o.o0000OoO);
            OooO00o(mapOooO00o, c23653o0, o000o00o);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isAdValid", z + "");
            mapOooO00o.put("extra", jSONObject.toString());
            o0oOOo.OooO00o(o0O0o.o0000Oo, mapOooO00o);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void OooO0OO(C23653o0 c23653o0, o000O00O o000o00o, boolean z) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(c23653o0, o0O0o.o000Ooo);
            OooO00o(mapOooO00o, c23653o0, o000o00o);
            o0oOOo.OooO00o(mapOooO00o, o000o00o);
            mapOooO00o.put("duration", (System.currentTimeMillis() - c23653o0.OooOo.OooO0oO) + "");
            o0oOOo.OooO00o(o0O0o.o000O0o, mapOooO00o);
            c23653o0.OooOo.OooO0oO = System.currentTimeMillis();
        } catch (Exception unused) {
        }
    }

    public void OooO00o(C23653o0 c23653o0, o000O00O o000o00o, boolean z, boolean z2) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(c23653o0, o0O0o.o0000OoO);
            OooO00o(mapOooO00o, c23653o0, o000o00o);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isAdValid", z + "");
            jSONObject.put("isDestroyed", z2 + "");
            mapOooO00o.put("extra", jSONObject.toString());
            o0oOOo.OooO00o(o0O0o.o0000Oo, mapOooO00o);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean OooO0O0(o000O00O o000o00o) {
        if (o000o00o != null) {
            return o000o00o.isRepeatClick;
        }
        return false;
    }

    public void OooO0O0(o000O0 o000o0, o000O00O o000o00o) {
        double biddingEcpm;
        int i;
        try {
            if (o000o00o.getBaseAdConfig().OooO00o.OooOOo0 == 2) {
                o000o0.OooOOoo.setEcpm(o000o00o.auctionPrice + "");
                return;
            }
            C23653o0 c23653o0 = o000o0.OooOOo;
            int i2 = c23653o0.OooOO0;
            if (i2 > 10000) {
                c23653o0.OooOO0 = 10000;
            } else if (i2 < 0) {
                c23653o0.OooOO0 = 0;
            }
            int i3 = c23653o0.OooOO0O;
            int i4 = 1;
            if (i3 == 2 && c23653o0.OooOOOO == 1) {
                if (o000o00o.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                    biddingEcpm = ((double) o000o00o.getBiddingEcpm()) * 1.0d;
                    i = o000o0.OooOOo.OooOO0;
                } else {
                    biddingEcpm = o000o00o.getBaseAdConfig().OooO00o.OooO * 1.0d;
                    i = o000o0.OooOOo.OooOO0;
                }
                int i5 = (int) ((biddingEcpm * ((double) (10000 - i))) / 10000.0d);
                if (i5 >= 1) {
                    i4 = i5;
                }
                o000o0.OooOOoo.setEcpm(i4 + "");
                o000o0.OooOOo.OooOO0o = i4;
                return;
            }
            if (i3 == 1 && c23653o0.OooOOOO == 1) {
                o000o0.OooOOoo.setEcpm(o000o0.OooOOo.OooOO0o + "");
                return;
            }
            if (c23653o0.OooOOOO == 2) {
                if (o000o00o.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                    o000o0.OooOOo.OooOO0o = o000o00o.getBiddingEcpm();
                } else {
                    o000o0.OooOOo.OooOO0o = (int) o000o00o.getBaseAdConfig().OooO00o.OooO;
                }
                int i6 = o000o0.OooOOo.OooOO0O;
                if (i6 == 4 || i6 == 7) {
                    o000o0.OooOOoo.setEcpm(o000o0.OooOOo.OooOO0o + "");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void OooO00o(C23653o0 c23653o0, o000O00O o000o00o, boolean z) {
        JSONObject jSONObject;
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(c23653o0, o0O0o.o0000o0O);
            OooO00o(mapOooO00o, c23653o0, o000o00o);
            o0oOOo.OooO00o(mapOooO00o, o000o00o);
            if (o000o00o.getBaseAdConfig().OooO0Oo == 2) {
                mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - c23653o0.OooOo.OooOO0) + "");
            } else {
                mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - c23653o0.OooOo.OooO00o) + "");
            }
            OooO00o(o000o00o.getBaseAdConfig().OooO00o);
            if (!TextUtils.isEmpty(o000o00o.csjPriceMethod)) {
                mapOooO00o.put(o0O0o.o00O00o, o000o00o.csjPriceMethod);
            }
            if (c23653o0.OooOOo0 == 2) {
                String str = mapOooO00o.get(o0O0o.o000oo);
                if (!TextUtils.isEmpty(str)) {
                    jSONObject = new JSONObject(str);
                } else {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("settle_price_type", c23653o0.OooOOO + "");
                mapOooO00o.put(o0O0o.o000oo, jSONObject.toString());
            }
            if (z) {
                mapOooO00o.put(o0O0o.o000o000, o0O0o.o000);
                o0oOOo.OooO00o(o0O0o.o0000ooO, mapOooO00o);
            } else {
                o0oOOo.OooO00o(o0O0o.o0000o0, mapOooO00o);
                c23653o0.OooOo.OooO0oO = System.currentTimeMillis();
            }
        } catch (Exception unused) {
        }
    }

    public void OooO00o(C23653o0 c23653o0, o000O00O o000o00o, ErrorInfo errorInfo) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(c23653o0, o0O0o.o0000o);
            OooO00o(mapOooO00o, c23653o0, o000o00o);
            mapOooO00o.put(o0O0o.o000o0O0, errorInfo.msg);
            if (!TextUtils.isEmpty(errorInfo.platFormCode)) {
                mapOooO00o.put(o0O0o.o000o0O, errorInfo.platFormCode);
            }
            if (!TextUtils.isEmpty(errorInfo.platFormMsg)) {
                mapOooO00o.put(o0O0o.o000o0OO, errorInfo.platFormMsg);
            }
            if (oO00o00.ubix_splash_show_error.equals(errorInfo.code)) {
                mapOooO00o.put(o0O0o.o000o000, o0O0o.o0000oO0);
            } else if (oO00o00.OooO00o.SHOW_ERROR.OooO00o().equals(errorInfo.code)) {
                mapOooO00o.put(o0O0o.o000o000, o0O0o.o0000oOO);
            }
            if (o000o00o.getBaseAdConfig().OooO0Oo == 2) {
                mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - c23653o0.OooOo.OooOO0) + "");
            } else {
                mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - c23653o0.OooOo.OooO00o) + "");
            }
            mapOooO00o.put(o0O0o.oooo00o, o0oO0Ooo.OooO0O0 + "");
            o0oOOo.OooO00o(o0O0o.o0000o0o, mapOooO00o);
        } catch (Exception unused) {
        }
    }

    public boolean OooO00o(o000O00O o000o00o) {
        return o000o00o.isCf && !OooO00o(3);
    }

    public void OooO00o(C23653o0 c23653o0, o000O00O o000o00o, int i) {
        HashMap<String, Object> map;
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(c23653o0, o0O0o.o0000oo0);
            OooO00o(mapOooO00o, c23653o0, o000o00o);
            o0oOOo.OooO00o(mapOooO00o, o000o00o);
            if (o000o00o != null && (map = o000o00o.extraInfo) != null && map.get(o0O0o.o000oooO) != null) {
                String str = o0O0o.o000oooO;
                mapOooO00o.put(str, o000o00o.extraInfo.get(str).toString());
            }
            if (c23653o0.OooOo.OooO0oO != 0) {
                mapOooO00o.put("duration", (System.currentTimeMillis() - c23653o0.OooOo.OooO0oO) + "");
            } else {
                mapOooO00o.put("duration", "0");
            }
            if (!TextUtils.isEmpty(o000o00o.csjPriceMethod)) {
                mapOooO00o.put(o0O0o.o00O00o, o000o00o.csjPriceMethod);
            }
            if (i == 1) {
                mapOooO00o.put(o0O0o.o000oooO, "2");
                mapOooO00o.put(o0O0o.o000o000, o0O0o.o000OoO);
                o0oOOo.OooO00o(o0O0o.o000O000, mapOooO00o);
            } else if (i == 2) {
                mapOooO00o.put(o0O0o.o000o000, o0O0o.o000O0O0);
                o0oOOo.OooO00o(o0O0o.o000OO0O, mapOooO00o);
            } else {
                o0oOOo.OooO00o(o0O0o.o0000oOo, mapOooO00o);
            }
        } catch (Exception unused) {
        }
    }

    public void OooO00o(HashMap<String, String> map, C23653o0 c23653o0, o000O00O o000o00o) {
        if (this.OooOOO.size() == 0 || TextUtils.isEmpty(this.OooOOO.get(o0O0o.o000Oo0O))) {
            OooO00o(c23653o0, o000o00o);
            OooO00o(c23653o0);
        }
        map.putAll(this.OooOOO);
    }

    public void OooO00o(C23653o0 c23653o0, o000O00O o000o00o) {
        if (o000o00o == null || o000o00o.getBaseAdConfig() == null) {
            return;
        }
        o0OOOO00 o0oooo00 = o000o00o.getBaseAdConfig().OooO00o;
        this.OooOOO.put(o0O0o.o000Oo0O, o0oooo00.OooO0OO + "");
        this.OooOOO.put(o0O0o.o000Oo, o0oooo00.OooO0o0);
        this.OooOOO.put(o0O0o.o000o0o, o0OO000o.OooO0O0(o0oooo00.OooO0OO));
        if (o0oooo00.OooOO0O == 1) {
            this.OooOOO.put(o0O0o.o000Ooo0, o000o00o.getBiddingEcpm() + "");
        } else {
            this.OooOOO.put(o0O0o.o000Ooo0, o0oooo00.OooO + "");
        }
        this.OooOOO.put("bid_type", o0oooo00.OooOO0O + "");
        this.OooOOO.put(o0O0o.o000OoOO, o0oooo00.OooOO0 + "");
        if (o0oooo00.OooOO0O == 0) {
            this.OooOOO.put(o0O0o.o000OoOo, o0oooo00.OooOOO + "");
        }
        if (TextUtils.isEmpty(c23653o0.OooO0o0)) {
            return;
        }
        this.OooOOO.put(o0O0o.o000o00o, c23653o0.OooO0o0);
    }

    public void OooO00o(C23653o0 c23653o0) {
        if (this.OooOO0O.size() == 0) {
            this.OooOO0O.put(o0O0o.oooo00o, o0oO0Ooo.OooO0O0 + "");
            this.OooOO0O.put(o0O0o.o000o0oO, c23653o0.OooOO0 + "");
            this.OooOO0O.put(o0O0o.o000oOoo, c23653o0.OooOOOO + "");
            this.OooOO0O.put(o0O0o.o000o0oo, c23653o0.OooOO0O + "");
            this.OooOO0O.put(o0O0o.o000oo00, c23653o0.OooOO0o + "");
            if (c23653o0.OooOOOo == 2) {
                this.OooOO0O.put(o0O0o.o000oo0, c23653o0.OooOOO0 + "");
            }
            if (c23653o0.OooO0oO.equals(c23653o0.OooO0oo)) {
                this.OooOO0O.put(o0O0o.o000OOoO, "1");
            } else {
                this.OooOO0O.put(o0O0o.o000OOoO, "2");
            }
        }
        this.OooOOO.putAll(this.OooOO0O);
    }

    private String OooO00o(o0OOOO00 o0oooo00) {
        if (TextUtils.isEmpty(this.OooOO0o) && !TextUtils.isEmpty(o0oooo00.OooOOO0)) {
            try {
                this.OooOO0o = new JSONObject(o0oooo00.OooOOO0).getJSONObject("advCo").getString(o000O0o.OooO00o);
            } catch (JSONException unused) {
            }
        }
        if (!TextUtils.isEmpty(this.OooOO0o)) {
            this.OooOOO.put(o0O0o.o000Oo00, this.OooOO0o);
        } else {
            this.OooOOO.put(o0O0o.o000Oo00, "0");
        }
        return this.OooOO0o;
    }

    public boolean OooO00o(o000O0 o000o0) {
        try {
            if (o000o0.OooO0OO.OooOOo0.OooO0oo > 0) {
                return SystemClock.elapsedRealtime() - o000o0.OooOOo.OooOo.OooO00o > o000o0.OooO0OO.OooOOo0.OooO0oo;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
