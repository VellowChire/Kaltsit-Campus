package com.kwad.sdk.pngencrypt;

import com.kwad.sdk.pngencrypt.chunk.C15485d;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ChunkReader implements InterfaceC15507f {
    public final ChunkReaderMode bjt;
    private final C15485d bju;
    private boolean bjx;
    protected int bjv = 0;
    private int bjw = 0;
    protected ErrorBehaviour bjy = ErrorBehaviour.STRICT;

    public enum ChunkReaderMode {
        BUFFER,
        PROCESS,
        SKIP
    }

    /* JADX INFO: renamed from: SE */
    public abstract void mo70467SE();

    /* JADX INFO: renamed from: a */
    public abstract void mo70469a(int i, byte[] bArr, int i2, int i3);

    public ChunkReader(int i, String str, long j, ChunkReaderMode chunkReaderMode) {
        if (chunkReaderMode == null || str.length() != 4 || i < 0) {
            new PngjException("Bad chunk paramenters: " + chunkReaderMode);
        }
        this.bjt = chunkReaderMode;
        C15485d c15485d = new C15485d(i, str, chunkReaderMode == ChunkReaderMode.BUFFER);
        this.bju = c15485d;
        c15485d.m70534aZ(j);
        this.bjx = chunkReaderMode != ChunkReaderMode.SKIP;
    }

    /* JADX INFO: renamed from: SD */
    public final C15485d m70466SD() {
        return this.bju;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.kwad.sdk.pngencrypt.InterfaceC15507f
    /* JADX INFO: renamed from: a */
    public final int mo70468a(byte[] bArr, int i, int i2) {
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 0) {
            new PngjException("negative length??");
        }
        if (this.bjv == 0 && this.bjw == 0 && this.bjx) {
            C15485d c15485d = this.bju;
            c15485d.m70536e(c15485d.blB, 0, 4);
        }
        C15485d c15485d2 = this.bju;
        int i4 = c15485d2.len - this.bjv;
        if (i4 > i2) {
            i4 = i2;
        }
        if (i4 > 0 || this.bjw == 0) {
            if (this.bjx && this.bjt != ChunkReaderMode.BUFFER && i4 > 0) {
                c15485d2.m70536e(bArr, i, i4);
            }
            ChunkReaderMode chunkReaderMode = this.bjt;
            if (chunkReaderMode == ChunkReaderMode.BUFFER) {
                byte[] bArr2 = this.bju.data;
                if (bArr2 != bArr && i4 > 0) {
                    System.arraycopy(bArr, i, bArr2, this.bjv, i4);
                }
            } else if (chunkReaderMode == ChunkReaderMode.PROCESS) {
                mo70469a(this.bjv, bArr, i, i4);
            }
            this.bjv += i4;
            i += i4;
            i2 -= i4;
        }
        int i5 = this.bjv;
        C15485d c15485d3 = this.bju;
        if (i5 == c15485d3.len) {
            int i6 = this.bjw;
            int i7 = 4 - i6;
            if (i7 <= i2) {
                i2 = i7;
            }
            if (i2 > 0) {
                byte[] bArr3 = c15485d3.blD;
                if (bArr != bArr3) {
                    System.arraycopy(bArr, i, bArr3, i6, i2);
                }
                int i8 = this.bjw + i2;
                this.bjw = i8;
                if (i8 == 4) {
                    if (this.bjx) {
                        if (this.bjt == ChunkReaderMode.BUFFER) {
                            C15485d c15485d4 = this.bju;
                            c15485d4.m70536e(c15485d4.data, 0, c15485d4.len);
                        }
                        this.bju.m70535ck(this.bjy == ErrorBehaviour.STRICT);
                    }
                    mo70467SE();
                }
            }
            i3 = i2;
        }
        if (i4 > 0 || i3 > 0) {
            return i4 + i3;
        }
        return -1;
    }

    @Override // com.kwad.sdk.pngencrypt.InterfaceC15507f
    public final boolean isDone() {
        return this.bjw == 4;
    }

    /* JADX INFO: renamed from: ci */
    public final void m70470ci(boolean z) {
        this.bjx = false;
    }

    public int hashCode() {
        C15485d c15485d = this.bju;
        return (c15485d == null ? 0 : c15485d.hashCode()) + 31;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ChunkReader chunkReader = (ChunkReader) obj;
        C15485d c15485d = this.bju;
        if (c15485d == null) {
            if (chunkReader.bju != null) {
                return false;
            }
        } else if (!c15485d.equals(chunkReader.bju)) {
            return false;
        }
        return true;
    }

    public String toString() {
        return this.bju.toString();
    }
}
