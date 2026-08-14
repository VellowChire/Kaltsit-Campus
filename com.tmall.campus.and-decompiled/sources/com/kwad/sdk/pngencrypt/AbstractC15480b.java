package com.kwad.sdk.pngencrypt;

import com.kwad.sdk.pngencrypt.ChunkReader;
import com.kwad.sdk.pngencrypt.chunk.C15483b;
import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15480b implements InterfaceC15507f, Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final int bjA;
    private byte[] bjB;
    private int bjC;
    protected boolean bjD;
    protected boolean bjE;
    private int bjF;
    private long bjG;
    private DeflatedChunksSet bjH;
    private ChunkReader bjI;
    private long bjJ;
    private ErrorBehaviour bjK;
    private final byte[] bjz;
    protected boolean closed;

    /* JADX INFO: renamed from: D */
    public boolean mo70489D(int i, String str) {
        return false;
    }

    /* JADX INFO: renamed from: SF */
    public boolean mo70490SF() {
        return true;
    }

    /* JADX INFO: renamed from: hk */
    public abstract DeflatedChunksSet mo70495hk(String str);

    /* JADX INFO: renamed from: hl */
    public boolean mo70496hl(String str) {
        return false;
    }

    public AbstractC15480b() {
        this(C15515n.m70586Tg());
    }

    private AbstractC15480b(byte[] bArr) {
        this.bjB = new byte[8];
        this.bjC = 0;
        this.bjD = false;
        this.bjE = false;
        this.closed = false;
        this.bjF = 0;
        this.bjG = 0L;
        this.bjK = ErrorBehaviour.STRICT;
        this.bjz = bArr;
        int length = bArr == null ? 0 : bArr.length;
        this.bjA = length;
        this.bjD = length <= 0;
    }

    @Override // com.kwad.sdk.pngencrypt.InterfaceC15507f
    /* JADX INFO: renamed from: a */
    public int mo70468a(byte[] bArr, int i, int i2) {
        if (this.closed) {
            return -1;
        }
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 0) {
            new PngjException("This should not happen. Bad length: " + i2);
        }
        if (this.bjD) {
            ChunkReader chunkReader = this.bjI;
            if (chunkReader == null || chunkReader.isDone()) {
                int i3 = this.bjC;
                int i4 = 8 - i3;
                if (i4 <= i2) {
                    i2 = i4;
                }
                System.arraycopy(bArr, i, this.bjB, i3, i2);
                int i5 = this.bjC + i2;
                this.bjC = i5;
                this.bjG += (long) i2;
                if (i5 == 8) {
                    this.bjF++;
                    mo70494c(C15515n.m70592g(this.bjB, 0), C15483b.m70527i(this.bjB, 4), this.bjG - 8);
                    this.bjC = 0;
                }
            } else {
                int iMo70468a = this.bjI.mo70468a(bArr, i, i2);
                if (iMo70468a < 0) {
                    return -1;
                }
                this.bjG += (long) iMo70468a;
                return iMo70468a;
            }
        } else {
            int i6 = this.bjA;
            int i7 = this.bjC;
            int i8 = i6 - i7;
            if (i8 <= i2) {
                i2 = i8;
            }
            System.arraycopy(bArr, i, this.bjB, i7, i2);
            int i9 = this.bjC + i2;
            this.bjC = i9;
            if (i9 == this.bjA) {
                m70488l(this.bjB);
                this.bjC = 0;
                this.bjD = true;
            }
            this.bjG += (long) i2;
        }
        return i2;
    }

    /* JADX INFO: renamed from: c */
    public void mo70494c(int i, String str, long j) {
        if (str.length() != 4 || !C15483b.blA.matcher(str).matches()) {
            new PngjException("Bad chunk id: " + str);
        }
        if (i < 0) {
            new PngjException("Bad chunk len: " + i);
        }
        if (str.equals("IDAT")) {
            this.bjJ += (long) i;
        }
        boolean zMo70490SF = mo70490SF();
        boolean zMo70489D = mo70489D(i, str);
        boolean zMo70496hl = mo70496hl(str);
        DeflatedChunksSet deflatedChunksSet = this.bjH;
        boolean zM70479ho = (deflatedChunksSet == null || deflatedChunksSet.isClosed()) ? false : this.bjH.m70479ho(str);
        if (zMo70496hl && !zMo70489D) {
            if (!zM70479ho) {
                DeflatedChunksSet deflatedChunksSet2 = this.bjH;
                if (deflatedChunksSet2 != null && !deflatedChunksSet2.isDone()) {
                    new PngjException("new IDAT-like chunk when previous was not done");
                }
                this.bjH = mo70495hk(str);
            }
            this.bjI = new AbstractC15505d(i, str, zMo70490SF, j, this.bjH) { // from class: com.kwad.sdk.pngencrypt.b.1
                @Override // com.kwad.sdk.pngencrypt.AbstractC15505d, com.kwad.sdk.pngencrypt.ChunkReader
                /* JADX INFO: renamed from: SE */
                public final void mo70467SE() {
                    super.mo70467SE();
                    AbstractC15480b.this.mo70493a(this);
                }
            };
        } else {
            this.bjI = m70487a(str, i, j, zMo70489D);
        }
        ChunkReader chunkReader = this.bjI;
        if (chunkReader == null || zMo70490SF) {
            return;
        }
        chunkReader.m70470ci(false);
    }

    /* JADX INFO: renamed from: a */
    private ChunkReader m70487a(String str, int i, long j, boolean z) {
        return new ChunkReader(i, str, j, z ? ChunkReader.ChunkReaderMode.SKIP : ChunkReader.ChunkReaderMode.BUFFER) { // from class: com.kwad.sdk.pngencrypt.b.2
            @Override // com.kwad.sdk.pngencrypt.ChunkReader
            /* JADX INFO: renamed from: SE */
            public final void mo70467SE() {
                AbstractC15480b.this.mo70493a(this);
            }

            @Override // com.kwad.sdk.pngencrypt.ChunkReader
            /* JADX INFO: renamed from: a */
            public final void mo70469a(int i2, byte[] bArr, int i3, int i4) {
                new PngjException("should never happen");
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public void mo70493a(ChunkReader chunkReader) {
        if (this.bjF == 1 && !m70485SI().equals(chunkReader.m70466SD().f59703id)) {
            String str = "Bad first chunk: " + chunkReader.m70466SD().f59703id + " expected: " + m70485SI();
            if (this.bjK.f59700c < ErrorBehaviour.SUPER_LENIENT.f59700c) {
                new PngjException(str);
            }
        }
        m70486SJ();
        if (chunkReader.m70466SD().f59703id.equals(m70486SJ())) {
            this.bjE = true;
            close();
        }
    }

    /* JADX INFO: renamed from: l */
    private static void m70488l(byte[] bArr) {
        if (Arrays.equals(bArr, C15515n.m70586Tg())) {
            return;
        }
        new PngjException("Bad signature:" + Arrays.toString(bArr));
    }

    @Override // com.kwad.sdk.pngencrypt.InterfaceC15507f
    public final boolean isDone() {
        return this.bjE;
    }

    /* JADX INFO: renamed from: SG */
    public final long m70491SG() {
        return this.bjG;
    }

    /* JADX INFO: renamed from: SH */
    public final DeflatedChunksSet m70492SH() {
        return this.bjH;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        DeflatedChunksSet deflatedChunksSet = this.bjH;
        if (deflatedChunksSet != null) {
            deflatedChunksSet.close();
        }
        this.closed = true;
    }

    /* JADX INFO: renamed from: SI */
    private static String m70485SI() {
        return "IHDR";
    }

    /* JADX INFO: renamed from: SJ */
    private static String m70486SJ() {
        return "IEND";
    }
}
