package com.p1574uc.webview.internal.setup.verify;

import android.util.Pair;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.verify.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23814a {
    /* JADX INFO: renamed from: a */
    public static boolean m82247a(String str) throws Throwable {
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, C13009t.f54750k);
            try {
                long length = randomAccessFile2.length();
                if (length > 2147483647L) {
                    randomAccessFile2.close();
                    return false;
                }
                try {
                    MappedByteBuffer map = randomAccessFile2.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, length);
                    map.order(ByteOrder.LITTLE_ENDIAN);
                    int iM82242a = (int) m82242a(map, m82252b(map));
                    m82260e(m82243a(map, m82257c(map, iM82242a), iM82242a));
                    randomAccessFile2.close();
                    return true;
                } catch (IOException e) {
                    if (!(e.getCause() instanceof OutOfMemoryError)) {
                        throw new IOException("Failed to memory-map APK", e);
                    }
                    randomAccessFile2.close();
                    return false;
                }
            } catch (a unused) {
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (a unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static X509Certificate[][] m82255b(String str) throws Throwable {
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, C13009t.f54750k);
            try {
                X509Certificate[][] x509CertificateArrM82249a = m82249a(randomAccessFile2);
                randomAccessFile2.close();
                return x509CertificateArrM82249a;
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static X509Certificate[][] m82249a(RandomAccessFile randomAccessFile) throws a, IOException, SecurityException {
        long length = randomAccessFile.length();
        if (length > 2147483647L) {
            throw new IOException("File too large: " + randomAccessFile.length() + " bytes");
        }
        try {
            MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, length);
            map.load();
            return m82250a(map);
        } catch (IOException e) {
            if (e.getCause() instanceof OutOfMemoryError) {
                throw new a("Failed to memory-map APK", e);
            }
            throw new IOException("Failed to memory-map APK", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static X509Certificate[][] m82250a(ByteBuffer byteBuffer) throws a, SecurityException {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        int iM82252b = m82252b(byteBufferSlice);
        int iM82242a = (int) m82242a(byteBufferSlice, iM82252b);
        int iM82257c = m82257c(byteBufferSlice, iM82242a);
        return m82251a(byteBufferSlice, m82260e(m82243a(byteBufferSlice, iM82257c, iM82242a)), iM82257c, iM82242a, iM82252b);
    }

    /* JADX INFO: renamed from: a */
    private static X509Certificate[][] m82251a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, int i2, int i3) throws SecurityException {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferM82258c = m82258c(byteBuffer2);
                int i4 = 0;
                while (byteBufferM82258c.hasRemaining()) {
                    i4++;
                    try {
                        arrayList.add(m82248a(m82258c(byteBufferM82258c), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        throw new SecurityException("Failed to parse/verify signer #" + i4 + " block", e);
                    }
                }
                if (i4 <= 0) {
                    throw new SecurityException("No signers found");
                }
                if (map.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                m82246a(map, byteBuffer, i, i2, i3);
                return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
            } catch (IOException e2) {
                throw new SecurityException("Failed to read list of signers", e2);
            }
        } catch (CertificateException e3) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    private static X509Certificate[] m82248a(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws IOException, SecurityException {
        String str;
        byte[] bArrM82259d;
        Pair pairCreate;
        ByteBuffer byteBufferM82258c = m82258c(byteBuffer);
        ByteBuffer byteBufferM82258c2 = m82258c(byteBuffer);
        byte[] bArrM82259d2 = m82259d(byteBuffer);
        ArrayList arrayList = new ArrayList();
        int i = -1;
        int i2 = 0;
        byte[] bArrM82259d3 = null;
        while (byteBufferM82258c2.hasRemaining()) {
            i2++;
            try {
                ByteBuffer byteBufferM82258c3 = m82258c(byteBufferM82258c2);
                if (byteBufferM82258c3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i3 = byteBufferM82258c3.getInt();
                arrayList.add(Integer.valueOf(i3));
                if (i3 != 513 && i3 != 514 && i3 != 769 && i3 != 770) {
                    switch (i3) {
                        case 257:
                        case 258:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME /* 260 */:
                            break;
                        default:
                            continue;
                    }
                }
                if (i != -1) {
                    int iM82241a = m82241a(i3);
                    int iM82241a2 = m82241a(i);
                    if (iM82241a != 1) {
                        if (iM82241a != 2) {
                            throw new IllegalArgumentException("Unknown digestAlgorithm1: ".concat(String.valueOf(iM82241a)));
                        }
                        if (iM82241a2 != 1) {
                            if (iM82241a2 != 2) {
                                throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(iM82241a2)));
                            }
                        }
                    } else if (iM82241a2 != 1 && iM82241a2 != 2) {
                        throw new IllegalArgumentException("Unknown digestAlgorithm2: ".concat(String.valueOf(iM82241a2)));
                    }
                }
                bArrM82259d3 = m82259d(byteBufferM82258c3);
                i = i3;
            } catch (IOException e) {
                e = e;
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i2)), e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i2)), e);
            }
        }
        if (i == -1) {
            if (i2 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i == 513 || i == 514) {
            str = "EC";
        } else if (i != 769 && i != 770) {
            switch (i) {
                case 257:
                case 258:
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME /* 260 */:
                    str = "RSA";
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i));
            }
        } else {
            str = "DSA";
        }
        if (i == 513) {
            bArrM82259d = null;
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i == 514) {
            bArrM82259d = null;
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i == 769) {
            bArrM82259d = null;
            pairCreate = Pair.create("SHA256withDSA", null);
        } else if (i != 770) {
            switch (i) {
                case 257:
                    pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    bArrM82259d = null;
                    break;
                case 258:
                    pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    bArrM82259d = null;
                    break;
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
                    bArrM82259d = null;
                    pairCreate = Pair.create("SHA256withRSA", null);
                    break;
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME /* 260 */:
                    bArrM82259d = null;
                    pairCreate = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x" + Long.toHexString(i));
            }
        } else {
            bArrM82259d = null;
            pairCreate = Pair.create("SHA512withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrM82259d2));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferM82258c);
            if (!signature.verify(bArrM82259d3)) {
                throw new SecurityException(str2 + " signature did not verify");
            }
            byteBufferM82258c.clear();
            ByteBuffer byteBufferM82258c4 = m82258c(byteBufferM82258c);
            ArrayList arrayList2 = new ArrayList();
            int i4 = 0;
            while (byteBufferM82258c4.hasRemaining()) {
                i4++;
                try {
                    ByteBuffer byteBufferM82258c5 = m82258c(byteBufferM82258c4);
                    if (byteBufferM82258c5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i5 = byteBufferM82258c5.getInt();
                    arrayList2.add(Integer.valueOf(i5));
                    if (i5 == i) {
                        bArrM82259d = m82259d(byteBufferM82258c5);
                    }
                } catch (IOException e3) {
                    e = e3;
                    throw new IOException("Failed to parse digest record #".concat(String.valueOf(i4)), e);
                } catch (BufferUnderflowException e4) {
                    e = e4;
                    throw new IOException("Failed to parse digest record #".concat(String.valueOf(i4)), e);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iM82241a3 = m82241a(i);
            byte[] bArrPut = map.put(Integer.valueOf(iM82241a3), bArrM82259d);
            if (bArrPut != null && !MessageDigest.isEqual(bArrPut, bArrM82259d)) {
                throw new SecurityException(m82253b(iM82241a3) + " contents digest does not match the digest specified by a preceding signer");
            }
            ByteBuffer byteBufferM82258c6 = m82258c(byteBufferM82258c);
            ArrayList arrayList3 = new ArrayList();
            int i6 = 0;
            while (byteBufferM82258c6.hasRemaining()) {
                i6++;
                byte[] bArrM82259d4 = m82259d(byteBufferM82258c6);
                try {
                    arrayList3.add(new b((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrM82259d4)), bArrM82259d4));
                } catch (CertificateException e5) {
                    throw new SecurityException("Failed to decode certificate #".concat(String.valueOf(i6)), e5);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (!Arrays.equals(bArrM82259d2, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                throw new SecurityException("Public key mismatch between certificate and signature record");
            }
            return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
        } catch (InvalidAlgorithmParameterException e6) {
            e = e6;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (InvalidKeyException e7) {
            e = e7;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (NoSuchAlgorithmException e8) {
            e = e8;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (SignatureException e9) {
            e = e9;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (InvalidKeySpecException e10) {
            e = e10;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m82246a(Map<Integer, byte[]> map, ByteBuffer byteBuffer, int i, int i2, int i3) throws SecurityException {
        if (map.isEmpty()) {
            throw new SecurityException("No digests provided");
        }
        int i4 = 0;
        ByteBuffer byteBufferM82243a = m82243a(byteBuffer, 0, i);
        ByteBuffer byteBufferM82243a2 = m82243a(byteBuffer, i2, i3);
        byte[] bArr = new byte[byteBuffer.capacity() - i3];
        byteBuffer.position(i3);
        byteBuffer.get(bArr);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(byteBuffer.order());
        long j = i;
        AbstractC23818e.m82295d(byteBufferWrap);
        int iPosition = byteBufferWrap.position() + 16;
        if (j < 0 || j > 4294967295L) {
            throw new IllegalArgumentException("uint32 value of out range: ".concat(String.valueOf(j)));
        }
        byteBufferWrap.putInt(byteBufferWrap.position() + iPosition, (int) j);
        int[] iArr = new int[map.size()];
        Iterator<Integer> it = map.keySet().iterator();
        while (it.hasNext()) {
            iArr[i4] = it.next().intValue();
            i4++;
        }
        try {
            Map<Integer, byte[]> mapM82244a = m82244a(iArr, new ByteBuffer[]{byteBufferM82243a, byteBufferM82243a2, byteBufferWrap});
            for (Map.Entry<Integer, byte[]> entry : map.entrySet()) {
                Integer key = entry.getKey();
                int iIntValue = key.intValue();
                if (!MessageDigest.isEqual(entry.getValue(), mapM82244a.get(key))) {
                    throw new SecurityException(m82253b(iIntValue) + " digest of contents did not verify");
                }
            }
        } catch (DigestException e) {
            throw new SecurityException("Failed to compute digest(s) of contents", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private static Map<Integer, byte[]> m82244a(int[] iArr, ByteBuffer[] byteBufferArr) throws DigestException {
        int i;
        int i2 = 0;
        int i3 = 0;
        int iRemaining = 0;
        while (true) {
            i = 1048576;
            if (i3 >= 3) {
                break;
            }
            iRemaining += (byteBufferArr[i3].remaining() + 1048575) / 1048576;
            i3++;
        }
        HashMap map = new HashMap(iRemaining);
        for (int i4 : iArr) {
            byte[] bArr = new byte[(m82256c(i4) * iRemaining) + 5];
            bArr[0] = 90;
            m82245a(iRemaining, bArr);
            map.put(Integer.valueOf(i4), bArr);
        }
        byte[] bArr2 = new byte[5];
        bArr2[0] = -91;
        int i5 = 0;
        int i6 = 0;
        while (i5 < 3) {
            ByteBuffer byteBuffer = byteBufferArr[i5];
            while (byteBuffer.hasRemaining()) {
                ByteBuffer byteBufferM82254b = m82254b(byteBuffer, Math.min(byteBuffer.remaining(), i));
                int length = iArr.length;
                for (int i7 = i2; i7 < length; i7++) {
                    int i8 = iArr[i7];
                    String strM82253b = m82253b(i8);
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance(strM82253b);
                        byteBufferM82254b.clear();
                        m82245a(byteBufferM82254b.remaining(), bArr2);
                        messageDigest.update(bArr2);
                        messageDigest.update(byteBufferM82254b);
                        byte[] bArr3 = (byte[]) map.get(Integer.valueOf(i8));
                        int iM82256c = m82256c(i8);
                        int iDigest = messageDigest.digest(bArr3, (i6 * iM82256c) + 5, iM82256c);
                        if (iDigest != iM82256c) {
                            throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                        }
                    } catch (NoSuchAlgorithmException e) {
                        throw new RuntimeException(strM82253b + " digest not supported", e);
                    }
                }
                i6++;
                i2 = 0;
                i = 1048576;
            }
            i5++;
            i2 = 0;
            i = 1048576;
        }
        HashMap map2 = new HashMap(iArr.length);
        for (Map.Entry entry : map.entrySet()) {
            Integer num = (Integer) entry.getKey();
            int iIntValue = num.intValue();
            byte[] bArr4 = (byte[]) entry.getValue();
            String strM82253b2 = m82253b(iIntValue);
            try {
                map2.put(num, MessageDigest.getInstance(strM82253b2).digest(bArr4));
            } catch (NoSuchAlgorithmException e2) {
                throw new RuntimeException(strM82253b2 + " digest not supported", e2);
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: b */
    private static int m82252b(ByteBuffer byteBuffer) throws a {
        int iM82288a = AbstractC23818e.m82288a(byteBuffer);
        if (iM82288a != -1) {
            return iM82288a;
        }
        throw new a("Not an APK file: ZIP End of Central Directory record not found");
    }

    /* JADX INFO: renamed from: a */
    private static long m82242a(ByteBuffer byteBuffer, int i) throws a {
        if (AbstractC23818e.m82290a(byteBuffer, i)) {
            throw new a("ZIP64 APK not supported");
        }
        ByteBuffer byteBufferM82243a = m82243a(byteBuffer, i, byteBuffer.capacity());
        long jM82292b = AbstractC23818e.m82292b(byteBufferM82243a);
        long j = i;
        if (jM82292b < j) {
            if (AbstractC23818e.m82293c(byteBufferM82243a) + jM82292b == j) {
                return jM82292b;
            }
            throw new a("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        throw new a("ZIP Central Directory offset out of range: " + jM82292b + ". ZIP End of Central Directory offset: " + i);
    }

    /* JADX INFO: renamed from: a */
    private static int m82241a(int i) {
        if (i == 513) {
            return 1;
        }
        if (i == 514) {
            return 2;
        }
        if (i == 769) {
            return 1;
        }
        if (i == 770) {
            return 2;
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

    /* JADX INFO: renamed from: b */
    private static String m82253b(int i) {
        if (i == 1) {
            return "SHA-256";
        }
        if (i == 2) {
            return "SHA-512";
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: ".concat(String.valueOf(i)));
    }

    /* JADX INFO: renamed from: c */
    private static int m82256c(int i) {
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 64;
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: ".concat(String.valueOf(i)));
    }

    /* JADX INFO: renamed from: a */
    private static ByteBuffer m82243a(ByteBuffer byteBuffer, int i, int i2) {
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

    /* JADX INFO: renamed from: b */
    private static ByteBuffer m82254b(ByteBuffer byteBuffer, int i) throws BufferUnderflowException {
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

    /* JADX INFO: renamed from: c */
    private static ByteBuffer m82258c(ByteBuffer byteBuffer) throws IOException {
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
        return m82254b(byteBuffer, i);
    }

    /* JADX INFO: renamed from: d */
    private static byte[] m82259d(ByteBuffer byteBuffer) throws IOException {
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

    /* JADX INFO: renamed from: a */
    private static void m82245a(int i, byte[] bArr) {
        bArr[1] = (byte) (i & 255);
        bArr[2] = (byte) ((i >>> 8) & 255);
        bArr[3] = (byte) ((i >>> 16) & 255);
        bArr[4] = (byte) ((i >>> 24) & 255);
    }

    /* JADX INFO: renamed from: c */
    private static int m82257c(ByteBuffer byteBuffer, int i) throws a {
        m82261f(byteBuffer);
        if (i < 32) {
            throw new a("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(i)));
        }
        if (byteBuffer.getLong(i - 16) != 2334950737559900225L || byteBuffer.getLong(i - 8) != 3617552046287187010L) {
            throw new a("No APK Signing Block before ZIP Central Directory");
        }
        long j = byteBuffer.getLong(i - 24);
        if (j < 24 || j > 2147483639) {
            throw new a("APK Signing Block size out of range: ".concat(String.valueOf(j)));
        }
        int i2 = (int) j;
        int i3 = i - (i2 + 8);
        if (i3 < 0) {
            throw new a("APK Signing Block offset out of range: ".concat(String.valueOf(i3)));
        }
        long j2 = byteBuffer.getLong(i3);
        if (j2 == i2) {
            return i3;
        }
        throw new a("APK Signing Block sizes in header and footer do not match: " + j2 + " vs " + i2);
    }

    /* JADX INFO: renamed from: e */
    private static ByteBuffer m82260e(ByteBuffer byteBuffer) throws a {
        m82261f(byteBuffer);
        ByteBuffer byteBufferM82243a = m82243a(byteBuffer, 8, byteBuffer.capacity() - 24);
        int i = 0;
        while (byteBufferM82243a.hasRemaining()) {
            i++;
            if (byteBufferM82243a.remaining() < 8) {
                throw new a("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(i)));
            }
            long j = byteBufferM82243a.getLong();
            if (j < 4 || j > 2147483647L) {
                throw new a("APK Signing Block entry #" + i + " size out of range: " + j);
            }
            int i2 = (int) j;
            int iPosition = byteBufferM82243a.position() + i2;
            if (i2 > byteBufferM82243a.remaining()) {
                throw new a("APK Signing Block entry #" + i + " size out of range: " + i2 + ", available: " + byteBufferM82243a.remaining());
            }
            if (byteBufferM82243a.getInt() == 1896449818) {
                return m82254b(byteBufferM82243a, i2 - 4);
            }
            byteBufferM82243a.position(iPosition);
        }
        throw new a("No APK Signature Scheme v2 block in APK Signing Block");
    }

    /* JADX INFO: renamed from: f */
    private static void m82261f(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.verify.a$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }

        public a(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.verify.a$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b extends c {

        /* JADX INFO: renamed from: a */
        private byte[] f74805a;

        public b(X509Certificate x509Certificate, byte[] bArr) {
            super(x509Certificate);
            this.f74805a = bArr;
        }

        @Override // com.p1574uc.webview.internal.setup.verify.C23814a.c, java.security.cert.Certificate
        public final byte[] getEncoded() throws CertificateEncodingException {
            return this.f74805a;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.verify.a$c */
    /* JADX INFO: compiled from: U4Source */
    public static class c extends X509Certificate {

        /* JADX INFO: renamed from: a */
        private final X509Certificate f74806a;

        public c(X509Certificate x509Certificate) {
            this.f74806a = x509Certificate;
        }

        @Override // java.security.cert.X509Extension
        public Set<String> getCriticalExtensionOIDs() {
            return this.f74806a.getCriticalExtensionOIDs();
        }

        @Override // java.security.cert.X509Extension
        public byte[] getExtensionValue(String str) {
            return this.f74806a.getExtensionValue(str);
        }

        @Override // java.security.cert.X509Extension
        public Set<String> getNonCriticalExtensionOIDs() {
            return this.f74806a.getNonCriticalExtensionOIDs();
        }

        @Override // java.security.cert.X509Extension
        public boolean hasUnsupportedCriticalExtension() {
            return this.f74806a.hasUnsupportedCriticalExtension();
        }

        @Override // java.security.cert.X509Certificate
        public void checkValidity() throws CertificateNotYetValidException, CertificateExpiredException {
            this.f74806a.checkValidity();
        }

        @Override // java.security.cert.X509Certificate
        public void checkValidity(Date date) throws CertificateNotYetValidException, CertificateExpiredException {
            this.f74806a.checkValidity(date);
        }

        @Override // java.security.cert.X509Certificate
        public int getVersion() {
            return this.f74806a.getVersion();
        }

        @Override // java.security.cert.X509Certificate
        public BigInteger getSerialNumber() {
            return this.f74806a.getSerialNumber();
        }

        @Override // java.security.cert.X509Certificate
        public Principal getIssuerDN() {
            return this.f74806a.getIssuerDN();
        }

        @Override // java.security.cert.X509Certificate
        public Principal getSubjectDN() {
            return this.f74806a.getSubjectDN();
        }

        @Override // java.security.cert.X509Certificate
        public Date getNotBefore() {
            return this.f74806a.getNotBefore();
        }

        @Override // java.security.cert.X509Certificate
        public Date getNotAfter() {
            return this.f74806a.getNotAfter();
        }

        @Override // java.security.cert.X509Certificate
        public byte[] getTBSCertificate() throws CertificateEncodingException {
            return this.f74806a.getTBSCertificate();
        }

        @Override // java.security.cert.X509Certificate
        public byte[] getSignature() {
            return this.f74806a.getSignature();
        }

        @Override // java.security.cert.X509Certificate
        public String getSigAlgName() {
            return this.f74806a.getSigAlgName();
        }

        @Override // java.security.cert.X509Certificate
        public String getSigAlgOID() {
            return this.f74806a.getSigAlgOID();
        }

        @Override // java.security.cert.X509Certificate
        public byte[] getSigAlgParams() {
            return this.f74806a.getSigAlgParams();
        }

        @Override // java.security.cert.X509Certificate
        public boolean[] getIssuerUniqueID() {
            return this.f74806a.getIssuerUniqueID();
        }

        @Override // java.security.cert.X509Certificate
        public boolean[] getSubjectUniqueID() {
            return this.f74806a.getSubjectUniqueID();
        }

        @Override // java.security.cert.X509Certificate
        public boolean[] getKeyUsage() {
            return this.f74806a.getKeyUsage();
        }

        @Override // java.security.cert.X509Certificate
        public int getBasicConstraints() {
            return this.f74806a.getBasicConstraints();
        }

        @Override // java.security.cert.Certificate
        public byte[] getEncoded() throws CertificateEncodingException {
            return this.f74806a.getEncoded();
        }

        @Override // java.security.cert.Certificate
        public void verify(PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
            this.f74806a.verify(publicKey);
        }

        @Override // java.security.cert.Certificate
        public void verify(PublicKey publicKey, String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
            this.f74806a.verify(publicKey, str);
        }

        @Override // java.security.cert.Certificate
        public String toString() {
            return this.f74806a.toString();
        }

        @Override // java.security.cert.Certificate
        public PublicKey getPublicKey() {
            return this.f74806a.getPublicKey();
        }
    }
}
