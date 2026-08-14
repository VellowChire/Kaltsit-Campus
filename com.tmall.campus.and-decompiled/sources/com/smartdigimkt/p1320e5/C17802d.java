package com.smartdigimkt.p1320e5;

import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1332g4.C17995a;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1411t3.C18969g;
import com.smartdigimkt.p1430w4.C19186f;
import com.smartdigimkt.p1435x3.C19202e;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.e5.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C17802d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17803e f65910a;

    public C17802d(C17803e c17803e) {
        this.f65910a = c17803e;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public final void m76788a(List list) {
        C17620a c17620a = this.f65910a.f65911a;
        System.currentTimeMillis();
        c17620a.getClass();
        C18969g.m77886a().mo77881a(this.f65910a.f65916f.f65923e);
        if (this.f65910a.f65916f.f65922d.get()) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            C18147b c18147b = (C18147b) list.get(0);
            C17803e c17803e = this.f65910a;
            c17803e.f65911a.f65335p = c18147b;
            C19186f c19186f = c17803e.f65915e;
            c19186f.f70731a = c18147b;
            c19186f.m78146a(c18147b, c18147b.f67433a ? 1 : 0);
            C17803e c17803e2 = this.f65910a;
            C18016a c18016aM77024a = C18016a.m77024a(c17803e2.f65913c, c17803e2.f65914d, c17803e2.f65915e);
            C17803e c17803e3 = this.f65910a;
            C17620a c17620a2 = c17803e3.f65911a;
            c17620a2.f65333n = c18016aM77024a;
            C17806h c17806h = c17803e3.f65916f;
            C19186f c19186f2 = c17803e3.f65915e;
            c17806h.getClass();
            C19202e.m78157a().m78165c(new RunnableC17804f(c17806h, c17620a2, c19186f2));
        }
        C17803e c17803e4 = this.f65910a;
        C17806h c17806h2 = c17803e4.f65916f;
        C17620a c17620a3 = c17803e4.f65911a;
        c17806h2.getClass();
        C17806h.m76789a("success", c17620a3);
        C17803e c17803e5 = this.f65910a;
        c17803e5.f65916f.m76589a(c17803e5.f65911a);
    }

    /* JADX INFO: renamed from: a */
    public final void m76787a(C17995a c17995a) {
        C17620a c17620a = this.f65910a.f65911a;
        System.currentTimeMillis();
        c17620a.getClass();
        C18969g.m77886a().mo77881a(this.f65910a.f65916f.f65923e);
        if (this.f65910a.f65916f.f65922d.get()) {
            return;
        }
        this.f65910a.f65911a.m76588a(c17995a);
        C17803e c17803e = this.f65910a;
        C17806h c17806h = c17803e.f65916f;
        C17620a c17620a2 = c17803e.f65911a;
        c17806h.getClass();
        C17806h.m76789a("fail", c17620a2);
        C17803e c17803e2 = this.f65910a;
        c17803e2.f65916f.m76589a(c17803e2.f65911a);
    }
}
