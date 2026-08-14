package com.kwad.components.core.pfmonitor;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.pfmonitor.model.C13901a;
import com.kwad.components.core.pfmonitor.model.C13902b;
import com.kwad.components.core.pfmonitor.model.C13903c;
import com.kwad.components.core.pfmonitor.model.C13905e;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.utils.C15599by;
import com.luck.picture.lib.config.FileSizeUnit;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.pfmonitor.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13900d {
    private static volatile boolean aik = false;

    public static /* synthetic */ boolean access$002(boolean z) {
        aik = true;
        return true;
    }

    /* JADX INFO: renamed from: aF */
    public static void m64475aF(final Context context) {
        int iM68170KV = C14969e.m68170KV();
        C14994c.m68247d("DiskScanner", "startByConfig delay: " + iM68170KV + "ms, context: " + context);
        if (iM68170KV <= 0) {
            return;
        }
        C15599by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.core.pfmonitor.d.1
            @Override // java.lang.Runnable
            public final void run() {
                C13900d.m64476aG(context);
            }
        }, iM68170KV);
    }

    /* JADX INFO: renamed from: aG */
    public static void m64476aG(final Context context) {
        String strM68171KW = C14969e.m68171KW();
        C14994c.m68247d("DiskScanner", "startByConfig confStr: " + strM68171KW);
        final C13902b c13902bM64478bf = C13902b.m64478bf(strM68171KW);
        GlobalThreadPools.m69213NV().submit(new Runnable() { // from class: com.kwad.components.core.pfmonitor.d.2
            @Override // java.lang.Runnable
            public final void run() {
                C14994c.m68247d("DiskScanner", "startByConfig run call hadStarted: " + C13900d.aik);
                if (C13900d.aik) {
                    return;
                }
                C13900d.access$002(true);
                ArrayList<C13903c> arrayList = new ArrayList();
                C13902b c13902b = c13902bM64478bf;
                if (c13902b != null) {
                    for (C13901a c13901a : c13902b.m64479vs()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C13903c c13903cM64474a = C13900d.m64474a(context, c13901a, c13902bM64478bf.aio);
                        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                        if (c13903cM64474a != null) {
                            arrayList.add(c13903cM64474a);
                            C14994c.m68247d("DiskScanner", "startByConfig result: " + c13903cM64474a + " , duration: " + iCurrentTimeMillis);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (C13903c c13903c : arrayList) {
                    arrayList2.add(c13903c.m64483vt());
                    arrayList3.addAll(c13903c.m64484vu());
                }
                C13899c.m64471r(arrayList2);
                C13899c.m64472s(arrayList3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static C13903c m64474a(Context context, C13901a c13901a, int i) {
        C13905e c13905eM64489j = C13905e.m64489j(context, c13901a.aim);
        if (c13905eM64489j != null) {
            RunnableC13897a runnableC13897a = new RunnableC13897a(c13905eM64489j, i);
            runnableC13897a.run();
            if (runnableC13897a.getStatus() == 2) {
                return runnableC13897a.m64468vr();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: P */
    public static String m64473P(long j) {
        if (j < 1024) {
            return j + " B";
        }
        if (j < 1048576) {
            return String.format("%.1f KB", Double.valueOf(j / 1024.0d));
        }
        if (j < FileSizeUnit.f59738GB) {
            return String.format("%.1f MB", Double.valueOf(j / 1048576.0d));
        }
        return String.format("%.1f GB", Double.valueOf(j / 1.073741824E9d));
    }
}
