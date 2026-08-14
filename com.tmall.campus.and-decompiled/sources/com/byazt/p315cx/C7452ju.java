package com.byazt.p315cx;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.byazt.p264aq.C7036t;
import com.byazt.p288bt.InterfaceC7273a;
import com.byazt.p291bw.C7302t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p392gn.InterfaceC8009i;
import com.byazt.p420hs.C8155a;
import com.byazt.p457je.C8514w;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p517md.C8908t;
import com.byazt.p538nc.C9114ju;
import com.byazt.p538nc.C9115l;
import com.byazt.p538nc.C9121z;
import com.byazt.p551nt.C9224cz;
import com.byazt.p551nt.C9234l;
import com.byazt.p559ob.C9274vf;
import com.byazt.p576oz.C9424dt;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.AbstractC10174z;
import com.byazt.p688tw.C10161fo;
import com.byazt.p688tw.InterfaceC10169qa;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.byazt.p822zs.C11182dt;
import com.byazt.p822zs.C11184mj;
import com.byazt.p824zu.InterfaceC11202a;
import com.byazt.p824zu.InterfaceC11203dt;
import com.byazt.p824zu.InterfaceC11204t;
import com.byazt.zjs.C11074a;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.cx.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, 3})
public class C7452ju extends AbstractC7447a implements InterfaceC8009i {

    /* JADX INFO: renamed from: a */
    public boolean f31404a;

    /* JADX INFO: renamed from: c */
    public boolean f31405c;

    /* JADX INFO: renamed from: cz */
    public InterfaceC11204t f31406cz;

    /* JADX INFO: renamed from: jq */
    public InterfaceC11202a f31407jq;

    /* JADX INFO: renamed from: qa */
    public View f31408qa;

    /* JADX INFO: renamed from: tn */
    public InterfaceC11203dt f31409tn;

    /* JADX INFO: renamed from: vf */
    public boolean f31410vf;

    /* JADX INFO: renamed from: w */
    public View m31492w() {
        return null;
    }

    public C7452ju(Context context) {
        super(context);
        this.f31410vf = false;
        this.f31404a = false;
        this.f31405c = false;
    }

