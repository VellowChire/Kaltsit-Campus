package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.InterfaceC14253a;
import com.kwad.framework.filedownloader.InterfaceC14318s;
import com.kwad.framework.filedownloader.InterfaceC14332x;
import com.kwad.framework.filedownloader.message.C14310f;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import com.kwad.framework.filedownloader.p1066d.C14271b;
import com.kwad.framework.filedownloader.p1066d.C14273d;
import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import java.io.File;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14269d implements InterfaceC14253a.c, InterfaceC14332x, InterfaceC14332x.a, InterfaceC14332x.b {
    private long azA;
    private int azB;
    private boolean azC;
    private boolean azD;
    private String azE;
    private final Object azo;
    private InterfaceC14328t azs;
    private final a azt;
    private volatile long azv;
    private final InterfaceC14318s.b azx;
    private final InterfaceC14318s.a azy;
    private long azz;
    private volatile byte azu = 0;
    private Throwable azw = null;
    private boolean azF = false;

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.d$a */
    public interface a {
        /* JADX INFO: renamed from: Bc */
        C14271b mo65671Bc();

        /* JADX INFO: renamed from: Bd */
        InterfaceC14253a.a mo65672Bd();

        /* JADX INFO: renamed from: Be */
        ArrayList<Object> mo65673Be();

        void setFileName(String str);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x.a
    /* JADX INFO: renamed from: a */
    public final boolean mo65699a(MessageSnapshot messageSnapshot) {
        if (!C14273d.m65739x(mo65692AH(), messageSnapshot.mo65974AH())) {
            if (!C14292d.aDr) {
                return false;
            }
            C14292d.m65880c(this, "can't update mStatus change by keep ahead, %d, but the current mStatus is %d, %d", Byte.valueOf(this.azu), Byte.valueOf(mo65692AH()), Integer.valueOf(getId()));
            return false;
        }
        m65691e(messageSnapshot);
        return true;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x.a
    /* JADX INFO: renamed from: b */
    public final boolean mo65700b(MessageSnapshot messageSnapshot) {
        byte bMo65692AH = mo65692AH();
        byte bMo65974AH = messageSnapshot.mo65974AH();
        if (-2 == bMo65692AH && C14273d.m65737cY(bMo65974AH)) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "High concurrent cause, callback pending, but has already be paused %d", Integer.valueOf(getId()));
            }
            return true;
        }
        if (!C14273d.m65740y(bMo65692AH, bMo65974AH)) {
            if (!C14292d.aDr) {
                return false;
            }
            C14292d.m65880c(this, "can't update mStatus change by keep flow, %d, but the current mStatus is %d, %d", Byte.valueOf(this.azu), Byte.valueOf(mo65692AH()), Integer.valueOf(getId()));
            return false;
        }
        m65691e(messageSnapshot);
        return true;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x.a
    /* JADX INFO: renamed from: c */
    public final boolean mo65701c(MessageSnapshot messageSnapshot) {
        if (!C14273d.m65738f(this.azt.mo65672Bd().mo65591AP())) {
            return false;
        }
        m65691e(messageSnapshot);
        return true;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x.a
    /* JADX INFO: renamed from: d */
    public final boolean mo65702d(MessageSnapshot messageSnapshot) {
        if (!this.azt.mo65672Bd().mo65591AP().mo65563AB() || messageSnapshot.mo65974AH() != -4 || mo65692AH() != 2) {
            return false;
        }
        m65691e(messageSnapshot);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m65690b(byte b) {
        this.azu = b;
        this.azv = System.currentTimeMillis();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x.a
    /* JADX INFO: renamed from: Bf */
    public final InterfaceC14328t mo65696Bf() {
        return this.azs;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x.a
    /* JADX INFO: renamed from: n */
    public final MessageSnapshot mo65703n(Throwable th) {
        m65690b((byte) -1);
        this.azw = th;
        return C14310f.m65982a(getId(), mo65698Bh(), th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private void m65691e(MessageSnapshot messageSnapshot) {
        InterfaceC14253a interfaceC14253aMo65591AP = this.azt.mo65672Bd().mo65591AP();
        byte bMo65974AH = messageSnapshot.mo65974AH();
        m65690b(bMo65974AH);
        this.azC = messageSnapshot.m65963AN();
        if (bMo65974AH == -4) {
            this.azx.reset();
            int iM65926cr = C14296h.m65921Bn().m65926cr(interfaceC14253aMo65591AP.getId());
            if (iM65926cr + ((iM65926cr > 1 || !interfaceC14253aMo65591AP.mo65563AB()) ? 0 : C14296h.m65921Bn().m65926cr(C14294f.m65888D(interfaceC14253aMo65591AP.getUrl(), interfaceC14253aMo65591AP.getTargetFilePath()))) <= 1) {
                byte bMo65996cw = C14313n.m65991By().mo65996cw(interfaceC14253aMo65591AP.getId());
                C14292d.m65881d(this, "warn, but no mListener to receive, switch to pending %d %d", Integer.valueOf(interfaceC14253aMo65591AP.getId()), Integer.valueOf(bMo65996cw));
                if (C14273d.m65737cY(bMo65996cw)) {
                    m65690b((byte) 1);
                    this.azA = messageSnapshot.mo65967CM();
                    long jMo65969CO = messageSnapshot.mo65969CO();
                    this.azz = jMo65969CO;
                    this.azx.start(jMo65969CO);
                    this.azs.mo65952f(((MessageSnapshot.InterfaceC14303a) messageSnapshot).mo65973CQ());
                    return;
                }
            }
            C14296h.m65921Bn().m65923a(this.azt.mo65672Bd(), messageSnapshot);
            return;
        }
        if (bMo65974AH == -3) {
            this.azF = messageSnapshot.mo65968CN();
            this.azz = messageSnapshot.mo65967CM();
            this.azA = messageSnapshot.mo65967CM();
            C14296h.m65921Bn().m65923a(this.azt.mo65672Bd(), messageSnapshot);
            return;
        }
        if (bMo65974AH == -1) {
            this.azw = messageSnapshot.mo65970CP();
            this.azz = messageSnapshot.mo65969CO();
            C14296h.m65921Bn().m65923a(this.azt.mo65672Bd(), messageSnapshot);
            return;
        }
        if (bMo65974AH == 1) {
            this.azz = messageSnapshot.mo65969CO();
            this.azA = messageSnapshot.mo65967CM();
            this.azs.mo65952f(messageSnapshot);
            return;
        }
        if (bMo65974AH == 2) {
            this.azA = messageSnapshot.mo65967CM();
            this.azD = messageSnapshot.mo65964CC();
            this.azE = messageSnapshot.getEtag();
            String fileName = messageSnapshot.getFileName();
            if (fileName != null) {
                if (interfaceC14253aMo65591AP.getFilename() != null) {
                    C14292d.m65881d(this, "already has mFilename[%s], but assign mFilename[%s] again", interfaceC14253aMo65591AP.getFilename(), fileName);
                }
                this.azt.setFileName(fileName);
            }
            this.azx.start(this.azz);
            this.azs.mo65954h(messageSnapshot);
            return;
        }
        if (bMo65974AH == 3) {
            this.azz = messageSnapshot.mo65969CO();
            this.azx.mo65622aa(messageSnapshot.mo65969CO());
            this.azs.mo65955i(messageSnapshot);
        } else if (bMo65974AH != 5) {
            if (bMo65974AH != 6) {
                return;
            }
            this.azs.mo65953g(messageSnapshot);
        } else {
            this.azz = messageSnapshot.mo65969CO();
            this.azw = messageSnapshot.mo65970CP();
            this.azB = messageSnapshot.mo65962AL();
            this.azx.reset();
            this.azs.mo65957k(messageSnapshot);
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.c
    public final void onBegin() {
        if (C14292d.aDr) {
            C14292d.m65882e(this, "filedownloader:lifecycle:start %s by %d ", toString(), Byte.valueOf(mo65692AH()));
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14253a.c
    /* JADX INFO: renamed from: AY */
    public final void mo65601AY() {
        if (C14292d.aDr) {
            C14292d.m65882e(this, "filedownloader:lifecycle:over %s by %d ", toString(), Byte.valueOf(mo65692AH()));
        }
        this.azx.end(this.azz);
        if (this.azt.mo65673Be() != null) {
            ArrayList arrayList = (ArrayList) this.azt.mo65673Be().clone();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList.get(i);
            }
        }
        C14317r.m66014BG().m66023BK().mo66070e(this.azt.mo65672Bd());
    }

    public C14269d(a aVar, Object obj) {
        this.azo = obj;
        this.azt = aVar;
        C14260b c14260b = new C14260b();
        this.azx = c14260b;
        this.azy = c14260b;
        this.azs = new C14299k(aVar.mo65672Bd(), this);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x
    /* JADX INFO: renamed from: Bg */
    public final void mo65697Bg() {
        synchronized (this.azo) {
            try {
                if (this.azu != 0) {
                    C14292d.m65881d(this, "High concurrent cause, this task %d will not input to launch pool, because of the status isn't idle : %d", Integer.valueOf(getId()), Byte.valueOf(this.azu));
                    return;
                }
                m65690b((byte) 10);
                InterfaceC14253a.a aVarMo65672Bd = this.azt.mo65672Bd();
                InterfaceC14253a interfaceC14253aMo65591AP = aVarMo65672Bd.mo65591AP();
                if (C14292d.aDr) {
                    C14292d.m65882e(this, "call start Url[%s], Path[%s] Listener[%s], Tag[%s]", interfaceC14253aMo65591AP.getUrl(), interfaceC14253aMo65591AP.getPath(), interfaceC14253aMo65591AP.mo65564AC(), interfaceC14253aMo65591AP.getTag());
                }
                try {
                    prepare();
                    C14316q.m66008BE().m66009a(this);
                } catch (Throwable th) {
                    C14296h.m65921Bn().m65924b(aVarMo65672Bd);
                    C14296h.m65921Bn().m65923a(aVarMo65672Bd, mo65703n(th));
                }
                if (C14292d.aDr) {
                    C14292d.m65882e(this, "the task[%d] has been into the launch pool.", Integer.valueOf(getId()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x
    public final boolean pause() {
        if (C14273d.m65736cX(mo65692AH())) {
            if (!C14292d.aDr) {
                return false;
            }
            C14292d.m65880c(this, "High concurrent cause, Already is over, can't pause again, %d %d", Byte.valueOf(mo65692AH()), Integer.valueOf(this.azt.mo65672Bd().mo65591AP().getId()));
            return false;
        }
        m65690b((byte) -2);
        InterfaceC14253a.a aVarMo65672Bd = this.azt.mo65672Bd();
        InterfaceC14253a interfaceC14253aMo65591AP = aVarMo65672Bd.mo65591AP();
        C14316q.m66008BE().m66010b(this);
        if (C14292d.aDr) {
            C14292d.m65882e(this, "the task[%d] has been expired from the launch pool.", Integer.valueOf(getId()));
        }
        C14317r.m66014BG();
        if (!C14317r.m66015BI()) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "request pause the task[%d] to the download service, but the download service isn't connected yet.", Integer.valueOf(interfaceC14253aMo65591AP.getId()));
            }
        } else {
            C14313n.m65991By().mo65995cv(interfaceC14253aMo65591AP.getId());
        }
        C14296h.m65921Bn().m65924b(aVarMo65672Bd);
        C14296h.m65921Bn().m65923a(aVarMo65672Bd, C14310f.m65984e(interfaceC14253aMo65591AP));
        C14317r.m66014BG().m66023BK().mo66070e(aVarMo65672Bd);
        return true;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x
    /* JADX INFO: renamed from: AH */
    public final byte mo65692AH() {
        return this.azu;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x
    public final long getStatusUpdateTime() {
        return this.azv;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x
    public final void reset() {
        this.azw = null;
        this.azE = null;
        this.azD = false;
        this.azB = 0;
        this.azF = false;
        this.azC = false;
        this.azz = 0L;
        this.azA = 0L;
        this.azx.reset();
        if (C14273d.m65736cX(this.azu)) {
            this.azs.mo65950Bw();
            this.azs = new C14299k(this.azt.mo65672Bd(), this);
        } else {
            this.azs.mo65951b(this.azt.mo65672Bd(), this);
        }
        m65690b((byte) 0);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14318s.a
    public final int getSpeed() {
        return this.azy.getSpeed();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x
    /* JADX INFO: renamed from: Bh */
    public final long mo65698Bh() {
        return this.azz;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x
    public final long getTotalBytes() {
        return this.azA;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x
    /* JADX INFO: renamed from: AJ */
    public final Throwable mo65693AJ() {
        return this.azw;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x
    /* JADX INFO: renamed from: AL */
    public final int mo65694AL() {
        return this.azB;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x
    /* JADX INFO: renamed from: AN */
    public final boolean mo65695AN() {
        return this.azC;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x
    public final void free() {
        if (C14292d.aDr) {
            C14292d.m65880c(this, "free the task %d, when the status is %d", Integer.valueOf(getId()), Byte.valueOf(this.azu));
        }
        m65690b((byte) 0);
    }

    private void prepare() throws IOException {
        File file;
        InterfaceC14253a interfaceC14253aMo65591AP = this.azt.mo65672Bd().mo65591AP();
        if (interfaceC14253aMo65591AP.getPath() == null) {
            interfaceC14253aMo65591AP.mo65582bT(C14294f.m65907ck(interfaceC14253aMo65591AP.getUrl()));
            if (C14292d.aDr) {
                C14292d.m65880c(this, "save Path is null to %s", interfaceC14253aMo65591AP.getPath());
            }
        }
        if (interfaceC14253aMo65591AP.mo65563AB()) {
            file = new File(interfaceC14253aMo65591AP.getPath());
        } else {
            String strM65911co = C14294f.m65911co(interfaceC14253aMo65591AP.getPath());
            if (strM65911co == null) {
                throw new InvalidParameterException(C14294f.m65906c("the provided mPath[%s] is invalid, can't find its directory", interfaceC14253aMo65591AP.getPath()));
            }
            file = new File(strM65911co);
        }
        if (!file.exists() && !file.mkdirs() && !file.exists()) {
            throw new IOException(C14294f.m65906c("Create parent directory failed, please make sure you have permission to create file or directory on the path: %s", file.getAbsolutePath()));
        }
    }

    private int getId() {
        return this.azt.mo65672Bd().mo65591AP().getId();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14332x.b
    public final void start() {
        if (this.azu != 10) {
            C14292d.m65881d(this, "High concurrent cause, this task %d will not start, because the of status isn't toLaunchPool: %d", Integer.valueOf(getId()), Byte.valueOf(this.azu));
            return;
        }
        InterfaceC14253a.a aVarMo65672Bd = this.azt.mo65672Bd();
        InterfaceC14253a interfaceC14253aMo65591AP = aVarMo65672Bd.mo65591AP();
        InterfaceC14330v interfaceC14330vM66023BK = C14317r.m66014BG().m66023BK();
        try {
            if (interfaceC14330vM66023BK.mo66071f(aVarMo65672Bd)) {
                return;
            }
            synchronized (this.azo) {
                try {
                    if (this.azu != 10) {
                        C14292d.m65881d(this, "High concurrent cause, this task %d will not start, the status can't assign to toFileDownloadService, because the status isn't toLaunchPool: %d", Integer.valueOf(getId()), Byte.valueOf(this.azu));
                        return;
                    }
                    m65690b((byte) 11);
                    C14296h.m65921Bn().m65924b(aVarMo65672Bd);
                    if (C14291c.m65870a(interfaceC14253aMo65591AP.getId(), interfaceC14253aMo65591AP.getTargetFilePath(), interfaceC14253aMo65591AP.mo65570AI(), true)) {
                        return;
                    }
                    boolean zMo65993a = C14313n.m65991By().mo65993a(interfaceC14253aMo65591AP.getUrl(), interfaceC14253aMo65591AP.getPath(), interfaceC14253aMo65591AP.mo65563AB(), interfaceC14253aMo65591AP.mo65580Az(), interfaceC14253aMo65591AP.mo65562AA(), interfaceC14253aMo65591AP.mo65572AK(), interfaceC14253aMo65591AP.mo65570AI(), this.azt.mo65671Bc(), interfaceC14253aMo65591AP.mo65576AO());
                    if (this.azu == -2) {
                        C14292d.m65881d(this, "High concurrent cause, this task %d will be paused,because of the status is paused, so the pause action must be applied", Integer.valueOf(getId()));
                        if (zMo65993a) {
                            C14313n.m65991By().mo65995cv(getId());
                            return;
                        }
                        return;
                    }
                    if (!zMo65993a) {
                        if (interfaceC14330vM66023BK.mo66071f(aVarMo65672Bd)) {
                            return;
                        }
                        MessageSnapshot messageSnapshotMo65703n = mo65703n(new RuntimeException("Occur Unknown Error, when request to start maybe some problem in binder, maybe the process was killed in unexpected."));
                        if (C14296h.m65921Bn().m65922a(aVarMo65672Bd)) {
                            interfaceC14330vM66023BK.mo66070e(aVarMo65672Bd);
                            C14296h.m65921Bn().m65924b(aVarMo65672Bd);
                        }
                        C14296h.m65921Bn().m65923a(aVarMo65672Bd, messageSnapshotMo65703n);
                        return;
                    }
                    interfaceC14330vM66023BK.mo66070e(aVarMo65672Bd);
                } finally {
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            C14296h.m65921Bn().m65923a(aVarMo65672Bd, mo65703n(th));
        }
    }
}
