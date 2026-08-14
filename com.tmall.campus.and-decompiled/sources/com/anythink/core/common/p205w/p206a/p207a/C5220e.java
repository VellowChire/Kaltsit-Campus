package com.anythink.core.common.p205w.p206a.p207a;

import android.content.Context;
import com.anythink.core.common.p121h.C4610ai;
import com.anythink.core.common.p121h.C4611aj;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5221a;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5223c;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5224d;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5225e;
import com.anythink.core.common.p205w.p206a.p209c.C5226a;
import com.anythink.core.p215e.C5273l;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.w.a.a.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5220e implements InterfaceC5225e {

    /* JADX INFO: renamed from: a */
    private static final String f17906a = "e";

    /* JADX INFO: renamed from: b */
    private final String f17907b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5223c f17908c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC5224d f17909d;

    /* JADX INFO: renamed from: e */
    private long f17910e;

    /* JADX INFO: renamed from: f */
    private boolean f17911f;

    public C5220e(String str, InterfaceC5223c interfaceC5223c, InterfaceC5224d interfaceC5224d) {
        this.f17907b = str;
        this.f17908c = interfaceC5223c;
        this.f17909d = interfaceC5224d;
    }

    @Override // com.anythink.core.common.p205w.p206a.p208b.InterfaceC5225e
    /* JADX INFO: renamed from: a */
    public final void mo14799a(final Context context, final C5273l c5273l, final InterfaceC5221a interfaceC5221a) {
        if (c5273l == null) {
            interfaceC5221a.mo14802a();
            return;
        }
        final C4610ai c4610aiM15716bx = c5273l.m15716bx();
        boolean z = c4610aiM15716bx == null || c4610aiM15716bx.m8979a();
        boolean z2 = c4610aiM15716bx != null && c4610aiM15716bx.m8980a(this.f17910e);
        if (z || z2) {
            if (z && this.f17911f) {
                this.f17911f = false;
                C5219d.m14795a(this.f17907b);
            }
            interfaceC5221a.mo14802a();
            return;
        }
        this.f17911f = true;
        this.f17910e = System.currentTimeMillis();
        InterfaceC5223c interfaceC5223c = this.f17908c;
        if (interfaceC5223c != null) {
            interfaceC5223c.mo14782a(c4610aiM15716bx);
        }
        final boolean zM8983c = c4610aiM15716bx.m8983c();
        if (!zM8983c) {
            interfaceC5221a.mo14802a();
        }
        C5185d.m14395a().m14411c(new Runnable() { // from class: com.anythink.core.common.w.a.a.e.1
            @Override // java.lang.Runnable
            public final void run() {
                C5220e.m14798a(C5220e.this, context, c5273l, interfaceC5221a, c4610aiM15716bx).m14808a(zM8983c);
            }
        });
    }

    /* JADX INFO: renamed from: com.anythink.core.common.w.a.a.e$2, reason: invalid class name */
    public class AnonymousClass2 implements C5226a.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4610ai f17918a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC5221a f17919b;

        public AnonymousClass2(C4610ai c4610ai, InterfaceC5221a interfaceC5221a) {
            this.f17918a = c4610ai;
            this.f17919b = interfaceC5221a;
        }

        @Override // com.anythink.core.common.p205w.p206a.p209c.C5226a.a
        /* JADX INFO: renamed from: a */
        public final void mo14800a(List<C4611aj> list, boolean z) {
            this.f17918a.m8978a(list);
            InterfaceC5221a interfaceC5221a = this.f17919b;
            if (interfaceC5221a == null || !z) {
                return;
            }
            interfaceC5221a.mo14802a();
        }

        @Override // com.anythink.core.common.p205w.p206a.p209c.C5226a.a
        /* JADX INFO: renamed from: a */
        public final void mo14801a(boolean z) {
            InterfaceC5221a interfaceC5221a = this.f17919b;
            if (interfaceC5221a == null || !z) {
                return;
            }
            interfaceC5221a.mo14802a();
        }
    }

    /* JADX INFO: renamed from: a */
    private C5226a m14797a(Context context, C5273l c5273l, InterfaceC5221a interfaceC5221a, C4610ai c4610ai) {
        C5226a c5226a = new C5226a(context, c5273l, c4610ai, this.f17909d);
        c5226a.m14807a(new AnonymousClass2(c4610ai, interfaceC5221a));
        return c5226a;
    }

    @Override // com.anythink.core.common.p205w.p206a.p208b.InterfaceC5222b
    /* JADX INFO: renamed from: b */
    public final void mo14783b() {
        this.f17911f = false;
        this.f17910e = 0L;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C5226a m14798a(C5220e c5220e, Context context, C5273l c5273l, InterfaceC5221a interfaceC5221a, C4610ai c4610ai) {
        C5226a c5226a = new C5226a(context, c5273l, c4610ai, c5220e.f17909d);
        c5226a.m14807a(c5220e.new AnonymousClass2(c4610ai, interfaceC5221a));
        return c5226a;
    }
}
