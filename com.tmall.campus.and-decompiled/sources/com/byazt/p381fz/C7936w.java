package com.byazt.p381fz;

import android.util.ArrayMap;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.RequiresApi;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.fz.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 735, 80})
public final class C7936w {

    /* JADX INFO: renamed from: vf */
    public static final HashMap<String, SparseArray<C7928ju>> f34021vf = new HashMap<>();

    @RequiresApi(api = 21)
    /* JADX INFO: renamed from: vf */
    public static void m35194vf(Map<Integer, byte[]> map, RandomAccessFile randomAccessFile, C7928ju c7928ju) throws SecurityException {
        if (map.isEmpty()) {
            throw new SecurityException("No digests provided");
        }
        ArrayMap arrayMap = new ArrayMap();
        boolean z = true;
        if (map.containsKey(1)) {
            arrayMap.put(1, map.get(1));
        }
        if (map.containsKey(2)) {
            arrayMap.put(2, map.get(2));
        }
        if (!arrayMap.isEmpty()) {
            try {
                m35193vf(arrayMap, randomAccessFile.getFD(), c7928ju);
                z = false;
            } catch (IOException e) {
                throw new SecurityException("Cannot get FD", e);
            }
        }
        if (map.containsKey(3)) {
            m35195vf(map.get(3), randomAccessFile, c7928ju);
        } else if (z) {
            throw new SecurityException("No known digest exists for integrity check");
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m35193vf(Map<Integer, byte[]> map, FileDescriptor fileDescriptor, C7928ju c7928ju) throws SecurityException {
        C7929l c7929l = new C7929l(fileDescriptor, 0L, c7928ju.f33990a);
        long j = c7928ju.f33993t;
        C7929l c7929l2 = new C7929l(fileDescriptor, j, c7928ju.f33991dt - j);
        ByteBuffer byteBufferDuplicate = c7928ju.f33992i.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        AbstractC7934tn.m35170vf(byteBufferDuplicate, c7928ju.f33990a);
        C7937y c7937y = new C7937y(byteBufferDuplicate);
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        try {
            byte[][] bArrM35197vf = m35197vf(iArr, new InterfaceC7938z[]{c7929l, c7929l2, c7937y});
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = iArr[i2];
                if (!MessageDigest.isEqual(map.get(Integer.valueOf(i3)), bArrM35197vf[i2])) {
                    throw new SecurityException(m35176a(i3) + " digest of contents did not verify");
                }
            }
        } catch (DigestException e) {
            throw new SecurityException("Failed to compute digest(s) of contents", e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static byte[][] m35197vf(int[] iArr, InterfaceC7938z[] interfaceC7938zArr) throws DigestException {
        String str;
        InterfaceC7938z[] interfaceC7938zArr2 = interfaceC7938zArr;
        long j = 0;
        long jM35184vf = 0;
        for (InterfaceC7938z interfaceC7938z : interfaceC7938zArr2) {
            jM35184vf += m35184vf(interfaceC7938z.mo35134vf());
        }
        if (jM35184vf >= 2097151) {
            throw new DigestException("Too many chunks: ".concat(String.valueOf(jM35184vf)));
        }
        int i = (int) jM35184vf;
        byte[][] bArr = new byte[iArr.length][];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            byte[] bArr2 = new byte[(m35179i(iArr[i2]) * i) + 5];
            bArr2[0] = 90;
            m35191vf(i, bArr2, 1);
            bArr[i2] = bArr2;
        }
        byte[] bArr3 = new byte[5];
        bArr3[0] = -91;
        int length = iArr.length;
        MessageDigest[] messageDigestArr = new MessageDigest[length];
        int i3 = 0;
        while (true) {
            str = " digest not supported";
            if (i3 >= iArr.length) {
                break;
            }
            String strM35176a = m35176a(iArr[i3]);
            try {
                messageDigestArr[i3] = MessageDigest.getInstance(strM35176a);
                i3++;
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(strM35176a + " digest not supported", e);
            }
        }
        vf vfVar = new vf(messageDigestArr);
        int length2 = interfaceC7938zArr2.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length2) {
            InterfaceC7938z interfaceC7938z2 = interfaceC7938zArr2[i4];
            int i7 = length2;
            int i8 = i6;
            vf vfVar2 = vfVar;
            String str2 = str;
            long jMo35134vf = interfaceC7938z2.mo35134vf();
            long j2 = j;
            while (jMo35134vf > j) {
                int iMin = (int) Math.min(jMo35134vf, 1048576L);
                m35191vf(iMin, bArr3, 1);
                for (int i9 = 0; i9 < length; i9++) {
                    messageDigestArr[i9].update(bArr3);
                }
                vf vfVar3 = vfVar2;
                try {
                    interfaceC7938z2.mo35135vf(vfVar3, j2, iMin);
                    vfVar2 = vfVar3;
                    int i10 = 0;
                    while (i10 < iArr.length) {
                        int i11 = iArr[i10];
                        byte[] bArr4 = bArr3;
                        byte[] bArr5 = bArr[i10];
                        int iM35179i = m35179i(i11);
                        InterfaceC7938z interfaceC7938z3 = interfaceC7938z2;
                        MessageDigest messageDigest = messageDigestArr[i10];
                        int i12 = length;
                        int iDigest = messageDigest.digest(bArr5, (i8 * iM35179i) + 5, iM35179i);
                        if (iDigest != iM35179i) {
                            throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                        }
                        i10++;
                        bArr3 = bArr4;
                        interfaceC7938z2 = interfaceC7938z3;
                        length = i12;
                    }
                    long j3 = iMin;
                    j2 += j3;
                    jMo35134vf -= j3;
                    i8++;
                    bArr3 = bArr3;
                    j = 0;
                } catch (IOException e2) {
                    throw new DigestException("Failed to digest chunk #" + i8 + " of section #" + i5, e2);
                }
            }
            i5++;
            i4++;
            interfaceC7938zArr2 = interfaceC7938zArr;
            i6 = i8;
            vfVar = vfVar2;
            str = str2;
            length2 = i7;
            j = 0;
        }
        String str3 = str;
        byte[][] bArr6 = new byte[iArr.length][];
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            byte[] bArr7 = bArr[i13];
            String strM35176a2 = m35176a(i14);
            try {
                bArr6[i13] = MessageDigest.getInstance(strM35176a2).digest(bArr7);
            } catch (NoSuchAlgorithmException e3) {
                throw new RuntimeException(strM35176a2 + str3, e3);
            }
        }
        return bArr6;
    }

    /* JADX INFO: renamed from: vf */
    public static byte[] m35196vf(byte[] bArr, long j, C7928ju c7928ju) throws SecurityException {
        if (bArr.length != 40) {
            throw new SecurityException("Verity digest size is wrong: " + bArr.length);
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.position(32);
        if (byteBufferOrder.getLong() != j - (c7928ju.f33993t - c7928ju.f33990a)) {
            throw new SecurityException("APK content size did not verify");
        }
        return Arrays.copyOfRange(bArr, 0, 32);
    }

    /* JADX INFO: renamed from: vf */
    private static void m35195vf(byte[] bArr, RandomAccessFile randomAccessFile, C7928ju c7928ju) throws SecurityException {
        try {
            if (Arrays.equals(m35196vf(bArr, randomAccessFile.length(), c7928ju), AbstractC7931mj.m35142vf(randomAccessFile, c7928ju, new InterfaceC7924g() { // from class: com.byazt.fz.w.1
                @Override // com.byazt.p381fz.InterfaceC7924g
                /* JADX INFO: renamed from: vf */
                public ByteBuffer mo35132vf(int i) {
                    return ByteBuffer.allocate(i);
                }
            }).f34011a)) {
            } else {
                throw new SecurityException("APK verity digest of contents did not verify");
            }
        } catch (IOException | DigestException | NoSuchAlgorithmException e) {
            throw new SecurityException("Error during verification", e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Pair<ByteBuffer, Long> m35186vf(RandomAccessFile randomAccessFile) throws IOException, C7925h {
        Pair<ByteBuffer, Long> pairM35167vf = AbstractC7934tn.m35167vf(randomAccessFile);
        if (pairM35167vf != null) {
            return pairM35167vf;
        }
        throw new C7925h("Not an APK file: ZIP End of Central Directory record not found");
    }

    /* JADX INFO: renamed from: vf */
    public static long m35185vf(ByteBuffer byteBuffer, long j) throws C7925h {
        long jM35166vf = AbstractC7934tn.m35166vf(byteBuffer);
        if (jM35166vf <= j) {
            if (AbstractC7934tn.m35161a(byteBuffer) + jM35166vf == j) {
                return jM35166vf;
            }
            throw new C7925h("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        throw new C7925h("ZIP Central Directory offset out of range: " + jM35166vf + ". ZIP End of Central Directory offset: " + j);
    }

    /* JADX INFO: renamed from: vf */
    private static long m35184vf(long j) {
        return (j + 1048575) / 1048576;
    }

    /* JADX INFO: renamed from: vf */
    public static int m35183vf(int i, int i2) {
        return m35175a(m35182vf(i), m35182vf(i2));
    }

    /* JADX INFO: renamed from: a */
    private static int m35175a(int i, int i2) {
        if (i == 1) {
            if (i2 == 1) {
                return 0;
            }
            if (i2 == 2 || i2 == 3) {
                return -1;
            }
            throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(i2)));
        }
        if (i == 2) {
            if (i2 != 1) {
                if (i2 == 2) {
                    return 0;
                }
                if (i2 != 3) {
                    throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(i2)));
                }
            }
            return 1;
        }
        if (i != 3) {
            throw new IllegalArgumentException("Unknown digestAlgorithm1: ".concat(String.valueOf(i)));
        }
        if (i2 == 1) {
            return 1;
        }
        if (i2 == 2) {
            return -1;
        }
        if (i2 == 3) {
            return 0;
        }
        throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(i2)));
    }

    /* JADX INFO: renamed from: vf */
    public static int m35182vf(int i) {
        if (i == 513) {
            return 1;
        }
        if (i == 514) {
            return 2;
        }
        if (i == 769) {
            return 1;
        }
        if (i == 1057 || i == 1059 || i == 1061) {
            return 3;
        }
        switch (i) {
            case 257:
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
                return 1;
            case 258:
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME /* 260 */:
                return 2;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i));
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m35176a(int i) {
        if (i == 1) {
            return "SHA-256";
        }
        if (i == 2) {
            return "SHA-512";
        }
        if (i == 3) {
            return "SHA-256";
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: ".concat(String.valueOf(i)));
    }

    /* JADX INFO: renamed from: i */
    private static int m35179i(int i) {
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 64;
        }
        if (i == 3) {
            return 32;
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: ".concat(String.valueOf(i)));
    }

    /* JADX INFO: renamed from: t */
    public static String m35180t(int i) {
        if (i == 513 || i == 514) {
            return "EC";
        }
        if (i == 769) {
            return "DSA";
        }
        if (i == 1057) {
            return "RSA";
        }
        if (i == 1059) {
            return "EC";
        }
        if (i != 1061) {
            switch (i) {
                case 257:
                case 258:
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME /* 260 */:
                    return "RSA";
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i));
            }
        }
        return "DSA";
    }

