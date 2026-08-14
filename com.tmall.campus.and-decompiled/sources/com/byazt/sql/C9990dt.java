package com.byazt.sql;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p271az.C7088k;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p468js.C8571mj;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9416vf;
import com.byazt.p635rq.C9834a;
import com.byazt.p662ss.AbstractC10005vf;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rok.C9790i;
import com.byazt.rok.C9791t;
import com.byazt.rok.C9793w;
import com.byazt.vdc.C10319a;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sql.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1668, 71})
public class C9990dt extends AbstractC10005vf {

    /* JADX INFO: renamed from: cp */
    public List<C9791t> f44947cp;

    /* JADX INFO: renamed from: e */
    public boolean f44948e;

    /* JADX INFO: renamed from: p */
    public int f44949p;

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: a */
    public int mo30474a() {
        return 0;
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: a */
    public void mo30475a(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: dt */
    public void mo30476dt() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: dt */
    public void mo30477dt(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: fo */
    public void mo30478fo() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: g */
    public void mo30479g() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: i */
    public void mo30480i() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: i */
    public void mo30481i(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: mj */
    public void mo30482mj() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    public void setPauseFromExpressView(boolean z) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: t */
    public int mo30483t() {
        return 0;
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: t */
    public void mo30484t(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public long mo30485vf() {
        return 0L;
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30486vf(float f) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30487vf(float f, float f2, float f3, float f4, int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30488vf(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30489vf(int i, String str) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30490vf(C7088k c7088k) {
    }

    @Override // com.byazt.p662ss.InterfaceC10001dt
    /* JADX INFO: renamed from: vf */
    public void mo48224vf(RecyclerView recyclerView, int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30491vf(boolean z) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: w */
    public void mo30492w() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: y */
    public void mo30493y() {
    }

    public C9990dt(Context context, ViewGroup viewGroup, C8571mj c8571mj, C7088k c7088k, String str, int i) {
        super(context, viewGroup, c8571mj, c7088k, str, i);
    }

    @Override // com.byazt.p662ss.AbstractC10005vf
    /* JADX INFO: renamed from: z */
    public List<C9791t> mo48228z() {
        this.f44947cp = new ArrayList();
        JSONObject jSONObjectM28288ll = this.f45011i.m28288ll();
        this.f44947cp.add(0, new C9791t(jSONObjectM28288ll, -1221270899));
        this.f44947cp.add(new C9791t(jSONObjectM28288ll, -2134548432));
        return this.f44947cp;
    }

    /* JADX INFO: renamed from: w */
    public void m48233w(int i) {
        this.f44949p = i;
        if (i < 0) {
            return;
        }
        final String str = String.format("浏览%d秒可领金币", Integer.valueOf(i));
        if (this.f45016mj instanceof C9793w) {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.sql.dt.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C9990dt.this.f45016mj != null) {
                        try {
                            RecyclerView recyclerView = (RecyclerView) ((C9793w) C9990dt.this.f45016mj).mo29260vf();
                            if (recyclerView.getScrollState() != 0 || recyclerView.m48427h()) {
                                return;
                            }
                            ((C9793w) C9990dt.this.f45016mj).m47220vf(0, ProtocolConst.VAL_POSITION_HEADER);
                        } catch (Exception unused) {
                        }
                    }
                }
            });
            ((C9793w) this.f45016mj).m47222vf(new C9790i.dt() { // from class: com.byazt.sql.dt.2
                @Override // com.byazt.rok.C9790i.dt
                /* JADX INFO: renamed from: vf */
                public void mo47201vf(RecyclerView.AbstractC10038p abstractC10038p, int i2) {
                    AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36670dt = ((C9790i.i) abstractC10038p).m47205td().m36670dt("count_down");
                    if (abstractViewOnTouchListenerC8137tM36670dt instanceof C9834a) {
                        ((C9834a) abstractViewOnTouchListenerC8137tM36670dt).m47247l(str);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p662ss.InterfaceC10001dt
    /* JADX INFO: renamed from: dt */
    public void mo48213dt(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
        m48312vf(abstractViewOnTouchListenerC8137t);
    }

    @Override // com.byazt.p662ss.InterfaceC10001dt
    /* JADX INFO: renamed from: vf */
    public void mo48222vf(int i, int i2) {
        if (i2 > 0) {
            this.f45008fo.set(1);
        }
    }

    @Override // com.byazt.p662ss.InterfaceC10001dt
    /* JADX INFO: renamed from: vf */
    public void mo48223vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, int i, View view, C9791t c9791t) {
        if (c9791t == null || c9791t.m47209vf() == null) {
            return;
        }
        int iHashCode = c9791t.m47209vf().hashCode();
        if (this.f45027z.get(Integer.valueOf(iHashCode)) != null && this.f45027z.containsKey(Integer.valueOf(iHashCode)) && this.f45027z.get(Integer.valueOf(iHashCode)).booleanValue()) {
            return;
        }
        m48317vf(c9791t.m47209vf());
        this.f45027z.put(Integer.valueOf(iHashCode), Boolean.TRUE);
    }

    @Override // com.byazt.p662ss.InterfaceC10001dt
    /* JADX INFO: renamed from: i */
    public void mo48214i(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        if (this.f44949p <= 0 && !this.f44948e && TextUtils.equals(abstractViewOnTouchListenerC8137t.m36693n(), ProtocolConst.VAL_POSITION_HEADER)) {
            m48233w(0);
            this.f44948e = true;
        }
        JSONObject jSONObjectM36676fo = abstractViewOnTouchListenerC8137t.m36676fo();
        if (jSONObjectM36676fo == null) {
            return;
        }
        InterfaceC9095jq.vf vfVarM36670dt = abstractViewOnTouchListenerC8137t.m36670dt("video_".concat(String.valueOf(jSONObjectM36676fo.optInt("image_mode"))));
        if (vfVarM36670dt instanceof C10319a) {
            C10319a c10319a = (C10319a) vfVarM36670dt;
            c10319a.m50422vf(this.f45013ju);
            c10319a.m50413au();
        }
    }

    @Override // com.byazt.p662ss.InterfaceC10001dt
    /* JADX INFO: renamed from: w */
    public void mo48227w(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
        JSONObject jSONObjectM36676fo;
        if (abstractViewOnTouchListenerC8137t == null || (jSONObjectM36676fo = abstractViewOnTouchListenerC8137t.m36676fo()) == null) {
            return;
        }
        InterfaceC9095jq.vf vfVarM36670dt = abstractViewOnTouchListenerC8137t.m36670dt("video_".concat(String.valueOf(jSONObjectM36676fo.optInt("image_mode"))));
        if (vfVarM36670dt instanceof C10319a) {
            ((C10319a) vfVarM36670dt).m50420tc();
        }
    }

    @Override // com.byazt.p662ss.InterfaceC10004t
    /* JADX INFO: renamed from: t */
    public void mo48219t(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        C7088k c7088kM44827vf;
        if (abstractViewOnTouchListenerC8137t == null || (c7088kM44827vf = C9416vf.m44827vf(abstractViewOnTouchListenerC8137t.m36676fo())) == null) {
            return;
        }
        m48311vf(c7088kM44827vf, abstractViewOnTouchListenerC8137t);
    }
}
