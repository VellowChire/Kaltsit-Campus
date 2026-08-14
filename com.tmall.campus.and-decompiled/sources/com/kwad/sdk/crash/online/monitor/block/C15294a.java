package com.kwad.sdk.crash.online.monitor.block;

import android.os.Looper;
import android.util.Printer;
import com.kwad.sdk.core.p1100a.C14537c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.online.monitor.p1144a.C15290a;
import com.kwad.sdk.utils.C15547ab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.crash.online.monitor.block.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15294a {
    private static volatile boolean beR;
    private static String beS;
    private static List<String> beT;
    private static List<String> beU;
    private static volatile boolean beV;
    private static volatile boolean beW;

    /* JADX INFO: renamed from: a */
    public static void m69732a(C15290a c15290a) {
        beT = c15290a.bfp;
        beU = c15290a.bfq;
    }

    /* JADX INFO: renamed from: bZ */
    public static boolean m69733bZ(boolean z) {
        List<String> list = beT;
        if (list == null || list.isEmpty()) {
            return m69736h("Y29tLnRlbmNlbnQubWF0cml4LnRyYWNlLmNvcmUuTG9vcGVyTW9uaXRvcg==", true);
        }
        return m69734c(beT, true);
    }

    /* JADX INFO: renamed from: ca */
    public static boolean m69735ca(boolean z) {
        List<String> list = beU;
        if (list == null || list.isEmpty()) {
            return false;
        }
        return m69734c(beU, false);
    }

    /* JADX INFO: renamed from: Qw */
    public static boolean m69730Qw() {
        if (beR) {
            return false;
        }
        try {
            return ((Printer) C15547ab.getField(Looper.getMainLooper(), "mLogging")) != null;
        } catch (Exception e) {
            C14994c.m68250e("perfMonitor.MonitorDetector", "hasBlockMonitor ", e);
            beR = true;
            return false;
        }
    }

    /* JADX INFO: renamed from: Qx */
    public static boolean m69731Qx() {
        if (beW) {
            return beV;
        }
        try {
            String str = new String(C14537c.m67040LP().decode("Y29tLnRlbmNlbnQubWF0cml4Lk1hdHJpeA=="));
            C14994c.m68247d("perfMonitor.MonitorDetector", "hasMatrix after:" + str);
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            beV = false;
            beW = true;
            return beV;
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m69736h(String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return m69734c(arrayList, z);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m69734c(List<String> list, boolean z) {
        if (beR) {
            return false;
        }
        try {
            Printer printer = (Printer) C15547ab.getField(Looper.getMainLooper(), "mLogging");
            if (printer == null) {
                C14994c.m68247d("perfMonitor.MonitorDetector", "printer not hook");
            } else {
                beS = printer.getClass().getName();
                C14994c.m68247d("perfMonitor.MonitorDetector", "originPrinter name:" + printer.getClass().getName());
                if (z) {
                    C15300f.m69759gz(beS);
                }
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    String str = new String(C14537c.m67040LP().decode(it.next()));
                    C14994c.m68247d("perfMonitor.MonitorDetector", "printer after:" + str);
                    if (printer.getClass().getName().contains(str)) {
                        C14994c.m68247d("perfMonitor.MonitorDetector", "printer monitor");
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            C14994c.m68250e("perfMonitor.MonitorDetector", "hasBlockMonitor ", e);
            beR = true;
        }
        return false;
    }
}
