package com.kwad.sdk.api.loader;

import android.content.Context;
import com.taobao.login4android.qrcode.result.Result;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C14426p {
    /* JADX INFO: renamed from: bs */
    public static String m66521bs(Context context) {
        InterfaceC14427q interfaceC14427qM66523HH = C14428r.m66523HH();
        if (interfaceC14427qM66523HH != null) {
            return interfaceC14427qM66523HH.getAESKey(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static int m66517a(String str, InputStream inputStream, String str2) throws Throwable {
        try {
            boolean zM66519a = m66519a(str, C14425o.decrypt(str2.getBytes("UTF-8"), m66520a(inputStream)));
            boolean zM66518a = m66518a(inputStream, str, true);
            if (zM66519a && zM66518a) {
                return 1;
            }
            if (zM66519a) {
                return Result.ERROR_PARAM_INVALID;
            }
            return -103;
        } catch (UnsupportedEncodingException unused) {
            return -102;
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m66520a(InputStream inputStream) {
        try {
            byte[] bArr = new byte[4];
            inputStream.read(bArr, 0, 4);
            int iM66522k = m66522k(bArr);
            byte[] bArr2 = new byte[iM66522k];
            int i = inputStream.read(bArr2, 0, iM66522k);
            if (i > 0) {
                System.out.println("readEncryptedByteArray bytes content: " + i);
                return bArr2;
            }
            System.out.println("readEncryptedByteArray File is empty.");
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m66519a(String str, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                File file = new File(str);
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                file.setWritable(true);
                file.setReadable(true);
                fileOutputStream = new FileOutputStream(str);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            fileOutputStream.write(bArr);
            System.out.println("writeEncryptedByteToFile successfully.");
            closeQuietly(fileOutputStream);
            return true;
        } catch (IOException e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            closeQuietly(fileOutputStream2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            closeQuietly(fileOutputStream2);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m66518a(InputStream inputStream, String str, boolean z) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str, true);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    System.out.println("File copied successfully.");
                    closeQuietly(fileOutputStream);
                    return true;
                }
            }
        } catch (IOException e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            closeQuietly(fileOutputStream2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            closeQuietly(fileOutputStream2);
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    private static int m66522k(byte[] bArr) {
        int i = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).getInt();
        System.out.println("Converted int: " + Integer.toHexString(i));
        return i;
    }

    private static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
