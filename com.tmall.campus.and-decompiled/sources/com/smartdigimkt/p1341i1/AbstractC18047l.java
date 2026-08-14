package com.smartdigimkt.p1341i1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1372n2.C18333o;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1396r1.InterfaceC18576a3;
import com.smartdigimkt.p1407t.C18923c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1419v.C19078x;
import com.smartdigimkt.p1425w.C19131e;
import com.smartdigimkt.p1425w.C19137k;
import com.smartdigimkt.p1429w3.C19175c;
import com.smartdigimkt.p1429w3.C19180h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.basead.p1406ui.OwnNativeATView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.i1.l */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18047l extends AbstractC18055t {

    /* JADX INFO: renamed from: A */
    public C18043h f66676A;

    /* JADX INFO: renamed from: B */
    public boolean f66677B;

    /* JADX INFO: renamed from: C */
    public C18491c f66678C;

    /* JADX INFO: renamed from: D */
    public final ViewOnClickListenerC18038c f66679D;

    /* JADX INFO: renamed from: E */
    public final ViewOnClickListenerC18039d f66680E;

    /* JADX INFO: renamed from: o */
    public volatile boolean f66681o;

    /* JADX INFO: renamed from: p */
    public volatile boolean f66682p;

    /* JADX INFO: renamed from: q */
    public OwnNativeATView f66683q;

    /* JADX INFO: renamed from: r */
    public WeakReference f66684r;

    /* JADX INFO: renamed from: s */
    public InterfaceC18576a3 f66685s;

    /* JADX INFO: renamed from: t */
    public final C18041f f66686t;

    /* JADX INFO: renamed from: u */
    public C19078x f66687u;

    /* JADX INFO: renamed from: v */
    public C18045j f66688v;

    /* JADX INFO: renamed from: w */
    public final C18333o f66689w;

    /* JADX INFO: renamed from: x */
    public C19175c f66690x;

    /* JADX INFO: renamed from: y */
    public C19175c f66691y;

    /* JADX INFO: renamed from: z */
    public final HashMap f66692z;

    public AbstractC18047l(Context context, AbstractC18079h abstractC18079h, C18016a c18016a, boolean z) {
        super(context, abstractC18079h, c18016a, z);
        this.f66681o = false;
        this.f66682p = false;
        this.f66692z = new HashMap();
        this.f66677B = false;
        this.f66679D = new ViewOnClickListenerC18038c(this);
        this.f66680E = new ViewOnClickListenerC18039d(this);
        this.f66689w = new C18333o();
        this.f66686t = new C18041f(this);
        this.f66678C = new C18491c(abstractC18079h, c18016a);
    }

    /* JADX INFO: renamed from: a */
    public final void m77047a(View view, boolean z) {
        WeakReference weakReference = this.f66684r;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null && view == view2) {
            m77045a(view, 1, 1, z);
        } else if (mo77057o() == null || !mo77057o().contains(view)) {
            m77045a(view, 1, 2, z);
        } else {
            m77045a(view, 1, 3, z);
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: b */
    public void mo77049b() {
        C19175c c19175c;
        mo77054l();
        this.f66705e = null;
        m77043a(112);
        OwnNativeATView ownNativeATView = this.f66683q;
        if (ownNativeATView != null) {
            ownNativeATView.releaseAllCallback();
        }
        this.f66683q = null;
        this.f66684r = null;
        C18491c c18491c = this.f66678C;
        if (c18491c != null) {
            c18491c.f68333d = true;
        }
        C19078x c19078x = this.f66687u;
        if (c19078x != null) {
            c19078x.f70311b = true;
            C19131e c19131e = c19078x.f70315f;
            if (c19131e != null) {
                c19131e.f70463a = null;
                c19131e.f70467e.set(false);
                c19131e.f70468f = true;
                c19078x.f70315f = null;
            }
            C19137k c19137k = c19078x.f70317h;
            if (c19137k != null && (c19175c = c19137k.f70482h) != null) {
                c19175c.m78107a();
                c19137k.f70482h = null;
            }
            this.f66687u = null;
        }
        if (this.f66676A != null) {
            C18923c.m77861a().removeDataFetchListener(this.f66676A);
        }
        InterfaceC18576a3 interfaceC18576a3 = this.f66685s;
        if (interfaceC18576a3 != null) {
            interfaceC18576a3.destroyPlayerView(3);
        }
        C19175c c19175c2 = this.f66690x;
        if (c19175c2 != null) {
            c19175c2.m78107a();
            this.f66690x = null;
        }
        C19175c c19175c3 = this.f66691y;
        if (c19175c3 != null) {
            c19175c3.m78107a();
            this.f66691y = null;
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: e */
    public View mo77050e() {
        return this.f66683q;
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: f */
    public final long mo77051f() {
        InterfaceC18576a3 interfaceC18576a3 = this.f66685s;
        if (interfaceC18576a3 != null) {
            return interfaceC18576a3.getVideoCurrentPosition();
        }
        return 0L;
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: j */
    public final void mo77052j() {
        InterfaceC18576a3 interfaceC18576a3 = this.f66685s;
        if (interfaceC18576a3 != null) {
            interfaceC18576a3.pauseVideo();
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: k */
    public final void mo77053k() {
        InterfaceC18576a3 interfaceC18576a3 = this.f66685s;
        if (interfaceC18576a3 != null) {
            interfaceC18576a3.resumeVideo();
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: l */
    public final void mo77054l() {
        C19175c c19175c = this.f66690x;
        if (c19175c != null) {
            c19175c.f70608b.clear();
            c19175c.f70609c.clear();
            C19180h c19180h = c19175c.f70607a;
            c19180h.f70624d.clear();
            c19180h.f70628h.removeMessages(0);
            c19180h.f70629i = false;
        }
    }

    /* JADX INFO: renamed from: m */
    public void mo77055m() {
    }

    /* JADX INFO: renamed from: n */
    public abstract View mo77056n();

    /* JADX INFO: renamed from: o */
    public List mo77057o() {
        return null;
    }

    /* JADX INFO: renamed from: p */
    public void mo77058p() {
        if (this.f66681o) {
            return;
        }
        this.f66681o = true;
        AbstractC18079h abstractC18079h = this.f66702b;
        if (abstractC18079h != null && abstractC18079h.m77164k()) {
            AbstractC19029h.m77940b(3, this.f66703c, this.f66702b);
            this.f66682p = true;
            return;
        }
        if (mo77050e() != null) {
            AbstractC19070p.m77974a(8, this.f66702b, m77064a());
            InterfaceC18164a interfaceC18164a = this.f66705e;
            if (interfaceC18164a != null) {
                C18183t c18183t = new C18183t();
                c18183t.f67581e = this.f66703c.f66605r.f66820I0;
                interfaceC18164a.onAdShow(c18183t);
            }
        }
        m77043a(114);
        AbstractC18079h abstractC18079h2 = this.f66702b;
        if (abstractC18079h2 == null || !abstractC18079h2.m77083h()) {
            return;
        }
        this.f66676A = new C18043h(this, abstractC18079h2);
        C18923c.m77861a().addDataFetchListener(this.f66676A);
    }

    /* JADX INFO: renamed from: a */
    public final void m77045a(View view, int i, int i2, boolean z) {
        if (this.f66683q != null) {
            mo77058p();
            if (this.f66687u == null) {
                this.f66687u = new C19078x(C19229g.m78213f().m78225d(), this.f66703c, this.f66702b, this.f66683q);
            }
            C19131e c19131e = this.f66687u.f70315f;
            if (c19131e == null || !c19131e.f70467e.get()) {
                if (this.f66702b.m77083h() && ((i2 == 1 || i2 == 6) && this.f66702b.f66746H == 4 && this.f66703c.f66605r.f66826K0)) {
                    C18923c.m77861a().pause(this.f66702b);
                    return;
                }
                C19078x c19078x = this.f66687u;
                C18040e c18040e = new C18040e(this, i, i2);
                C19131e c19131e2 = c19078x.f70315f;
                if (c19131e2 != null) {
                    c19131e2.f70463a = c18040e;
                }
                C17639l c17639lM77064a = m77064a();
                if (i == 1) {
                    OwnNativeATView ownNativeATView = this.f66683q;
                    c17639lM77064a.f65418g = ownNativeATView != null ? ownNativeATView.getAdClickRecord(i2) : null;
                } else {
                    C18333o c18333o = this.f66689w;
                    c17639lM77064a.f65418g = c18333o != null ? c18333o.m77348a(i, i2, view) : null;
                }
                if (z) {
                    c17639lM77064a.f65422k = true;
                }
                this.f66687u.m77981a(c17639lM77064a);
                if (this.f66688v != null) {
                    HashMap map = new HashMap();
                    map.put("click_type", Integer.valueOf(i));
                    map.put("click_area", Integer.valueOf(i2));
                    this.f66688v.m76932a(map);
                }
                m77043a(113);
            }
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: a */
    public final void mo77048a(boolean z) {
        this.f66706f = z;
        InterfaceC18576a3 interfaceC18576a3 = this.f66685s;
        if (interfaceC18576a3 != null) {
            interfaceC18576a3.setIsMuted(z);
        }
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: a */
    public void mo77046a(View view, List list, List list2, FrameLayout.LayoutParams layoutParams, View view2) {
        AbstractC18079h abstractC18079h;
        C18016a c18016a;
        AbstractC18075d abstractC18075d;
        if (this.f66683q == null || this.f66677B) {
            return;
        }
        int iM77098a = 1;
        this.f66677B = true;
        if (this.f66678C != null && view2 != null) {
            new WeakReference(view2);
        }
        if (!this.f66681o && this.f66691y == null) {
            C18042g c18042g = new C18042g(this);
            AbstractC18079h abstractC18079h2 = this.f66702b;
            if (abstractC18079h2 != null && (abstractC18075d = abstractC18079h2.f66791w) != null) {
                iM77098a = abstractC18075d.m77098a();
            }
            view.getContext();
            C19175c c19175c = new C19175c(iM77098a, 0);
            this.f66691y = c19175c;
            c19175c.m78108a(view, c18042g);
            m77043a(201);
        }
        AbstractC18079h abstractC18079h3 = this.f66702b;
        if (abstractC18079h3 != null && !abstractC18079h3.m77085j()) {
            m77044a(view);
            if (list != null && list.size() > 0) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    View view3 = (View) it.next();
                    if (view3 != null) {
                        view3.setOnClickListener(this.f66679D);
                    }
                }
            } else {
                m77042a(view, this.f66679D);
            }
            if (list2 != null && list2.size() > 0) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    View view4 = (View) it2.next();
                    if (view4 != null) {
                        view4.setOnClickListener(this.f66680E);
                    }
                }
            }
        }
        OwnNativeATView ownNativeATView = this.f66683q;
        if (ownNativeATView != null && (abstractC18079h = this.f66702b) != null && (c18016a = this.f66703c) != null) {
            this.f66688v = new C18045j(this, ownNativeATView, abstractC18079h, c18016a, this.f66704d ? 5 : 6, new C18044i(this));
            this.f66692z.put("native_ad_event_listener", this.f66705e);
            this.f66688v.m76932a(this.f66692z);
            this.f66683q.setLifeCallback(new C18046k(this));
            InterfaceC18576a3 interfaceC18576a3 = this.f66685s;
            if (interfaceC18576a3 != null) {
                interfaceC18576a3.setATImproveClickViewController(this.f66688v);
            }
            if (this.f66681o) {
                m77043a(114);
            }
        }
        mo77056n();
    }

    /* JADX INFO: renamed from: a */
    public final void m77043a(int i) {
        C18045j c18045j = this.f66688v;
        if (c18045j != null) {
            c18045j.m76931a(i);
        }
        C18491c c18491c = this.f66678C;
        if (c18491c != null) {
            c18491c.m77477a(this.f66683q, i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77042a(View view, ViewOnClickListenerC18038c viewOnClickListenerC18038c) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m77042a(viewGroup.getChildAt(i), viewOnClickListenerC18038c);
            }
            return;
        }
        view.setOnClickListener(viewOnClickListenerC18038c);
    }

    /* JADX INFO: renamed from: a */
    public final void m77044a(View view) {
        AbstractC18075d abstractC18075d;
        C18036a c18036a = new C18036a(this);
        if (this.f66690x == null) {
            AbstractC18079h abstractC18079h = this.f66702b;
            int iM77098a = (abstractC18079h == null || (abstractC18075d = abstractC18079h.f66791w) == null) ? 1 : abstractC18075d.m77098a();
            view.getContext();
            int i = this.f66703c.f66605r.f66849S;
            if (i <= 0) {
                i = 100;
            }
            this.f66690x = new C19175c(iM77098a, i);
        }
        this.f66690x.m78108a(view, c18036a);
    }
}
