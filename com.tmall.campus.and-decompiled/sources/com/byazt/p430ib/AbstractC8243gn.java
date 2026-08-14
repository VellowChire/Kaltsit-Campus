package com.byazt.p430ib;

import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.byazt.ib.gn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 1750})
public abstract class AbstractC8243gn implements Closeable {
    /* JADX INFO: renamed from: a */
    public abstract long mo27028a();

    /* JADX INFO: renamed from: t */
    public abstract InterfaceC8738i mo27029t();

    /* JADX INFO: renamed from: vf */
    public abstract C8253ot mo27030vf();

    /* JADX INFO: renamed from: dt */
    public final InputStream m37429dt() {
        return mo27029t().mo40568w();
    }

    /* JADX INFO: renamed from: i */
    public final byte[] m37430i() throws IOException {
        long jMo27028a = mo27028a();
        if (jMo27028a > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: ".concat(String.valueOf(jMo27028a)));
        }
        InterfaceC8738i interfaceC8738iMo27029t = mo27029t();
        try {
            byte[] bArrMo40550cz = interfaceC8738iMo27029t.mo40550cz();
            C9649t.m46157vf(interfaceC8738iMo27029t);
            if (jMo27028a == -1 || jMo27028a == bArrMo40550cz.length) {
                return bArrMo40550cz;
            }
            throw new IOException("Content-Length (" + jMo27028a + ") and stream length (" + bArrMo40550cz.length + ") disagree");
        } catch (Throwable th) {
            C9649t.m46157vf(interfaceC8738iMo27029t);
            throw th;
        }
    }

    /* JADX INFO: renamed from: w */
    public final String m37431w() throws IOException {
        InterfaceC8738i interfaceC8738iMo27029t = mo27029t();
        try {
            String strMo40563vf = interfaceC8738iMo27029t.mo40563vf(C9649t.m46152vf(interfaceC8738iMo27029t, m37426mj()));
            C9649t.m46157vf(interfaceC8738iMo27029t);
            return strMo40563vf;
        } catch (OutOfMemoryError unused) {
            C9649t.m46157vf(interfaceC8738iMo27029t);
            return null;
        } catch (Throwable th) {
            C9649t.m46157vf(interfaceC8738iMo27029t);
            throw th;
        }
    }

    /* JADX INFO: renamed from: mj */
    private Charset m37426mj() {
        C8253ot c8253otMo27030vf = mo27030vf();
        return c8253otMo27030vf != null ? c8253otMo27030vf.m37527vf(C9649t.f43294i) : C9649t.f43294i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C9649t.m46157vf(mo27029t());
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC8243gn m37428vf(C8253ot c8253ot, byte[] bArr) {
        return m37427vf(c8253ot, bArr.length, new C8746t().mo40538t(bArr));
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC8243gn m37427vf(final C8253ot c8253ot, final long j, final InterfaceC8738i interfaceC8738i) {
        if (interfaceC8738i == null) {
            throw new NullPointerException("source == null");
        }
        return new AbstractC8243gn() { // from class: com.byazt.ib.gn.1
            @Override // com.byazt.p430ib.AbstractC8243gn
            /* JADX INFO: renamed from: vf */
            public C8253ot mo27030vf() {
                return c8253ot;
            }

            @Override // com.byazt.p430ib.AbstractC8243gn
            /* JADX INFO: renamed from: a */
            public long mo27028a() {
                return j;
            }

            @Override // com.byazt.p430ib.AbstractC8243gn
            /* JADX INFO: renamed from: t */
            public InterfaceC8738i mo27029t() {
                return interfaceC8738i;
            }
        };
    }
}
