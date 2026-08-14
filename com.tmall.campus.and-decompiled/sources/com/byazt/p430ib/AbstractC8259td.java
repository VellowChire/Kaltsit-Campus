package com.byazt.p430ib;

import com.byazt.p492kw.InterfaceC8734dt;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.byazt.ib.td */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 84})
public abstract class AbstractC8259td {
    /* JADX INFO: renamed from: a */
    public long mo37387a() throws IOException {
        return -1L;
    }

    /* JADX INFO: renamed from: vf */
    public abstract C8253ot mo37388vf();

    /* JADX INFO: renamed from: vf */
    public abstract void mo37389vf(InterfaceC8734dt interfaceC8734dt) throws IOException;

    /* JADX INFO: renamed from: vf */
    public static AbstractC8259td m37589vf(C8253ot c8253ot, String str) {
        Charset charset = C9649t.f43294i;
        if (c8253ot != null) {
            Charset charsetM37525t = c8253ot.m37525t();
            if (charsetM37525t == null) {
                c8253ot = C8253ot.m37523vf(c8253ot + "; charset=utf-8");
            } else {
                charset = charsetM37525t;
            }
        }
        return m37590vf(c8253ot, str.getBytes(charset));
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC8259td m37590vf(C8253ot c8253ot, byte[] bArr) {
        return m37591vf(c8253ot, bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC8259td m37591vf(final C8253ot c8253ot, final byte[] bArr, final int i, final int i2) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        C9649t.m46156vf(bArr.length, i, i2);
        return new AbstractC8259td() { // from class: com.byazt.ib.td.1
            @Override // com.byazt.p430ib.AbstractC8259td
            /* JADX INFO: renamed from: vf */
            public C8253ot mo37388vf() {
                return c8253ot;
            }

            @Override // com.byazt.p430ib.AbstractC8259td
            /* JADX INFO: renamed from: a */
            public long mo37387a() {
                return i2;
            }

            @Override // com.byazt.p430ib.AbstractC8259td
            /* JADX INFO: renamed from: vf */
            public void mo37389vf(InterfaceC8734dt interfaceC8734dt) throws IOException {
                interfaceC8734dt.mo40539t(bArr, i, i2);
            }
        };
    }
}
