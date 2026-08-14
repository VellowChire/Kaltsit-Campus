package com.byazt.p738we;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.p291bw.C7303vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p483kk.C8653i;
import com.byazt.p517md.C8908t;
import com.byazt.p540nf.InterfaceC9135t;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p688tw.AbstractC10174z;
import com.byazt.p709ux.C10289vf;
import com.byazt.p738we.InterfaceC10428vf;
import com.byazt.p783ya.C10875vf;
import com.byazt.p791yk.C10923w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.we.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 692, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C10425l implements InterfaceC10428vf {

    /* JADX INFO: renamed from: vf */
    public final long f47437vf = 500;

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: vf */
    public void mo50914vf(InterfaceC10428vf.vf vfVar) {
        C10127a c10127aMo50934vf = vfVar.mo50934vf();
        if (c10127aMo50934vf.m49381qa() == null && c10127aMo50934vf.m49378p().mo49221tn() == 3 && !C8155a.m36855a().m41460ab() && c10127aMo50934vf.m49383s() != null) {
            C8651a.m40003dt(MediationConstant.TAG, "执行开启开屏兜底...............");
            m50927vf(vfVar, c10127aMo50934vf, c10127aMo50934vf.m49378p(), c10127aMo50934vf.m49383s());
        } else {
            vfVar.mo50935vf(c10127aMo50934vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50927vf(final InterfaceC10428vf.vf vfVar, final C10127a c10127a, C10105a c10105a, AbstractC10174z abstractC10174z) {
        if (abstractC10174z != null && c10105a != null) {
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c10105a.mo49178c()) + "settings config.......AdUnitId = " + c10105a.mo49178c() + "  开屏广告走了开发者自定义兜底方案   adnName:" + C10289vf.m50330vf(abstractC10174z.mo27506vf()));
        }
        C10923w.m53289a(c10105a, -4);
        C8651a.m40003dt(MediationConstant.TAG, "开屏广告走了开发者自定义开屏兜底，数据为: getAdNetworkFlatFromId = " + abstractC10174z.mo27506vf() + " getAppId = " + abstractC10174z.mo27505t() + " getAppKey = " + abstractC10174z.mo27504dt() + " getAdNetworkSlotId = " + abstractC10174z.mo27503a());
        if (TextUtils.isEmpty(abstractC10174z.mo27503a()) || (TextUtils.isEmpty(abstractC10174z.mo27505t()) && TextUtils.isEmpty(abstractC10174z.mo27504dt()))) {
            m50923vf(c10127a, 840027);
            c10127a.m49398vf(new C7303vf(840027, C7303vf.m30599vf(840027)));
            return;
        }
        int iMo27506vf = abstractC10174z.mo27506vf();
        final String strM50330vf = C10289vf.m50330vf(iMo27506vf);
        final String strMo27503a = abstractC10174z.mo27503a();
        if (TextUtils.isEmpty(strM50330vf)) {
            m50923vf(c10127a, 840027);
            c10127a.m49398vf(new C7303vf(840027, C7303vf.m30599vf(840027)));
            return;
        }
        if (iMo27506vf == 3) {
            new C10875vf(abstractC10174z).m53055vf(abstractC10174z);
            Looper looperM40016a = C8653i.m40016a();
            if (looperM40016a != null) {
                new Handler(looperM40016a).postDelayed(new Runnable() { // from class: com.byazt.we.l.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C10425l.this.m50926vf(vfVar, c10127a, strM50330vf, strMo27503a);
                    }
                }, 500L);
                return;
            }
            return;
        }
        if (iMo27506vf == 7 || iMo27506vf == 6 || iMo27506vf == 4 || iMo27506vf == 8) {
            new C10875vf(abstractC10174z).m53055vf(abstractC10174z);
            m50926vf(vfVar, c10127a, strM50330vf, strMo27503a);
        } else if (iMo27506vf == 1 || iMo27506vf == 9) {
            new C10875vf(abstractC10174z).m53056vf(abstractC10174z, new InterfaceC9135t() { // from class: com.byazt.we.l.2
                @Override // com.byazt.p540nf.InterfaceC9135t
                /* JADX INFO: renamed from: vf */
                public void mo35061vf() {
                    C10425l.this.m50926vf(vfVar, c10127a, strM50330vf, strMo27503a);
                }

                @Override // com.byazt.p540nf.InterfaceC9135t
                /* JADX INFO: renamed from: vf */
                public void mo35062vf(@NonNull C7303vf c7303vf) {
                    C10425l.this.m50923vf(c10127a, 840027);
                    c10127a.m49398vf(new C7303vf(840027, C7303vf.m30599vf(840027)));
                }
            });
        } else {
            m50923vf(c10127a, 840027);
            c10127a.m49398vf(new C7303vf(840027, C7303vf.m30599vf(840027)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50923vf(C10127a c10127a, int i) {
        C10923w.m53313vf(c10127a.m49378p(), (String) null, !c10127a.m49408ww(), c10127a.m49352ab().f43696vf, i, (Map<String, Object>) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50926vf(InterfaceC10428vf.vf vfVar, C10127a c10127a, String str, String str2) {
        c10127a.m49399vf(m50922vf(c10127a.m49378p().mo49178c(), str, str2));
        vfVar.mo50935vf(c10127a);
    }

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: a */
    public void mo50904a(InterfaceC10428vf.vf vfVar) {
        vfVar.mo50936vf((String) null);
    }

    /* JADX INFO: renamed from: vf */
    private C9709a m50922vf(String str, String str2, String str3) {
        C9711fo c9711foM41595vf = C8908t.m41595vf(str3, str2, -4, -4);
        if (c9711foM41595vf == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(c9711foM41595vf);
        C9709a c9709a = new C9709a();
        c9709a.m46590dt(str);
        c9709a.m46632qa(3);
        c9709a.m46605i(400L);
        c9709a.m46657w(2000L);
        c9709a.m46622mj(5000L);
        c9709a.m46662y(C3774b.f5560a);
        c9709a.m46651vf(arrayList);
        return c9709a;
    }
}
