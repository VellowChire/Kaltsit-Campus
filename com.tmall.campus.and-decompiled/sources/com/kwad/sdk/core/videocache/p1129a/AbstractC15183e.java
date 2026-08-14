package com.kwad.sdk.core.videocache.p1129a;

import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.a.e */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15183e implements InterfaceC15179a {
    private final ExecutorService baE = GlobalThreadPools.m69213NV();

    /* JADX INFO: renamed from: aQ */
    public abstract boolean mo69343aQ(long j);

    @Override // com.kwad.sdk.core.videocache.p1129a.InterfaceC15179a
    /* JADX INFO: renamed from: s */
    public final void mo69331s(File file) {
        this.baE.submit(new a(file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m69342z(File file) throws Throwable {
        C15182d.m69335w(file);
        m69339K(C15182d.m69334v(file.getParentFile()));
    }

    /* JADX INFO: renamed from: K */
    private void m69339K(List<File> list) {
        long jM69340L = m69340L(list);
        list.size();
        for (File file : list) {
            if (!mo69343aQ(jM69340L)) {
                long length = file.length();
                if (file.delete()) {
                    jM69340L -= length;
                } else {
                    C14994c.m68249e("LruDiskUsage", "Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }

    /* JADX INFO: renamed from: L */
    private static long m69340L(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.videocache.a.e$a */
    public class a implements Callable<Void> {
        private final File file;

        public a(File file) {
            this.file = file;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: Ln, reason: merged with bridge method [inline-methods] */
        public Void call() throws Throwable {
            AbstractC15183e.this.m69342z(this.file);
            return null;
        }
    }
}
