package com.mxchip.sdk.nordicmesh.utils;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.mxchip.sdk.nordicmesh.SecureNetworkBeacon;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import kotlin.jvm.internal.ByteCompanionObject;
import org.spongy.crypto.InvalidCipherTextException;
import org.spongy.crypto.engines.AESEngine;
import org.spongy.crypto.engines.AESLightEngine;
import org.spongy.crypto.macs.CMac;
import org.spongy.crypto.modes.CCMBlockCipher;
import org.spongy.crypto.params.AEADParameters;
import org.spongy.crypto.params.KeyParameter;

/* JADX INFO: loaded from: classes6.dex */
public class SecureUtils {
    public static final byte[] PRCK = "prck".getBytes(Charset.forName("US-ASCII"));
    public static final byte[] PRSK = "prsk".getBytes(Charset.forName("US-ASCII"));
    public static final byte[] PRSN = "prsn".getBytes(Charset.forName("US-ASCII"));
    public static final byte[] PRDK = "prdk".getBytes(Charset.forName("US-ASCII"));
    public static final byte[] K2_MASTER_INPUT = {0};
    public static final byte[] SMK2 = "smk2".getBytes(Charset.forName("US-ASCII"));
    public static final byte[] SMK3 = "smk3".getBytes(Charset.forName("US-ASCII"));
    public static final byte[] SMK3_DATA = "id64".getBytes(Charset.forName("US-ASCII"));
    public static final byte[] SMK4 = "smk4".getBytes(Charset.forName("US-ASCII"));
    public static final byte[] SMK4_DATA = "id6".getBytes(Charset.forName("US-ASCII"));
    public static final byte[] SALT_KEY = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    public static final byte[] NONCE_PADDING = {0, 0, 0, 0, 0, 0, 0, 0};
    public static final byte[] NKIK = "nkik".getBytes(Charset.forName("US-ASCII"));
    public static final byte[] NKBK = "nkbk".getBytes(Charset.forName("US-ASCII"));
    public static final byte[] ID128 = "id128".getBytes(Charset.forName("US-ASCII"));
    public static final byte[] HASH_PADDING = {0, 0, 0, 0, 0, 0};
    public static int NRF_MESH_KEY_SIZE = 16;

    public static int getNetMicLength(int i) {
        return i == 0 ? 4 : 8;
    }

    public static int getTransMicLength(int i) {
        return i == 0 ? 4 : 8;
    }

    public static byte[] generateRandomNumber() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    public static String generateRandomApplicationKey() {
        return MeshParserUtils.bytesToHex(generateRandomNumber(), false);
    }

    public static byte[] calculateSalt(byte[] bArr) {
        return calculateCMAC(bArr, SALT_KEY);
    }

    public static byte[] calculateCMAC(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[16];
        KeyParameter keyParameter = new KeyParameter(bArr2);
        CMac cMac = new CMac(new AESEngine());
        cMac.init(keyParameter);
        cMac.update(bArr, 0, bArr.length);
        cMac.doFinal(bArr3, 0);
        return bArr3;
    }

    public static byte[] encryptCCM(@NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, int i) {
        byte[] bArr4 = new byte[bArr.length + i];
        CCMBlockCipher cCMBlockCipher = new CCMBlockCipher(new AESEngine());
        cCMBlockCipher.init(true, new AEADParameters(new KeyParameter(bArr2), i * 8, bArr3));
        cCMBlockCipher.processBytes(bArr, 0, bArr.length, bArr4, bArr.length);
        try {
            cCMBlockCipher.doFinal(bArr4, 0);
            return bArr4;
        } catch (InvalidCipherTextException e) {
            MeshLogger.error("SecureUtils", "Error wile encrypting: " + e.getMessage());
            return null;
        }
    }

