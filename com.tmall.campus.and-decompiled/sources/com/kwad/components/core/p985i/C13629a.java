package com.kwad.components.core.p985i;

import android.content.Context;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15621i;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.kwad.components.core.i.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13629a {
    private C13629a() {
    }

    public /* synthetic */ C13629a(byte b) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.components.core.i.a$a */
    public static final class a {

        /* JADX INFO: renamed from: SN */
        private static final C13629a f58820SN = new C13629a(0);
    }

    /* JADX INFO: renamed from: ra */
    public static C13629a m63422ra() {
        return a.f58820SN;
    }

    /* JADX INFO: renamed from: at */
    public final void m63423at(final Context context) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C15621i.schedule(new Runnable() { // from class: com.kwad.components.core.i.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C13629a.this.m63419a(context, jCurrentTimeMillis);
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        }, 10L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m63419a(Context context, long j) {
        File[] fileArrListFiles = m63421au(context).listFiles(new FileFilter() { // from class: com.kwad.components.core.i.a.2
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                String name = file.getName();
                return name.startsWith("dynamic-") && name.endsWith(".apk");
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        long jMax = 0;
        for (File file : fileArrListFiles) {
            jMax = Math.max(jMax, file.lastModified());
        }
        long jMin = Math.min(j, jMax);
        for (File file2 : fileArrListFiles) {
            if (file2.exists() && file2.lastModified() < jMin) {
                file2.delete();
            }
        }
    }

    /* JADX INFO: renamed from: au */
    private static File m63421au(Context context) {
        return new File(context.getApplicationInfo().dataDir, "ksad_dynamic");
    }
}
