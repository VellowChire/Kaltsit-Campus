package com.byazt.p315cx;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p288bt.InterfaceC7276t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p457je.C8514w;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p551nt.C9244td;
import com.byazt.p617qv.InterfaceC9670a;
import com.byazt.p617qv.InterfaceC9672i;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p738we.InterfaceC10428vf;
import com.byazt.p795yr.C10954vf;
import com.byazt.p822zs.C11184mj;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.cx.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, 120})
public class C7454mj extends AbstractC7447a {

    /* JADX INFO: renamed from: a */
    public InterfaceC7276t f31445a;

    /* JADX INFO: renamed from: qa */
    public InterfaceC10428vf.vf f31446qa;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9670a f31447vf;

    public C7454mj(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m31545vf(C10105a c10105a, @NonNull InterfaceC9670a interfaceC9670a) {
        m31407vf(c10105a);
        this.f31447vf = interfaceC9670a;
        mo31396g();
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: a */
    public void mo31390a(@NonNull C7303vf c7303vf) {
        InterfaceC7276t interfaceC7276t;
        InterfaceC9670a interfaceC9670a = this.f31447vf;
        if (interfaceC9670a != null) {
            interfaceC9670a.mo33314vf(c7303vf);
            if (this.f31357z != 0 || (interfaceC7276t = this.f31445a) == null) {
                return;
            }
            this.f31357z = 2;
            interfaceC7276t.mo26907vf(c7303vf);
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: mj */
    public void mo31402mj() {
        List<AbstractC10288t> listM31541vf;
        if (this.f31447vf == null || (listM31541vf = m31541vf(this.f31353t.m49393vf(true), this.f31355w.mo49184e())) == null || listM31541vf.size() <= 0) {
            return;
        }
        if (C8651a.m40002a()) {
            C8651a.m40003dt(MediationConstant.TAG, "返回给外部开发者的广告数量：sumList.size=" + listM31541vf.size());
        }
        CopyOnWriteArrayList<AbstractC10288t> copyOnWriteArrayList = new CopyOnWriteArrayList<>(this.f31353t.m49393vf(true));
        for (AbstractC10288t abstractC10288t : listM31541vf) {
            if (abstractC10288t != null) {
                abstractC10288t.setHasShown(true);
                if (abstractC10288t.canAdReuse() && C10954vf.m53508vf().m53518dt(this.f31348i, abstractC10288t.getAdNetworkSlotId(), this.f31355w.mo49192i())) {
                    C8514w.m39018vf(abstractC10288t, this.f31348i, abstractC10288t.getAdNetworkSlotId());
                    m31543vf(copyOnWriteArrayList, abstractC10288t);
                }
                m31543vf(this.f31353t.m49412z(), abstractC10288t);
                m31543vf(this.f31353t.m49371l(), abstractC10288t);
                m31543vf(this.f31353t.m49370ju(), abstractC10288t);
                m31543vf(this.f31353t.m49366h(), abstractC10288t);
            }
        }
        C10954vf c10954vfM53508vf = C10954vf.m53508vf();
        String str = this.f31348i;
        C10105a c10105a = this.f31355w;
        c10954vfM53508vf.m53530vf(copyOnWriteArrayList, str, c10105a, c10105a.mo49192i(), null);
        this.f31447vf.mo33315vf(listM31541vf);
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: vf */
    public void mo31413vf(@Nullable List<AbstractC10288t> list, @Nullable C7303vf c7303vf) {
        super.mo31413vf(list, c7303vf);
        if (!(this.f31447vf instanceof InterfaceC9672i) || C9244td.m43603vf(list)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC10288t abstractC10288t : list) {
            abstractC10288t.setCallBack(new AbstractC10288t.vf() { // from class: com.byazt.cx.mj.1
                @Override // com.byazt.p709ux.AbstractC10288t.vf
                /* JADX INFO: renamed from: vf */
                public void mo31471vf() {
                    C7454mj.this.f31350l = true;
                }

                @Override // com.byazt.p709ux.AbstractC10288t.vf
                /* JADX INFO: renamed from: vf */
                public void mo31472vf(AbstractC10288t abstractC10288t2) {
                    C7454mj.this.m31546vf(abstractC10288t2, -1);
                }
            });
            arrayList.add(abstractC10288t);
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: vf */
    public void mo31411vf(@Nullable String str) {
        InterfaceC7276t interfaceC7276t;
        if (this.f31357z != 0 || (interfaceC7276t = this.f31445a) == null) {
            return;
        }
        this.f31357z = 1;
        interfaceC7276t.mo26908vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m31547vf(String str, InterfaceC9670a interfaceC9670a) {
        if (this.f31357z != 1) {
            if (interfaceC9670a != null) {
                interfaceC9670a.mo33314vf(new C7303vf(AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR, C7303vf.m30599vf(AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR)));
            }
        } else if (this.f31345fo) {
            if (interfaceC9670a != null) {
                interfaceC9670a.mo33314vf(new C7303vf(40047, C7303vf.m30599vf(40047)));
            }
        } else {
            this.f31345fo = true;
            this.f31447vf = interfaceC9670a;
            InterfaceC10428vf.vf vfVar = this.f31446qa;
            if (vfVar != null) {
                vfVar.mo50936vf(str);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31544vf(C10105a c10105a, InterfaceC7276t interfaceC7276t) {
        m31407vf(c10105a);
        this.f31445a = interfaceC7276t;
        if (this.f31353t.m49381qa() != null && this.f31353t.m49381qa().m46617lg()) {
            this.f31446qa = mo31396g();
        } else if (interfaceC7276t != null) {
            interfaceC7276t.mo26907vf(new C7303vf(10014, C7303vf.m30599vf(10014)));
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: t */
    public void mo31404t() {
        super.mo31404t();
        this.f31447vf = null;
    }

    /* JADX INFO: renamed from: vf */
    private List<AbstractC10288t> m31541vf(List<AbstractC10288t> list, int i) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        m31540t(list);
        m31539dt();
        final ArrayList arrayList = new ArrayList(list);
        final ArrayList arrayList2 = new ArrayList();
        Iterator<AbstractC10288t> it = list.iterator();
        while (it.hasNext() && arrayList2.size() < i) {
            AbstractC10288t next = it.next();
            next.setCallBack(new AbstractC10288t.vf() { // from class: com.byazt.cx.mj.2
                @Override // com.byazt.p709ux.AbstractC10288t.vf
                /* JADX INFO: renamed from: vf */
                public void mo31471vf() {
                    C7454mj.this.f31350l = true;
                    C10127a c10127a = C7454mj.this.f31353t;
                    if (c10127a != null) {
                        c10127a.m49404vf(arrayList);
                    }
                }

                @Override // com.byazt.p709ux.AbstractC10288t.vf
                /* JADX INFO: renamed from: vf */
                public void mo31472vf(AbstractC10288t abstractC10288t) {
                    int i2 = 0;
                    while (i2 < arrayList2.size() && abstractC10288t != arrayList2.get(i2)) {
                        i2++;
                    }
                    C7454mj.this.m31546vf(abstractC10288t, i2);
                }
            });
            arrayList2.add(next);
            if (C8651a.m40002a()) {
                C8651a.m40003dt(MediationConstant.TAG, "");
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40015vf(this.f31348i, "show") + "返回给开发者最终广告：slotId=" + next.getAdNetworkSlotId() + ",slotType:" + next.getAdNetworkSlotType() + ",cpm=" + next.getCpm() + ",广告类型：" + C10289vf.m50330vf(next.getAdNetworkPlatformId()) + ",ImageMode=" + next.getImageMode() + ",showSort=" + next.getShowSort() + ",isExpressAd=" + next.isExpressAd());
            }
            it.remove();
        }
        m31412vf(arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: vf */
    public void m31546vf(AbstractC10288t abstractC10288t, int i) {
        if (abstractC10288t != null && abstractC10288t.canAdReuse() && C10954vf.m53508vf().m53518dt(this.f31348i, abstractC10288t.getAdNetworkSlotId(), this.f31355w.mo49192i())) {
            C10954vf.m53508vf().m53527vf(abstractC10288t.getAdNetworkSlotId(), this.f31355w, this.f31353t.m49382r(), i == 0, this.f31353t.m49383s(), this.f31353t.m49352ab(), this.f31356y.get());
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31543vf(CopyOnWriteArrayList<AbstractC10288t> copyOnWriteArrayList, AbstractC10288t abstractC10288t) {
        for (AbstractC10288t abstractC10288t2 : copyOnWriteArrayList) {
            if (abstractC10288t2 == abstractC10288t && abstractC10288t2 != null) {
                copyOnWriteArrayList.remove(abstractC10288t2);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m31540t(List<AbstractC10288t> list) {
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
    private void m31539dt() {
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
                            m31542vf(strM46698jq, this.f31353t.m49412z());
                        } else if (c9711fo.m46720tn() == 0) {
                            m31542vf(strM46698jq, this.f31353t.m49371l());
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31542vf(String str, List<AbstractC10288t> list) {
        AbstractC10288t abstractC10288t;
        if (m31538a(str, list) || C10954vf.m53508vf().m53524vf(str, this.f31355w, false) != 3) {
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
    private boolean m31538a(String str, List<AbstractC10288t> list) {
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
