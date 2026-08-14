package com.meizu.cloud.pushsdk.p1195d.p1200d;

import com.meizu.cloud.pushsdk.p1195d.p1196a.C16628c;
import com.meizu.cloud.pushsdk.p1195d.p1196a.InterfaceC16626a;
import com.meizu.cloud.pushsdk.p1195d.p1197b.C16633c;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16651c;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.d.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16643c implements InterfaceC16644d {

    /* JADX INFO: renamed from: a */
    public final int f61964a;

    /* JADX INFO: renamed from: b */
    public final AtomicLong f61965b = new AtomicLong(0);

    /* JADX INFO: renamed from: c */
    public final Map<Long, byte[]> f61966c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    public final List<Long> f61967d = new CopyOnWriteArrayList();

    public C16643c(int i) {
        this.f61964a = i;
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1200d.InterfaceC16644d
    /* JADX INFO: renamed from: a */
    public void mo72873a(InterfaceC16626a interfaceC16626a) {
        m72882b(interfaceC16626a);
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1200d.InterfaceC16644d
    /* JADX INFO: renamed from: a */
    public boolean mo72874a() {
        return true;
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1200d.InterfaceC16644d
    /* JADX INFO: renamed from: a */
    public boolean mo72875a(long j) {
        return this.f61967d.remove(Long.valueOf(j)) && this.f61966c.remove(Long.valueOf(j)) != null;
    }

    /* JADX INFO: renamed from: b */
    public long m72882b(InterfaceC16626a interfaceC16626a) {
        byte[] bArrM72869a = C16641a.m72869a((Map<String, String>) interfaceC16626a.mo72790a());
        long andIncrement = this.f61965b.getAndIncrement();
        this.f61967d.add(Long.valueOf(andIncrement));
        this.f61966c.put(Long.valueOf(andIncrement), bArrM72869a);
        return andIncrement;
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1200d.InterfaceC16644d
    /* JADX INFO: renamed from: c */
    public long mo72878c() {
        return this.f61967d.size();
    }

    @Override // com.meizu.cloud.pushsdk.p1195d.p1200d.InterfaceC16644d
    /* JADX INFO: renamed from: d */
    public C16633c mo72879d() {
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        int iMo72878c = (int) mo72878c();
        int i = this.f61964a;
        if (iMo72878c > i) {
            iMo72878c = i;
        }
        for (int i2 = 0; i2 < iMo72878c; i2++) {
            Long l = this.f61967d.get(i2);
            if (l != null) {
                C16628c c16628c = new C16628c();
                c16628c.m72796a(C16641a.m72868a(this.f61966c.get(l)));
                C16651c.m72926c("MemoryStore", " current key " + l + " payload " + c16628c, new Object[0]);
                linkedList.add(l);
                arrayList.add(c16628c);
            }
        }
        return new C16633c(arrayList, linkedList);
    }
}