    /* JADX INFO: renamed from: vf */
    public void m31489vf(C10105a c10105a, AbstractC10174z abstractC10174z, InterfaceC11204t interfaceC11204t) {
        m31407vf(c10105a);
        this.f31353t.m49401vf(abstractC10174z);
        this.f31406cz = interfaceC11204t;
        this.f31346g = this;
        this.f31353t.m49382r().put("ad_load_timeout", Integer.valueOf(c10105a.mo49213qa()));
        if (C8155a.m36855a().m41460ab()) {
            C10161fo.m49541vf(new InterfaceC10169qa() { // from class: com.byazt.cx.ju.1
                @Override // com.byazt.p688tw.InterfaceC10169qa
                /* JADX INFO: renamed from: vf */
                public void mo31493vf() {
                    C7452ju.this.mo31396g();
                }
            });
        } else {
            mo31396g();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31490vf(InterfaceC11202a interfaceC11202a) {
        this.f31407jq = interfaceC11202a;
    }

    /* JADX INFO: renamed from: vf */
    public void m31491vf(InterfaceC11203dt interfaceC11203dt) {
        this.f31409tn = interfaceC11203dt;
    }

    /* JADX INFO: renamed from: ot */
    public boolean m31484ot() {
        List<C9711fo> listM31389a;
        try {
            listM31389a = m31389a();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            listM31389a = null;
        }
        return C9234l.m43537vf(this.f31353t.m49412z(), this.f31353t.m49366h(), this.f31353t.m49371l(), this.f31355w, this.f31350l, this.f31348i, this.f31355w.mo49192i(), listM31389a);
    }

    /* JADX INFO: renamed from: cp */
    public View m31480cp() {
        SoftReference<Context> softReference = this.f31356y;
        Context context = softReference != null ? softReference.get() : null;
        if (this.f31408qa == null && context != null) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            m31475a(frameLayout);
            this.f31408qa = frameLayout;
            m31408vf(this.f31344dt);
        }
        return this.f31408qa;
    }

    /* JADX INFO: renamed from: vf */
    public void m31487vf(final ViewGroup viewGroup) {
        final String[] strArr = new String[1];
        final boolean zM41494m = C8155a.m36855a().m41494m();
        if (zM41494m) {
            strArr[0] = C9224cz.m43495vf();
        }
        C8653i.m40024t(new Runnable() { // from class: com.byazt.cx.ju.2
            @Override // java.lang.Runnable
            public void run() {
                C7452ju.this.m31475a(viewGroup);
                if (zM41494m) {
                    C7452ju c7452ju = C7452ju.this;
                    C10923w.m53328vf(c7452ju.f31344dt, c7452ju.f31355w, strArr[0], 2);
                }
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public void m31485p() {
        if (this.f31344dt.canAdReuse() && C10954vf.m53508vf().m53518dt(this.f31348i, this.f31344dt.getAdNetworkSlotId(), m31398jq())) {
            C10954vf.m53508vf().m53527vf(this.f31344dt.getAdNetworkSlotId(), this.f31355w, this.f31353t.m49382r(), true, this.f31353t.m49383s(), this.f31353t.m49352ab(), this.f31356y.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017a  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m31475a(ViewGroup viewGroup) {
        boolean z;
        List<C11184mj> listM53526vf;
        AbstractC10288t abstractC10288t;
        C10923w.m53305vf(this.f31355w);
        List<C9711fo> listM31389a = null;
        if (this.f31350l) {
            C10923w.m53337vf((List<AbstractC10288t>) null, this.f31355w, 0);
            m31476t(new C7303vf(40052, C7303vf.m30599vf(40052)));
            return;
        }
        int iM31380a = AbstractC7447a.m31380a(this.f31348i);
        if (iM31380a != 0) {
            C10923w.m53337vf((List<AbstractC10288t>) null, this.f31355w, iM31380a);
            m31476t(new C7303vf(iM31380a, C7303vf.m30599vf(iM31380a)));
            return;
        }
        List<AbstractC10288t> listM49393vf = this.f31353t.m49393vf(true);
        this.f31353t.m49404vf(listM49393vf);
        if (viewGroup != null) {
            try {
                listM31389a = m31389a();
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
            if (listM31389a == null || listM31389a.size() <= 0) {
                z = false;
            } else {
                HashMap<String, AbstractC10288t> mapM31388a = m31388a(listM49393vf);
                for (C9711fo c9711fo : listM31389a) {
                    if (c9711fo != null) {
                        String strM46698jq = c9711fo.m46698jq();
                        AbstractC10288t abstractC10288t2 = mapM31388a.get(strM46698jq);
                        if (abstractC10288t2 != null && abstractC10288t2.isReady(this.f31348i) && !abstractC10288t2.isHasShown()) {
                            m31479vf(abstractC10288t2, viewGroup);
                        } else if (c9711fo.m46678c() && C10954vf.m53508vf().m53518dt(this.f31348i, strM46698jq, m31398jq()) && C10954vf.m53508vf().m53524vf(strM46698jq, this.f31355w, false) == 3 && (listM53526vf = C10954vf.m53508vf().m53526vf(strM46698jq, this.f31355w, m31398jq())) != null && listM53526vf.size() > 0 && (abstractC10288t = listM53526vf.get(0).f51292vf) != null && abstractC10288t.isReady(this.f31348i) && !abstractC10288t.isHasShown()) {
                            C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40015vf(this.f31348i, "show") + "adSlotId：" + abstractC10288t.getAdNetworkSlotId() + "，广告类型：" + C10289vf.m50330vf(abstractC10288t.getAdNetworkPlatformId()) + ",isReady()：" + abstractC10288t.isReady(this.f31348i));
                            m31391a(abstractC10288t);
                            m31479vf(abstractC10288t, viewGroup);
                        }
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            boolean z2 = z;
            if (!z && listM49393vf != null && listM49393vf.size() > 0) {
                for (AbstractC10288t abstractC10288t3 : listM49393vf) {
                    if (abstractC10288t3 != null && abstractC10288t3.isReady(this.f31348i) && !abstractC10288t3.isHasShown()) {
                        m31479vf(abstractC10288t3, viewGroup);
                        break;
                    }
                }
                if (!z2) {
                }
            } else if (!z2) {
                C10923w.m53337vf(listM49393vf, this.f31355w, 0);
                m31476t(new C7303vf(40052, C7303vf.m30599vf(40052)));
                return;
            }
            this.f31350l = true;
            if (this.f31344dt != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f31344dt);
                m31412vf(arrayList);
            }
            C10923w.m53330vf(this.f31344dt, this.f31355w, false, 0);
            return;
        }
        C10923w.m53337vf(listM49393vf, this.f31355w, 0);
        m31476t(new C7303vf(40052, C7303vf.m30599vf(40052)));
    }

    /* JADX INFO: renamed from: vf */
    private void m31479vf(AbstractC10288t abstractC10288t, ViewGroup viewGroup) {
        this.f31344dt = abstractC10288t;
        if (this.f31404a) {
            abstractC10288t.hideSkipButton();
        }
        InterfaceC7273a interfaceC7273a = this.f31349ju;
        if (interfaceC7273a != null) {
            this.f31344dt.setTTAdAppDownloadListener(interfaceC7273a);
        }
        C11074a c11074a = this.f31347h;
        if (c11074a != null) {
            this.f31344dt.setAdInteractionListener(c11074a);
        }
        this.f31353t.m49357dt(this.f31344dt);
        this.f31344dt.setHasShown(true);
        this.f31344dt.setTTAdatperCallback(this.f31346g);
        if (this.f31344dt.canAdReuse() && C10954vf.m53508vf().m53518dt(this.f31348i, this.f31344dt.getAdNetworkSlotId(), m31398jq())) {
            AbstractC10288t abstractC10288t2 = this.f31344dt;
            C8514w.m39018vf(abstractC10288t2, this.f31348i, abstractC10288t2.getAdNetworkSlotId());
        }
        C10954vf.m53508vf().m53530vf(this.f31353t.m49393vf(false), this.f31348i, this.f31355w, m31398jq(), this.f31344dt);
        C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40015vf(this.f31348i, "show") + "展示的广告类型：" + C10289vf.m50330vf(this.f31344dt.getAdNetworkPlatformId()) + ",slotId：" + this.f31344dt.getAdNetworkSlotId() + ",slotType:" + this.f31344dt.getAdNetworkSlotType());
        C9114ju c9114juM42779vf = C9114ju.m42779vf();
        StringBuilder sb = new StringBuilder();
        sb.append(this.f31348i);
        c9114juM42779vf.m42786a(sb.toString());
        C9115l.m42801vf().m42805a(this.f31348i, this.f31344dt.getAdNetworkSlotId());
        this.f31344dt.showSplashAd(viewGroup);
    }

    @Override // com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: t */
    public void mo31404t() {
        if (this.f31344dt == null) {
            C10954vf c10954vfM53508vf = C10954vf.m53508vf();
            List<AbstractC10288t> listM49393vf = this.f31353t.m49393vf(false);
            String str = this.f31348i;
            C10105a c10105a = this.f31355w;
            c10954vfM53508vf.m53530vf(listM49393vf, str, c10105a, c10105a.mo49192i(), this.f31344dt);
        }
        super.mo31404t();
    }

    @Override // com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: f_ */
    public C7302t mo31394f_() {
        if (this.f31405c) {
            return super.mo31394f_();
        }
        return null;
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: a */
    public void mo31390a(@NonNull C7303vf c7303vf) {
        InterfaceC11204t interfaceC11204t = this.f31406cz;
        if (interfaceC11204t != null) {
            interfaceC11204t.mo27508vf(c7303vf);
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: mj */
    public void mo31402mj() {
        InterfaceC11204t interfaceC11204t = this.f31406cz;
        if (interfaceC11204t != null) {
            interfaceC11204t.mo27507vf();
        }
    }

    @Override // com.byazt.p392gn.InterfaceC8009i
    /* JADX INFO: renamed from: vf */
    public void mo31486vf() {
        InterfaceC11203dt interfaceC11203dt = this.f31409tn;
        if (interfaceC11203dt != null) {
            interfaceC11203dt.mo27520vf();
        }
    }

    @Override // com.byazt.p392gn.InterfaceC8009i
    /* JADX INFO: renamed from: k_ */
    public void mo31482k_() {
        InterfaceC11203dt interfaceC11203dt = this.f31409tn;
        if (interfaceC11203dt != null) {
            interfaceC11203dt.mo27518a();
        }
    }

    @Override // com.byazt.p392gn.InterfaceC8009i
    public Activity getActivity() {
        InterfaceC11203dt interfaceC11203dt = this.f31409tn;
        if (interfaceC11203dt != null) {
            return interfaceC11203dt.getActivity();
        }
        return null;
    }

    @Override // com.byazt.p392gn.InterfaceC8009i
    /* JADX INFO: renamed from: l_ */
    public void mo31483l_() {
        InterfaceC11203dt interfaceC11203dt = this.f31409tn;
        if (interfaceC11203dt != null) {
            interfaceC11203dt.mo27519t();
        }
    }

    @Override // com.byazt.p824zu.InterfaceC11202a
    /* JADX INFO: renamed from: dt */
    public void mo27514dt() {
        String strM43492a;
        long jCurrentTimeMillis;
        InterfaceC11202a interfaceC11202a = this.f31407jq;
        if (interfaceC11202a != null) {
            interfaceC11202a.mo27514dt();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f31344dt)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        String str = strM43492a;
        long j = jCurrentTimeMillis;
        C9274vf.m43820i(this.f31355w.mo49178c());
        AbstractC10288t abstractC10288t = this.f31344dt;
        C10923w.m53320vf(abstractC10288t, this.f31355w, 0, str, j, abstractC10288t.isClickListenRepeatOnce());
    }

    @Override // com.byazt.p824zu.InterfaceC11202a
    /* JADX INFO: renamed from: i */
    public void mo27515i() {
        String strM43492a;
        long jCurrentTimeMillis;
        this.f31405c = true;
        InterfaceC11202a interfaceC11202a = this.f31407jq;
        if (interfaceC11202a != null) {
            interfaceC11202a.mo27515i();
        }
        C9114ju.m42779vf().m42791mj(this.f31348i);
        if (this.f31344dt != null) {
            C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40015vf(this.f31348i, "show_listen") + "adSlotId：" + this.f31344dt.getAdNetworkSlotId() + "，广告类型：" + C10289vf.m50330vf(this.f31344dt.getAdNetworkPlatformId()));
            C9121z.m42840vf().m42845a(this.f31348i, this.f31344dt.getAdNetworkSlotId());
        }
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            C7036t.m27075vf(abstractC10288t.getAdnName(), this.f31348i, this.f31344dt.getAdNetworkSlotId());
        }
        m31485p();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f31344dt)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        C10923w.m53321vf(this.f31344dt, this.f31355w, 0, strM43492a, jCurrentTimeMillis, false, m31392c());
        C9274vf.m43822mj(this.f31355w.mo49178c());
        C9274vf.m43824t(this.f31355w.mo49178c());
        C9424dt.m44994vf(1, this.f31355w.mo49178c(), this.f31344dt.getAdType(), this.f31344dt.getCpm());
        C8908t.m41601vf(this.f31348i, this.f31344dt);
    }

    @Override // com.byazt.p824zu.InterfaceC11202a
    /* JADX INFO: renamed from: vf */
    public void mo27517vf(@NonNull C7303vf c7303vf) {
        String strM43492a;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f31344dt)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        C10923w.m53322vf(this.f31344dt, this.f31355w, c7303vf, 1, 0, strM43492a, jCurrentTimeMillis);
        m31476t(c7303vf);
    }

    @Override // com.byazt.p824zu.InterfaceC11202a
    /* JADX INFO: renamed from: vf */
    public void mo27516vf(int i) {
        InterfaceC11202a interfaceC11202a = this.f31407jq;
        if (interfaceC11202a != null) {
            interfaceC11202a.mo27516vf(1);
        }
        C11182dt.m54866vf().m54888vf(this.f31356y.get(), this.f31348i, m31398jq());
    }

    @Override // com.byazt.p824zu.InterfaceC11202a
    /* JADX INFO: renamed from: a */
    public void mo27513a(int i) {
        InterfaceC11202a interfaceC11202a = this.f31407jq;
        if (interfaceC11202a != null) {
            interfaceC11202a.mo27513a(i);
        }
        C11182dt.m54866vf().m54888vf(this.f31356y.get(), this.f31348i, m31398jq());
    }

    /* JADX INFO: renamed from: vf */
    public void m31488vf(ViewGroup viewGroup, Activity activity) {
        AbstractC10288t abstractC10288t = this.f31344dt;
        if (abstractC10288t != null) {
            abstractC10288t.showSplashCardView(viewGroup, activity);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m31476t(final C7303vf c7303vf) {
        C8653i.m40024t(new Runnable() { // from class: com.byazt.cx.ju.3
            @Override // java.lang.Runnable
            public void run() {
                if (C7452ju.this.f31407jq != null) {
                    C7452ju.this.f31407jq.mo27517vf(c7303vf);
                }
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public void m31481e() {
        this.f31404a = true;
    }
}
