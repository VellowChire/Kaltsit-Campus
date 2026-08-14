package com.kwad.components.core.proxy.launchdialog;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.proxy.InterfaceC13908a;
import com.kwad.components.core.proxy.InterfaceC13931n;
import com.kwad.components.core.proxy.launchdialog.InterfaceC13929g;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15599by;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.launchdialog.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13925c implements InterfaceC13931n {
    private static long aiY = 7000;
    private DetectEventType aiZ;

    @Nullable
    private WeakReference<InterfaceC13908a> aja;

    @NonNull
    private List<InterfaceC13929g> ajb = new ArrayList();
    private a ajc = new a(this, 0);
    private boolean started = false;

    public C13925c(DetectEventType detectEventType, InterfaceC13908a interfaceC13908a, InterfaceC13929g... interfaceC13929gArr) {
        this.aiZ = detectEventType;
        this.aja = new WeakReference<>(interfaceC13908a);
        this.ajb.addAll(Arrays.asList(interfaceC13929gArr));
    }

    /* JADX INFO: renamed from: a */
    public final void m64563a(InterfaceC13928f interfaceC13928f) {
        this.ajc.aje = interfaceC13928f;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m64564b(DetectEventType detectEventType) {
        return detectEventType != null && detectEventType.equals(this.aiZ);
    }

    public final void start() {
        this.started = true;
        C14994c.m68247d("LifecycleSequence", "start call: " + this.aiZ);
        C15599by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.core.proxy.launchdialog.c.1
            @Override // java.lang.Runnable
            public final void run() {
                C13925c.this.ajc.mo64571l(C13925c.this.m64562vF());
                C14994c.m68247d("LifecycleSequence", "DETECT_TIMEOUT call: " + C13925c.this.aiZ);
                C13925c.this.stop();
            }
        }, aiY);
        C13926d c13926dM64560vB = m64560vB();
        C14994c.m68247d("LifecycleSequence", "start call current: " + c13926dM64560vB + this.aiZ);
        m64557a(c13926dM64560vB);
    }

    public final void stop() {
        C14994c.m68247d("LifecycleSequence", "stop call: " + this.aiZ);
        this.ajc.stop();
        this.started = false;
    }

    /* JADX INFO: renamed from: vB */
    private C13926d m64560vB() {
        InterfaceC13908a interfaceC13908a;
        WeakReference<InterfaceC13908a> weakReference = this.aja;
        if (weakReference == null || weakReference.get() == null || (interfaceC13908a = this.aja.get()) == null) {
            return null;
        }
        return interfaceC13908a.mo64515vB();
    }

    /* JADX INFO: renamed from: a */
    private void m64557a(C13926d c13926d) {
        C14994c.m68247d("LifecycleSequence", "checkMatch event: " + c13926d);
        WeakReference<InterfaceC13908a> weakReference = this.aja;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        if (this.ajb.size() == 0) {
            this.ajc.mo64570k(m64562vF());
            return;
        }
        InterfaceC13929g interfaceC13929g = this.ajb.get(0);
        if (interfaceC13929g instanceof InterfaceC13929g.a) {
            if (this.ajb.size() < 2) {
                this.ajc.mo64572m(m64562vF());
                return;
            }
            InterfaceC13929g interfaceC13929g2 = this.ajb.get(1);
            if (!(interfaceC13929g2 instanceof InterfaceC13929g.b)) {
                this.ajc.mo64572m(m64562vF());
                return;
            }
            C13926d c13926dMo64514vA = this.aja.get().mo64514vA();
            InterfaceC13929g.b bVar = (InterfaceC13929g.b) interfaceC13929g2;
            long jM64574vI = c13926dMo64514vA.m64574vI();
            C14994c.m68247d("LifecycleSequence", "checkMatch last: " + c13926dMo64514vA);
            InterfaceC13929g.a aVar = (InterfaceC13929g.a) interfaceC13929g;
            if (aVar.m64585Q(jM64574vI) && bVar.m64586b(c13926d.m64573vH())) {
                this.ajb.remove(interfaceC13929g);
                this.ajb.remove(interfaceC13929g2);
                C14994c.m68247d("LifecycleSequence", "DurationMoreThanItem remove first: " + interfaceC13929g + this.aiZ);
                C14994c.m68247d("LifecycleSequence", "DurationMoreThanItem remove second: " + interfaceC13929g2 + this.aiZ);
                if (m64561vE()) {
                    return;
                }
                this.ajc.mo64569j(m64562vF());
                return;
            }
            C14994c.m68247d("LifecycleSequence", "DurationMoreThanItem not match two: " + aVar.m64585Q(jM64574vI) + ", " + bVar.m64586b(c13926d.m64573vH()));
            this.ajc.mo64572m(m64562vF());
            return;
        }
        if (interfaceC13929g instanceof InterfaceC13929g.b) {
            if (((InterfaceC13929g.b) interfaceC13929g).m64586b(c13926d.m64573vH())) {
                this.ajb.remove(interfaceC13929g);
                C14994c.m68247d("LifecycleSequence", "PageEventItem remove: " + interfaceC13929g);
                if (m64561vE()) {
                    return;
                }
                this.ajc.mo64569j(m64562vF());
                return;
            }
            this.ajc.mo64572m(m64562vF());
        }
    }

    /* JADX INFO: renamed from: vE */
    private boolean m64561vE() {
        if (this.ajb.size() != 0) {
            return false;
        }
        this.ajc.mo64570k(m64562vF());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vF */
    public InterfaceC13908a m64562vF() {
        WeakReference<InterfaceC13908a> weakReference = this.aja;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13921k
    /* JADX INFO: renamed from: a */
    public final void mo64526a(InterfaceC13908a interfaceC13908a) {
        if (this.started) {
            m64557a(m64560vB());
        }
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13921k
    /* JADX INFO: renamed from: b */
    public final void mo64527b(InterfaceC13908a interfaceC13908a) {
        if (this.started) {
            m64557a(m64560vB());
        }
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13921k
    /* JADX INFO: renamed from: c */
    public final void mo64528c(InterfaceC13908a interfaceC13908a) {
        C14994c.m68247d("LifecycleSequence", "LifecycleSequence onResume: " + interfaceC13908a.getPageName() + " , type:" + this.aiZ);
        if (this.started) {
            m64557a(m64560vB());
        }
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13921k
    /* JADX INFO: renamed from: d */
    public final void mo64529d(InterfaceC13908a interfaceC13908a) {
        C14994c.m68247d("LifecycleSequence", this.started + " LifecycleSequence onPause: " + interfaceC13908a.getPageName() + " , type:" + this.aiZ);
        if (this.started) {
            m64557a(m64560vB());
        }
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13921k
    /* JADX INFO: renamed from: e */
    public final void mo64530e(InterfaceC13908a interfaceC13908a) {
        C14994c.m68247d("LifecycleSequence", this.started + " LifecycleSequence onStop: " + interfaceC13908a.getPageName() + " , type:" + this.aiZ);
        if (this.started) {
            m64557a(m64560vB());
        }
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13921k
    /* JADX INFO: renamed from: f */
    public final void mo64531f(InterfaceC13908a interfaceC13908a) {
        if (this.started) {
            m64557a(m64560vB());
        }
    }

    @Override // com.kwad.components.core.proxy.InterfaceC13931n
    /* JADX INFO: renamed from: g */
    public final boolean mo64565g(InterfaceC13908a interfaceC13908a) {
        WeakReference<InterfaceC13908a> weakReference;
        if (interfaceC13908a == null || (weakReference = this.aja) == null || weakReference.get() == null) {
            return false;
        }
        return this.aja.get().equals(interfaceC13908a);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.proxy.launchdialog.c$a */
    public class a implements InterfaceC13928f {
        private InterfaceC13928f aje;
        private boolean ajf;

        private a() {
            this.ajf = false;
        }

        public /* synthetic */ a(C13925c c13925c, byte b) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void stop() {
            m64568vG();
            this.aje = null;
        }

        /* JADX INFO: renamed from: vG */
        private void m64568vG() {
            this.ajf = true;
        }

        @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13928f
        /* JADX INFO: renamed from: j */
        public final void mo64569j(InterfaceC13908a interfaceC13908a) {
            InterfaceC13928f interfaceC13928f = this.aje;
            if (interfaceC13928f == null) {
                return;
            }
            interfaceC13928f.mo64569j(interfaceC13908a);
        }

        @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13928f
        /* JADX INFO: renamed from: k */
        public final void mo64570k(InterfaceC13908a interfaceC13908a) {
            InterfaceC13928f interfaceC13928f;
            if (this.ajf || (interfaceC13928f = this.aje) == null) {
                return;
            }
            interfaceC13928f.mo64570k(interfaceC13908a);
            m64568vG();
        }

        @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13928f
        /* JADX INFO: renamed from: l */
        public final void mo64571l(InterfaceC13908a interfaceC13908a) {
            InterfaceC13928f interfaceC13928f;
            if (this.ajf || (interfaceC13928f = this.aje) == null) {
                return;
            }
            interfaceC13928f.mo64571l(interfaceC13908a);
            m64568vG();
        }

        @Override // com.kwad.components.core.proxy.launchdialog.InterfaceC13928f
        /* JADX INFO: renamed from: m */
        public final void mo64572m(InterfaceC13908a interfaceC13908a) {
            InterfaceC13928f interfaceC13928f;
            if (this.ajf || (interfaceC13928f = this.aje) == null) {
                return;
            }
            interfaceC13928f.mo64572m(interfaceC13908a);
            m64568vG();
        }
    }
}
