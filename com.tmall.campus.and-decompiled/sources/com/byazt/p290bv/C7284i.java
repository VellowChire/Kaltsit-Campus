package com.byazt.p290bv;

import android.os.Handler;
import android.util.Log;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.concurrent.Callable;
import javax.net.ssl.SSLException;

/* JADX INFO: renamed from: com.byazt.bv.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 876, 73})
public class C7284i<T> {

    /* JADX INFO: renamed from: a */
    public int f30587a;

    /* JADX INFO: renamed from: dt */
    public final int f30588dt;

    /* JADX INFO: renamed from: fo */
    public volatile boolean f30589fo;

    /* JADX INFO: renamed from: g */
    public long f30590g;

    /* JADX INFO: renamed from: i */
    public final long f30591i;

    /* JADX INFO: renamed from: l */
    public final Runnable f30592l;

    /* JADX INFO: renamed from: mj */
    public final a<T> f30593mj;

    /* JADX INFO: renamed from: t */
    public final Callable<T> f30594t;

    /* JADX INFO: renamed from: vf */
    public final Handler f30595vf;

    /* JADX INFO: renamed from: w */
    public volatile boolean f30596w;

    /* JADX INFO: renamed from: y */
    public volatile Thread f30597y;

    /* JADX INFO: renamed from: z */
    public volatile boolean f30598z;

    /* JADX INFO: renamed from: com.byazt.bv.i$a */
    public interface a<T> {
        /* JADX INFO: renamed from: vf */
        boolean mo30289vf(Exception exc);

        /* JADX INFO: renamed from: vf */
        boolean mo30290vf(T t);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30281vf(int i) {
        return i >= 500 || i == 429;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m30276i(C7284i c7284i) {
        int i = c7284i.f30587a;
        c7284i.f30587a = i + 1;
        return i;
    }

    private C7284i(vf<T> vfVar) {
        this.f30595vf = C8811fo.m40999t();
        this.f30587a = 0;
        this.f30596w = false;
        this.f30590g = 0L;
        this.f30589fo = false;
        this.f30598z = false;
        this.f30592l = new Runnable() { // from class: com.byazt.bv.i.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (C7284i.this.f30587a < C7284i.this.f30588dt && !C7284i.this.f30598z) {
                        if (!C9420y.m44864qa().m44899gn()) {
                            long jM30283w = C7284i.this.m30283w();
                            C7284i.m30276i(C7284i.this);
                            C7284i.this.f30594t.call();
                            C7284i.this.f30595vf.postDelayed(C7284i.this.f30592l, jM30283w);
                            return;
                        }
                        C7284i.this.m30287t();
                    }
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        };
        this.f30594t = vfVar.f30604vf;
        this.f30593mj = vfVar.f30600a;
        this.f30588dt = vfVar.f30603t;
        this.f30591i = vfVar.f30601dt;
        this.f30590g = vfVar.f30602i;
    }

    /* JADX INFO: renamed from: vf */
    public T m30288vf() throws Exception {
        this.f30597y = Thread.currentThread();
        this.f30587a = 0;
        T tCall = null;
        while (this.f30587a < this.f30588dt && !this.f30596w) {
            try {
            } catch (Exception e) {
                a<T> aVar = this.f30593mj;
                if (aVar != null && aVar.mo30289vf(e)) {
                    m30275dt();
                } else {
                    Log.getStackTraceString(e);
                    throw e;
                }
            }
            if (C9420y.m44864qa().m44899gn()) {
                this.f30596w = true;
                break;
            }
            tCall = this.f30594t.call();
            a<T> aVar2 = this.f30593mj;
            if (aVar2 == null || !aVar2.mo30290vf(tCall)) {
                break;
            }
            m30275dt();
        }
        return tCall;
    }

    /* JADX INFO: renamed from: dt */
    private void m30275dt() {
        if (this.f30596w) {
            return;
        }
        this.f30587a++;
        m30277i();
    }

    /* JADX INFO: renamed from: i */
    private void m30277i() {
        try {
            Thread.sleep(m30283w());
        } catch (InterruptedException unused) {
            this.f30596w = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public long m30283w() {
        return (long) ((this.f30590g * Math.pow(2.0d, this.f30587a)) + this.f30591i);
    }

    /* JADX INFO: renamed from: a */
    public void m30286a() {
        this.f30595vf.removeCallbacks(this.f30592l);
        if (this.f30587a >= this.f30588dt || this.f30589fo) {
            return;
        }
        if (C9420y.m44864qa().m44899gn()) {
            m30287t();
            return;
        }
        long jM30283w = m30283w();
        this.f30589fo = true;
        this.f30595vf.postDelayed(this.f30592l, jM30283w);
    }

    /* JADX INFO: renamed from: t */
    public void m30287t() {
        this.f30595vf.removeCallbacks(this.f30592l);
        this.f30587a = 0;
        this.f30589fo = false;
        this.f30598z = true;
    }

    /* JADX INFO: renamed from: com.byazt.bv.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 876, 304})
    public static class vf<T> {

        /* JADX INFO: renamed from: a */
        public a<T> f30600a;

        /* JADX INFO: renamed from: vf */
        public final Callable<T> f30604vf;

        /* JADX INFO: renamed from: t */
        public int f30603t = 5;

        /* JADX INFO: renamed from: dt */
        public long f30601dt = 0;

        /* JADX INFO: renamed from: i */
        public long f30602i = 1000;

        public vf(Callable<T> callable) {
            this.f30604vf = callable;
        }

        public vf(Callable<T> callable, a<T> aVar) {
            this.f30604vf = callable;
            this.f30600a = aVar;
        }

        /* JADX INFO: renamed from: vf */
        public vf<T> m30296vf(int i) {
            this.f30603t = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf<T> m30297vf(long j) {
            this.f30601dt = j;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C7284i<T> m30298vf() {
            return new C7284i<>(this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30282vf(Throwable th) {
        String message;
        if ((th instanceof UnknownHostException) || (th instanceof SSLException) || (th instanceof InterruptedIOException) || (th instanceof EOFException) || (th instanceof SocketException)) {
            return true;
        }
        if (!(th instanceof IOException) || (message = th.getMessage()) == null) {
            return false;
        }
        String lowerCase = message.toLowerCase();
        return lowerCase.contains("canceled") || lowerCase.contains("timeout") || lowerCase.contains("etimedout") || lowerCase.contains("enetunreach") || lowerCase.contains("econnreset") || lowerCase.contains("connection abort") || lowerCase.contains("software caused connection abort");
    }
}
