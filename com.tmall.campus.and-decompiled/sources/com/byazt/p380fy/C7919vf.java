package com.byazt.p380fy;

import android.text.TextUtils;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10161fo;
import com.byazt.p750wq.C10501i;
import com.byazt.vog.C10350t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: renamed from: com.byazt.fy.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 19, 16})
public class C7919vf {
    /* JADX INFO: renamed from: vf */
    public static void m35121vf() {
        try {
            if (C8651a.m40002a() && C10161fo.m49546vf()) {
                m35116a();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m35116a() {
        if (C8155a.getContext() == null) {
            return;
        }
        C10350t.m50560vf().m50567i();
    }

    /* JADX INFO: renamed from: t */
    private static int m35120t(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (TextUtils.isEmpty(str2)) {
            return 1;
        }
        if (str.startsWith("v") || str.startsWith("V")) {
            str = str.substring(1);
        }
        if (str2.startsWith("v") || str2.startsWith("V")) {
            str2 = str2.substring(1);
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        for (int i = 0; i < iMin; i++) {
            if (strArrSplit[i].length() != strArrSplit2[i].length()) {
                return strArrSplit[i].length() > strArrSplit2[i].length() ? 1 : -1;
            }
            int iCompareTo = strArrSplit[i].compareTo(strArrSplit2[i]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        if (strArrSplit.length == strArrSplit2.length) {
            return 0;
        }
        return strArrSplit.length > strArrSplit2.length ? 1 : -1;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m35123vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals("baidu") || str.equals(MediationConstant.ADN_PANGLE)) {
            return true;
        }
        switch (str) {
            case "sigmob":
                if (m35120t(str2, "4.25.14") != 0) {
                    C8651a.m40003dt("TTMediationSDK_InitChecker", "sigmob版本不符合, 要求版本等于4.25.14，当前是" + str2);
                    return false;
                }
                C8651a.m40009vf("TTMediationSDK_InitChecker", "sigmob版本正常, 要求版本等于4.25.14，当前是" + str2);
                break;
                break;
            case "xiaomi":
                if (m35120t(str2, "5.3.3.8") != 0) {
                    C8651a.m40003dt("TTMediationSDK_InitChecker", "xiaomi版本不符合, 要求版本等于5.3.3.8，当前是" + str2);
                    return false;
                }
                C8651a.m40009vf("TTMediationSDK_InitChecker", "xiaomi版本正常, 要求版本等于5.3.3.8，当前是" + str2);
                break;
                break;
            case "ks":
                if (m35120t(str2, "5.3.20.1") != 0) {
                    C8651a.m40003dt("TTMediationSDK_InitChecker", "快手版本不符合, 要求版本等于5.3.20.1，当前是" + str2);
                    return false;
                }
                C8651a.m40009vf("TTMediationSDK_InitChecker", "快手版本正常, 要求版本等于5.3.20.1，当前是" + str2);
                break;
                break;
            case "gdt":
                if (m35120t(str2, "4.680.1550") != 0) {
                    C8651a.m40003dt("TTMediationSDK_InitChecker", "gdt版本不符合，要求等于4.680.1550，当前是" + str2);
                    return false;
                }
                C8651a.m40009vf("TTMediationSDK_InitChecker", "gdt版本正常，要求等于4.680.1550，当前是" + str2);
                break;
                break;
            default:
                return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m35118a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals(MediationConstant.ADN_PANGLE)) {
            return true;
        }
        switch (str) {
            case "sigmob":
                if (m35119dt("4.25.14", str2)) {
                    m35122vf("sigmobAdapter", "4.25.14", str2);
                    break;
                } else {
                    m35117a("sigmobAdapter", "4.25.14", str2);
                    return false;
                }
                break;
            case "xiaomi":
                if (m35119dt("5.3.3.8", str2)) {
                    m35122vf("xiaomiAdapter", "5.3.3.8", str2);
                    break;
                } else {
                    m35117a("xiaomiAdapter", "5.3.3.8", str2);
                    return false;
                }
                break;
            case "ks":
                if (C10501i.m51415t("ks") != null) {
                    return false;
                }
                if (m35119dt("5.3.20.1", str2)) {
                    m35122vf("ksAdapter", "5.3.20.1", str2);
                } else {
                    m35117a("ksAdapter", "5.3.20.1", str2);
                    return false;
                }
                break;
                break;
            case "gdt":
                if (C10501i.m51415t("gdt") != null) {
                    return false;
                }
                if (m35119dt("4.680.1550", str2)) {
                    m35122vf("gdtAdapter", "4.680.1550", str2);
                } else {
                    m35117a("gdtAdapter", "4.680.1550", str2);
                    return false;
                }
                break;
                break;
            case "baidu":
                if (m35119dt("9.4503", str2)) {
                    m35122vf("baiduAdapter", "9.4503", str2);
                    break;
                } else {
                    m35117a("baiduAdapter", "9.4503", str2);
                    return false;
                }
                break;
            default:
                return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private static void m35122vf(String str, String str2, String str3) {
        C8651a.m40009vf("TTMediationSDK_InitChecker", str + "接入版本正常, 要求版为：" + str2 + "，当前版本为：" + str3);
    }

    /* JADX INFO: renamed from: a */
    private static void m35117a(String str, String str2, String str3) {
        C8651a.m40003dt("TTMediationSDK_InitChecker", str + "接入版本不符合, 要求版为：" + str2 + ".x，当前版本为：" + str3);
    }

    /* JADX INFO: renamed from: dt */
    private static boolean m35119dt(String str, String str2) {
        if (str == null || str2 == null || str.length() == 0 || str2.length() == 0 || str.length() > str2.length()) {
            return false;
        }
        if (str.startsWith("v") || str.startsWith("V")) {
            str = str.substring(1);
        }
        if (str2.startsWith("v") || str2.startsWith("V")) {
            str2 = str2.substring(1);
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        for (int i = 0; i < strArrSplit.length; i++) {
            if (strArrSplit[i].length() == strArrSplit[i].length() && strArrSplit[i].compareTo(strArrSplit2[i]) != 0) {
                return false;
            }
        }
        return true;
    }
}
