package com.kwad.framework.filedownloader.download;

import android.database.sqlite.SQLiteFullException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.kwad.framework.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.kwad.framework.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.kwad.framework.filedownloader.message.C14309e;
import com.kwad.framework.filedownloader.message.C14310f;
import com.kwad.framework.filedownloader.p1064b.InterfaceC14261a;
import com.kwad.framework.filedownloader.p1066d.C14272c;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14293e;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import com.kwad.framework.filedownloader.services.C14324f;
import com.kwad.sdk.crash.utils.C15326h;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.download.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14279d implements Handler.Callback {
    private volatile Thread aAD;
    private final a aBQ;
    private final int aBR;
    private final int aBS;
    private final int aBT;
    private long aBU;
    private HandlerThread aBV;
    private volatile boolean aBY;
    private final C14272c aBi;
    private Handler handler;
    private volatile boolean aBW = false;
    private volatile long aBC = 0;
    private final AtomicLong aBX = new AtomicLong();
    private boolean aBZ = true;
    private final InterfaceC14261a aBd = C14277b.m65780Ca().m65787Cc();

    public C14279d(C14272c c14272c, int i, int i2, int i3) {
        this.aBi = c14272c;
        this.aBS = i2 < 5 ? 5 : i2;
        this.aBT = i3;
        this.aBQ = new a();
        this.aBR = i;
    }

    public final boolean isAlive() {
        HandlerThread handlerThread = this.aBV;
        return handlerThread != null && handlerThread.isAlive();
    }

    /* JADX INFO: renamed from: Cs */
    public final void m65820Cs() {
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.aBV.quit();
            this.aAD = Thread.currentThread();
            while (this.aBW) {
                LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(100L));
            }
            this.aAD = null;
        }
    }

    /* JADX INFO: renamed from: Ct */
    public final void m65821Ct() {
        this.aBi.m65732d((byte) 1);
        this.aBd.mo65638cG(this.aBi.getId());
        m65816c((byte) 1);
    }

    /* JADX INFO: renamed from: Cu */
    public final void m65822Cu() {
        this.aBi.m65732d((byte) 6);
        m65816c((byte) 6);
        this.aBd.mo65633cB(this.aBi.getId());
    }

    /* JADX INFO: renamed from: a */
    public final void m65827a(boolean z, long j, String str, String str2) {
        String strM65721CY = this.aBi.m65721CY();
        if (strM65721CY != null && !strM65721CY.equals(str)) {
            throw new IllegalArgumentException(C14294f.m65906c("callback onConnected must with precondition succeed, but the etag is changes(%s != %s)", str, strM65721CY));
        }
        this.aBQ.m65831bw(z);
        this.aBi.m65732d((byte) 2);
        this.aBi.m65727ah(j);
        this.aBi.m65729cg(str);
        this.aBi.m65731ci(str2);
        this.aBd.mo65625a(this.aBi.getId(), j, str, str2);
        m65816c((byte) 2);
        this.aBU = m65819h(j, this.aBT);
        this.aBY = true;
    }

    /* JADX INFO: renamed from: Cv */
    public final void m65823Cv() {
        HandlerThread handlerThread = new HandlerThread("source-status-callback", 10);
        this.aBV = handlerThread;
        handlerThread.start();
        this.handler = new Handler(this.aBV.getLooper(), this);
    }

    public final void onProgress(long j) {
        this.aBX.addAndGet(j);
        this.aBi.m65726ag(j);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zM65813ac = m65813ac(jElapsedRealtime);
        Handler handler = this.handler;
        if (handler == null) {
            m65814b(jElapsedRealtime, zM65813ac);
        } else if (zM65813ac) {
            m65815b(handler.obtainMessage(3));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m65826a(Exception exc, int i, long j) {
        this.aBX.set(0L);
        this.aBi.m65726ag(-j);
        Handler handler = this.handler;
        if (handler == null) {
            m65812a(exc, i);
        } else {
            m65815b(handler.obtainMessage(5, i, 0, exc));
        }
    }

    /* JADX INFO: renamed from: Cw */
    public final void m65824Cw() {
        m65808CB();
    }

    /* JADX INFO: renamed from: c */
    public final void m65828c(Exception exc) {
        m65818e(exc);
    }

    /* JADX INFO: renamed from: Cx */
    public final void m65825Cx() {
        if (m65807CA()) {
            return;
        }
        m65810Cz();
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m65815b(Message message) {
        if (!this.aBV.isAlive()) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.", Integer.valueOf(message.what));
            }
            return;
        }
        try {
            this.handler.sendMessage(message);
        } catch (IllegalStateException e) {
            if (!this.aBV.isAlive()) {
                if (C14292d.aDr) {
                    C14292d.m65880c(this, "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.", Integer.valueOf(message.what));
                    return;
                }
                return;
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: h */
    private static long m65819h(long j, long j2) {
        if (j2 <= 0) {
            return -1L;
        }
        if (j == -1) {
            return 1L;
        }
        long j3 = j / (j2 + 1);
        if (j3 <= 0) {
            return 1L;
        }
        return j3;
    }

    /* JADX INFO: renamed from: d */
    private Exception m65817d(Exception exc) {
        long length;
        String strM65722Cp = this.aBi.m65722Cp();
        if ((!this.aBi.isChunked() && !C14293e.m65884Dz().aDx) || !(exc instanceof IOException) || !new File(strM65722Cp).exists()) {
            return exc;
        }
        long availableBytes = C15326h.getAvailableBytes(strM65722Cp);
        if (availableBytes > 4096) {
            return exc;
        }
        File file = new File(strM65722Cp);
        if (!file.exists()) {
            C14292d.m65878a(this, exc, "Exception with: free space isn't enough, and the target file not exist.", new Object[0]);
            length = 0;
        } else {
            length = file.length();
        }
        return new FileDownloadOutOfSpaceException(availableBytes, 4096L, length, exc);
    }

    /* JADX INFO: renamed from: a */
    private void m65811a(SQLiteFullException sQLiteFullException) {
        int id = this.aBi.getId();
        if (C14292d.aDr) {
            C14292d.m65880c(this, "the data of the task[%d] is dirty, because the SQLite full exception[%s], so remove it from the database directly.", Integer.valueOf(id), sQLiteFullException.toString());
        }
        this.aBi.m65730ch(sQLiteFullException.toString());
        this.aBi.m65732d((byte) -1);
        this.aBd.mo65637cF(id);
        this.aBd.mo65636cE(id);
    }

    /* JADX INFO: renamed from: Cy */
    private void m65809Cy() {
        String strM65722Cp = this.aBi.m65722Cp();
        String targetFilePath = this.aBi.getTargetFilePath();
        File file = new File(strM65722Cp);
        try {
            File file2 = new File(targetFilePath);
            if (file2.exists()) {
                long length = file2.length();
                if (!file2.delete()) {
                    throw new IOException(C14294f.m65906c("Can't delete the old file([%s], [%d]), so can't replace it with the new downloaded one.", targetFilePath, Long.valueOf(length)));
                }
                C14292d.m65881d(this, "The target file([%s], [%d]) will be replaced with the new downloaded file[%d]", targetFilePath, Long.valueOf(length), Long.valueOf(file.length()));
            }
            if (!file.renameTo(file2)) {
                throw new IOException(C14294f.m65906c("Can't rename the  temp downloaded file(%s) to the target file(%s)", strM65722Cp, targetFilePath));
            }
            if (!file.exists() || file.delete()) {
                return;
            }
            C14292d.m65881d(this, "delete the temp file(%s) failed, on completed downloading.", strM65722Cp);
        } catch (Throwable th) {
            if (file.exists() && !file.delete()) {
                C14292d.m65881d(this, "delete the temp file(%s) failed, on completed downloading.", strM65722Cp);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        this.aBW = true;
        int i = message.what;
        try {
            if (i == 3) {
                m65814b(SystemClock.elapsedRealtime(), true);
            } else {
                if (i == 5) {
                    m65812a((Exception) message.obj, message.arg1);
                }
                this.aBW = false;
                if (this.aAD != null) {
                    LockSupport.unpark(this.aAD);
                }
                return true;
            }
            this.aBW = false;
            if (this.aAD != null) {
            }
            return true;
        } catch (Throwable th) {
            this.aBW = false;
            if (this.aAD != null) {
                LockSupport.unpark(this.aAD);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m65814b(long j, boolean z) {
        if (this.aBi.m65720CX() == this.aBi.getTotal()) {
            this.aBd.mo65630b(this.aBi.getId(), this.aBi.m65720CX());
            return;
        }
        if (this.aBY) {
            this.aBY = false;
            this.aBi.m65732d((byte) 3);
        }
        if (z) {
            this.aBC = j;
            m65816c((byte) 3);
            this.aBX.set(0L);
        }
    }

    /* JADX INFO: renamed from: Cz */
    private void m65810Cz() {
        m65809Cy();
        this.aBi.m65732d((byte) -3);
        this.aBd.mo65632c(this.aBi.getId(), this.aBi.getTotal());
        this.aBd.mo65636cE(this.aBi.getId());
        m65816c((byte) -3);
        if (C14293e.m65884Dz().aDy) {
            C14324f.m66047f(this.aBi);
        }
    }

    /* JADX INFO: renamed from: CA */
    private boolean m65807CA() {
        if (this.aBi.isChunked()) {
            C14272c c14272c = this.aBi;
            c14272c.m65727ah(c14272c.m65720CX());
            return false;
        }
        if (this.aBi.m65720CX() == this.aBi.getTotal()) {
            return false;
        }
        m65828c(new FileDownloadGiveUpRetryException(C14294f.m65906c("sofar[%d] not equal total[%d]", Long.valueOf(this.aBi.m65720CX()), Long.valueOf(this.aBi.getTotal()))));
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m65812a(Exception exc, int i) {
        Exception excM65817d = m65817d(exc);
        this.aBQ.m65833f(excM65817d);
        this.aBQ.m65832cM(this.aBR - i);
        this.aBi.m65732d((byte) 5);
        this.aBi.m65730ch(excM65817d.toString());
        this.aBd.mo65627a(this.aBi.getId(), excM65817d);
        m65816c((byte) 5);
    }

    /* JADX INFO: renamed from: CB */
    private void m65808CB() {
        this.aBi.m65732d((byte) -2);
        this.aBd.mo65639d(this.aBi.getId(), this.aBi.m65720CX());
        m65816c((byte) -2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: e */
    private void m65818e(Exception exc) {
        SQLiteFullException sQLiteFullException;
        Exception excM65817d = m65817d(exc);
        if (excM65817d instanceof SQLiteFullException) {
            m65811a((SQLiteFullException) excM65817d);
            sQLiteFullException = excM65817d;
        } else {
            try {
                this.aBi.m65732d((byte) -1);
                this.aBi.m65730ch(exc.toString());
                this.aBd.mo65628a(this.aBi.getId(), excM65817d, this.aBi.m65720CX());
                sQLiteFullException = excM65817d;
            } catch (SQLiteFullException e) {
                SQLiteFullException sQLiteFullException2 = e;
                m65811a(sQLiteFullException2);
                sQLiteFullException = sQLiteFullException2;
            }
        }
        this.aBQ.m65833f(sQLiteFullException);
        m65816c((byte) -1);
    }

    /* JADX INFO: renamed from: ac */
    private boolean m65813ac(long j) {
        if (!this.aBZ) {
            return this.aBU != -1 && this.aBX.get() >= this.aBU && j - this.aBC >= ((long) this.aBS);
        }
        this.aBZ = false;
        return true;
    }

    /* JADX INFO: renamed from: c */
    private void m65816c(byte b) {
        if (b == -2) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "High concurrent cause, Already paused and we don't need to call-back to Task in here, %d", Integer.valueOf(this.aBi.getId()));
                return;
            }
            return;
        }
        C14309e.m65976CR().m65978s(C14310f.m65980a(b, this.aBi, this.aBQ));
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.download.d$a */
    public static class a {
        private boolean aCa;
        private Exception aCb;
        private int aCc;

        /* JADX INFO: renamed from: bw */
        public final void m65831bw(boolean z) {
            this.aCa = z;
        }

        /* JADX INFO: renamed from: CC */
        public final boolean m65830CC() {
            return this.aCa;
        }

        /* JADX INFO: renamed from: f */
        public final void m65833f(Exception exc) {
            this.aCb = exc;
        }

        /* JADX INFO: renamed from: cM */
        public final void m65832cM(int i) {
            this.aCc = i;
        }

        public final Exception getException() {
            return this.aCb;
        }

        /* JADX INFO: renamed from: AL */
        public final int m65829AL() {
            return this.aCc;
        }
    }
}
