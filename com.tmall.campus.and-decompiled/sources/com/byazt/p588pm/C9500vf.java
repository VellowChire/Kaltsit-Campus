package com.byazt.p588pm;

import com.byazt.p471jx.AbstractC8580vf;
import com.byazt.p471jx.InterfaceC8579a;
import com.byazt.p477kd.AbstractC8590g;
import com.byazt.p477kd.C8587a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.byazt.pm.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 192, 16})
public class C9500vf extends AbstractC9499t<C8587a> {
    public C9500vf(InterfaceC8579a interfaceC8579a) {
        super(interfaceC8579a);
    }

    @Override // com.byazt.p588pm.AbstractC9499t
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C8587a mo45432a(InterfaceC8579a interfaceC8579a, AbstractC8590g.vf vfVar) {
        return new C8587a(interfaceC8579a, vfVar);
    }

    /* JADX INFO: renamed from: vf */
    public static C9500vf m45433vf(final ByteBuffer byteBuffer) {
        return new C9500vf(new AbstractC8580vf() { // from class: com.byazt.pm.vf.1
            @Override // com.byazt.p471jx.AbstractC8580vf
            /* JADX INFO: renamed from: vf */
            public ByteBuffer mo39677vf() {
                byteBuffer.position(0);
                return byteBuffer;
            }
        });
    }
}
