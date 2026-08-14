package com.kwad.framework.filedownloader;

import android.text.TextUtils;
import com.kwad.framework.filedownloader.C14269d;
import com.kwad.framework.filedownloader.InterfaceC14253a;
import com.kwad.framework.filedownloader.InterfaceC14332x;
import com.kwad.framework.filedownloader.p1066d.C14271b;
import com.kwad.framework.filedownloader.p1066d.C14273d;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14266c implements InterfaceC14253a, InterfaceC14253a.a, C14269d.a {
    private final InterfaceC14332x ayW;
    private final InterfaceC14332x.a ayX;
    private int ayY;
    private ArrayList<Object> ayZ;
    private String aza;
    private String azb;
    private boolean azc;
    private C14271b azd;
    private AbstractC14297i aze;
    private Object azf;
    private final Object azo;
    private final String mUrl;
    private int azg = 0;
    private boolean azh = false;
    private boolean azi = false;
    private int azj = 100;
    private int azk = 10;
    private boolean azl = false;
    volatile int azm = 0;
    private boolean azn = false;
    private final Object azp = new Object();
    private volatile boolean azq = false;

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.a
    /* JADX INFO: renamed from: AP */
    public final InterfaceC14253a mo65591AP() {
        return this;
    }

    @Override // com.kwad.framework.filedownloader.C14269d.a
    /* JADX INFO: renamed from: Bd */
    public final InterfaceC14253a.a mo65672Bd() {
        return this;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m65670a(C14266c c14266c, boolean z) {
        c14266c.azn = true;
        return true;
    }

    public C14266c(String str) {
        this.mUrl = str;
        Object obj = new Object();
        this.azo = obj;
        C14269d c14269d = new C14269d(this, obj);
        this.ayW = c14269d;
        this.ayX = c14269d;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: bT */
    public final InterfaceC14253a mo65582bT(String str) {
        return mo65587c(str, false);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: c */
    public final InterfaceC14253a mo65587c(String str, boolean z) {
        this.aza = str;
        if (C14292d.aDr) {
            C14292d.m65880c(this, "setPath %s", str);
        }
        this.azc = z;
        if (z) {
            this.azb = null;
        } else {
            this.azb = new File(str).getName();
        }
        return this;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: a */
    public final InterfaceC14253a mo65581a(AbstractC14297i abstractC14297i) {
        this.aze = abstractC14297i;
        if (C14292d.aDr) {
            C14292d.m65880c(this, "setListener %s", abstractC14297i);
        }
        return this;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: i */
    public final InterfaceC14253a mo65589i(Object obj) {
        this.azf = obj;
        if (C14292d.aDr) {
            C14292d.m65880c(this, "setTag %s", obj);
        }
        return this;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: bs */
    public final InterfaceC14253a mo65584bs(boolean z) {
        this.azl = true;
        return this;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: cp */
    public final InterfaceC14253a mo65588cp(int i) {
        this.azg = 3;
        return this;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: y */
    public final InterfaceC14253a mo65590y(String str, String str2) {
        m65669Bb();
        this.azd.m65710A(str, str2);
        return this;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: bU */
    public final InterfaceC14253a mo65583bU(String str) {
        if (this.azd == null) {
            synchronized (this.azp) {
                try {
                    if (this.azd == null) {
                        return this;
                    }
                } finally {
                }
            }
        }
        this.azd.m65712cf(str);
        return this;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: bt */
    public final InterfaceC14253a mo65585bt(boolean z) {
        this.azh = z;
        return this;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: bu */
    public final InterfaceC14253a mo65586bu(boolean z) {
        this.azi = z;
        return this;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: Aw */
    public final InterfaceC14253a.b mo65577Aw() {
        return new a(this, (byte) 0);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: Ax */
    public final boolean mo65578Ax() {
        if (isRunning()) {
            C14292d.m65881d(this, "This task[%d] is running, if you want start the same task, please create a new one by FileDownloader#create", Integer.valueOf(getId()));
            return false;
        }
        this.azm = 0;
        this.azn = false;
        this.azq = false;
        this.ayW.reset();
        return true;
    }

    /* JADX INFO: renamed from: AZ */
    private boolean m65667AZ() {
        return this.ayW.mo65692AH() != 0;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final boolean isRunning() {
        if (C14317r.m66014BG().m66023BK().mo66069d(this)) {
            return true;
        }
        return C14273d.m65737cY(mo65569AH());
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: Ay */
    public final boolean mo65579Ay() {
        return this.azm != 0;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final int start() {
        if (this.azn) {
            throw new IllegalStateException("If you start the task manually, it means this task doesn't belong to a queue, so you must not invoke BaseDownloadTask#ready() or InQueueTask#enqueue() before you start() this method. For detail: If this task doesn't belong to a queue, what is just an isolated task, you just need to invoke BaseDownloadTask#start() to start this task, that's all. In other words, If this task doesn't belong to a queue, you must not invoke BaseDownloadTask#ready() method or InQueueTask#enqueue() method before invoke BaseDownloadTask#start(), If you do that and if there is the same listener object to start a queue in another thread, this task may be assembled by the queue, in that case, when you invoke BaseDownloadTask#start() manually to start this task or this task is started by the queue, there is an exception buried in there, because this task object is started two times without declare BaseDownloadTask#reuse() : 1. you invoke BaseDownloadTask#start() manually;  2. the queue start this task automatically.");
        }
        return m65668Ba();
    }

    /* JADX INFO: renamed from: Ba */
    private int m65668Ba() {
        if (m65667AZ()) {
            if (isRunning()) {
                throw new IllegalStateException(C14294f.m65906c("This task is running %d, if you want to start the same task, please create a new one by FileDownloader.create", Integer.valueOf(getId())));
            }
            throw new IllegalStateException("This task is dirty to restart, If you want to reuse this task, please invoke #reuse method manually and retry to restart again." + this.ayW.toString());
        }
        if (!mo65579Ay()) {
            mo65594AS();
        }
        this.ayW.mo65697Bg();
        return getId();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final boolean pause() {
        boolean zPause;
        synchronized (this.azo) {
            zPause = this.ayW.pause();
        }
        return zPause;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final boolean cancel() {
        return pause();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final int getId() {
        int i = this.ayY;
        if (i != 0) {
            return i;
        }
        if (TextUtils.isEmpty(this.aza) || TextUtils.isEmpty(this.mUrl)) {
            return 0;
        }
        int iM65919g = C14294f.m65919g(this.mUrl, this.aza, this.azc);
        this.ayY = iM65919g;
        return iM65919g;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final String getUrl() {
        return this.mUrl;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: Az */
    public final int mo65580Az() {
        return this.azj;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AA */
    public final int mo65562AA() {
        return this.azk;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final String getPath() {
        return this.aza;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AB */
    public final boolean mo65563AB() {
        return this.azc;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final String getFilename() {
        return this.azb;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final String getTargetFilePath() {
        return C14294f.m65897a(getPath(), mo65563AB(), getFilename());
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AC */
    public final AbstractC14297i mo65564AC() {
        return this.aze;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AD */
    public final int mo65565AD() {
        return getSmallFileSoFarBytes();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final int getSmallFileSoFarBytes() {
        if (this.ayW.mo65698Bh() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.ayW.mo65698Bh();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AE */
    public final long mo65566AE() {
        return this.ayW.mo65698Bh();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AF */
    public final int mo65567AF() {
        return getSmallFileTotalBytes();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final int getSmallFileTotalBytes() {
        if (this.ayW.getTotalBytes() > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) this.ayW.getTotalBytes();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AG */
    public final long mo65568AG() {
        return this.ayW.getTotalBytes();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final int getSpeed() {
        return this.ayW.getSpeed();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AH */
    public final byte mo65569AH() {
        return this.ayW.mo65692AH();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final long getStatusUpdateTime() {
        return this.ayW.getStatusUpdateTime();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AI */
    public final boolean mo65570AI() {
        return this.azl;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AJ */
    public final Throwable mo65571AJ() {
        return this.ayW.mo65693AJ();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    public final Object getTag() {
        return this.azf;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AK */
    public final int mo65572AK() {
        return this.azg;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AL */
    public final int mo65573AL() {
        return this.ayW.mo65694AL();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AM */
    public final boolean mo65574AM() {
        return this.azh;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AN */
    public final boolean mo65575AN() {
        return this.ayW.mo65695AN();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a
    /* JADX INFO: renamed from: AO */
    public final boolean mo65576AO() {
        return this.azi;
    }

    /* JADX INFO: renamed from: Bb */
    private void m65669Bb() {
        if (this.azd == null) {
            synchronized (this.azp) {
                try {
                    if (this.azd == null) {
                        this.azd = new C14271b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.kwad.framework.filedownloader.C14269d.a
    /* JADX INFO: renamed from: Bc */
    public final C14271b mo65671Bc() {
        return this.azd;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.a
    /* JADX INFO: renamed from: AU */
    public final void mo65596AU() {
        this.azq = true;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.a
    public final void free() {
        this.ayW.free();
        if (C14296h.m65921Bn().m65922a(this)) {
            this.azq = false;
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.a
    /* JADX INFO: renamed from: AV */
    public final void mo65597AV() {
        m65668Ba();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.a
    /* JADX INFO: renamed from: AW */
    public final boolean mo65598AW() {
        ArrayList<Object> arrayList = this.ayZ;
        return arrayList != null && arrayList.size() > 0;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.a
    /* JADX INFO: renamed from: AT */
    public final boolean mo65595AT() {
        return this.azq;
    }

    @Override // com.kwad.framework.filedownloader.C14269d.a
    public final void setFileName(String str) {
        this.azb = str;
    }

    @Override // com.kwad.framework.filedownloader.C14269d.a
    /* JADX INFO: renamed from: Be */
    public final ArrayList<Object> mo65673Be() {
        return this.ayZ;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.a
    /* JADX INFO: renamed from: AQ */
    public final InterfaceC14332x.a mo65592AQ() {
        return this.ayX;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.a
    /* JADX INFO: renamed from: cq */
    public final boolean mo65599cq(int i) {
        return getId() == i;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.a
    public final boolean isOver() {
        return C14273d.m65736cX(mo65569AH());
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.a
    /* JADX INFO: renamed from: AR */
    public final int mo65593AR() {
        return this.azm;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.a
    /* JADX INFO: renamed from: AS */
    public final void mo65594AS() {
        int iHashCode;
        if (mo65564AC() != null) {
            iHashCode = mo65564AC().hashCode();
        } else {
            iHashCode = hashCode();
        }
        this.azm = iHashCode;
    }

    public final String toString() {
        return C14294f.m65906c("%d@%s", Integer.valueOf(getId()), super.toString());
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.c$a */
    public static final class a implements InterfaceC14253a.b {
        private final C14266c azr;

        public /* synthetic */ a(C14266c c14266c, byte b) {
            this(c14266c);
        }

        private a(C14266c c14266c) {
            this.azr = c14266c;
            C14266c.m65670a(c14266c, true);
        }

        @Override // com.kwad.framework.filedownloader.InterfaceC14253a.b
        /* JADX INFO: renamed from: AX */
        public final int mo65600AX() {
            int id = this.azr.getId();
            if (C14292d.aDr) {
                C14292d.m65880c(this, "add the task[%d] to the queue", Integer.valueOf(id));
            }
            C14296h.m65921Bn().m65925c(this.azr);
            return id;
        }
    }
}
