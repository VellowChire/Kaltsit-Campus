package com.kwad.sdk.crash.online.monitor.block;

import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.online.monitor.p1144a.C15290a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.crash.online.monitor.block.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15296b {
    private static List<String> bfb = null;
    private static List<String> bfc = null;
    private static int bfd = 5;

    /* JADX INFO: renamed from: a */
    public static void m69737a(C15290a c15290a) {
        bfb = new ArrayList();
        List<String> list = c15290a.bfo;
        if (list != null && !list.isEmpty()) {
            bfb.addAll(c15290a.bfo);
        } else {
            bfb.add("com.kwad");
            bfb.add("com.kwai");
            bfb.add("com.ksad");
            bfb.add("tkruntime");
            bfb.add("tachikoma");
            bfb.add("kuaishou");
        }
        bfd = c15290a.bft;
        bfc = new ArrayList();
        List<String> list2 = c15290a.bfn;
        if (list2 != null && !list2.isEmpty()) {
            bfc.addAll(c15290a.bfn);
            return;
        }
        bfc.add("android.");
        bfc.add("androidx.");
        bfc.add("org.");
        bfc.add("java.");
    }

    /* JADX INFO: renamed from: gu */
    private static boolean m69738gu(String str) {
        List<String> list = bfc;
        if (list == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: gv */
    private static boolean m69739gv(String str) {
        List<String> list = bfb;
        if (list == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: gw */
    public static String m69740gw(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("\n");
        C14994c.m68247d("perfMonitor.Filter", "stacks after split:" + strArrSplit.length);
        boolean z = false;
        int i = 0;
        for (String str2 : strArrSplit) {
            if (z || !m69738gu(str2)) {
                if (i >= bfd) {
                    return "";
                }
                if (m69739gv(str2)) {
                    return str;
                }
                i++;
                z = true;
            }
        }
        return "";
    }
}
