package com.octopus.p1218ad.internal.p1261d.p1262a;

import com.octopus.p1218ad.internal.p1260c.C17238f;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.a.e */
/* JADX INFO: compiled from: LruDiskUsage.java */
/* JADX INFO: loaded from: classes6.dex */
abstract class AbstractC17259e implements InterfaceC17255a {

    /* JADX INFO: renamed from: a */
    private final ExecutorService f63817a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a */
    public abstract boolean mo75219a(File file, long j, int i);

    @Override // com.octopus.p1218ad.internal.p1261d.p1262a.InterfaceC17255a
    /* JADX INFO: renamed from: a */
    public void mo75205a(File file) throws IOException {
        this.f63817a.submit(new a(file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m75218b(File file) throws IOException {
        C17258d.m75210c(file);
        m75216a(C17258d.m75209b(file.getParentFile()));
    }

    /* JADX INFO: renamed from: a */
    private void m75216a(List<File> list) {
        long jM75217b = m75217b(list);
        int size = list.size();
        for (File file : list) {
            if (!mo75219a(file, jM75217b, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    jM75217b -= length;
                    C17238f.m75100c(C17238f.f63747p, "Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    C17238f.m75102e(C17238f.f63747p, "Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private long m75217b(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.d.a.e$a */
    /* JADX INFO: compiled from: LruDiskUsage.java */
    public class a implements Callable<Void> {

        /* JADX INFO: renamed from: b */
        private final File f63819b;

        public a(File file) {
            this.f63819b = file;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            AbstractC17259e.this.m75218b(this.f63819b);
            return null;
        }
    }
}
