package com.google.common.hash;

import com.google.common.primitives.UnsignedBytes;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
final class Murmur3_128HashFunction extends AbstractHashFunction implements Serializable {
    private static final long serialVersionUID = 0;
    private final int seed;
    static final HashFunction MURMUR3_128 = new Murmur3_128HashFunction(0);
    static final HashFunction GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(Hashing.GOOD_FAST_HASH_SEED);

    public int bits() {
        return 128;
    }

    public Murmur3_128HashFunction(int i) {
        this.seed = i;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher() {
        return new Murmur3_128Hasher(this.seed);
    }

    public String toString() {
        int i = this.seed;
        StringBuilder sb = new StringBuilder(32);
        sb.append("Hashing.murmur3_128(");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public boolean equals(@CheckForNull Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.seed == ((Murmur3_128HashFunction) obj).seed;
    }

    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.seed;
    }

    public static final class Murmur3_128Hasher extends AbstractStreamingHasher {

        /* JADX INFO: renamed from: h1 */
        public long f52549h1;

        /* JADX INFO: renamed from: h2 */
        public long f52550h2;
        public int length;

        public static long fmix64(long j) {
            long j2 = (j ^ (j >>> 33)) * (-49064778989728563L);
            long j3 = (j2 ^ (j2 >>> 33)) * (-4265267296055464877L);
            return j3 ^ (j3 >>> 33);
        }

        public Murmur3_128Hasher(int i) {
            super(16);
            long j = i;
            this.f52549h1 = j;
            this.f52550h2 = j;
            this.length = 0;
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public void process(ByteBuffer byteBuffer) {
            bmix64(byteBuffer.getLong(), byteBuffer.getLong());
            this.length += 16;
        }

        public final void bmix64(long j, long j2) {
            long jMixK1 = mixK1(j) ^ this.f52549h1;
            this.f52549h1 = jMixK1;
            long jRotateLeft = Long.rotateLeft(jMixK1, 27);
            long j3 = this.f52550h2;
            this.f52549h1 = ((jRotateLeft + j3) * 5) + 1390208809;
            long jMixK2 = mixK2(j2) ^ j3;
            this.f52550h2 = jMixK2;
            this.f52550h2 = ((Long.rotateLeft(jMixK2, 31) + this.f52549h1) * 5) + 944331445;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.common.hash.AbstractStreamingHasher
        public void processRemaining(ByteBuffer byteBuffer) {
            long j;
            long j2;
            long j3;
            long j4;
            long j5;
            long j6;
            long j7;
            this.length += byteBuffer.remaining();
            long j8 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    j = 0;
                    j7 = j ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 2:
                    j2 = 0;
                    j = j2 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j7 = j ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 3:
                    j3 = 0;
                    j2 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j3;
                    j = j2 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j7 = j ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 4:
                    j4 = 0;
                    j3 = j4 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(3))) << 24);
                    j2 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j3;
                    j = j2 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j7 = j ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 5:
                    j5 = 0;
                    j4 = j5 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(4))) << 32);
                    j3 = j4 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(3))) << 24);
                    j2 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j3;
                    j = j2 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j7 = j ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 6:
                    j6 = 0;
                    j5 = (((long) UnsignedBytes.toInt(byteBuffer.get(5))) << 40) ^ j6;
                    j4 = j5 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(4))) << 32);
                    j3 = j4 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(3))) << 24);
                    j2 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j3;
                    j = j2 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j7 = j ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 7:
                    j6 = ((long) UnsignedBytes.toInt(byteBuffer.get(6))) << 48;
                    j5 = (((long) UnsignedBytes.toInt(byteBuffer.get(5))) << 40) ^ j6;
                    j4 = j5 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(4))) << 32);
                    j3 = j4 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(3))) << 24);
                    j2 = (((long) UnsignedBytes.toInt(byteBuffer.get(2))) << 16) ^ j3;
                    j = j2 ^ (((long) UnsignedBytes.toInt(byteBuffer.get(1))) << 8);
                    j7 = j ^ ((long) UnsignedBytes.toInt(byteBuffer.get(0)));
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 8:
                    j7 = byteBuffer.getLong();
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 9:
                    j8 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j7 = byteBuffer.getLong();
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 10:
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j8 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j7 = byteBuffer.getLong();
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 11:
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j8 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j7 = byteBuffer.getLong();
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 12:
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(11))) << 24;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j8 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j7 = byteBuffer.getLong();
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 13:
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(12))) << 32;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(11))) << 24;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j8 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j7 = byteBuffer.getLong();
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 14:
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(13))) << 40;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(12))) << 32;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(11))) << 24;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j8 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j7 = byteBuffer.getLong();
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                case 15:
                    j8 = ((long) UnsignedBytes.toInt(byteBuffer.get(14))) << 48;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(13))) << 40;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(12))) << 32;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(11))) << 24;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(10))) << 16;
                    j8 ^= ((long) UnsignedBytes.toInt(byteBuffer.get(9))) << 8;
                    j8 ^= (long) UnsignedBytes.toInt(byteBuffer.get(8));
                    j7 = byteBuffer.getLong();
                    this.f52549h1 = mixK1(j7) ^ this.f52549h1;
                    this.f52550h2 ^= mixK2(j8);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public HashCode makeHash() {
            long j = this.f52549h1;
            int i = this.length;
            long j2 = j ^ ((long) i);
            long j3 = this.f52550h2 ^ ((long) i);
            long j4 = j2 + j3;
            this.f52549h1 = j4;
            this.f52550h2 = j3 + j4;
            this.f52549h1 = fmix64(j4);
            long jFmix64 = fmix64(this.f52550h2);
            long j5 = this.f52549h1 + jFmix64;
            this.f52549h1 = j5;
            this.f52550h2 = jFmix64 + j5;
            return HashCode.fromBytesNoCopy(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f52549h1).putLong(this.f52550h2).array());
        }

        public static long mixK1(long j) {
            return Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
        }

        public static long mixK2(long j) {
            return Long.rotateLeft(j * 5545529020109919103L, 33) * (-8663945395140668459L);
        }
    }
}
