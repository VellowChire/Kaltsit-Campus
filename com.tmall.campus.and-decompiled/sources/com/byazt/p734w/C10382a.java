package com.byazt.p734w;

import androidx.annotation.NonNull;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.w.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 80, 63})
public class C10382a implements InterfaceC10384dt, InterfaceC10388i, InterfaceC10394t {

    /* JADX INFO: renamed from: a */
    public final int f47129a;

    /* JADX INFO: renamed from: fo */
    public volatile boolean f47131fo;

    /* JADX INFO: renamed from: g */
    public C10395vf f47132g;

    /* JADX INFO: renamed from: i */
    public C10395vf f47133i;

    /* JADX INFO: renamed from: mj */
    public C10395vf f47134mj;

    /* JADX INFO: renamed from: vf */
    public final int f47136vf;

    /* JADX INFO: renamed from: w */
    public C10395vf f47137w;

    /* JADX INFO: renamed from: y */
    public C10395vf f47138y;

    /* JADX INFO: renamed from: z */
    public int f47139z;

    /* JADX INFO: renamed from: t */
    public final Object f47135t = new Object();

    /* JADX INFO: renamed from: dt */
    public final Object f47130dt = new Object();

    public C10382a(int i, int i2) {
        i = i < 64 ? 64 : i;
        i2 = i2 < 8192 ? 8192 : i2;
        this.f47136vf = i;
        this.f47129a = i2;
    }

    @Override // com.byazt.p734w.InterfaceC10384dt
    @NonNull
    /* JADX INFO: renamed from: vf */
    public C10395vf mo50637vf() throws InterruptedException, C10393qa {
        C10395vf c10395vf;
        C10395vf c10395vf2 = this.f47132g;
        if (c10395vf2 != null) {
            this.f47132g = c10395vf2.f47222dt;
            c10395vf2.f47222dt = null;
            return c10395vf2;
        }
        synchronized (this.f47130dt) {
            try {
                c10395vf = this.f47134mj;
                while (c10395vf == null) {
                    if (this.f47131fo) {
                        throw new C10393qa("read");
                    }
                    this.f47130dt.wait();
                    c10395vf = this.f47134mj;
                }
                this.f47132g = c10395vf.f47222dt;
                this.f47138y = null;
                this.f47134mj = null;
                c10395vf.f47222dt = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c10395vf;
    }

    @Override // com.byazt.p734w.InterfaceC10394t
    /* JADX INFO: renamed from: vf */
    public void mo50638vf(@NonNull C10395vf c10395vf) {
        synchronized (this.f47135t) {
            try {
                C10395vf c10395vf2 = this.f47137w;
                if (c10395vf2 == null) {
                    this.f47137w = c10395vf;
                    this.f47133i = c10395vf;
                } else {
                    c10395vf2.f47222dt = c10395vf;
                    this.f47137w = c10395vf;
                }
                this.f47135t.notify();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p734w.InterfaceC10394t
    @NonNull
    /* JADX INFO: renamed from: a */
    public C10395vf mo50634a() throws InterruptedException, C10393qa {
        synchronized (this.f47135t) {
            try {
                if (this.f47131fo) {
                    throw new C10393qa("obtain");
                }
                C10395vf c10395vf = this.f47133i;
                if (c10395vf == null) {
                    int i = this.f47139z;
                    if (i < this.f47136vf) {
                        this.f47139z = i + 1;
                        return new C10395vf(this.f47129a);
                    }
                    do {
                        this.f47135t.wait();
                        if (this.f47131fo) {
                            throw new C10393qa("obtain");
                        }
                        c10395vf = this.f47133i;
                    } while (c10395vf == null);
                }
                this.f47133i = c10395vf.f47222dt;
                if (c10395vf == this.f47137w) {
                    this.f47137w = null;
                }
                c10395vf.f47222dt = null;
                return c10395vf;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p734w.InterfaceC10388i
    /* JADX INFO: renamed from: a */
    public void mo50635a(@NonNull C10395vf c10395vf) {
        synchronized (this.f47130dt) {
            try {
                C10395vf c10395vf2 = this.f47138y;
                if (c10395vf2 == null) {
                    this.f47138y = c10395vf;
                    this.f47134mj = c10395vf;
                    this.f47130dt.notify();
                } else {
                    c10395vf2.f47222dt = c10395vf;
                    this.f47138y = c10395vf;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m50636t() {
        this.f47131fo = true;
        synchronized (this.f47135t) {
            this.f47135t.notifyAll();
        }
        synchronized (this.f47130dt) {
            this.f47130dt.notifyAll();
        }
    }
}
