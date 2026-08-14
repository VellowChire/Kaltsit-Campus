package com.byazt.p629rj;

import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p449iw.AbstractC8466vf;
import com.byazt.p449iw.C8461a;
import com.byazt.p449iw.C8462dt;
import com.byazt.p449iw.C8463i;
import com.byazt.p449iw.C8464mj;
import com.byazt.p449iw.C8465t;
import com.byazt.p449iw.C8467w;
import com.byazt.p589pn.C9501vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p755wv.C10559vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

/* JADX INFO: renamed from: com.byazt.rj.w */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1001, 80})
public class C9769w implements InterfaceC9766i {

    /* JADX INFO: renamed from: vf */
    public List<AbstractC8466vf> f43963vf = new ArrayList();

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: a */
    public int mo47078a() {
        return 0;
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7873a> mo47081vf(int i, InterfaceC7873a interfaceC7873a, boolean z, String str) {
        return null;
    }

    public C9769w(Queue<String> queue, InterfaceC7877i interfaceC7877i) {
        C9501vf c9501vfMo34797y;
        if (C10559vf.m51617vf(interfaceC7877i)) {
            this.f43963vf.add(new C8465t(interfaceC7877i.mo34791mj(), queue, interfaceC7877i));
        }
        if (C10559vf.m51614i(interfaceC7877i)) {
            if (interfaceC7877i.mo34793vf() != null) {
                c9501vfMo34797y = interfaceC7877i.mo34793vf();
            } else {
                c9501vfMo34797y = interfaceC7877i.mo34797y();
            }
            this.f43963vf.add(new C8462dt(c9501vfMo34797y, queue, interfaceC7877i));
        }
        if (C10559vf.m51612a(interfaceC7877i)) {
            this.f43963vf.add(new C8463i(interfaceC7877i.mo34797y(), queue, interfaceC7877i));
        }
        if (C10559vf.m51615t(interfaceC7877i)) {
            this.f43963vf.add(new C8467w(interfaceC7877i.mo34797y(), queue, interfaceC7877i));
        }
        if (C10559vf.m51613dt(interfaceC7877i)) {
            this.f43963vf.add(new C8461a(interfaceC7877i.mo34787g(), queue, interfaceC7877i));
        }
        if (C10559vf.m51618w(interfaceC7877i)) {
            this.f43963vf.add(new C8464mj(interfaceC7877i.mo34796w(), queue, interfaceC7877i));
        }
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public void mo47084vf(InterfaceC7873a interfaceC7873a, int i, boolean z) {
        Iterator<AbstractC8466vf> it = this.f43963vf.iterator();
        while (it.hasNext()) {
            it.next().m38746a(interfaceC7873a);
        }
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public C9764a mo47080vf(int i, List<InterfaceC7873a> list, int i2) {
        Iterator<AbstractC8466vf> it = this.f43963vf.iterator();
        C9764a c9764aM38749vf = null;
        while (it.hasNext()) {
            c9764aM38749vf = it.next().m38749vf(i, list, i2);
            if (c9764aM38749vf.m47077vf()) {
                break;
            }
        }
        return c9764aM38749vf;
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7873a> mo47082vf(int i, InterfaceC7873a interfaceC7873a, boolean z, List<String> list) {
        Iterator<AbstractC8466vf> it = this.f43963vf.iterator();
        while (it.hasNext()) {
            List<InterfaceC7873a> listM47086vf = it.next().m47086vf(i, interfaceC7873a, z, list, "get");
            if (listM47086vf != null && listM47086vf.size() != 0) {
                return listM47086vf;
            }
        }
        return null;
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public boolean mo47085vf(int i, String str, InterfaceC7873a interfaceC7873a) {
        Iterator<AbstractC8466vf> it = this.f43963vf.iterator();
        while (it.hasNext()) {
            if (it.next().m47087vf(i, str, interfaceC7873a)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public int mo47079vf() {
        int size = this.f43963vf.size();
        int iM38748vf = 0;
        for (int i = 0; i < size; i++) {
            iM38748vf += this.f43963vf.get(i).m38748vf();
        }
        return iM38748vf;
    }
}
