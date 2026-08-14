package p007cj.mobile;

import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: loaded from: classes.dex */
public abstract class _bg {

    /* JADX INFO: renamed from: _a */
    public Set<_bg> f361_a;

    /* JADX INFO: renamed from: _b */
    public AdSlot f362_b;

    /* JADX INFO: renamed from: _c */
    public _ci f363_c;

    /* JADX INFO: renamed from: _d */
    public _ok f364_d;

    /* JADX INFO: renamed from: _e */
    public AtomicInteger f365_e;

    /* JADX INFO: renamed from: _f */
    public AtomicBoolean f366_f = new AtomicBoolean();

    /* JADX INFO: renamed from: _g */
    public AtomicBoolean f367_g = new AtomicBoolean();

    public _bg(SortedSet sortedSet, _ci _ciVar, AtomicInteger atomicInteger) {
        this.f361_a = sortedSet;
        this.f363_c = _ciVar;
        this.f365_e = atomicInteger;
    }

    /* JADX INFO: renamed from: _a */
    public abstract void mo455_a();

    /* JADX INFO: renamed from: _a */
    public abstract void mo456_a(AdErrorImpl adErrorImpl);

    /* JADX INFO: renamed from: _b */
    public final String m457_b() {
        _ci _ciVar = this.f363_c;
        return _ciVar != null ? _ciVar.f529_c : "";
    }

    /* JADX INFO: renamed from: _c */
    public final int m458_c() {
        AtomicInteger atomicInteger = this.f365_e;
        if (atomicInteger == null) {
            return -1;
        }
        return atomicInteger.get();
    }

    /* JADX INFO: renamed from: _d */
    public final _ok m459_d() {
        AdSlot adSlot = this.f362_b;
        if (adSlot != null) {
            return adSlot.mo1137_t();
        }
        return null;
    }

    /* JADX INFO: renamed from: _e */
    public final int m460_e() {
        _ci _ciVar = this.f363_c;
        if (_ciVar != null) {
            return _ciVar.f531_e;
        }
        return 0;
    }

    /* JADX INFO: renamed from: _f */
    public abstract boolean mo461_f();

    /* JADX INFO: renamed from: _g */
    public abstract boolean mo462_g();

    /* JADX INFO: renamed from: _h */
    public final void m463_h() {
        AtomicInteger atomicInteger;
        if (!this.f367_g.compareAndSet(false, true) || (atomicInteger = this.f365_e) == null) {
            return;
        }
        atomicInteger.incrementAndGet();
    }

    /* JADX INFO: renamed from: _i */
    public final void m464_i() {
        AdSlot adSlot;
        if (this.f364_d == null || (adSlot = this.f362_b) == null || adSlot.mo1127_i() == null) {
            return;
        }
        _om.m1056_a().m1057_a(this.f362_b.mo1127_i().m510_a(), "bidSel", this.f364_d, null);
    }

    public final String toString() {
        StringBuilder sbM779_a = _ib.m779_a("codeId(");
        sbM779_a.append(m459_d().f2259_b);
        sbM779_a.append(")-type(");
        sbM779_a.append(m457_b());
        sbM779_a.append(")-price(");
        _ci _ciVar = this.f363_c;
        sbM779_a.append(_ciVar != null ? _ciVar.f534_h : 0L);
        sbM779_a.append(")-runningCounter(");
        sbM779_a.append(m458_c());
        sbM779_a.append(")-isLoaded(");
        sbM779_a.append(mo462_g());
        sbM779_a.append(")");
        return sbM779_a.toString();
    }
}
