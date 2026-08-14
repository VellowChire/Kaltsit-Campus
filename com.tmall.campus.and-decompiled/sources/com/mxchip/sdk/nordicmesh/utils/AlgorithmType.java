package com.mxchip.sdk.nordicmesh.utils;

import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public enum AlgorithmType {
    FIPS_P_256_ELLIPTIC_CURVE("FIPS P-256 Elliptic Curve", 1, (byte) 0);

    private static final String TAG = AlgorithmType.class.getSimpleName();
    private final short bitMask;
    private final String name;
    private final byte value;

    AlgorithmType(String str, short s, byte b) {
        this.name = str;
        this.bitMask = s;
        this.value = b;
    }

    public short getBitMask() {
        return this.bitMask;
    }

    public String getName() {
        return this.name;
    }

    public byte getValue() {
        return this.value;
    }

    public static ArrayList<AlgorithmType> getAlgorithmTypeFromBitMask(short s) {
        AlgorithmType[] algorithmTypeArrValues = values();
        ArrayList<AlgorithmType> arrayList = new ArrayList<>();
        for (AlgorithmType algorithmType : algorithmTypeArrValues) {
            short s2 = algorithmType.bitMask;
            if ((s & s2) == s2) {
                arrayList.add(algorithmType);
                MeshLogger.debug(TAG, "Supported output oob action type: " + algorithmType.name);
            }
        }
        return arrayList;
    }

    public static byte getSupportedAlgorithmValue(List<AlgorithmType> list) {
        List<AlgorithmType> listAsList = Arrays.asList(values());
        Collections.reverse(list);
        for (AlgorithmType algorithmType : list) {
            for (AlgorithmType algorithmType2 : listAsList) {
                if (algorithmType2 == algorithmType) {
                    return algorithmType2.value;
                }
            }
        }
        throw new IllegalArgumentException("Unsupported algorithm!");
    }
}
