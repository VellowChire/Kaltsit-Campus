package com.byazt.p537nb;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byazt.p269ax.AbstractC7055a;
import com.byazt.p269ax.InterfaceC7056vf;
import com.byazt.p283bm.C7247i;
import com.byazt.p357ew.C7716a;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.C9092g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p769xj.C10734vf;
import com.byazt.p815zl.InterfaceC11088h;
import com.byazt.p815zl.InterfaceC11090ju;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nb.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 166, 68})
public class C9098lg {

    /* JADX INFO: renamed from: a */
    public JSONObject f40325a;

    /* JADX INFO: renamed from: c */
    public List<String> f40326c;

    /* JADX INFO: renamed from: cp */
    public InterfaceC9105w f40327cp;

    /* JADX INFO: renamed from: cz */
    public C10734vf f40328cz;

    /* JADX INFO: renamed from: dt */
    public InterfaceC9091fo f40329dt;

    /* JADX INFO: renamed from: e */
    public float f40330e;

    /* JADX INFO: renamed from: fo */
    public InterfaceC11090ju f40331fo;

    /* JADX INFO: renamed from: g */
    public InterfaceC11088h f40332g;

    /* JADX INFO: renamed from: h */
    public JSONObject f40333h;

    /* JADX INFO: renamed from: i */
    public InterfaceC9095jq f40334i;

    /* JADX INFO: renamed from: jq */
    public boolean f40335jq;

    /* JADX INFO: renamed from: ju */
    public C9093h f40336ju;

    /* JADX INFO: renamed from: l */
    public String f40337l;

    /* JADX INFO: renamed from: mj */
    public InterfaceC9087c f40339mj;

    /* JADX INFO: renamed from: ot */
    public InterfaceC9106y f40340ot;

    /* JADX INFO: renamed from: p */
    public float f40341p;

    /* JADX INFO: renamed from: pw */
    public C9107z f40342pw;

    /* JADX INFO: renamed from: t */
    public AbstractViewOnTouchListenerC8137t<View> f40344t;

    /* JADX INFO: renamed from: tn */
    public boolean f40345tn;

    /* JADX INFO: renamed from: vf */
    public Context f40346vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC9088cp f40347w;

    /* JADX INFO: renamed from: y */
    public InterfaceC9103tn f40348y;

    /* JADX INFO: renamed from: z */
    public C9092g f40349z;

    /* JADX INFO: renamed from: lg */
    public boolean f40338lg = true;

    /* JADX INFO: renamed from: qa */
    public boolean f40343qa = false;

