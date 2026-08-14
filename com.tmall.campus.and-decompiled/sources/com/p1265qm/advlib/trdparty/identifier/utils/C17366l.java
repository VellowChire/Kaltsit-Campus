package com.p1265qm.advlib.trdparty.identifier.utils;

import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.l */
/* JADX INFO: loaded from: classes6.dex */
public class C17366l {
    /* JADX INFO: renamed from: a */
    public static String m76015a() {
        if (C17346c.m75782p() == null || TextUtils.isEmpty(C17346c.m75782p().getRurl())) {
            return "";
        }
        return C17346c.m75782p().getRurl() + "/report/v1";
    }

    /* JADX INFO: renamed from: b */
    public static String m76016b() {
        if (C17346c.m75782p() == null || TextUtils.isEmpty(C17346c.m75782p().getTurl())) {
            return "";
        }
        return C17346c.m75782p().getTurl() + "/report/v1";
    }

    /* JADX INFO: renamed from: c */
    public static String m76017c() {
        if (C17346c.m75782p() == null || TextUtils.isEmpty(C17346c.m75782p().getTurl())) {
            return "";
        }
        return C17346c.m75782p().getTurl() + "/report/v1";
    }

    /* JADX INFO: renamed from: d */
    public static boolean m76018d() {
        return true;
    }
}
