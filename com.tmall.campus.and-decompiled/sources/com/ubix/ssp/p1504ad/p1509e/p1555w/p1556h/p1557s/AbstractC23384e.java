package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.s.e */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC23384e implements InterfaceC23380a {

    /* JADX INFO: renamed from: a */
    private final ExecutorService f73253a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.s.e$a */
    public class a implements Callable<Void> {

        /* JADX INFO: renamed from: a */
        private final File f73254a;

        public a(File file) {
            this.f73254a = file;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws IOException {
            AbstractC23384e.this.m80497b(this.f73254a);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private long m80495a(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m80497b(File file) throws IOException {
        C23383d.m80492e(file);
        m80498b(C23383d.m80488a(file.getParentFile()));
    }

    /* JADX INFO: renamed from: b */
    private void m80498b(List<File> list) {
        long jM80495a = m80495a(list);
        int size = list.size();
        for (File file : list) {
            if (!mo80499a(file, jM80495a, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    jM80495a -= length;
                }
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s.InterfaceC23380a
    /* JADX INFO: renamed from: a */
    public void mo80486a(File file) {
        this.f73253a.submit(new a(file));
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo80499a(File file, long j, int i);
}
