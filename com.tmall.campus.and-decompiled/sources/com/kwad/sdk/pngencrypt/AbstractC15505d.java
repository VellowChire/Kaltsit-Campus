package com.kwad.sdk.pngencrypt;

import com.kwad.sdk.pngencrypt.ChunkReader;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15505d extends ChunkReader {
    protected final DeflatedChunksSet bkc;
    protected boolean bkd;
    protected boolean bke;
    protected byte[] bkf;
    protected int bkg;

    public AbstractC15505d(int i, String str, long j, DeflatedChunksSet deflatedChunksSet) {
        super(i, str, j, ChunkReader.ChunkReaderMode.PROCESS);
        this.bkd = false;
        this.bke = false;
        this.bkg = -1;
        this.bkc = deflatedChunksSet;
        deflatedChunksSet.m70476a(this);
    }

    @Override // com.kwad.sdk.pngencrypt.ChunkReader
    /* JADX INFO: renamed from: a */
    public final void mo70469a(int i, byte[] bArr, int i2, int i3) {
        if (this.bke && i < 4) {
            while (i < 4 && i3 > 0) {
                this.bkf[i] = bArr[i2];
                i++;
                i2++;
                i3--;
            }
        }
        if (i3 > 0) {
            this.bkc.m70477b(bArr, i2, i3);
            if (this.bkd) {
                System.arraycopy(bArr, i2, m70466SD().data, this.bjv, i3);
            }
        }
    }

    @Override // com.kwad.sdk.pngencrypt.ChunkReader
    /* JADX INFO: renamed from: SE */
    public void mo70467SE() {
        int iM70592g;
        if (!this.bke || this.bkg < 0 || (iM70592g = C15515n.m70592g(this.bkf, 0)) == this.bkg) {
            return;
        }
        new PngjException("bad chunk sequence for fDAT chunk " + iM70592g + " expected " + this.bkg);
    }

    /* JADX INFO: renamed from: fj */
    public final void m70563fj(int i) {
        this.bkg = i;
    }
}
