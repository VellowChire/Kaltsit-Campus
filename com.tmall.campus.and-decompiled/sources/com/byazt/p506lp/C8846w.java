package com.byazt.p506lp;

import android.text.TextUtils;
import com.byazt.p378fv.AbstractC7891dt;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.C7899lg;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p378fv.InterfaceC7893g;
import com.byazt.p430ib.AbstractC8259td;
import com.byazt.p430ib.C8237cp;
import com.byazt.p430ib.C8239dt;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.C8253ot;
import com.byazt.p430ib.C8254p;
import com.byazt.p430ib.C8263ww;
import com.byazt.p430ib.InterfaceC8236c;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.lp.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1475, 80})
public class C8846w extends C7898l {

    /* JADX INFO: renamed from: ju */
    public AbstractC7891dt f39213ju;

    /* JADX INFO: renamed from: l */
    public C8254p f39214l;

    public C8846w(C7898l.vf vfVar) {
        super(vfVar);
        m41206vf(vfVar);
        this.f39213ju = new C8843mj(this.f39214l);
    }

    /* JADX INFO: renamed from: vf */
    private void m41206vf(C7898l.vf vfVar) {
        C8254p.vf vfVar2 = new C8254p.vf();
        vfVar2.f36144e = (int) vfVar.f33829t;
        vfVar2.f36147gn = vfVar.f33824dt;
        vfVar2.f36159pw = (int) vfVar.f33827i;
        vfVar2.f36156n = vfVar.f33831w;
        vfVar2.f36167ww = (int) vfVar.f33828mj;
        vfVar2.f36161r = vfVar.f33832y;
        vfVar2.f36154mg = vfVar.f33825fo;
        vfVar2.f36169yz = vfVar.f33833z;
        vfVar2.m37566vf(new C8844t(vfVar.f33823a));
        List<InterfaceC7893g> list = vfVar.f33830vf;
        if (list != null && !list.isEmpty()) {
            for (final InterfaceC7893g interfaceC7893g : list) {
                vfVar2.m37565vf(new InterfaceC8236c() { // from class: com.byazt.lp.w.1
                    @Override // com.byazt.p430ib.InterfaceC8236c
                    /* JADX INFO: renamed from: vf */
                    public C8250mg mo26978vf(InterfaceC8236c.vf vfVar3) throws IOException {
                        return ((C8841g) interfaceC7893g.mo29013vf(new C8842i(vfVar3))).f39208vf;
                    }
                });
            }
        }
        this.f39214l = vfVar2.m37567vf();
    }

    @Override // com.byazt.p378fv.C7898l
    /* JADX INFO: renamed from: vf */
    public AbstractC7891dt mo34935vf() {
        return this.f39213ju;
    }

    @Override // com.byazt.p378fv.C7898l
    /* JADX INFO: renamed from: vf */
    public InterfaceC7889a mo34934vf(AbstractC7894h abstractC7894h) {
        if (abstractC7894h == null) {
            return null;
        }
        C8263ww.vf vfVar = new C8263ww.vf();
        vfVar.m37670vf(abstractC7894h.mo34916vf());
        if (abstractC7894h.mo34911a() != null) {
            vfVar.m37674vf(abstractC7894h.mo34911a().m34968vf());
        }
        if (abstractC7894h.mo34918w() != null) {
            if (m41205t(abstractC7894h.mo34918w())) {
                vfVar.m37672vf(abstractC7894h.mo34915t(), AbstractC8259td.m37589vf(C8253ot.m37523vf(abstractC7894h.mo34918w().f33837t.toString()), abstractC7894h.mo34918w().f33835dt));
            } else if (m41207vf(abstractC7894h.mo34918w())) {
                vfVar.m37672vf(abstractC7894h.mo34915t(), new C8237cp.vf().m37393vf(C8237cp.f35979i).m37394vf(abstractC7894h.mo34918w().m34948a(), abstractC7894h.mo34918w().m34949vf(), AbstractC8259td.m37590vf(C8253ot.m37523vf("multipart/form-data"), abstractC7894h.mo34918w().f33836i)).m37395vf());
            } else if (m41204a(abstractC7894h.mo34918w())) {
                vfVar.m37672vf(abstractC7894h.mo34915t(), AbstractC8259td.m37590vf(C8253ot.m37523vf(abstractC7894h.mo34918w().f33837t.toString()), abstractC7894h.mo34918w().f33836i));
            }
        }
        if (abstractC7894h.mo34913i() != null && abstractC7894h.mo34913i().f33868vf) {
            vfVar.m37667vf(new C8239dt.vf().m37415vf().m37414t());
        }
        if (abstractC7894h.mo34912dt() != null && abstractC7894h.mo34912dt().size() > 0) {
            for (Map.Entry<String, List<String>> entry : abstractC7894h.mo34912dt().entrySet()) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    vfVar.m37673vf(entry.getKey(), it.next());
                }
            }
        }
        return new C8839dt(this.f39214l.m37551vf(vfVar.m37675vf()));
    }

    /* JADX INFO: renamed from: vf */
    private boolean m41207vf(C7899lg c7899lg) {
        byte[] bArr;
        return c7899lg != null && c7899lg.f33839w == C7899lg.vf.FILE_TYPE && (bArr = c7899lg.f33836i) != null && bArr.length > 0;
    }

    /* JADX INFO: renamed from: a */
    private boolean m41204a(C7899lg c7899lg) {
        byte[] bArr;
        return c7899lg != null && c7899lg.f33839w == C7899lg.vf.BYTE_ARRAY_TYPE && (bArr = c7899lg.f33836i) != null && bArr.length > 0;
    }

    /* JADX INFO: renamed from: t */
    private boolean m41205t(C7899lg c7899lg) {
        return (c7899lg == null || c7899lg.f33839w != C7899lg.vf.STRING_TYPE || TextUtils.isEmpty(c7899lg.f33835dt)) ? false : true;
    }
}