    public C9098lg(Context context) {
        this.f40346vf = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m42674vf(String str, C9093h c9093h) {
        this.f40336ju = c9093h;
        this.f40337l = str;
        if (c9093h != null) {
            this.f40325a = c9093h.m42644vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public AbstractViewOnTouchListenerC8137t<View> m42663vf(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.f40325a = jSONObject2;
        InterfaceC9088cp interfaceC9088cp = this.f40347w;
        if (interfaceC9088cp != null) {
            interfaceC9088cp.mo34489vf();
        }
        C9092g c9092g = new C9092g(jSONObject, jSONObject2, jSONObject3);
        this.f40349z = c9092g;
        c9092g.m42618vf(this.f40341p, this.f40330e);
        this.f40328cz = new C10734vf();
        InterfaceC9095jq interfaceC9095jq = this.f40334i;
        if (interfaceC9095jq instanceof AbstractC7055a) {
            ((AbstractC7055a) interfaceC9095jq).m27538vf(this.f40349z.m42612a());
        }
        this.f40344t = m42660vf(this.f40349z.m42617vf(), (AbstractViewOnTouchListenerC8137t<View>) null);
        C9107z c9107z = this.f40342pw;
        if (c9107z != null) {
            c9107z.m42730a();
            if (this.f40342pw.m42731t()) {
                this.f40342pw.m42733vf(this.f40348y);
            }
            this.f40342pw.m42732vf(this.f40347w);
        }
        InterfaceC9088cp interfaceC9088cp2 = this.f40347w;
        if (interfaceC9088cp2 != null) {
            interfaceC9088cp2.mo34475a();
            this.f40344t.m36718vf(this.f40347w);
            this.f40347w.mo34487t();
        }
        m42653a(this.f40344t);
        if (this.f40347w != null) {
            C9100ot c9100ot = new C9100ot();
            c9100ot.m42681vf(0);
            c9100ot.m42682vf(this.f40344t);
            this.f40347w.mo34493vf(c9100ot);
        }
        return this.f40344t;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractViewOnTouchListenerC8137t<View> m42661vf(C9092g.vf vfVar, JSONObject jSONObject, JSONObject jSONObject2) {
        this.f40325a = jSONObject;
        InterfaceC9088cp interfaceC9088cp = this.f40347w;
        if (interfaceC9088cp != null) {
            interfaceC9088cp.mo34489vf();
        }
        this.f40328cz = new C10734vf();
        InterfaceC9095jq interfaceC9095jq = this.f40334i;
        if (interfaceC9095jq instanceof AbstractC7055a) {
            ((AbstractC7055a) interfaceC9095jq).m27538vf(DXMonitorConstant.DX_MONITOR_VERSION);
        }
        this.f40344t = m42660vf(vfVar, (AbstractViewOnTouchListenerC8137t<View>) null);
        InterfaceC9088cp interfaceC9088cp2 = this.f40347w;
        if (interfaceC9088cp2 != null) {
            interfaceC9088cp2.mo34475a();
            this.f40344t.m36718vf(this.f40347w);
        }
        m42653a(this.f40344t);
        return this.f40344t;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractViewOnTouchListenerC8137t<View> m42660vf(C9092g.vf vfVar, AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
        List<C9092g.vf> listM42615t;
        C8138vf.vf vfVar2 = null;
        if (!C9092g.m42608dt(vfVar)) {
            return null;
        }
        InterfaceC9106y interfaceC9106y = this.f40340ot;
        if (interfaceC9106y != null) {
            interfaceC9106y.mo34453vf(vfVar);
        }
        String strM42632dt = vfVar.m42632dt();
        C9086a c9086aM42605vf = C9090dt.m42605vf(strM42632dt);
        C9086a c9086a = c9086aM42605vf;
        if (c9086aM42605vf == null) {
            this.f40335jq = true;
            if (this.f40326c == null) {
                this.f40326c = new ArrayList();
            }
            this.f40326c.add(strM42632dt);
            strM42632dt = "View";
            vfVar.m42639vf("View");
            C9086a c9086aM42605vf2 = C9090dt.m42605vf("View");
            c9086a = c9086aM42605vf2;
            if (c9086aM42605vf2 == null) {
                return null;
            }
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tMo42600vf = c9086a.mo42600vf(this.f40346vf);
        if (abstractViewOnTouchListenerC8137tMo42600vf == null) {
            return null;
        }
        JSONObject jSONObjectM42633i = vfVar.m42633i();
        abstractViewOnTouchListenerC8137tMo42600vf.m36691mj(C7716a.m33684vf(vfVar.m42636vf(), this.f40325a));
        abstractViewOnTouchListenerC8137tMo42600vf.m36735y(strM42632dt);
        abstractViewOnTouchListenerC8137tMo42600vf.m36706t(jSONObjectM42633i);
        abstractViewOnTouchListenerC8137tMo42600vf.m36720vf(vfVar);
        abstractViewOnTouchListenerC8137tMo42600vf.m36662a(this.f40325a);
        C9092g c9092g = this.f40349z;
        if (c9092g == null) {
            abstractViewOnTouchListenerC8137tMo42600vf.m36707t(true);
        } else {
            abstractViewOnTouchListenerC8137tMo42600vf.m36707t(c9092g.m42614dt());
        }
        abstractViewOnTouchListenerC8137tMo42600vf.m36721vf(this.f40336ju);
        abstractViewOnTouchListenerC8137tMo42600vf.m36726vf(this.f40328cz);
        Iterator<String> itKeys = jSONObjectM42633i.keys();
        if (abstractViewOnTouchListenerC8137t instanceof C8138vf) {
            C8138vf c8138vf = (C8138vf) abstractViewOnTouchListenerC8137t;
            C8138vf.vf vfVarMo36741y = c8138vf.mo36741y();
            abstractViewOnTouchListenerC8137tMo42600vf.m36716vf(c8138vf);
            vfVar2 = vfVarMo36741y;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strM33684vf = C7716a.m33684vf(jSONObjectM42633i.optString(next), this.f40325a);
            abstractViewOnTouchListenerC8137tMo42600vf.mo27549vf(next, strM33684vf);
            C9107z c9107z = this.f40342pw;
            if (c9107z != null) {
                c9107z.m42734vf(next, strM33684vf);
            }
            if (vfVar2 != null) {
                vfVar2.mo36743vf(this.f40346vf, next, strM33684vf);
            }
        }
        if (vfVar2 != null) {
            abstractViewOnTouchListenerC8137tMo42600vf.mo36714vf(vfVar2.mo36742vf());
        }
        if (abstractViewOnTouchListenerC8137t != null && TextUtils.equals("virtualNode", abstractViewOnTouchListenerC8137t.m36693n()) && abstractViewOnTouchListenerC8137tMo42600vf.m36683if()) {
            this.f40345tn = true;
        }
        if (abstractViewOnTouchListenerC8137tMo42600vf instanceof C8138vf) {
            List<C9092g.vf> listM42641w = vfVar.m42641w();
            if (listM42641w == null || listM42641w.size() <= 0) {
                if (TextUtils.equals(abstractViewOnTouchListenerC8137tMo42600vf.m36701r(), "RecyclerLayout") && (listM42615t = this.f40349z.m42615t()) != null && listM42615t.size() > 0) {
                    Iterator<C9092g.vf> it = listM42615t.iterator();
                    while (it.hasNext()) {
                        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42660vf = m42660vf(it.next(), (AbstractViewOnTouchListenerC8137t<View>) abstractViewOnTouchListenerC8137tMo42600vf);
                        if (abstractViewOnTouchListenerC8137tM42660vf != null && abstractViewOnTouchListenerC8137tM42660vf.m36698po()) {
                            ((C8138vf) abstractViewOnTouchListenerC8137tMo42600vf).mo29939vf(abstractViewOnTouchListenerC8137tM42660vf);
                        }
                    }
                }
                return abstractViewOnTouchListenerC8137tMo42600vf;
            }
            if (TextUtils.equals(abstractViewOnTouchListenerC8137tMo42600vf.m36701r(), "Swiper") && listM42641w.size() != 1) {
                C8826qa.m41125dt("UGTemplateEngine", "Swiper must be only one widget");
            }
            try {
                Collections.sort(listM42641w, new Comparator<C9092g.vf>() { // from class: com.byazt.nb.lg.1
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                    public int compare(C9092g.vf vfVar3, C9092g.vf vfVar4) {
                        return vfVar3.m42633i().optInt(DXDataParserVideoControlConfig.ORDER, 0) - vfVar4.m42633i().optInt(DXDataParserVideoControlConfig.ORDER, 0);
                    }
                });
            } catch (Throwable unused) {
            }
            Iterator<C9092g.vf> it2 = listM42641w.iterator();
            while (it2.hasNext()) {
                AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42660vf2 = m42660vf(it2.next(), (AbstractViewOnTouchListenerC8137t<View>) abstractViewOnTouchListenerC8137tMo42600vf);
                if (abstractViewOnTouchListenerC8137tM42660vf2 != null && !abstractViewOnTouchListenerC8137tM42660vf2.m36683if()) {
                    ((C8138vf) abstractViewOnTouchListenerC8137tMo42600vf).mo29940vf(abstractViewOnTouchListenerC8137tM42660vf2, abstractViewOnTouchListenerC8137tM42660vf2.m36708td());
                }
            }
        }
        this.f40344t = abstractViewOnTouchListenerC8137tMo42600vf;
        return abstractViewOnTouchListenerC8137tMo42600vf;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractViewOnTouchListenerC8137t<View> m42662vf(JSONObject jSONObject) {
        InterfaceC9088cp interfaceC9088cp = this.f40347w;
        if (interfaceC9088cp != null) {
            interfaceC9088cp.mo34489vf();
        }
        C9092g c9092g = new C9092g(jSONObject, this.f40325a);
        this.f40349z = c9092g;
        InterfaceC9095jq interfaceC9095jq = this.f40334i;
        if (interfaceC9095jq instanceof AbstractC7055a) {
            ((AbstractC7055a) interfaceC9095jq).m27538vf(c9092g.m42612a());
        }
        this.f40344t = m42655a(this.f40349z.m42617vf(), null);
        InterfaceC9088cp interfaceC9088cp2 = this.f40347w;
        if (interfaceC9088cp2 != null) {
            interfaceC9088cp2.mo34475a();
            this.f40344t.m36718vf(this.f40347w);
        }
        return this.f40344t;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractViewOnTouchListenerC8137t<View> m42659vf(C9092g.vf vfVar) {
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42655a = m42655a(vfVar, null);
        this.f40344t = abstractViewOnTouchListenerC8137tM42655a;
        return abstractViewOnTouchListenerC8137tM42655a;
    }

    /* JADX INFO: renamed from: a */
    public AbstractViewOnTouchListenerC8137t<View> m42655a(C9092g.vf vfVar, AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
        List<C9092g.vf> listM42615t;
        C8138vf.vf vfVarMo36741y = null;
        if (!C9092g.m42608dt(vfVar)) {
            return null;
        }
        InterfaceC9106y interfaceC9106y = this.f40340ot;
        if (interfaceC9106y != null) {
            interfaceC9106y.mo34452a(vfVar);
        }
        String strM42632dt = vfVar.m42632dt();
        C9086a c9086aM42605vf = C9090dt.m42605vf(strM42632dt);
        if (c9086aM42605vf == null) {
            this.f40335jq = true;
            if (this.f40326c == null) {
                this.f40326c = new ArrayList();
            }
            this.f40326c.add(strM42632dt);
            return null;
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tMo42600vf = c9086aM42605vf.mo42600vf(this.f40346vf);
        if (abstractViewOnTouchListenerC8137tMo42600vf == null) {
            return null;
        }
        abstractViewOnTouchListenerC8137tMo42600vf.m36691mj(C7716a.m33684vf(vfVar.m42636vf(), this.f40325a));
        abstractViewOnTouchListenerC8137tMo42600vf.m36735y(strM42632dt);
        abstractViewOnTouchListenerC8137tMo42600vf.m36706t(vfVar.m42633i());
        abstractViewOnTouchListenerC8137tMo42600vf.m36720vf(vfVar);
        abstractViewOnTouchListenerC8137tMo42600vf.m36721vf(this.f40336ju);
        if (abstractViewOnTouchListenerC8137t instanceof C8138vf) {
            C8138vf c8138vf = (C8138vf) abstractViewOnTouchListenerC8137t;
            abstractViewOnTouchListenerC8137tMo42600vf.m36716vf(c8138vf);
            vfVarMo36741y = c8138vf.mo36741y();
        }
        Iterator<String> itKeys = vfVar.m42633i().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strM33684vf = C7716a.m33684vf(vfVar.m42633i().optString(next), this.f40325a);
            abstractViewOnTouchListenerC8137tMo42600vf.mo27549vf(next, strM33684vf);
            if (vfVarMo36741y != null) {
                vfVarMo36741y.mo36743vf(this.f40346vf, next, strM33684vf);
            }
        }
        if (abstractViewOnTouchListenerC8137tMo42600vf instanceof C8138vf) {
            List<C9092g.vf> listM42641w = vfVar.m42641w();
            if (listM42641w == null || listM42641w.size() <= 0) {
                if (TextUtils.equals(abstractViewOnTouchListenerC8137tMo42600vf.m36701r(), "RecyclerLayout") && (listM42615t = this.f40349z.m42615t()) != null && listM42615t.size() > 0) {
                    Iterator<C9092g.vf> it = listM42615t.iterator();
                    while (it.hasNext()) {
                        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42655a = m42655a(it.next(), abstractViewOnTouchListenerC8137tMo42600vf);
                        if (abstractViewOnTouchListenerC8137tM42655a != null && abstractViewOnTouchListenerC8137tM42655a.m36698po()) {
                            ((C8138vf) abstractViewOnTouchListenerC8137tMo42600vf).mo29939vf(abstractViewOnTouchListenerC8137tM42655a);
                        }
                    }
                }
                return abstractViewOnTouchListenerC8137tMo42600vf;
            }
            if (TextUtils.equals(abstractViewOnTouchListenerC8137tMo42600vf.m36701r(), "Swiper") && listM42641w.size() != 1) {
                C8826qa.m41125dt("UGTemplateEngine", "Swiper must be only one widget");
            }
            Iterator<C9092g.vf> it2 = listM42641w.iterator();
            while (it2.hasNext()) {
                AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42655a2 = m42655a(it2.next(), abstractViewOnTouchListenerC8137tMo42600vf);
                if (abstractViewOnTouchListenerC8137tM42655a2 != null && abstractViewOnTouchListenerC8137tM42655a2.m36698po()) {
                    ((C8138vf) abstractViewOnTouchListenerC8137tMo42600vf).mo29939vf(abstractViewOnTouchListenerC8137tM42655a2);
                }
            }
        }
        if (vfVarMo36741y != null) {
            abstractViewOnTouchListenerC8137tMo42600vf.mo36714vf(vfVarMo36741y.mo36742vf());
        }
        this.f40344t = abstractViewOnTouchListenerC8137tMo42600vf;
        return abstractViewOnTouchListenerC8137tMo42600vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m42664vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        List<AbstractViewOnTouchListenerC8137t<View>> listM36740mj;
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        C8138vf c8138vfM36679gn = abstractViewOnTouchListenerC8137t.m36679gn();
        if (c8138vfM36679gn != null) {
            C8138vf.vf vfVarMo36741y = c8138vfM36679gn.mo36741y();
            Iterator<String> itKeys = abstractViewOnTouchListenerC8137t.m36672e().keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strM33684vf = C7716a.m33684vf(abstractViewOnTouchListenerC8137t.m36672e().optString(next), this.f40325a);
                abstractViewOnTouchListenerC8137t.mo27549vf(next, strM33684vf);
                vfVarMo36741y.mo36743vf(this.f40346vf, next, strM33684vf);
            }
            abstractViewOnTouchListenerC8137t.mo36714vf(vfVarMo36741y.mo36742vf());
        }
        if (!(abstractViewOnTouchListenerC8137t instanceof C8138vf) || (listM36740mj = ((C8138vf) abstractViewOnTouchListenerC8137t).m36740mj()) == null || listM36740mj.size() <= 0) {
            return;
        }
        Iterator<AbstractViewOnTouchListenerC8137t<View>> it = listM36740mj.iterator();
        while (it.hasNext()) {
            m42664vf(it.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42657a(JSONObject jSONObject) {
        InterfaceC9088cp interfaceC9088cp = this.f40347w;
        if (interfaceC9088cp != null) {
            interfaceC9088cp.mo34487t();
        }
        this.f40325a = jSONObject;
        m42666vf(this.f40344t, jSONObject);
        m42653a(this.f40344t);
        if (this.f40347w != null) {
            C9100ot c9100ot = new C9100ot();
            c9100ot.m42681vf(0);
            c9100ot.m42682vf(this.f40344t);
            this.f40347w.mo34493vf(c9100ot);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42666vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, JSONObject jSONObject) {
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        if (abstractViewOnTouchListenerC8137t instanceof C8138vf) {
            abstractViewOnTouchListenerC8137t.mo29969vf(jSONObject);
            List<AbstractViewOnTouchListenerC8137t<View>> listM36740mj = ((C8138vf) abstractViewOnTouchListenerC8137t).m36740mj();
            if (listM36740mj == null || listM36740mj.size() <= 0) {
                return;
            }
            Iterator<AbstractViewOnTouchListenerC8137t<View>> it = listM36740mj.iterator();
            while (it.hasNext()) {
                m42666vf(it.next(), jSONObject);
            }
            return;
        }
        abstractViewOnTouchListenerC8137t.mo29969vf(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private void m42653a(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
        List<AbstractViewOnTouchListenerC8137t<View>> listM36740mj;
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        JSONObject jSONObjectM36672e = abstractViewOnTouchListenerC8137t.m36672e();
        Iterator<String> itKeys = jSONObjectM36672e.keys();
        C8138vf c8138vfM36679gn = abstractViewOnTouchListenerC8137t.m36679gn();
        C8138vf.vf vfVarMo36741y = c8138vfM36679gn != null ? c8138vfM36679gn.mo36741y() : null;
        m42654t(abstractViewOnTouchListenerC8137t);
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strM33684vf = C7716a.m33684vf(jSONObjectM36672e.optString(next), this.f40325a);
            abstractViewOnTouchListenerC8137t.mo27549vf(next, strM33684vf);
            if (vfVarMo36741y != null) {
                vfVarMo36741y.mo36743vf(this.f40346vf, next, strM33684vf);
            }
        }
        abstractViewOnTouchListenerC8137t.m36719vf(this.f40329dt);
        abstractViewOnTouchListenerC8137t.m36722vf(this.f40334i);
        abstractViewOnTouchListenerC8137t.m36717vf(this.f40339mj);
        C9107z c9107z = this.f40342pw;
        if (c9107z != null) {
            abstractViewOnTouchListenerC8137t.m36723vf(c9107z);
        }
        InterfaceC9105w interfaceC9105w = this.f40327cp;
        if (interfaceC9105w != null) {
            abstractViewOnTouchListenerC8137t.m36725vf(interfaceC9105w);
        }
        InterfaceC11088h interfaceC11088h = this.f40332g;
        if (interfaceC11088h != null) {
            abstractViewOnTouchListenerC8137t.m36727vf(interfaceC11088h);
        }
        InterfaceC11090ju interfaceC11090ju = this.f40331fo;
        if (interfaceC11090ju != null) {
            abstractViewOnTouchListenerC8137t.m36728vf(interfaceC11090ju);
        }
        if ((abstractViewOnTouchListenerC8137t instanceof C8138vf) && (listM36740mj = ((C8138vf) abstractViewOnTouchListenerC8137t).m36740mj()) != null && listM36740mj.size() > 0) {
            Iterator<AbstractViewOnTouchListenerC8137t<View>> it = listM36740mj.iterator();
            while (it.hasNext()) {
                m42653a(it.next());
            }
        }
        if (vfVarMo36741y != null) {
            abstractViewOnTouchListenerC8137t.mo36714vf(vfVarMo36741y.mo36742vf());
        }
        abstractViewOnTouchListenerC8137t.mo27545a();
    }

    /* JADX INFO: renamed from: t */
    private void m42654t(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        try {
            if (!abstractViewOnTouchListenerC8137t.m36690mg() || abstractViewOnTouchListenerC8137t.m36737yz() == null || abstractViewOnTouchListenerC8137t.m36737yz().m42634mj() == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("i18n", abstractViewOnTouchListenerC8137t.m36737yz().m42634mj());
            this.f40325a.put("xNode", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42668vf(InterfaceC9091fo interfaceC9091fo) {
        this.f40329dt = interfaceC9091fo;
    }

    /* JADX INFO: renamed from: vf */
    public void m42669vf(InterfaceC9095jq interfaceC9095jq) {
        InterfaceC7056vf interfaceC7056vfM29961i = C7247i.m29957vf().m29961i();
        if (interfaceC7056vfM29961i == null) {
            this.f40334i = interfaceC9095jq;
            return;
        }
        AbstractC7055a abstractC7055aMo27542vf = interfaceC7056vfM29961i.mo27542vf(interfaceC9095jq);
        if (abstractC7055aMo27542vf == null) {
            this.f40334i = interfaceC9095jq;
            return;
        }
        abstractC7055aMo27542vf.m27539vf(this.f40333h);
        abstractC7055aMo27542vf.m27540vf(this.f40338lg);
        abstractC7055aMo27542vf.m27534a(this.f40343qa);
        C9092g c9092g = this.f40349z;
        if (c9092g != null) {
            abstractC7055aMo27542vf.m27538vf(c9092g.m42612a());
        }
        this.f40334i = abstractC7055aMo27542vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m42667vf(InterfaceC9087c interfaceC9087c) {
        this.f40339mj = interfaceC9087c;
    }

    /* JADX INFO: renamed from: vf */
    public void m42665vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, Object... objArr) {
        List<AbstractViewOnTouchListenerC8137t<View>> listM36740mj;
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        abstractViewOnTouchListenerC8137t.m36729vf(str, objArr);
        if (!(abstractViewOnTouchListenerC8137t instanceof C8138vf) || (listM36740mj = ((C8138vf) abstractViewOnTouchListenerC8137t).m36740mj()) == null || listM36740mj.isEmpty()) {
            return;
        }
        Iterator<AbstractViewOnTouchListenerC8137t<View>> it = listM36740mj.iterator();
        while (it.hasNext()) {
            m42665vf(it.next(), str, objArr);
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m42675vf() {
        return this.f40335jq;
    }

    /* JADX INFO: renamed from: a */
    public List<String> m42656a() {
        return this.f40326c;
    }

    /* JADX INFO: renamed from: t */
    public boolean m42658t() {
        return this.f40345tn;
    }

    /* JADX INFO: renamed from: vf */
    public void m42671vf(InterfaceC9106y interfaceC9106y) {
        this.f40340ot = interfaceC9106y;
    }

    /* JADX INFO: renamed from: vf */
    public void m42670vf(InterfaceC9105w interfaceC9105w) {
        this.f40327cp = interfaceC9105w;
    }

    /* JADX INFO: renamed from: vf */
    public void m42672vf(InterfaceC11088h interfaceC11088h) {
        this.f40332g = interfaceC11088h;
    }

    /* JADX INFO: renamed from: vf */
    public void m42673vf(InterfaceC11090ju interfaceC11090ju) {
        this.f40331fo = interfaceC11090ju;
    }
}
