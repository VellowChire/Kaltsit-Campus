package com.anythink.core.p109c;

import android.text.TextUtils;
import com.anythink.core.api.MediationBidManager;
import com.anythink.core.common.p114a.C4521a;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.p109c.p112c.C4509a;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.anythink.core.c.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4517f {

    /* JADX INFO: renamed from: f */
    private static C4517f f10933f;

    /* JADX INFO: renamed from: b */
    ConcurrentHashMap<String, Integer> f10935b;

    /* JADX INFO: renamed from: g */
    private MediationBidManager f10939g;

    /* JADX INFO: renamed from: e */
    private final String f10938e = C4517f.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    ConcurrentHashMap<String, C4605ad> f10934a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    List<Integer> f10936c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d */
    ConcurrentHashMap<String, C4509a> f10937d = new ConcurrentHashMap<>();

    private C4517f() {
    }

    /* JADX INFO: renamed from: a */
    public static C4517f m7755a() {
        if (f10933f == null) {
            f10933f = new C4517f();
        }
        return f10933f;
    }

    /* JADX INFO: renamed from: a */
    private void m7759a(String str, C4652bx c4652bx, C4605ad c4605ad) {
        this.f10934a.put(str + c4605ad.f12461k, c4605ad);
        if (c4652bx.m9689at()) {
            C4521a.m7805a().m7817a(str, c4605ad);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7764a(String str, C4605ad c4605ad) {
        if (c4605ad == null) {
            return;
        }
        C4605ad c4605ad2 = this.f10934a.get(str + c4605ad.f12461k);
        if (c4605ad2 == null || !TextUtils.equals(c4605ad.token, c4605ad2.token)) {
            return;
        }
        this.f10934a.remove(str + c4605ad.f12461k);
    }

    /* JADX INFO: renamed from: a */
    public final C4605ad m7762a(String str, C4652bx c4652bx) {
        C4605ad c4605adM7814a = this.f10934a.get(str + c4652bx.m9576G());
        if (c4652bx.m9689at() && c4605adM7814a == null && (c4605adM7814a = C4521a.m7805a().m7814a(str, c4652bx.m9576G())) != null) {
            this.f10934a.put(str + c4652bx.m9576G(), c4605adM7814a);
        }
        return c4605adM7814a;
    }

    /* JADX INFO: renamed from: b */
    public final C4509a m7766b(String str, C4652bx c4652bx) {
        return this.f10937d.get(str + c4652bx.m9576G());
    }

    /* JADX INFO: renamed from: a */
    private void m7758a(String str, C4652bx c4652bx, C4509a c4509a) {
        this.f10937d.put(str + c4652bx.m9576G(), c4509a);
    }

    /* JADX INFO: renamed from: b */
    private boolean m7761b(String str, C4652bx c4652bx, C4509a c4509a) {
        C4509a c4509a2 = this.f10937d.get(str + c4652bx.m9576G());
        if (c4509a2 == null || c4509a2 != c4509a) {
            return false;
        }
        this.f10937d.remove(str + c4652bx.m9576G());
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m7756a(MediationBidManager mediationBidManager) {
        this.f10939g = mediationBidManager;
    }

    /* JADX INFO: renamed from: b */
    public final MediationBidManager m7765b() {
        return this.f10939g;
    }

    /* JADX INFO: renamed from: a */
    private void m7757a(String str) {
        if (this.f10935b == null) {
            this.f10935b = new ConcurrentHashMap<>();
        }
        this.f10935b.put(str + "_c2sfirstStatus", 1);
    }

    /* JADX INFO: renamed from: b */
    private boolean m7760b(String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.f10935b;
        if (concurrentHashMap == null) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("_c2sfirstStatus");
        return concurrentHashMap.get(sb.toString()) == null;
    }

    /* JADX INFO: renamed from: a */
    public final void m7763a(int i) {
        synchronized (this.f10936c) {
            try {
                if (!this.f10936c.contains(Integer.valueOf(i))) {
                    this.f10936c.add(Integer.valueOf(i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7767b(int i) {
        boolean z;
        synchronized (this.f10936c) {
            z = !this.f10936c.contains(Integer.valueOf(i));
        }
        return z;
    }
}