    public static byte[] encryptCCM(@NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, @NonNull byte[] bArr4, int i) {
        byte[] bArr5 = new byte[bArr.length + i];
        CCMBlockCipher cCMBlockCipher = new CCMBlockCipher(new AESEngine());
        cCMBlockCipher.init(true, new AEADParameters(new KeyParameter(bArr2), i * 8, bArr3, bArr4));
        cCMBlockCipher.processBytes(bArr, 0, bArr.length, bArr5, bArr.length);
        try {
            cCMBlockCipher.doFinal(bArr5, 0);
            return bArr5;
        } catch (InvalidCipherTextException e) {
            MeshLogger.error("SecureUtils", "Error wile encrypting: " + e.getMessage());
            return null;
        }
    }

    public static byte[] decryptCCM(@NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, int i) throws InvalidCipherTextException {
        byte[] bArr4 = new byte[bArr.length - i];
        CCMBlockCipher cCMBlockCipher = new CCMBlockCipher(new AESEngine());
        cCMBlockCipher.init(false, new AEADParameters(new KeyParameter(bArr2), i * 8, bArr3));
        cCMBlockCipher.processBytes(bArr, 0, bArr.length, bArr4, 0);
        cCMBlockCipher.doFinal(bArr4, 0);
        return bArr4;
    }

    public static byte[] decryptCCM(@NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, @NonNull byte[] bArr4, int i) throws InvalidCipherTextException {
        byte[] bArr5 = new byte[bArr.length - i];
        CCMBlockCipher cCMBlockCipher = new CCMBlockCipher(new AESEngine());
        cCMBlockCipher.init(false, new AEADParameters(new KeyParameter(bArr2), i * 8, bArr3, bArr4));
        cCMBlockCipher.processBytes(bArr, 0, bArr.length, bArr5, 0);
        cCMBlockCipher.doFinal(bArr5, 0);
        return bArr5;
    }

    public static byte[] calculateK1(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return calculateCMAC(bArr3, calculateCMAC(bArr, bArr2));
    }

