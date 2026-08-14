package com.byazt.rok;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p357ew.C7716a;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p537nb.C9092g;
import com.byazt.p537nb.C9098lg;
import com.byazt.p537nb.InterfaceC9087c;
import com.byazt.p537nb.InterfaceC9091fo;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rok.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1021, 73})
public class C9790i extends RecyclerView.AbstractC10042vf<RecyclerView.AbstractC10038p> {

    /* JADX INFO: renamed from: a */
    public Map<Integer, C9092g.vf> f44033a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC9789dt f44034dt;

    /* JADX INFO: renamed from: fo */
    public InterfaceC9095jq f44035fo;

    /* JADX INFO: renamed from: g */
    public InterfaceC9091fo f44036g;

    /* JADX INFO: renamed from: i */
    public t f44037i;

    /* JADX INFO: renamed from: mj */
    public dt f44038mj;

    /* JADX INFO: renamed from: t */
    public Context f44039t;

    /* JADX INFO: renamed from: vf */
    public List<C9791t> f44040vf;

    /* JADX INFO: renamed from: w */
    public Object f44041w;

    /* JADX INFO: renamed from: y */
    public boolean f44042y = true;

    /* JADX INFO: renamed from: z */
    public InterfaceC9087c f44043z;

    /* JADX INFO: renamed from: com.byazt.rok.i$dt */
    public interface dt {
        /* JADX INFO: renamed from: vf */
        void mo47201vf(RecyclerView.AbstractC10038p abstractC10038p, int i);
    }

    /* JADX INFO: renamed from: com.byazt.rok.i$t */
    public interface t {
    }

    /* JADX INFO: renamed from: com.byazt.rok.i$vf */
    public interface vf {
        /* JADX INFO: renamed from: P_ */
        void mo47202P_();

        /* JADX INFO: renamed from: Q_ */
        void mo47203Q_();

        /* JADX INFO: renamed from: t */
        View mo47204t();
    }

