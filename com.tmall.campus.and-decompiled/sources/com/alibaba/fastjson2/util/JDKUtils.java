package com.alibaba.fastjson2.util;

import java.lang.reflect.Field;
import java.nio.ByteOrder;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public class JDKUtils {
    public static final int ANDROID_SDK_INT;
    public static final long ARRAY_BYTE_BASE_OFFSET;
    public static final long ARRAY_CHAR_BASE_OFFSET;
    public static final boolean BIG_ENDIAN;
    public static final Unsafe UNSAFE;

    static {
        Unsafe unsafe;
        int iArrayBaseOffset;
        int iArrayBaseOffset2;
        Field field;
        int i = 0;
        BIG_ENDIAN = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
        try {
            Field[] declaredFields = Unsafe.class.getDeclaredFields();
            int length = declaredFields.length;
            while (true) {
                if (i >= length) {
                    field = null;
                    break;
                }
                field = declaredFields[i];
                String name = field.getName();
                if (name.equals("theUnsafe") || name.equals("THE_ONE")) {
                    break;
                } else {
                    i++;
                }
            }
        } catch (Throwable unused) {
        }
        if (field != null) {
            field.setAccessible(true);
            unsafe = (Unsafe) field.get(null);
        } else {
            unsafe = null;
        }
        UNSAFE = unsafe;
        int i2 = -1;
        if (unsafe != null) {
            iArrayBaseOffset2 = unsafe.arrayBaseOffset(byte[].class);
            iArrayBaseOffset = unsafe.arrayBaseOffset(char[].class);
        } else {
            iArrayBaseOffset = -1;
            iArrayBaseOffset2 = -1;
        }
        ARRAY_BYTE_BASE_OFFSET = iArrayBaseOffset2;
        ARRAY_CHAR_BASE_OFFSET = iArrayBaseOffset;
        try {
            i2 = Class.forName("android.os.Build$VERSION").getField("SDK_INT").getInt(null);
        } catch (Throwable unused2) {
        }
        ANDROID_SDK_INT = i2;
    }
}
