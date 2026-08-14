package com.huawei.updatesdk.p860a.p861a.p866d;

import android.text.TextUtils;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12800d {
    /* JADX WARN: Can't wrap try/catch for region: R(8:(3:72|5|6)|(2:74|7)|(5:8|(1:10)(1:76)|70|26|61)|23|(1:25)|70|26|61) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0081, code lost:
    
        com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a.m57642b("FileUtil", "Close FileInputStream failed!");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.FileInputStream] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m57651a(String str, String str2) throws Throwable {
        FileInputStream fileInputStream;
        MessageDigest messageDigest;
        byte[] bArr;
        long j;
        ?? IsEmpty = TextUtils.isEmpty(str);
        ?? r3 = 0;
        strM57647a = null;
        strM57647a = null;
        strM57647a = null;
        strM57647a = null;
        strM57647a = null;
        strM57647a = null;
        strM57647a = null;
        strM57647a = null;
        strM57647a = null;
        strM57647a = null;
        String strM57647a = null;
        try {
            if (IsEmpty != 0) {
                return null;
            }
            try {
                messageDigest = MessageDigest.getInstance(str2);
                fileInputStream = new FileInputStream(str);
            } catch (FileNotFoundException e) {
                e = e;
                fileInputStream = null;
            } catch (IOException e2) {
                e = e2;
                fileInputStream = null;
            } catch (IllegalArgumentException e3) {
                e = e3;
                fileInputStream = null;
            } catch (IndexOutOfBoundsException e4) {
                e = e4;
                fileInputStream = null;
            } catch (NoSuchAlgorithmException e5) {
                e = e5;
                fileInputStream = null;
            } catch (Throwable th) {
                th = th;
                if (r3 != 0) {
                    try {
                        r3.close();
                    } catch (IOException unused) {
                        C12796a.m57642b("FileUtil", "Close FileInputStream failed!");
                    }
                }
                throw th;
            }
            try {
                bArr = new byte[1024];
                j = 0;
            } catch (FileNotFoundException e6) {
                e = e6;
                C12796a.m57641a("FileUtil", "getFileHashData FileNotFoundException", e);
                if (fileInputStream != null) {
                }
                return strM57647a;
            } catch (IOException e7) {
                e = e7;
                C12796a.m57641a("FileUtil", "getFileHashData IOException", e);
                if (fileInputStream != null) {
                }
                return strM57647a;
            } catch (IllegalArgumentException e8) {
                e = e8;
                C12796a.m57641a("FileUtil", "getFileHashData IllegalArgumentException", e);
                if (fileInputStream != null) {
                }
                return strM57647a;
            } catch (IndexOutOfBoundsException e9) {
                e = e9;
                C12796a.m57641a("FileUtil", "getFileHashData IndexOutOfBoundsException", e);
                if (fileInputStream != null) {
                }
                return strM57647a;
            } catch (NoSuchAlgorithmException e10) {
                e = e10;
                C12796a.m57641a("FileUtil", "getFileHashData NoSuchAlgorithmException", e);
                if (fileInputStream != null) {
                }
                return strM57647a;
            }
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i);
                j += (long) i;
                fileInputStream.close();
                return strM57647a;
            }
            if (j > 0) {
                strM57647a = C12798b.m57647a(messageDigest.digest());
            }
            fileInputStream.close();
            return strM57647a;
        } catch (Throwable th2) {
            th = th2;
            r3 = IsEmpty;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57652a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                C12796a.m57641a("FileUtil", "Closeable exception", e);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57653a(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                m57653a(file2);
            }
        }
        return file.delete();
    }
}
