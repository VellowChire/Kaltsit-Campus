package com.kwad.sdk.collector;

import android.os.Environment;
import com.kwad.sdk.collector.AppStatusRules;
import com.kwad.sdk.collector.model.C14462c;
import com.kwad.sdk.collector.model.InterfaceC14460a;
import com.kwad.sdk.collector.model.InterfaceC14461b;
import com.kwad.sdk.collector.model.InterfaceC14463d;
import com.kwad.sdk.collector.model.InterfaceC14464e;
import com.kwad.sdk.collector.model.jni.AnalyseTaskNative;
import com.kwad.sdk.collector.model.jni.AppRunningInfoNative;
import com.kwad.sdk.collector.model.jni.RulesTargetNative;
import com.kwad.sdk.collector.model.jni.UploadEntryNative;
import com.kwad.sdk.core.p1107d.C14994c;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.collector.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14450b {
    /* JADX INFO: renamed from: HX */
    public static InterfaceC14447a m66671HX() {
        return new a();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.collector.b$a */
    public static class a implements InterfaceC14447a {
        @Override // com.kwad.sdk.collector.InterfaceC14447a
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC14461b> mo66668a(AppStatusRules.Strategy strategy) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            C14462c.m66722a(strategy, arrayList2);
            File file = new File(Environment.getExternalStorageDirectory(), "/Android/data/");
            int size = arrayList2.size();
            long[] jArr = new long[size];
            for (int i = 0; i < size; i++) {
                InterfaceC14460a interfaceC14460a = (InterfaceC14460a) arrayList2.get(i);
                if (!(interfaceC14460a instanceof AnalyseTaskNative)) {
                    return arrayList;
                }
                jArr[i] = ((AnalyseTaskNative) interfaceC14460a).getNativePtr();
            }
            if (C14453d.m66690HZ()) {
                try {
                    long[] jArrAnalysis = AppStatusNative.analysis(jArr, file.getAbsolutePath() + "/");
                    StringBuilder sb = new StringBuilder("analysisByFile: runningInfoPtrs: ");
                    sb.append(jArrAnalysis);
                    C14994c.m68247d("AppStatusAnalyserNative", sb.toString());
                    for (long j : jArrAnalysis) {
                        arrayList.add(new AppRunningInfoNative(j));
                    }
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
            C14994c.m68247d("AppStatusAnalyserNative", "analysisByFile: info size: " + arrayList.size());
            return arrayList;
        }

        @Override // com.kwad.sdk.collector.InterfaceC14447a
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC14464e> mo66669a(List<InterfaceC14463d> list, long j, String str) {
            int size = list.size();
            long[] jArr = new long[list.size()];
            for (int i = 0; i < size; i++) {
                InterfaceC14463d interfaceC14463d = list.get(i);
                if (interfaceC14463d instanceof RulesTargetNative) {
                    jArr[i] = ((RulesTargetNative) interfaceC14463d).getNativePtr();
                }
            }
            ArrayList arrayList = new ArrayList();
            if (C14453d.m66690HZ()) {
                try {
                    for (long j2 : AppStatusNative.nativeGetUploadEntry(jArr, j, str)) {
                        arrayList.add(new UploadEntryNative(j2));
                    }
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
            return arrayList;
        }
    }
}
