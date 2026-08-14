package com.byazt.p381fz;

import android.util.ArrayMap;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.fz.a */
/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(api = 21)
@InterfaceC10114vf(m49241vf = {0, 1, 735, 63})
public class C7920a {
    /* JADX INFO: renamed from: vf */
    private static boolean m35126vf(int i) {
        if (i == 513 || i == 514 || i == 769 || i == 1057 || i == 1059 || i == 1061) {
            return true;
        }
        switch (i) {
            case 257:
            case 258:
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME /* 260 */:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static X509Certificate[][] m35128vf(RandomAccessFile randomAccessFile, String str) throws SecurityException, IOException, C7925h {
        C7928ju c7928ju = C7936w.f34021vf.get(str).get(1896449818);
        if (c7928ju == null) {
            throw new C7925h("findVerifiedSigner, No APK Signature Scheme v2 signature in package");
        }
        return m35124vf(randomAccessFile, c7928ju, true).f33987vf;
    }

    /* JADX INFO: renamed from: vf */
    private static vf m35124vf(RandomAccessFile randomAccessFile, C7928ju c7928ju, boolean z) throws SecurityException, IOException {
        ArrayMap arrayMap = new ArrayMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferM35188vf = C7936w.m35188vf(c7928ju.f33994vf);
                int i = 0;
                while (byteBufferM35188vf.hasRemaining()) {
                    i++;
                    try {
                        arrayList.add(m35127vf(C7936w.m35188vf(byteBufferM35188vf), arrayMap, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    }
                }
                if (i <= 0) {
                    throw new SecurityException("No signers found");
                }
                if (arrayMap.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                if (z) {
                    C7936w.m35194vf(arrayMap, randomAccessFile, c7928ju);
                }
                return new vf((X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]), arrayMap.containsKey(3) ? C7936w.m35196vf((byte[]) arrayMap.get(3), randomAccessFile.length(), c7928ju) : null);
            } catch (IOException e2) {
                throw new SecurityException("Failed to read list of signers", e2);
            }
        } catch (CertificateException e3) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e3);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static X509Certificate[] m35127vf(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws IOException, SecurityException {
        ByteBuffer byteBufferM35188vf = C7936w.m35188vf(byteBuffer);
        ByteBuffer byteBufferM35188vf2 = C7936w.m35188vf(byteBuffer);
        byte[] bArrM35177a = C7936w.m35177a(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrM35177a2 = null;
        int i = 0;
        int i2 = -1;
        byte[] bArrM35177a3 = null;
        while (byteBufferM35188vf2.hasRemaining()) {
            i++;
            try {
                ByteBuffer byteBufferM35188vf3 = C7936w.m35188vf(byteBufferM35188vf2);
                if (byteBufferM35188vf3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i3 = byteBufferM35188vf3.getInt();
                arrayList.add(Integer.valueOf(i3));
                if (m35126vf(i3) && (i2 == -1 || C7936w.m35183vf(i3, i2) > 0)) {
                    bArrM35177a3 = C7936w.m35177a(byteBufferM35188vf3);
                    i2 = i3;
                }
            } catch (IOException e) {
                e = e;
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i)), e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i)), e);
            }
        }
        if (i2 == -1) {
            if (i == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        String strM35180t = C7936w.m35180t(i2);
        Pair<String, ? extends AlgorithmParameterSpec> pairM35178dt = C7936w.m35178dt(i2);
        String str = (String) pairM35178dt.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairM35178dt.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(strM35180t).generatePublic(new X509EncodedKeySpec(bArrM35177a));
            Signature signature = Signature.getInstance(str);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferM35188vf);
            if (!signature.verify(bArrM35177a3)) {
                throw new SecurityException(str + " signature did not verify");
            }
            byteBufferM35188vf.clear();
            ByteBuffer byteBufferM35188vf4 = C7936w.m35188vf(byteBufferM35188vf);
            ArrayList arrayList2 = new ArrayList();
            int i4 = 0;
            while (byteBufferM35188vf4.hasRemaining()) {
                i4++;
                try {
                    ByteBuffer byteBufferM35188vf5 = C7936w.m35188vf(byteBufferM35188vf4);
                    if (byteBufferM35188vf5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i5 = byteBufferM35188vf5.getInt();
                    arrayList2.add(Integer.valueOf(i5));
                    if (i5 == i2) {
                        bArrM35177a2 = C7936w.m35177a(byteBufferM35188vf5);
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
            int iM35182vf = C7936w.m35182vf(i2);
            byte[] bArrPut = map.put(Integer.valueOf(iM35182vf), bArrM35177a2);
            if (bArrPut != null && !MessageDigest.isEqual(bArrPut, bArrM35177a2)) {
                throw new SecurityException(C7936w.m35176a(iM35182vf) + " contents digest does not match the digest specified by a preceding signer");
            }
            ByteBuffer byteBufferM35188vf6 = C7936w.m35188vf(byteBufferM35188vf);
            ArrayList arrayList3 = new ArrayList();
            int i6 = 0;
            while (byteBufferM35188vf6.hasRemaining()) {
                i6++;
                byte[] bArrM35177a4 = C7936w.m35177a(byteBufferM35188vf6);
                try {
                    arrayList3.add(new C7932qa((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrM35177a4)), bArrM35177a4));
                } catch (CertificateException e5) {
                    throw new SecurityException("Failed to decode certificate #".concat(String.valueOf(i6)), e5);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (!Arrays.equals(bArrM35177a, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                throw new SecurityException("Public key mismatch between certificate and signature record");
            }
            m35125vf(C7936w.m35188vf(byteBufferM35188vf));
            return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
        } catch (InvalidAlgorithmParameterException e6) {
            e = e6;
            throw new SecurityException("Failed to verify " + str + " signature", e);
        } catch (InvalidKeyException e7) {
            e = e7;
            throw new SecurityException("Failed to verify " + str + " signature", e);
        } catch (NoSuchAlgorithmException e8) {
            e = e8;
            throw new SecurityException("Failed to verify " + str + " signature", e);
        } catch (SignatureException e9) {
            e = e9;
            throw new SecurityException("Failed to verify " + str + " signature", e);
        } catch (InvalidKeySpecException e10) {
            e = e10;
            throw new SecurityException("Failed to verify " + str + " signature", e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m35125vf(ByteBuffer byteBuffer) throws IOException, SecurityException {
        while (byteBuffer.hasRemaining()) {
            ByteBuffer byteBufferM35188vf = C7936w.m35188vf(byteBuffer);
            if (byteBufferM35188vf.remaining() < 4) {
                throw new IOException("Remaining buffer too short to contain additional attribute ID. Remaining: " + byteBufferM35188vf.remaining());
            }
            if (byteBufferM35188vf.getInt() == -1091571699) {
                if (byteBufferM35188vf.remaining() < 4) {
                    throw new IOException("V2 Signature Scheme Stripping Protection Attribute  value too small. Expected 4 bytes, but found " + byteBufferM35188vf.remaining());
                }
                if (byteBufferM35188vf.getInt() == 3) {
                    throw new SecurityException("V2 signature indicates APK is signed using APK Signature Scheme v3, but none was found. Signature stripped?");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.fz.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 735, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final byte[] f33986a;

        /* JADX INFO: renamed from: vf */
        public final X509Certificate[][] f33987vf;

        public vf(X509Certificate[][] x509CertificateArr, byte[] bArr) {
            this.f33987vf = x509CertificateArr;
            this.f33986a = bArr;
        }
    }
}
