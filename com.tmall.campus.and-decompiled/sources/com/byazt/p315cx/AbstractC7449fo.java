package com.byazt.p315cx;

import android.app.Activity;
import android.content.Context;
import com.byazt.p288bt.InterfaceC7273a;
import com.byazt.p305cl.C7406a;
import com.byazt.p457je.C8514w;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p512lz.C8876vf;
import com.byazt.p538nc.C9114ju;
import com.byazt.p538nc.C9115l;
import com.byazt.p551nt.C9234l;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p622rc.C9712g;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p727vs.C10362vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.byazt.p822zs.C11182dt;
import com.byazt.p822zs.C11184mj;
import com.byazt.zjs.C11074a;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.cx.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, 88})
public abstract class AbstractC7449fo extends AbstractC7447a {

    /* JADX INFO: renamed from: cz */
    public boolean f31386cz;

    /* JADX INFO: renamed from: jq */
    public boolean f31387jq;

    /* JADX INFO: renamed from: com.byazt.cx.fo$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo31456vf();
    }

    /* JADX INFO: renamed from: ot */
    public boolean mo31441ot() {
        return false;
    }

    public AbstractC7449fo(Context context) {
        super(context);
        this.f31386cz = false;
        this.f31387jq = false;
    }

    /* JADX INFO: renamed from: pw */
    public boolean m31449pw() {
        return this.f31386cz;
    }

