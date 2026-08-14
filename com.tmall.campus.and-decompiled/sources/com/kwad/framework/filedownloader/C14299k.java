package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.InterfaceC14253a;
import com.kwad.framework.filedownloader.InterfaceC14332x;
import com.kwad.framework.filedownloader.message.InterfaceC14305a;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import com.kwad.framework.filedownloader.p1066d.C14273d;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.k */
/* JADX INFO: loaded from: classes5.dex */
final class C14299k implements InterfaceC14328t {
    private InterfaceC14253a.a azT;
    private InterfaceC14253a.c azU;
    private Queue<MessageSnapshot> azV;
    private boolean azW = false;

    public C14299k(InterfaceC14253a.a aVar, InterfaceC14253a.c cVar) {
        m65942a(aVar, cVar);
    }

    /* JADX INFO: renamed from: a */
    private void m65942a(InterfaceC14253a.a aVar, InterfaceC14253a.c cVar) {
        this.azT = aVar;
        this.azU = cVar;
        this.azV = new LinkedBlockingQueue();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: Bs */
    public final boolean mo65946Bs() {
        if (C14292d.aDr) {
            C14292d.m65880c(this, "notify begin %s", this.azT);
        }
        if (this.azT == null) {
            C14292d.m65881d(this, "can't begin the task, the holder fo the messenger is nil, %d", Integer.valueOf(this.azV.size()));
            return false;
        }
        this.azU.onBegin();
        return true;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: f */
    public final void mo65952f(MessageSnapshot messageSnapshot) {
        if (C14292d.aDr) {
            C14292d.m65880c(this, "notify pending %s", this.azT);
        }
        m65945p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: g */
    public final void mo65953g(MessageSnapshot messageSnapshot) {
        if (C14292d.aDr) {
            C14292d.m65880c(this, "notify started %s", this.azT);
        }
        m65945p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: h */
    public final void mo65954h(MessageSnapshot messageSnapshot) {
        if (C14292d.aDr) {
            C14292d.m65880c(this, "notify connected %s", this.azT);
        }
        m65945p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: i */
    public final void mo65955i(MessageSnapshot messageSnapshot) {
        InterfaceC14253a interfaceC14253aMo65591AP = this.azT.mo65591AP();
        if (C14292d.aDr) {
            C14292d.m65880c(this, "notify progress %s %d %d", interfaceC14253aMo65591AP, Long.valueOf(interfaceC14253aMo65591AP.mo65566AE()), Long.valueOf(interfaceC14253aMo65591AP.mo65568AG()));
        }
        if (interfaceC14253aMo65591AP.mo65580Az() <= 0) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "notify progress but client not request notify %s", this.azT);
                return;
            }
            return;
        }
        m65945p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: j */
    public final void mo65956j(MessageSnapshot messageSnapshot) {
        if (C14292d.aDr) {
            C14292d.m65880c(this, "notify block completed %s %s", this.azT, Thread.currentThread().getName());
        }
        m65945p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: k */
    public final void mo65957k(MessageSnapshot messageSnapshot) {
        if (C14292d.aDr) {
            InterfaceC14253a interfaceC14253aMo65591AP = this.azT.mo65591AP();
            C14292d.m65880c(this, "notify retry %s %d %d %s", this.azT, Integer.valueOf(interfaceC14253aMo65591AP.mo65572AK()), Integer.valueOf(interfaceC14253aMo65591AP.mo65573AL()), interfaceC14253aMo65591AP.mo65571AJ());
        }
        m65945p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: l */
    public final void mo65958l(MessageSnapshot messageSnapshot) {
        if (C14292d.aDr) {
            C14292d.m65880c(this, "notify warn %s", this.azT);
        }
        this.azU.mo65601AY();
        m65945p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: m */
    public final void mo65959m(MessageSnapshot messageSnapshot) {
        if (C14292d.aDr) {
            InterfaceC14253a.a aVar = this.azT;
            C14292d.m65880c(this, "notify error %s %s", aVar, aVar.mo65591AP().mo65571AJ());
        }
        this.azU.mo65601AY();
        m65945p(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: n */
    public final void mo65960n(MessageSnapshot messageSnapshot) {
        if (C14292d.aDr) {
            C14292d.m65880c(this, "notify paused %s", this.azT);
        }
        this.azU.mo65601AY();
        m65945p(messageSnapshot);
    }

    /* JADX INFO: renamed from: o */
    private void m65944o(MessageSnapshot messageSnapshot) {
        if (C14292d.aDr) {
            C14292d.m65880c(this, "notify completed %s", this.azT);
        }
        this.azU.mo65601AY();
        m65945p(messageSnapshot);
    }

    /* JADX INFO: renamed from: p */
    private void m65945p(MessageSnapshot messageSnapshot) {
        InterfaceC14253a.a aVar = this.azT;
        if (aVar == null) {
            if (C14292d.aDr) {
                C14292d.m65880c(this, "occur this case, it would be the host task of this messenger has been over(paused/warn/completed/error) on the other thread before receiving the snapshot(id[%d], status[%d])", Integer.valueOf(messageSnapshot.getId()), Byte.valueOf(messageSnapshot.mo65974AH()));
            }
        } else {
            if (this.azW || aVar.mo65591AP().mo65564AC() == null) {
                if ((C14300l.isValid() || this.azT.mo65598AW()) && messageSnapshot.mo65974AH() == 4) {
                    this.azU.mo65601AY();
                }
                m65943cu(messageSnapshot.mo65974AH());
                return;
            }
            this.azV.offer(messageSnapshot);
            C14298j.m65933Bp().m65939a(this);
        }
    }

    /* JADX INFO: renamed from: cu */
    private void m65943cu(int i) {
        if (C14273d.m65736cX(i)) {
            if (!this.azV.isEmpty()) {
                MessageSnapshot messageSnapshotPeek = this.azV.peek();
                C14292d.m65881d(this, "the messenger[%s](with id[%d]) has already accomplished all his job, but there still are some messages in parcel queue[%d] queue-top-status[%d]", this, Integer.valueOf(messageSnapshotPeek.getId()), Integer.valueOf(this.azV.size()), Byte.valueOf(messageSnapshotPeek.mo65974AH()));
            }
            this.azT = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: Bt */
    public final void mo65947Bt() {
        if (this.azW) {
            return;
        }
        MessageSnapshot messageSnapshotPoll = this.azV.poll();
        byte bMo65974AH = messageSnapshotPoll.mo65974AH();
        InterfaceC14253a.a aVar = this.azT;
        if (aVar == null) {
            return;
        }
        InterfaceC14253a interfaceC14253aMo65591AP = aVar.mo65591AP();
        AbstractC14297i abstractC14297iMo65564AC = interfaceC14253aMo65591AP.mo65564AC();
        InterfaceC14332x.a aVarMo65592AQ = aVar.mo65592AQ();
        m65943cu(bMo65974AH);
        if (abstractC14297iMo65564AC == null) {
            return;
        }
        if (bMo65974AH == 4) {
            try {
                abstractC14297iMo65564AC.mo65932d(interfaceC14253aMo65591AP);
                m65944o(((InterfaceC14305a) messageSnapshotPoll).mo65975CJ());
                return;
            } catch (Throwable th) {
                mo65959m(aVarMo65592AQ.mo65703n(th));
                return;
            }
        }
        AbstractC14295g abstractC14295g = abstractC14297iMo65564AC instanceof AbstractC14295g ? (AbstractC14295g) abstractC14297iMo65564AC : null;
        if (bMo65974AH == -4) {
            abstractC14297iMo65564AC.mo64036c(interfaceC14253aMo65591AP);
            return;
        }
        if (bMo65974AH == -3) {
            abstractC14297iMo65564AC.mo64034b(interfaceC14253aMo65591AP);
            return;
        }
        if (bMo65974AH == -2) {
            if (abstractC14295g != null) {
                messageSnapshotPoll.mo65969CO();
                messageSnapshotPoll.mo65967CM();
                return;
            } else {
                abstractC14297iMo65564AC.mo64037c(interfaceC14253aMo65591AP, messageSnapshotPoll.mo65965CK(), messageSnapshotPoll.mo65966CL());
                return;
            }
        }
        if (bMo65974AH == -1) {
            abstractC14297iMo65564AC.mo64033a(interfaceC14253aMo65591AP, messageSnapshotPoll.mo65970CP());
            return;
        }
        if (bMo65974AH == 1) {
            if (abstractC14295g != null) {
                messageSnapshotPoll.mo65969CO();
                messageSnapshotPoll.mo65967CM();
                return;
            } else {
                abstractC14297iMo65564AC.mo64032a(interfaceC14253aMo65591AP, messageSnapshotPoll.mo65965CK(), messageSnapshotPoll.mo65966CL());
                return;
            }
        }
        if (bMo65974AH == 2) {
            if (abstractC14295g != null) {
                messageSnapshotPoll.getEtag();
                messageSnapshotPoll.mo65964CC();
                messageSnapshotPoll.mo65967CM();
                return;
            }
            abstractC14297iMo65564AC.mo65931a(interfaceC14253aMo65591AP, messageSnapshotPoll.getEtag(), messageSnapshotPoll.mo65964CC(), interfaceC14253aMo65591AP.getSmallFileSoFarBytes(), messageSnapshotPoll.mo65966CL());
            return;
        }
        if (bMo65974AH == 3) {
            if (abstractC14295g != null) {
                messageSnapshotPoll.mo65969CO();
                return;
            } else {
                abstractC14297iMo65564AC.mo64035b(interfaceC14253aMo65591AP, messageSnapshotPoll.mo65965CK(), interfaceC14253aMo65591AP.getSmallFileTotalBytes());
                return;
            }
        }
        if (bMo65974AH != 5) {
            if (bMo65974AH != 6) {
                return;
            }
            abstractC14297iMo65564AC.mo64031a(interfaceC14253aMo65591AP);
        } else if (abstractC14295g != null) {
            messageSnapshotPoll.mo65970CP();
            messageSnapshotPoll.mo65962AL();
            messageSnapshotPoll.mo65969CO();
        } else {
            messageSnapshotPoll.mo65970CP();
            messageSnapshotPoll.mo65962AL();
            messageSnapshotPoll.mo65965CK();
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: Bu */
    public final boolean mo65948Bu() {
        return this.azT.mo65591AP().mo65574AM();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: b */
    public final void mo65951b(InterfaceC14253a.a aVar, InterfaceC14253a.c cVar) {
        if (this.azT != null) {
            throw new IllegalStateException(C14294f.m65906c("the messenger is working, can't re-appointment for %s", aVar));
        }
        m65942a(aVar, cVar);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: Bv */
    public final boolean mo65949Bv() {
        return this.azV.peek().mo65974AH() == 4;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14328t
    /* JADX INFO: renamed from: Bw */
    public final void mo65950Bw() {
        this.azW = true;
    }

    public final String toString() {
        Object[] objArr = new Object[2];
        InterfaceC14253a.a aVar = this.azT;
        objArr[0] = Integer.valueOf(aVar == null ? -1 : aVar.mo65591AP().getId());
        objArr[1] = super.toString();
        return C14294f.m65906c("%d:%s", objArr);
    }
}
