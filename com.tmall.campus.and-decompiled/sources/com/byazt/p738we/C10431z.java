package com.byazt.p738we;

import android.os.SystemClock;
import com.byazt.aka.C7006w;
import com.byazt.p291bw.C7303vf;
import com.byazt.p300cg.C7343vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p727vs.C10362vf;
import com.byazt.p738we.InterfaceC10428vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.byazt.p822zs.C11184mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.byazt.we.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 692, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C10431z implements InterfaceC10428vf {
    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: vf */
    public void mo50914vf(InterfaceC10428vf.vf vfVar) {
        C10127a c10127aMo50934vf = vfVar.mo50934vf();
        C10105a c10105aM49378p = c10127aMo50934vf.m49378p();
        c10105aM49378p.mo49178c();
        if (c10105aM49378p.m49207o()) {
            String str = C8652dt.m40014vf(c10105aM49378p.mo49178c()) + "V2 公共缓存池广告请求......";
            String str2 = MediationConstant.TAG;
            C8651a.m40000a(MediationConstant.TAG, str);
            String strM46592em = c10127aMo50934vf.m49381qa() != null ? c10127aMo50934vf.m49381qa().m46592em() : null;
            boolean z = !c10127aMo50934vf.m49408ww();
            if (C8155a.m36855a().m41540y()) {
                List<C11184mj> listM50608vf = C10362vf.m50603vf().m50608vf(c10105aM49378p);
                if (listM50608vf != null && !listM50608vf.isEmpty()) {
                    C10923w.m53324vf(listM50608vf.get(0).f51292vf, c10105aM49378p, c10127aMo50934vf.m49381qa(), 0L, c10127aMo50934vf.m49352ab().f43696vf, z, listM50608vf.size(), c10127aMo50934vf.m49352ab().f43694i, false);
                    int size = listM50608vf.size() - 1;
                    String strM54913w = null;
                    while (size >= 0) {
                        C11184mj c11184mj = listM50608vf.get(size);
                        AbstractC10288t abstractC10288t = c11184mj.f51292vf;
                        abstractC10288t.setOriginPrimeRit(c11184mj.m54913w());
                        abstractC10288t.setOriginLinkId(c11184mj.m54906dt() != null ? c11184mj.m54906dt().mo49223vf() : null);
                        if (size == 0) {
                            strM54913w = c11184mj.m54913w();
                        }
                        String str3 = strM54913w;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(abstractC10288t);
                        C10362vf.m50605vf(c10105aM49378p, c11184mj.m54913w());
                        C10105a c10105a = c10105aM49378p;
                        C10923w.m53304vf(C8155a.m36855a().m41518vf(c11184mj.m54913w(), c10105aM49378p.mo49221tn(), 102).m46655w(abstractC10288t.getAdNetworkSlotId()), c10105aM49378p, C10954vf.m53508vf().m53525vf(abstractC10288t.getAdNetworkSlotId()), true, 1, 0, 3, 3, null, -1L, false, false, c11184mj.m54906dt() != null ? c11184mj.m54906dt().mo49223vf() : null, SystemClock.elapsedRealtime() - c10127aMo50934vf.m49409xj());
                        C7006w.m26946vf(c10127aMo50934vf.m49386t(), c10127aMo50934vf.m49392vf(abstractC10288t), c10127aMo50934vf.m49409xj());
                        c10127aMo50934vf.m49350a(arrayList);
                        C10923w.m53315vf(abstractC10288t, 0, "adn cache命中", 0L, c10105a, 0, arrayList.size(), 2, null, 0L, -1L);
                        C7006w.m26946vf(c10127aMo50934vf.m49386t(), c10127aMo50934vf.m49347a(abstractC10288t), c10127aMo50934vf.m49409xj());
                        size--;
                        c10105aM49378p = c10105a;
                        strM54913w = str3;
                        listM50608vf = listM50608vf;
                        str2 = str2;
                    }
                    C10105a c10105a2 = c10105aM49378p;
                    C10362vf.m50605vf(c10105a2, strM54913w);
                    C8651a.m40000a(str2, C8652dt.m40014vf(c10105a2.mo49178c()) + "V2 resetAdLinkInfo......");
                    C10923w.m53313vf(c10105a2, strM46592em, z, c10127aMo50934vf.m49352ab().f43696vf, 0, (Map<String, Object>) null);
                    c10127aMo50934vf.m49410y();
                    return;
                }
                C10362vf.m50605vf(c10105aM49378p, BiddingConst.ADN_ID.OTHER);
                C7343vf c7343vf = new C7343vf(41008, C7303vf.m30599vf(41008));
                C10923w.m53313vf(c10105aM49378p, strM46592em, z, c10127aMo50934vf.m49352ab().f43696vf, c7343vf.f30746vf, (Map<String, Object>) null);
                c10127aMo50934vf.m49398vf(c7343vf);
                return;
            }
            C10362vf.m50605vf(c10105aM49378p, "-2");
            C7343vf c7343vf2 = new C7343vf(41007, C7303vf.m30599vf(41007));
            C10923w.m53313vf(c10105aM49378p, strM46592em, z, c10127aMo50934vf.m49352ab().f43696vf, c7343vf2.f30746vf, (Map<String, Object>) null);
            c10127aMo50934vf.m49398vf(c7343vf2);
            return;
        }
        vfVar.mo50935vf(vfVar.mo50934vf());
    }

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: a */
    public void mo50904a(InterfaceC10428vf.vf vfVar) {
        vfVar.mo50936vf((String) null);
    }
}
