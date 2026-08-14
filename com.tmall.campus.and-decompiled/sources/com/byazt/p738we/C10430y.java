package com.byazt.p738we;

import com.byazt.p457je.C8513vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p738we.InterfaceC10428vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p822zs.C11182dt;
import com.byazt.p822zs.C11184mj;
import com.byazt.p822zs.InterfaceC11181a;
import com.byazt.vog.C10349dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.we.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 692, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10430y implements InterfaceC10428vf {

    /* JADX INFO: renamed from: vf */
    public int f47454vf = 0;

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: vf */
    public void mo50914vf(InterfaceC10428vf.vf vfVar) {
        String strM46629po = vfVar.mo50934vf().m49381qa().m46629po();
        C10105a c10105aM49378p = vfVar.mo50934vf().m49378p();
        boolean zM49408ww = vfVar.mo50934vf().m49408ww();
        if (C11182dt.m54866vf().m54884t(strM46629po, c10105aM49378p.mo49192i())) {
            boolean z = C11182dt.m54866vf().m54885vf(strM46629po) == null;
            if (!zM49408ww && !z && m50942vf(strM46629po, c10105aM49378p, vfVar.mo50934vf())) {
                vfVar.mo50934vf().m49358dt(true);
                m50939vf(c10105aM49378p, strM46629po, vfVar.mo50934vf().m49381qa(), vfVar.mo50934vf());
                return;
            }
            C11182dt.m54866vf().m54892vf(strM46629po, c10105aM49378p);
        }
        vfVar.mo50935vf(vfVar.mo50934vf());
    }

    /* JADX INFO: renamed from: vf */
    private boolean m50942vf(String str, C10105a c10105a, C10127a c10127a) {
        List<C11184mj> listM54881dt;
        C9709a c9709aM49381qa = c10127a.m49381qa();
        if (C11182dt.m54866vf().m54894vf(str, c10105a, c9709aM49381qa != null ? c9709aM49381qa.m46592em() : null) && (listM54881dt = C11182dt.m54866vf().m54881dt(str)) != null && listM54881dt.size() > 0) {
            for (C11184mj c11184mj : listM54881dt) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(c11184mj.f51292vf);
                c10127a.m49350a(arrayList);
            }
            if (c10127a.m49412z().size() > 0 || c10127a.m49366h().size() > 0 || c10127a.m49371l().size() > 0) {
                C8651a.m40000a(MediationConstant.TAG, C8652dt.m40014vf(str) + "--==-- hit cache!!! -----");
                return true;
            }
        }
        C8651a.m40000a(MediationConstant.TAG, C8652dt.m40014vf(str) + "--==-- not hit cache!!! -----");
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private void m50939vf(C10105a c10105a, String str, C9709a c9709a, final C10127a c10127a) {
        C10105a c10105aM54877a = C11182dt.m54866vf().m54877a(str);
        if (c10105aM54877a != null) {
            c10105a.mo49227vf(c10105aM54877a.mo49223vf());
            c10105a.mo49173a(c10105aM54877a.mo49217t());
        }
        C11182dt.m54866vf().m54892vf(str, c10105a);
        C10923w.m53313vf(c10127a.m49378p(), c9709a.m46592em(), !c10127a.m49408ww(), c10127a.m49352ab().f43696vf, 0, (Map<String, Object>) null);
        AbstractC10288t abstractC10288t = null;
        C8513vf.m39017vf(c10127a, null, false);
        InterfaceC11181a interfaceC11181aM54883t = C11182dt.m54866vf().m54883t(str);
        if (interfaceC11181aM54883t != null) {
            c10127a.m49400vf(interfaceC11181aM54883t.mo31548dt() != null ? interfaceC11181aM54883t.mo31548dt().m49352ab() : null);
            c10127a.m49406vf(interfaceC11181aM54883t.mo31549e_());
        }
        final int iM54876a = C11182dt.m54866vf().m54876a(str, c10105a.mo49192i());
        if (iM54876a == 2) {
            this.f47454vf = 1;
            c10127a.m49395vf(1);
            c10127a.m49410y();
            return;
        }
        if (iM54876a != 3 && iM54876a != 4) {
            C8651a.m40000a(MediationConstant.TAG, "--==-- 预缓存reqType错误：reqType = ".concat(String.valueOf(iM54876a)));
            return;
        }
        long jM54863i = C11182dt.m54863i(str);
        long jCurrentTimeMillis = System.currentTimeMillis() - jM54863i;
        if (jM54863i != -1 && jCurrentTimeMillis < c9709a.m46620mj()) {
            C8651a.m40000a(MediationConstant.TAG, "--==-- 预缓存补充请求无需发起，时间间隔不够，interval：" + jCurrentTimeMillis + ", config interval: " + c9709a.m46620mj());
            this.f47454vf = 3;
            c10127a.m49395vf(3);
            c10127a.m49410y();
            return;
        }
        List<AbstractC10288t> listM49393vf = c10127a.m49393vf(false);
        if (listM49393vf != null && listM49393vf.size() > 0) {
            abstractC10288t = listM49393vf.get(0);
        }
        AbstractC10288t abstractC10288t2 = abstractC10288t;
        final double dM50938vf = m50938vf(str, c10105a.mo49221tn());
        if (abstractC10288t2 == null || abstractC10288t2.isPAd() || abstractC10288t2.getCpm() >= dM50938vf) {
            C8651a.m40000a(MediationConstant.TAG, "--==-- 预缓存补充请求无需发起，已经命中最优");
            this.f47454vf = 4;
            c10127a.m49395vf(4);
            c10127a.m49410y();
            return;
        }
        C11182dt.m54866vf().m54889vf(c10127a.getContext(), str, iM54876a, c10105a, abstractC10288t2, new C11182dt.t() { // from class: com.byazt.we.y.1
            @Override // com.byazt.p822zs.C11182dt.t
            /* JADX INFO: renamed from: vf */
            public void mo50943vf(String str2, boolean z, int i, List<AbstractC10288t> list) {
                C10430y.this.m50941vf(str2, z, i, list, iM54876a, dM50938vf, c10127a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50941vf(String str, boolean z, int i, List<AbstractC10288t> list, int i2, double d, C10127a c10127a) {
        if (z) {
            if (i2 == 4) {
                AbstractC10288t abstractC10288t = (list == null || list.size() <= 0) ? null : list.get(0);
                if (abstractC10288t != null && abstractC10288t.getCpm() >= d) {
                    this.f47454vf = 6;
                } else {
                    this.f47454vf = 7;
                }
            } else if (i2 == 3) {
                this.f47454vf = 5;
            }
        } else if (i == 10003) {
            this.f47454vf = 9;
        } else if (i == 10086) {
            this.f47454vf = 8;
        }
        c10127a.m49395vf(this.f47454vf);
        c10127a.m49350a(list);
        C8651a.m40000a(MediationConstant.TAG, "--==-- 预缓存补充请求结束，对外给出回调");
        c10127a.m49410y();
    }

    /* JADX INFO: renamed from: vf */
    private double m50938vf(String str, int i) {
        C9709a c9709aM50554vf = C10349dt.m50545vf().m50554vf(str, i, 102);
        double dM46684e = 0.0d;
        if (c9709aM50554vf == null) {
            return 0.0d;
        }
        for (C9711fo c9711fo : c9709aM50554vf.m46663yq()) {
            if (c9711fo.m46677ab() && c9711fo.m46684e() > dM46684e) {
                dM46684e = c9711fo.m46684e();
            }
        }
        return dM46684e;
    }

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: a */
    public void mo50904a(InterfaceC10428vf.vf vfVar) {
        vfVar.mo50936vf((String) null);
    }
}
