package com.byazt.p449iw;

import com.byazt.p254ad.C6963vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p589pn.C9501vf;
import com.byazt.p629rj.AbstractC9768vf;
import com.byazt.p629rj.C9764a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.byazt.iw.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 609, 16})
public abstract class AbstractC8466vf<T extends InterfaceC7873a> extends AbstractC9768vf {

    /* JADX INFO: renamed from: a */
    public String f37279a;

    /* JADX INFO: renamed from: dt */
    public Queue<T> f37280dt = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: i */
    public Queue<String> f37281i;

    /* JADX INFO: renamed from: t */
    public InterfaceC7877i f37282t;

    /* JADX INFO: renamed from: vf */
    public C9501vf f37283vf;

    /* JADX INFO: renamed from: w */
    public int f37284w;

    public AbstractC8466vf(C9501vf c9501vf, Queue<String> queue, String str, InterfaceC7877i interfaceC7877i) {
        this.f37284w = -1;
        this.f37283vf = c9501vf;
        this.f37281i = queue;
        this.f37282t = interfaceC7877i;
        this.f37279a = str;
        if (interfaceC7877i != null) {
            this.f37284w = interfaceC7877i.mo34790l();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38746a(T t) {
        if (this.f37280dt == null || t == null || !mo38743vf(t)) {
            return;
        }
        if (this.f37284w > 0 && this.f37280dt.size() > this.f37284w) {
            this.f37280dt.poll();
        }
        this.f37280dt.offer(t);
    }

    @Override // com.byazt.p629rj.AbstractC9768vf
    /* JADX INFO: renamed from: a */
    public List<InterfaceC7873a> mo38745a(int i, InterfaceC7873a interfaceC7873a, boolean z, List<String> list, String str) {
        ArrayList arrayList = new ArrayList();
        this.f37280dt.size();
        do {
            T tPoll = this.f37280dt.poll();
            if (tPoll == null) {
                break;
            }
            tPoll.mo34742a(tPoll.mo34746fo() + 1);
            arrayList.add(tPoll);
        } while (arrayList.size() != this.f37283vf.m45438a());
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m38744a(int i, List<T> list, int i2) {
        InterfaceC7873a interfaceC7873a;
        int size = this.f37280dt.size();
        if ((i == -1 || i == 200 || i == 509 || i == -3) && list != null && list.size() != 0 && size != 0) {
            HashMap map = new HashMap();
            for (T t : this.f37280dt) {
                if (t != null) {
                    map.put(t.mo34750t(), t);
                }
            }
            for (T t2 : list) {
                if (t2 != null && (interfaceC7873a = (InterfaceC7873a) map.get(t2.mo34750t())) != null) {
                    try {
                        this.f37280dt.remove(interfaceC7873a);
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                }
            }
        }
        this.f37280dt.size();
    }

    /* JADX INFO: renamed from: vf */
    public C9764a m38749vf(int i, List<T> list, int i2) {
        C9764a c9764a = new C9764a();
        if (list != null && list.size() != 0 && list.get(0) != null && mo38743vf(list.get(0))) {
            m38744a(i, list, i2);
            c9764a.m47076vf(true);
            return c9764a;
        }
        c9764a.m47076vf(false);
        return c9764a;
    }

    @Override // com.byazt.p629rj.AbstractC9768vf
    /* JADX INFO: renamed from: a */
    public boolean mo38747a(int i, String str, InterfaceC7873a interfaceC7873a) {
        int size = this.f37280dt.size();
        int iM45439vf = this.f37283vf.m45439vf();
        C6963vf.m26535a(i);
        return size >= iM45439vf;
    }

    @Override // com.byazt.p629rj.AbstractC9768vf
    /* JADX INFO: renamed from: vf */
    public boolean mo38750vf(String str) {
        return this.f37280dt.size() > 0;
    }

    /* JADX INFO: renamed from: vf */
    public int m38748vf() {
        return this.f37280dt.size();
    }
}
