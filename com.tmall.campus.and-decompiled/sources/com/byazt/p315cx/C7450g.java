package com.byazt.p315cx;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p288bt.InterfaceC7276t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p305cl.C7406a;
import com.byazt.p321de.InterfaceC7493dt;
import com.byazt.p321de.InterfaceC7497mj;
import com.byazt.p457je.C8514w;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p551nt.C9244td;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p727vs.C10362vf;
import com.byazt.p738we.InterfaceC10428vf;
import com.byazt.p795yr.C10954vf;
import com.byazt.p822zs.C11182dt;
import com.byazt.p822zs.C11184mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.cx.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7450g extends AbstractC7447a {

    /* JADX INFO: renamed from: a */
    public InterfaceC7276t f31394a;

    /* JADX INFO: renamed from: cz */
    public boolean f31395cz;

    /* JADX INFO: renamed from: qa */
    public InterfaceC10428vf.vf f31396qa;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7493dt f31397vf;

    public C7450g(Context context) {
        super(context);
        this.f31395cz = false;
    }

    /* JADX INFO: renamed from: vf */
    public void m31468vf(C10105a c10105a, @NonNull InterfaceC7493dt interfaceC7493dt) {
        m31407vf(c10105a);
        this.f31397vf = interfaceC7493dt;
        mo31396g();
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: a */
    public void mo31390a(@NonNull C7303vf c7303vf) {
        InterfaceC7276t interfaceC7276t;
        InterfaceC7493dt interfaceC7493dt = this.f31397vf;
        if (interfaceC7493dt != null) {
            interfaceC7493dt.mo32040vf(c7303vf);
            if (this.f31357z != 0 || (interfaceC7276t = this.f31394a) == null) {
                return;
            }
            this.f31357z = 2;
            interfaceC7276t.mo26907vf(c7303vf);
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: mj */
    public void mo31402mj() {
        List<AbstractC10288t> listM49393vf;
        List<AbstractC10288t> listM31461vf;
        if (this.f31397vf == null || (listM31461vf = m31461vf((listM49393vf = this.f31353t.m49393vf(true)), this.f31355w.mo49184e())) == null || listM31461vf.size() <= 0) {
            return;
        }
        if (C8651a.m40002a()) {
            C8651a.m40003dt(MediationConstant.TAG, "返回给外部开发者的广告数量：sumList.size=" + listM31461vf.size());
        }
        CopyOnWriteArrayList<AbstractC10288t> copyOnWriteArrayList = new CopyOnWriteArrayList<>(listM49393vf);
        for (AbstractC10288t abstractC10288t : listM31461vf) {
            if (abstractC10288t != null) {
                abstractC10288t.setHasShown(true);
                if (abstractC10288t.canAdReuse() && C10954vf.m53508vf().m53518dt(this.f31348i, abstractC10288t.getAdNetworkSlotId(), this.f31355w.mo49192i())) {
                    C8514w.m39018vf(abstractC10288t, this.f31348i, abstractC10288t.getAdNetworkSlotId());
                    m31464vf(copyOnWriteArrayList, abstractC10288t);
                }
                m31464vf(this.f31353t.m49412z(), abstractC10288t);
                m31464vf(this.f31353t.m49371l(), abstractC10288t);
                m31464vf(this.f31353t.m49370ju(), abstractC10288t);
                m31464vf(this.f31353t.m49366h(), abstractC10288t);
            }
        }
        C10954vf c10954vfM53508vf = C10954vf.m53508vf();
        String str = this.f31348i;
        C10105a c10105a = this.f31355w;
        c10954vfM53508vf.m53530vf(copyOnWriteArrayList, str, c10105a, c10105a.mo49192i(), null);
        this.f31397vf.mo32041vf(listM31461vf);
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: vf */
    public void mo31413vf(@Nullable List<AbstractC10288t> list, @Nullable C7303vf c7303vf) {
        super.mo31413vf(list, c7303vf);
        if (!(this.f31397vf instanceof InterfaceC7497mj) || C9244td.m43603vf(list)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC10288t abstractC10288t : list) {
            abstractC10288t.setCallBack(new AbstractC10288t.vf() { // from class: com.byazt.cx.g.1
                @Override // com.byazt.p709ux.AbstractC10288t.vf
                /* JADX INFO: renamed from: vf */
                public void mo31471vf() {
                    C7450g.this.f31350l = true;
                }

                @Override // com.byazt.p709ux.AbstractC10288t.vf
                /* JADX INFO: renamed from: vf */
                public void mo31472vf(AbstractC10288t abstractC10288t2) {
                    C7450g.this.m31469vf(abstractC10288t2, false);
                }
            });
            arrayList.add(abstractC10288t);
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: vf */
    public void mo31411vf(@Nullable String str) {
        InterfaceC7276t interfaceC7276t;
        if (this.f31357z != 0 || (interfaceC7276t = this.f31394a) == null) {
            return;
        }
        this.f31357z = 1;
        interfaceC7276t.mo26908vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m31470vf(String str, InterfaceC7493dt interfaceC7493dt) {
        if (this.f31357z != 1) {
            if (interfaceC7493dt != null) {
                interfaceC7493dt.mo32040vf(new C7303vf(AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR, C7303vf.m30599vf(AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR)));
            }
        } else if (this.f31345fo) {
            if (interfaceC7493dt != null) {
                interfaceC7493dt.mo32040vf(new C7303vf(40047, C7303vf.m30599vf(40047)));
            }
        } else {
            this.f31345fo = true;
            this.f31397vf = interfaceC7493dt;
            InterfaceC10428vf.vf vfVar = this.f31396qa;
            if (vfVar != null) {
                vfVar.mo50936vf(str);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31467vf(C10105a c10105a, InterfaceC7276t interfaceC7276t) {
        m31407vf(c10105a);
        this.f31394a = interfaceC7276t;
        if (this.f31353t.m49381qa() != null && this.f31353t.m49381qa().m46617lg()) {
            this.f31396qa = mo31396g();
        } else if (interfaceC7276t != null) {
            interfaceC7276t.mo26907vf(new C7303vf(10014, C7303vf.m30599vf(10014)));
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: t */
    public void mo31404t() {
        this.f31397vf = null;
    }

    /* JADX INFO: renamed from: vf */
    private List<AbstractC10288t> m31461vf(List<AbstractC10288t> list, int i) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        m31460t(list);
        m31458dt();
        final ArrayList arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList();
        Iterator<AbstractC10288t> it = list.iterator();
        while (it.hasNext() && arrayList2.size() < i) {
            AbstractC10288t next = it.next();
            arrayList2.add(next);
            if (C8651a.m40002a()) {
                C8651a.m40003dt(MediationConstant.TAG, "");
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40015vf(this.f31348i, "show") + "返回给开发者最终广告：slotId=" + next.getAdNetworkSlotId() + ",slotType:" + next.getAdNetworkSlotType() + ",cpm=" + next.getCpm() + ",广告类型：" + C10289vf.m50330vf(next.getAdNetworkPlatformId()) + ",ImageMode=" + next.getImageMode() + ",showSort=" + next.getShowSort() + ",isExpressAd=" + next.isExpressAd());
            }
            next.setCallBack(new AbstractC10288t.vf() { // from class: com.byazt.cx.g.2
                @Override // com.byazt.p709ux.AbstractC10288t.vf
                /* JADX INFO: renamed from: vf */
                public void mo31471vf() {
                    C7450g.this.f31350l = true;
                    C10127a c10127a = C7450g.this.f31353t;
                    if (c10127a != null) {
                        c10127a.m49404vf(arrayList);
                    }
                }

                @Override // com.byazt.p709ux.AbstractC10288t.vf
                /* JADX INFO: renamed from: vf */
                public void mo31472vf(AbstractC10288t abstractC10288t) {
                    boolean z;
                    C11182dt c11182dtM54866vf = C11182dt.m54866vf();
                    C7450g c7450g = C7450g.this;
                    if (c11182dtM54866vf.m54884t(c7450g.f31348i, c7450g.f31355w.mo49192i()) || C7450g.this.f31395cz) {
                        z = false;
                    } else {
                        z = true;
                        C7450g.this.f31395cz = true;
                    }
                    C7450g.this.m31469vf(abstractC10288t, z);
                    C7450g.this.m31459t(abstractC10288t);
                }
            });
            it.remove();
        }
        C10362vf c10362vfM50603vf = C10362vf.m50603vf();
        C10105a c10105a = this.f31355w;
        c10362vfM50603vf.m50609vf(c10105a, C10362vf.m50604vf(c10105a, arrayList2, list));
        m31412vf(arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: vf */
    public void m31469vf(AbstractC10288t abstractC10288t, boolean z) {
        if (abstractC10288t != null && abstractC10288t.canAdReuse() && C10954vf.m53508vf().m53518dt(this.f31348i, abstractC10288t.getAdNetworkSlotId(), this.f31355w.mo49192i())) {
            C10954vf.m53508vf().m53527vf(abstractC10288t.getAdNetworkSlotId(), this.f31355w, this.f31353t.m49382r(), z, this.f31353t.m49383s(), this.f31353t.m49352ab(), this.f31356y.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m31459t(AbstractC10288t abstractC10288t) {
        C9709a c9709a;
        if (this.f31355w.m49207o() || abstractC10288t == null || abstractC10288t.getAdNetworkPlatformId() == 7 || (abstractC10288t instanceof C7406a) || (c9709a = this.f31352mj) == null || c9709a.m46617lg()) {
            return;
        }
        C11182dt.m54866vf().m54879a(this.f31356y.get(), this.f31348i, this.f31355w.mo49192i());
    }

    /* JADX INFO: renamed from: vf */
    private void m31464vf(CopyOnWriteArrayList<AbstractC10288t> copyOnWriteArrayList, AbstractC10288t abstractC10288t) {
        for (AbstractC10288t abstractC10288t2 : copyOnWriteArrayList) {
            if (abstractC10288t2 == abstractC10288t && abstractC10288t2 != null) {
                copyOnWriteArrayList.remove(abstractC10288t2);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m31460t(List<AbstractC10288t> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList<AbstractC10288t> arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        list.clear();
        for (AbstractC10288t abstractC10288t : arrayList) {
            if (abstractC10288t != null && !abstractC10288t.isHasShown() && abstractC10288t.isReady(this.f31348i)) {
                list.add(abstractC10288t);
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m31458dt() {
        try {
            List<C9711fo> listM31389a = m31389a();
            if (listM31389a == null || listM31389a.size() <= 0) {
                return;
            }
            for (C9711fo c9711fo : listM31389a) {
                if (c9711fo != null) {
                    String strM46698jq = c9711fo.m46698jq();
                    if (C10954vf.m53508vf().m53518dt(this.f31348i, strM46698jq, this.f31355w.mo49192i())) {
                        if (c9711fo.m46720tn() == 100) {
                            m31463vf(strM46698jq, this.f31353t.m49412z());
                        } else if (c9711fo.m46720tn() == 0) {
                            m31463vf(strM46698jq, this.f31353t.m49371l());
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31463vf(String str, List<AbstractC10288t> list) {
        AbstractC10288t abstractC10288t;
        if (m31457a(str, list) || C10954vf.m53508vf().m53524vf(str, this.f31355w, false) != 3) {
            return;
        }
        C10954vf c10954vfM53508vf = C10954vf.m53508vf();
        C10105a c10105a = this.f31355w;
        List<C11184mj> listM53526vf = c10954vfM53508vf.m53526vf(str, c10105a, c10105a.mo49192i());
        if (listM53526vf == null || listM53526vf.size() <= 0) {
            return;
        }
        for (C11184mj c11184mj : listM53526vf) {
            if (c11184mj != null && (abstractC10288t = c11184mj.f51292vf) != null && !abstractC10288t.isHasShown() && c11184mj.f51292vf.isReady(this.f31348i)) {
                list.add(c11184mj.f51292vf);
                m31391a(c11184mj.f51292vf);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m31457a(String str, List<AbstractC10288t> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        for (AbstractC10288t abstractC10288t : list) {
            if (abstractC10288t != null && TextUtils.equals(str, abstractC10288t.getAdNetworkSlotId())) {
                return true;
            }
        }
        return false;
    }
}
