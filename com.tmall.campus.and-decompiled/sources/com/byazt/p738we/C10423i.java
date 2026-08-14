package com.byazt.p738we;

import android.text.TextUtils;
import com.byazt.p291bw.C7303vf;
import com.byazt.p300cg.C7343vf;
import com.byazt.p380fy.C7918t;
import com.byazt.p420hs.C8155a;
import com.byazt.p457je.C8509dt;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p515mb.C8894a;
import com.byazt.p551nt.C9244td;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p738we.InterfaceC10428vf;
import com.byazt.p791yk.C10923w;
import com.byazt.vog.C10349dt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.we.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 692, 73})
public class C10423i implements InterfaceC10428vf {
    /* JADX INFO: renamed from: vf */
    private int m50920vf(int i) {
        switch (i) {
            case 1:
                return 840032;
            case 2:
                return 840033;
            case 3:
                return 840034;
            case 4:
            case 6:
            default:
                return 840029;
            case 5:
                return 840035;
            case 7:
                return 840036;
            case 8:
                return 840037;
            case 9:
                return 840030;
            case 10:
                return 840039;
        }
    }

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: vf */
    public void mo50914vf(InterfaceC10428vf.vf vfVar) {
        C10127a c10127aMo50934vf = vfVar.mo50934vf();
        C10105a c10105aM49378p = c10127aMo50934vf.m49378p();
        C7343vf c7343vf = !C8155a.m36855a().m41532vf(c10127aMo50934vf.m49378p().mo49178c(), c10127aMo50934vf.m49378p().mo49221tn()) ? new C7343vf(840031, C7303vf.m30599vf(840031)) : null;
        if (c7343vf == null && !C8155a.m36855a().m41458a(c10127aMo50934vf.m49378p().mo49221tn())) {
            c7343vf = new C7343vf(m50920vf(c10127aMo50934vf.m49378p().mo49221tn()), C7303vf.m30599vf(m50920vf(c10127aMo50934vf.m49378p().mo49221tn())));
        }
        if (c7343vf == null && !C7918t.m35086a()) {
            c7343vf = new C7343vf(1, C7303vf.m30599vf(1));
        }
        if (c7343vf == null && c10127aMo50934vf.m49363fo()) {
            c7343vf = new C7343vf(41044, C7303vf.m30599vf(41044));
        }
        if (c7343vf == null && c10127aMo50934vf.getContext() == null) {
            C8651a.m40003dt(MediationConstant.TAG, "Context为null！！！");
            c7343vf = new C7343vf(41005, C7303vf.m30599vf(41005));
        }
        if (c7343vf == null && TextUtils.isEmpty(c10127aMo50934vf.m49378p().mo49178c())) {
            c7343vf = new C7343vf(840026, "广告位id不能为空");
        }
        if (c7343vf == null && (c10127aMo50934vf.m49381qa() == null || C9244td.m43603vf(c10127aMo50934vf.m49381qa().m46663yq()))) {
            if (C10349dt.m50545vf().m50553t()) {
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c10105aM49378p.mo49178c()) + "settings config.......没有settings config配置信息,AdUnitId = " + c10105aM49378p.mo49178c());
                c7343vf = new C7343vf(840040, C7303vf.m30599vf(840040));
                C10923w.m53289a(c10105aM49378p, 1);
            } else if (c10127aMo50934vf.m49381qa() != null && C9244td.m43603vf(c10127aMo50934vf.m49381qa().m46663yq())) {
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c10105aM49378p.mo49178c()) + "settings config.......注意，AdUnitId = " + c10105aM49378p.mo49178c() + "  没有对应的waterfall配置信息");
                C10923w.m53289a(c10105aM49378p, 3);
            } else {
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c10105aM49378p.mo49178c()) + "settings config.......注意，AdUnitId = " + c10105aM49378p.mo49178c() + " 的配置信息为 null ！！");
                c7343vf = new C7343vf(44406, "检查广告位ID的状态是否正常、初始化 useMediation 参数是否为 true、新建广告位ID生效期为20min左右");
                C10923w.m53289a(c10105aM49378p, 2);
            }
            C8894a.m41370vf(C8155a.m36855a()).m41393vf(1);
        }
        if (c7343vf == null) {
            String strMo49205mp = c10105aM49378p.mo49205mp();
            if (!TextUtils.isEmpty(strMo49205mp) && !c10105aM49378p.mo49186f() && !C8509dt.m38993vf(c10105aM49378p.mo49178c(), strMo49205mp)) {
                c7343vf = new C7343vf(840044, "本次请求未包含聚合广告位头层设价最高的代码位，导致聚合请求失败；请调整请求，确保包含聚合广告位头层设价最高的代码位。");
            }
        }
        C7343vf c7343vf2 = c7343vf;
        if (c7343vf2 != null) {
            C10923w.m53313vf(c10105aM49378p, c10127aMo50934vf.m49381qa() != null ? c10127aMo50934vf.m49381qa().m46592em() : null, !c10127aMo50934vf.m49408ww(), c10127aMo50934vf.m49352ab().f43696vf, c7343vf2.f30746vf, (Map<String, Object>) null);
            c10127aMo50934vf.m49398vf(c7343vf2);
        } else {
            vfVar.mo50935vf(vfVar.mo50934vf());
        }
    }

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: a */
    public void mo50904a(InterfaceC10428vf.vf vfVar) {
        C10127a c10127aMo50934vf = vfVar.mo50934vf();
        if (c10127aMo50934vf.m49363fo()) {
            C8651a.m40003dt(MediationConstant.TAG, "调用过销毁方法_destroy()！！！");
            c10127aMo50934vf.m49398vf(new C7303vf(41044, C7303vf.m30599vf(41044)));
        } else if (c10127aMo50934vf.m49355cz().m49420i()) {
            c10127aMo50934vf.m49398vf(new C7303vf(10010, "延长瀑布流总超时时长或者缩短层超时并添加兜底代码位"));
        } else {
            vfVar.mo50936vf((String) null);
        }
    }
}
