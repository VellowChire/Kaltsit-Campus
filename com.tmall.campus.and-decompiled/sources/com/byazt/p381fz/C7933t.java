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
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.fz.t */
/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(api = 21)
@InterfaceC10114vf(m49241vf = {0, 1, 735, 15})
public class C7933t {

    /* JADX INFO: renamed from: com.byazt.fz.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 735, 77})
    public static class vf extends Exception {
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m35160vf(int i) {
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
    public static t m35157vf(RandomAccessFile randomAccessFile, String str) throws IOException, C7925h {
        C7928ju c7928ju = C7936w.f34021vf.get(str).get(-262969152);
        if (c7928ju == null) {
            throw new C7925h("findVerifiedSigner, No APK Signature Scheme v3 signature in package");
        }
        return m35156vf(randomAccessFile, c7928ju, true);
    }

    /* JADX INFO: renamed from: vf */
    private static t m35156vf(RandomAccessFile randomAccessFile, C7928ju c7928ju, boolean z) throws SecurityException, IOException {
        ArrayMap arrayMap = new ArrayMap();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferM35188vf = C7936w.m35188vf(c7928ju.f33994vf);
                int i = 0;
                t tVarM35159vf = null;
                while (byteBufferM35188vf.hasRemaining()) {
                    try {
                        tVarM35159vf = m35159vf(C7936w.m35188vf(byteBufferM35188vf), arrayMap, certificateFactory);
                        i++;
                    } catch (vf unused) {
                    } catch (IOException e) {
                        e = e;
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    } catch (SecurityException e2) {
                        e = e2;
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    } catch (BufferUnderflowException e3) {
                        e = e3;
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    }
                }
                if (i <= 0 || tVarM35159vf == null) {
                    throw new SecurityException("No signers found");
                }
                if (i != 1) {
                    throw new SecurityException("APK Signature Scheme V3 only supports one signer: multiple signers found.");
                }
                if (arrayMap.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                if (z) {
                    C7936w.m35194vf(arrayMap, randomAccessFile, c7928ju);
                }
                if (arrayMap.containsKey(3)) {
                    tVarM35159vf.f34018t = C7936w.m35196vf((byte[]) arrayMap.get(3), randomAccessFile.length(), c7928ju);
                }
                return tVarM35159vf;
            } catch (IOException e4) {
                throw new SecurityException("Failed to read list of signers", e4);
            }
        } catch (CertificateException e5) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e5);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static t m35159vf(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws IOException, SecurityException, vf {
        ByteBuffer byteBufferM35188vf = C7936w.m35188vf(byteBuffer);
        int i = byteBuffer.getInt();
        int i2 = byteBuffer.getInt();
        ByteBuffer byteBufferM35188vf2 = C7936w.m35188vf(byteBuffer);
        byte[] bArrM35177a = C7936w.m35177a(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrM35177a2 = null;
        int i3 = 0;
        int i4 = -1;
        byte[] bArrM35177a3 = null;
        while (byteBufferM35188vf2.hasRemaining()) {
            i3++;
            try {
                ByteBuffer byteBufferM35188vf3 = C7936w.m35188vf(byteBufferM35188vf2);
                if (byteBufferM35188vf3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i5 = byteBufferM35188vf3.getInt();
                arrayList.add(Integer.valueOf(i5));
                if (m35160vf(i5) && (i4 == -1 || C7936w.m35183vf(i5, i4) > 0)) {
                    bArrM35177a3 = C7936w.m35177a(byteBufferM35188vf3);
                    i4 = i5;
                }
            } catch (IOException e) {
                e = e;
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i3)), e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i3)), e);
            }
        }
        if (i4 == -1) {
            if (i3 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        String strM35180t = C7936w.m35180t(i4);
        Pair<String, ? extends AlgorithmParameterSpec> pairM35178dt = C7936w.m35178dt(i4);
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
            int i6 = 0;
            while (byteBufferM35188vf4.hasRemaining()) {
                i6++;
                try {
                    ByteBuffer byteBufferM35188vf5 = C7936w.m35188vf(byteBufferM35188vf4);
                    if (byteBufferM35188vf5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i7 = byteBufferM35188vf5.getInt();
                    arrayList2.add(Integer.valueOf(i7));
                    if (i7 == i4) {
                        bArrM35177a2 = C7936w.m35177a(byteBufferM35188vf5);
                    }
                } catch (IOException e3) {
                    e = e3;
                    throw new IOException("Failed to parse digest record #".concat(String.valueOf(i6)), e);
                } catch (BufferUnderflowException e4) {
                    e = e4;
                    throw new IOException("Failed to parse digest record #".concat(String.valueOf(i6)), e);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iM35182vf = C7936w.m35182vf(i4);
            byte[] bArrPut = map.put(Integer.valueOf(iM35182vf), bArrM35177a2);
            if (bArrPut != null && !MessageDigest.isEqual(bArrPut, bArrM35177a2)) {
                throw new SecurityException(C7936w.m35176a(iM35182vf) + " contents digest does not match the digest specified by a preceding signer");
            }
            ByteBuffer byteBufferM35188vf6 = C7936w.m35188vf(byteBufferM35188vf);
            ArrayList arrayList3 = new ArrayList();
            int i8 = 0;
            while (byteBufferM35188vf6.hasRemaining()) {
                i8++;
                byte[] bArrM35177a4 = C7936w.m35177a(byteBufferM35188vf6);
                try {
                    arrayList3.add(new C7932qa((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrM35177a4)), bArrM35177a4));
                } catch (CertificateException e5) {
                    throw new SecurityException("Failed to decode certificate #".concat(String.valueOf(i8)), e5);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (!Arrays.equals(bArrM35177a, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                throw new SecurityException("Public key mismatch between certificate and signature record");
            }
            if (byteBufferM35188vf.getInt() != i) {
                throw new SecurityException("minSdkVersion mismatch between signed and unsigned in v3 signer block.");
            }
            if (byteBufferM35188vf.getInt() != i2) {
                throw new SecurityException("maxSdkVersion mismatch between signed and unsigned in v3 signer block.");
            }
            return m35158vf(C7936w.m35188vf(byteBufferM35188vf), arrayList3, certificateFactory);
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
    private static t m35158vf(ByteBuffer byteBuffer, List<X509Certificate> list, CertificateFactory certificateFactory) throws IOException {
        X509Certificate[] x509CertificateArr = (X509Certificate[]) list.toArray(new X509Certificate[list.size()]);
        a aVarM35155vf = null;
        while (byteBuffer.hasRemaining()) {
            ByteBuffer byteBufferM35188vf = C7936w.m35188vf(byteBuffer);
            if (byteBufferM35188vf.remaining() < 4) {
                throw new IOException("Remaining buffer too short to contain additional attribute ID. Remaining: " + byteBufferM35188vf.remaining());
            }
            if (byteBufferM35188vf.getInt() == 1000370060) {
                if (aVarM35155vf != null) {
                    throw new SecurityException("Encountered multiple Proof-of-rotation records when verifying APK Signature Scheme v3 signature");
                }
                aVarM35155vf = m35155vf(byteBufferM35188vf, certificateFactory);
                try {
                    if (aVarM35155vf.f34016vf.size() > 0) {
                        if (!Arrays.equals(aVarM35155vf.f34016vf.get(r1.size() - 1).getEncoded(), x509CertificateArr[0].getEncoded())) {
                            throw new SecurityException("Terminal certificate in Proof-of-rotation record does not match APK signing certificate");
                        }
                    } else {
                        continue;
                    }
                } catch (CertificateEncodingException e) {
                    throw new SecurityException("Failed to encode certificate when comparing Proof-of-rotation record and signing certificate", e);
                }
            }
        }
        return new t(x509CertificateArr, aVarM35155vf);
    }

    /* JADX INFO: renamed from: vf */
    private static a m35155vf(ByteBuffer byteBuffer, CertificateFactory certificateFactory) throws IOException, SecurityException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        try {
            byteBuffer.getInt();
            HashSet hashSet = new HashSet();
            int i2 = -1;
            C7932qa c7932qa = null;
            while (byteBuffer.hasRemaining()) {
                i++;
                ByteBuffer byteBufferM35188vf = C7936w.m35188vf(byteBuffer);
                ByteBuffer byteBufferM35188vf2 = C7936w.m35188vf(byteBufferM35188vf);
                int i3 = byteBufferM35188vf.getInt();
                int i4 = byteBufferM35188vf.getInt();
                byte[] bArrM35177a = C7936w.m35177a(byteBufferM35188vf);
                if (c7932qa != null) {
                    Pair<String, ? extends AlgorithmParameterSpec> pairM35178dt = C7936w.m35178dt(i2);
                    PublicKey publicKey = c7932qa.getPublicKey();
                    Signature signature = Signature.getInstance((String) pairM35178dt.first);
                    signature.initVerify(publicKey);
                    Object obj = pairM35178dt.second;
                    if (obj != null) {
                        signature.setParameter((AlgorithmParameterSpec) obj);
                    }
                    signature.update(byteBufferM35188vf2);
                    if (!signature.verify(bArrM35177a)) {
                        throw new SecurityException("Unable to verify signature of certificate #" + i + " using " + ((String) pairM35178dt.first) + " when verifying Proof-of-rotation record");
                    }
                }
                byteBufferM35188vf2.rewind();
                byte[] bArrM35177a2 = C7936w.m35177a(byteBufferM35188vf2);
                int i5 = byteBufferM35188vf2.getInt();
                if (c7932qa != null && i2 != i5) {
                    throw new SecurityException("Signing algorithm ID mismatch for certificate #" + i + " when verifying Proof-of-rotation record");
                }
                c7932qa = new C7932qa((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrM35177a2)), bArrM35177a2);
                if (hashSet.contains(c7932qa)) {
                    throw new SecurityException("Encountered duplicate entries in Proof-of-rotation record at certificate #" + i + ".  All signing certificates should be unique");
                }
                hashSet.add(c7932qa);
                arrayList.add(c7932qa);
                arrayList2.add(Integer.valueOf(i3));
                i2 = i4;
            }
            return new a(arrayList, arrayList2);
        } catch (IOException e) {
            e = e;
            throw new IOException("Failed to parse Proof-of-rotation record", e);
        } catch (BufferUnderflowException e2) {
            e = e2;
            throw new IOException("Failed to parse Proof-of-rotation record", e);
        } catch (InvalidAlgorithmParameterException e3) {
            e = e3;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (InvalidKeyException e4) {
            e = e4;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (NoSuchAlgorithmException e5) {
            e = e5;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (SignatureException e6) {
            e = e6;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (CertificateException e7) {
            throw new SecurityException("Failed to decode certificate #0 when verifying Proof-of-rotation record", e7);
        }
    }

    /* JADX INFO: renamed from: com.byazt.fz.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 735, 228})
    public static class a {

        /* JADX INFO: renamed from: a */
        public final List<Integer> f34015a;

        /* JADX INFO: renamed from: vf */
        public final List<X509Certificate> f34016vf;

        public a(List<X509Certificate> list, List<Integer> list2) {
            this.f34016vf = list;
            this.f34015a = list2;
        }
    }

    /* JADX INFO: renamed from: com.byazt.fz.t$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 735, 300})
    public static class t {

        /* JADX INFO: renamed from: a */
        public final a f34017a;

        /* JADX INFO: renamed from: t */
        public byte[] f34018t;

        /* JADX INFO: renamed from: vf */
        public final X509Certificate[] f34019vf;

        public t(X509Certificate[] x509CertificateArr, a aVar) {
            this.f34019vf = x509CertificateArr;
            this.f34017a = aVar;
        }
    }
}
