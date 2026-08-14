package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.InterfaceC14253a;
import com.kwad.framework.filedownloader.message.C14309e;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.aa */
/* JADX INFO: loaded from: classes5.dex */
public final class C14258aa implements C14309e.b {
    /* JADX INFO: renamed from: a */
    private static boolean m65614a(List<InterfaceC14253a.a> list, MessageSnapshot messageSnapshot) {
        if (list.size() > 1 && messageSnapshot.mo65974AH() == -3) {
            Iterator<InterfaceC14253a.a> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().mo65592AQ().mo65701c(messageSnapshot)) {
                    return true;
                }
            }
        }
        Iterator<InterfaceC14253a.a> it2 = list.iterator();
        while (it2.hasNext()) {
            if (it2.next().mo65592AQ().mo65700b(messageSnapshot)) {
                return true;
            }
        }
        if (-4 == messageSnapshot.mo65974AH()) {
            Iterator<InterfaceC14253a.a> it3 = list.iterator();
            while (it3.hasNext()) {
                if (it3.next().mo65592AQ().mo65702d(messageSnapshot)) {
                    return true;
                }
            }
        }
        if (list.size() == 1) {
            return list.get(0).mo65592AQ().mo65699a(messageSnapshot);
        }
        return false;
    }

    @Override // com.kwad.framework.filedownloader.message.C14309e.b
    /* JADX INFO: renamed from: r */
    public final void mo65615r(MessageSnapshot messageSnapshot) {
        synchronized (Integer.toString(messageSnapshot.getId()).intern()) {
            try {
                List<InterfaceC14253a.a> listM65927cs = C14296h.m65921Bn().m65927cs(messageSnapshot.getId());
                if (listM65927cs.size() > 0) {
                    InterfaceC14253a interfaceC14253aMo65591AP = listM65927cs.get(0).mo65591AP();
                    if (C14292d.aDr) {
                        C14292d.m65880c(this, "~~~callback %s old[%s] new[%s] %d", Integer.valueOf(messageSnapshot.getId()), Byte.valueOf(interfaceC14253aMo65591AP.mo65569AH()), Byte.valueOf(messageSnapshot.mo65974AH()), Integer.valueOf(listM65927cs.size()));
                    }
                    if (!m65614a(listM65927cs, messageSnapshot)) {
                        StringBuilder sb = new StringBuilder("The event isn't consumed, id:" + messageSnapshot.getId() + " status:" + ((int) messageSnapshot.mo65974AH()) + " task-count:" + listM65927cs.size());
                        for (InterfaceC14253a.a aVar : listM65927cs) {
                            sb.append(" | ");
                            sb.append((int) aVar.mo65591AP().mo65569AH());
                        }
                        C14292d.m65879b(this, sb.toString(), new Object[0]);
                    }
                } else {
                    C14292d.m65879b(this, "Receive the event %d, but there isn't any running task in the upper layer", Byte.valueOf(messageSnapshot.mo65974AH()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
