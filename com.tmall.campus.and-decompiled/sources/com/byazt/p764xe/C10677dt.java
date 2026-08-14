package com.byazt.p764xe;

import com.amap.api.services.core.AMapException;
import com.byazt.p297cd.C7332t;
import com.byazt.p297cd.C7333vf;
import com.byazt.p401gx.C8085g;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xe.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 71})
public class C10677dt extends AbstractC10685mj<Float> {
    public C10677dt(List<C7333vf<Float>> list) {
        super(list);
    }

    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float mo52447vf(C7333vf<Float> c7333vf, float f) {
        return Float.valueOf(m52454t(c7333vf, f));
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
    /* JADX INFO: renamed from: t */
    public float m52454t(C7333vf<Float> c7333vf, float f) {
        Float f2;
        if (c7333vf.f31002vf == null || c7333vf.f30990a == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C7332t<A> c7332t = this.f48977t;
        if (c7332t != 0 && (f2 = (Float) c7332t.m30950vf(c7333vf.f31003w, c7333vf.f30999mj.floatValue(), c7333vf.f31002vf, c7333vf.f30990a, f, m52477dt(), m52483y())) != null) {
            return f2.floatValue();
        }
        return C8085g.m36286vf(c7333vf.m30959w(), c7333vf.m30955mj(), f);
    }

    /* JADX INFO: renamed from: g */
    public float m52453g() {
        return m52454t(m52479t(), m52478i());
    }
}
