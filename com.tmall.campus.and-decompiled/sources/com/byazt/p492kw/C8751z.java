package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.byazt.kw.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public final class C8751z implements InterfaceC8747tn {

    /* JADX INFO: renamed from: a */
    public final Inflater f38822a;

    /* JADX INFO: renamed from: dt */
    public boolean f38823dt;

    /* JADX INFO: renamed from: t */
    public int f38824t;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC8738i f38825vf;

    public C8751z(InterfaceC8738i interfaceC8738i, Inflater inflater) {
        if (interfaceC8738i == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.f38825vf = interfaceC8738i;
        this.f38822a = inflater;
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn
    /* JADX INFO: renamed from: vf */
    public long mo35050vf(C8746t c8746t, long j) throws IOException {
        boolean zM40654a;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.f38823dt) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            zM40654a = m40654a();
            try {
                C8742lg c8742lgM40615i = c8746t.m40615i(1);
                int iInflate = this.f38822a.inflate(c8742lgM40615i.f38796vf, c8742lgM40615i.f38795t, (int) Math.min(j, 8192 - c8742lgM40615i.f38795t));
                if (iInflate > 0) {
                    c8742lgM40615i.f38795t += iInflate;
                    long j2 = iInflate;
                    c8746t.f38803a += j2;
                    return j2;
                }
                if (!this.f38822a.finished() && !this.f38822a.needsDictionary()) {
                }
                m40653t();
                if (c8742lgM40615i.f38791a != c8742lgM40615i.f38795t) {
                    return -1L;
                }
                c8746t.f38804vf = c8742lgM40615i.m40589a();
                C8745qa.m40602vf(c8742lgM40615i);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!zM40654a);
        throw new EOFException("source exhausted prematurely");
    }

    /* JADX INFO: renamed from: a */
    public final boolean m40654a() throws IOException {
        if (!this.f38822a.needsInput()) {
            return false;
        }
        m40653t();
        if (this.f38822a.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.f38825vf.mo40554i()) {
            return true;
        }
        C8742lg c8742lg = this.f38825vf.mo40559t().f38804vf;
        int i = c8742lg.f38795t;
        int i2 = c8742lg.f38791a;
        int i3 = i - i2;
        this.f38824t = i3;
        this.f38822a.setInput(c8742lg.f38796vf, i2, i3);
        return false;
    }

    /* JADX INFO: renamed from: t */
    private void m40653t() throws IOException {
        int i = this.f38824t;
        if (i == 0) {
            return;
        }
        int remaining = i - this.f38822a.getRemaining();
        this.f38824t -= remaining;
        this.f38825vf.mo40570y(remaining);
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn
    /* JADX INFO: renamed from: vf */
    public C8732c mo35051vf() {
        return this.f38825vf.mo35051vf();
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f38823dt) {
            return;
        }
        this.f38822a.end();
        this.f38823dt = true;
        this.f38825vf.close();
    }
}
