package com.byazt.p629rj;

import android.content.Context;
import com.byazt.p254ad.C6961a;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p589pn.C9501vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p700uj.AbstractC10220a;
import com.byazt.p700uj.C10221dt;
import com.byazt.p700uj.C10222i;
import com.byazt.p700uj.C10223mj;
import com.byazt.p700uj.C10225vf;
import com.byazt.p700uj.C10226w;
import com.byazt.p700uj.C10227y;
import com.byazt.p755wv.C10558a;
import com.byazt.p755wv.C10559vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.rj.dt */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1001, 71})
public class C9765dt implements InterfaceC9766i {

    /* JADX INFO: renamed from: a */
    public C10226w f43944a;

    /* JADX INFO: renamed from: dt */
    public C10223mj f43945dt;

    /* JADX INFO: renamed from: fo */
    public C9501vf f43946fo;

    /* JADX INFO: renamed from: g */
    public C9501vf f43947g;

    /* JADX INFO: renamed from: h */
    public List<AbstractC10220a> f43948h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public C10225vf f43949i;

    /* JADX INFO: renamed from: ju */
    public InterfaceC7877i f43950ju;

    /* JADX INFO: renamed from: l */
    public C9501vf f43951l;

    /* JADX INFO: renamed from: mj */
    public C9501vf f43952mj;

    /* JADX INFO: renamed from: t */
    public C10222i f43953t;

    /* JADX INFO: renamed from: vf */
    public C10221dt f43954vf;

    /* JADX INFO: renamed from: w */
    public C10227y f43955w;

    /* JADX INFO: renamed from: y */
    public C9501vf f43956y;

    /* JADX INFO: renamed from: z */
    public C9501vf f43957z;

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public int mo47079vf() {
        return 0;
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7873a> mo47081vf(int i, InterfaceC7873a interfaceC7873a, boolean z, String str) {
        return null;
    }

    public C9765dt(InterfaceC7877i interfaceC7877i) {
        this.f43950ju = interfaceC7877i;
        Context context = interfaceC7877i.getContext();
        if (C10559vf.m51617vf(interfaceC7877i)) {
            C9501vf c9501vfMo34791mj = this.f43950ju.mo34791mj();
            this.f43952mj = c9501vfMo34791mj;
            C10221dt c10221dt = new C10221dt(context, c9501vfMo34791mj, this.f43950ju);
            this.f43954vf = c10221dt;
            this.f43948h.add(c10221dt);
        }
        if (C10559vf.m51614i(interfaceC7877i)) {
            if (this.f43950ju.mo34793vf() != null) {
                this.f43947g = this.f43950ju.mo34793vf();
            } else {
                this.f43947g = this.f43950ju.mo34797y();
            }
            C10222i c10222i = new C10222i(context, this.f43947g, this.f43950ju);
            this.f43953t = c10222i;
            this.f43948h.add(c10222i);
        }
        if (C10559vf.m51612a(interfaceC7877i)) {
            C9501vf c9501vfMo34797y = this.f43950ju.mo34797y();
            this.f43956y = c9501vfMo34797y;
            C10226w c10226w = new C10226w(context, c9501vfMo34797y, this.f43950ju);
            this.f43944a = c10226w;
            this.f43948h.add(c10226w);
        }
        if (C10559vf.m51615t(interfaceC7877i)) {
            C9501vf c9501vfMo34797y2 = this.f43950ju.mo34797y();
            this.f43946fo = c9501vfMo34797y2;
            C10223mj c10223mj = new C10223mj(context, c9501vfMo34797y2, this.f43950ju);
            this.f43945dt = c10223mj;
            this.f43948h.add(c10223mj);
        }
        if (C10559vf.m51613dt(interfaceC7877i)) {
            C9501vf c9501vfMo34787g = this.f43950ju.mo34787g();
            this.f43957z = c9501vfMo34787g;
            C10225vf c10225vf = new C10225vf(context, c9501vfMo34787g, this.f43950ju);
            this.f43949i = c10225vf;
            this.f43948h.add(c10225vf);
        }
        if (C10559vf.m51618w(interfaceC7877i)) {
            C9501vf c9501vfMo34796w = this.f43950ju.mo34796w();
            this.f43951l = c9501vfMo34796w;
            C10227y c10227y = new C10227y(context, c9501vfMo34796w, this.f43950ju);
            this.f43955w = c10227y;
            this.f43948h.add(c10227y);
        }
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public void mo47084vf(InterfaceC7873a interfaceC7873a, int i, boolean z) {
        if (interfaceC7873a == null) {
            return;
        }
        try {
            interfaceC7873a.mo34743a(System.currentTimeMillis());
            Iterator<AbstractC10220a> it = this.f43948h.iterator();
            while (it.hasNext()) {
                it.next().m49891a(interfaceC7873a);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            C6961a.m26520vf(C10558a.f48140vf.m30936vf(), 1, this.f43950ju);
        }
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public C9764a mo47080vf(int i, List<InterfaceC7873a> list, int i2) {
        Iterator<AbstractC10220a> it = this.f43948h.iterator();
        C9764a c9764aM49895vf = null;
        while (it.hasNext()) {
            c9764aM49895vf = it.next().m49895vf(i, list);
            if (c9764aM49895vf.m47077vf()) {
                break;
            }
        }
        return c9764aM49895vf;
    }

    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7873a> m47083vf(InterfaceC7873a interfaceC7873a, int i, int i2, boolean z) {
        Iterator<AbstractC10220a> it = this.f43948h.iterator();
        while (it.hasNext()) {
            List<InterfaceC7873a> listM49897vf = it.next().m49897vf(i2, i, interfaceC7873a, z);
            if (listM49897vf != null && listM49897vf.size() != 0) {
                return listM49897vf;
            }
        }
        return null;
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7873a> mo47082vf(int i, InterfaceC7873a interfaceC7873a, boolean z, List<String> list) {
        Iterator<AbstractC10220a> it = this.f43948h.iterator();
        while (it.hasNext()) {
            List<InterfaceC7873a> listM47086vf = it.next().m47086vf(i, interfaceC7873a, z, list, "db");
            if (listM47086vf != null && listM47086vf.size() != 0) {
                return listM47086vf;
            }
        }
        return null;
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public boolean mo47085vf(int i, String str, InterfaceC7873a interfaceC7873a) {
        Iterator<AbstractC10220a> it = this.f43948h.iterator();
        while (it.hasNext()) {
            if (it.next().m47087vf(i, str, interfaceC7873a)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: a */
    public int mo47078a() {
        int size = this.f43948h.size();
        int iM49894i = 0;
        for (int i = 0; i < size; i++) {
            iM49894i += this.f43948h.get(i).m49894i();
        }
        return iM49894i;
    }
}
