package com.meishu.sdk.core.utils;

import android.util.Base64;
import com.meishu.sdk.core.MSAdConfig;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.zip.GZIPInputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.w1 */
/* JADX INFO: compiled from: ut.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16131w1 {
    /* JADX INFO: renamed from: a */
    public static String m71999a(String str, String str2) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(2, new SecretKeySpec(MessageDigest.getInstance("MD5").digest(str2.getBytes()), "AES"), new IvParameterSpec(MessageDigest.getInstance("MD5").digest(MSAdConfig.initUUID().getBytes())));
            return m72000a(cipher.doFinal(Base64.decode(str, 0)));
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m72000a(byte[] bArr) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream;
        Throwable th;
        GZIPInputStream gZIPInputStream2;
        Throwable th2;
        Exception e;
        ?? r6;
        ByteArrayOutputStream byteArrayOutputStream;
        if (bArr != null) {
            ?? r0 = 0;
            try {
                try {
                    byteArrayInputStream = new ByteArrayInputStream(bArr);
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (Exception e2) {
                        e = e2;
                        gZIPInputStream2 = null;
                        e = e;
                        r6 = gZIPInputStream2;
                        e.printStackTrace();
                        if (r6 != 0) {
                        }
                        if (gZIPInputStream2 != null) {
                        }
                        if (byteArrayInputStream == null) {
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        gZIPInputStream = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th5 = th;
                    r0 = bArr;
                    th2 = th5;
                    if (r0 != 0) {
                        try {
                            r0.close();
                        } catch (IOException unused) {
                        }
                    }
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                            throw th2;
                        } catch (IOException unused3) {
                            throw th2;
                        }
                    }
                    throw th2;
                }
            } catch (Exception e3) {
                e = e3;
                byteArrayInputStream = null;
                gZIPInputStream2 = null;
            } catch (Throwable th6) {
                byteArrayInputStream = null;
                gZIPInputStream = null;
                th = th6;
                bArr = null;
                Throwable th52 = th;
                r0 = bArr;
                th2 = th52;
                if (r0 != 0) {
                }
                if (gZIPInputStream != null) {
                }
                if (byteArrayInputStream != null) {
                }
            }
            try {
                gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream);
                try {
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int i = gZIPInputStream2.read(bArr2);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i);
                    }
                    String string = byteArrayOutputStream.toString();
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused4) {
                    }
                    try {
                        gZIPInputStream2.close();
                    } catch (IOException unused5) {
                    }
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException unused6) {
                    }
                    return string;
                } catch (Exception e4) {
                    e = e4;
                    r6 = byteArrayOutputStream;
                    e.printStackTrace();
                    if (r6 != 0) {
                        try {
                            r6.close();
                        } catch (IOException unused7) {
                        }
                    }
                    if (gZIPInputStream2 != null) {
                        try {
                            gZIPInputStream2.close();
                        } catch (IOException unused8) {
                        }
                    }
                    if (byteArrayInputStream == null) {
                        try {
                            byteArrayInputStream.close();
                            return "";
                        } catch (IOException unused9) {
                            return "";
                        }
                    }
                    return "";
                }
            } catch (Exception e5) {
                gZIPInputStream2 = null;
                e = e5;
                r6 = byteArrayOutputStream;
            } catch (Throwable th7) {
                r0 = byteArrayOutputStream;
                th2 = th7;
                gZIPInputStream = null;
                if (r0 != 0) {
                }
                if (gZIPInputStream != null) {
                }
                if (byteArrayInputStream != null) {
                }
            }
        } else {
            return "";
        }
    }
}
