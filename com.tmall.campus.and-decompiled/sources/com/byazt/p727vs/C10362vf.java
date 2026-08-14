package com.byazt.p727vs;

import android.text.TextUtils;
import com.byazt.p364fe.C7762a;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p551nt.C9236mg;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p786yd.C10885vf;
import com.byazt.p795yr.C10954vf;
import com.byazt.p822zs.C11184mj;
import com.byazt.xjb.C10735vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.vs.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1472, 16})
public class C10362vf {

    /* JADX INFO: renamed from: a */
    public static volatile C10362vf f47054a;

    /* JADX INFO: renamed from: vf */
    public final Map<Integer, CopyOnWriteArrayList<C11184mj>> f47056vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: t */
    public final Comparator<C11184mj> f47055t = new Comparator<C11184mj>() { // from class: com.byazt.vs.vf.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(C11184mj c11184mj, C11184mj c11184mj2) {
            AbstractC10288t abstractC10288t;
            if (c11184mj != null && c11184mj2 != null && (abstractC10288t = c11184mj.f51292vf) != null && c11184mj2.f51292vf != null) {
                if (abstractC10288t.getStrategyCpm() > c11184mj2.f51292vf.getStrategyCpm()) {
                    return -1;
                }
                if (c11184mj.f51292vf.getStrategyCpm() < c11184mj2.f51292vf.getStrategyCpm()) {
                    return 1;
                }
                if (c11184mj.f51292vf.getStrategyCpm() == c11184mj2.f51292vf.getStrategyCpm() && c11184mj.f51292vf.getAdNetworkPlatformId() == 1) {
                    return -1;
                }
            }
            return 0;
        }
    };

    private C10362vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10362vf m50603vf() {
        if (f47054a == null) {
            synchronized (C10954vf.class) {
                try {
                    if (f47054a == null) {
                        f47054a = new C10362vf();
                    }
                } finally {
                }
            }
        }
        return f47054a;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m50609vf(C10105a c10105a, List<AbstractC10288t> list) {
        try {
            if (C8155a.m36855a().m41540y()) {
                if (c10105a == null) {
                    return;
                }
                if (c10105a.m49207o()) {
                    return;
                }
                StringBuilder sb = new StringBuilder("广告位：");
                sb.append(c10105a.mo49178c());
                sb.append("  type:");
                sb.append(c10105a.mo49221tn());
                sb.append(" show后把二价广告放入公共缓存池 数量：");
                sb.append(list == null ? "没有二价" : Integer.valueOf(list.size()));
                C8651a.m40003dt(MediationConstant.TAG, sb.toString());
                if (list != null && !list.isEmpty()) {
                    CopyOnWriteArrayList<C11184mj> copyOnWriteArrayList = this.f47056vf.get(Integer.valueOf(c10105a.mo49221tn()));
                    if (copyOnWriteArrayList == null) {
                        copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    }
                    for (AbstractC10288t abstractC10288t : list) {
                        C8651a.m40003dt(MediationConstant.TAG, "广告位：" + c10105a.mo49178c() + "  代码位：" + abstractC10288t.getAdNetworkSlotId() + "   adnName:" + abstractC10288t.getAdnName() + "  loadSort:" + abstractC10288t.getLoadSort() + "  showSort:" + abstractC10288t.getShowSort() + "  ecpm:" + abstractC10288t.getCpm());
                        if (!m50607vf(copyOnWriteArrayList, abstractC10288t)) {
                            copyOnWriteArrayList.add(new C11184mj(abstractC10288t, 0L, c10105a));
                        }
                    }
                    for (C11184mj c11184mj : copyOnWriteArrayList) {
                        if (!c11184mj.m54907i()) {
                            copyOnWriteArrayList.remove(c11184mj);
                        }
                    }
                    C9236mg.m43545vf(copyOnWriteArrayList, this.f47055t);
                    while (3 < copyOnWriteArrayList.size()) {
                        copyOnWriteArrayList.remove(3);
                    }
                    C8651a.m40003dt(MediationConstant.TAG, "广告位：" + c10105a.mo49178c() + "  type:" + c10105a.mo49221tn() + "  公共缓存池二价广告的数量：" + copyOnWriteArrayList.size());
                    this.f47056vf.put(Integer.valueOf(c10105a.mo49221tn()), copyOnWriteArrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized List<C11184mj> m50608vf(C10105a c10105a) {
        if (c10105a == null) {
            return null;
        }
        try {
            CopyOnWriteArrayList<C11184mj> copyOnWriteArrayList = this.f47056vf.get(Integer.valueOf(c10105a.mo49221tn()));
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                int iMo49184e = c10105a.mo49221tn() == 5 ? c10105a.mo49184e() : 1;
                ArrayList arrayList = new ArrayList();
                for (C11184mj c11184mj : copyOnWriteArrayList) {
                    if (arrayList.size() >= iMo49184e) {
                        break;
                    }
                    if (c11184mj.m54908mj() && c11184mj.f51292vf != null) {
                        C8651a.m40000a(MediationConstant.TAG, "--==-- 公共缓存池，广告：" + c11184mj.m54904a() + "  adnName:" + c11184mj.f51292vf.getAdnName() + " showSort:" + c11184mj.f51292vf.getShowSort() + " 暂不可用， 已经被使用中...");
                    }
                    if (m50606vf(c10105a, c11184mj.m54906dt()) && c11184mj.m54907i() && !c11184mj.m54908mj()) {
                        arrayList.add(c11184mj);
                        copyOnWriteArrayList.remove(c11184mj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C11184mj) it.next()).m54905a(true);
                }
                return arrayList;
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static List<AbstractC10288t> m50604vf(C10105a c10105a, List<AbstractC10288t> list, List<AbstractC10288t> list2) {
        if (!C8155a.m36855a().m41540y() || c10105a == null || list == null || list.isEmpty() || list2 == null || list2.isEmpty()) {
            return null;
        }
        int iMo49184e = c10105a.mo49221tn() == 5 ? c10105a.mo49184e() : 1;
        ArrayList arrayList = new ArrayList();
        for (AbstractC10288t abstractC10288t : list2) {
            if (!m50602a(list, abstractC10288t)) {
                if (arrayList.size() >= iMo49184e) {
                    break;
                }
                if (!abstractC10288t.isCustomAd() && !abstractC10288t.isServerBiddingAd() && (!abstractC10288t.isNormalAd() || abstractC10288t.getStrategyCpm() > 0.0d)) {
                    arrayList.add(abstractC10288t);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m50607vf(List<C11184mj> list, AbstractC10288t abstractC10288t) {
        for (C11184mj c11184mj : list) {
            if (c11184mj != null && abstractC10288t != null && c11184mj.f51292vf == abstractC10288t) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m50602a(List<AbstractC10288t> list, AbstractC10288t abstractC10288t) {
        for (AbstractC10288t abstractC10288t2 : list) {
            if (abstractC10288t != null && abstractC10288t2 == abstractC10288t) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m50606vf(C10105a c10105a, C10105a c10105a2) {
        if (c10105a == null || c10105a2 == null || c10105a.mo49221tn() != c10105a2.mo49221tn()) {
            return false;
        }
        if ((c10105a.mo49221tn() == 7 || c10105a.mo49221tn() == 10) && c10105a.mo49190gn() == c10105a2.mo49190gn()) {
            return true;
        }
        return (c10105a.mo49221tn() == 1 || c10105a.mo49221tn() == 5) && c10105a.mo49179cp() == c10105a2.mo49179cp() && c10105a.mo49210p() == c10105a2.mo49210p();
    }

    /* JADX INFO: renamed from: vf */
    public static void m50605vf(C10105a c10105a, String str) {
        if (TextUtils.isEmpty(str) || c10105a == null) {
            return;
        }
        if (TextUtils.isEmpty(c10105a.mo49188fo())) {
            c10105a.mo49219t(c10105a.mo49178c());
        }
        if (str.equals(c10105a.mo49178c())) {
            return;
        }
        C7762a.vf vfVar = new C7762a.vf(new C7762a(c10105a.mo49187fj(), C10735vf.m52725a()));
        vfVar.m34123dt(str);
        c10105a.m49226vf(C10885vf.m53101vf(vfVar.m34141vf()));
    }
}
