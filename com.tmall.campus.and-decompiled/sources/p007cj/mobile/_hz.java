package p007cj.mobile;

import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class _hz {

    /* JADX INFO: renamed from: _a */
    public final _nd f1329_a;

    /* JADX INFO: renamed from: _b */
    public final _az f1330_b;

    /* JADX INFO: renamed from: _f */
    public volatile Thread f1334_f;

    /* JADX INFO: renamed from: _g */
    public volatile boolean f1335_g;

    /* JADX INFO: renamed from: _c */
    public final Object f1331_c = new Object();

    /* JADX INFO: renamed from: _d */
    public final Object f1332_d = new Object();

    /* JADX INFO: renamed from: _h */
    public volatile int f1336_h = -1;

    /* JADX INFO: renamed from: _e */
    public final AtomicInteger f1333_e = new AtomicInteger();

    /* JADX INFO: renamed from: cj.mobile._hz$_a */
    public class RunnableC1586_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _hz f1337_a;

        public RunnableC1586_a(_ea _eaVar) {
            this.f1337_a = _eaVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
        
            r3 = r3 + ((long) r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
        
            r5 = r0.f1332_d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x006f, code lost:
        
            monitor-enter(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0078, code lost:
        
            if (java.lang.Thread.currentThread().isInterrupted() != false) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        
            if (r0.f1335_g == false) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
        
            if (r0.f1330_b.available() != r0.f1329_a.length()) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x008f, code lost:
        
            r0.f1330_b.mo431_a();
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0095, code lost:
        
            r6 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
        
            monitor-exit(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x009a, code lost:
        
            r0.f1336_h = 100;
            r5 = r0.f1336_h;
            r6 = (p007cj.mobile._ea) r0;
            r7 = r6.f817_k;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00a3, code lost:
        
            if (r7 == null) goto L68;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00a5, code lost:
        
            r8 = r6.f816_j.f752_b;
            r6 = r6.f815_i.f836_c.f2101_a;
            r7.mo443_a(r8, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00b4, code lost:
        
            throw r6;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            byte[] bArr;
            _hz _hzVar = this.f1337_a;
            _hzVar.getClass();
            long length = -1;
            long jAvailable = 0;
            try {
                jAvailable = _hzVar.f1330_b.available();
                _hzVar.f1329_a.mo608_a(jAvailable);
                length = _hzVar.f1329_a.length();
                bArr = new byte[8192];
            } finally {
                try {
                    return;
                } finally {
                }
            }
            while (true) {
                int i = _hzVar.f1329_a.read(bArr);
                if (i == -1) {
                    break;
                }
                synchronized (_hzVar.f1332_d) {
                    if (Thread.currentThread().isInterrupted() || _hzVar.f1335_g) {
                        break;
                    } else {
                        _hzVar.f1330_b.mo432_a(i, bArr);
                    }
                }
                _hzVar.m761_a(jAvailable, length);
            }
            try {
                _hzVar.f1329_a.close();
            } catch (_i0 e) {
                StringBuilder sbM779_a = _ib.m779_a("Error closing source ");
                sbM779_a.append(_hzVar.f1329_a);
                new _i0(sbM779_a.toString(), e);
            }
            _hzVar.m761_a(jAvailable, length);
        }
    }

    public _hz(_nd _ndVar, _az _azVar) {
        this.f1329_a = (_nd) _hx.m760_a(_ndVar);
        this.f1330_b = (_az) _hx.m760_a(_azVar);
    }

    /* JADX INFO: renamed from: _a */
    public final void m761_a(long j, long j2) {
        _ea _eaVar;
        _b1 _b1Var;
        int i = j2 == 0 ? 100 : (int) ((j / j2) * 100.0f);
        boolean z = i != this.f1336_h;
        if (j2 >= 0 && z && (_b1Var = (_eaVar = (_ea) this).f817_k) != null) {
            File file = _eaVar.f816_j.f752_b;
            String str = _eaVar.f815_i.f836_c.f2101_a;
            _b1Var.mo443_a(file, i);
        }
        this.f1336_h = i;
        synchronized (this.f1331_c) {
            this.f1331_c.notifyAll();
        }
    }
}
