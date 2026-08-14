package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
final class SipHashFunction extends AbstractHashFunction implements Serializable {
    static final HashFunction SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c */
    private final int f52554c;

    /* JADX INFO: renamed from: d */
    private final int f52555d;

    /* JADX INFO: renamed from: k0 */
    private final long f52556k0;

    /* JADX INFO: renamed from: k1 */
    private final long f52557k1;

    public int bits() {
        return 64;
    }

    public SipHashFunction(int i, int i2, long j, long j2) {
        Preconditions.checkArgument(i > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i);
        Preconditions.checkArgument(i2 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i2);
        this.f52554c = i;
        this.f52555d = i2;
        this.f52556k0 = j;
        this.f52557k1 = j2;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher() {
        return new SipHasher(this.f52554c, this.f52555d, this.f52556k0, this.f52557k1);
    }

    public String toString() {
        int i = this.f52554c;
        int i2 = this.f52555d;
        long j = this.f52556k0;
        long j2 = this.f52557k1;
        StringBuilder sb = new StringBuilder(81);
        sb.append("Hashing.sipHash");
        sb.append(i);
        sb.append(i2);
        sb.append("(");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append(")");
        return sb.toString();
    }

    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        return this.f52554c == sipHashFunction.f52554c && this.f52555d == sipHashFunction.f52555d && this.f52556k0 == sipHashFunction.f52556k0 && this.f52557k1 == sipHashFunction.f52557k1;
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.f52554c) ^ this.f52555d)) ^ this.f52556k0) ^ this.f52557k1);
    }

    public static final class SipHasher extends AbstractStreamingHasher {

        /* JADX INFO: renamed from: b */
        public long f52558b;

        /* JADX INFO: renamed from: c */
        public final int f52559c;

        /* JADX INFO: renamed from: d */
        public final int f52560d;
        public long finalM;

        /* JADX INFO: renamed from: v0 */
        public long f52561v0;

        /* JADX INFO: renamed from: v1 */
        public long f52562v1;

        /* JADX INFO: renamed from: v2 */
        public long f52563v2;

        /* JADX INFO: renamed from: v3 */
        public long f52564v3;

        public SipHasher(int i, int i2, long j, long j2) {
            super(8);
            this.f52558b = 0L;
            this.finalM = 0L;
            this.f52559c = i;
            this.f52560d = i2;
            this.f52561v0 = 8317987319222330741L ^ j;
            this.f52562v1 = 7237128888997146477L ^ j2;
            this.f52563v2 = 7816392313619706465L ^ j;
            this.f52564v3 = 8387220255154660723L ^ j2;
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public void process(ByteBuffer byteBuffer) {
            this.f52558b += 8;
            processM(byteBuffer.getLong());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public void processRemaining(ByteBuffer byteBuffer) {
            this.f52558b += (long) byteBuffer.remaining();
            int i = 0;
            while (byteBuffer.hasRemaining()) {
                this.finalM ^= (((long) byteBuffer.get()) & 255) << i;
                i += 8;
            }
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public HashCode makeHash() {
            long j = this.finalM ^ (this.f52558b << 56);
            this.finalM = j;
            processM(j);
            this.f52563v2 ^= 255;
            sipRound(this.f52560d);
            return HashCode.fromLong(((this.f52561v0 ^ this.f52562v1) ^ this.f52563v2) ^ this.f52564v3);
        }

        public final void processM(long j) {
            this.f52564v3 ^= j;
            sipRound(this.f52559c);
            this.f52561v0 = j ^ this.f52561v0;
        }

        public final void sipRound(int i) {
            for (int i2 = 0; i2 < i; i2++) {
                long j = this.f52561v0;
                long j2 = this.f52562v1;
                this.f52561v0 = j + j2;
                this.f52563v2 += this.f52564v3;
                this.f52562v1 = Long.rotateLeft(j2, 13);
                long jRotateLeft = Long.rotateLeft(this.f52564v3, 16);
                long j3 = this.f52562v1;
                long j4 = this.f52561v0;
                this.f52562v1 = j3 ^ j4;
                this.f52564v3 = jRotateLeft ^ this.f52563v2;
                long jRotateLeft2 = Long.rotateLeft(j4, 32);
                long j5 = this.f52563v2;
                long j6 = this.f52562v1;
                this.f52563v2 = j5 + j6;
                this.f52561v0 = jRotateLeft2 + this.f52564v3;
                this.f52562v1 = Long.rotateLeft(j6, 17);
                long jRotateLeft3 = Long.rotateLeft(this.f52564v3, 21);
                long j7 = this.f52562v1;
                long j8 = this.f52563v2;
                this.f52562v1 = j7 ^ j8;
                this.f52564v3 = jRotateLeft3 ^ this.f52561v0;
                this.f52563v2 = Long.rotateLeft(j8, 32);
            }
        }
    }
}
