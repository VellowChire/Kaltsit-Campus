package com.kwad.sdk.utils;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bd */
/* JADX INFO: loaded from: classes5.dex */
public final class C15578bd {
    private static String bpZ;
    private static String bqa;

    /* JADX INFO: renamed from: Wa */
    public static boolean m71076Wa() {
        return m71080hZ("EMUI");
    }

    /* JADX INFO: renamed from: Wb */
    public static boolean m71077Wb() {
        return m71080hZ("MIUI");
    }

    /* JADX INFO: renamed from: UB */
    public static boolean m71075UB() {
        return m71080hZ("VIVO");
    }

    /* JADX INFO: renamed from: UA */
    public static boolean m71074UA() {
        return m71080hZ("OPPO");
    }

    /* JADX INFO: renamed from: Wc */
    public static boolean m71078Wc() {
        return m71080hZ("FLYME");
    }

    /* JADX INFO: renamed from: Wd */
    public static boolean m71079Wd() {
        return m71080hZ("SMARTISAN");
    }

    public static String getName() {
        if (bpZ == null) {
            m71080hZ("");
        }
        return bpZ;
    }

    public static String getVersion() {
        if (bqa == null) {
            m71080hZ("");
        }
        return bqa;
    }

    /* JADX INFO: renamed from: hZ */
    private static boolean m71080hZ(String str) {
        String str2 = bpZ;
        if (str2 != null) {
            return str2.contains(str);
        }
        String str3 = C15593bs.get("ro.build.version.opporom");
        bqa = str3;
        if (!TextUtils.isEmpty(str3)) {
            bpZ = "OPPO";
        } else {
            String str4 = C15593bs.get("ro.vivo.os.version");
            bqa = str4;
            if (!TextUtils.isEmpty(str4)) {
                bpZ = "VIVO";
            } else {
                String str5 = C15593bs.get(C3657a.f4932a);
                bqa = str5;
                if (!TextUtils.isEmpty(str5)) {
                    bpZ = "EMUI";
                } else {
                    String str6 = C15593bs.get("ro.miui.ui.version.name");
                    bqa = str6;
                    if (!TextUtils.isEmpty(str6)) {
                        bpZ = "MIUI";
                    } else {
                        String str7 = C15593bs.get("ro.product.system.manufacturer");
                        bqa = str7;
                        if (!TextUtils.isEmpty(str7)) {
                            bpZ = "OnePlus";
                        } else {
                            String str8 = C15593bs.get("ro.smartisan.version");
                            bqa = str8;
                            if (!TextUtils.isEmpty(str8)) {
                                bpZ = "SMARTISAN";
                            } else if (C15593bs.get("ro.product.manufacturer").toUpperCase().contains("SAMSUNG")) {
                                bpZ = "SAMSUNG";
                            } else {
                                String str9 = Build.DISPLAY;
                                bqa = str9;
                                if (str9.toUpperCase().contains("FLYME")) {
                                    bpZ = "FLYME";
                                } else {
                                    bqa = "unknown";
                                    bpZ = Build.MANUFACTURER.toUpperCase();
                                }
                            }
                        }
                    }
                }
            }
        }
        return bpZ.contains(str);
    }
}
