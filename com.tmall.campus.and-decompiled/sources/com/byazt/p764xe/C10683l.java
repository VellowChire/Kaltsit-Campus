package com.byazt.p764xe;

import com.amap.api.services.core.AMapException;
import com.byazt.p297cd.C7331dt;
import com.byazt.p297cd.C7332t;
import com.byazt.p297cd.C7333vf;
import com.byazt.p401gx.C8085g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xe.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C10683l extends AbstractC10685mj<C7331dt> {

    /* JADX INFO: renamed from: dt */
    public final C7331dt f48951dt;

    public C10683l(List<C7333vf<C7331dt>> list) {
        super(list);
        this.f48951dt = new C7331dt();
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
    public C7331dt mo52447vf(C7333vf<C7331dt> c7333vf, float f) {
        C7331dt c7331dt;
        C7331dt c7331dt2;
        C7331dt c7331dt3 = c7333vf.f31002vf;
        if (c7331dt3 == null || (c7331dt = c7333vf.f30990a) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C7331dt c7331dt4 = c7331dt3;
        C7331dt c7331dt5 = c7331dt;
        C7332t<A> c7332t = this.f48977t;
        if (c7332t != 0 && (c7331dt2 = (C7331dt) c7332t.m30950vf(c7333vf.f31003w, c7333vf.f30999mj.floatValue(), c7331dt4, c7331dt5, f, m52477dt(), m52483y())) != null) {
            return c7331dt2;
        }
        this.f48951dt.m30949vf(C8085g.m36286vf(c7331dt4.m30948vf(), c7331dt5.m30948vf(), f), C8085g.m36286vf(c7331dt4.m30946a(), c7331dt5.m30946a(), f));
        return this.f48951dt;
    }
}
