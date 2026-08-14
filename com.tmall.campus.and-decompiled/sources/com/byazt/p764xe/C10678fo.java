package com.byazt.p764xe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.amap.api.services.core.AMapException;
import com.byazt.p297cd.C7332t;
import com.byazt.p297cd.C7333vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xe.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 88})
public class C10678fo extends AbstractC10685mj<PointF> {

    /* JADX INFO: renamed from: dt */
    public final PointF f48935dt;

    /* JADX INFO: renamed from: i */
    public final float[] f48936i;

    /* JADX INFO: renamed from: mj */
    public C10679g f48937mj;

    /* JADX INFO: renamed from: w */
    public final PathMeasure f48938w;

    public C10678fo(List<? extends C7333vf<PointF>> list) {
        super(list);
        this.f48935dt = new PointF();
        this.f48936i = new float[2];
        this.f48938w = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public PointF mo52447vf(C7333vf<PointF> c7333vf, float f) {
        PointF pointF;
        C10679g c10679g = (C10679g) c7333vf;
        Path pathM52456a = c10679g.m52456a();
        if (pathM52456a == null) {
            return c7333vf.f31002vf;
        }
        C7332t<A> c7332t = this.f48977t;
        if (c7332t != 0 && (pointF = (PointF) c7332t.m30950vf(c10679g.f31003w, c10679g.f30999mj.floatValue(), c10679g.f31002vf, c10679g.f30990a, m52477dt(), f, m52483y())) != null) {
            return pointF;
        }
        if (this.f48937mj != c10679g) {
            this.f48938w.setPath(pathM52456a, false);
            this.f48937mj = c10679g;
        }
        PathMeasure pathMeasure = this.f48938w;
        pathMeasure.getPosTan(f * pathMeasure.getLength(), this.f48936i, null);
        PointF pointF2 = this.f48935dt;
        float[] fArr = this.f48936i;
        pointF2.set(fArr[0], fArr[1]);
        return this.f48935dt;
    }
}
