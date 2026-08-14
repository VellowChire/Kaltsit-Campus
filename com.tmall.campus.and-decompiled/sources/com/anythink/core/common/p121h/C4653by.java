package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.anythink.core.common.p202v.C5197k;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.h.by */
/* JADX INFO: loaded from: classes2.dex */
public final class C4653by {

    /* JADX INFO: renamed from: c */
    private String f13109c;

    /* JADX INFO: renamed from: a */
    private final String f13107a = "anythink_" + C4653by.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private int f13108b = 1;

    /* JADX INFO: renamed from: d */
    private ConcurrentHashMap<String, C4647bs> f13110d = new ConcurrentHashMap<>(3);

    /* JADX INFO: renamed from: com.anythink.core.common.h.by$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo9841a(C4647bs c4647bs);
    }

    public C4653by(String str, String str2) {
        this.f13109c = str + "_" + str2;
    }

    /* JADX INFO: renamed from: a */
    public final void m9837a(int i) {
        if (i <= 0) {
            return;
        }
        this.f13108b = i;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m9839a(String str, C4647bs c4647bs) {
        this.f13110d.put(str, c4647bs);
        m9834a();
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m9834a() {
        C4647bs c4647bs;
        if (this.f13110d.entrySet() == null) {
            return;
        }
        if (this.f13110d.size() <= this.f13108b) {
            return;
        }
        final C4647bs[] c4647bsArr = new C4647bs[1];
        m9835a(new a() { // from class: com.anythink.core.common.h.by.1
            @Override // com.anythink.core.common.p121h.C4653by.a
            /* JADX INFO: renamed from: a */
            public final boolean mo9841a(C4647bs c4647bs2) {
                C4647bs[] c4647bsArr2 = c4647bsArr;
                if (c4647bsArr2[0] == null) {
                    c4647bsArr2[0] = c4647bs2;
                } else if (C5197k.m14479a(c4647bs2.m9487e(), c4647bsArr[0].m9487e()) <= 0 && (C5197k.m14479a(c4647bs2.m9487e(), c4647bsArr[0].m9487e()) != 0 || c4647bs2.m9488f() >= c4647bsArr[0].m9488f())) {
                    return true;
                }
                c4647bsArr[0] = c4647bs2;
                return true;
            }
        });
        if (this.f13110d.size() > this.f13108b && (c4647bs = c4647bsArr[0]) != null) {
            this.f13110d.remove(c4647bs.m9481a());
            c4647bsArr[0].m9489g();
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4668j m9836a(final C4605ad c4605ad) {
        final C4668j c4668j = new C4668j();
        final ArrayList arrayList = new ArrayList(3);
        c4668j.f13264a = arrayList;
        m9835a(new a() { // from class: com.anythink.core.common.h.by.2
            @Override // com.anythink.core.common.p121h.C4653by.a
            /* JADX INFO: renamed from: a */
            public final boolean mo9841a(C4647bs c4647bs) {
                if (!c4668j.f13266c && c4647bs.m9486d()) {
                    c4668j.f13266c = true;
                }
                C4655c c4655cM9485c = c4647bs.m9485c();
                if (c4655cM9485c != null) {
                    if (arrayList.size() != 0) {
                        int i = 0;
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (C5197k.m14479a(c4655cM9485c.m9859e().getUnitGroupInfo(), ((C4655c) arrayList.get(i)).m9859e().getUnitGroupInfo()) < 0) {
                                arrayList.add(i, c4655cM9485c);
                                break;
                            }
                            if (i == arrayList.size() - 1) {
                                arrayList.add(c4655cM9485c);
                                break;
                            }
                            i++;
                        }
                    } else {
                        arrayList.add(c4655cM9485c);
                    }
                    C4605ad c4605adM9612Y = c4655cM9485c.m9859e().getUnitGroupInfo().m9612Y();
                    C4605ad c4605ad2 = c4605ad;
                    if (c4605ad2 != null && c4605adM9612Y != null && TextUtils.equals(c4605ad2.token, c4605adM9612Y.token)) {
                        c4668j.f13265b = c4655cM9485c;
                    }
                }
                return true;
            }
        });
        return c4668j;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m9840b(final int i) {
        m9835a(new a() { // from class: com.anythink.core.common.h.by.3
            @Override // com.anythink.core.common.p121h.C4653by.a
            /* JADX INFO: renamed from: a */
            public final boolean mo9841a(C4647bs c4647bs) {
                c4647bs.m9482a(i);
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m9838a(C4655c c4655c) {
        if (this.f13110d == null) {
            return;
        }
        if (c4655c != null) {
            C4647bs c4647bs = this.f13110d.get(c4655c.m9863i().m9533aP());
            if (c4647bs != null) {
                c4647bs.m9483a(c4655c);
                if (c4647bs.m9484b() == 0) {
                    this.f13110d.remove(c4647bs.m9481a());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m9835a(a aVar) {
        try {
            ConcurrentHashMap<String, C4647bs> concurrentHashMap = this.f13110d;
            if (concurrentHashMap == null) {
                return;
            }
            Set<Map.Entry<String, C4647bs>> setEntrySet = concurrentHashMap.entrySet();
            if (setEntrySet == null) {
                return;
            }
            for (Map.Entry<String, C4647bs> entry : setEntrySet) {
                C4647bs value = entry.getValue();
                C4655c c4655cM9485c = value.m9485c();
                if (c4655cM9485c != null && c4655cM9485c.m9865k()) {
                    entry.getKey();
                    aVar.mo9841a(value);
                } else {
                    this.f13110d.remove(entry.getKey());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