    public static K2Output calculateK2(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        byte[] bArrCalculateCMAC = calculateCMAC(bArr, calculateSalt(SMK2));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr2.length + 1);
        byteBufferAllocate.put(new byte[0]);
        byteBufferAllocate.put(bArr2);
        byteBufferAllocate.put((byte) 1);
        byte[] bArrCalculateCMAC2 = calculateCMAC(byteBufferAllocate.array(), bArrCalculateCMAC);
        byte b = (byte) (bArrCalculateCMAC2[15] & ByteCompanionObject.MAX_VALUE);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArrCalculateCMAC2.length + bArr2.length + 1);
        byteBufferAllocate2.put(bArrCalculateCMAC2);
        byteBufferAllocate2.put(bArr2);
        byteBufferAllocate2.put((byte) 2);
        byte[] bArrCalculateCMAC3 = calculateCMAC(byteBufferAllocate2.array(), bArrCalculateCMAC);
        ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(bArrCalculateCMAC3.length + bArr2.length + 1);
        byteBufferAllocate3.put(bArrCalculateCMAC3);
        byteBufferAllocate3.put(bArr2);
        byteBufferAllocate3.put((byte) 3);
        return new K2Output(b, bArrCalculateCMAC3, calculateCMAC(byteBufferAllocate3.array(), bArrCalculateCMAC));
    }

    public static byte[] calculateK3(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArrCalculateCMAC = calculateCMAC(bArr, calculateSalt(SMK3));
        byte[] bArr2 = SMK3_DATA;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr2.length + 1);
        byteBufferAllocate.put(bArr2);
        byteBufferAllocate.put((byte) 1);
        byte[] bArrCalculateCMAC2 = calculateCMAC(byteBufferAllocate.array(), bArrCalculateCMAC);
        byte[] bArr3 = new byte[8];
        System.arraycopy(bArrCalculateCMAC2, bArrCalculateCMAC2.length - 8, bArr3, 0, 8);
        return bArr3;
    }

    public static byte calculateK4(byte[] bArr) {
        if (bArr == null || bArr.length != 16) {
            throw new IllegalArgumentException("Key cannot be empty and must be 16-bytes long.");
        }
        byte[] bArrCalculateCMAC = calculateCMAC(bArr, calculateSalt(SMK4));
        byte[] bArr2 = SMK4_DATA;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr2.length + 1);
        byteBufferAllocate.put(bArr2);
        byteBufferAllocate.put((byte) 1);
        return (byte) (calculateCMAC(byteBufferAllocate.array(), bArrCalculateCMAC)[15] & InterfaceC5106c.f17082c);
    }

    public static byte[] calculateIdentityKey(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArrCalculateSalt = calculateSalt(NKIK);
        byte[] bArr2 = ID128;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr2.length + 1);
        byteBufferAllocate.put(bArr2);
        byteBufferAllocate.put((byte) 1);
        return calculateK1(bArr, bArrCalculateSalt, byteBufferAllocate.array());
    }

    public static byte[] calculateBeaconKey(byte[] bArr) {
        byte[] bArrCalculateSalt = calculateSalt(NKBK);
        byte[] bArr2 = ID128;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr2.length + 1);
        byteBufferAllocate.put(bArr2);
        byteBufferAllocate.put((byte) 1);
        return calculateK1(bArr, bArrCalculateSalt, byteBufferAllocate.array());
    }

    public static byte[] calculateAuthValueSecureNetBeacon(@NonNull byte[] bArr, int i, @NonNull byte[] bArr2, int i2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr2.length + 5);
        byteBufferAllocate.put((byte) i);
        byteBufferAllocate.put(bArr2);
        byteBufferAllocate.putInt(i2);
        return calculateCMAC(byteBufferAllocate.array(), calculateBeaconKey(bArr));
    }

    public static SecureNetworkBeacon createSecureNetworkBeacon(@NonNull byte[] bArr, int i, @NonNull byte[] bArr2, int i2) {
        byte[] bArrCalculateAuthValueSecureNetBeacon = calculateAuthValueSecureNetBeacon(bArr, i, bArr2, i2);
        int length = bArr2.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 5);
        byteBufferAllocate.put((byte) i);
        byteBufferAllocate.put(bArr2);
        byteBufferAllocate.putInt(i2);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(length + 14);
        byteBufferAllocate2.put((byte) 1);
        byteBufferAllocate2.put(byteBufferAllocate.array());
        byteBufferAllocate2.put(bArrCalculateAuthValueSecureNetBeacon, 0, 8);
        return new SecureNetworkBeacon(byteBufferAllocate2.array());
    }

    public static byte[] encryptWithAES(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        KeyParameter keyParameter = new KeyParameter(bArr2);
        AESLightEngine aESLightEngine = new AESLightEngine();
        aESLightEngine.init(true, keyParameter);
        aESLightEngine.processBlock(bArr, 0, bArr3, 0);
        return bArr3;
    }

    public static class K2Output implements Parcelable {
        public static final Parcelable.Creator<K2Output> CREATOR = new Parcelable.Creator<K2Output>() { // from class: com.mxchip.sdk.nordicmesh.utils.SecureUtils.K2Output.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public K2Output createFromParcel(Parcel parcel) {
                return new K2Output(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public K2Output[] newArray(int i) {
                return new K2Output[i];
            }
        };
        private byte[] encryptionKey;
        private byte nid;
        private byte[] privacyKey;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        private K2Output(byte b, byte[] bArr, byte[] bArr2) {
            this.nid = b;
            this.encryptionKey = bArr;
            this.privacyKey = bArr2;
        }

        public K2Output(Parcel parcel) {
            this.nid = parcel.readByte();
            this.encryptionKey = parcel.createByteArray();
            this.privacyKey = parcel.createByteArray();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(this.nid);
            parcel.writeByteArray(this.encryptionKey);
            parcel.writeByteArray(this.privacyKey);
        }

        public byte getNid() {
            return this.nid;
        }

        public byte[] getEncryptionKey() {
            return this.encryptionKey;
        }

        public byte[] getPrivacyKey() {
            return this.privacyKey;
        }
    }
}
