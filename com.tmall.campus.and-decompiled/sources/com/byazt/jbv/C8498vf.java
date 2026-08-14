package com.byazt.jbv;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.byazt.fdf.C7760t;
import com.byazt.fdf.InterfaceC7759a;
import com.byazt.gpz.C8044y;
import com.byazt.lgj.C8791a;
import com.byazt.mcc.C8906vf;
import com.byazt.p256af.C6970w;
import com.byazt.p271az.AbstractC7087ju;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7097mq;
import com.byazt.p271az.C7114td;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.C7820c;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p426hy.C8190vf;
import com.byazt.p491kv.AbstractC8716a;
import com.byazt.p491kv.AbstractC8724vf;
import com.byazt.p491kv.C8717dt;
import com.byazt.p491kv.C8723t;
import com.byazt.p491kv.EasyPlayableContainer;
import com.byazt.p491kv.InterfaceC8722mj;
import com.byazt.p491kv.InterfaceC8726y;
import com.byazt.p537nb.InterfaceC9088cp;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p584ph.C9472a;
import com.byazt.p584ph.C9474i;
import com.byazt.p584ph.C9475mj;
import com.byazt.p587pl.C9488fo;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.InterfaceC10656mj;
import com.byazt.p762xc.InterfaceC10661y;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9743mj;
import com.byazt.rfk.InterfaceC9740a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.jbv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 64, 16})
public class C8498vf extends AbstractC8716a implements InterfaceC7759a {

    /* JADX INFO: renamed from: dt */
    public C7097mq f37423dt;

    /* JADX INFO: renamed from: fo */
    public final InterfaceC8722mj f37424fo;

    /* JADX INFO: renamed from: g */
    public Context f37425g;

    /* JADX INFO: renamed from: i */
    public View f37426i;

    /* JADX INFO: renamed from: mj */
    public C9474i f37427mj;

    /* JADX INFO: renamed from: w */
    public boolean f37428w;

    /* JADX INFO: renamed from: y */
    public C7762a f37429y;

    /* JADX INFO: renamed from: t */
    public int m38921t() {
        return 2;
    }

