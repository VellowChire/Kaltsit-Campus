package com.byazt.p471jx;

import com.byazt.p459jg.C8519t;
import com.byazt.p459jg.InterfaceC8521w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.byazt.jx.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2465, 16})
public abstract class AbstractC8580vf implements InterfaceC8579a {
    /* JADX INFO: renamed from: vf */
    public abstract ByteBuffer mo39677vf();

    @Override // com.byazt.p471jx.InterfaceC8579a
    /* JADX INFO: renamed from: a */
    public InterfaceC8521w mo39676a() throws IOException {
        return new C8519t(mo39677vf());
    }
}
