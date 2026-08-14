package com.byazt.yhc;

import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8834y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p691tz.C10186w;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.byazt.yhc.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 603, 16})
public abstract class AbstractC10909vf {
    /* JADX INFO: renamed from: vf */
    public abstract void mo36563vf(List<File> list);

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo53218vf(long j, int i);

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo53219vf(File file, long j, int i);

    /* JADX INFO: renamed from: vf */
    public void m53223vf(File file) throws IOException {
        final C10186w c10186w = new C10186w(new vf(file), 1, 2);
        C10182i.m49719a(new AbstractRunnableC10183mj("touch", c10186w.m49745vf()) { // from class: com.byazt.yhc.vf.1
            @Override // java.lang.Runnable
            public void run() {
                c10186w.run();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m53220a(File file) throws IOException {
        try {
            C8834y.m41181a(file);
        } catch (Throwable unused) {
        }
        List<File> listM41189vf = C8834y.m41189vf(file.getParentFile());
        C8826qa.m41125dt("splashLoadAd", "LruDiskFile touchInBackground files.size() " + listM41189vf.size());
        mo36563vf(listM41189vf);
    }

    /* JADX INFO: renamed from: a */
    public long m53222a(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }

    /* JADX INFO: renamed from: com.byazt.yhc.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 603, 303})
    public class vf implements Callable<Void> {

        /* JADX INFO: renamed from: a */
        public final File f49508a;

        private vf(File file) {
            this.f49508a = file;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            AbstractC10909vf.this.m53220a(this.f49508a);
            return null;
        }
    }
}
