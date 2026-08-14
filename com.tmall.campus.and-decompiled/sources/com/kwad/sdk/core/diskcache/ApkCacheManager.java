package com.kwad.sdk.core.diskcache;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15581bg;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
public class ApkCacheManager {
    private Future aEv;
    private File aRn;
    private final ExecutorService aRo;
    private final Callable<Void> aRp;

    public /* synthetic */ ApkCacheManager(byte b) {
        this();
    }

    private ApkCacheManager() {
        this.aRo = GlobalThreadPools.m69226Oi();
        this.aRp = new Callable<Void>() { // from class: com.kwad.sdk.core.diskcache.ApkCacheManager.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: Ln, reason: merged with bridge method [inline-methods] */
            public Void call() {
                synchronized (ApkCacheManager.class) {
                    try {
                        try {
                        } finally {
                        }
                    } catch (Throwable unused) {
                    }
                    if (ApkCacheManager.this.aRn != null && ApkCacheManager.this.aRn.exists() && !ApkCacheManager.this.m68260Ll()) {
                        ApkCacheManager apkCacheManager = ApkCacheManager.this;
                        for (File file : apkCacheManager.m68268n(apkCacheManager.aRn)) {
                            if (file.getName().endsWith(".apk")) {
                                ApkCacheManager.this.m68265h(file);
                                if (ApkCacheManager.this.m68260Ll()) {
                                    return null;
                                }
                            }
                        }
                        return null;
                    }
                    return null;
                }
            }
        };
        if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext() == null) {
            return;
        }
        try {
            this.aRn = C15581bg.m71140ef(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext());
        } catch (Throwable unused) {
        }
    }

    public enum Holder {
        INSTANCE;

        private ApkCacheManager mInstance = new ApkCacheManager(0);

        Holder() {
        }

        public final ApkCacheManager getInstance() {
            return this.mInstance;
        }
    }

    public static ApkCacheManager getInstance() {
        return Holder.INSTANCE.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ll */
    public boolean m68260Ll() {
        File file = this.aRn;
        if (file == null || !file.exists()) {
            return false;
        }
        File[] fileArrListFiles = this.aRn.listFiles();
        if (fileArrListFiles.length > 5) {
            return fileArrListFiles.length <= 10 && m68266l(this.aRn) <= 400;
        }
        return true;
    }

    /* JADX INFO: renamed from: Lm */
    public final void m68269Lm() {
        File file = this.aRn;
        if (file == null || !file.exists()) {
            return;
        }
        Future future = this.aEv;
        if (future == null || future.isDone()) {
            this.aEv = this.aRo.submit(this.aRp);
        }
    }

    /* JADX INFO: renamed from: l */
    private int m68266l(File file) {
        return (int) ((m68267m(file) / 1000.0f) / 1000.0f);
    }

    /* JADX INFO: renamed from: m */
    private long m68267m(File file) {
        long length;
        File[] fileArrListFiles = file.listFiles();
        long j = 0;
        if (fileArrListFiles != null) {
            int length2 = fileArrListFiles.length;
            for (int i = 0; i < length2; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    length = m68267m(fileArrListFiles[i]);
                } else {
                    length = fileArrListFiles[i].length();
                }
                j += length;
            }
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m68265h(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        try {
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    m68265h(file2);
                }
                file.delete();
                return;
            }
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public List<File> m68268n(@NonNull File file) {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return arrayList;
        }
        arrayList.addAll(Arrays.asList(fileArrListFiles));
        m68259F(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: F */
    private void m68259F(List<File> list) {
        Collections.sort(list, new Comparator<File>() { // from class: com.kwad.sdk.core.diskcache.ApkCacheManager.2
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(File file, File file2) {
                return m68271c(file, file2);
            }

            /* JADX INFO: renamed from: c */
            private static int m68271c(File file, File file2) {
                if (file.lastModified() >= file2.lastModified()) {
                    return file.lastModified() == file2.lastModified() ? 0 : 1;
                }
                return -1;
            }
        });
    }
}
