package com.kwad.sdk.pngencrypt;

import com.kwad.sdk.pngencrypt.ChunkReader;
import com.kwad.sdk.pngencrypt.chunk.C15482a;
import com.kwad.sdk.pngencrypt.chunk.C15483b;
import com.kwad.sdk.pngencrypt.chunk.C15486e;
import com.kwad.sdk.pngencrypt.chunk.C15490i;
import com.kwad.sdk.pngencrypt.chunk.ChunkLoadBehaviour;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15481c extends AbstractC15480b {
    protected C15512k bjM;
    protected C15512k bjN;
    protected C15506e bjO;
    protected int bjP = -1;
    protected C15486e bjQ = null;
    private long bjS = 0;
    private boolean bjT = true;
    private boolean bjU = false;
    private Set<String> bjV = new HashSet();
    private long bjW = 0;
    private long bjX = 0;
    private long bjY = 0;
    private ChunkLoadBehaviour bka = ChunkLoadBehaviour.LOAD_CHUNK_ALWAYS;
    protected final boolean bjR = false;
    private InterfaceC15508g bjZ = new C15482a();

    public C15481c(boolean z) {
    }

    /* JADX INFO: renamed from: hm */
    private void m70499hm(String str) {
        if (str.equals("IHDR")) {
            if (this.bjP < 0) {
                this.bjP = 0;
                return;
            }
            new PngjException("unexpected chunk " + str);
            return;
        }
        if (str.equals("PLTE")) {
            int i = this.bjP;
            if (i == 0 || i == 1) {
                this.bjP = 2;
                return;
            }
            new PngjException("unexpected chunk here " + str);
            return;
        }
        if (str.equals("IDAT")) {
            int i2 = this.bjP;
            if (i2 >= 0 && i2 <= 4) {
                this.bjP = 4;
                return;
            }
            new PngjException("unexpected chunk " + str);
            return;
        }
        if (str.equals("IEND")) {
            if (this.bjP >= 4) {
                this.bjP = 6;
                return;
            }
            new PngjException("unexpected chunk " + str);
            return;
        }
        int i3 = this.bjP;
        if (i3 <= 1) {
            this.bjP = 1;
        } else if (i3 <= 3) {
            this.bjP = 3;
        } else {
            this.bjP = 5;
        }
    }

    @Override // com.kwad.sdk.pngencrypt.AbstractC15480b
    /* JADX INFO: renamed from: D */
    public final boolean mo70489D(int i, String str) {
        if (super.mo70489D(i, str)) {
            return true;
        }
        if (this.bjW > 0 && ((long) i) + m70491SG() > this.bjW) {
            new PngjException("Maximum total bytes to read exceeeded: " + this.bjW + " offset:" + m70491SG() + " len=" + i);
        }
        if (this.bjV.contains(str)) {
            return true;
        }
        if (C15483b.m70524hq(str)) {
            return false;
        }
        long j = this.bjX;
        if (j > 0 && i > j) {
            return true;
        }
        long j2 = this.bjY;
        if (j2 > 0 && i > j2 - this.bjS) {
            return true;
        }
        int i2 = AnonymousClass1.bkb[this.bka.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return true;
            }
        } else if (!C15483b.m70526hs(str)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.c$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] bkb;

        static {
            int[] iArr = new int[ChunkLoadBehaviour.values().length];
            bkb = iArr;
            try {
                iArr[ChunkLoadBehaviour.LOAD_CHUNK_IF_SAFE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                bkb[ChunkLoadBehaviour.LOAD_CHUNK_NEVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: SK */
    private int m70497SK() {
        return this.bjP;
    }

    /* JADX INFO: renamed from: SL */
    public final boolean m70501SL() {
        return m70497SK() < 4;
    }

    @Override // com.kwad.sdk.pngencrypt.AbstractC15480b
    /* JADX INFO: renamed from: a */
    public final void mo70493a(ChunkReader chunkReader) {
        super.mo70493a(chunkReader);
        if (chunkReader.m70466SD().f59703id.equals("IHDR")) {
            C15490i c15490i = new C15490i(null);
            c15490i.mo70511a(chunkReader.m70466SD());
            C15512k c15512kM70556Tx = c15490i.m70556Tx();
            this.bjM = c15512kM70556Tx;
            this.bjN = c15512kM70556Tx;
            if (c15490i.m70555Tv()) {
                this.bjO = new C15506e(this.bjN);
            }
            this.bjQ = new C15486e(this.bjM);
        }
        ChunkReader.ChunkReaderMode chunkReaderMode = chunkReader.bjt;
        ChunkReader.ChunkReaderMode chunkReaderMode2 = ChunkReader.ChunkReaderMode.BUFFER;
        if (chunkReaderMode == chunkReaderMode2 && m70500hn(chunkReader.m70466SD().f59703id)) {
            this.bjS += (long) chunkReader.m70466SD().len;
        }
        if (chunkReader.bjt == chunkReaderMode2 || this.bjU) {
            this.bjQ.m70539a(this.bjZ.mo70517a(chunkReader.m70466SD(), m70503SN()), this.bjP);
        }
    }

    /* JADX INFO: renamed from: hn */
    private static boolean m70500hn(String str) {
        return !C15483b.m70524hq(str);
    }

    @Override // com.kwad.sdk.pngencrypt.AbstractC15480b
    /* JADX INFO: renamed from: hk */
    public final DeflatedChunksSet mo70495hk(String str) {
        return new C15511j(str, this.bjR, m70498SP(), this.bjO);
    }

    /* JADX INFO: renamed from: SM */
    public final C15511j m70502SM() {
        DeflatedChunksSet deflatedChunksSetM70492SH = m70492SH();
        if (deflatedChunksSetM70492SH instanceof C15511j) {
            return (C15511j) deflatedChunksSetM70492SH;
        }
        return null;
    }

    @Override // com.kwad.sdk.pngencrypt.AbstractC15480b
    /* JADX INFO: renamed from: hl */
    public final boolean mo70496hl(String str) {
        return str.equals("IDAT");
    }

    @Override // com.kwad.sdk.pngencrypt.AbstractC15480b, com.kwad.sdk.pngencrypt.InterfaceC15507f
    /* JADX INFO: renamed from: a */
    public final int mo70468a(byte[] bArr, int i, int i2) {
        return super.mo70468a(bArr, i, i2);
    }

    /* JADX INFO: renamed from: SN */
    public final C15512k m70503SN() {
        return this.bjM;
    }

    /* JADX INFO: renamed from: SO */
    public final C15506e m70504SO() {
        return this.bjO;
    }

    @Override // com.kwad.sdk.pngencrypt.AbstractC15480b
    /* JADX INFO: renamed from: c */
    public final void mo70494c(int i, String str, long j) {
        m70499hm(str);
        super.mo70494c(i, str, j);
    }

    @Override // com.kwad.sdk.pngencrypt.AbstractC15480b, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.bjP != 6) {
            this.bjP = 6;
        }
        super.close();
    }

    /* JADX INFO: renamed from: aW */
    public final void m70505aW(long j) {
        this.bjW = j;
    }

    /* JADX INFO: renamed from: aX */
    public final void m70506aX(long j) {
        this.bjX = j;
    }

    /* JADX INFO: renamed from: aY */
    public final void m70507aY(long j) {
        this.bjY = j;
    }

    @Override // com.kwad.sdk.pngencrypt.AbstractC15480b
    /* JADX INFO: renamed from: SF */
    public final boolean mo70490SF() {
        return this.bjT;
    }

    /* JADX INFO: renamed from: cj */
    public final void m70508cj(boolean z) {
        this.bjT = false;
    }

    /* JADX INFO: renamed from: SP */
    private C15512k m70498SP() {
        return this.bjN;
    }
}
