package com.byazt.p795yr;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.byazt.p291bw.C7303vf;
import com.byazt.p300cg.C7341a;
import com.byazt.p420hs.C8155a;
import com.byazt.p457je.C8512t;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p511lx.InterfaceC8873vf;
import com.byazt.p514ma.InterfaceC8889vf;
import com.byazt.p517md.C8908t;
import com.byazt.p538nc.C9121z;
import com.byazt.p551nt.C9236mg;
import com.byazt.p551nt.C9248ww;
import com.byazt.p622rc.C9711fo;
import com.byazt.p622rc.C9712g;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.AbstractC10174z;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p711uz.C10294vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p822zs.C11184mj;
import com.byazt.p822zs.C11186vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.byazt.yr.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 470, 16})
public class C10954vf extends C10294vf {

    /* JADX INFO: renamed from: y */
    public static volatile C10954vf f50048y;

    /* JADX INFO: renamed from: vf */
    public final String[] f50055vf = {MediationConstant.ADN_UNITY, "ks"};

    /* JADX INFO: renamed from: a */
    public final Map<String, Integer> f50049a = new HashMap();

    /* JADX INFO: renamed from: t */
    public final Map<String, Integer> f50054t = new HashMap();

    /* JADX INFO: renamed from: dt */
    public final Map<String, CopyOnWriteArrayList<C11184mj>> f50050dt = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i */
    public final Map<String, C9711fo> f50052i = new HashMap();

    /* JADX INFO: renamed from: w */
    public final Map<String, String> f50056w = new HashMap();

    /* JADX INFO: renamed from: mj */
    public final Map<String, Integer> f50053mj = new HashMap();

    /* JADX INFO: renamed from: g */
    public final Comparator<C11184mj> f50051g = new Comparator<C11184mj>() { // from class: com.byazt.yr.vf.4
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(C11184mj c11184mj, C11184mj c11184mj2) {
            AbstractC10288t abstractC10288t;
            if (c11184mj == null || c11184mj2 == null || (abstractC10288t = c11184mj.f51292vf) == null || c11184mj2.f51292vf == null) {
                return 0;
            }
            return ((int) abstractC10288t.getFillTime()) - ((int) c11184mj2.f51292vf.getFillTime());
        }
    };

    private C10954vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10954vf m53508vf() {
        if (f50048y == null) {
            synchronized (C10954vf.class) {
                try {
                    if (f50048y == null) {
                        f50048y = new C10954vf();
                    }
                } finally {
                }
            }
        }
        return f50048y;
    }