    public C8498vf(C7088k c7088k, AbstractC8724vf abstractC8724vf, C7097mq c7097mq) {
        super(c7088k, abstractC8724vf);
        this.f37428w = false;
        this.f37424fo = new InterfaceC8722mj() { // from class: com.byazt.jbv.vf.1
            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: vf */
            public void mo38866vf() {
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: vf */
            public void mo38868vf(boolean z) {
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: a */
            public void mo38862a() {
                C8498vf.this.f37428w = true;
                C8498vf.this.m38920mj();
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: t */
            public void mo38865t() {
                C8498vf.this.f37428w = false;
                View view = C8498vf.this.f37426i;
                if (view != null) {
                    view.setVisibility(8);
                }
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: dt */
            public void mo38863dt() {
                if (C7114td.m28840vf() && C8498vf.this.f38641t != null) {
                    C8498vf.this.f38641t.m37180vf(C8498vf.this.f38642vf);
                }
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: i */
            public void mo38864i() {
                C8498vf.this.m38925w();
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: vf */
            public void mo38867vf(int i) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("second_page_type", i);
                } catch (JSONException unused) {
                }
                C8723t.m40420a(C8498vf.this.f38642vf, C8498vf.this.f37423dt, false, jSONObject);
                C8498vf.this.m38902vf(i);
            }
        };
        this.f37423dt = c7097mq;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m38924vf(ViewGroup viewGroup, View view) {
        C7097mq c7097mq = this.f37423dt;
        if (c7097mq == null || view == null || viewGroup == null) {
            C8723t.m40424vf(this.f38642vf, (AbstractC7087ju) c7097mq, false, 5);
            return false;
        }
        if (!c7097mq.m28607l()) {
            C8723t.m40424vf(this.f38642vf, (AbstractC7087ju) this.f37423dt, false, 6);
            return false;
        }
        if (C8717dt.m40404vf(viewGroup)) {
            String name = viewGroup.getClass().getName();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("container_name", name);
                jSONObject.put("enable_layout_restrict", C9390c.m44357a().m52403v());
            } catch (JSONException unused) {
            }
            C8723t.m40426vf(this.f38642vf, (AbstractC7087ju) this.f37423dt, false, 1, jSONObject);
            return false;
        }
        if (!C8717dt.m40405vf(this.f38642vf, true)) {
            C8723t.m40424vf(this.f38642vf, (AbstractC7087ju) this.f37423dt, false, 2);
            return false;
        }
        C9390c.m44357a().m52437z();
        if (this.f37423dt.m28611y() == 1) {
            C8723t.m40424vf(this.f38642vf, (AbstractC7087ju) this.f37423dt, false, 11);
            return false;
        }
        if (this.f37423dt.m28609vf(view.getWidth(), view.getHeight())) {
            return true;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("view_width", view.getWidth());
            jSONObject2.put("view_height", view.getHeight());
        } catch (JSONException unused2) {
        }
        C8723t.m40426vf(this.f38642vf, (AbstractC7087ju) this.f37423dt, false, 10, jSONObject2);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m38917a(ViewGroup viewGroup, View view) {
        if (!m38924vf(viewGroup, view)) {
            C6970w.m26650vf(C9743mj.m46975vf(this.f38642vf), 2);
        } else {
            m38891t(viewGroup, view);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m38891t(final ViewGroup viewGroup, final View view) {
        C7097mq c7097mq = this.f37423dt;
        if (c7097mq == null) {
            return;
        }
        C9488fo.m45374vf(this.f37423dt.m28605fo(), c7097mq.m28606g(), new InterfaceC9492t() { // from class: com.byazt.jbv.vf.2
            @Override // com.byazt.p587pl.InterfaceC9492t
            /* JADX INFO: renamed from: vf */
            public void mo30652vf(String str) {
                try {
                    C6970w.m26650vf(C9743mj.m46975vf(C8498vf.this.f38642vf), 1);
                    C8723t.m40423vf(C8498vf.this.f38642vf, (AbstractC7087ju) C8498vf.this.f37423dt, true);
                    C8498vf.this.m38908vf(new JSONObject(str), viewGroup, view);
                } catch (JSONException unused) {
                    C6970w.m26650vf(C9743mj.m46975vf(C8498vf.this.f38642vf), 2);
                    C8723t.m40424vf(C8498vf.this.f38642vf, (AbstractC7087ju) C8498vf.this.f37423dt, false, 3);
                }
            }

            @Override // com.byazt.p587pl.InterfaceC9492t
            /* JADX INFO: renamed from: vf */
            public void mo30651vf() {
                C6970w.m26650vf(C9743mj.m46975vf(C8498vf.this.f38642vf), 2);
                C8723t.m40424vf(C8498vf.this.f38642vf, (AbstractC7087ju) C8498vf.this.f37423dt, false, 4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38908vf(final JSONObject jSONObject, final ViewGroup viewGroup, final View view) {
        viewGroup.post(new Runnable() { // from class: com.byazt.jbv.vf.3
            @Override // java.lang.Runnable
            public void run() {
                C7097mq c7097mq;
                if (C8498vf.this.f38642vf == null || (c7097mq = C8498vf.this.f37423dt) == null) {
                    C8723t.m40425vf(C8498vf.this.f38642vf, (AbstractC7087ju) C8498vf.this.f37423dt, false, 100, "materialMeta or ugenComponent is null");
                    return;
                }
                int iMo28099t = c7097mq.mo28099t();
                C9472a c9472aM38895vf = C8498vf.this.m38895vf(view, C8498vf.this.m38900vf(iMo28099t, jSONObject, view));
                C8498vf c8498vf = C8498vf.this;
                c8498vf.f37427mj = c8498vf.m38897vf(iMo28099t, c9472aM38895vf, viewGroup);
                C8498vf.this.m38914y();
                final int i = iMo28099t != 3 ? 2 : 3;
                C6970w.m26647vf().m46970vf(C9743mj.m46975vf(C8498vf.this.f38642vf), new AbstractC9741dt.vf() { // from class: com.byazt.jbv.vf.3.1
                    @Override // com.byazt.rfk.AbstractC9741dt.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                        if (interfaceC9740a instanceof C8044y) {
                            ((C8044y) interfaceC9740a).f34767dt = i;
                        }
                    }
                });
                C6970w.m26645t(C9743mj.m46975vf(C8498vf.this.f38642vf));
                C8723t.m40417a(C8498vf.this.f38642vf, C8498vf.this.f37423dt);
                C8498vf.this.f37427mj.mo34607vf(new InterfaceC10656mj() { // from class: com.byazt.jbv.vf.3.2
                    @Override // com.byazt.p762xc.InterfaceC10656mj
                    /* JADX INFO: renamed from: vf */
                    public void mo30414vf(View view2, C10651h c10651h) {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        C8498vf.this.m38903vf(view2, viewGroup, view);
                    }

                    @Override // com.byazt.p762xc.InterfaceC10656mj
                    /* JADX INFO: renamed from: vf */
                    public void mo30413vf(int i2, String str) {
                        if (C8498vf.this.f38639a != null) {
                            C8498vf.this.f38639a.mo34596vf(viewGroup);
                        }
                        C6970w.m26642a(C9743mj.m46975vf(C8498vf.this.f38642vf), 2);
                        C8723t.m40425vf(C8498vf.this.f38642vf, (AbstractC7087ju) C8498vf.this.f37423dt, false, i2, str);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public JSONObject m38900vf(int i, JSONObject jSONObject, View view) {
        if (i != 3) {
            return jSONObject;
        }
        return C8791a.m40898vf(this.f38642vf, C8791a.m40895vf(view), jSONObject, m38878g(), null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public C9472a m38895vf(View view, JSONObject jSONObject) {
        C9472a.vf vfVar = new C9472a.vf();
        vfVar.m45196i(C9488fo.m45373vf(this.f38642vf, view, m38878g()));
        vfVar.m52082vf(jSONObject);
        vfVar.m45199vf((InterfaceC9088cp) new C7820c());
        vfVar.m45194a(view.getHeight());
        vfVar.m45198vf(view.getWidth());
        vfVar.m52083vf(C9420y.m44864qa().m44888dt());
        vfVar.m52066fo(this.f38642vf.m28315n());
        vfVar.m45201z(m38921t());
        return vfVar.mo45200vf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public C9474i m38897vf(int i, C9472a c9472a, ViewGroup viewGroup) {
        if (i == 3) {
            return new C9475mj(C9390c.getContext(), this.f38642vf, c9472a, viewGroup);
        }
        return new C9474i(C9390c.getContext(), this.f38642vf, c9472a, viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m38914y() {
        this.f37427mj.m45293vf(this.f37424fo);
        this.f37427mj.m45294vf(this.f38639a);
        this.f37427mj.m45292vf(this);
        this.f37427mj.m45297vf(new InterfaceC10661y() { // from class: com.byazt.jbv.vf.4
            @Override // com.byazt.p762xc.InterfaceC10661y
            /* JADX INFO: renamed from: vf */
            public void mo30416vf(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
                C6970w.m26643dt(C9743mj.m46975vf(C8498vf.this.f38642vf));
                if (C8498vf.this.f38639a != null) {
                    C8498vf.this.f38639a.mo34595vf(view, i, interfaceC8047t, C8498vf.this.f37423dt);
                }
            }

            @Override // com.byazt.p762xc.InterfaceC10661y
            /* JADX INFO: renamed from: a */
            public void mo30415a(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
                C6970w.m26643dt(C9743mj.m46975vf(C8498vf.this.f38642vf));
                if (C8498vf.this.f38639a != null) {
                    C8498vf.this.f38639a.mo34595vf(view, i, interfaceC8047t, C8498vf.this.f37423dt);
                }
            }
        });
        this.f37427mj.m45295vf(new InterfaceC8726y() { // from class: com.byazt.jbv.vf.5
            @Override // com.byazt.p491kv.InterfaceC8726y
            /* JADX INFO: renamed from: vf */
            public void mo32394vf() {
                C6970w.m26644dt(C9743mj.m46975vf(C8498vf.this.f38642vf), 1);
                C8498vf.this.m38925w();
            }
        });
    }

    @Override // com.byazt.fdf.InterfaceC7759a
    /* JADX INFO: renamed from: vf */
    public boolean mo34081vf(String str, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, C7760t c7760t) {
        str.hashCode();
        if (!str.equals("closeWidget")) {
            return false;
        }
        m38925w();
        return true;
    }

    @Override // com.byazt.fdf.InterfaceC7759a
    /* JADX INFO: renamed from: vf */
    public void mo34080vf(String str) {
        str.hashCode();
        if (str.equals("clickEvent") || str.equals("convert")) {
            C8723t.m40428vf(this.f38642vf, (AbstractC7087ju) this.f37423dt, false, (JSONObject) null, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38903vf(View view, ViewGroup viewGroup, View view2) {
        if (view == null) {
            C6970w.m26642a(C9743mj.m46975vf(this.f38642vf), 2);
            C8723t.m40425vf(this.f38642vf, (AbstractC7087ju) this.f37423dt, false, 101, "renderView is null");
            return;
        }
        C6970w.m26642a(C9743mj.m46975vf(this.f38642vf), 1);
        C8723t.m40418a(this.f38642vf, this.f37423dt, true);
        this.f37426i = view;
        view.setVisibility(8);
        if (!m38909vf(view)) {
            C6970w.m26646t(C9743mj.m46975vf(this.f38642vf), 2);
            C8723t.m40419a(this.f38642vf, this.f37423dt, false, 103, new JSONObject());
        } else {
            View view3 = this.f37426i;
            C9474i c9474i = this.f37427mj;
            m40391vf(viewGroup, view2, view3, c9474i != null ? c9474i.m45286i() : null);
            m38920mj();
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m38909vf(View view) {
        View childAt;
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() <= 0) {
            return false;
        }
        View childAt2 = viewGroup.getChildAt(0);
        if ((this.f37427mj instanceof C9475mj) && childAt2 != null) {
            ViewGroup viewGroup2 = (ViewGroup) childAt2;
            if (viewGroup2.getChildCount() <= 0 || (childAt = viewGroup2.getChildAt(0)) == null || childAt.getVisibility() != 0) {
                return false;
            }
        } else if (childAt2 == null || childAt2.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: dt */
    public void m38918dt() {
        final View view = this.f37426i;
        if (view == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m38870a(view);
        } else {
            view.post(new Runnable() { // from class: com.byazt.jbv.vf.6
                @Override // java.lang.Runnable
                public void run() {
                    C8498vf.this.m38870a(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m38870a(View view) {
        if (view == null) {
            return;
        }
        view.setVisibility(4);
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).removeAllViews();
        }
        ViewParent parent = view.getParent();
        if (parent instanceof EasyPlayableContainer) {
            ViewParent parent2 = parent.getParent();
            ((ViewGroup) parent).removeView(view);
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView((View) parent);
                return;
            }
            return;
        }
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m38919i() {
        m38925w();
        this.f37426i = null;
        C9474i c9474i = this.f37427mj;
        if (c9474i != null) {
            c9474i.m45293vf((InterfaceC8722mj) null);
            this.f37427mj.m45297vf((InterfaceC10661y) null);
            this.f37427mj.m45295vf((InterfaceC8726y) null);
            this.f37427mj.m45288l();
            this.f37427mj = null;
        }
    }

    @Override // com.byazt.p491kv.AbstractC8716a
    /* JADX INFO: renamed from: a */
    public AbstractC7087ju mo38857a() {
        return this.f37423dt;
    }

    @Override // com.byazt.p491kv.AbstractC8716a
    /* JADX INFO: renamed from: vf */
    public InterfaceC8722mj mo38860vf() {
        return this.f37424fo;
    }

    /* JADX INFO: renamed from: w */
    public void m38925w() {
        m38918dt();
        C6970w.m26644dt(C9743mj.m46975vf(this.f38642vf), 1);
        C8190vf c8190vf = this.f38641t;
        if (c8190vf != null) {
            c8190vf.m37178t();
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m38920mj() {
        View view = this.f37426i;
        if (view == null || !this.f37428w) {
            return;
        }
        view.setVisibility(0);
    }

    /* JADX INFO: renamed from: g */
    private boolean m38878g() {
        return C7084if.m28061vf(this.f38642vf) == 1;
    }

    /* JADX INFO: renamed from: vf */
    public void m38923vf(C7762a c7762a) {
        this.f37429y = c7762a;
    }

    /* JADX INFO: renamed from: vf */
    public void m38922vf(Context context) {
        this.f37425g = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38902vf(int i) {
        new C8906vf(this.f38642vf, this.f37425g).m41583vf(i, this.f37429y);
    }

    public void finalize() throws Throwable {
        super.finalize();
        C6970w.m26644dt(C9743mj.m46975vf(this.f38642vf), 2);
    }
}
