package com.ubixnow.ooooo;

import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.api.ErrorCode;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: AbsController.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o00O0OO0 {
    public static final String OooO00o = "----ubix_in";
    public o000O0 OooO0O0;
    public Set<Integer> OooO0OO = new HashSet();
    public List<Integer> OooO0Oo = new ArrayList();

    public void OooO00o(o000O0 o000o0, o000O00O o000o00o, String str, String str2) {
        try {
            o0OOOO00 o0oooo00 = o000o00o.getBaseAdConfig().OooO00o;
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o000o0.OooOOo, str2);
            Long l = o000o0.OooOOo.OooOo.OooO0o0.get(o0oooo00.OooO0Oo + o0oooo00.OooO0o0);
            if (l != null && l.longValue() > 0) {
                mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - l.longValue()) + "");
            }
            OooO00o(mapOooO00o, o0oooo00, o000o00o.getBiddingEcpm() + "");
            o0oOOo.OooO00o(str, mapOooO00o);
        } catch (Exception unused) {
        }
    }

    public void OooO0O0(o000O0 o000o0, o000O00O o000o00o) {
        try {
            o0OOOO00 o0oooo00 = o000o00o.getBaseAdConfig().OooO00o;
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o000o0.OooOOo, o0O0o.o00Ooo);
            Long l = o000o0.OooOOo.OooOo.OooO0o0.get(o0oooo00.OooO0Oo + o0oooo00.OooO0o0);
            if (l != null && l.longValue() > 0) {
                mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - l.longValue()) + "");
                o000o0.OooOOo.OooOo.OooO0o0.put(o0oooo00.OooO0Oo + o0oooo00.OooO0o0 + "LoadSuc", Long.valueOf(SystemClock.elapsedRealtime()));
            }
            if (!TextUtils.isEmpty(o000o00o.csjPriceMethod)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(o0O0o.o00O00o, o000o00o.csjPriceMethod);
                mapOooO00o.put(o0O0o.o000oo, jSONObject.toString());
            }
            OooO00o(mapOooO00o, o0oooo00, o000o00o.getBiddingEcpm() + "");
            mapOooO00o.put(o0O0o.o00OOooo, o000o0.OooO0OO.OooOO0o ? "1" : "2");
            o0oOOo.OooO00o(o0O0o.o00Oo0, mapOooO00o);
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public void OooO0OO(o000O0 o000o0, o000O00O o000o00o) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o000o0.OooOOo, o0O0o.o0ooOoO);
            mapOooO00o.putAll(OooO00o(mapOooO00o, o000o00o.getBaseAdConfig().OooO00o, o000o00o.getBiddingEcpm() + ""));
            mapOooO00o.put(o0O0o.oooo00o, o0oO0Ooo.OooO0O0 + "");
            o0oOOo.OooO00o(o0O0o.o0ooOOo, mapOooO00o);
        } catch (Exception unused) {
        }
    }

    public void OooO00o(o000O0 o000o0, o0OOOO00 o0oooo00, String str, String str2, String str3) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o000o0.OooOOo, str2);
            mapOooO00o.put(o0O0o.o000o0O0, str3);
            OooO00o(mapOooO00o, o0oooo00, "");
            try {
                mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - o000o0.OooOOo.OooOo.OooOO0O.get(o0oooo00.OooO0Oo + o0oooo00.OooO0o0).longValue()) + "");
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
            mapOooO00o.remove(o0O0o.o000oo0);
            mapOooO00o.remove(o0O0o.o000oo00);
            o0oOOo.OooO00o(str, mapOooO00o);
        } catch (Exception e2) {
            oO00o00O.OooO00o(e2);
        }
    }

    public void OooO0O0(o000O0 o000o0, o0000O o0000o, ErrorInfo errorInfo) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o000o0.OooOOo, o0O0o.o00ooo);
            mapOooO00o.put(o0O0o.o000o0O0, errorInfo.msg);
            mapOooO00o.put(o0O0o.o000o0Oo, errorInfo.platFormCode);
            if (ErrorCode.appIdError.equals(errorInfo.platFormCode) && o0000o.OooO00o.OooO0OO == 4) {
                mapOooO00o.put(o0O0o.o000o0o0, oO00o00.networkErrorMsg);
            } else if (o0000o.OooO00o.OooO0OO == 23 && errorInfo.platFormMsg.contains("UNKNOWN_ERROR")) {
                mapOooO00o.put(o0O0o.o000o0o0, "UNKNOWN_ERROR");
            } else {
                mapOooO00o.put(o0O0o.o000o0o0, errorInfo.platFormMsg);
            }
            o0OOOO00 o0oooo00 = o0000o.OooO00o;
            OooO00o(mapOooO00o, o0oooo00, "");
            Long l = o000o0.OooOOo.OooOo.OooO0o0.get(o0oooo00.OooO0Oo + o0oooo00.OooO0o0);
            if (l != null && l.longValue() > 0) {
                mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - l.longValue()) + "");
            }
            o0oOOo.OooO00o(o0O0o.o00o0O, mapOooO00o);
        } catch (Exception unused) {
        }
    }

    public void OooO00o(o000O0 o000o0, o0000O o0000o, o000O00O o000o00o) {
        try {
            o0OOOO00 o0oooo00 = o000o00o.getBaseAdConfig().OooO00o;
            if (o000o0 != null) {
                HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o000o0.OooOOo, o0O0o.o00oO0o);
                OooO00o(mapOooO00o, o0000o.OooO00o, o000o00o.getBiddingEcpm() + "");
                if (o0000o.OooO00o.OooOO0O == 1 && o000o0.OooOOo.OooOo.OooO0OO.get("biddingFloor") != null) {
                    mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - o000o0.OooOOo.OooOo.OooO0OO.get("biddingFloor").longValue()) + "");
                } else if (o0000o.OooO00o.OooOO0O == 2 && o000o0.OooOOo.OooOo.OooO0OO.get("fallBackFloor") != null) {
                    mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - o000o0.OooOOo.OooOo.OooO0OO.get("fallBackFloor").longValue()) + "");
                } else if (o0000o.OooO00o.OooOO0O == 0) {
                    if (o000o0.OooOOo.OooOo.OooO0OO.get(o0000o.OooO00o.OooOOO + "") != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(SystemClock.elapsedRealtime() - o000o0.OooOOo.OooOo.OooO0OO.get(o0000o.OooO00o.OooOOO + "").longValue());
                        sb.append("");
                        mapOooO00o.put("duration", sb.toString());
                    }
                }
                Long l = o000o0.OooOOo.OooOo.OooO0o0.get(o0oooo00.OooO0Oo + o0oooo00.OooO0o0 + "LoadSuc");
                if (l != null && l.longValue() > 0) {
                    JSONObject jSONObject = new JSONObject();
                    if (!TextUtils.isEmpty(o000o00o.csjPriceMethod)) {
                        jSONObject.put(o0O0o.o00O00o, o000o00o.csjPriceMethod);
                    }
                    jSONObject.put("ubixm_ads_render_duration", (SystemClock.elapsedRealtime() - l.longValue()) + "");
                    mapOooO00o.put(o0O0o.o000oo, jSONObject.toString());
                }
                mapOooO00o.put(o0O0o.o00OOooo, o000o0.OooO0OO.OooOO0o ? "1" : "2");
                o0oOOo.OooO00o(o0O0o.oo000o, mapOooO00o);
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public void OooO0O0(String str) {
        oO00o00O.OooO0O0(OooO00o, str);
    }

    public void OooO00o(o000O0 o000o0, o000O00O o000o00o) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o000o0.OooOOo, o0O0o.o0Oo0oo);
            OooO00o(mapOooO00o, o000o00o.getBaseAdConfig().OooO00o, o000o00o.getBiddingEcpm() + "");
            mapOooO00o.put(o0O0o.oooo00o, o0oO0Ooo.OooO0O0 + "");
            o0oOOo.OooO00o(o0O0o.o0OOO0o, mapOooO00o);
        } catch (Exception unused) {
        }
    }

    public void OooO00o(o000O0 o000o0, o000O00O o000o00o, String str) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o000o0.OooOOo, str);
            OooO00o(mapOooO00o, o000o00o.getBaseAdConfig().OooO00o, o000o00o.getBiddingEcpm() + "");
            mapOooO00o.put(o0O0o.oooo00o, o0oO0Ooo.OooO0O0 + "");
            if (o0O0o.oo0o0Oo.equals(str)) {
                mapOooO00o.put(o0O0o.o000o0O0, o0O0o.o00000O);
            } else if (o0O0o.o0O0O00.equals(str)) {
                mapOooO00o.put(o0O0o.o000o0O0, o0O0o.o00000OO);
            } else if (o0O0o.o000OOo.equals(str)) {
                mapOooO00o.put(o0O0o.o000o0O0, o0O0o.o00000Oo);
            } else if (o0O0o.o000000.equals(str)) {
                mapOooO00o.put(o0O0o.o000o0O0, "isReady false");
            } else if (o0O0o.o000000O.equals(str)) {
                mapOooO00o.put(o0O0o.o000o0O0, o0O0o.o0000Ooo);
            } else if (o0O0o.o000000o.equals(str)) {
                mapOooO00o.put(o0O0o.o000o0O0, o0O0o.o00000oO);
            } else if (o0O0o.o00000.equals(str)) {
                mapOooO00o.put(o0O0o.o000o0O0, "素材物料异常");
            }
            mapOooO00o.put(o0O0o.oooo00o, o0oO0Ooo.OooO0O0 + "");
            o0oOOo.OooO00o(o0O0o.o0OO00O, mapOooO00o);
        } catch (Exception e) {
            oO00o00O.OooO0O0("-----AbsController", "e " + e.getMessage());
        }
    }

    public void OooO00o(o000O0 o000o0, o0000O o0000o, ErrorInfo errorInfo, String str, String str2) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o000o0.OooOOo, str2);
            OooO00o(mapOooO00o, o0000o.OooO00o, "");
            mapOooO00o.put(o0O0o.o000o0O0, errorInfo.msg);
            mapOooO00o.put(o0O0o.o000o0Oo, errorInfo.platFormCode);
            mapOooO00o.put(o0O0o.o000o0o0, errorInfo.platFormMsg);
            HashMap<String, Long> map = o000o0.OooOOo.OooOo.OooO0o0;
            if (map != null) {
                if (map.get(o0000o.OooO00o.OooO0Oo + o0000o.OooO00o.OooO0o0) != null) {
                    mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - o000o0.OooOOo.OooOo.OooO0o0.get(o0000o.OooO00o.OooO0Oo + o0000o.OooO00o.OooO0o0).longValue()) + "");
                }
            }
            o0oOOo.OooO00o(str, mapOooO00o);
        } catch (Exception unused) {
        }
    }

    public void OooO00o(o000O0 o000o0, o0000O o0000o, ErrorInfo errorInfo) {
        try {
            HashMap<String, String> mapOooO00o = o0oOOo.OooO00o(o000o0.OooOOo, o0O0o.o0ooOO0);
            OooO00o(mapOooO00o, o0000o.OooO00o, "");
            mapOooO00o.put(o0O0o.o000o0O0, errorInfo.msg);
            mapOooO00o.put(o0O0o.o000o0Oo, errorInfo.platFormCode);
            if (ErrorCode.appIdError.equals(errorInfo.platFormCode) && o0000o.OooO00o.OooO0OO == 4) {
                mapOooO00o.put(o0O0o.o000o0o0, oO00o00.networkErrorMsg);
            } else if (o0000o.OooO00o.OooO0OO == 23 && errorInfo.platFormMsg.contains("UNKNOWN_ERROR")) {
                mapOooO00o.put(o0O0o.o000o0o0, "UNKNOWN_ERROR");
            } else {
                mapOooO00o.put(o0O0o.o000o0o0, errorInfo.platFormMsg);
            }
            HashMap<String, Long> map = o000o0.OooOOo.OooOo.OooO0o0;
            if (map != null) {
                if (map.get(o0000o.OooO00o.OooO0Oo + o0000o.OooO00o.OooO0o0 + "LoadSuc") != null) {
                    mapOooO00o.put("duration", (SystemClock.elapsedRealtime() - o000o0.OooOOo.OooOo.OooO0o0.get(o0000o.OooO00o.OooO0Oo + o0000o.OooO00o.OooO0o0 + "LoadSuc").longValue()) + "");
                }
            }
            o0oOOo.OooO00o(o0O0o.o00oO0O, mapOooO00o);
        } catch (Exception unused) {
        }
    }

    public HashMap<String, String> OooO00o(HashMap<String, String> map, o0OOOO00 o0oooo00, String str) {
        map.put(o0O0o.o000Oo0O, o0oooo00.OooO0OO + "");
        map.put(o0O0o.o000Oo, o0oooo00.OooO0o0);
        map.put(o0O0o.o000o0o, o0OO000o.OooO0O0(o0oooo00.OooO0OO));
        if (o0oooo00.OooOO0O == 1) {
            if (!TextUtils.isEmpty(str)) {
                map.put(o0O0o.o000Ooo0, str);
            }
        } else {
            map.put(o0O0o.o000Ooo0, o0oooo00.OooO + "");
        }
        map.put("bid_type", o0oooo00.OooOO0O + "");
        if (o0oooo00.OooOOo0 == 2) {
            map.put(o0O0o.o000oo0, this.OooO0O0.OooOOo.OooOOO0 + "");
            map.put(o0O0o.o000oo00, this.OooO0O0.OooOOo.OooOO0o + "");
        }
        map.put(o0O0o.o000OoOO, o0oooo00.OooOO0 + "");
        if (o0oooo00.OooOO0O == 0) {
            map.put(o0O0o.o000OoOo, o0oooo00.OooOOO + "");
        }
        return map;
    }

    public boolean OooO00o(o000O0 o000o0) {
        return o000o0.OooO0o0;
    }

    public void OooO00o(String str, String str2) {
        oO00o00O.OooO0O0(str, str2);
    }

    public boolean OooO00o(o000O00O o000o00o) {
        if (o000o00o == null) {
            return false;
        }
        try {
            if (!o0OO000.OooO0OO.OooO.equals(o000o00o.adType)) {
                return false;
            }
            if (this.OooO0Oo.contains(Integer.valueOf(o000o00o.bannerAdapterHashCode))) {
                return true;
            }
            int i = o000o00o.bannerAdapterHashCode;
            if (i != 0) {
                this.OooO0Oo.add(Integer.valueOf(i));
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean OooO00o(ErrorInfo errorInfo) {
        if (errorInfo == null) {
            return false;
        }
        try {
            Object obj = errorInfo.object;
            if (obj instanceof o000O00O) {
                o000O00O o000o00o = (o000O00O) obj;
                if (!o0OO000.OooO0OO.OooO.equals(o000o00o.adType)) {
                    return false;
                }
                if (this.OooO0Oo.contains(Integer.valueOf(o000o00o.bannerAdapterHashCode))) {
                    return true;
                }
                int i = o000o00o.bannerAdapterHashCode;
                if (i != 0) {
                    this.OooO0Oo.add(Integer.valueOf(i));
                }
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public ErrorInfo OooO00o(o0OOOO00 o0oooo00, o000O0 o000o0) {
        if (o0oooo00.OooOO0 == o000o0.OooO0Oo.OooO0OO) {
            return null;
        }
        ErrorInfo errorInfo = new ErrorInfo(o0O0o.OoooOOo, o0O0o.OoooOo0);
        OooO00o(o000o0, o0oooo00, errorInfo);
        return errorInfo;
    }

    public boolean OooO00o(o000O0 o000o0, o0OOOO00 o0oooo00) {
        int i = o0oooo00.OooO0OO;
        try {
            if (this.OooO0OO.contains(Integer.valueOf(i))) {
                return true;
            }
            Class.forName(OooO00o(i));
            this.OooO0OO.add(Integer.valueOf(i));
            oO00o00O.OooO0Oo("已接入SDK: " + i + "  " + o0OO000.o0OO00O.OooO00o(i));
            return true;
        } catch (Throwable th) {
            OooO00o(o000o0, o0oooo00, new ErrorInfo(o0O0o.OoooO, o0O0o.OoooOO0));
            oO00o00O.OooO0OO("接入SDK检测异常: ", " Throwable：f" + th.getMessage());
            return false;
        }
    }

    public void OooO00o(o000O0 o000o0, o0OOOO00 o0oooo00, ErrorInfo errorInfo) {
        o0oOOo.OooO00o(o0O0o.OoooO0O, o0oOOo.OooO00o(o000o0.OooOOo, o0oooo00, errorInfo));
    }

    public static String OooO00o(int i) {
        switch (i) {
            case 1:
                return o0OO000.OooOOO0.OooO0o;
            case 2:
                return o0OO000.OooOOO0.OooO0Oo;
            case 3:
                return o0OO000.OooOOO0.OooO00o;
            case 4:
                return o0OO000.OooOOO0.OooO0o0;
            case 5:
                return o0OO000.OooOOO0.OooO0oo;
            case 6:
                return o0OO000.OooOOO0.OooO0O0;
            case 7:
                return o0OO000.OooOOO0.OooOOOO;
            case 8:
                return o0OO000.OooOOO0.OooO0oO;
            case 9:
                return o0OO000.OooOOO0.OooOO0o;
            case 10:
                return o0OO000.OooOOO0.OooO0OO;
            case 11:
            case 12:
            case 13:
            case 16:
            case 31:
            default:
                return null;
            case 14:
                return o0OO000.OooOOO0.OooOOOo;
            case 15:
                return o0OO000.OooOOO0.OooOO0;
            case 17:
                return o0OO000.OooOOO0.OooO;
            case 18:
                return o0OO000.OooOOO0.OooOO0O;
            case 19:
                return o0OO000.OooOOO0.OooOOO0;
            case 20:
                return o0OO000.OooOOO0.OooOOo0;
            case 21:
                return o0OO000.OooOOO0.OooOOO;
            case 22:
                return o0OO000.OooOOO0.OooOOo;
            case 23:
                return o0OO000.OooOOO0.OooOOoo;
            case 24:
                return o0OO000.OooOOO0.OooOo00;
            case 25:
                return o0OO000.OooOOO0.OooOo0o;
            case 26:
                return o0OO000.OooOOO0.OooOo0;
            case 27:
                return o0OO000.OooOOO0.OooOo0O;
            case 28:
                return o0OO000.OooOOO0.OooOo;
            case 29:
                return o0OO000.OooOOO0.OooOoO0;
            case 30:
                return o0OO000.OooOOO0.OooOoO;
            case 32:
                return o0OO000.OooOOO0.OooOoOO;
            case 33:
                return o0OO000.OooOOO0.OooOoo0;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:773:0x06cc A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String OooO00o(String str, int i) {
        switch (i) {
            case 1:
                str.hashCode();
                switch (str) {
                    case "1":
                        return o0OO000.o0Oo0oo.OooO0OO;
                    case "3":
                        return o0OO000.o0Oo0oo.OooO0o;
                    case "5":
                        return o0OO000.o0Oo0oo.OooO0Oo;
                    case "03":
                        return o0OO000.o0Oo0oo.OooO0o0;
                    case "04":
                        return o0OO000.o0Oo0oo.OooO0oO;
                    default:
                        return "";
                }
            case 2:
                str.hashCode();
                switch (str) {
                    case "1":
                        return o0OO000.OooOo00.OooO0OO;
                    case "3":
                        return o0OO000.OooOo00.OooO0oO;
                    case "5":
                        return o0OO000.OooOo00.OooO0o0;
                    case "7":
                        return o0OO000.OooOo00.OooO0Oo;
                    case "03":
                        return o0OO000.OooOo00.OooO0o;
                    case "04":
                        return o0OO000.OooOo00.OooO0oo;
                }
            case 3:
                str.hashCode();
                switch (str.hashCode()) {
                    case 49:
                        if (!str.equals("1")) {
                        }
                        break;
                    case 51:
                        if (!str.equals("3")) {
                        }
                        break;
                    case 53:
                        if (!str.equals("5")) {
                        }
                        break;
                    case 55:
                        if (!str.equals("7")) {
                        }
                        break;
                    case 1539:
                        if (!str.equals(o0OO000.OooO0OO.OooO0oo)) {
                        }
                        break;
                    default:
                        break;
                }
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Switch insn not found in header
                    	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:88)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:88)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:88)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
                    */
                /*
                    Method dump skipped, instruction units count: 2600
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ubixnow.ooooo.o00O0OO0.OooO00o(java.lang.String, int):java.lang.String");
            }

            public int OooO00o(String str) {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("advCo");
                        if (jSONObjectOptJSONObject == null) {
                            return 1;
                        }
                        String strOptString = jSONObjectOptJSONObject.optString(o0OO000.OooO0O0.OooO00o);
                        if ("5".equals(strOptString)) {
                            return 5;
                        }
                        if ("2".equals(strOptString)) {
                            return 2;
                        }
                    } catch (Exception e) {
                        oO00o00O.OooO00o(e);
                    }
                }
                return 1;
            }

            public oo00o OooO00o(o000O0 o000o0, o0O0ooO o0o0ooo) {
                oo00o oo00oVar = new oo00o();
                oo00oVar.OooO0OO = System.currentTimeMillis();
                o0000O o0000o = o0o0ooo.mBaseAdConfig;
                int i = o0000o.OooO00o.OooOO0O;
                if (i != 0 && i != 2) {
                    oo00oVar.OooO00o = o0000o.OooO0o;
                } else {
                    oo00oVar.OooO00o = o0000o.OooO0OO;
                }
                oo00oVar.OooO0O0 = o0o0ooo;
                oo00oVar.OooO0o = o000o0.OooO0Oo.OooO0OO;
                oo00oVar.OooO0o0 = o000o0.OooOO0o;
                oo00oVar.OooO = o000o0.OooO00o;
                o000O000 o000o000 = o000o0.OooO0OO;
                oo00oVar.OooO0Oo = o000o000.OooOOO0;
                oo00oVar.OooO0oO = o000o000.OooOO0O;
                oo00oVar.OooO0oo = o000o0.OooO0OO.OooOO0O + o0o0ooo.mBaseAdConfig.OooO00o.OooO0o0;
                return oo00oVar;
            }
        }
