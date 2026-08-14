package com.byazt.p261am;

import com.byazt.p261am.InterfaceC7017vf;
import com.byazt.p483kk.C8653i;
import com.byazt.p551nt.C9244td;
import com.byazt.p647sb.C9885a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.am.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 669, 73})
public class C7014i implements InterfaceC7017vf.vf {

    /* JADX INFO: renamed from: a */
    public C9885a f28488a;

    /* JADX INFO: renamed from: t */
    public C10127a f28489t;

    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7017vf> f28490vf = new CopyOnWriteArrayList();

    public C7014i(List<InterfaceC7017vf> list) {
        if (C9244td.m43603vf(list)) {
            return;
        }
        this.f28490vf.addAll(list);
    }

    /* JADX INFO: renamed from: vf */
    public void m26962vf(C10127a c10127a, C9885a c9885a) {
        this.f28489t = c10127a;
        this.f28488a = c9885a;
        if (C9244td.m43603vf(this.f28490vf)) {
            return;
        }
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.am.i.1
            @Override // java.lang.Runnable
            public void run() {
                ((InterfaceC7017vf) C7014i.this.f28490vf.get(0)).mo26957vf(C7014i.this);
            }
        });
    }

    @Override // com.byazt.p261am.InterfaceC7017vf.vf
    /* JADX INFO: renamed from: vf */
    public C9885a mo26960vf() {
        return this.f28488a;
    }

    @Override // com.byazt.p261am.InterfaceC7017vf.vf
    /* JADX INFO: renamed from: a */
    public C10127a mo26959a() {
        return this.f28489t;
    }

    @Override // com.byazt.p261am.InterfaceC7017vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo26961vf(InterfaceC7017vf interfaceC7017vf) {
        int iIndexOf;
        if (C9244td.m43603vf(this.f28490vf) || interfaceC7017vf == null || (iIndexOf = this.f28490vf.indexOf(interfaceC7017vf)) == -1 || iIndexOf >= this.f28490vf.size() - 1) {
            return;
        }
        this.f28490vf.get(iIndexOf + 1).mo26957vf(this);
    }
}
