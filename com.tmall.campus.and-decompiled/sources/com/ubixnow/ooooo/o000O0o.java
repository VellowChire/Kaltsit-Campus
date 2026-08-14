package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.utils.BaseUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: compiled from: SdkPlusConfig.java */
/* JADX INFO: loaded from: classes8.dex */
public class o000O0o {
    public static final String OooO = "jd_shake_sensitive";
    public static String OooO00o = "10100000110101011010000011001101101000001111111110100000110000111010000011010100101000001101001010100000111111111010000011010100101000001101100110100000110100001010000011000101";
    public static String OooO0O0 = "101000001101010110100000110011011010000011111111101000001100001110100000110101001010000011010010101000001111111110100000110100001010000011000101101000001101001010100000110000111010000011000101101000001100111010100000110101001010000011111111101000001100110110100000110010011010000011001110";
    public static String OooO0OO = "101000001101010110100000110011011010000011111111101000001100001110100000110101001010000011010010101000001111111110100000110100001010000011000101101000001101001010100000110000111010000011000101101000001100111010100000110101001010000011111111101000001100110110100000110000011010000011011000";
    public static String OooO0Oo = "1010000011010101101000001100110110100000111111111010000011000011101000001101010010100000110100101010000011111111101000001100110010100000110010011010000011001101101000001100100110100000110101001010000011111111101000001100110110100000110000011010000011011000";
    public static String OooO0o = "1010000011010101101000001100110110100000111111111010000011000011101000001101010010100000110100101010000011111111101000001101001010100000110001011010000011000111101000001100100110100000110011111010000011001110";
    public static String OooO0o0 = "10100000110101011010000011001101101000001111111110100000110000111010000011010100101000001101001010100000111111111010000011010100101000001100100110100000110011011010000011000101101000001111111110100000110010011010000011001110101000001101010010100000110001011010000011010010101000001101011010100000110000011010000011001100";
    public static String OooO0oO = "101000001101010110100000110011011010000011111111101000001100001110100000110101001010000011010010101000001111111110100000110100111010000011001011101000001100100110100000110100001010000011111111101000001101001010100000110001011010000011000111101000001100100110100000110011111010000011001110";
    public static final String OooO0oo = "banner_refresh_time";
    public static final String OooOO0 = "2";
    public static final String OooOO0O = "3";
    public static final String OooOO0o = "1";
    public static final String OooOOO = "3";
    public static final String OooOOO0 = "2";
    private static final String OooOOOO = "------SdkPlusConfig";
    public static boolean OooOOOo;
    public static int OooOOo0;
    public boolean OooOoO;
    public boolean OooOoO0;
    public boolean OooOoOO;
    public int Oooo;
    public int OoooO00;
    public int OooOOo = 0;
    public int OooOOoo = -1;
    public int OooOo00 = -1;
    public int OooOo0 = 0;
    public long OooOo0O = 0;
    public ArrayList<Integer> OooOo0o = new ArrayList<>();
    public ArrayList<Integer> OooOo = new ArrayList<>();
    public int OooOoo0 = 30;
    public float OooOoo = 0.5f;
    public String OooOooO = "";
    public int OooOooo = 1;
    public double Oooo000 = 1.0d;
    public int Oooo00O = 0;
    public int Oooo00o = 2;
    public String Oooo0 = "1";
    public boolean Oooo0O0 = false;
    public boolean Oooo0OO = true;
    public String Oooo0o0 = "";
    public int Oooo0o = 0;
    public String Oooo0oO = "";
    public long Oooo0oo = 0;

