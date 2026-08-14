package com.mxchip.sdk.nordicmesh.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class MeshAddress {
    public static final byte[] VTAD = "vtad".getBytes(Charset.forName("US-ASCII"));
    public static int DEFAULT_UNICASET_ADDRESS = 257;

    public static boolean isAddressInRange(int i) {
        return i == (65535 & i);
    }

    public static String formatAddress(int i) {
        return String.format(Locale.US, "%04X", Integer.valueOf(i));
    }

    public static boolean isAddressInRange(@NonNull byte[] bArr) {
        if (bArr.length == 2) {
            return isAddressInRange((bArr[1] & 255) | ((bArr[0] & 255) << 8));
        }
        return false;
    }

    public static boolean isValidUnassignedAddress(int i) {
        return isAddressInRange(i) && i == 0;
    }

    public static boolean isValidUnicastAddress(@NonNull byte[] bArr) {
        if (isAddressInRange(bArr)) {
            return isValidUnicastAddress(MeshParserUtils.unsignedBytesToInt(bArr[1], bArr[0]));
        }
        return false;
    }

    public static boolean isValidUnicastAddress(int i) {
        return isAddressInRange(i) && i >= 1 && i <= 32767;
    }

    public static boolean isValidVirtualAddress(int i) {
        return isAddressInRange(i) && i >= 32768 && i <= 49151;
    }

    public static boolean isValidGroupAddress(int i) {
        if (!isAddressInRange(i)) {
            return false;
        }
        int i2 = (i >> 8) & 255;
        int i3 = i & 255;
        return (!(i2 >= 192 && i2 <= 255) || (i2 == 255 && i3 >= 0 && i3 <= 251) || (i2 == 255 && i3 == 255)) ? false : true;
    }

    public static boolean isValidSubscriptionAddress(int i) {
        if (isValidUnassignedAddress(i) || isValidUnicastAddress(i) || isValidVirtualAddress(i) || i == 65535) {
            throw new IllegalArgumentException("The value of the Address field shall not be an unassigned address, unicast address, all-nodes address or virtual address.");
        }
        int i2 = (i >> 8) & 255;
        int i3 = i & 255;
        return (!(i2 >= 192) || (i2 == 255 && i3 <= 251) || (i2 == 255 && i3 == 255)) ? false : true;
    }

    public static boolean isValidSubscriptionAddress(@NonNull byte[] bArr) {
        if (!isAddressInRange(bArr)) {
            return false;
        }
        return isValidSubscriptionAddress((bArr[1] & 255) | ((bArr[0] & 255) << 8));
    }

    public static Integer generateVirtualAddress(@NonNull UUID uuid) {
        MeshParserUtils.uuidToBytes(uuid);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(SecureUtils.calculateCMAC(MeshParserUtils.uuidToBytes(uuid), SecureUtils.calculateSalt(VTAD)));
        byteBufferWrap.position(12);
        return Integer.valueOf((byteBufferWrap.getInt() & 16383) | 32768);
    }

    @Nullable
    public static UUID getLabelUuid(@NonNull List<UUID> list, int i) {
        if (!isValidVirtualAddress(i)) {
            return null;
        }
        for (UUID uuid : list) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(SecureUtils.calculateCMAC(MeshParserUtils.uuidToBytes(uuid), SecureUtils.calculateSalt(VTAD)));
            byteBufferWrap.position(12);
            if ((byteBufferWrap.getInt() & 16383) == getHash(i)) {
                return uuid;
            }
        }
        return null;
    }

    public static int getHash(int i) {
        if (isValidVirtualAddress(i)) {
            return i & 16383;
        }
        return 0;
    }

    public static byte[] addressIntToBytes(int i) {
        return new byte[]{(byte) ((i >> 8) & 255), (byte) (i & 255)};
    }
}