    /* JADX INFO: renamed from: t */
    public void m53522t(String str, String str2, int i) {
        this.f50049a.put(str + "_" + str2, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: dt */
    public boolean m53518dt(String str, String str2, int i) {
        if (i == 2) {
            return false;
        }
        Integer num = this.f50049a.get(str + "_" + str2);
        return num != null && (num.intValue() == 1 || num.intValue() == 2);
    }

    /* JADX INFO: renamed from: i */
    public int m53519i(String str, String str2, int i) {
        if (i == 2) {
            return 0;
        }
        Integer num = this.f50049a.get(str + "_" + str2);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public void m53531w(String str, String str2, int i) {
        this.f50054t.put(str + "_" + str2, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: t */
    public boolean m53523t(String str, String str2) {
        Integer num = this.f50054t.get(str + "_" + str2);
        return num != null && num.intValue() == 1;
    }

    /* JADX INFO: renamed from: vf */
    public void m53528vf(String str, String str2, C9711fo c9711fo, int i) {
        if (c9711fo != null) {
            this.f50052i.put(str + "_" + str2, c9711fo);
        }
        this.f50053mj.put(str2, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: dt */
    public void m53517dt(String str, String str2) {
        this.f50056w.put(str, str2);
    }

    /* JADX INFO: renamed from: i */
    public C9711fo m53520i(String str, String str2) {
        return this.f50052i.get(str + "_" + str2);
    }

    /* JADX INFO: renamed from: vf */
    public String m53525vf(String str) {
        return this.f50056w.get(str);
    }

    /* JADX INFO: renamed from: a */
    public void m53516a() {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.yr.vf.1
            @Override // java.lang.Runnable
            public void run() {
                int i;
                int iMo49184e;
                String strMo49178c;
                C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用lowMemory，start clean");
                int i2 = 0;
                int i3 = 0;
                for (Map.Entry entry : C10954vf.this.f50050dt.entrySet()) {
                    List<C11184mj> list = (List) entry.getValue();
                    if (list != null && list.size() > 0) {
                        C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用lowMemory，adnSlotId: " + ((String) entry.getKey()) + ", 清理前, 缓存总数: " + list.size());
                        int i4 = 1;
                        int i5 = 0;
                        for (C11184mj c11184mj : list) {
                            if (c11184mj != null && c11184mj.f51292vf != null) {
                                if (c11184mj.m54906dt() == null) {
                                    iMo49184e = i4;
                                    strMo49178c = "";
                                } else {
                                    strMo49178c = c11184mj.m54906dt().mo49178c();
                                    iMo49184e = c11184mj.m54906dt().mo49184e();
                                }
                                if (c11184mj.f51292vf.isHasShown() || !c11184mj.f51292vf.isReady(strMo49178c)) {
                                    list.remove(c11184mj);
                                    i5++;
                                }
                                i4 = iMo49184e;
                            }
                        }
                        if (list.size() > i4) {
                            C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用lowMemory，adnSlotId: " + ((String) entry.getKey()) + ", 清理无效广告后仍需清理，缓存总数: " + list.size() + "，adCount: " + i4 + ", invalidCnt: " + i5);
                            i = 0;
                            for (C11184mj c11184mj2 : list) {
                                if (list.size() <= i4) {
                                    break;
                                }
                                list.remove(c11184mj2);
                                i++;
                            }
                        } else {
                            i = 0;
                        }
                        C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用lowMemory，adnSlotId: " + ((String) entry.getKey()) + ", 清理后，缓存总数: " + list.size() + ", adCount: " + i4 + ", invalidCnt: " + i5 + ", foceCleanCnt：" + i);
                        i2 += i5;
                        i3 += i;
                    }
                    C9248ww.m43633vf(i2, i3);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m53527vf(final String str, final C10105a c10105a, final Map<String, Object> map, final boolean z, final AbstractC10174z abstractC10174z, final C9712g c9712g, final Context context) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.yr.vf.2
            @Override // java.lang.Runnable
            public void run() {
                String adNetWorkName;
                String strM50331vf;
                C11184mj c11184mj;
                List<C11184mj> list = (List) C10954vf.this.f50050dt.get(str);
                ArrayList arrayList = new ArrayList();
                if (list != null && list.size() > 0) {
                    for (C11184mj c11184mj2 : list) {
                        if (c11184mj2 != null && c11184mj2.f51292vf.isHasShown()) {
                            list.remove(c11184mj2);
                            arrayList.add(c11184mj2);
                        }
                    }
                }
                boolean z2 = false;
                if (C8651a.m40002a()) {
                    if (arrayList.size() <= 0 || (c11184mj = (C11184mj) arrayList.get(0)) == null) {
                        adNetWorkName = "";
                        strM50331vf = adNetWorkName;
                    } else {
                        strM50331vf = C10289vf.m50331vf(c11184mj.f51292vf.getAdType(), c11184mj.f51292vf.getSubAdType());
                        adNetWorkName = c11184mj.f51292vf.getAdNetWorkName();
                    }
                    StringBuilder sb = new StringBuilder("--==-- 广告复用:show时缓存移除 -----：");
                    sb.append(adNetWorkName);
                    sb.append(", ");
                    sb.append(strM50331vf);
                    sb.append(", ");
                    sb.append(str);
                    sb.append(arrayList.size() > 0 ? ", size: " + arrayList.size() : "移除广告数为0");
                    C8651a.m40009vf(MediationConstant.TAG, sb.toString());
                }
                C10105a c10105a2 = c10105a;
                String strMo49178c = c10105a2 != null ? c10105a2.mo49178c() : "";
                C10105a c10105a3 = c10105a;
                int iMo49221tn = c10105a3 != null ? c10105a3.mo49221tn() : 0;
                C10105a c10105a4 = c10105a;
                boolean z3 = c10105a4 == null || c10105a4.mo49221tn() == 1;
                if (!C8155a.m36855a().m41533vf(strMo49178c, str, iMo49221tn) && z) {
                    z2 = true;
                }
                if (!c10105a.m49207o() && z2 && !z3 && C10954vf.this.m53523t(strMo49178c, str)) {
                    C10954vf.this.m53513vf(str, c10105a, (Map<String, Object>) map, context, abstractC10174z, c9712g);
                    return;
                }
                C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:show时预请求取消，因为：已发起waterfall预加载，或feed多广告，或未开启adn预加载，或是banner轮播 --: " + str);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m53530vf(final List<AbstractC10288t> list, final String str, final C10105a c10105a, final int i, final AbstractC10288t abstractC10288t) {
        if (list == null || list.isEmpty() || c10105a == null || TextUtils.isEmpty(str)) {
            return;
        }
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.yr.vf.3
            @Override // java.lang.Runnable
            public void run() {
                for (Map.Entry entry : C10954vf.this.m53507a(list, str, c10105a, i, abstractC10288t).entrySet()) {
                    String str2 = (String) entry.getKey();
                    List<C11184mj> list2 = (List) entry.getValue();
                    if (!TextUtils.isEmpty(str2) && list2 != null && list2.size() > 0) {
                        C10954vf.this.m53529vf(str2, list2, true);
                        C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用，show后放回复用池：adnSlotId:" + str2 + ", 个数：" + list2.size());
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public Map<String, List<C11184mj>> m53507a(List<AbstractC10288t> list, String str, C10105a c10105a, int i, AbstractC10288t abstractC10288t) {
        HashMap map = new HashMap();
        for (AbstractC10288t abstractC10288t2 : list) {
            if (abstractC10288t2 != null && abstractC10288t2 != abstractC10288t) {
                abstractC10288t2.setUseFromCache(false);
            }
            if (abstractC10288t2 != null && abstractC10288t2 != abstractC10288t && m53519i(str, abstractC10288t2.getAdNetworkSlotId(), i) == 2 && abstractC10288t2.isReady(str) && !abstractC10288t2.isHasShown()) {
                List list2 = (List) map.get(abstractC10288t2.getAdNetworkSlotId());
                if (list2 == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new C11184mj(abstractC10288t2, 0L, c10105a));
                    map.put(abstractC10288t2.getAdNetworkSlotId(), arrayList);
                } else {
                    list2.add(new C11184mj(abstractC10288t2, 0L, c10105a));
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public void m53529vf(String str, List<C11184mj> list, boolean z) {
        if (list == null || list.size() <= 0) {
            return;
        }
        CopyOnWriteArrayList<C11184mj> copyOnWriteArrayList = this.f50050dt.get(str);
        if (copyOnWriteArrayList != null) {
            for (C11184mj c11184mj : list) {
                if (!m53514vf(copyOnWriteArrayList, c11184mj)) {
                    copyOnWriteArrayList.add(c11184mj);
                }
            }
        } else {
            this.f50050dt.put(str, new CopyOnWriteArrayList<>(list));
        }
        if (z) {
            C9236mg.m43545vf(this.f50050dt.get(str), this.f50051g);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m53514vf(List<C11184mj> list, C11184mj c11184mj) {
        for (C11184mj c11184mj2 : list) {
            if (c11184mj2 != null && c11184mj != null && c11184mj2.f51292vf == c11184mj.f51292vf) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized List<C11184mj> m53526vf(String str, C10105a c10105a, int i) {
        try {
            CopyOnWriteArrayList<C11184mj> copyOnWriteArrayList = this.f50050dt.get(str);
            if (copyOnWriteArrayList == null) {
                return null;
            }
            int iMo49184e = c10105a != null ? c10105a.mo49184e() : 1;
            ArrayList arrayList = new ArrayList();
            String strMo49178c = "";
            if (c10105a != null) {
                strMo49178c = c10105a.mo49178c();
            }
            int iM53519i = m53519i(strMo49178c, str, i);
            if (iM53519i == 1) {
                for (int i2 = 0; arrayList.size() < iMo49184e && i2 < copyOnWriteArrayList.size(); i2++) {
                    if (!copyOnWriteArrayList.get(i2).m54909t() && C10294vf.m50336vf(copyOnWriteArrayList.get(i2).m54906dt(), c10105a, copyOnWriteArrayList.get(i2).f51292vf)) {
                        arrayList.add(copyOnWriteArrayList.get(i2));
                    }
                }
                for (int i3 = 0; arrayList.size() < iMo49184e && i3 < copyOnWriteArrayList.size(); i3++) {
                    if (copyOnWriteArrayList.get(i3).m54909t() && C10294vf.m50336vf(copyOnWriteArrayList.get(i3).m54906dt(), c10105a, copyOnWriteArrayList.get(i3).f51292vf)) {
                        arrayList.add(copyOnWriteArrayList.get(i3));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C11184mj) it.next()).m54912vf(true);
                }
                C8651a.m40009vf(MediationConstant.TAG, "--==-- 复用模式1，不从复用池移除，获取缓存: " + str + ", " + arrayList.size());
            } else if (iM53519i == 2) {
                for (C11184mj c11184mj : copyOnWriteArrayList) {
                    if (arrayList.size() >= iMo49184e) {
                        break;
                    }
                    if (c11184mj.m54908mj() && c11184mj.f51292vf != null) {
                        C8651a.m40000a(MediationConstant.TAG, "--==-- 复用模式2，广告：" + c11184mj.m54904a() + "  adnName:" + c11184mj.f51292vf.getAdnName() + " showSort:" + c11184mj.f51292vf.getShowSort() + " 暂不可用， 已经被使用中...");
                    }
                    if (C10294vf.m50336vf(c11184mj.m54906dt(), c10105a, c11184mj.f51292vf) && !c11184mj.m54908mj()) {
                        copyOnWriteArrayList.remove(c11184mj);
                        arrayList.add(c11184mj);
                    }
                }
                C8651a.m40009vf(MediationConstant.TAG, "--==-- 复用模式2，从复用池移除，获取缓存: " + str + ", " + arrayList.size());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((C11184mj) it2.next()).m54905a(true);
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a5 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m53506a(String str, C10105a c10105a, boolean z) {
        int i;
        CopyOnWriteArrayList<C11184mj> copyOnWriteArrayList = this.f50050dt.get(str);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            String strMo49178c = c10105a != null ? c10105a.mo49178c() : "";
            ArrayList arrayList = new ArrayList();
            C11184mj c11184mj = null;
            boolean z2 = false;
            for (C11184mj c11184mj2 : copyOnWriteArrayList) {
                Integer numIsReadyStatus = c11184mj2.f51292vf.isReadyStatus();
                int iIntValue = numIsReadyStatus != null ? numIsReadyStatus.intValue() : 0;
                if (iIntValue == 4) {
                    if (m50343vf(strMo49178c, c11184mj2.f51292vf)) {
                        copyOnWriteArrayList.remove(c11184mj2);
                        C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:广告过期了 -------: " + c11184mj2.f51292vf.getAdNetWorkName() + ", adSlotId: " + str);
                        i = 5;
                        if (c11184mj == null) {
                            c11184mj = c11184mj2;
                        }
                        C11186vf c11186vf = new C11186vf();
                        c11186vf.m54916dt(c11184mj2.f51292vf.getLoadSort());
                        c11186vf.m54917i(c11184mj2.f51292vf.getShowSort());
                        c11186vf.m54915a(c11184mj2.f51292vf.getAdNetworkSlotId());
                        c11186vf.m54914a(i);
                        c11186vf.m54920vf(c11184mj2.f51292vf.isHasShown() ? 1 : 0);
                        arrayList.add(c11186vf);
                    }
                    if (!C10294vf.m50336vf(c11184mj2.m54906dt(), c10105a, c11184mj2.f51292vf)) {
                        C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:复用成功：--------" + c11184mj2.f51292vf.getAdNetWorkName() + ", adSlotId: " + str);
                        z2 = true;
                    } else {
                        C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:AdSlot不符合 -------: " + c11184mj2.f51292vf.getAdNetWorkName() + ", adSlotId: " + str);
                        i = 6;
                        if (c11184mj == null) {
                        }
                        C11186vf c11186vf2 = new C11186vf();
                        c11186vf2.m54916dt(c11184mj2.f51292vf.getLoadSort());
                        c11186vf2.m54917i(c11184mj2.f51292vf.getShowSort());
                        c11186vf2.m54915a(c11184mj2.f51292vf.getAdNetworkSlotId());
                        c11186vf2.m54914a(i);
                        c11186vf2.m54920vf(c11184mj2.f51292vf.isHasShown() ? 1 : 0);
                        arrayList.add(c11186vf2);
                    }
                } else {
                    if (iIntValue != 2) {
                        copyOnWriteArrayList.remove(c11184mj2);
                        C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:广告过期了 -------: " + c11184mj2.f51292vf.getAdNetWorkName() + ", adSlotId: " + str);
                        i = 5;
                        if (c11184mj == null) {
                        }
                        C11186vf c11186vf22 = new C11186vf();
                        c11186vf22.m54916dt(c11184mj2.f51292vf.getLoadSort());
                        c11186vf22.m54917i(c11184mj2.f51292vf.getShowSort());
                        c11186vf22.m54915a(c11184mj2.f51292vf.getAdNetworkSlotId());
                        c11186vf22.m54914a(i);
                        c11186vf22.m54920vf(c11184mj2.f51292vf.isHasShown() ? 1 : 0);
                        arrayList.add(c11186vf22);
                    }
                    if (!C10294vf.m50336vf(c11184mj2.m54906dt(), c10105a, c11184mj2.f51292vf)) {
                    }
                }
            }
            if (z2) {
                return 3;
            }
            if (z && c11184mj != null) {
                C10923w.m53311vf(c10105a, c11184mj.f51292vf, m53509vf(arrayList));
            }
            return 2;
        }
        C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:当前没有广告缓存 -------adnSlotId: " + str);
        return 1;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized int m53524vf(String str, C10105a c10105a, boolean z) {
        String strMo49178c;
        if (c10105a != null) {
            try {
                strMo49178c = c10105a.mo49178c();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            strMo49178c = "";
        }
        if (m50338a(strMo49178c, str) == 0) {
            return m53506a(str, c10105a, z);
        }
        CopyOnWriteArrayList<C11184mj> copyOnWriteArrayList = this.f50050dt.get(str);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            C11184mj c11184mj = null;
            ArrayList arrayList = z ? new ArrayList() : null;
            boolean z2 = false;
            for (C11184mj c11184mj2 : copyOnWriteArrayList) {
                int iM50340vf = m50340vf(c11184mj2, c11184mj2.m54906dt(), c10105a, "广告复用");
                if (iM50340vf == -1) {
                    z2 = true;
                } else {
                    if (iM50340vf != 6) {
                        copyOnWriteArrayList.remove(c11184mj2);
                    }
                    if (z) {
                        if (c11184mj == null) {
                            c11184mj = c11184mj2;
                        }
                        C11186vf c11186vf = new C11186vf();
                        c11186vf.m54916dt(c11184mj2.f51292vf.getLoadSort());
                        c11186vf.m54917i(c11184mj2.f51292vf.getShowSort());
                        c11186vf.m54915a(c11184mj2.f51292vf.getAdNetworkSlotId());
                        c11186vf.m54914a(iM50340vf);
                        c11186vf.m54920vf(c11184mj2.f51292vf.isHasShown() ? 1 : 0);
                        arrayList.add(c11186vf);
                    }
                }
            }
            if (z2) {
                return 3;
            }
            if (z && c11184mj != null) {
                C10923w.m53311vf(c10105a, c11184mj.f51292vf, m53509vf(arrayList));
            }
            return 2;
        }
        C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:当前没有广告缓存 -------adnSlotId: " + str);
        return 1;
    }

    /* JADX INFO: renamed from: vf */
    private String m53509vf(List<C11186vf> list) {
        if (list.size() > 0) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i).m54919vf());
                if (i == list.size() - 1) {
                    sb.append("]");
                } else {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
            }
            try {
                return new JSONArray(sb.toString()).toString();
            } catch (JSONException e) {
                C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用：adCannotUseInfo json err: " + e.getMessage());
            }
        }
        return list.size() > 0 ? "json error" : "[]";
    }

    /* JADX INFO: renamed from: t */
    public void m53521t() {
        this.f50050dt.clear();
    }

    /* JADX INFO: renamed from: a */
    public int m53515a(String str) {
        CopyOnWriteArrayList<C11184mj> copyOnWriteArrayList = this.f50050dt.get(str);
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return 0;
        }
        return copyOnWriteArrayList.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m53513vf(String str, C10105a c10105a, Map<String, Object> map, Context context, AbstractC10174z abstractC10174z, C9712g c9712g) {
        String strM41597vf;
        if (c10105a == null) {
            C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:show时预请求取消，adSlot为空 -------: " + str);
            return;
        }
        if (context == null) {
            C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:show时预请求取消，context为null -------: " + str);
            return;
        }
        C9711fo c9711foM53520i = m53520i(c10105a.mo49178c(), str);
        if (c9711foM53520i != null) {
            try {
                strM41597vf = C8908t.m41597vf(c9711foM53520i.m46704mj(), C8908t.m41596vf(c9711foM53520i.m46702lg()), C10289vf.m50331vf(c9711foM53520i.m46699ju(), c9711foM53520i.m46729w()));
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                strM41597vf = null;
            }
        } else {
            strM41597vf = null;
        }
        if (TextUtils.isEmpty(strM41597vf) || !C8908t.m41590a(strM41597vf) || c9711foM53520i == null) {
            C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:show时预请求取消，className或wfcBean为空, className: " + strM41597vf + ", wfcBean: " + c9711foM53520i + ", adnSlotId: " + str);
            return;
        }
        for (String str2 : this.f50055vf) {
            if (TextUtils.equals(str2, c9711foM53520i.m46702lg())) {
                C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:show时预请求取消，" + str2 + "为单例模式 -------: " + str);
                return;
            }
        }
        int iIntValue = this.f50053mj.get(str) != null ? this.f50053mj.get(str).intValue() : -1;
        C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:show时预请求开始 -------: " + str);
        C9885a c9885aM47745vf = C9885a.m47745vf(c9711foM53520i, (InterfaceC8889vf) null);
        c9885aM47745vf.m47777t(4);
        c9885aM47745vf.m47747a(1);
        InterfaceC8873vf interfaceC8873vfM39011vf = C8512t.m39011vf(c9885aM47745vf, c10105a, new vf(c10105a, c9711foM53520i, c9885aM47745vf, c9712g, iIntValue));
        if (interfaceC8873vfM39011vf != null) {
            if (!C9121z.m42840vf().m42846t(c10105a.mo49178c(), c9711foM53520i.m46698jq())) {
                C8651a.m40009vf("TMe", "adn 代码位预请求触发次数拦截............");
                Pair<String, String> pairM42847vf = C9121z.m42840vf().m42847vf(c10105a.mo49178c(), c9711foM53520i.m46698jq());
                if (pairM42847vf != null) {
                    C7341a c7341a = new C7341a(41041, C7303vf.m30599vf(41041), (String) pairM42847vf.second, (String) pairM42847vf.first);
                    C10923w.m53303vf(c9711foM53520i, c10105a, m53508vf().m53525vf(c9711foM53520i.m46698jq()), true, 2, iIntValue, 4, 1, c7341a, -1L, false, false, 0L);
                    C10923w.m53299vf(c7341a, c10105a, c9711foM53520i, iIntValue, 4, 1, m53508vf().m53525vf(c9711foM53520i.m46698jq()), 0L, (String) null, (String) null, (String) null, 0L);
                    return;
                }
                return;
            }
            C10923w.m53303vf(c9711foM53520i, c10105a, m53508vf().m53525vf(c9711foM53520i.m46698jq()), c9885aM47745vf.m47761i(), 3, c9885aM47745vf.m47776t(), 4, 1, null, c9885aM47745vf.m47754dt(), false, false, 0L);
            interfaceC8873vfM39011vf.adnStartLoad(context, c9885aM47745vf, c10105a, C8512t.m39013vf(c9885aM47745vf, c10105a, map));
            C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:show时预请求已发完 -------: " + str);
            return;
        }
        C10923w.m53300vf(c9711foM53520i, c10105a, 4, 1);
    }

    /* JADX INFO: renamed from: com.byazt.yr.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 470, 303})
    public class vf implements InterfaceC8867a {

        /* JADX INFO: renamed from: dt */
        public C9711fo f50074dt;

        /* JADX INFO: renamed from: i */
        public C9885a f50075i;

        /* JADX INFO: renamed from: mj */
        public long f50076mj = System.currentTimeMillis();

        /* JADX INFO: renamed from: t */
        public final C10105a f50077t;

        /* JADX INFO: renamed from: vf */
        public int f50078vf;

        /* JADX INFO: renamed from: w */
        public C9712g f50079w;

        @Override // com.byazt.p511lx.InterfaceC8867a
        public void nativeDislikeClick(AbstractC10288t abstractC10288t, String str) {
        }

        public vf(C10105a c10105a, C9711fo c9711fo, C9885a c9885a, C9712g c9712g, int i) {
            this.f50077t = c10105a;
            this.f50074dt = c9711fo;
            this.f50075i = c9885a;
            this.f50078vf = i;
            this.f50079w = c9712g;
        }

        @Override // com.byazt.p511lx.InterfaceC8867a
        public void notifyLoadSuccess(List<AbstractC10288t> list) {
            if (list == null || list.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (AbstractC10288t abstractC10288t : list) {
                if (abstractC10288t != null) {
                    C9711fo c9711fo = this.f50074dt;
                    C8512t.m39014vf(abstractC10288t, this.f50077t, this.f50075i, this.f50079w, c9711fo != null ? C10954vf.this.m53525vf(c9711fo.m46698jq()) : "");
                    abstractC10288t.setFillTime(SystemClock.elapsedRealtime());
                    arrayList.add(new C11184mj(abstractC10288t, 0L, this.f50077t));
                }
            }
            if (arrayList.size() > 0) {
                AbstractC10288t abstractC10288t2 = ((C11184mj) arrayList.get(0)).f51292vf;
                C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:show时预请求广告load成功 --- " + abstractC10288t2.getAdNetWorkName() + ", adType: " + C10289vf.m50331vf(abstractC10288t2.getAdType(), abstractC10288t2.getSubAdType()) + ", adnSlotId: " + abstractC10288t2.getAdNetworkSlotId() + ", ad个数: " + arrayList.size());
                C10954vf.this.m53529vf(abstractC10288t2.getAdNetworkSlotId(), (List<C11184mj>) arrayList, false);
            }
            C10923w.m53315vf(list.get(0), 20000, "load success", System.currentTimeMillis() - this.f50076mj, this.f50077t, this.f50078vf, list.size(), 0, null, -1L, -1L);
        }

        @Override // com.byazt.p511lx.InterfaceC8867a
        public void notifyLoadFail(C7303vf c7303vf) {
            if (c7303vf != null && this.f50074dt != null) {
                C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:show时预请求广告load失败 --- " + this.f50074dt.m46680cz() + ", " + this.f50074dt.m46698jq() + ", " + C10289vf.m50331vf(this.f50074dt.m46699ju(), this.f50074dt.m46729w()) + ", errCode: " + c7303vf.f30745t + ",msg=" + c7303vf.f30743dt);
                c7303vf.m30601vf("is_dex_adapter", Integer.valueOf(this.f50075i.m47750ab() ? 1 : 0));
            }
            C10923w.m53299vf(c7303vf, this.f50077t, this.f50074dt, this.f50078vf, 4, 1, C10954vf.m53508vf().m53525vf(this.f50074dt.m46698jq()), System.currentTimeMillis() - this.f50076mj, (String) null, (String) null, (String) null, 0L);
        }

        @Override // com.byazt.p511lx.InterfaceC8867a
        public void notifyVideoCache(List<AbstractC10288t> list, C7303vf c7303vf) {
            if (list == null || list.size() <= 0) {
                return;
            }
            for (AbstractC10288t abstractC10288t : list) {
                C9711fo c9711fo = this.f50074dt;
                C8512t.m39014vf(abstractC10288t, this.f50077t, this.f50075i, this.f50079w, c9711fo != null ? C10954vf.this.m53525vf(c9711fo.m46698jq()) : "");
                abstractC10288t.setCacheSuccess(true);
            }
            AbstractC10288t abstractC10288t2 = list.get(0);
            if (abstractC10288t2 != null) {
                C8651a.m40009vf(MediationConstant.TAG, "--==-- 广告复用:show时预请求广告cache成功 --- " + abstractC10288t2.getAdNetWorkName() + ", adType: " + C10289vf.m50331vf(abstractC10288t2.getAdType(), abstractC10288t2.getSubAdType()) + ", adnSlotId: " + abstractC10288t2.getAdNetworkSlotId() + ", ad个数: " + list.size());
            }
            C10923w.m53310vf(this.f50077t, abstractC10288t2, this.f50074dt);
        }
    }
}
