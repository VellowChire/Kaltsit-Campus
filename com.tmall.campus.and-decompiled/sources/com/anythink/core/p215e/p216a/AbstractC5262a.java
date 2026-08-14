package com.anythink.core.p215e.p216a;

import com.anythink.core.common.p157m.C4912p;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p190t.C5129d;
import com.anythink.core.common.p190t.InterfaceC5126a;
import com.anythink.core.common.p190t.InterfaceRunnableC5127b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.e.a.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5262a extends C4912p {

    /* JADX INFO: renamed from: a */
    private static final String f18141a = "a";

    /* JADX INFO: renamed from: h */
    public static final int f18142h = 0;

    /* JADX INFO: renamed from: i */
    public static final int f18143i = 1;

    /* JADX INFO: renamed from: b */
    private List<Integer> f18144b;

    /* JADX INFO: renamed from: j */
    InterfaceC5126a f18145j;

    /* JADX INFO: renamed from: k */
    InterfaceRunnableC5127b f18146k;

    /* JADX INFO: renamed from: l */
    InterfaceRunnableC5127b f18147l;

    /* JADX INFO: renamed from: m */
    boolean f18148m;

    /* JADX INFO: renamed from: n */
    boolean f18149n;

    /* JADX INFO: renamed from: o */
    boolean f18150o;

    /* JADX INFO: renamed from: p */
    boolean f18151p;

    /* JADX INFO: renamed from: q */
    int f18152q;

    /* JADX INFO: renamed from: a */
    public abstract void mo15059a(int i, C4912p c4912p);

    /* JADX INFO: renamed from: a */
    public abstract void mo15060a(boolean z, int i);

    /* JADX INFO: renamed from: b */
    public abstract void mo15061b(int i, Object obj);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo15062b();

    /* JADX INFO: renamed from: c */
    public abstract long mo15063c();

    /* JADX INFO: renamed from: d */
    public abstract long mo15064d();

    /* JADX INFO: renamed from: e */
    public abstract void mo15065e();

    public AbstractC5262a(boolean z, InterfaceC4915s interfaceC4915s) {
        super(interfaceC4915s);
        this.f18144b = new ArrayList(4);
        this.f18152q = 0;
        this.f18149n = z;
        this.f18145j = C5129d.m13894a();
    }

    /* JADX INFO: renamed from: f */
    public final void m15066f() {
        InterfaceRunnableC5127b interfaceRunnableC5127b = new InterfaceRunnableC5127b() { // from class: com.anythink.core.e.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC5262a abstractC5262a = AbstractC5262a.this;
                abstractC5262a.f18150o = true;
                if (abstractC5262a.m15067g()) {
                    return;
                }
                AbstractC5262a.this.m15058j();
            }
        };
        this.f18146k = interfaceRunnableC5127b;
        this.f18145j.mo13889a(interfaceRunnableC5127b, mo15063c(), false);
        mo15059a(0, (C4912p) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m15058j() {
        if (this.f18148m) {
            return;
        }
        this.f18148m = true;
        if (mo15062b()) {
            InterfaceRunnableC5127b interfaceRunnableC5127b = new InterfaceRunnableC5127b() { // from class: com.anythink.core.e.a.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC5262a abstractC5262a = AbstractC5262a.this;
                    abstractC5262a.f18151p = true;
                    if (abstractC5262a.m15067g()) {
                        return;
                    }
                    AbstractC5262a.this.mo15065e();
                }
            };
            this.f18147l = interfaceRunnableC5127b;
            this.f18145j.mo13889a(interfaceRunnableC5127b, mo15064d(), false);
            mo15059a(1, (C4912p) this);
            return;
        }
        mo15065e();
    }

    @Override // com.anythink.core.common.p157m.C4912p
    /* JADX INFO: renamed from: a */
    public final void mo11791a(int i, Object obj) {
        if (i == 0) {
            this.f18152q = 1;
        }
        m15056a(i, true);
        this.f18144b.add(Integer.valueOf(i));
        mo15060a(true, i);
        if (i == 0 && this.f18144b.size() == 2) {
            mo15061b(i, obj);
        }
    }

    @Override // com.anythink.core.common.p157m.C4912p
    /* JADX INFO: renamed from: a */
    public final void mo11790a(int i) {
        if (i == 0) {
            this.f18152q = 2;
        }
        m15056a(i, false);
        mo15060a(false, i);
        m15058j();
    }

    /* JADX INFO: renamed from: a */
    private void m15056a(int i, boolean z) {
        InterfaceRunnableC5127b interfaceRunnableC5127b;
        InterfaceRunnableC5127b interfaceRunnableC5127b2;
        if (i == 0 && (interfaceRunnableC5127b2 = this.f18146k) != null && !this.f18150o) {
            this.f18145j.mo13887a(interfaceRunnableC5127b2);
            this.f18146k = null;
        } else {
            if (i != 1 || (interfaceRunnableC5127b = this.f18147l) == null || this.f18151p) {
                return;
            }
            if (z || this.f18152q != 0) {
                this.f18145j.mo13887a(interfaceRunnableC5127b);
                this.f18147l = null;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m15067g() {
        return this.f18144b.contains(0);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m15068h() {
        return this.f18150o;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m15069i() {
        return this.f18151p;
    }
}
