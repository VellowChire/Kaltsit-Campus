package com.byazt.ydj;

import android.content.Context;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* JADX INFO: renamed from: com.byazt.ydj.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1917, 120})
public class C10894mj {

    /* JADX INFO: renamed from: a */
    public static String f49491a = null;

    /* JADX INFO: renamed from: t */
    public static int f49492t = 8192;

    /* JADX INFO: renamed from: vf */
    public static String f49493vf;

    /* JADX INFO: renamed from: vf */
    public static void m53186vf(String str) {
        m53182vf(new File(str));
    }

    /* JADX INFO: renamed from: vf */
    public static void m53182vf(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                m53182vf(file2);
            }
        }
        file.delete();
    }

    /* JADX INFO: renamed from: vf */
    public static void m53183vf(InputStream inputStream, OutputStream outputStream) throws IOException {
        m53184vf(inputStream, outputStream, 0L, 1048576);
    }

    /* JADX INFO: renamed from: vf */
    private static void m53184vf(InputStream inputStream, OutputStream outputStream, long j, int i) throws IOException {
        if (inputStream == null || outputStream == null) {
            return;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        try {
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (true) {
                int i3 = bufferedInputStream.read(bArr);
                if (i3 == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, i3);
                i2 += i3;
            }
            bufferedOutputStream.flush();
            if (j > 0 && i2 != j) {
                throw new IOException("copy is not completed");
            }
        } finally {
            bufferedInputStream.close();
            bufferedOutputStream.close();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53181vf(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53188vf(ZipFile zipFile) {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m53180vf(Context context) {
        File parentFile;
        if (f49493vf == null && (parentFile = context.getCacheDir().getParentFile()) != null) {
            f49493vf = parentFile.getAbsolutePath();
        }
        return f49493vf;
    }

    /* JADX INFO: renamed from: a */
    public static String m53177a(Context context) {
        File parentFile;
        if (f49491a == null && (parentFile = context.getCacheDir().getParentFile()) != null) {
            try {
                f49491a = parentFile.getCanonicalPath();
            } catch (IOException e) {
                C7565w.m32366vf(e);
            }
        }
        return f49491a;
    }

    /* JADX INFO: renamed from: vf */
    public static void m53187vf(String str, String str2) throws Exception {
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists()) {
            throw new Exception("文件夹不存在");
        }
        if (!file.isDirectory()) {
            throw new Exception("源文件夹不是目录");
        }
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (!file2.isDirectory()) {
            throw new Exception("目标文件夹不是目录");
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file3 : fileArrListFiles) {
            String str3 = file2 + File.separator + file3.getName();
            if (file3.isDirectory()) {
                m53187vf(file3.getAbsolutePath(), str3);
            } else if (!new File(str3).exists()) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file3));
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str3));
                byte[] bArr = new byte[f49492t];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        bufferedOutputStream.write(bArr, 0, i);
                    }
                }
                bufferedOutputStream.close();
                bufferedInputStream.close();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53185vf(RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2, long j, long j2, String str) throws IOException {
        byte[] bArr;
        long j3 = 0;
        if (j < 0 || j2 < 0 || j > j2) {
            throw new IOException("invalid offsets  ".concat(String.valueOf(str)));
        }
        if (j == j2) {
            return;
        }
        randomAccessFile.seek(j);
        long j4 = j2 - j;
        int i = f49492t;
        if (j4 < i) {
            bArr = new byte[(int) j4];
        } else {
            bArr = new byte[i];
        }
        while (true) {
            int i2 = randomAccessFile.read(bArr);
            if (i2 == -1) {
                return;
            }
            randomAccessFile2.write(bArr, 0, i2);
            j3 += (long) i2;
            if (j3 == j4) {
                return;
            }
            if (((long) bArr.length) + j3 > j4) {
                bArr = new byte[(int) (j4 - j3)];
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m53178a(String str, String str2) throws Exception {
        ZipInputStream zipInputStream;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
        } catch (Exception e) {
            e = e;
            zipInputStream = null;
        }
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    String name = nextEntry.getName();
                    if (!name.contains("..")) {
                        if (nextEntry.isDirectory()) {
                            new File(str2 + File.separator + name).mkdirs();
                        } else {
                            File file = new File(str2 + File.separator + name);
                            if (file.exists()) {
                                file.delete();
                            } else {
                                file.getParentFile().mkdirs();
                            }
                            file.createNewFile();
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
                            try {
                                byte[] bArr = new byte[2048];
                                while (true) {
                                    int i = zipInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        bufferedOutputStream2.write(bArr, 0, i);
                                    }
                                }
                                bufferedOutputStream2.flush();
                                bufferedOutputStream2.close();
                                bufferedOutputStream = bufferedOutputStream2;
                            } catch (Exception e2) {
                                e = e2;
                                bufferedOutputStream = bufferedOutputStream2;
                            }
                        }
                    }
                } else {
                    zipInputStream.close();
                    return;
                }
            } catch (Exception e3) {
                e = e3;
            }
            m53181vf(bufferedOutputStream);
            m53181vf(zipInputStream);
            throw e;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53179a(File file) {
        FileInputStream fileInputStream = null;
        if (file == null) {
            m53181vf((Closeable) null);
            return false;
        }
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                byte[] bArr = new byte[6];
                if (fileInputStream2.read(bArr) != 6) {
                    m53181vf(fileInputStream2);
                    return false;
                }
                byte[] bArr2 = {80, 75, 3, 4};
                for (int i = 0; i < 4; i++) {
                    if (bArr2[i] != bArr[i]) {
                        m53181vf(fileInputStream2);
                        return false;
                    }
                }
                byte b = bArr[4];
                if (b == 0 && bArr[5] == 0) {
                    m53181vf(fileInputStream2);
                    return false;
                }
                if (b == 20) {
                    if (bArr[5] == 3) {
                        m53181vf(fileInputStream2);
                        return true;
                    }
                }
                m53181vf(fileInputStream2);
                return false;
            } catch (Throwable unused) {
                fileInputStream = fileInputStream2;
                m53181vf(fileInputStream);
                return false;
            }
        } catch (Throwable unused2) {
        }
    }
}