    /* JADX INFO: renamed from: dt */
    public static Pair<String, ? extends AlgorithmParameterSpec> m35178dt(int i) {
        if (i != 513) {
            if (i == 514) {
                return Pair.create("SHA512withECDSA", null);
            }
            if (i != 769) {
                if (i != 1057) {
                    if (i != 1059) {
                        if (i != 1061) {
                            switch (i) {
                                case 257:
                                    return Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                                case 258:
                                    return Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
                                    break;
                                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME /* 260 */:
                                    return Pair.create("SHA512withRSA", null);
                                default:
                                    throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i));
                            }
                        }
                    }
                }
                return Pair.create("SHA256withRSA", null);
            }
            return Pair.create("SHA256withDSA", null);
        }
        return Pair.create("SHA256withECDSA", null);
    }

    /* JADX INFO: renamed from: vf */
    public static ByteBuffer m35190vf(ByteBuffer byteBuffer, int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("start: ".concat(String.valueOf(i)));
        }
        if (i2 < i) {
            throw new IllegalArgumentException("end < start: " + i2 + " < " + i);
        }
        int iCapacity = byteBuffer.capacity();
        if (i2 > byteBuffer.capacity()) {
            throw new IllegalArgumentException("end > capacity: " + i2 + " > " + iCapacity);
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        try {
            byteBuffer.position(0);
            byteBuffer.limit(i2);
            byteBuffer.position(i);
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            return byteBufferSlice;
        } finally {
            byteBuffer.position(0);
            byteBuffer.limit(iLimit);
            byteBuffer.position(iPosition);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static ByteBuffer m35189vf(ByteBuffer byteBuffer, int i) throws BufferUnderflowException {
        if (i < 0) {
            throw new IllegalArgumentException("size: ".concat(String.valueOf(i)));
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (i2 < iPosition || i2 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i2);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i2);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static ByteBuffer m35188vf(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
        }
        int i = byteBuffer.getInt();
        if (i < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        if (i > byteBuffer.remaining()) {
            throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + i + ", remaining: " + byteBuffer.remaining());
        }
        return m35189vf(byteBuffer, i);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m35177a(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i < 0) {
            throw new IOException("Negative length");
        }
        if (i > byteBuffer.remaining()) {
            throw new IOException("Underflow while reading length-prefixed value. Length: " + i + ", available: " + byteBuffer.remaining());
        }
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: vf */
    public static void m35191vf(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i & 255);
        bArr[i2 + 1] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 3] = (byte) ((i >>> 24) & 255);
    }

    /* JADX INFO: renamed from: vf */
    public static Pair<ByteBuffer, Long> m35187vf(RandomAccessFile randomAccessFile, long j) throws IOException, C7925h {
        if (j < 32) {
            throw new C7925h("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(j)));
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        randomAccessFile.seek(j - ((long) byteBufferAllocate.capacity()));
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
            return null;
        }
        long j2 = byteBufferAllocate.getLong(0);
        if (j2 < byteBufferAllocate.capacity() || j2 > 2147483639) {
            throw new C7925h("APK Signing Block size out of range: ".concat(String.valueOf(j2)));
        }
        int i = (int) (8 + j2);
        long j3 = j - ((long) i);
        if (j3 < 0) {
            throw new C7925h("APK Signing Block offset out of range: ".concat(String.valueOf(j3)));
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i);
        byteBufferAllocate2.order(byteOrder);
        randomAccessFile.seek(j3);
        randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
        long j4 = byteBufferAllocate2.getLong(0);
        if (j4 != j2) {
            throw new C7925h("APK Signing Block sizes in header and footer do not match: " + j4 + " vs " + j2);
        }
        return Pair.create(byteBufferAllocate2, Long.valueOf(j3));
    }

    /* JADX INFO: renamed from: vf */
    public static void m35192vf(String str, RandomAccessFile randomAccessFile, int... iArr) throws IOException, C7925h {
        HashSet hashSet;
        int i;
        long j;
        int i2;
        ByteBuffer byteBuffer;
        String str2 = str;
        f34021vf.put(str2, new SparseArray<>());
        Pair<ByteBuffer, Long> pairM35186vf = m35186vf(randomAccessFile);
        ByteBuffer byteBuffer2 = (ByteBuffer) pairM35186vf.first;
        long jLongValue = ((Long) pairM35186vf.second).longValue();
        if (AbstractC7934tn.m35171vf(randomAccessFile, jLongValue)) {
            throw new C7925h("ZIP64 APK not supported");
        }
        long jM35185vf = m35185vf(byteBuffer2, jLongValue);
        Pair<ByteBuffer, Long> pairM35187vf = m35187vf(randomAccessFile, jM35185vf);
        if (pairM35187vf == null) {
            return;
        }
        ByteBuffer byteBuffer3 = (ByteBuffer) pairM35187vf.first;
        long jLongValue2 = ((Long) pairM35187vf.second).longValue();
        m35181t(byteBuffer3);
        int i3 = 8;
        ByteBuffer byteBufferM35190vf = m35190vf(byteBuffer3, 8, byteBuffer3.capacity() - 24);
        HashSet hashSet2 = new HashSet();
        for (int i4 : iArr) {
            hashSet2.add(Integer.valueOf(i4));
        }
        while (byteBufferM35190vf.hasRemaining() && byteBufferM35190vf.remaining() >= i3) {
            long j2 = byteBufferM35190vf.getLong();
            if (j2 < 4 || j2 > 2147483647L) {
                return;
            }
            int i5 = (int) j2;
            int iPosition = byteBufferM35190vf.position() + i5;
            if (i5 > byteBufferM35190vf.remaining()) {
                return;
            }
            int i6 = byteBufferM35190vf.getInt();
            if (hashSet2.contains(Integer.valueOf(i6))) {
                hashSet = hashSet2;
                i = iPosition;
                j = jM35185vf;
                i2 = i3;
                f34021vf.get(str2).put(i6, new C7928ju(m35189vf(byteBufferM35190vf, i5 - 4), jLongValue2, jM35185vf, jLongValue, byteBuffer2));
                byteBuffer = byteBufferM35190vf;
            } else {
                hashSet = hashSet2;
                i = iPosition;
                j = jM35185vf;
                i2 = i3;
                byteBuffer = byteBufferM35190vf;
            }
            byteBuffer.position(i);
            hashSet2 = hashSet;
            byteBufferM35190vf = byteBuffer;
            jM35185vf = j;
            i3 = i2;
            str2 = str;
        }
    }

    /* JADX INFO: renamed from: t */
    private static void m35181t(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* JADX INFO: renamed from: com.byazt.fz.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 735, 480})
    public static class vf implements InterfaceC7923fo {

        /* JADX INFO: renamed from: vf */
        public final MessageDigest[] f34022vf;

        public vf(MessageDigest[] messageDigestArr) {
            this.f34022vf = messageDigestArr;
        }

        @Override // com.byazt.p381fz.InterfaceC7923fo
        /* JADX INFO: renamed from: vf */
        public void mo35131vf(ByteBuffer byteBuffer) {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            for (MessageDigest messageDigest : this.f34022vf) {
                byteBufferSlice.position(0);
                messageDigest.update(byteBufferSlice);
            }
        }
    }
}
