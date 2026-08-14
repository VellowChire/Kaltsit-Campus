package com.huawei.hms.availableupdate;

import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.utils.Checker;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.c */
/* JADX INFO: compiled from: ThreadWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12502c implements InterfaceC12506e {

    /* JADX INFO: renamed from: b */
    public static final Executor f53021b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a */
    public final InterfaceC12506e f53022a;

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.c$a */
    /* JADX INFO: compiled from: ThreadWrapper.java */
    public static class a implements InterfaceC12508f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC12508f f53023a;

        /* JADX INFO: renamed from: com.huawei.hms.availableupdate.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ThreadWrapper.java */
        public class RunnableC26081a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f53024a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C12510g f53025b;

            public RunnableC26081a(int i, C12510g c12510g) {
                this.f53024a = i;
                this.f53025b = c12510g;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f53023a.mo56302a(this.f53024a, this.f53025b);
            }
        }

        /* JADX INFO: renamed from: com.huawei.hms.availableupdate.c$a$b */
        /* JADX INFO: compiled from: ThreadWrapper.java */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f53027a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ int f53028b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ int f53029c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ File f53030d;

            public b(int i, int i2, int i3, File file) {
                this.f53027a = i;
                this.f53028b = i2;
                this.f53029c = i3;
                this.f53030d = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f53023a.mo56301a(this.f53027a, this.f53028b, this.f53029c, this.f53030d);
            }
        }

        public a(InterfaceC12508f interfaceC12508f) {
            this.f53023a = interfaceC12508f;
        }

        @Override // com.huawei.hms.availableupdate.InterfaceC12508f
        /* JADX INFO: renamed from: a */
        public void mo56302a(int i, C12510g c12510g) {
            new Handler(Looper.getMainLooper()).post(new RunnableC26081a(i, c12510g));
        }

        @Override // com.huawei.hms.availableupdate.InterfaceC12508f
        /* JADX INFO: renamed from: a */
        public void mo56301a(int i, int i2, int i3, File file) {
            new Handler(Looper.getMainLooper()).post(new b(i, i2, i3, file));
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.c$b */
    /* JADX INFO: compiled from: ThreadWrapper.java */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC12508f f53032a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C12510g f53033b;

        public b(InterfaceC12508f interfaceC12508f, C12510g c12510g) {
            this.f53032a = interfaceC12508f;
            this.f53033b = c12510g;
        }

        @Override // java.lang.Runnable
        public void run() {
            C12502c.this.f53022a.mo56300a(C12502c.m56298b(this.f53032a), this.f53033b);
        }
    }

    public C12502c(InterfaceC12506e interfaceC12506e) {
        Checker.checkNonNull(interfaceC12506e, "update must not be null.");
        this.f53022a = interfaceC12506e;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC12508f m56298b(InterfaceC12508f interfaceC12508f) {
        return new a(interfaceC12508f);
    }

    @Override // com.huawei.hms.availableupdate.InterfaceC12506e
    /* JADX INFO: renamed from: a */
    public void mo56299a() {
        this.f53022a.mo56299a();
    }

    @Override // com.huawei.hms.availableupdate.InterfaceC12506e
    /* JADX INFO: renamed from: a */
    public void mo56300a(InterfaceC12508f interfaceC12508f, C12510g c12510g) {
        f53021b.execute(new b(interfaceC12508f, c12510g));
    }
}
