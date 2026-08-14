package com.byazt.p680tm;

import android.text.TextUtils;
import com.byazt.p457je.C8511mj;
import com.byazt.p483kk.C8651a;
import com.byazt.p551nt.C9244td;
import com.byazt.p622rc.C9711fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.tm.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1552, 16})
public class C10128vf {

    /* JADX INFO: renamed from: z */
    public List<Integer> f45771z;

    /* JADX INFO: renamed from: t */
    public AtomicInteger f45767t = new AtomicInteger(-1);

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f45762dt = new AtomicBoolean();

    /* JADX INFO: renamed from: vf */
    public final Map<Integer, Boolean> f45768vf = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Map<Integer, Boolean> f45761a = new HashMap();

    /* JADX INFO: renamed from: i */
    public final Map<Integer, AtomicInteger> f45765i = new HashMap();

    /* JADX INFO: renamed from: w */
    public final AtomicInteger f45769w = new AtomicInteger();

    /* JADX INFO: renamed from: mj */
    public final AtomicInteger f45766mj = new AtomicInteger();

    /* JADX INFO: renamed from: y */
    public final AtomicInteger f45770y = new AtomicInteger();

    /* JADX INFO: renamed from: g */
    public final List<String> f45764g = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: fo */
    public final AtomicInteger f45763fo = new AtomicInteger(-1000);

    /* JADX INFO: renamed from: vf */
    public List<Integer> m49427vf() {
        return this.f45771z;
    }

    /* JADX INFO: renamed from: vf */
    public void m49431vf(List<Integer> list) {
        this.f45771z = list;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m49428vf(int i) {
        this.f45767t.set(i);
    }

    /* JADX INFO: renamed from: a */
    public synchronized int m49413a() {
        return this.f45767t.get();
    }

    /* JADX INFO: renamed from: t */
    public synchronized boolean m49425t() {
        return m49413a() > 0;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m49414a(int i) {
        try {
            if (this.f45763fo.get() < i) {
                this.f45763fo.set(i);
            }
            this.f45768vf.put(Integer.valueOf(i), Boolean.TRUE);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    public synchronized boolean m49426t(int i) {
        Boolean bool = this.f45768vf.get(Integer.valueOf(i));
        if (bool != null) {
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public synchronized void m49416dt(int i) {
        this.f45761a.put(Integer.valueOf(i), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: i */
    public synchronized boolean m49421i(int i) {
        Boolean bool = this.f45761a.get(Integer.valueOf(i));
        if (bool != null) {
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public synchronized void m49415dt() {
        this.f45762dt.set(true);
    }

    /* JADX INFO: renamed from: i */
    public synchronized boolean m49420i() {
        return this.f45762dt.get();
    }

    /* JADX INFO: renamed from: w */
    public synchronized boolean m49434w() {
        AtomicInteger atomicInteger = this.f45765i.get(-100);
        if (atomicInteger == null) {
            return false;
        }
        return atomicInteger.get() == 0;
    }

    /* JADX INFO: renamed from: mj */
    public synchronized boolean m49424mj() {
        AtomicInteger atomicInteger = this.f45765i.get(0);
        if (atomicInteger == null) {
            return false;
        }
        return atomicInteger.get() == 0;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m49429vf(int i, int i2) {
        this.f45765i.put(Integer.valueOf(i), new AtomicInteger(i2));
    }

    /* JADX INFO: renamed from: w */
    public synchronized int m49433w(int i) {
        AtomicInteger atomicInteger = this.f45765i.get(Integer.valueOf(i));
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    /* JADX INFO: renamed from: mj */
    public synchronized void m49423mj(int i) {
        this.f45769w.set(i);
    }

    /* JADX INFO: renamed from: y */
    public synchronized boolean m49436y() {
        return this.f45769w.get() == 0;
    }

    /* JADX INFO: renamed from: y */
    public synchronized void m49435y(int i) {
        this.f45766mj.set(i);
    }

    /* JADX INFO: renamed from: g */
    public synchronized boolean m49419g() {
        return this.f45766mj.get() == 0;
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m49418g(int i) {
        this.f45770y.set(i);
    }

    /* JADX INFO: renamed from: fo */
    public synchronized boolean m49417fo() {
        return this.f45770y.get() == 0;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m49430vf(int i, String str) {
        try {
            AtomicInteger atomicInteger = this.f45765i.get(Integer.valueOf(i));
            if (atomicInteger != null && atomicInteger.get() != 0) {
                atomicInteger.decrementAndGet();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f45764g.add(str);
            if (i < -100 && this.f45766mj.get() != 0) {
                this.f45766mj.decrementAndGet();
            }
            if (i > 0 && this.f45770y.get() != 0) {
                this.f45770y.decrementAndGet();
            }
            if (this.f45769w.get() != 0) {
                this.f45769w.decrementAndGet();
            } else {
                C8651a.m40003dt(MediationConstant.TAG, "decrementTotalWaterFall--waterfall数量减少一个 ---不用再减了不然就变成-1了");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m49432vf(List<C9711fo> list, List<C9711fo> list2, List<C9711fo> list3) {
        int size;
        if (list != null) {
            try {
                if (list.size() != 0) {
                    List<C9711fo> listM39001a = C8511mj.m39001a(list);
                    int i = 0;
                    if (C9244td.m43603vf(listM39001a)) {
                        size = 0;
                    } else {
                        size = listM39001a.size();
                        for (C9711fo c9711fo : listM39001a) {
                            Iterator<String> it = this.f45764g.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String next = it.next();
                                    if (!TextUtils.isEmpty(next) && c9711fo != null && next.equals(c9711fo.m46698jq())) {
                                        size--;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (size < 0) {
                        size = 0;
                    }
                    this.f45770y.set(size);
                    int size2 = list.size();
                    if (list2 != null) {
                        size2 += list2.size();
                    }
                    if (list3 != null) {
                        size2 += list3.size();
                    }
                    for (C9711fo c9711fo2 : list) {
                        Iterator<String> it2 = this.f45764g.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                String next2 = it2.next();
                                if (!TextUtils.isEmpty(next2) && c9711fo2 != null && next2.equals(c9711fo2.m46698jq())) {
                                    size2--;
                                    break;
                                }
                            }
                        }
                    }
                    if (!C9244td.m43603vf(list2)) {
                        for (C9711fo c9711fo3 : list2) {
                            Iterator<String> it3 = this.f45764g.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    String next3 = it3.next();
                                    if (!TextUtils.isEmpty(next3) && c9711fo3 != null && next3.equals(c9711fo3.m46698jq())) {
                                        size2--;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (!C9244td.m43603vf(list3)) {
                        for (C9711fo c9711fo4 : list3) {
                            Iterator<String> it4 = this.f45764g.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    String next4 = it4.next();
                                    if (!TextUtils.isEmpty(next4) && c9711fo4 != null && next4.equals(c9711fo4.m46698jq())) {
                                        size2--;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (size2 >= 0) {
                        i = size2;
                    }
                    this.f45769w.set(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public synchronized int m49437z() {
        return this.f45763fo.get();
    }

    /* JADX INFO: renamed from: l */
    public synchronized void m49422l() {
        this.f45767t.set(-1);
        this.f45762dt.set(false);
        this.f45768vf.clear();
        this.f45761a.clear();
        this.f45765i.clear();
        this.f45769w.set(0);
        this.f45764g.clear();
        this.f45763fo.set(-1000);
    }
}
