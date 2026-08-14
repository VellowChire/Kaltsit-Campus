package com.byazt.p399gv;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: renamed from: com.byazt.gv.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 35, 73})
public class C8068i {
    /* JADX INFO: renamed from: vf */
    public static void m36158vf(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                C8826qa.m41123a("FileUtils", e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static File m36156vf(File file, String str) throws Throwable {
        File file2;
        ZipOutputStream zipOutputStream = null;
        try {
            try {
                file2 = new File(file.getParentFile(), str);
                try {
                    if (file.exists() && file.isDirectory()) {
                        ZipOutputStream zipOutputStream2 = new ZipOutputStream(new FileOutputStream(file2));
                        try {
                            for (File file3 : file.listFiles()) {
                                zipOutputStream2.putNextEntry(new ZipEntry(file3.getName()));
                                m36159vf(zipOutputStream2, file3);
                                zipOutputStream2.closeEntry();
                            }
                            zipOutputStream2.flush();
                            zipOutputStream = zipOutputStream2;
                        } catch (IOException e) {
                            e = e;
                            zipOutputStream = zipOutputStream2;
                            C8826qa.m41123a("FileUtils", e);
                        } catch (Throwable th) {
                            th = th;
                            zipOutputStream = zipOutputStream2;
                            m36158vf(zipOutputStream);
                            throw th;
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (IOException e3) {
                e = e3;
                file2 = null;
            }
            m36158vf(zipOutputStream);
            return file2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m36160vf(String str, File file) throws Throwable {
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                if (!file.exists()) {
                    file.getParentFile().mkdirs();
                    file.createNewFile();
                }
                bufferedWriter = new BufferedWriter(new FileWriter(file));
            } catch (Throwable th) {
                th = th;
            }
        } catch (FileNotFoundException e) {
            e = e;
        } catch (IOException e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(str);
            bufferedWriter.flush();
            m36158vf(bufferedWriter);
            return true;
        } catch (FileNotFoundException e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            C8826qa.m41123a("FileUtils", e);
            m36158vf(bufferedWriter2);
            return false;
        } catch (IOException e4) {
            e = e4;
            bufferedWriter2 = bufferedWriter;
            C8826qa.m41123a("FileUtils", e);
            m36158vf(bufferedWriter2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            m36158vf(bufferedWriter2);
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m36157vf(File file) {
        BufferedReader bufferedReader;
        StringBuilder sb;
        if (file != null && file.exists() && file.isFile()) {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
                try {
                    sb = new StringBuilder();
                } finally {
                }
            } catch (Exception e) {
                C8826qa.m41123a("FileUtils", e);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append(System.lineSeparator());
                C8826qa.m41123a("FileUtils", e);
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - System.lineSeparator().length());
            }
            String strTrim = sb.toString().trim();
            bufferedReader.close();
            return strTrim;
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m36159vf(OutputStream outputStream, File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (FileNotFoundException e) {
            e = e;
        } catch (IOException e2) {
            e = e2;
        }
        try {
            byte[] bArr = new byte[1048576];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i != -1) {
                    outputStream.write(bArr, 0, i);
                } else {
                    m36158vf(fileInputStream);
                    return;
                }
            }
        } catch (FileNotFoundException e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            C8826qa.m41123a("FileUtils", e);
            m36158vf(fileInputStream2);
        } catch (IOException e4) {
            e = e4;
            fileInputStream2 = fileInputStream;
            C8826qa.m41123a("FileUtils", e);
            m36158vf(fileInputStream2);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            m36158vf(fileInputStream2);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m36154a(File file) {
        if (file.isDirectory()) {
            m36155t(file);
        } else {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: t */
    private static void m36155t(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                m36154a(file2);
            }
        }
    }
}
