package com.ubixnow.ooooo;

import android.location.Location;
import com.ubixnow.core.api.UMNPrivacyConfig;
import com.ubixnow.ooooo.o0OO000;
import java.util.List;

/* JADX INFO: renamed from: com.ubixnow.ooooo.x */
/* JADX INFO: compiled from: PrivacyConfig.java */
/* JADX INFO: loaded from: classes8.dex */
public class C23663x {
    public static boolean OooO = true;
    public static boolean OooO00o = true;
    public static boolean OooO0O0 = true;
    public static boolean OooO0OO = true;
    public static boolean OooO0Oo = true;
    public static boolean OooO0o = true;
    public static boolean OooO0o0 = true;
    public static boolean OooO0oO = true;
    public static boolean OooO0oo = true;
    public static boolean OooOO0 = true;
    public static Location OooOO0O = null;
    public static String OooOO0o = "";
    public static String OooOOO = "";
    public static String OooOOO0 = "";
    public static String OooOOOO = "";
    public static List<String> OooOOOo;
    public static int OooOOo0;

    public static void OooO00o(UMNPrivacyConfig uMNPrivacyConfig, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("---init");
        sb.append(uMNPrivacyConfig != null);
        oO00o00O.OooO0O0("---PrivacyConfig", sb.toString());
        if (uMNPrivacyConfig != null) {
            oO00o00O.OooO0O0("权限设置提醒:\n     isO：" + uMNPrivacyConfig.isO() + "    强烈建议设置为true\n     getO：" + uMNPrivacyConfig.getO() + "    强烈建议无论is0设置为任何值,都传递oaid,以保障广告效果\n     isA：" + uMNPrivacyConfig.isA() + "    强烈建议设置为true\n     getA：" + uMNPrivacyConfig.getA() + "    若isA为false,强烈建议设置传递android id\n     isLimitPersonalAds：当前设置为:" + uMNPrivacyConfig.isLimitPersonalAds() + "   强烈建议设置为false\n     isProgrammaticRecommend：当前设置为:" + uMNPrivacyConfig.isProgrammaticRecommend() + "   强烈建议设置为true");
            if (!uMNPrivacyConfig.isCanUseLocation()) {
                OooO00o = false;
            }
            if (!uMNPrivacyConfig.isCanUsePhoneState()) {
                OooO0O0 = false;
            }
            if (!uMNPrivacyConfig.isA()) {
                OooO0OO = false;
            }
            if (!uMNPrivacyConfig.isO()) {
                OooO0Oo = false;
            }
            if (!uMNPrivacyConfig.isCanUseMacAddress()) {
                OooO0o0 = false;
            }
            if (!uMNPrivacyConfig.isCanUseWriteExternal()) {
                OooO0o = false;
            }
            if (!uMNPrivacyConfig.isW()) {
                OooO0oO = false;
            }
            if (!uMNPrivacyConfig.appList()) {
                OooO0oo = false;
            }
            if (uMNPrivacyConfig.isLimitPersonalAds()) {
                OooO = false;
            }
            if (!uMNPrivacyConfig.isProgrammaticRecommend()) {
                OooOO0 = false;
            }
            OooOO0O = uMNPrivacyConfig.getLocation();
            OooOO0o = uMNPrivacyConfig.getDevImei();
            OooOOO0 = uMNPrivacyConfig.getMacAddress();
            OooOOO = uMNPrivacyConfig.getA();
            if (uMNPrivacyConfig.getO() != null && !uMNPrivacyConfig.getO().startsWith("000")) {
                OooOOOO = uMNPrivacyConfig.getO();
            }
            OooOOOo = uMNPrivacyConfig.getAppList();
            if (z) {
                OooOOo0++;
            }
            if (oO00o00O.OooO00o) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("isCanUsePhoneState：");
                sb2.append(uMNPrivacyConfig.isCanUsePhoneState());
                sb2.append("    此设置项无要求,以开发者为准\n     isCanUseLocation：");
                sb2.append(uMNPrivacyConfig.isCanUseLocation());
                sb2.append("    此设置项无要求,以开发者为准\n     getLocation：");
                sb2.append(uMNPrivacyConfig.getLocation() == null ? "" : uMNPrivacyConfig.getLocation().toString());
                sb2.append("    此设置项无要求,以开发者为准\n     isCanAppList：");
                sb2.append(uMNPrivacyConfig.appList());
                sb2.append("    此设置项无要求,以开发者为准\n     getAppList：");
                sb2.append(uMNPrivacyConfig.getAppList() != null ? uMNPrivacyConfig.getAppList().toArray() : "");
                sb2.append("    此设置项无要求,以开发者为准\n     getDevImei：");
                sb2.append(uMNPrivacyConfig.getDevImei());
                sb2.append("    此设置项无要求,以开发者为准\n     isCanUseWifiState：");
                sb2.append(uMNPrivacyConfig.isW());
                sb2.append("    此设置项无要求,以开发者为准\n     isCanUseWriteExternal：");
                sb2.append(uMNPrivacyConfig.isCanUseWriteExternal());
                sb2.append("    此设置项无要求,以开发者为准\n     isO：");
                sb2.append(uMNPrivacyConfig.isO());
                sb2.append("    强烈建议设置为true\n     getO：");
                sb2.append(uMNPrivacyConfig.getO());
                sb2.append("    强烈建议无论is0设置为任何值,都传递oaid\n     isA：");
                sb2.append(uMNPrivacyConfig.isA());
                sb2.append("    强烈建议设置为true\n     getA：");
                sb2.append(uMNPrivacyConfig.getA());
                sb2.append("    若isA为false,强烈建议设置为true\n     isW：");
                sb2.append(uMNPrivacyConfig.isW());
                sb2.append("\n     isCanUseMacAddress：");
                sb2.append(uMNPrivacyConfig.isCanUseMacAddress());
                sb2.append("    此设置项无要求,以开发者为准\n     getMacAddress：");
                sb2.append(uMNPrivacyConfig.getMacAddress());
                sb2.append("    此设置项无要求,以开发者为准\n     isLimitPersonalAds：");
                sb2.append(uMNPrivacyConfig.isLimitPersonalAds());
                sb2.append("建议设置为false   in_n_v:");
                sb2.append(OooO);
                sb2.append("\n     isProgrammaticRecommend：");
                sb2.append(uMNPrivacyConfig.isProgrammaticRecommend());
                sb2.append("建议设置为true   in_n_v:");
                sb2.append(OooOO0);
                oO00o00O.OooO0O0("---pub_init_parameter：", sb2.toString());
            }
        }
    }

    public static void OooO00o() {
        OooO00o = !oO00OOOo.OooO00o(o0OO000.o000000O.OooOo0O).booleanValue();
        OooO0OO = !oO00OOOo.OooO00o(o0OO000.o000000O.OooOoO0).booleanValue();
        OooO0Oo = !oO00OOOo.OooO00o(o0OO000.o000000O.OooOoO).booleanValue();
        OooO0o0 = !oO00OOOo.OooO00o(o0OO000.o000000O.OooOoo0).booleanValue();
        OooO0oO = !oO00OOOo.OooO00o(o0OO000.o000000O.OooOo).booleanValue();
        OooO0o = !oO00OOOo.OooO00o(o0OO000.o000000O.OooOoOO).booleanValue();
        OooO0O0 = !oO00OOOo.OooO00o(o0OO000.o000000O.OooOo0o).booleanValue();
    }
}
