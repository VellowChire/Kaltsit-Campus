package com.anythink.core.common.p121h;

import com.anythink.core.p215e.C5273l;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.h.bq */
/* JADX INFO: loaded from: classes2.dex */
public final class C4645bq {

    /* JADX INFO: renamed from: a */
    C5273l f12864a;

    /* JADX INFO: renamed from: b */
    C4672n f12865b;

    /* JADX INFO: renamed from: c */
    List<C4652bx> f12866c;

    /* JADX INFO: renamed from: d */
    List<C4652bx> f12867d;

    /* JADX INFO: renamed from: e */
    List<C4652bx> f12868e;

    /* JADX INFO: renamed from: f */
    List<C4652bx> f12869f;

    /* JADX INFO: renamed from: g */
    List<C4652bx> f12870g;

    /* JADX INFO: renamed from: h */
    int f12871h;

    public C4645bq(C5273l c5273l, C4672n c4672n, int i) {
        this.f12864a = c5273l;
        this.f12865b = c4672n;
        this.f12871h = i;
    }

    /* JADX INFO: renamed from: a */
    public final C5273l m9460a() {
        return this.f12864a;
    }

    /* JADX INFO: renamed from: b */
    public final int m9462b() {
        return this.f12871h;
    }

    /* JADX INFO: renamed from: c */
    public final C4672n m9464c() {
        return this.f12865b;
    }

    /* JADX INFO: renamed from: d */
    public final List<C4652bx> m9466d() {
        return this.f12866c;
    }

    /* JADX INFO: renamed from: a */
    public final void m9461a(List<C4652bx> list) {
        this.f12866c = list;
    }

    /* JADX INFO: renamed from: e */
    public final List<C4652bx> m9468e() {
        return this.f12867d;
    }

    /* JADX INFO: renamed from: b */
    public final void m9463b(List<C4652bx> list) {
        this.f12867d = list;
    }

    /* JADX INFO: renamed from: f */
    public final List<C4652bx> m9470f() {
        return this.f12869f;
    }

    /* JADX INFO: renamed from: c */
    public final void m9465c(List<C4652bx> list) {
        this.f12869f = list;
    }

    /* JADX INFO: renamed from: g */
    public final List<C4652bx> m9471g() {
        return this.f12870g;
    }

    /* JADX INFO: renamed from: d */
    public final void m9467d(List<C4652bx> list) {
        this.f12870g = list;
    }

    /* JADX INFO: renamed from: h */
    public final List<C4652bx> m9472h() {
        return this.f12868e;
    }

    /* JADX INFO: renamed from: e */
    public final void m9469e(List<C4652bx> list) {
        this.f12868e = list;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m9473i() {
        List<C4652bx> list = this.f12866c;
        if (list != null && list.size() > 0) {
            return true;
        }
        List<C4652bx> list2 = this.f12867d;
        if (list2 != null && list2.size() > 0) {
            return true;
        }
        List<C4652bx> list3 = this.f12868e;
        if (list3 != null && list3.size() > 0) {
            return true;
        }
        List<C4652bx> list4 = this.f12869f;
        if (list4 != null && list4.size() > 0) {
            return true;
        }
        List<C4652bx> list5 = this.f12870g;
        return list5 != null && list5.size() > 0;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m9474j() {
        List<C4652bx> list = this.f12869f;
        if (list != null && list.size() > 0) {
            return true;
        }
        List<C4652bx> list2 = this.f12870g;
        return list2 != null && list2.size() > 0;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m9475k() {
        List<C4652bx> list = this.f12866c;
        if (list != null && list.size() > 0) {
            return false;
        }
        List<C4652bx> list2 = this.f12868e;
        return list2 == null || list2.size() <= 0;
    }
}
