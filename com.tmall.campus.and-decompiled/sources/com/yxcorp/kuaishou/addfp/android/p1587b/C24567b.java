package com.yxcorp.kuaishou.addfp.android.p1587b;

import android.content.Context;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import com.taobao.android.weex_framework.module.builtin.WXStorageModule;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.yxcorp.kuaishou.addfp.android.b.b */
/* JADX INFO: loaded from: classes8.dex */
public class C24567b {
    /* JADX INFO: renamed from: a */
    public static File m86398a(Context context, boolean z) {
        Method method;
        Method method2;
        Object objInvoke;
        int length;
        int i;
        StorageManager storageManager = (StorageManager) context.getSystemService(WXStorageModule.NAME);
        try {
            Class<?> cls = Class.forName("android.os.storage.StorageVolume");
            Method method3 = storageManager.getClass().getMethod("getVolumeList", new Class[0]);
            method = cls.getMethod("getPath", new Class[0]);
            method2 = cls.getMethod("isRemovable", new Class[0]);
            objInvoke = method3.invoke(storageManager, new Object[0]);
            length = Array.getLength(objInvoke);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        for (i = 0; i < length; i++) {
            Object obj = Array.get(objInvoke, i);
            String str = (String) method.invoke(obj, new Object[0]);
            if (z == ((Boolean) method2.invoke(obj, new Object[0])).booleanValue() && !TextUtils.isEmpty(str)) {
                return new File(str);
            }
            return Environment.getExternalStorageDirectory();
        }
        return Environment.getExternalStorageDirectory();
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m86399a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[256];
        for (int i = 0; i < 256; i++) {
            bArr3[i] = (byte) i;
        }
        if (bArr2.length == 0) {
            bArr3 = null;
        } else {
            int length = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < 256; i3++) {
                int i4 = bArr2[length] & 255;
                byte b = bArr3[i3];
                i2 = (i4 + (b & 255) + i2) & 255;
                bArr3[i3] = bArr3[i2];
                bArr3[i2] = b;
                length = (length + 1) % bArr2.length;
            }
        }
        byte[] bArr4 = new byte[bArr.length];
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < bArr.length; i7++) {
            i5 = (i5 + 1) & 255;
            byte b2 = bArr3[i5];
            i6 = ((b2 & 255) + i6) & 255;
            bArr3[i5] = bArr3[i6];
            bArr3[i6] = b2;
            byte b3 = (byte) (bArr3[((bArr3[i5] & 255) + (b2 & 255)) & 255] ^ bArr[i7]);
            bArr4[i7] = b3;
            bArr4[i7] = (byte) (b3 ^ 42);
        }
        return bArr4;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m86400b(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    return m86399a(bArr, bArr2);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m86401c(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    return m86399a(bArr, bArr2);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }
}