    public C9790i(Context context) {
        this.f44039t = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m47199vf(Map<Integer, C9092g.vf> map) {
        this.f44033a = map;
    }

    /* JADX INFO: renamed from: vf */
    public void m47198vf(List<C9791t> list) {
        if (this.f44040vf == null) {
            this.f44040vf = new ArrayList();
        }
        this.f44040vf.addAll(list);
    }

    /* JADX INFO: renamed from: vf */
    public void m47193vf(InterfaceC9789dt interfaceC9789dt) {
        this.f44034dt = interfaceC9789dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m47191vf(InterfaceC9091fo interfaceC9091fo) {
        this.f44036g = interfaceC9091fo;
    }

    /* JADX INFO: renamed from: vf */
    public void m47192vf(InterfaceC9095jq interfaceC9095jq) {
        this.f44035fo = interfaceC9095jq;
    }

    /* JADX INFO: renamed from: vf */
    public void m47190vf(InterfaceC9087c interfaceC9087c) {
        this.f44043z = interfaceC9087c;
    }

    /* JADX INFO: renamed from: vf */
    public void m47195vf(t tVar) {
        this.f44037i = tVar;
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10042vf
    /* JADX INFO: renamed from: vf */
    public RecyclerView.AbstractC10038p mo43766vf(ViewGroup viewGroup, int i2) {
        C9092g.vf vfVar = this.f44033a.get(Integer.valueOf(i2));
        C9098lg c9098lg = new C9098lg(this.f44039t);
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42659vf = c9098lg.m42659vf(vfVar);
        c9098lg.m42664vf(abstractViewOnTouchListenerC8137tM42659vf);
        if (abstractViewOnTouchListenerC8137tM42659vf != null) {
            abstractViewOnTouchListenerC8137tM42659vf.mo36714vf(new ViewGroup.LayoutParams(abstractViewOnTouchListenerC8137tM42659vf.m36702s(), abstractViewOnTouchListenerC8137tM42659vf.m36734xj()));
            i iVar = new i(abstractViewOnTouchListenerC8137tM42659vf.m36677g());
            iVar.m47206vf((AbstractViewOnTouchListenerC8137t) abstractViewOnTouchListenerC8137tM42659vf);
            iVar.m47207vf(c9098lg);
            return iVar;
        }
        return new a(new View(this.f44039t));
    }

    /* JADX INFO: renamed from: vf */
    public void m47194vf(dt dtVar) {
        this.f44038mj = dtVar;
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10042vf
    /* JADX INFO: renamed from: vf */
    public int mo47188vf(int i2) {
        return this.f44040vf.get(i2).m47208a();
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10042vf
    /* JADX INFO: renamed from: vf */
    public void mo47196vf(RecyclerView.AbstractC10038p abstractC10038p, int i2, List<Object> list) {
        dt dtVar;
        if (list == null || list.isEmpty()) {
            mo43770vf(abstractC10038p, i2);
            return;
        }
        for (Object obj : list) {
            if (obj != null && this.f44041w != null && TextUtils.equals(obj.toString(), this.f44041w.toString()) && (dtVar = this.f44038mj) != null) {
                dtVar.mo47201vf(abstractC10038p, i2);
            }
        }
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10042vf
    /* JADX INFO: renamed from: vf */
    public void mo43770vf(RecyclerView.AbstractC10038p abstractC10038p, int i2) {
        C9791t c9791t;
        InterfaceC9789dt interfaceC9789dt;
        if (abstractC10038p == null || (c9791t = this.f44040vf.get(i2)) == null || !(abstractC10038p instanceof i)) {
            return;
        }
        JSONObject jSONObjectM47209vf = c9791t.m47209vf();
        i iVar = (i) abstractC10038p;
        iVar.f44045cz.mo36714vf(new ViewGroup.LayoutParams(iVar.f44045cz.m36702s(), iVar.f44045cz.m36734xj()));
        m47200vf(jSONObjectM47209vf, iVar.m47205td());
        m47189vf(this.f44039t, jSONObjectM47209vf, iVar.m47205td());
        if (i2 == 0 && (interfaceC9789dt = this.f44034dt) != null && this.f44042y) {
            this.f44042y = false;
            interfaceC9789dt.mo47186vf(iVar.f44045cz);
        }
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10042vf
    /* JADX INFO: renamed from: vf */
    public int mo43765vf() {
        return this.f44040vf.size();
    }

    /* JADX INFO: renamed from: vf */
    public void m47197vf(Object obj) {
        this.f44041w = obj;
    }

    /* JADX INFO: renamed from: com.byazt.rok.i$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 1021, 842})
    public class a extends RecyclerView.AbstractC10038p {
        public a(View view) {
            super(view);
        }
    }

    /* JADX INFO: renamed from: com.byazt.rok.i$i */
    @InterfaceC10114vf(m49241vf = {0, 1, 1021, 1022})
    public class i extends RecyclerView.AbstractC10038p implements vf {

        /* JADX INFO: renamed from: cz */
        public AbstractViewOnTouchListenerC8137t f44045cz;

        /* JADX INFO: renamed from: jq */
        public C9098lg f44046jq;

        public i(View view) {
            super(view);
        }

        /* JADX INFO: renamed from: vf */
        public void m47206vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
            this.f44045cz = abstractViewOnTouchListenerC8137t;
        }

        /* JADX INFO: renamed from: vf */
        public void m47207vf(C9098lg c9098lg) {
            this.f44046jq = c9098lg;
        }

        /* JADX INFO: renamed from: td */
        public AbstractViewOnTouchListenerC8137t m47205td() {
            return this.f44045cz;
        }

        @Override // com.byazt.rok.C9790i.vf
        /* JADX INFO: renamed from: P_ */
        public void mo47202P_() {
            if (C9790i.this.f44034dt != null) {
                C9790i.this.f44034dt.mo47185a(this.f44045cz);
            }
        }

        @Override // com.byazt.rok.C9790i.vf
        /* JADX INFO: renamed from: Q_ */
        public void mo47203Q_() {
            if (C9790i.this.f44034dt != null) {
                C9790i.this.f44034dt.mo47186vf(this.f44045cz);
            }
        }

        @Override // com.byazt.rok.C9790i.vf
        /* JADX INFO: renamed from: t */
        public View mo47204t() {
            return this.f44045cz.m36677g();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47200vf(JSONObject jSONObject, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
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
                m47200vf(jSONObject, it.next());
            }
            return;
        }
        abstractViewOnTouchListenerC8137t.mo29969vf(jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m47189vf(Context context, JSONObject jSONObject, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        if (abstractViewOnTouchListenerC8137t instanceof C8138vf) {
            abstractViewOnTouchListenerC8137t.m36719vf(this.f44036g);
            abstractViewOnTouchListenerC8137t.m36722vf(this.f44035fo);
            abstractViewOnTouchListenerC8137t.m36663a(true);
            abstractViewOnTouchListenerC8137t.mo27545a();
            List<AbstractViewOnTouchListenerC8137t<View>> listM36740mj = ((C8138vf) abstractViewOnTouchListenerC8137t).m36740mj();
            if (listM36740mj == null || listM36740mj.size() <= 0) {
                return;
            }
            Iterator<AbstractViewOnTouchListenerC8137t<View>> it = listM36740mj.iterator();
            while (it.hasNext()) {
                m47189vf(context, jSONObject, it.next());
            }
            return;
        }
        JSONObject jSONObjectM36672e = abstractViewOnTouchListenerC8137t.m36672e();
        Iterator<String> itKeys = jSONObjectM36672e.keys();
        C8138vf c8138vfM36679gn = abstractViewOnTouchListenerC8137t.m36679gn();
        C8138vf.vf vfVarMo36741y = c8138vfM36679gn != null ? c8138vfM36679gn.mo36741y() : null;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strM33684vf = C7716a.m33684vf(jSONObjectM36672e.optString(next), jSONObject);
            abstractViewOnTouchListenerC8137t.mo27549vf(next, strM33684vf);
            abstractViewOnTouchListenerC8137t.m36719vf(this.f44036g);
            abstractViewOnTouchListenerC8137t.m36722vf(this.f44035fo);
            if (vfVarMo36741y != null) {
                vfVarMo36741y.mo36743vf(context, next, strM33684vf);
            }
        }
        abstractViewOnTouchListenerC8137t.m36663a(true);
        abstractViewOnTouchListenerC8137t.mo27545a();
    }
}
