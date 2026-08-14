package com.smartdigimkt.p1320e5;

import com.smartdigimkt.p1326f4.C17870b;
import com.smartdigimkt.p1374n4.C18357l;
import com.smartdigimkt.p1411t3.C18968f;
import com.smartdigimkt.p1411t3.C18969g;
import com.smartdigimkt.p1424v4.C19120m;
import com.smartdigimkt.p1424v4.C19121n;
import com.smartdigimkt.p1424v4.C19122o;
import com.smartdigimkt.p1430w4.C19185e;

/* JADX INFO: renamed from: com.smartdigimkt.e5.s */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17817s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17870b f65937a;

    public RunnableC17817s(C17870b c17870b) {
        this.f65937a = c17870b;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        C19120m c19120mM78070a = C19120m.m78070a();
        C17870b c17870b = this.f65937a;
        c19120mM78070a.getClass();
        if (c17870b == null) {
            return;
        }
        String str = c17870b.f66080a;
        try {
            C19185e c19185e = c17870b.f66081b;
            C18357l c18357l = new C18357l(str);
            C19122o c19122o = new C19122o(c19120mM78070a, c17870b);
            if (c19185e == null) {
                c19120mM78070a.f70428b.m78074a(c18357l, c19122o);
                return;
            }
            c18357l.f68027b = c19185e.m78140a();
            if (c19185e.m78145b()) {
                c19120mM78070a.f70428b.m78074a(c18357l, c19122o);
                return;
            }
            if (System.currentTimeMillis() - c19185e.f70723v <= c19185e.f70707f) {
                c19122o.mo76792a(c19185e);
                return;
            }
            long j = c19185e.f70709h;
            if (j <= 0) {
                c19122o.mo76792a(c19185e);
            } else {
                C18968f c18968f = C18969g.m77886a().f70062a;
                c19122o.f70434d = c18968f;
                if (c18968f != null) {
                    C19121n c19121n = new C19121n(c19122o, c19185e);
                    c19122o.f70437g = c19121n;
                    c18968f.mo77882a(c19121n, j);
                }
            }
            c19120mM78070a.f70428b.m78074a(c18357l, c19122o);
        } catch (Throwable unused) {
        }
    }
}
