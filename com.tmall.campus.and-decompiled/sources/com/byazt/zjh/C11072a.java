package com.byazt.zjh;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: renamed from: com.byazt.zjh.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2133, 63})
public class C11072a {
    /* JADX INFO: renamed from: vf */
    public static int m54017vf(InputStream inputStream, OutputStream outputStream) {
        long jM54016a = m54016a(inputStream, outputStream);
        if (jM54016a > 2147483647L) {
            return -1;
        }
        return (int) jM54016a;
    }

    /* JADX INFO: renamed from: a */
    private static long m54016a(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (-1 == i) {
                    return j;
                }
                outputStream.write(bArr, 0, i);
                j += (long) i;
            } catch (Exception unused) {
                return 0L;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54019vf(HashMap<String, HashMap<String, byte[]>> map, String str) {
        try {
            Set<String> setKeySet = map.keySet();
            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(str));
            byte[] bArr = new byte[4096];
            Iterator<String> it = setKeySet.iterator();
            while (it.hasNext()) {
                HashMap<String, byte[]> map2 = map.get(it.next());
                if (map2 != null) {
                    for (String str2 : map2.keySet()) {
                        byte[] bArr2 = map2.get(str2);
                        if (bArr2 != null) {
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2);
                            zipOutputStream.putNextEntry(new ZipEntry(str2));
                            while (true) {
                                int i = byteArrayInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                zipOutputStream.write(bArr, 0, i);
                            }
                            byteArrayInputStream.close();
                        }
                    }
                }
            }
            zipOutputStream.close();
            return true;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54018vf(String str, String str2) {
        try {
            File file = new File(str);
            if (file.isDirectory()) {
                String[] list = file.list();
                byte[] bArr = new byte[4096];
                ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(str2));
                for (String str3 : list) {
                    File file2 = new File(file, str3);
                    if (!file2.isDirectory()) {
                        String path = file2.getPath();
                        int iLastIndexOf = path.lastIndexOf("/");
                        if (iLastIndexOf != -1 && iLastIndexOf != path.length()) {
                            path = path.substring(iLastIndexOf + 1);
                        }
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        zipOutputStream.putNextEntry(new ZipEntry(path));
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                zipOutputStream.write(bArr, 0, i);
                            }
                        }
                        fileInputStream.close();
                    }
                }
                zipOutputStream.close();
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }
}
