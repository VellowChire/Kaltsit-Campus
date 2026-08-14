package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.InterfaceC14253a;
import com.kwad.framework.filedownloader.message.C14310f;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C14296h {
    private final ArrayList<InterfaceC14253a.a> azI;

    public /* synthetic */ C14296h(byte b) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.h$a */
    public static final class a {
        private static final C14296h azJ = new C14296h(0);
    }

    /* JADX INFO: renamed from: Bn */
    public static C14296h m65921Bn() {
        return a.azJ;
    }

    private C14296h() {
        this.azI = new ArrayList<>();
    }

    public final int size() {
        return this.azI.size();
    }

    /* JADX INFO: renamed from: cr */
    public final int m65926cr(int i) {
        int i2;
        synchronized (this.azI) {
            try {
                Iterator<InterfaceC14253a.a> it = this.azI.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (it.next().mo65599cq(i)) {
                        i2++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: cs */
    public final List<InterfaceC14253a.a> m65927cs(int i) {
        byte bMo65569AH;
        ArrayList arrayList = new ArrayList();
        synchronized (this.azI) {
            try {
                for (InterfaceC14253a.a aVar : this.azI) {
                    if (aVar.mo65599cq(i) && !aVar.isOver() && (bMo65569AH = aVar.mo65591AP().mo65569AH()) != 0 && bMo65569AH != 10) {
                        arrayList.add(aVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ct */
    public final List<InterfaceC14253a.a> m65928ct(int i) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.azI) {
            try {
                for (InterfaceC14253a.a aVar : this.azI) {
                    if (aVar.mo65599cq(i) && !aVar.isOver()) {
                        arrayList.add(aVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m65922a(InterfaceC14253a.a aVar) {
        return this.azI.isEmpty() || !this.azI.contains(aVar);
    }

    /* JADX INFO: renamed from: v */
    public final void m65929v(List<InterfaceC14253a.a> list) {
        synchronized (this.azI) {
            try {
                for (InterfaceC14253a.a aVar : this.azI) {
                    if (!list.contains(aVar)) {
                        list.add(aVar);
                    }
                }
                this.azI.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m65923a(InterfaceC14253a.a aVar, MessageSnapshot messageSnapshot) {
        boolean zRemove;
        byte bMo65974AH = messageSnapshot.mo65974AH();
        synchronized (this.azI) {
            zRemove = this.azI.remove(aVar);
        }
        if (C14292d.aDr && this.azI.size() == 0) {
            C14292d.m65882e(this, "remove %s left %d %d", aVar, Byte.valueOf(bMo65974AH), Integer.valueOf(this.azI.size()));
        }
        if (zRemove) {
            InterfaceC14328t interfaceC14328tMo65696Bf = aVar.mo65592AQ().mo65696Bf();
            if (bMo65974AH == -4) {
                interfaceC14328tMo65696Bf.mo65958l(messageSnapshot);
            } else if (bMo65974AH == -3) {
                interfaceC14328tMo65696Bf.mo65956j(C14310f.m65985t(messageSnapshot));
            } else if (bMo65974AH == -2) {
                interfaceC14328tMo65696Bf.mo65960n(messageSnapshot);
            } else if (bMo65974AH == -1) {
                interfaceC14328tMo65696Bf.mo65959m(messageSnapshot);
            }
        } else {
            C14292d.m65877a(this, "remove error, not exist: %s %d", aVar, Byte.valueOf(bMo65974AH));
        }
        return zRemove;
    }

    /* JADX INFO: renamed from: b */
    public final void m65924b(InterfaceC14253a.a aVar) {
        if (!aVar.mo65591AP().mo65579Ay()) {
            aVar.mo65594AS();
        }
        if (aVar.mo65592AQ().mo65696Bf().mo65946Bs()) {
            m65925c(aVar);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m65925c(InterfaceC14253a.a aVar) {
        if (aVar.mo65595AT()) {
            return;
        }
        synchronized (this.azI) {
            try {
                if (this.azI.contains(aVar)) {
                    C14292d.m65881d(this, "already has %s", aVar);
                } else {
                    aVar.mo65596AU();
                    this.azI.add(aVar);
                    if (C14292d.aDr) {
                        C14292d.m65882e(this, "add list in all %s %d %d", aVar, Byte.valueOf(aVar.mo65591AP().mo65569AH()), Integer.valueOf(this.azI.size()));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
