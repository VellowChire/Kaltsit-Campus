package com.byazt.rok;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p537nb.C9092g;
import com.byazt.p664sv.C10051i;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rok.C9790i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rok.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1021, 80})
public class C9793w extends C8138vf<RecyclerView> {

    /* JADX INFO: renamed from: fk */
    public Map<Integer, C9092g.vf> f44055fk;

    /* JADX INFO: renamed from: fy */
    public C9790i.t f44056fy;

    /* JADX INFO: renamed from: gm */
    public InterfaceC9789dt f44057gm;

    /* JADX INFO: renamed from: lz */
    public RecyclerView.AbstractC10029g f44058lz;

    /* JADX INFO: renamed from: st */
    public List<C9791t> f44059st;

    /* JADX INFO: renamed from: ud */
    public a f44060ud;

    /* JADX INFO: renamed from: wm */
    public C9790i f44061wm;

    /* JADX INFO: renamed from: com.byazt.rok.w$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo47225vf();

        /* JADX INFO: renamed from: vf */
        void mo47226vf(int i, int i2);

        /* JADX INFO: renamed from: vf */
        void mo47227vf(int i, View view, C9791t c9791t);

        /* JADX INFO: renamed from: vf */
        void mo47228vf(RecyclerView recyclerView, int i);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo36714vf(ViewGroup.LayoutParams layoutParams) {
    }

    @Override // com.byazt.p413hl.C8138vf
    /* JADX INFO: renamed from: y */
    public C8138vf.vf mo36741y() {
        return null;
    }

    public C9793w(Context context) {
        super(context);
        this.f44055fk = new HashMap();
    }

    /* JADX INFO: renamed from: vf */
    public void m47221vf(InterfaceC9789dt interfaceC9789dt) {
        this.f44057gm = interfaceC9789dt;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public View mo29260vf() {
        return new RecyclerView(this.f35222a);
    }

    @Override // com.byazt.p413hl.C8138vf, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        C9790i c9790i = new C9790i(this.f35222a);
        this.f44061wm = c9790i;
        c9790i.m47191vf(this.f35290ox);
        this.f44061wm.m47192vf(this.f35324wh);
        this.f44061wm.m47190vf(this.f35247fc);
        this.f44061wm.m47193vf(this.f44057gm);
        this.f44061wm.m47195vf(this.f44056fy);
        this.f44061wm.m47199vf(this.f44055fk);
        this.f44061wm.m47198vf(this.f44059st);
        ((RecyclerView) this.f35261i).setLayoutManager(this.f44058lz);
        ((RecyclerView) this.f35261i).setAdapter(this.f44061wm);
        ((RecyclerView) this.f35261i).m48463vf((RecyclerView.AbstractC10044y) new vf((int) C7798y.m34335vf(this.f35222a, 10.0f)));
        ((RecyclerView) this.f35261i).m48460vf((RecyclerView.AbstractC10030h) new AbstractC9788a(new C9792vf()) { // from class: com.byazt.rok.w.1
            @Override // com.byazt.rok.AbstractC9788a
            /* JADX INFO: renamed from: vf */
            public void mo47181vf(int i, int i2) {
                if (C9793w.this.f44060ud != null) {
                    C9793w.this.f44060ud.mo47226vf(i, i2);
                }
            }

            @Override // com.byazt.rok.AbstractC9788a
            /* JADX INFO: renamed from: vf */
            public void mo47182vf(int i, View view) {
                if (C9793w.this.f44060ud == null || i < 0 || C9793w.this.f44059st == null || i >= C9793w.this.f44059st.size()) {
                    return;
                }
                C9793w.this.f44060ud.mo47227vf(i, view, (C9791t) C9793w.this.f44059st.get(i));
            }

            @Override // com.byazt.rok.AbstractC9788a
            /* JADX INFO: renamed from: a */
            public void mo47179a(RecyclerView recyclerView, int i) {
                if (C9793w.this.f44060ud != null) {
                    C9793w.this.f44060ud.mo47228vf(recyclerView, i);
                }
            }

            @Override // com.byazt.rok.AbstractC9788a
            /* JADX INFO: renamed from: vf */
            public void mo47180vf() {
                if (C9793w.this.f44060ud != null) {
                    C9793w.this.f44060ud.mo47225vf();
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m47223vf(a aVar) {
        this.f44060ud = aVar;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo29969vf(JSONObject jSONObject) {
        super.mo29969vf(jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m47224vf(List<C9791t> list) {
        this.f44059st = list;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* JADX INFO: renamed from: a */
    public void m47219a(List<C9791t> list) {
        if (this.f44061wm == null || list == null || list.isEmpty()) {
            return;
        }
        if (this.f44059st == null) {
            this.f44059st = new ArrayList();
        }
        int size = this.f44059st.size();
        this.f44059st.addAll(list);
        this.f44061wm.m47198vf(list);
        this.f44061wm.m48762vf(size, this.f44059st.size());
    }

    /* JADX INFO: renamed from: vf */
    public void m47220vf(int i, Object obj) {
        C9790i c9790i = this.f44061wm;
        if (c9790i != null) {
            c9790i.m47197vf(obj);
            this.f44061wm.m48763vf(i, obj);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47222vf(C9790i.dt dtVar) {
        this.f44061wm.m47194vf(dtVar);
    }

    @Override // com.byazt.p413hl.C8138vf
    /* JADX INFO: renamed from: vf */
    public void mo29939vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        ((C8138vf) this).f35347vf.add(abstractViewOnTouchListenerC8137t);
        if (abstractViewOnTouchListenerC8137t.m36693n() != null) {
            this.f44055fk.put(Integer.valueOf(abstractViewOnTouchListenerC8137t.m36693n().hashCode()), abstractViewOnTouchListenerC8137t.m36737yz());
        }
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        if (str.equals("layoutType") && !TextUtils.equals("grid", str2)) {
            this.f44058lz = new C10051i(this.f35222a);
        }
    }

    @Override // com.byazt.p413hl.C8138vf
    /* JADX INFO: renamed from: vf */
    public void mo29940vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, ViewGroup.LayoutParams layoutParams) {
        ((C8138vf) this).f35347vf.add(abstractViewOnTouchListenerC8137t);
        this.f44055fk.put(Integer.valueOf(abstractViewOnTouchListenerC8137t.m36693n().hashCode()), abstractViewOnTouchListenerC8137t.m36737yz());
    }

    /* JADX INFO: renamed from: com.byazt.rok.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1021, 480})
    public static class vf extends RecyclerView.AbstractC10044y implements C9790i.vf {

        /* JADX INFO: renamed from: vf */
        public int f44063vf;

        @Override // com.byazt.rok.C9790i.vf
        /* JADX INFO: renamed from: P_ */
        public void mo47202P_() {
        }

        @Override // com.byazt.rok.C9790i.vf
        /* JADX INFO: renamed from: Q_ */
        public void mo47203Q_() {
        }

        @Override // com.byazt.rok.C9790i.vf
        /* JADX INFO: renamed from: t */
        public View mo47204t() {
            return null;
        }

        public vf(int i) {
            this.f44063vf = i;
        }

        @Override // com.byazt.p664sv.RecyclerView.AbstractC10044y
        /* JADX INFO: renamed from: vf */
        public void mo47229vf(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C10024c c10024c) {
            super.mo47229vf(rect, view, recyclerView, c10024c);
            int i = this.f44063vf;
            rect.left = i;
            rect.right = i;
            rect.bottom = i;
            if (recyclerView.m48473w(view) == 0) {
                rect.top = this.f44063vf;
            }
        }
    }
}
