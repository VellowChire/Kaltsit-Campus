package com.alibaba.dingpaas.aim;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum AIMMediaThumbnailFileType {
    IMAGE_FILE_TYPE_UNKNOWN(-1),
    IMAGE_FILE_TYPE_JPG(0),
    IMAGE_FILE_TYPE_GIF(1);

    private static final Map<Integer, AIMMediaThumbnailFileType> ValueToEnumMap = new HashMap();
    private final int value;

    static {
        for (AIMMediaThumbnailFileType aIMMediaThumbnailFileType : EnumSet.allOf(AIMMediaThumbnailFileType.class)) {
            ValueToEnumMap.put(Integer.valueOf(aIMMediaThumbnailFileType.value), aIMMediaThumbnailFileType);
        }
    }

    public static AIMMediaThumbnailFileType forValue(int i) {
        return ValueToEnumMap.get(Integer.valueOf(i));
    }

    AIMMediaThumbnailFileType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
