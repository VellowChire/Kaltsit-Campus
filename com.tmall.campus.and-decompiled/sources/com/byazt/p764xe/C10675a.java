package com.byazt.p764xe;

import com.amap.api.services.core.AMapException;
import com.byazt.p297cd.C7332t;
import com.byazt.p297cd.C7333vf;
import com.byazt.p401gx.C8083dt;
import com.byazt.p401gx.C8085g;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xe.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 63})
public class C10675a extends AbstractC10685mj<Integer> {
    public C10675a(List<C7333vf<Integer>> list) {
        super(list);
    }

    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer mo52447vf(C7333vf<Integer> c7333vf, float f) {
        return Integer.valueOf(m52446t(c7333vf, f));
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
    public int m52446t(C7333vf<Integer> c7333vf, float f) {
        Integer num;
        if (c7333vf.f31002vf == null || c7333vf.f30990a == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C7332t<A> c7332t = this.f48977t;
        if (c7332t != 0 && (num = (Integer) c7332t.m30950vf(c7333vf.f31003w, c7333vf.f30999mj.floatValue(), c7333vf.f31002vf, c7333vf.f30990a, f, m52477dt(), m52483y())) != null) {
            return num.intValue();
        }
        return C8083dt.m36263vf(C8085g.m36283a(f, 0.0f, 1.0f), c7333vf.f31002vf.intValue(), c7333vf.f30990a.intValue());
    }

    /* JADX INFO: renamed from: g */
    public int m52445g() {
        return m52446t(m52479t(), m52478i());
    }
}
