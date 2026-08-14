package com.byazt.zjh;

import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zjh.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2133, 16})
public final class C11073vf {
    /* JADX INFO: renamed from: vf */
    public static byte[] m54025vf(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        try {
            return m54024vf(new FileInputStream(file));
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54023vf(InputStream inputStream, String str, String str2, long j) throws Throwable {
        File file;
        File file2;
        if (inputStream == null) {
            return false;
        }
        long j2 = j != -2147483648L ? j * 1048576 : 1099511627776L;
        FileOutputStream fileOutputStream = null;
        long j3 = 0;
        try {
            File file3 = new File(str);
            if (!file3.exists() && !file3.mkdirs()) {
                try {
                    inputStream.close();
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
                return false;
            }
            file2 = new File(file3, str2);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                        j3 += (long) i;
                    }
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    inputStream.close();
                    try {
                        inputStream.close();
                        if (j == -2147483648L || j3 <= j2) {
                            return true;
                        }
                        file2.delete();
                        return false;
                    } catch (Exception e2) {
                        C8826qa.m41139vf(e2);
                        return true;
                    }
                } catch (Exception unused) {
                    fileOutputStream = fileOutputStream2;
                } catch (Throwable th) {
                    file = file2;
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e3) {
                            C8826qa.m41139vf(e3);
                        }
                    }
                    try {
                        inputStream.close();
                        if (j == -2147483648L || j3 <= j2 || file == null) {
                            throw th;
                        }
                        file.delete();
                        return false;
                    } catch (Exception e4) {
                        C8826qa.m41139vf(e4);
                        throw th;
                    }
                }
            } catch (Exception unused2) {
            } catch (Throwable th2) {
                file = file2;
                th = th2;
            }
        } catch (Exception unused3) {
            file2 = null;
        } catch (Throwable th3) {
            th = th3;
            file = null;
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Exception e5) {
                C8826qa.m41139vf(e5);
            }
        }
        try {
            inputStream.close();
            if (j != -2147483648L && j3 > j2 && file2 != null) {
                file2.delete();
                return false;
            }
        } catch (Exception e6) {
            C8826qa.m41139vf(e6);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m54020a(String str) throws Exception {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    m54020a(fileArrListFiles[i].getAbsolutePath());
                } else {
                    fileArrListFiles[i].delete();
                }
            }
            file.delete();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static byte[] m54024vf(InputStream inputStream) {
        if (inputStream == null) {
            return new byte[0];
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                m54022vf(bufferedInputStream, byteArrayOutputStream, 2048);
                return byteArrayOutputStream.toByteArray();
            } finally {
                try {
                    bufferedInputStream.close();
                    byteArrayOutputStream.close();
                } catch (Exception unused) {
                }
            }
        } catch (IOException e) {
            C8826qa.m41139vf(e);
            try {
                bufferedInputStream.close();
                byteArrayOutputStream.close();
            } catch (Exception unused2) {
            }
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: vf */
    private static long m54022vf(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = inputStream.read(bArr);
        long j = 0;
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            j += (long) i2;
            i2 = inputStream.read(bArr);
        }
        return j;
    }

    /* JADX INFO: renamed from: t */
    public static JSONObject m54021t(String str) {
        File fileM41056dt = C8821mj.m41056dt(C9390c.getContext(), false, null);
        if (fileM41056dt != null) {
            File file = new File(fileM41056dt, str);
            if (file.exists()) {
                try {
                    return new JSONObject(new String(m54024vf(new FileInputStream(file.getAbsoluteFile()))));
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        return null;
    }
}
