package p007cj.mobile.p013jt.core.modle;

import java.util.List;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2468g0 implements Comparable {

    /* JADX INFO: renamed from: a */
    public final String f3684a;

    /* JADX INFO: renamed from: b */
    public final C2455a f3685b = new C2455a();

    /* JADX INFO: renamed from: c */
    public final C2500s f3686c = new C2500s();

    /* JADX INFO: renamed from: d */
    public final C2501t f3687d = new C2501t();

    /* JADX INFO: renamed from: e */
    public final C2503v f3688e = new C2503v();

    /* JADX INFO: renamed from: f */
    public AppInformation f3689f;

    public C2468g0(String str) {
        this.f3684a = str;
        System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public final AppInformation m1687a() {
        return this.f3689f;
    }

    /* JADX INFO: renamed from: b */
    public final C2455a m1688b() {
        return this.f3685b;
    }

    /* JADX INFO: renamed from: c */
    public final List m1689c() {
        return this.f3687d.f3780h;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int i = this.f3685b.f3654o;
        int i2 = ((C2468g0) obj).f3685b.f3654o;
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    /* JADX INFO: renamed from: d */
    public final List m1690d() {
        return this.f3687d.f3782j;
    }

    /* JADX INFO: renamed from: e */
    public final String m1691e() {
        return this.f3684a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2468g0) && this.f3685b.f3654o == ((C2468g0) obj).f3685b.f3654o;
    }

    /* JADX INFO: renamed from: f */
    public final List m1692f() {
        return this.f3687d.f3779g;
    }

    /* JADX INFO: renamed from: g */
    public final List m1693g() {
        return this.f3687d.f3781i;
    }

    /* JADX INFO: renamed from: h */
    public final C2500s m1694h() {
        return this.f3686c;
    }
}
