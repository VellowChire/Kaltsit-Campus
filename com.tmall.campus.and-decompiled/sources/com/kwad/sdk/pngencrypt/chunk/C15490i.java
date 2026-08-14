package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;
import com.kwad.sdk.pngencrypt.C15515n;
import com.kwad.sdk.pngencrypt.PngjException;
import java.io.ByteArrayInputStream;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.chunk.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C15490i extends AbstractC15497p {
    private int bkv;
    private int bkw;
    private int blQ;
    private int blR;
    private int blS;
    private int blT;
    private int blU;

    public C15490i(C15512k c15512k) {
        super("IHDR", c15512k);
        if (c15512k != null) {
            m70546Tw();
        }
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    /* JADX INFO: renamed from: a */
    public final void mo70511a(C15485d c15485d) {
        if (c15485d.len != 13) {
            throw new PngjException("Bad IDHR len " + c15485d.len);
        }
        ByteArrayInputStream byteArrayInputStreamM70532To = c15485d.m70532To();
        this.bkw = C15515n.m70590f(byteArrayInputStreamM70532To);
        this.bkv = C15515n.m70590f(byteArrayInputStreamM70532To);
        this.blQ = C15515n.m70588e(byteArrayInputStreamM70532To);
        this.blR = C15515n.m70588e(byteArrayInputStreamM70532To);
        this.blS = C15515n.m70588e(byteArrayInputStreamM70532To);
        this.blT = C15515n.m70588e(byteArrayInputStreamM70532To);
        this.blU = C15515n.m70588e(byteArrayInputStreamM70532To);
    }

    /* JADX INFO: renamed from: SZ */
    private int m70542SZ() {
        return this.bkw;
    }

    /* JADX INFO: renamed from: fv */
    private void m70550fv(int i) {
        this.bkw = i;
    }

    /* JADX INFO: renamed from: SY */
    private int m70541SY() {
        return this.bkv;
    }

    /* JADX INFO: renamed from: fw */
    private void m70551fw(int i) {
        this.bkv = i;
    }

    /* JADX INFO: renamed from: Ts */
    private int m70543Ts() {
        return this.blQ;
    }

    /* JADX INFO: renamed from: fx */
    private void m70552fx(int i) {
        this.blQ = i;
    }

    /* JADX INFO: renamed from: Tt */
    private int m70544Tt() {
        return this.blR;
    }

    /* JADX INFO: renamed from: fy */
    private void m70553fy(int i) {
        this.blR = i;
    }

    /* JADX INFO: renamed from: fz */
    private void m70554fz(int i) {
        this.blS = 0;
    }

    /* JADX INFO: renamed from: fA */
    private void m70548fA(int i) {
        this.blT = 0;
    }

    /* JADX INFO: renamed from: Tu */
    private int m70545Tu() {
        return this.blU;
    }

    /* JADX INFO: renamed from: fB */
    private void m70549fB(int i) {
        this.blU = 0;
    }

    /* JADX INFO: renamed from: Tv */
    public final boolean m70555Tv() {
        return m70545Tu() == 1;
    }

    /* JADX INFO: renamed from: Tw */
    private void m70546Tw() {
        m70550fv(this.bkK.bkw);
        m70551fw(this.bkK.bkv);
        m70552fx(this.bkK.bkO);
        C15512k c15512k = this.bkK;
        int i = c15512k.bkQ ? 4 : 0;
        if (c15512k.bkS) {
            i++;
        }
        if (!c15512k.bkR) {
            i += 2;
        }
        m70553fy(i);
        m70554fz(0);
        m70548fA(0);
        m70549fB(0);
    }

    /* JADX INFO: renamed from: Tx */
    public final C15512k m70556Tx() {
        m70547Ty();
        return new C15512k(m70542SZ(), m70541SY(), m70543Ts(), (m70544Tt() & 4) != 0, m70544Tt() == 0 || m70544Tt() == 4, (m70544Tt() & 1) != 0);
    }

    /* JADX INFO: renamed from: Ty */
    private void m70547Ty() {
        if (this.bkw <= 0 || this.bkv <= 0 || this.blS != 0 || this.blT != 0) {
            throw new PngjException("bad IHDR: col/row/compmethod/filmethod invalid");
        }
        int i = this.blQ;
        if (i != 1 && i != 2 && i != 4 && i != 8 && i != 16) {
            throw new PngjException("bad IHDR: bitdepth invalid");
        }
        int i2 = this.blU;
        if (i2 < 0 || i2 > 1) {
            throw new PngjException("bad IHDR: interlace invalid");
        }
        int i3 = this.blR;
        if (i3 != 0) {
            if (i3 != 6 && i3 != 2) {
                if (i3 == 3) {
                    if (i == 16) {
                        throw new PngjException("bad IHDR: bitdepth invalid");
                    }
                    return;
                } else if (i3 != 4) {
                    throw new PngjException("bad IHDR: invalid colormodel");
                }
            }
            if (i != 8 && i != 16) {
                throw new PngjException("bad IHDR: bitdepth invalid");
            }
        }
    }
}
