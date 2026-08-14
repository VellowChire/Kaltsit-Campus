package com.byazt.p764xe;

import com.amap.api.services.core.AMapException;
import com.byazt.p297cd.C7332t;
import com.byazt.p297cd.C7333vf;
import com.byazt.p626rg.C9748a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xe.lg */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 68})
public class C10684lg extends AbstractC10685mj<C9748a> {
    public C10684lg(List<C7333vf<C9748a>> list) {
        super(list);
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
    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C9748a mo52447vf(C7333vf<C9748a> c7333vf, float f) {
        C9748a c9748a;
        C7332t<A> c7332t = this.f48977t;
        if (c7332t == 0) {
            if (f != 1.0f || (c9748a = c7333vf.f30990a) == null) {
                return c7333vf.f31002vf;
            }
            return c9748a;
        }
        float f2 = c7333vf.f31003w;
        Float f3 = c7333vf.f30999mj;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        C9748a c9748a2 = c7333vf.f31002vf;
        C9748a c9748a3 = c7333vf.f30990a;
        return (C9748a) c7332t.m30950vf(f2, fFloatValue, c9748a2, c9748a3 == null ? c9748a2 : c9748a3, f, m52478i(), m52483y());
    }
}
