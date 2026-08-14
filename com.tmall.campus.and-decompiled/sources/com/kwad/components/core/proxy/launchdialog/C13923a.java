package com.kwad.components.core.proxy.launchdialog;

import androidx.lifecycle.Lifecycle;
import com.kwad.components.core.proxy.InterfaceC13908a;
import com.kwad.components.core.proxy.InterfaceC13921k;
import com.kwad.components.core.proxy.InterfaceC13931n;
import com.kwad.components.core.proxy.launchdialog.InterfaceC13929g;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.launchdialog.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13923a implements InterfaceC13921k {
    private List<InterfaceC13921k> aiT = new CopyOnWriteArrayList();
    private Map<InterfaceC13908a, List<C13925c>> aiU = new HashMap();
    private InterfaceC13908a aiV;

    /* JADX INFO: renamed from: vD */
    public final InterfaceC13908a m64548vD() {
        return this.aiV;
    }

    /* JADX INFO: renamed from: a */
    private void m64543a(InterfaceC13921k interfaceC13921k) {
        this.aiT.add(interfaceC13921k);
    }

    /* JADX INFO: renamed from: b */
    private void m64544b(InterfaceC13921k interfaceC13921k) {
        if (interfaceC13921k != null) {
            this.aiT.remove(interfaceC13921k);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C13925c m64545a(DetectEventType detectEventType) {
        List<C13925c> list;
        InterfaceC13908a interfaceC13908a = this.aiV;
        if (interfaceC13908a == null || (list = this.aiU.get(interfaceC13908a)) == null) {
            return null;
        }
        for (C13925c c13925c : list) {
            if (c13925c.m64564b(detectEventType)) {
                return c13925c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m64546h(InterfaceC13908a interfaceC13908a) {
        DetectEventType detectEventType = DetectEventType.USER_CANCEL;
        Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
        InterfaceC13929g.b bVar = new InterfaceC13929g.b(event);
        Lifecycle.Event event2 = Lifecycle.Event.ON_PAUSE;
        C13925c c13925c = new C13925c(detectEventType, interfaceC13908a, bVar, new InterfaceC13929g.b(event2), new InterfaceC13929g.a(500L), new InterfaceC13929g.b(event));
        m64543a(c13925c);
        C13925c c13925c2 = new C13925c(DetectEventType.USER_CONFIRM, interfaceC13908a, new InterfaceC13929g.b(event), new InterfaceC13929g.b(event2), new InterfaceC13929g.a(1000L), new InterfaceC13929g.b(Lifecycle.Event.ON_STOP));
        m64543a(c13925c2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c13925c);
        arrayList.add(c13925c2);
        this.aiU.put(interfaceC13908a, arrayList);
    }

    /* JADX INFO: renamed from: i */
    public final void m64547i(InterfaceC13908a interfaceC13908a) {
        List<C13925c> list;
        if (interfaceC13908a != null && (list = this.aiU.get(interfaceC13908a)) != null) {
            Iterator<C13925c> it = list.iterator();
            while (it.hasNext()) {
                m64544b(it.next());
            }
            list.clear();
        }
        this.aiU.remove(interfaceC13908a);
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13921k
    /* JADX INFO: renamed from: a */
    public final void mo64526a(final InterfaceC13908a interfaceC13908a) {
        m64542a(interfaceC13908a, new InterfaceC15341a<InterfaceC13921k>() { // from class: com.kwad.components.core.proxy.launchdialog.a.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC13921k interfaceC13921k) {
                interfaceC13921k.mo64526a(interfaceC13908a);
            }
        });
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13921k
    /* JADX INFO: renamed from: b */
    public final void mo64527b(final InterfaceC13908a interfaceC13908a) {
        m64542a(interfaceC13908a, new InterfaceC15341a<InterfaceC13921k>() { // from class: com.kwad.components.core.proxy.launchdialog.a.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC13921k interfaceC13921k) {
                interfaceC13921k.mo64527b(interfaceC13908a);
            }
        });
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13921k
    /* JADX INFO: renamed from: c */
    public final void mo64528c(final InterfaceC13908a interfaceC13908a) {
        this.aiV = interfaceC13908a;
        m64542a(interfaceC13908a, new InterfaceC15341a<InterfaceC13921k>() { // from class: com.kwad.components.core.proxy.launchdialog.a.3
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC13921k interfaceC13921k) {
                interfaceC13921k.mo64528c(interfaceC13908a);
            }
        });
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13921k
    /* JADX INFO: renamed from: d */
    public final void mo64529d(final InterfaceC13908a interfaceC13908a) {
        m64542a(interfaceC13908a, new InterfaceC15341a<InterfaceC13921k>() { // from class: com.kwad.components.core.proxy.launchdialog.a.4
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC13921k interfaceC13921k) {
                interfaceC13921k.mo64529d(interfaceC13908a);
            }
        });
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13921k
    /* JADX INFO: renamed from: e */
    public final void mo64530e(final InterfaceC13908a interfaceC13908a) {
        m64542a(interfaceC13908a, new InterfaceC15341a<InterfaceC13921k>() { // from class: com.kwad.components.core.proxy.launchdialog.a.5
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC13921k interfaceC13921k) {
                interfaceC13921k.mo64530e(interfaceC13908a);
            }
        });
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13921k
    /* JADX INFO: renamed from: f */
    public final void mo64531f(final InterfaceC13908a interfaceC13908a) {
        m64542a(interfaceC13908a, new InterfaceC15341a<InterfaceC13921k>() { // from class: com.kwad.components.core.proxy.launchdialog.a.6
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC13921k interfaceC13921k) {
                interfaceC13921k.mo64531f(interfaceC13908a);
            }
        });
        m64547i(interfaceC13908a);
    }

    /* JADX INFO: renamed from: a */
    private void m64542a(InterfaceC13908a interfaceC13908a, InterfaceC15341a<InterfaceC13921k> interfaceC15341a) {
        for (InterfaceC13921k interfaceC13921k : this.aiT) {
            if (interfaceC13921k instanceof InterfaceC13931n) {
                InterfaceC13931n interfaceC13931n = (InterfaceC13931n) interfaceC13921k;
                if (interfaceC13931n.mo64565g(interfaceC13908a)) {
                    interfaceC15341a.accept(interfaceC13931n);
                }
            } else {
                interfaceC15341a.accept(interfaceC13921k);
            }
        }
    }
}
