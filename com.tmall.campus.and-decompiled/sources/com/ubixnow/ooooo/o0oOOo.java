package com.ubixnow.ooooo;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ubixnow.core.api.UMNConfigUserInfo;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TrackManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0oOOo {

    /* JADX INFO: compiled from: TrackManager.java */
    public static class OooO00o implements Runnable {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ Map OooO0O0;

        public OooO00o(String str, Map map) {
            this.OooO00o = str;
            this.OooO0O0 = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String strReplace = UUID.randomUUID().toString().replace("-", "");
                ooo0Oo0 ooo0oo0 = new ooo0Oo0();
                ooo0oo0.OooO0OO = System.currentTimeMillis();
                ooo0oo0.OooO0Oo = strReplace;
                ooo0oo0.OooO0o0 = this.OooO00o;
                ooo0oo0.OooO0o = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o0OoO0o);
                ooo0oo0.OooO0oO = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, "ad_type");
                ooo0oo0.OooO0oo = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000OOo0);
                ooo0oo0.OooO = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, "bid_type");
                ooo0oo0.OooOO0 = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000Oo0O);
                ooo0oo0.OooOO0O = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000Oo);
                ooo0oo0.OooOO0o = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000Ooo0);
                ooo0oo0.OooOOO0 = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000o00o);
                ooo0oo0.OooOOO = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000o0Oo);
                ooo0oo0.OooOOOO = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000o0o0);
                ooo0oo0.OooOOOo = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000o0o);
                ooo0oo0.OooOOo0 = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000Oooo);
                ooo0oo0.OooOOo = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000o000);
                ooo0oo0.OooOoO0 = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000OOoO);
                ooo0oo0.OooOOoo = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000o0O0);
                ooo0oo0.OooOo00 = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, "duration");
                ooo0oo0.OooOo0 = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000OOO);
                ooo0oo0.OooOo0o = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000o0O);
                ooo0oo0.OooOo = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000o0OO);
                ooo0oo0.OooOoO = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000o0oO);
                ooo0oo0.OooOoOO = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000o0oo);
                ooo0oo0.OooOoo0 = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000oOoo);
                ooo0oo0.OooOoo = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000oo00);
                ooo0oo0.OoooO0O = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000oo0);
                ooo0oo0.OooOooo = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000o00O);
                ooo0oo0.Oooo000 = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000o00);
                ooo0oo0.Oooo00O = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000OoOO);
                ooo0oo0.Oooo00o = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000OoOo);
                ooo0oo0.Oooo0 = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o00);
                ooo0oo0.Oooo0O0 = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.oooo00o);
                ooo0oo0.Oooo0OO = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000Oo00);
                ooo0oo0.Oooo0o0 = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000oooO);
                ooo0oo0.Oooo0oO = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o000oooo);
                ooo0oo0.Oooo0oo = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o00OOO);
                ooo0oo0.OoooOOO = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o00OOooo);
                ooo0oo0.OoooO = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o00OoOoO);
                ooo0oo0.Oooo = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o00OOOO0);
                ooo0oo0.OoooOO0 = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o00Oo000);
                ooo0oo0.o000oOoO = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, o0O0o.o00Oo00);
                ooo0oo0.Oooo0o = o0oOOo.OooO00o((Map<String, String>) this.OooO0O0, "extra");
                ooo0oo0.OooOo0O = o0oOOo.OooO0O0(this.OooO0O0);
                if (oO00o00O.OooO00o) {
                    try {
                        String strOooO00o = oO000o00.OooO00o("1001000010110000101000001000110110100000100011011010000010001101101000001000110110100000110101011010000011000010101000001100100110100000110110001010000011111111111101110110101111010000000110011001000010110001");
                        oO00o00O.OooO0O0(strOooO00o + "---event", o0OO000o.OooO00o(oO00o00O.OooO0OO("b8"), new String[]{ooo0oo0.OooO0o0, ooo0oo0.OooOOo, ooo0oo0.OooO0oo, ooo0oo0.OooO0oO, ooo0oo0.OooOo00, ooo0oo0.OooO0o, ooo0oo0.OooOo0, ooo0oo0.Oooo000, ooo0oo0.Oooo0, ooo0oo0.OooOoo, ooo0oo0.OooOoO0, ooo0oo0.OooOO0, ooo0oo0.OooOO0O, ooo0oo0.OooOOOo, ooo0oo0.OooO, ooo0oo0.OooOO0o, ooo0oo0.OooOOO0, ooo0oo0.Oooo00O, ooo0oo0.Oooo00o, ooo0oo0.Oooo0O0, ooo0oo0.Oooo0OO, ooo0oo0.Oooo0o0, ooo0oo0.OooOoo0, ooo0oo0.OooOoOO, ooo0oo0.OooOoO, ooo0oo0.OooOooO, ooo0oo0.OooOo0o, ooo0oo0.OooOo, ooo0oo0.OooOOO, ooo0oo0.OooOOOO, ooo0oo0.OooOOoo, ooo0oo0.OooO0OO + "", ooo0oo0.OooO0Oo, ooo0oo0.OooOOo0, ooo0oo0.Oooo0oO, ooo0oo0.Oooo0oo, ooo0oo0.Oooo, ooo0oo0.OoooO0O, oO000Oo0.OooO0OO(ooo0oo0.OooOo0O), oO000Oo0.OooO0OO(ooo0oo0.Oooo0o), ooo0oo0.OoooOOO, ooo0oo0.OoooO, ooo0oo0.OoooOO0, ooo0oo0.o000oOoO}));
                    } catch (Exception e) {
                        oO00o00O.OooO00o(e);
                    }
                }
                oO0O00O.OooOoO().OooO0O0(oO00O0oO.OooO0O0().OooO0O0(oO0o0o.OooO00o(ooo0oo0)));
            } catch (Exception e2) {
                oO00o00O.OooO00o(e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, String> OooO0O0(Map<String, String> map) {
        HashMap map2 = new HashMap();
        try {
            if (!TextUtils.isEmpty(map.get(o0O0o.o000oo))) {
                JSONObject jSONObject = new JSONObject(map.get(o0O0o.o000oo));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(jSONObject.getString(next))) {
                        map2.put(next, jSONObject.getString(next));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map2;
    }

    public static HashMap<String, String> OooO0OO(C23653o0 c23653o0, String str) {
        HashMap<String, String> mapOooO0O0 = OooO0O0(c23653o0, str);
        try {
            if (!TextUtils.isEmpty(c23653o0.OooO0o)) {
                mapOooO0O0.put(o0O0o.o000OOO, c23653o0.OooO0o);
            }
            mapOooO0O0.put("duration", c23653o0.OooOo0);
            mapOooO0O0.put(o0O0o.o000oooo, "0");
            if (!TextUtils.isEmpty(c23653o0.OooO0Oo)) {
                mapOooO0O0.put(o0O0o.o000o00O, c23653o0.OooO0Oo);
            }
            if (!TextUtils.isEmpty(c23653o0.OooO0o0)) {
                mapOooO0O0.put(o0O0o.o000o00o, c23653o0.OooO0o0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return mapOooO0O0;
    }

    public static HashMap<String, String> OooO0Oo(C23653o0 c23653o0, String str, String str2) {
        HashMap<String, String> mapOooO0O0 = OooO0O0(c23653o0, str);
        mapOooO0O0.put(o0O0o.oooo00o, o0oO0Ooo.OooO0O0 + "");
        mapOooO0O0.put(o0O0o.o000o00o, c23653o0.OooO0o0 + "");
        mapOooO0O0.put(o0O0o.o000o0oo, c23653o0.OooOO0O + "");
        mapOooO0O0.put(o0O0o.o000o0oO, c23653o0.OooOO0 + "");
        mapOooO0O0.put(o0O0o.o000OoOO, c23653o0.OooO0OO + "");
        mapOooO0O0.put(o0O0o.o000oo0, c23653o0.OooOOO0 + "");
        if (!str.equals(o0O0o.o00O0oo0) && !str.equals(o0O0o.o00O0ooo)) {
            mapOooO0O0.put(o0O0o.o000Ooo0, c23653o0.OooOoO0.OooO00o + "");
            mapOooO0O0.put(o0O0o.o000Oo0O, c23653o0.OooOoO0.OooO0O0 + "");
            mapOooO0O0.put(o0O0o.o000Oo, c23653o0.OooOoO0.OooO0OO + "");
            mapOooO0O0.put(o0O0o.o000o0o, c23653o0.OooOoO0.OooO0Oo + "");
            mapOooO0O0.put(o0O0o.o000oo00, c23653o0.OooOO0o + "");
        }
        mapOooO0O0.put("bid_type", "1");
        mapOooO0O0.put(o0O0o.o000oOoo, c23653o0.OooOOOO + "");
        mapOooO0O0.put("duration", "" + (SystemClock.elapsedRealtime() - c23653o0.OooOo.OooO));
        if (!TextUtils.isEmpty(c23653o0.OooO0o)) {
            mapOooO0O0.put(o0O0o.o000OOO, c23653o0.OooO0o);
        }
        if (!TextUtils.isEmpty(str2)) {
            mapOooO0O0.put(o0O0o.o000o0O0, str2);
        }
        return mapOooO0O0;
    }

    public static HashMap<String, String> OooO0o0(C23653o0 c23653o0, String str, String str2) {
        HashMap<String, String> mapOooO0O0 = OooO0O0(c23653o0, o0O0o.o00O00oO);
        if (!TextUtils.isEmpty(c23653o0.OooO0o)) {
            mapOooO0O0.put(o0O0o.o000OOO, c23653o0.OooO0o);
        }
        if (!TextUtils.isEmpty(str)) {
            mapOooO0O0.put(o0O0o.o000Oo0O, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            mapOooO0O0.put(o0O0o.o000Oo, str2);
        }
        mapOooO0O0.remove(o0O0o.o000o00);
        return mapOooO0O0;
    }

    public static String OooO00o(Map<String, String> map, String str) {
        try {
            return map.containsKey(str) ? map.get(str) : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static void OooO00o(String str, Map<String, String> map) {
        if (o0OO000.o000oOoO.OooO0o0 != null) {
            String strOooO00o = OooO00o(map, o0O0o.o000o000);
            if (o0OO000.o000oOoO.OooO0o0.contains("none")) {
                return;
            }
            if (!o0OO000.o000oOoO.OooO0o0.contains("all") && !TextUtils.isEmpty(strOooO00o) && !o0OO000.o000oOoO.OooO0o0.contains(strOooO00o)) {
                return;
            }
        }
        C23660u.OooO00o("ubixnow_track").OooO0OO(new OooO00o(str, map));
    }

    public static HashMap<String, String> OooO0o0(C23653o0 c23653o0, String str) {
        return OooO0O0(c23653o0, str);
    }

    public static HashMap<String, String> OooO0O0(C23653o0 c23653o0, String str, String str2) {
        HashMap<String, String> mapOooO0O0 = OooO0O0(c23653o0, str);
        mapOooO0O0.put("duration", "" + (SystemClock.elapsedRealtime() - c23653o0.OooOo.OooO0oo));
        if (!TextUtils.isEmpty(c23653o0.OooO0o)) {
            mapOooO0O0.put(o0O0o.o000OOO, c23653o0.OooO0o);
        }
        mapOooO0O0.put("bid_type", "1");
        if (!TextUtils.isEmpty(str2)) {
            mapOooO0O0.put(o0O0o.o000o0O0, str2);
        }
        return mapOooO0O0;
    }

    public static HashMap<String, String> OooO0OO(C23653o0 c23653o0, String str, String str2) {
        HashMap<String, String> mapOooO0O0 = OooO0O0(c23653o0, str);
        try {
            if (!TextUtils.isEmpty(c23653o0.OooO0o)) {
                mapOooO0O0.put(o0O0o.o000OOO, c23653o0.OooO0o);
            }
            if (!TextUtils.isEmpty(c23653o0.OooO0o0)) {
                mapOooO0O0.put(o0O0o.o000o00o, c23653o0.OooO0o0);
            }
            if (!TextUtils.isEmpty(str2)) {
                mapOooO0O0.put(o0O0o.o000o0O0, str2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return mapOooO0O0;
    }

    public static void OooO00o(String str, Map<String, String> map, o0000O o0000o) {
        map.put(o0O0o.o000o000, o0O0o.o000OO00);
        map.put(o0O0o.o0OoO0o, o0000o.OooO0O0);
        map.put(o0O0o.o000OOo0, o0000o.OooO0oO);
        map.put(o0O0o.o000Oo0O, o0000o.OooO00o.OooO0OO + "");
        map.put(o0O0o.o000Oo0o, o0000o.OooO00o.OooO0Oo);
        map.put(o0O0o.o000Oo, o0000o.OooO00o.OooO0o0);
        if (!TextUtils.isEmpty(o0000o.OooOOO.OooOo0O)) {
            map.put(o0O0o.o00Oo000, o0000o.OooOOO.OooOo0O + "");
        }
        if (!TextUtils.isEmpty(o0000o.OooOOO.OooOo0o)) {
            map.put(o0O0o.o00Oo00, o0000o.OooOOO.OooOo0o + "");
        }
        if (o0000o.OooO > 0) {
            map.put(o0O0o.o000o00o, o0000o.OooO + "");
        }
        if (o0000o.OooO0oo > 0) {
            map.put(o0O0o.o000OOO, o0000o.OooO0oo + "");
        }
        OooO00o(str, map);
    }

    public static HashMap<String, String> OooO0O0(C23653o0 c23653o0, String str) {
        HashMap<String, String> map = new HashMap<>();
        try {
            map.put(o0O0o.o000o000, str);
            map.put(o0O0o.o000OOo0, c23653o0.OooO0oO);
            map.put(o0O0o.o0OoO0o, c23653o0.OooO00o);
            map.put("ad_type", c23653o0.OooO0O0);
            map.put(o0O0o.o000o00, c23653o0.OooO + "");
            if (c23653o0.OooOo00 > 0) {
                map.put(o0O0o.o00OoOoO, c23653o0.OooOo00 + "");
            }
            if (c23653o0.OooOOOo > 0) {
                map.put(o0O0o.o00OOO, c23653o0.OooOOOo + "");
            }
            if (c23653o0.OooOOo > 0) {
                map.put(o0O0o.o00, c23653o0.OooOOo + "");
            }
            if (!TextUtils.isEmpty(c23653o0.OooOOoo)) {
                map.put(o0O0o.o00OOOO0, c23653o0.OooOOoo + "");
            }
            if (!TextUtils.isEmpty(c23653o0.OooOo0O)) {
                map.put(o0O0o.o00Oo000, c23653o0.OooOo0O + "");
            }
            if (!TextUtils.isEmpty(c23653o0.OooOo0o)) {
                map.put(o0O0o.o00Oo00, c23653o0.OooOo0o + "");
            }
        } catch (Exception e) {
            oO00o00O.OooO0O0("-----buildLoadAdMap", "----e " + e.getMessage());
            e.printStackTrace();
        }
        return map;
    }

    public static HashMap<String, String> OooO0Oo(C23653o0 c23653o0, String str) {
        return OooO0O0(c23653o0, str);
    }

    public static HashMap<String, String> OooO00o(String str) {
        HashMap<String, String> map = new HashMap<>();
        try {
            map.put(o0O0o.o000o000, str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("location", C23663x.OooO00o ? "1" : "0");
            jSONObject.put(o0O0o.o00Oo0O0, C23663x.OooO0oo ? "1" : "0");
            jSONObject.put(o0O0o.o00Oo0O, C23663x.OooO0O0 ? "1" : "0");
            jSONObject.put(o0O0o.o00Oo0Oo, C23663x.OooO0oO ? "1" : "0");
            jSONObject.put(o0O0o.o00Oo0o0, C23663x.OooO0o ? "1" : "0");
            jSONObject.put(o0O0o.o00Oo0o, C23663x.OooO0Oo ? "1" : "0");
            jSONObject.put(o0O0o.o00Oo0oO, C23663x.OooOOOO);
            jSONObject.put(o0O0o.o00Oo0oo, C23663x.OooO0OO ? "1" : "0");
            jSONObject.put(o0O0o.o0oOO, C23663x.OooOOO);
            jSONObject.put(o0O0o.o00Oo, C23663x.OooO0o0 ? "1" : "0");
            jSONObject.put(o0O0o.o00OoO00, C23663x.OooO ? "1" : "0");
            jSONObject.put(o0O0o.o00OoO0, C23663x.OooOO0 ? "1" : "0");
            jSONObject.put(o0O0o.o00OoO0o, o0000O0O.OooO0oO);
            map.put(o0O0o.o000oo, jSONObject.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    public static HashMap<String, String> OooO00o(String str, long j) {
        HashMap<String, String> map = new HashMap<>();
        try {
            map.put(o0O0o.o000o000, str);
            map.put("duration", j + "");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    public static HashMap<String, String> OooO00o(String str, String str2, String str3) {
        HashMap<String, String> map = new HashMap<>();
        try {
            map.put(o0O0o.o000o000, str);
            if (!TextUtils.isEmpty(str2)) {
                map.put(o0O0o.o000o0O0, str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                map.put(o0O0o.o000oooo, str3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    public static HashMap<String, String> OooO00o(C23653o0 c23653o0, o0OOOO00 o0oooo00, ErrorInfo errorInfo) {
        HashMap<String, String> mapOooO0O0 = OooO0O0(c23653o0, errorInfo.code);
        try {
            if (!TextUtils.isEmpty(c23653o0.OooO0o)) {
                mapOooO0O0.put(o0O0o.o000OOO, c23653o0.OooO0o);
            }
            if (!TextUtils.isEmpty(c23653o0.OooO0Oo)) {
                mapOooO0O0.put(o0O0o.o000o00O, c23653o0.OooO0Oo);
            }
            if (!TextUtils.isEmpty(c23653o0.OooO0o0)) {
                mapOooO0O0.put(o0O0o.o000o00o, c23653o0.OooO0o0);
            }
            mapOooO0O0.put("bid_type", o0oooo00.OooOO0O + "");
            mapOooO0O0.put(o0O0o.o000Oo0O, o0oooo00.OooO0OO + "");
            mapOooO0O0.put(o0O0o.o000Oo, o0oooo00.OooO0o0);
            mapOooO0O0.put(o0O0o.o000o0O0, errorInfo.msg);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return mapOooO0O0;
    }

    public static HashMap<String, String> OooO00o(C23653o0 c23653o0) {
        HashMap<String, String> mapOooO0O0 = OooO0O0(c23653o0, o0O0o.oo00o);
        mapOooO0O0.remove(o0O0o.o000o00);
        return mapOooO0O0;
    }

    public static HashMap<String, String> OooO00o(C23653o0 c23653o0, String str, String str2) {
        HashMap<String, String> mapOooO0O0 = OooO0O0(c23653o0, str);
        mapOooO0O0.put("duration", "" + (SystemClock.elapsedRealtime() - c23653o0.OooOo.OooO0oo));
        mapOooO0O0.put("bid_type", "1");
        if (!TextUtils.isEmpty(c23653o0.OooO0o)) {
            mapOooO0O0.put(o0O0o.o000OOO, c23653o0.OooO0o);
        }
        if (!TextUtils.isEmpty(str2)) {
            mapOooO0O0.put(o0O0o.o000o0O0, str2);
        }
        return mapOooO0O0;
    }

    public static HashMap<String, String> OooO00o(C23653o0 c23653o0, String str) {
        HashMap<String, String> mapOooO0O0 = OooO0O0(c23653o0, str);
        try {
            if (!TextUtils.isEmpty(c23653o0.OooO0o)) {
                mapOooO0O0.put(o0O0o.o000OOO, c23653o0.OooO0o);
            }
            if (!TextUtils.isEmpty(c23653o0.OooO0Oo)) {
                mapOooO0O0.put(o0O0o.o000o00O, c23653o0.OooO0Oo);
            }
            mapOooO0O0.put(o0O0o.o000o00, c23653o0.OooO + "");
            if (!TextUtils.isEmpty(c23653o0.OooO0o0)) {
                mapOooO0O0.put(o0O0o.o000o00o, c23653o0.OooO0o0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return mapOooO0O0;
    }

    public static HashMap<String, String> OooO00o(HashMap<String, String> map, o000O00O o000o00o) {
        try {
            if (o000o00o.getAbsBaseAdapter() instanceof o00oOoo) {
                o00oOoo o00oooo = (o00oOoo) o000o00o.getAbsBaseAdapter();
                if (o00oooo.isReportSucc) {
                    boolean z = o00oooo.isReportFail;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(o0O0o.o00O00OO, (z ? 1 : 0) + "");
                    jSONObject.put(o0O0o.o00O00Oo, o00oooo.biddingLossWinPrice + "");
                    jSONObject.put(o0O0o.o00O00o0, o00oooo.biddingWinSecondPrice + "");
                    map.put(o0O0o.o000oo, jSONObject.toString());
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        return map;
    }

    public static HashMap<String, String> OooO00o(o000O00O o000o00o, String str) {
        HashMap<String, String> map = new HashMap<>();
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(C23661v.OooO00o().OooO0O0)) {
                    jSONObject.put("mubix_oaid", C23661v.OooO00o().OooO0O0);
                }
                UMNConfigUserInfo uMNConfigUserInfo = o0000O0O.OooO0o0;
                if (uMNConfigUserInfo != null && !TextUtils.isEmpty(uMNConfigUserInfo.getChannel())) {
                    jSONObject.put("mubix_channel", o0000O0O.OooO0o0.getChannel());
                }
                UMNConfigUserInfo uMNConfigUserInfo2 = o0000O0O.OooO0o0;
                if (uMNConfigUserInfo2 != null && !TextUtils.isEmpty(uMNConfigUserInfo2.getSubChannel())) {
                    jSONObject.put("mubix_sub_channel", o0000O0O.OooO0o0.getSubChannel());
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("mubix_ad_image_url", str);
                }
                UMNConfigUserInfo uMNConfigUserInfo3 = o0000O0O.OooO0o0;
                if (uMNConfigUserInfo3 != null && !TextUtils.isEmpty(uMNConfigUserInfo3.getUserId())) {
                    jSONObject.put("mubix_uid", o0000O0O.OooO0o0.getUserId());
                }
                map.put(o0O0o.o000oo, jSONObject.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            map.put(o0O0o.o000o000, o0O0o.o000O0oO);
            map.put(o0O0o.o000OOo0, o000o00o.getBaseAdConfig().OooOOO.OooO0oO);
            map.put(o0O0o.o0OoO0o, o000o00o.getBaseAdConfig().OooOOO.OooO00o);
            map.put("ad_type", o000o00o.getBaseAdConfig().OooOOO.OooO0O0);
            map.put(o0O0o.o000OOO, o000o00o.getBaseAdConfig().OooOOO.OooO0o);
            map.put(o0O0o.o00OOO, o000o00o.getBaseAdConfig().OooOOO.OooOOOo + "");
            o0OOOO00 o0oooo00 = o000o00o.getBaseAdConfig().OooO00o;
            map.put(o0O0o.o000Oo0O, o0oooo00.OooO0OO + "");
            map.put(o0O0o.o000Oo, o0oooo00.OooO0o0);
            map.put(o0O0o.o000o0o, o0OO000o.OooO0O0(o0oooo00.OooO0OO));
            map.put(o0O0o.o000OoOO, o0oooo00.OooOO0 + "");
            if (o000o00o.getBaseAdConfig().OooOOO.OooOo00 > 0) {
                map.put(o0O0o.o00OoOoO, o000o00o.getBaseAdConfig().OooOOO.OooOo00 + "");
            }
            if (o0oooo00.OooOO0O == 1) {
                map.put(o0O0o.o000Ooo0, o000o00o.getBiddingEcpm() + "");
            } else {
                map.put(o0O0o.o000Ooo0, o0oooo00.OooO + "");
            }
            map.put("bid_type", o0oooo00.OooOO0O + "");
            try {
                map.put(o0O0o.o000Oo00, new JSONObject(o0oooo00.OooOOO0).getJSONObject("advCo").getString(o000O0o.OooO00o));
            } catch (Exception unused) {
                map.put(o0O0o.o000Oo00, "0");
            }
            if (!TextUtils.isEmpty(o000o00o.getBaseAdConfig().OooOOO.OooOo0O)) {
                map.put(o0O0o.o00Oo000, o000o00o.getBaseAdConfig().OooOOO.OooOo0O + "");
            }
            if (!TextUtils.isEmpty(o000o00o.getBaseAdConfig().OooOOO.OooOo0o)) {
                map.put(o0O0o.o00Oo00, o000o00o.getBaseAdConfig().OooOOO.OooOo0o + "");
            }
        } catch (Exception e2) {
            oO00o00O.OooO00o(e2);
        }
        return map;
    }

    public static String OooO00o(String str, String str2) {
        return TextUtils.isEmpty(str2) ? "" : String.format("【%s:%s】", str, str2);
    }
}