    /* JADX INFO: renamed from: vf */
    public void m31454vf(boolean z) {
        this.f31386cz = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f A[PHI: r2
  0x001f: PHI (r2v5 boolean) = (r2v2 boolean), (r2v0 boolean) binds: [B:31:0x006c, B:7:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m31453vf(C10127a c10127a) {
        C9709a c9709a;
        boolean z;
        if (this.f31344dt.getAdType() == 10 || this.f31344dt.getAdType() == 8 || this.f31344dt.getAdType() == 7) {
            boolean z2 = (this.f31344dt.adnHasAdVideoCachedApi() && this.f31344dt.isCacheSuccess() && C11182dt.m54866vf().m54884t(this.f31348i, this.f31355w.mo49192i())) ? false : true;
            C10105a c10105a = this.f31355w;
            z = (c10105a == null || !(c10105a.mo49221tn() == 10 || this.f31355w.mo49221tn() == 8) || (c9709a = this.f31352mj) == null || c9709a.m46631qa() == 0) ? z2 : true;
            z = this.f31344dt.getAdNetworkPlatformId() == 4 ? false : z;
        }
        if (this.f31344dt.canAdReuse() && C10954vf.m53508vf().m53518dt(this.f31348i, this.f31344dt.getAdNetworkSlotId(), this.f31355w.mo49192i())) {
            C10954vf.m53508vf().m53527vf(this.f31344dt.getAdNetworkSlotId(), this.f31355w, c10127a != null ? c10127a.m49382r() : null, z, c10127a != null ? c10127a.m49383s() : null, (C9712g) null, this.f31356y.get());
        }
    }

    /* JADX INFO: renamed from: ww */
    public void m31455ww() {
        AbstractC10288t abstractC10288t;
        if (this.f31355w.m49207o() || (abstractC10288t = this.f31344dt) == null || abstractC10288t.getAdNetworkPlatformId() == 4) {
            return;
        }
        C11182dt.m54866vf().m54888vf(this.f31356y.get(), this.f31348i, this.f31355w.mo49192i());
    }

    /* JADX INFO: renamed from: t */
    public void m31450t(final AbstractC10288t abstractC10288t) {
        if (this.f31355w.m49207o()) {
            return;
        }
        C8653i.m40024t(new Runnable() { // from class: com.byazt.cx.fo.1
            @Override // java.lang.Runnable
            public void run() {
                AbstractC10288t abstractC10288t2 = abstractC10288t;
                if (abstractC10288t2 == null || !abstractC10288t2.adnHasAdVideoCachedApi() || !abstractC10288t.isCacheSuccess() || (AbstractC7449fo.this.f31344dt instanceof C7406a)) {
                    return;
                }
                C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40011a(AbstractC7449fo.this.f31348i, abstractC10288t.getAdNetworkSlotId()) + "在show时触发了预加载【" + abstractC10288t.getAdNetWorkName() + "】, loadSort: " + abstractC10288t.getLoadSort() + ", showSort: " + abstractC10288t.getShowSort());
                AbstractC7449fo.this.f31387jq = true;
                C11182dt c11182dtM54866vf = C11182dt.m54866vf();
                Context context = AbstractC7449fo.this.f31356y.get();
                AbstractC7449fo abstractC7449fo = AbstractC7449fo.this;
                c11182dtM54866vf.m54879a(context, abstractC7449fo.f31348i, abstractC7449fo.f31355w.mo49192i());
            }
        });
    }

    @Override // com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: t */
    public void mo31404t() {
        super.mo31404t();
    }

    /* JADX INFO: renamed from: vf */
    public void m31452vf(Activity activity, Object obj, String str, vf vfVar) {
        List<C9711fo> listM31389a = null;
        if (!mo31441ot()) {
            C10923w.m53305vf(this.f31355w);
            if (this.f31350l) {
                C10923w.m53337vf((List<AbstractC10288t>) null, this.f31355w, 0);
                if (vfVar != null) {
                    vfVar.mo31456vf();
                    return;
                }
                return;
            }
        }
        int iM31380a = AbstractC7447a.m31380a(this.f31348i);
        if (iM31380a != 0) {
            C10923w.m53337vf((List<AbstractC10288t>) null, this.f31355w, iM31380a);
            if (vfVar != null) {
                vfVar.mo31456vf();
                return;
            }
            return;
        }
        boolean zM31399ju = m31399ju();
        List<AbstractC10288t> listM49393vf = this.f31353t.m49393vf(true);
        this.f31353t.m49404vf(listM49393vf);
        try {
            listM31389a = m31389a();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        List<C9711fo> list = listM31389a;
        if (list == null || list.size() <= 0 || !m31448vf(list, listM49393vf, zM31399ju, activity, obj, str)) {
            if (listM49393vf != null && listM49393vf.size() > 0) {
                for (AbstractC10288t abstractC10288t : listM49393vf) {
                    if (abstractC10288t != null && (!zM31399ju || abstractC10288t.isCacheSuccess())) {
                        if (m31445a(abstractC10288t, activity, obj, str)) {
                            return;
                        }
                    }
                }
                if (zM31399ju && this.f31344dt == null) {
                    for (AbstractC10288t abstractC10288t2 : listM49393vf) {
                        if (abstractC10288t2 != null && m31445a(abstractC10288t2, activity, obj, str)) {
                            return;
                        }
                    }
                }
            }
            C10923w.m53337vf(listM49393vf, this.f31355w, 0);
            if (vfVar != null) {
                vfVar.mo31456vf();
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private boolean m31446dt(AbstractC10288t abstractC10288t) {
        return !abstractC10288t.isCustomAd() || abstractC10288t.getIsRefresh() == 1;
    }

    /* JADX INFO: renamed from: a */
    private boolean m31445a(AbstractC10288t abstractC10288t, Activity activity, Object obj, String str) {
        if (!abstractC10288t.isReady(this.f31348i) || abstractC10288t.isHasShown()) {
            return false;
        }
        if (mo31441ot()) {
            if (m31446dt(abstractC10288t) && !C8876vf.m41280vf(abstractC10288t.getAdNetWorkName(), abstractC10288t.getAdType(), abstractC10288t.getSubAdType())) {
                C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40011a(this.f31348i, abstractC10288t.getAdNetworkSlotId()) + "弱网情况下没有缓存好的广告,那么直接根据优先级展示，广告类型：" + C10289vf.m50330vf(abstractC10288t.getAdNetworkPlatformId()) + ",isReady()：" + abstractC10288t.isReady(this.f31348i));
                mo31444vf(abstractC10288t, activity, obj, str);
                return true;
            }
            C8651a.m40000a(MediationConstant.TAG, "--==--- 插全屏轮播中，不能轮播的自定义adn跳过");
            return false;
        }
        C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40011a(this.f31348i, abstractC10288t.getAdNetworkSlotId()) + "弱网情况下没有缓存好的广告,那么直接根据优先级展示，广告类型：" + C10289vf.m50330vf(abstractC10288t.getAdNetworkPlatformId()) + ",isReady()：" + abstractC10288t.isReady(this.f31348i));
        mo31444vf(abstractC10288t, activity, obj, str);
        return true;
    }

    /* JADX INFO: renamed from: t */
    private boolean m31447t(AbstractC10288t abstractC10288t, Activity activity, Object obj, String str) {
        if (!abstractC10288t.isReady(this.f31348i) || abstractC10288t.isHasShown()) {
            return false;
        }
        if (mo31441ot()) {
            if (m31446dt(abstractC10288t) && !C8876vf.m41280vf(abstractC10288t.getAdNetWorkName(), abstractC10288t.getAdType(), abstractC10288t.getSubAdType())) {
                C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40011a(this.f31348i, abstractC10288t.getAdNetworkSlotId()) + "弱网情况下没有缓存好的广告,那么直接根据优先级展示，广告类型：" + C10289vf.m50330vf(abstractC10288t.getAdNetworkPlatformId()) + ",isReady()：" + abstractC10288t.isReady(this.f31348i));
                m31391a(abstractC10288t);
                mo31444vf(abstractC10288t, activity, obj, str);
                return true;
            }
            C8651a.m40000a(MediationConstant.TAG, "--==--- cache 插全屏轮播中，不能轮播的自定义adn跳过");
            return false;
        }
        C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40011a(this.f31348i, abstractC10288t.getAdNetworkSlotId()) + "弱网情况下没有缓存好的广告,那么直接根据优先级展示，广告类型：" + C10289vf.m50330vf(abstractC10288t.getAdNetworkPlatformId()) + ",isReady()：" + abstractC10288t.isReady(this.f31348i));
        m31391a(abstractC10288t);
        mo31444vf(abstractC10288t, activity, obj, str);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void mo31444vf(AbstractC10288t abstractC10288t, final Activity activity, final Object obj, final String str) {
        this.f31344dt = abstractC10288t;
        C8653i.m40024t(new Runnable() { // from class: com.byazt.cx.fo.2
            @Override // java.lang.Runnable
            public void run() {
                AbstractC7449fo abstractC7449fo = AbstractC7449fo.this;
                AbstractC10288t abstractC10288t2 = abstractC7449fo.f31344dt;
                if (abstractC10288t2 != null) {
                    InterfaceC7273a interfaceC7273a = abstractC7449fo.f31349ju;
                    if (interfaceC7273a != null) {
                        abstractC10288t2.setTTAdAppDownloadListener(interfaceC7273a);
                    }
                    AbstractC7449fo abstractC7449fo2 = AbstractC7449fo.this;
                    C11074a c11074a = abstractC7449fo2.f31347h;
                    if (c11074a != null) {
                        abstractC7449fo2.f31344dt.setAdInteractionListener(c11074a);
                    }
                    AbstractC7449fo abstractC7449fo3 = AbstractC7449fo.this;
                    abstractC7449fo3.f31353t.m49357dt(abstractC7449fo3.f31344dt);
                    AbstractC7449fo.this.f31344dt.setHasShown(true);
                    AbstractC7449fo abstractC7449fo4 = AbstractC7449fo.this;
                    abstractC7449fo4.f31344dt.setTTAdatperCallback(abstractC7449fo4.f31346g);
                    if (AbstractC7449fo.this.f31344dt.canAdReuse()) {
                        C10954vf c10954vfM53508vf = C10954vf.m53508vf();
                        AbstractC7449fo abstractC7449fo5 = AbstractC7449fo.this;
                        if (c10954vfM53508vf.m53518dt(abstractC7449fo5.f31348i, abstractC7449fo5.f31344dt.getAdNetworkSlotId(), AbstractC7449fo.this.m31398jq())) {
                            AbstractC7449fo abstractC7449fo6 = AbstractC7449fo.this;
                            AbstractC10288t abstractC10288t3 = abstractC7449fo6.f31344dt;
                            C8514w.m39018vf(abstractC10288t3, abstractC7449fo6.f31348i, abstractC10288t3.getAdNetworkSlotId());
                        }
                    }
                    List<AbstractC10288t> listM49393vf = AbstractC7449fo.this.f31353t.m49393vf(true);
                    C10954vf c10954vfM53508vf2 = C10954vf.m53508vf();
                    AbstractC7449fo abstractC7449fo7 = AbstractC7449fo.this;
                    String str2 = abstractC7449fo7.f31348i;
                    C10105a c10105a = abstractC7449fo7.f31355w;
                    c10954vfM53508vf2.m53530vf(listM49393vf, str2, c10105a, c10105a.mo49192i(), AbstractC7449fo.this.f31344dt);
                    StringBuilder sb = new StringBuilder();
                    sb.append(C8652dt.m40015vf(AbstractC7449fo.this.f31348i, "show"));
                    sb.append("展示的广告类型：");
                    sb.append(C10289vf.m50330vf(AbstractC7449fo.this.f31344dt.getAdNetworkPlatformId()));
                    sb.append(",slotId：");
                    sb.append(AbstractC7449fo.this.f31344dt.getAdNetworkSlotId());
                    sb.append(",slotType:");
                    sb.append(AbstractC7449fo.this.f31344dt.getAdNetworkSlotType());
                    sb.append(",isReady()：");
                    AbstractC7449fo abstractC7449fo8 = AbstractC7449fo.this;
                    sb.append(abstractC7449fo8.f31344dt.isReady(abstractC7449fo8.f31348i));
                    sb.append("，是否为缓存广告:");
                    sb.append(AbstractC7449fo.this.f31344dt.isCacheSuccess());
                    C8651a.m40009vf(MediationConstant.TAG, sb.toString());
                    AbstractC7449fo.this.f31344dt.showAd(activity, obj, str);
                    C9114ju.m42779vf().m42786a(AbstractC7449fo.this.f31348i);
                    C9115l c9115lM42801vf = C9115l.m42801vf();
                    AbstractC7449fo abstractC7449fo9 = AbstractC7449fo.this;
                    c9115lM42801vf.m42805a(abstractC7449fo9.f31348i, abstractC7449fo9.f31344dt.getAdNetworkSlotId());
                    AbstractC7449fo.this.f31350l = true;
                    if (AbstractC7449fo.this.f31344dt != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(AbstractC7449fo.this.f31344dt);
                        if (AbstractC7449fo.this.f31355w.mo49221tn() == 7 || AbstractC7449fo.this.f31355w.mo49221tn() == 10) {
                            C10362vf c10362vfM50603vf = C10362vf.m50603vf();
                            C10105a c10105a2 = AbstractC7449fo.this.f31355w;
                            c10362vfM50603vf.m50609vf(c10105a2, C10362vf.m50604vf(c10105a2, arrayList, listM49393vf));
                        }
                        AbstractC7449fo.this.m31412vf(arrayList);
                    }
                    AbstractC7449fo abstractC7449fo10 = AbstractC7449fo.this;
                    C10923w.m53330vf(abstractC7449fo10.f31344dt, abstractC7449fo10.f31355w, false, abstractC7449fo10.mo31441ot() ? 1 : 0);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private boolean m31448vf(List<C9711fo> list, List<AbstractC10288t> list2, boolean z, Activity activity, Object obj, String str) {
        AbstractC10288t abstractC10288t;
        AbstractC10288t abstractC10288t2;
        HashMap<String, AbstractC10288t> mapM31388a = m31388a(list2);
        for (C9711fo c9711fo : list) {
            if (c9711fo != null) {
                String strM46698jq = c9711fo.m46698jq();
                AbstractC10288t abstractC10288t3 = mapM31388a.get(strM46698jq);
                if (abstractC10288t3 != null) {
                    if (z) {
                        if (abstractC10288t3.isCacheSuccess() && m31445a(abstractC10288t3, activity, obj, str)) {
                            return true;
                        }
                    } else if (m31445a(abstractC10288t3, activity, obj, str)) {
                        return true;
                    }
                }
                if (c9711fo.m46678c() && C10954vf.m53508vf().m53518dt(this.f31348i, strM46698jq, this.f31355w.mo49192i()) && C10954vf.m53508vf().m53524vf(strM46698jq, this.f31355w, false) == 3) {
                    C10954vf c10954vfM53508vf = C10954vf.m53508vf();
                    C10105a c10105a = this.f31355w;
                    List<C11184mj> listM53526vf = c10954vfM53508vf.m53526vf(strM46698jq, c10105a, c10105a.mo49192i());
                    if (listM53526vf != null && listM53526vf.size() > 0 && (abstractC10288t2 = listM53526vf.get(0).f51292vf) != null) {
                        if (z) {
                            if (abstractC10288t2.isCacheSuccess() && m31447t(abstractC10288t2, activity, obj, str)) {
                                return true;
                            }
                        } else if (m31447t(abstractC10288t2, activity, obj, str)) {
                            return true;
                        }
                    }
                }
            }
        }
        if (z && this.f31344dt == null) {
            for (C9711fo c9711fo2 : list) {
                if (c9711fo2 != null) {
                    String strM46698jq2 = c9711fo2.m46698jq();
                    AbstractC10288t abstractC10288t4 = mapM31388a.get(strM46698jq2);
                    if (abstractC10288t4 != null && m31445a(abstractC10288t4, activity, obj, str)) {
                        return true;
                    }
                    if (c9711fo2.m46678c() && C10954vf.m53508vf().m53518dt(this.f31348i, strM46698jq2, this.f31355w.mo49192i()) && C10954vf.m53508vf().m53524vf(strM46698jq2, this.f31355w, false) == 3) {
                        C10954vf c10954vfM53508vf2 = C10954vf.m53508vf();
                        C10105a c10105a2 = this.f31355w;
                        List<C11184mj> listM53526vf2 = c10954vfM53508vf2.m53526vf(strM46698jq2, c10105a2, c10105a2.mo49192i());
                        if (listM53526vf2 != null && listM53526vf2.size() > 0 && (abstractC10288t = listM53526vf2.get(0).f51292vf) != null && m31447t(abstractC10288t, activity, obj, str)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: td */
    public boolean m31451td() {
        List<C9711fo> listM31389a;
        try {
            listM31389a = m31389a();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            listM31389a = null;
        }
        return C9234l.m43537vf(this.f31353t.m49412z(), this.f31353t.m49366h(), this.f31353t.m49371l(), this.f31355w, this.f31350l, this.f31348i, this.f31355w.mo49192i(), listM31389a);
    }
}
