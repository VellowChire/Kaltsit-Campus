package com.kwad.sdk.crash.report;

import com.kwad.sdk.crash.report.ReportEvent;
import com.kwad.sdk.crash.report.request.C15311b;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C15309h {
    /* JADX INFO: renamed from: a */
    private static void m69795a(ReportEvent reportEvent) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(reportEvent);
        try {
            C15311b.m69800a(arrayList, null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m69797a(List<ReportEvent> list, C15311b.a aVar) {
        try {
            C15311b.m69801a(list, null, aVar);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ak */
    public static void m69798ak(String str, String str2) {
        m69795a(m69799al(str, str2));
    }

    /* JADX INFO: renamed from: a */
    public static void m69796a(String str, List<String> list, C15311b.a aVar) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m69799al(str, it.next()));
        }
        m69797a(arrayList, aVar);
    }

    /* JADX INFO: renamed from: al */
    private static ReportEvent m69799al(String str, String str2) {
        ReportEvent reportEvent = new ReportEvent();
        reportEvent.clientTimeStamp = System.currentTimeMillis();
        reportEvent.timeZone = Calendar.getInstance().getTimeZone().getID();
        reportEvent.statPackage = new ReportEvent.StatPackage();
        ReportEvent.CustomStatEvent customStatEvent = new ReportEvent.CustomStatEvent();
        customStatEvent.key = str;
        customStatEvent.value = str2;
        reportEvent.statPackage.customStatEvent = customStatEvent;
        return reportEvent;
    }
}
