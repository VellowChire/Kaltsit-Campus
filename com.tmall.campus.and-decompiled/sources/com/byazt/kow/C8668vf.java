package com.byazt.kow;

import android.text.TextUtils;
import com.byazt.p271az.C7065cz;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.uwb.InterfaceC10279g;

/* JADX INFO: renamed from: com.byazt.kow.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1068, 16})
public class C8668vf {
    /* JADX INFO: renamed from: vf */
    public static boolean m40111vf(InterfaceC10279g interfaceC10279g) {
        if (interfaceC10279g == null) {
            return false;
        }
        return m40110vf(interfaceC10279g.mo28227h());
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40110vf(C7065cz c7065cz) {
        if (c7065cz == null) {
            return false;
        }
        String strM27665a = c7065cz.m27665a();
        if (TextUtils.isEmpty(strM27665a)) {
            return false;
        }
        return strM27665a.startsWith("snssdk2329") || strM27665a.startsWith("snssdk1128");
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40112vf(String str) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("snssdk1128")) {
            return C11136po.m54541t("com.ss.android.ugc.aweme");
        }
        if (str.startsWith("snssdk2329")) {
            return C11136po.m54541t("com.ss.android.ugc.aweme.lite");
        }
        return false;
    }
}
