package com.byazt.p459jg;

import com.byazt.p675tg.InterfaceC10114vf;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.byazt.jg.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1090, 63})
public class C8515a extends C8516dt {
    /* JADX INFO: renamed from: vf */
    public void m39021vf(int i) {
        m39025vf((byte) (i & 255));
        m39025vf((byte) ((i >> 8) & 255));
        m39025vf((byte) ((i >> 16) & 255));
        m39025vf((byte) ((i >> 24) & 255));
    }

    /* JADX INFO: renamed from: a */
    public void m39019a(int i) {
        m39025vf((byte) ((i >> 24) & 255));
        m39025vf((byte) ((i >> 16) & 255));
        m39025vf((byte) ((i >> 8) & 255));
        m39025vf((byte) (i & 255));
    }

    @Override // com.byazt.p459jg.C8516dt
    /* JADX INFO: renamed from: t */
    public void mo39020t(int i) {
        super.mo39020t(i);
        this.f37496vf.order(ByteOrder.BIG_ENDIAN);
    }
}
