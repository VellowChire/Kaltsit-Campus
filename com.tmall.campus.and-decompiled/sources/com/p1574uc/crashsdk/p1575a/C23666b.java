package com.p1574uc.crashsdk.p1575a;

import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: com.uc.crashsdk.a.b */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public final class C23666b {

    /* JADX INFO: renamed from: a */
    private static final int[] f73821a = {Opcodes.IAND, 147, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE, 101, 198, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS};

    /* JADX INFO: renamed from: b */
    private static final int[] f73822b = {125, 185, 233, 226, 129, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, 151, 176};

    /* JADX INFO: renamed from: c */
    private static final int[] f73823c = {238, 185, 233, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT, 129, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, 151, 167};

    /* JADX INFO: renamed from: a */
    public static String m81036a(String str) throws Throwable {
        FileInputStream fileInputStream;
        File file = new File(str);
        FileInputStream fileInputStream2 = null;
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream3 = new FileInputStream(file);
            try {
                byte[] bArr = new byte[(int) file.length()];
                fileInputStream3.read(bArr);
                C23671g.m81080a(fileInputStream3);
                byte[] bArrM81039a = m81039a(bArr, f73821a);
                if (bArrM81039a != null && bArrM81039a.length > 0) {
                    int length = bArrM81039a.length - 1;
                    String str2 = bArrM81039a[length] == 10 ? new String(bArrM81039a, 0, length) : new String(bArrM81039a);
                    C23671g.m81080a((Closeable) null);
                    return str2;
                }
                C23671g.m81080a((Closeable) null);
                return null;
            } catch (Exception e) {
                fileInputStream = fileInputStream3;
                e = e;
                try {
                    C23671g.m81082a(e);
                    C23671g.m81080a(fileInputStream);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    C23671g.m81080a(fileInputStream2);
                    throw th;
                }
            } catch (Throwable th2) {
                fileInputStream2 = fileInputStream3;
                th = th2;
                C23671g.m81080a(fileInputStream2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        r1 = com.p1574uc.crashsdk.p1575a.C23671g.m81100e(r0);
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m81037a(String str, String str2, boolean z) {
        byte[] bArrM81100e;
        String str3;
        boolean z2;
        String str4;
        GZIPOutputStream gZIPOutputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        boolean z3;
        if (!z || C23671g.m81087a(str)) {
            return str;
        }
        File file = new File(str);
        if (file.exists() && file.length() <= 3145728 && bArrM81100e != null && bArrM81100e.length > 0) {
            boolean z4 = true;
            if (z) {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                        try {
                            gZIPOutputStream.write(bArrM81100e);
                            byteArrayOutputStream.flush();
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                C23671g.m81082a(th);
                            } finally {
                                C23671g.m81080a(byteArrayOutputStream);
                                C23671g.m81080a(gZIPOutputStream);
                            }
                        }
                    } catch (Throwable th3) {
                        gZIPOutputStream = null;
                        th = th3;
                    }
                } catch (Throwable th4) {
                    gZIPOutputStream = null;
                    th = th4;
                    byteArrayOutputStream = null;
                }
                try {
                    bArrM81100e = byteArrayOutputStream.toByteArray();
                    z3 = true;
                } catch (Throwable th5) {
                    C23671g.m81082a(th5);
                    z3 = false;
                }
                if (!z3 || bArrM81100e == null || bArrM81100e.length <= 0) {
                    return str;
                }
                str3 = str + str2;
                z2 = true;
            } else {
                str3 = str;
                z2 = false;
            }
            if (z2) {
                if (str3.equals(file.getName())) {
                    str4 = str3 + ".tmp";
                } else {
                    str4 = str3;
                    z4 = false;
                }
                File file2 = new File(str4);
                if (C23671g.m81086a(file2, bArrM81100e)) {
                    if (z4) {
                        file.delete();
                        file2.renameTo(file);
                    }
                    return str3;
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m81039a(byte[] bArr, int[] iArr) {
        if (bArr.length >= 2 && iArr != null && iArr.length == 8) {
            int length = bArr.length;
            int i = length - 2;
            try {
                byte[] bArr2 = new byte[i];
                byte b = 0;
                for (int i2 = 0; i2 < i; i2++) {
                    byte b2 = (byte) (bArr[i2] ^ iArr[i2 % 8]);
                    bArr2[i2] = b2;
                    b = (byte) (b ^ b2);
                }
                if (bArr[i] == ((byte) ((iArr[0] ^ b) & 255)) && bArr[length - 1] == ((byte) ((iArr[1] ^ b) & 255))) {
                    return bArr2;
                }
                return null;
            } catch (Exception e) {
                C23671g.m81082a(e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m81040b(byte[] bArr, int[] iArr) {
        if (bArr != null && iArr != null && iArr.length == 8) {
            int length = bArr.length;
            try {
                byte[] bArr2 = new byte[length + 2];
                byte b = 0;
                for (int i = 0; i < length; i++) {
                    byte b2 = bArr[i];
                    bArr2[i] = (byte) (iArr[i % 8] ^ b2);
                    b = (byte) (b ^ b2);
                }
                bArr2[length] = (byte) (iArr[0] ^ b);
                bArr2[length + 1] = (byte) (iArr[1] ^ b);
                return bArr2;
            } catch (Exception e) {
                C23671g.m81082a(e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81038a(String str, String str2) {
        FileOutputStream fileOutputStream;
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th) {
            C23671g.m81082a(th);
            fileOutputStream = null;
        }
        if (fileOutputStream == null) {
            return false;
        }
        byte[] bArrM81040b = m81040b(str2.getBytes(), f73821a);
        if (bArrM81040b == null) {
            return false;
        }
        try {
            fileOutputStream.write(bArrM81040b);
            C23671g.m81080a(fileOutputStream);
            return true;
        } catch (Throwable th2) {
            try {
                C23671g.m81082a(th2);
                return false;
            } finally {
                C23671g.m81080a(fileOutputStream);
            }
        }
    }
}
