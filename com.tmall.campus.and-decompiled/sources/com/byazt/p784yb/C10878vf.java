package com.byazt.p784yb;

import android.os.Process;
import com.byazt.p356et.C7703w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9018t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p734w.C10393qa;
import com.byazt.p734w.C10395vf;
import java.io.InputStream;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.byazt.yb.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2121, 16})
public class C10878vf implements InterfaceC10876a {

    /* JADX INFO: renamed from: a */
    public final int f49459a;

    /* JADX INFO: renamed from: fo */
    public C10395vf f49462fo;

    /* JADX INFO: renamed from: g */
    public C10395vf f49463g;

    /* JADX INFO: renamed from: h */
    public volatile Throwable f49464h;

    /* JADX INFO: renamed from: ju */
    public volatile boolean f49466ju;

    /* JADX INFO: renamed from: l */
    public volatile boolean f49467l;

    /* JADX INFO: renamed from: lg */
    public volatile Future f49468lg;

    /* JADX INFO: renamed from: mj */
    public C10395vf f49469mj;

    /* JADX INFO: renamed from: qa */
    public int f49470qa;

    /* JADX INFO: renamed from: t */
    public final int f49471t;

    /* JADX INFO: renamed from: vf */
    public final InputStream f49472vf;

    /* JADX INFO: renamed from: w */
    public C10395vf f49473w;

    /* JADX INFO: renamed from: y */
    public C10395vf f49474y;

    /* JADX INFO: renamed from: z */
    public C10395vf f49475z;

    /* JADX INFO: renamed from: dt */
    public final Object f49461dt = new Object();

    /* JADX INFO: renamed from: i */
    public final Object f49465i = new Object();

    /* JADX INFO: renamed from: cz */
    public final Runnable f49460cz = new Runnable() { // from class: com.byazt.yb.vf.1
        @Override // java.lang.Runnable
        public void run() {
            C10395vf c10395vfM53064dt;
            Process.setThreadPriority(10);
            do {
                try {
                    c10395vfM53064dt = C10878vf.this.m53064dt();
                    c10395vfM53064dt.f47223t = C10878vf.this.f49472vf.read(c10395vfM53064dt.f47224vf);
                    C10878vf.this.m53068t(c10395vfM53064dt);
                } catch (Throwable th) {
                    try {
                        C10878vf.this.f49464h = th;
                        C8826qa.m41139vf(th);
                        synchronized (C10878vf.this.f49465i) {
                            C10878vf.this.f49466ju = true;
                            C10878vf.this.f49465i.notify();
                            C7703w.m33547vf(C10878vf.this.f49472vf);
                            return;
                        }
                    } catch (Throwable th2) {
                        synchronized (C10878vf.this.f49465i) {
                            C10878vf.this.f49466ju = true;
                            C10878vf.this.f49465i.notify();
                            C7703w.m33547vf(C10878vf.this.f49472vf);
                            throw th2;
                        }
                    }
                }
            } while (c10395vfM53064dt.f47223t != -1);
            synchronized (C10878vf.this.f49465i) {
                C10878vf.this.f49466ju = true;
                C10878vf.this.f49465i.notify();
            }
            C7703w.m33547vf(C10878vf.this.f49472vf);
        }
    };

    public C10878vf(InputStream inputStream, int i, int i2) throws Throwable {
        this.f49472vf = inputStream;
        this.f49459a = i;
        if (i2 <= 0) {
            i2 = 1;
        } else if (i2 > 64) {
            i2 = 64;
        }
        this.f49471t = i2;
        m53067t();
    }

    @Override // com.byazt.p784yb.InterfaceC10876a
    /* JADX INFO: renamed from: vf */
    public C10395vf mo53060vf() throws BaseException, InterruptedException {
        return m53065i();
    }

    @Override // com.byazt.p784yb.InterfaceC10876a
    /* JADX INFO: renamed from: vf */
    public void mo53061vf(C10395vf c10395vf) {
        m53063a(c10395vf);
    }

    @Override // com.byazt.p784yb.InterfaceC10876a
    /* JADX INFO: renamed from: a */
    public void mo53059a() {
        synchronized (this.f49461dt) {
            this.f49467l = true;
            this.f49461dt.notify();
        }
        Future future = this.f49468lg;
        if (future != null) {
            try {
                future.cancel(true);
            } catch (Throwable unused) {
            }
            this.f49468lg = null;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m53067t() throws Throwable {
        this.f49468lg = C9018t.m42221cz().submit(this.f49460cz);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public C10395vf m53064dt() throws InterruptedException, C10393qa {
        int i;
        C10395vf c10395vf = this.f49474y;
        if (c10395vf != null) {
            if (this.f49467l) {
                throw new C10393qa("");
            }
            this.f49474y = c10395vf.f47222dt;
            c10395vf.f47222dt = null;
            return c10395vf;
        }
        synchronized (this.f49461dt) {
            try {
                if (this.f49467l) {
                    throw new C10393qa("");
                }
                C10395vf c10395vf2 = this.f49473w;
                if (c10395vf2 == null && (i = this.f49470qa) < this.f49471t) {
                    this.f49470qa = i + 1;
                    return new C10395vf(this.f49459a);
                }
                while (c10395vf2 == null) {
                    this.f49461dt.wait();
                    if (this.f49467l) {
                        throw new C10393qa("");
                    }
                    c10395vf2 = this.f49473w;
                }
                this.f49474y = c10395vf2.f47222dt;
                this.f49469mj = null;
                this.f49473w = null;
                c10395vf2.f47222dt = null;
                return c10395vf2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53063a(C10395vf c10395vf) {
        synchronized (this.f49461dt) {
            try {
                C10395vf c10395vf2 = this.f49469mj;
                if (c10395vf2 == null) {
                    this.f49469mj = c10395vf;
                    this.f49473w = c10395vf;
                    this.f49461dt.notify();
                } else {
                    c10395vf2.f47222dt = c10395vf;
                    this.f49469mj = c10395vf;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private C10395vf m53065i() throws BaseException, InterruptedException {
        C10395vf c10395vf;
        C10395vf c10395vf2 = this.f49475z;
        if (c10395vf2 != null) {
            this.f49475z = c10395vf2.f47222dt;
            c10395vf2.f47222dt = null;
            return c10395vf2;
        }
        synchronized (this.f49465i) {
            try {
                c10395vf = this.f49463g;
                if (c10395vf == null) {
                    do {
                        if (this.f49466ju) {
                            m53073w();
                        }
                        this.f49465i.wait();
                        c10395vf = this.f49463g;
                    } while (c10395vf == null);
                }
                this.f49475z = c10395vf.f47222dt;
                this.f49462fo = null;
                this.f49463g = null;
                c10395vf.f47222dt = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c10395vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m53068t(C10395vf c10395vf) {
        synchronized (this.f49465i) {
            try {
                C10395vf c10395vf2 = this.f49462fo;
                if (c10395vf2 == null) {
                    this.f49462fo = c10395vf;
                    this.f49463g = c10395vf;
                    this.f49465i.notify();
                } else {
                    c10395vf2.f47222dt = c10395vf;
                    this.f49462fo = c10395vf;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private void m53073w() throws BaseException {
        Throwable th = this.f49464h;
        if (th != null) {
            if (th instanceof C10393qa) {
                throw new BaseException(1068, "async reader closed!");
            }
            C7703w.m33544vf(th, "async_read");
        }
        throw new BaseException(1069, "async reader terminated!");
    }
}