    public static void OooO(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            if (OooO00o(jSONObject, "splash_show_timeout")) {
                o000o0o.Oooo0oo = (long) (Double.parseDouble(jSONObject.optString("splash_show_timeout")) * 1000.0d);
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public static void OooO00o(long j) {
        boolean z;
        try {
            if (!OooOOOo && j > 0) {
                long jOooO0Oo = oO00OOOo.OooO0Oo(o0OO000.o000000O.Oooo);
                if (jOooO0Oo <= 0) {
                    oO00OOOo.OooO00o(o0OO000.o000000O.Oooo, j);
                    return;
                }
                if (OooOOo0 == 1) {
                    z = j - jOooO0Oo > 259200000;
                    OooOOOo = z;
                    if (z) {
                        oO00OOOo.OooO00o(o0OO000.o000000O.Oooo0oo, Boolean.TRUE);
                        return;
                    }
                    return;
                }
                if (jOooO0Oo > j) {
                    oO00OOOo.OooO00o(o0OO000.o000000O.Oooo, j);
                    return;
                }
                z = j - jOooO0Oo > 259200000;
                OooOOOo = z;
                if (z) {
                    oO00OOOo.OooO00o(o0OO000.o000000O.Oooo0oo, Boolean.TRUE);
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public static o000O0o OooO0O0(String str) {
        o000O0o o000o0o = new o000O0o();
        try {
            if (!TextUtils.isEmpty(str)) {
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0O0("----json", str);
                }
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("advCo");
                if (jSONObjectOptJSONObject != null) {
                    if (OooOOOo || oO00o00O.OooO00o()) {
                        OooOOO(jSONObjectOptJSONObject, o000o0o);
                        OooO00o(o000o0o);
                        OooOOOO(jSONObjectOptJSONObject, o000o0o);
                        OooOOOo(jSONObjectOptJSONObject, o000o0o);
                    }
                    OooO00o(jSONObjectOptJSONObject, o000o0o);
                    OooO0O0(jSONObjectOptJSONObject, o000o0o);
                    OooO0o0(jSONObjectOptJSONObject, o000o0o);
                    OooOO0(jSONObjectOptJSONObject, o000o0o);
                    OooO0oO(jSONObjectOptJSONObject, o000o0o);
                    OooOO0O(jSONObjectOptJSONObject, o000o0o);
                    OooOO0o(jSONObjectOptJSONObject, o000o0o);
                    OooO0oo(jSONObjectOptJSONObject, o000o0o);
                    OooO0Oo(jSONObjectOptJSONObject, o000o0o);
                    OooO(jSONObjectOptJSONObject, o000o0o);
                    OooO0o(jSONObjectOptJSONObject, o000o0o);
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        return o000o0o;
    }

    private static void OooO0OO(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            o000o0o.Oooo000 = Double.parseDouble(jSONObject.optString("exchange_rate"));
        } catch (Exception unused) {
        }
    }

    public static void OooO0Oo(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            if (OooO00o(jSONObject, "dislike_switch_show_coord")) {
                o000o0o.Oooo0oO = jSONObject.optString("dislike_switch_show_coord");
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public static void OooO0o(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            if (OooO00o(jSONObject, "ks_slsy")) {
                o000o0o.OoooO00 = Integer.parseInt(jSONObject.optString("ks_slsy"));
            }
            if (OooO00o(jSONObject, "ks_slst")) {
                o000o0o.Oooo = Integer.parseInt(jSONObject.optString("ks_slst"));
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private static void OooO0o0(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            if (OooO00o(jSONObject, "init_type")) {
                o000o0o.OooOooo = Integer.parseInt(jSONObject.optString("init_type"));
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private static void OooO0oO(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            if (OooO00o(jSONObject, "material_size")) {
                o000o0o.Oooo0o0 = jSONObject.optString("material_size");
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private static void OooO0oo(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            if (OooO00o(jSONObject, "ubix_offset_height")) {
                o000o0o.Oooo0o = Integer.parseInt(jSONObject.optString("ubix_offset_height"));
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private static void OooOO0(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            if (OooO00o(jSONObject, "video_play_mute")) {
                o000o0o.Oooo0OO = jSONObject.optString("video_play_mute").equals("1");
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private static void OooOO0O(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            if (OooO00o(jSONObject, "video_play_policy")) {
                o000o0o.Oooo0 = jSONObject.optString("video_play_policy");
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private static void OooOO0o(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            if (OooO00o(jSONObject, "interstitial_type")) {
                String strOptString = jSONObject.optString("interstitial_type");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                boolean z = true;
                if (Integer.parseInt(strOptString) != 1) {
                    z = false;
                }
                o000o0o.Oooo0O0 = z;
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private static void OooOOO(JSONObject jSONObject, o000O0o o000o0o) {
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString(OooO00o);
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                int i = Integer.parseInt(strOptString);
                o000o0o.OooOOo = i;
                if (i == 1 || i == 2) {
                    String strOptString2 = jSONObject.optString(OooO0O0);
                    if (TextUtils.isEmpty(strOptString2)) {
                        return;
                    }
                    int i2 = Integer.parseInt(strOptString2);
                    o000o0o.OooOOoo = i2;
                    if (i2 >= 0 && i2 <= 10000) {
                        String strOptString3 = jSONObject.optString(OooO0OO);
                        if (TextUtils.isEmpty(strOptString3)) {
                            return;
                        }
                        int i3 = Integer.parseInt(strOptString3);
                        o000o0o.OooOo00 = i3;
                        if (i3 > 0 && i3 <= 10000 && o000o0o.OooOOoo <= i3) {
                            String strOptString4 = jSONObject.optString(OooO0Oo);
                            if (TextUtils.isEmpty(strOptString4)) {
                                o000o0o.OooOo0 = 0;
                            } else {
                                int i4 = Integer.parseInt(strOptString4);
                                o000o0o.OooOo0 = i4;
                                if (i4 < 0) {
                                    return;
                                }
                            }
                            String strOptString5 = jSONObject.optString(OooO0o0);
                            if (TextUtils.isEmpty(strOptString5)) {
                                o000o0o.OooOo0O = 0L;
                            } else {
                                long j = Integer.parseInt(strOptString5);
                                o000o0o.OooOo0O = j;
                                if (j < 0) {
                                    return;
                                }
                            }
                            String strOptString6 = jSONObject.optString(OooO0o);
                            o000o0o.OooOooO = strOptString6;
                            if (TextUtils.isEmpty(strOptString6)) {
                                return;
                            }
                            String[] strArrSplit = o000o0o.OooOooO.split("_");
                            if (strArrSplit.length != 4) {
                                return;
                            }
                            for (int i5 = 0; i5 < 4; i5++) {
                                int i6 = Integer.parseInt(strArrSplit[i5]);
                                if (i5 == 0 && (i6 <= 0 || i6 > 360)) {
                                    return;
                                }
                                if (i5 == 1 && (i6 <= 0 || i6 > 360)) {
                                    return;
                                }
                                if (i5 == 2 && (i6 <= 0 || i6 > 640)) {
                                    return;
                                }
                                if (i5 == 3 && (i6 <= 0 || i6 > 640)) {
                                    return;
                                }
                                o000o0o.OooOo0o.add(Integer.valueOf(i6));
                            }
                            if (o000o0o.OooOo0o.get(0).intValue() <= o000o0o.OooOo0o.get(1).intValue() && o000o0o.OooOo0o.get(2).intValue() <= o000o0o.OooOo0o.get(3).intValue()) {
                                o000o0o.OooOoO0 = true;
                                String strOptString7 = jSONObject.optString(OooO0oO);
                                if (!TextUtils.isEmpty(strOptString7)) {
                                    String[] strArrSplit2 = strOptString7.split("_");
                                    if (strArrSplit2.length != 4) {
                                        return;
                                    }
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        int i8 = Integer.parseInt(strArrSplit2[i7]);
                                        if (i7 == 0 && (i8 <= 0 || i8 > 360)) {
                                            return;
                                        }
                                        if (i7 == 1 && (i8 <= 0 || i8 > 360)) {
                                            return;
                                        }
                                        if (i7 == 2 && (i8 <= 0 || i8 > 640)) {
                                            return;
                                        }
                                        if (i7 == 3 && (i8 <= 0 || i8 > 640)) {
                                            return;
                                        }
                                        o000o0o.OooOo.add(Integer.valueOf(i8));
                                    }
                                    if (o000o0o.OooOo.get(0).intValue() > o000o0o.OooOo.get(1).intValue() || o000o0o.OooOo.get(2).intValue() > o000o0o.OooOo.get(3).intValue()) {
                                        o000o0o.OooOo.clear();
                                        return;
                                    }
                                }
                                oO00o00O.OooO0O0("----json", oO00o00O.OooO0OO("k6"));
                                return;
                            }
                            o000o0o.OooOo0o.clear();
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static void OooOOO0(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            o000o0o.OooOoo0 = Integer.parseInt(jSONObject.optString(OooO0oo));
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private static void OooOOOO(JSONObject jSONObject, o000O0o o000o0o) {
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString(OooO00o);
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                int i = Integer.parseInt(strOptString);
                o000o0o.OooOOo = i;
                if (i != 3) {
                    return;
                }
                String strOptString2 = jSONObject.optString(OooO0O0);
                if (TextUtils.isEmpty(strOptString2)) {
                    return;
                }
                int i2 = Integer.parseInt(strOptString2);
                o000o0o.OooOOoo = i2;
                if (i2 >= 0 && i2 <= 10000) {
                    String strOptString3 = jSONObject.optString(OooO0OO);
                    if (TextUtils.isEmpty(strOptString3)) {
                        return;
                    }
                    int i3 = Integer.parseInt(strOptString3);
                    o000o0o.OooOo00 = i3;
                    if (i3 > 0 && i3 <= 10000 && o000o0o.OooOOoo <= i3) {
                        String strOptString4 = jSONObject.optString(OooO0Oo);
                        if (TextUtils.isEmpty(strOptString4)) {
                            o000o0o.OooOo0 = 0;
                        } else {
                            int i4 = Integer.parseInt(strOptString4);
                            o000o0o.OooOo0 = i4;
                            if (i4 < 0) {
                                return;
                            }
                        }
                        String strOptString5 = jSONObject.optString(OooO0o0);
                        if (TextUtils.isEmpty(strOptString5)) {
                            o000o0o.OooOo0O = 0L;
                        } else {
                            long j = Integer.parseInt(strOptString5);
                            o000o0o.OooOo0O = j;
                            if (j < 0) {
                                return;
                            }
                        }
                        String strOptString6 = jSONObject.optString(OooO);
                        try {
                            if (TextUtils.isEmpty(strOptString6)) {
                                o000o0o.OooOoo = 0.5f;
                            } else {
                                float f = Float.parseFloat(strOptString6);
                                o000o0o.OooOoo = f;
                                if (f < 0.0f) {
                                    return;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        o000o0o.OooOoO = true;
                        oO00o00O.OooO0O0("----json", oO00o00O.OooO0OO("l3"));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private static void OooOOOo(JSONObject jSONObject, o000O0o o000o0o) {
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString(OooO00o);
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                int i = Integer.parseInt(strOptString);
                o000o0o.OooOOo = i;
                if (i != 4) {
                    return;
                }
                String strOptString2 = jSONObject.optString(OooO0O0);
                if (TextUtils.isEmpty(strOptString2)) {
                    return;
                }
                int i2 = Integer.parseInt(strOptString2);
                o000o0o.OooOOoo = i2;
                if (i2 >= 0 && i2 <= 10000) {
                    String strOptString3 = jSONObject.optString(OooO0OO);
                    if (TextUtils.isEmpty(strOptString3)) {
                        return;
                    }
                    int i3 = Integer.parseInt(strOptString3);
                    o000o0o.OooOo00 = i3;
                    if (i3 > 0 && i3 <= 10000 && o000o0o.OooOOoo <= i3) {
                        String strOptString4 = jSONObject.optString(OooO0Oo);
                        if (TextUtils.isEmpty(strOptString4)) {
                            o000o0o.OooOo0 = 0;
                        } else {
                            int i4 = Integer.parseInt(strOptString4);
                            o000o0o.OooOo0 = i4;
                            if (i4 < 0) {
                                return;
                            }
                        }
                        String strOptString5 = jSONObject.optString(OooO0o0);
                        if (TextUtils.isEmpty(strOptString5)) {
                            o000o0o.OooOo0O = 0L;
                        } else {
                            long j = Integer.parseInt(strOptString5);
                            o000o0o.OooOo0O = j;
                            if (j < 0) {
                                return;
                            }
                        }
                        o000o0o.OooOoOO = true;
                        oO00o00O.OooO0O0("----json", oO00o00O.OooO0OO("l1"));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void OooO00o() {
        try {
            if (OooOOOo) {
                return;
            }
            boolean zBooleanValue = oO00OOOo.OooO00o(o0OO000.o000000O.Oooo0oo).booleanValue();
            OooOOOo = zBooleanValue;
            if (!zBooleanValue && OooOOo0 <= 0) {
                long jOooO0Oo = oO00OOOo.OooO0Oo(o0OO000.o000000O.Oooo);
                if (!TextUtils.isEmpty(oO00OOOo.OooO0o0(oO00OOOo.OooO0o)) && jOooO0Oo <= 0) {
                    OooOOo0 = 2;
                    File parentFile = BaseUtils.getContext().getFilesDir().getParentFile();
                    if (parentFile != null && parentFile.exists()) {
                        oO00o00O.OooO0O0("----file time:", "" + parentFile.lastModified());
                        oO00OOOo.OooO00o(o0OO000.o000000O.Oooo, parentFile.lastModified());
                        return;
                    }
                }
                OooOOo0 = 1;
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private static void OooO0O0(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            if (OooO00o(jSONObject, "splash_click_area")) {
                o000o0o.Oooo00o = Integer.parseInt(jSONObject.optString("splash_click_area"));
            }
        } catch (Exception e) {
            oO00o00O.OooO0O0(OooOOOO, "getClickType Exception " + e.getMessage());
        }
    }

    private static void OooO00o(JSONObject jSONObject, o000O0o o000o0o) {
        try {
            if (OooO00o(jSONObject, "check_material")) {
                o000o0o.Oooo00O = Integer.parseInt(jSONObject.optString("check_material"));
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private static void OooO00o(o000O0o o000o0o) {
        if (!o000o0o.OooOoO0 || o000o0o.OooOo.size() == 4) {
            return;
        }
        o000o0o.OooOo.clear();
        o000o0o.OooOo.add(0, 300);
        o000o0o.OooOo.add(1, 360);
        o000o0o.OooOo.add(2, 0);
        o000o0o.OooOo.add(3, 100);
    }

    public static int[] OooO00o(String str, HashMap<String, String> map) {
        int i;
        JSONObject jSONObjectOptJSONObject;
        int iNextInt;
        int i2;
        int i3;
        try {
            jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("advCo");
            oO00o00O.OooO0O0("----getVCCon", " advCo: " + jSONObjectOptJSONObject);
        } catch (Exception e) {
            oO00o00O.OooO0O0("----getVCC", " Exception: " + e.getMessage());
            e.printStackTrace();
            i = 0;
        }
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString(OooO00o);
            if (TextUtils.isEmpty(strOptString)) {
                return new int[0];
            }
            int i4 = Integer.parseInt(strOptString);
            if (i4 < 5) {
                oO00o00O.OooO0O0("----getVCCon", oO00o00O.OooO0OO("l2"));
                return new int[0];
            }
            String strOptString2 = jSONObjectOptJSONObject.optString(OooO0O0);
            if (TextUtils.isEmpty(strOptString2)) {
                iNextInt = 0;
            } else {
                iNextInt = Integer.parseInt(strOptString2);
                if (iNextInt < 0 || iNextInt > 10000) {
                    return new int[0];
                }
            }
            String strOptString3 = jSONObjectOptJSONObject.optString(OooO0OO);
            if (TextUtils.isEmpty(strOptString3)) {
                i2 = 0;
            } else {
                i2 = Integer.parseInt(strOptString3);
                if (i2 > 10000) {
                    return new int[0];
                }
            }
            oO00o00O.OooO0O0("----getVideoCrConfig", "min" + iNextInt + "max: " + i2);
            String strOptString4 = jSONObjectOptJSONObject.optString(OooO0o);
            int[] iArr = new int[4];
            if (!TextUtils.isEmpty(strOptString4)) {
                String[] strArrSplit = strOptString4.split("_");
                if (strArrSplit.length < 4) {
                    return new int[0];
                }
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                for (int i6 = 4; i5 < i6; i6 = 4) {
                    int i7 = Integer.parseInt(strArrSplit[i5]);
                    if (i5 != 0 || (i7 > 0 && i7 <= 360)) {
                        if (i5 != 1 || (i7 > 0 && i7 <= 360)) {
                            if (i5 != 2) {
                                i3 = 640;
                            } else if (i7 > 0) {
                                i3 = 640;
                                if (i7 <= 640) {
                                }
                            }
                            if (i5 != 3 || (i7 > 0 && i7 <= i3)) {
                                arrayList.add(Integer.valueOf(i7));
                                i5++;
                            }
                        }
                    }
                    return new int[0];
                }
                if (((Integer) arrayList.get(0)).intValue() <= ((Integer) arrayList.get(1)).intValue() && ((Integer) arrayList.get(2)).intValue() <= ((Integer) arrayList.get(3)).intValue()) {
                    int iIntValue = ((Integer) arrayList.get(0)).intValue() + new Random().nextInt((((Integer) arrayList.get(1)).intValue() - ((Integer) arrayList.get(0)).intValue()) + 1);
                    int iIntValue2 = ((Integer) arrayList.get(2)).intValue() + new Random().nextInt((((Integer) arrayList.get(3)).intValue() - ((Integer) arrayList.get(2)).intValue()) + 1);
                    int iOooO0o0 = oO00Oo00.OooO0o0(BaseUtils.getContext());
                    int iOooO0Oo = oO00Oo00.OooO0Oo(BaseUtils.getContext());
                    if (i4 > 5) {
                        iArr[3] = 1;
                    }
                    iArr[0] = (iIntValue * iOooO0o0) / 360;
                    iArr[1] = (iIntValue2 * iOooO0Oo) / 640;
                    oO00o00O.OooO0O0("----getVCC", iOooO0o0 + " height:" + iOooO0Oo + " radomX: " + iArr[0] + " radomY：" + iArr[1]);
                    map.put(o0O0o.o000ooOO, iArr[0] + "_" + iArr[1]);
                    map.put(o0O0o.o000ooO0, strOptString4);
                    map.put(o0O0o.o000Oo00, "5");
                    map.put(o0O0o.o000ooo0, iOooO0o0 + "_" + iOooO0Oo);
                    int iNextInt2 = new Random().nextInt(10000);
                    if (i2 > iNextInt) {
                        iNextInt += new Random().nextInt((i2 - iNextInt) + 1);
                    }
                    int iNextInt3 = new Random().nextInt(1500) + 1000;
                    if (iArr[3] != 0) {
                        iNextInt3 = 0;
                    }
                    iArr[2] = iNextInt3;
                    if (iNextInt2 < iNextInt) {
                        try {
                            String strOptString5 = jSONObjectOptJSONObject.optString("click_timestamp");
                            String str2 = map.get("adType");
                            if (!TextUtils.isEmpty(strOptString5) && strOptString5.split("_").length == 2) {
                                int i8 = Integer.parseInt(strOptString5.split("_")[0]);
                                iArr[2] = i8 + new Random().nextInt((Integer.parseInt(strOptString5.split("_")[1]) - i8) + 1);
                            } else if (o0OO000.OooO0OO.OooO0oo.equals(str2)) {
                                if (i4 == 8) {
                                    iArr[2] = 0;
                                } else if (i4 == 7) {
                                    iArr[2] = 1000;
                                }
                            }
                        } catch (Exception e2) {
                            if (i4 == 8) {
                                iArr[2] = 0;
                            } else if (i4 == 7) {
                                iArr[2] = 1000;
                            }
                            oO00o00O.OooO0O0("----getVCC", " 生成时间异常 e: " + e2.getMessage());
                        }
                        if (i4 == 8) {
                            iArr[2] = 0;
                        }
                        return iArr;
                    }
                    return new int[0];
                }
                arrayList.clear();
                return new int[0];
            }
            return new int[0];
        }
        i = 0;
        return new int[i];
    }

    private static boolean OooO00o(JSONObject jSONObject, String str) {
        return (jSONObject == null || TextUtils.isEmpty(jSONObject.optString(str))) ? false : true;
    }

    public static boolean OooO00o(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return "1".equals(new JSONObject(str).optJSONObject("advCo").optString("splash_plus"));
        } catch (Exception unused) {
            return false;
        }
    }
}
