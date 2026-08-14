package com.anythink.core.common.p164n.p166b.p167a.p170c;

import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.InterfaceC5013e;
import com.anythink.core.common.p164n.p166b.InterfaceC5018j;
import com.anythink.core.common.p164n.p166b.InterfaceC5031w;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4947c;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4954j;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.c.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4962g implements InterfaceC5031w.a {

    /* JADX INFO: renamed from: a */
    private final List<InterfaceC5031w> f15688a;

    /* JADX INFO: renamed from: b */
    private final C4954j f15689b;

    /* JADX INFO: renamed from: c */
    private final C4947c f15690c;

    /* JADX INFO: renamed from: d */
    private final int f15691d;

    /* JADX INFO: renamed from: e */
    private final C5002ad f15692e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC5013e f15693f;

    /* JADX INFO: renamed from: g */
    private final int f15694g;

    /* JADX INFO: renamed from: h */
    private final int f15695h;

    /* JADX INFO: renamed from: i */
    private final int f15696i;

    /* JADX INFO: renamed from: j */
    private int f15697j;

    public C4962g(List<InterfaceC5031w> list, C4954j c4954j, C4947c c4947c, int i, C5002ad c5002ad, InterfaceC5013e interfaceC5013e, int i2, int i3, int i4) {
        this.f15688a = list;
        this.f15689b = c4954j;
        this.f15690c = c4947c;
        this.f15691d = i;
        this.f15692e = c5002ad;
        this.f15693f = interfaceC5013e;
        this.f15694g = i2;
        this.f15695h = i3;
        this.f15696i = i4;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w.a
    /* JADX INFO: renamed from: b */
    public final InterfaceC5018j mo12149b() {
        C4947c c4947c = this.f15690c;
        if (c4947c != null) {
            return c4947c.m11971a();
        }
        return null;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w.a
    /* JADX INFO: renamed from: d */
    public final int mo12153d() {
        return this.f15694g;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w.a
    /* JADX INFO: renamed from: a */
    public final InterfaceC5031w.a mo12148a(int i, TimeUnit timeUnit) {
        return new C4962g(this.f15688a, this.f15689b, this.f15690c, this.f15691d, this.f15692e, this.f15693f, C4955c.m12069a("timeout", i, timeUnit), this.f15695h, this.f15696i);
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w.a
    /* JADX INFO: renamed from: e */
    public final int mo12154e() {
        return this.f15695h;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w.a
    /* JADX INFO: renamed from: b */
    public final InterfaceC5031w.a mo12150b(int i, TimeUnit timeUnit) {
        return new C4962g(this.f15688a, this.f15689b, this.f15690c, this.f15691d, this.f15692e, this.f15693f, this.f15694g, C4955c.m12069a("timeout", i, timeUnit), this.f15696i);
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w.a
    /* JADX INFO: renamed from: f */
    public final int mo12155f() {
        return this.f15696i;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w.a
    /* JADX INFO: renamed from: c */
    public final InterfaceC5031w.a mo12152c(int i, TimeUnit timeUnit) {
        return new C4962g(this.f15688a, this.f15689b, this.f15690c, this.f15691d, this.f15692e, this.f15693f, this.f15694g, this.f15695h, C4955c.m12069a("timeout", i, timeUnit));
    }

    /* JADX INFO: renamed from: g */
    public final C4954j m12156g() {
        return this.f15689b;
    }

    /* JADX INFO: renamed from: h */
    public final C4947c m12157h() {
        C4947c c4947c = this.f15690c;
        if (c4947c != null) {
            return c4947c;
        }
        throw new IllegalStateException();
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w.a
    /* JADX INFO: renamed from: c */
    public final InterfaceC5013e mo12151c() {
        return this.f15693f;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w.a
    /* JADX INFO: renamed from: a */
    public final C5002ad mo12145a() {
        return this.f15692e;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w.a
    /* JADX INFO: renamed from: a */
    public final C5004af mo12146a(C5002ad c5002ad) {
        return m12147a(c5002ad, this.f15689b, this.f15690c);
    }

    /* JADX INFO: renamed from: a */
    public final C5004af m12147a(C5002ad c5002ad, C4954j c4954j, C4947c c4947c) {
        if (this.f15691d >= this.f15688a.size()) {
            throw new AssertionError();
        }
        this.f15697j++;
        C4947c c4947c2 = this.f15690c;
        if (c4947c2 != null && !c4947c2.m11971a().m12013a(c5002ad.m12518a())) {
            throw new IllegalStateException("network interceptor " + this.f15688a.get(this.f15691d - 1) + " must retain the same host and port");
        }
        if (this.f15690c != null && this.f15697j > 1) {
            throw new IllegalStateException("network interceptor " + this.f15688a.get(this.f15691d - 1) + " must call proceed() exactly once");
        }
        C4962g c4962g = new C4962g(this.f15688a, c4954j, c4947c, this.f15691d + 1, c5002ad, this.f15693f, this.f15694g, this.f15695h, this.f15696i);
        InterfaceC5031w interfaceC5031w = this.f15688a.get(this.f15691d);
        C5004af c5004afMo11901a = interfaceC5031w.mo11901a(c4962g);
        if (c4947c != null && this.f15691d + 1 < this.f15688a.size() && c4962g.f15697j != 1) {
            throw new IllegalStateException("network interceptor " + interfaceC5031w + " must call proceed() exactly once");
        }
        if (c5004afMo11901a == null) {
            throw new NullPointerException("interceptor " + interfaceC5031w + " returned null");
        }
        if (c5004afMo11901a.m12571g() != null) {
            return c5004afMo11901a;
        }
        throw new IllegalStateException("interceptor " + interfaceC5031w + " returned a response with no body");
    }
}
