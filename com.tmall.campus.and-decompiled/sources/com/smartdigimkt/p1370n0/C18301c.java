package com.smartdigimkt.p1370n0;

import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.smartdigimkt.p1364m0.C18201c;
import com.smartdigimkt.p1364m0.C18204f;
import com.smartdigimkt.p1364m0.InterfaceC18202d;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.C19092l;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.n0.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18301c implements InterfaceC18202d {
    @Override // com.smartdigimkt.p1364m0.InterfaceC18202d
    /* JADX INFO: renamed from: a */
    public final C18201c mo77273a(C18204f c18204f) {
        ByteBuffer byteBuffer = c18204f.f66569c;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        C19092l c19092l = new C19092l(iLimit, bArrArray);
        String strM78013c = c19092l.m78013c();
        String strM78013c2 = c19092l.m78013c();
        long jM78017f = c19092l.m78017f();
        return new C18201c(new C18300b(strM78013c, strM78013c2, AbstractC19100t.m78038a(c19092l.m78017f(), 1000L, jM78017f), c19092l.m78017f(), Arrays.copyOfRange(bArrArray, c19092l.f70349b, iLimit), AbstractC19100t.m78038a(c19092l.m78017f(), C11367C.MICROS_PER_SECOND, jM78017f)));
    }
}
