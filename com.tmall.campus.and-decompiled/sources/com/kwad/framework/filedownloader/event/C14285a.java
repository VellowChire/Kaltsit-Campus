package com.kwad.framework.filedownloader.event;

import com.kwad.framework.filedownloader.p1068f.C14290b;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.event.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14285a {
    private final Executor aCj = C14290b.m65866w(10, "EventPool");
    private final HashMap<String, LinkedList<AbstractC14287c>> aCk = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public final boolean m65852a(String str, AbstractC14287c abstractC14287c) {
        boolean zAdd;
        if (C14292d.aDr) {
            C14292d.m65882e(this, "setListener %s", str);
        }
        if (abstractC14287c == null) {
            throw new IllegalArgumentException("listener must not be null!");
        }
        LinkedList<AbstractC14287c> linkedList = this.aCk.get(str);
        if (linkedList == null) {
            synchronized (str.intern()) {
                try {
                    linkedList = this.aCk.get(str);
                    if (linkedList == null) {
                        HashMap<String, LinkedList<AbstractC14287c>> map = this.aCk;
                        LinkedList<AbstractC14287c> linkedList2 = new LinkedList<>();
                        map.put(str, linkedList2);
                        linkedList = linkedList2;
                    }
                } finally {
                }
            }
        }
        synchronized (str.intern()) {
            zAdd = linkedList.add(abstractC14287c);
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m65853b(AbstractC14286b abstractC14286b) {
        if (C14292d.aDr) {
            C14292d.m65882e(this, "publish %s", abstractC14286b.getId());
        }
        if (abstractC14286b == null) {
            throw new IllegalArgumentException("event must not be null!");
        }
        String id = abstractC14286b.getId();
        LinkedList<AbstractC14287c> linkedList = this.aCk.get(id);
        if (linkedList == null) {
            synchronized (id.intern()) {
                try {
                    linkedList = this.aCk.get(id);
                    if (linkedList == null) {
                        if (C14292d.aDr) {
                            C14292d.m65880c(this, "No listener for this event %s", id);
                        }
                        return false;
                    }
                } finally {
                }
            }
        }
        m65851a(linkedList, abstractC14286b);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m65854c(final AbstractC14286b abstractC14286b) {
        if (C14292d.aDr) {
            C14292d.m65882e(this, "asyncPublishInNewThread %s", abstractC14286b.getId());
        }
        this.aCj.execute(new Runnable() { // from class: com.kwad.framework.filedownloader.event.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C14285a.this.m65853b(abstractC14286b);
                } catch (Exception unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private static void m65851a(LinkedList<AbstractC14287c> linkedList, AbstractC14286b abstractC14286b) {
        for (Object obj : linkedList.toArray()) {
            if (obj != null) {
                ((AbstractC14287c) obj).mo65847a(abstractC14286b);
            }
        }
        Runnable runnable = abstractC14286b.aCp;
        if (runnable != null) {
            runnable.run();
        }
    }
}
