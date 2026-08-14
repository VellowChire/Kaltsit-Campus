package com.kwad.components.core.pfmonitor;

import com.kwad.components.core.pfmonitor.model.C13906f;
import com.kwad.components.core.pfmonitor.model.DiskReportInfo;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.pfmonitor.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13899c {
    /* JADX INFO: renamed from: r */
    public static void m64471r(List<C13906f> list) {
        try {
            DiskReportInfo diskReportInfoCreateCommonPathListInfo = DiskReportInfo.createCommonPathListInfo(list);
            C14994c.m68247d("DiskPerformanceReporter", "reportPathList info: " + diskReportInfoCreateCommonPathListInfo.pathList);
            C14471c.m66802e((AbstractC14472a) diskReportInfoCreateCommonPathListInfo, false);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m64472s(List<C13906f> list) {
        try {
            DiskReportInfo diskReportInfoCreateErrorInfo = DiskReportInfo.createErrorInfo(list);
            C14994c.m68247d("DiskPerformanceReporter", "reportPathError info: " + diskReportInfoCreateErrorInfo.pathList);
            C14471c.m66802e((AbstractC14472a) diskReportInfoCreateErrorInfo, true);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }
}
