package com.meizu.cloud.pushsdk.p1186c.p1191e;

import com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16595g;
import com.meizu.cloud.pushsdk.p1186c.p1190d.InterfaceC16602a;
import com.meizu.cloud.pushsdk.p1186c.p1192f.C16607a;
import com.meizu.cloud.pushsdk.p1186c.p1193g.AbstractC16613f;
import com.meizu.cloud.pushsdk.p1186c.p1193g.C16609b;
import com.meizu.cloud.pushsdk.p1186c.p1193g.C16614g;
import com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c;
import com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l;
import java.io.IOException;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.e.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16604b extends AbstractC16598j {

    /* JADX INFO: renamed from: a */
    public final AbstractC16598j f61819a;

    /* JADX INFO: renamed from: b */
    public InterfaceC16610c f61820b;

    /* JADX INFO: renamed from: c */
    public HandlerC16606d f61821c;

    public C16604b(AbstractC16598j abstractC16598j, InterfaceC16602a interfaceC16602a) {
        this.f61819a = abstractC16598j;
        if (interfaceC16602a != null) {
            this.f61821c = new HandlerC16606d(interfaceC16602a);
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
    /* JADX INFO: renamed from: a */
    public C16595g mo72555a() {
        return this.f61819a.mo72555a();
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC16619l m72697a(InterfaceC16619l interfaceC16619l) {
        return new AbstractC16613f(interfaceC16619l) { // from class: com.meizu.cloud.pushsdk.c.e.b.1

            /* JADX INFO: renamed from: a */
            public long f61822a = 0;

            /* JADX INFO: renamed from: b */
            public long f61823b = 0;

            @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.AbstractC16613f, com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l
            /* JADX INFO: renamed from: a */
            public void mo72698a(C16609b c16609b, long j) throws IOException {
                super.mo72698a(c16609b, j);
                if (this.f61823b == 0) {
                    this.f61823b = C16604b.this.mo72557b();
                }
                this.f61822a += j;
                if (C16604b.this.f61821c != null) {
                    C16604b.this.f61821c.obtainMessage(1, new C16607a(this.f61822a, this.f61823b)).sendToTarget();
                }
            }
        };
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
    /* JADX INFO: renamed from: a */
    public void mo72556a(InterfaceC16610c interfaceC16610c) throws IOException {
        if (this.f61820b == null) {
            this.f61820b = C16614g.m72749a(m72697a((InterfaceC16619l) interfaceC16610c));
        }
        this.f61819a.mo72556a(this.f61820b);
        this.f61820b.flush();
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
    /* JADX INFO: renamed from: b */
    public long mo72557b() throws IOException {
        return this.f61819a.mo72557b();
    }
}
