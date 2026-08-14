package com.kwad.framework.filedownloader.message;

import com.kwad.framework.filedownloader.message.C14309e;
import com.kwad.framework.filedownloader.p1068f.C14290b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C14311g {
    private final List<a> aCB = new ArrayList();
    private final C14309e.b aCz;

    public C14311g(int i, C14309e.b bVar) {
        this.aCz = bVar;
        for (int i2 = 0; i2 < 5; i2++) {
            this.aCB.add(new a(i2));
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m65987u(MessageSnapshot messageSnapshot) {
        a aVar = null;
        try {
            synchronized (this.aCB) {
                try {
                    int id = messageSnapshot.getId();
                    Iterator<a> it = this.aCB.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        a next = it.next();
                        if (next.aCC.contains(Integer.valueOf(id))) {
                            aVar = next;
                            break;
                        }
                    }
                    if (aVar == null) {
                        Iterator<a> it2 = this.aCB.iterator();
                        int size = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            a next2 = it2.next();
                            if (next2.aCC.size() <= 0) {
                                aVar = next2;
                                break;
                            } else if (size == 0 || next2.aCC.size() < size) {
                                size = next2.aCC.size();
                                aVar = next2;
                            }
                        }
                    }
                    if (aVar != null) {
                        aVar.m65989cT(id);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            if (aVar != null) {
                aVar.m65990u(messageSnapshot);
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.g$a */
    public class a {
        private final List<Integer> aCC = new ArrayList();
        private final Executor aCD;

        public a(int i) {
            this.aCD = C14290b.m65866w(1, "Flow-" + i);
        }

        /* JADX INFO: renamed from: cT */
        public final void m65989cT(int i) {
            this.aCC.add(Integer.valueOf(i));
        }

        /* JADX INFO: renamed from: u */
        public final void m65990u(final MessageSnapshot messageSnapshot) {
            this.aCD.execute(new Runnable() { // from class: com.kwad.framework.filedownloader.message.g.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    C14311g.this.aCz.mo65615r(messageSnapshot);
                    try {
                        a.this.aCC.remove(Integer.valueOf(messageSnapshot.getId()));
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }
}
