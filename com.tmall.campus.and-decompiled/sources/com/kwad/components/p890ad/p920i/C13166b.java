package com.kwad.components.p890ad.p920i;

import android.app.Activity;
import com.kwad.components.core.internal.api.InterfaceC13756a;
import com.kwad.components.core.internal.api.InterfaceC13757b;
import com.kwad.components.core.proxy.AbstractC13916f;
import com.kwad.components.core.proxy.AbstractC13930m;
import com.kwad.components.core.proxy.C13922l;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.kwad.components.ad.i.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13166b implements InterfaceC13757b {

    /* JADX INFO: renamed from: rs */
    private static volatile C13166b f55807rs;

    /* JADX INFO: renamed from: rt */
    private Set<Integer> f55810rt = new HashSet();

    /* JADX INFO: renamed from: ru */
    private List<RunnableC13167c> f55811ru = new ArrayList();

    /* JADX INFO: renamed from: rv */
    private Map<InterfaceC13756a, Object> f55812rv = new WeakHashMap();

    /* JADX INFO: renamed from: rw */
    private Map<AbstractC13916f, Object> f55813rw = new WeakHashMap();

    /* JADX INFO: renamed from: rx */
    private AbstractC13930m f55814rx = new AbstractC13930m() { // from class: com.kwad.components.ad.i.b.1
        @Override // com.kwad.components.core.proxy.AbstractC13930m, com.kwad.sdk.core.p1106c.InterfaceC14963c
        /* JADX INFO: renamed from: a */
        public final void mo60123d(AbstractC13916f abstractC13916f) {
            super.mo60123d(abstractC13916f);
            C13166b.this.f55813rw.put(abstractC13916f, C13166b.f55806rr);
        }

        @Override // com.kwad.components.core.proxy.AbstractC13930m, com.kwad.sdk.core.p1106c.InterfaceC14963c
        /* JADX INFO: renamed from: b */
        public final void mo60122c(AbstractC13916f abstractC13916f) {
            super.mo60122c(abstractC13916f);
            C13166b.this.f55813rw.remove(abstractC13916f);
            if (C13166b.this.f55813rw.isEmpty()) {
                C13166b.this.m60112ge();
            }
        }
    };

    /* JADX INFO: renamed from: rr */
    private static final Object f55806rr = new Object();

    /* JADX INFO: renamed from: ry */
    private static final Map<Activity, Object> f55808ry = new WeakHashMap();

    /* JADX INFO: renamed from: rz */
    private static a f55809rz = null;

    /* JADX INFO: renamed from: com.kwad.components.ad.i.b$a */
    public interface a {
    }

    /* JADX INFO: renamed from: gd */
    public static C13166b m60111gd() {
        if (f55807rs == null) {
            synchronized (C13166b.class) {
                try {
                    if (f55807rs == null) {
                        f55807rs = new C13166b();
                    }
                } finally {
                }
            }
        }
        return f55807rs;
    }

    private C13166b() {
        C13922l.m64534vC().m64536a(this.f55814rx);
        this.f55810rt.add(2);
        this.f55810rt.add(3);
        this.f55810rt.add(13);
        this.f55810rt.add(6);
    }

    /* JADX INFO: renamed from: a */
    public final void m60115a(InterfaceC13756a interfaceC13756a) {
        if (interfaceC13756a != null) {
            interfaceC13756a.mo59036a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m60116b(InterfaceC13756a interfaceC13756a) {
        if (interfaceC13756a != null) {
            interfaceC13756a.mo59037b(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m60114a(RunnableC13167c runnableC13167c) {
        if (runnableC13167c != null) {
            this.f55811ru.remove(runnableC13167c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ge */
    public synchronized void m60112ge() {
        boolean zM60119gf = m60119gf();
        C14994c.m68247d("KsAdGlobalWatcher", "checkCurrentPage noSDKPage: " + zM60119gf);
        if (zM60119gf) {
            Iterator<RunnableC13167c> it = this.f55811ru.iterator();
            while (it.hasNext()) {
                it.next().m60130gj();
            }
        }
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13757b
    /* JADX INFO: renamed from: c */
    public final void mo60117c(InterfaceC13756a interfaceC13756a) {
        m60108e(interfaceC13756a);
        if (f55809rz != null) {
            if (!this.f55813rw.isEmpty()) {
                Iterator<AbstractC13916f> it = this.f55813rw.keySet().iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } else {
                Map<Activity, Object> map = f55808ry;
                if (map.isEmpty()) {
                    return;
                }
                Iterator<Activity> it2 = map.keySet().iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
        }
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13757b
    /* JADX INFO: renamed from: d */
    public final void mo60118d(InterfaceC13756a interfaceC13756a) {
        m60109f(interfaceC13756a);
        m60116b(interfaceC13756a);
    }

    /* JADX INFO: renamed from: e */
    private void m60108e(InterfaceC13756a interfaceC13756a) {
        this.f55812rv.put(interfaceC13756a, f55806rr);
        if (m60110g(interfaceC13756a)) {
            RunnableC13167c runnableC13167c = new RunnableC13167c(interfaceC13756a);
            runnableC13167c.m60129gh();
            this.f55811ru.add(runnableC13167c);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m60109f(InterfaceC13756a interfaceC13756a) {
        this.f55812rv.remove(interfaceC13756a);
        Iterator<RunnableC13167c> it = this.f55811ru.iterator();
        while (it.hasNext()) {
            it.next().m60128d(interfaceC13756a);
        }
        if (m60105N(interfaceC13756a.getAdTemplate())) {
            m60112ge();
        }
    }

    /* JADX INFO: renamed from: gf */
    public final synchronized boolean m60119gf() {
        Iterator<InterfaceC13756a> it = this.f55812rv.keySet().iterator();
        while (it.hasNext()) {
            if (m60105N(it.next().getAdTemplate())) {
                return false;
            }
        }
        return this.f55813rw.isEmpty();
    }

    /* JADX INFO: renamed from: N */
    private boolean m60105N(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return false;
        }
        return this.f55810rt.contains(Integer.valueOf(adTemplate.adStyle));
    }

    /* JADX INFO: renamed from: g */
    private static boolean m60110g(InterfaceC13756a interfaceC13756a) {
        if (interfaceC13756a.supportPushAd()) {
            return C15132a.m68968dh(C15136e.m69168eO(interfaceC13756a.getAdTemplate()));
        }
        return false;
    }
}
