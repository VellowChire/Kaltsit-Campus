package com.kwad.sdk.core.diskcache;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.annotation.NonNull;
import com.kwad.sdk.C14444c;
import com.kwad.sdk.InterfaceC15329d;
import com.kwad.sdk.core.C14534a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15546aa;
import com.kwad.sdk.utils.C15581bg;
import com.kwad.sdk.utils.C15621i;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.kwad.sdk.core.diskcache.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14997a {
    /* JADX INFO: renamed from: bP */
    public static void m68275bP(final Context context) {
        C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.diskcache.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                File fileM71140ef;
                InterfaceC15329d interfaceC15329dM66620EA;
                synchronized (C14997a.class) {
                    try {
                        fileM71140ef = C15581bg.m71140ef(context);
                    } catch (Throwable th) {
                        C14994c.printStackTrace(th);
                    }
                    if (fileM71140ef.exists()) {
                        for (File file : C14997a.m68276n(fileM71140ef)) {
                            if (file.getName().endsWith(".apk") && C14534a.m67025IH().m67027dS(file.getAbsolutePath()) != null && C14997a.m68273a(context, file) != null && (interfaceC15329dM66620EA = C14444c.m66614Ey().m66620EA()) != null) {
                                interfaceC15329dM66620EA.mo68418g(file);
                            }
                        }
                    }
                }
            }
        }, 10L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static PackageInfo m68273a(Context context, File file) {
        if (file != null && file.exists()) {
            try {
                if (file.exists() & (!file.isDirectory())) {
                    PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getPath(), 65);
                    if (C15546aa.getPackageInfo(context, packageArchiveInfo.packageName, 1) != null) {
                        return null;
                    }
                    return packageArchiveInfo;
                }
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static List<File> m68276n(@NonNull File file) {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return arrayList;
        }
        arrayList.addAll(Arrays.asList(fileArrListFiles));
        m68272F(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: F */
    private static void m68272F(List<File> list) {
        Collections.sort(list, new Comparator<File>() { // from class: com.kwad.sdk.core.diskcache.a.2
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(File file, File file2) {
                return m68278c(file, file2);
            }

            /* JADX INFO: renamed from: c */
            private static int m68278c(File file, File file2) {
                if (file.lastModified() >= file2.lastModified()) {
                    return file.lastModified() == file2.lastModified() ? 0 : 1;
                }
                return -1;
            }
        });
    }
}
