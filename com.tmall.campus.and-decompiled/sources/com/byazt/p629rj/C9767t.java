package com.byazt.p629rj;

import android.text.TextUtils;
import com.byazt.p254ad.C6962t;
import com.byazt.p254ad.C6963vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.pto.C9524t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.byazt.rj.t */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1001, 15})
public class C9767t implements InterfaceC9766i {

    /* JADX INFO: renamed from: a */
    public final C9765dt f43958a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC7877i f43959dt;

    /* JADX INFO: renamed from: i */
    public C9524t f43960i;

    /* JADX INFO: renamed from: t */
    public final Queue<String> f43961t;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC9766i f43962vf;

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7873a> mo47082vf(int i, InterfaceC7873a interfaceC7873a, boolean z, List<String> list) {
        return null;
    }

    public C9767t(InterfaceC7877i interfaceC7877i, C9524t c9524t) {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.f43961t = concurrentLinkedQueue;
        this.f43959dt = interfaceC7877i;
        this.f43960i = c9524t;
        this.f43962vf = new C9769w(concurrentLinkedQueue, interfaceC7877i);
        this.f43958a = new C9765dt(this.f43959dt);
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public synchronized void mo47084vf(InterfaceC7873a interfaceC7873a, int i, boolean z) {
        if (z) {
            try {
                if (!C6963vf.m26545g(interfaceC7873a, this.f43959dt) || !this.f43960i.m45646dt()) {
                    this.f43962vf.mo47084vf(interfaceC7873a, i, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC7873a != null) {
            this.f43958a.mo47084vf(interfaceC7873a, i, z);
        }
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public synchronized C9764a mo47080vf(int i, List<InterfaceC7873a> list, int i2) {
        C9764a c9764aMo47080vf;
        try {
            Iterator<InterfaceC7873a> it = list.iterator();
            while (it.hasNext()) {
                this.f43961t.remove(it.next().mo34750t());
            }
        } catch (Throwable th) {
            C9764a c9764a = new C9764a();
            c9764a.m47076vf(false);
            c9764a.m47075vf("sending exception:" + th.getMessage());
            C6962t.m26526t(th.getMessage(), this.f43959dt);
        }
        try {
            this.f43962vf.mo47080vf(i, list, i2);
        } catch (Throwable th2) {
            C9764a c9764a2 = new C9764a();
            c9764a2.m47076vf(false);
            c9764a2.m47075vf("mem exception:" + th2.getMessage());
            C6962t.m26526t(th2.getMessage(), this.f43959dt);
        }
        try {
            c9764aMo47080vf = this.f43958a.mo47080vf(i, list, i2);
        } catch (Exception e) {
            C9764a c9764a3 = new C9764a();
            c9764a3.m47076vf(false);
            c9764a3.m47075vf("db exception:" + e.getMessage());
            C6962t.m26526t(e.getMessage(), this.f43959dt);
            c9764aMo47080vf = c9764a3;
        }
        return c9764aMo47080vf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public synchronized List<InterfaceC7873a> mo47081vf(int i, InterfaceC7873a interfaceC7873a, boolean z, String str) {
        List list;
        try {
            List<InterfaceC7873a> listMo47082vf = this.f43962vf.mo47082vf(i, interfaceC7873a, z, (List<String>) null);
            if (listMo47082vf != null && listMo47082vf.size() != 0) {
                int size = listMo47082vf.size();
                list = listMo47082vf;
                if (C6963vf.m26575vf(i)) {
                    List<InterfaceC7873a> listM47083vf = this.f43958a.m47083vf((InterfaceC7873a) listMo47082vf.get(0), size, i, z);
                    list = listMo47082vf;
                    if (listM47083vf != null) {
                        list = listMo47082vf;
                        if (listM47083vf.size() != 0) {
                            listM47083vf.size();
                            HashMap map = new HashMap();
                            for (InterfaceC7873a interfaceC7873a2 : listM47083vf) {
                                map.put(interfaceC7873a2.mo34750t(), interfaceC7873a2);
                            }
                            ArrayList arrayList = new ArrayList(this.f43961t);
                            arrayList.size();
                            for (InterfaceC7873a interfaceC7873a3 : listM47083vf) {
                                Iterator it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (TextUtils.equals(interfaceC7873a3.mo34750t(), (String) it.next())) {
                                            map.remove(interfaceC7873a3.mo34750t());
                                            break;
                                        }
                                    }
                                }
                            }
                            for (InterfaceC7873a interfaceC7873a4 : listMo47082vf) {
                                map.put(interfaceC7873a4.mo34750t(), interfaceC7873a4);
                            }
                            listMo47082vf.clear();
                            Set setKeySet = map.keySet();
                            map.size();
                            Iterator it2 = setKeySet.iterator();
                            while (it2.hasNext()) {
                                listMo47082vf.add(map.get((String) it2.next()));
                            }
                            listM47083vf.clear();
                            list = listMo47082vf;
                        }
                    }
                }
            } else {
                ArrayList<String> arrayList2 = new ArrayList(this.f43961t);
                int size2 = arrayList2.size();
                List<InterfaceC7873a> listMo47082vf2 = this.f43958a.mo47082vf(i, interfaceC7873a, z, arrayList2);
                if (listMo47082vf2 != null && listMo47082vf2.size() != 0) {
                    listMo47082vf2.size();
                    HashMap map2 = new HashMap();
                    for (InterfaceC7873a interfaceC7873a5 : listMo47082vf2) {
                        map2.put(interfaceC7873a5.mo34750t(), interfaceC7873a5);
                    }
                    if (size2 != 0) {
                        for (String str2 : arrayList2) {
                            if (map2.get(str2) != null) {
                                map2.remove(str2);
                            }
                        }
                    }
                    listMo47082vf2.clear();
                    Set setKeySet2 = map2.keySet();
                    map2.size();
                    Iterator it3 = setKeySet2.iterator();
                    while (it3.hasNext()) {
                        listMo47082vf2.add(map2.get((String) it3.next()));
                    }
                }
                list = listMo47082vf2;
            }
            if (list != null && !list.isEmpty()) {
                list.size();
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    this.f43961t.offer(((InterfaceC7873a) it4.next()).mo34750t());
                }
                return list;
            }
            return new ArrayList();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public synchronized boolean mo47085vf(int i, String str, InterfaceC7873a interfaceC7873a) {
        if (this.f43962vf.mo47085vf(i, str, interfaceC7873a)) {
            C6962t.m26523a("_opt", "cacheManager check result : memory meet ".concat(String.valueOf(str)), this.f43959dt);
            return true;
        }
        if (!C6963vf.m26575vf(i) || !this.f43958a.mo47085vf(i, str, interfaceC7873a)) {
            return false;
        }
        C6962t.m26523a("_opt", "cacheManager check result : db meet ".concat(String.valueOf(str)), this.f43959dt);
        return true;
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: vf */
    public int mo47079vf() {
        return this.f43962vf.mo47079vf();
    }

    @Override // com.byazt.p629rj.InterfaceC9766i
    /* JADX INFO: renamed from: a */
    public int mo47078a() {
        return this.f43958a.mo47078a();
    }
}
