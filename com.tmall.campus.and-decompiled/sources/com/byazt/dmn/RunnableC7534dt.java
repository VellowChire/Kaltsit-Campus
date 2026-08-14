package com.byazt.dmn;

import com.byazt.p348ek.C7639i;
import com.byazt.p348ek.C7643w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.dmn.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 21, 71})
public class RunnableC7534dt implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C7536t f31931a;

    /* JADX INFO: renamed from: t */
    public volatile boolean f31933t = false;

    /* JADX INFO: renamed from: dt */
    public Runnable f31932dt = new Runnable() { // from class: com.byazt.dmn.dt.1
        @Override // java.lang.Runnable
        public void run() {
            RunnableC7534dt.this.f31933t = false;
        }
    };

    /* JADX INFO: renamed from: vf */
    public long f31934vf = m32206vf();

    public RunnableC7534dt(C7536t c7536t) {
        this.f31931a = c7536t;
        C7643w.m33120vf(2L);
        C7639i.m33099vf().m33104vf(4500L, this.f31932dt);
        C7639i.m33099vf().m33105vf(5000L, this, 40, 5000L);
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int i;
        if (this.f31933t) {
            return;
        }
        if (m32205a()) {
            i = 200;
            str = "/data/anr/traces.txt";
        } else {
            str = null;
            i = 100;
        }
        if (this.f31931a.m32215vf(i, str, 25)) {
            this.f31933t = true;
        }
    }

    /* JADX INFO: renamed from: vf */
    private long m32206vf() {
        File file = new File("/data/anr/traces.txt");
        if (file.exists()) {
            return file.lastModified();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    private boolean m32205a() {
        File file = new File("/data/anr/traces.txt");
        return file.exists() && file.canRead();
    }
}
