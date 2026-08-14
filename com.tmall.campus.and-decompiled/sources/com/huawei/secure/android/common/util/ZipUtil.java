package com.huawei.secure.android.common.util;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class ZipUtil {

    /* JADX INFO: renamed from: A */
    private static final int f53946A = 4096;

    /* JADX INFO: renamed from: B */
    private static final String f53947B = "../";

    /* JADX INFO: renamed from: C */
    private static final String f53948C = "..\\";
    private static final String TAG = "ZipUtil";

    /* JADX INFO: renamed from: y */
    private static final int f53949y = 104857600;

    /* JADX INFO: renamed from: z */
    private static final int f53950z = 100;

    @Deprecated
    public static boolean unZip(String str, String str2, boolean z) throws SecurityCommonException {
        return unZip(str, str2, 104857600L, 100, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        android.util.Log.e(com.huawei.secure.android.common.util.ZipUtil.TAG, "zipPath is a invalid path: " + m57604d(r13));
        r2 = r3;
        r10 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
    
        android.util.Log.e(com.huawei.secure.android.common.util.ZipUtil.TAG, "unzip  over than top size");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e0, code lost:
    
        r2 = 0;
        r10 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0158  */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean unZip(String str, String str2, long j, int i, boolean z) throws Throwable {
        ZipInputStream zipInputStream;
        BufferedOutputStream bufferedOutputStream;
        FileOutputStream fileOutputStream;
        int i2;
        boolean z2;
        FileInputStream fileInputStream;
        int i3;
        int i4;
        FileOutputStream fileOutputStream2;
        ZipEntry nextEntry;
        String strSubstring = str2;
        int i5 = 0;
        if (!m57600a(str, str2, j, i)) {
            return false;
        }
        String str3 = File.separator;
        if (strSubstring.endsWith(str3) && str2.length() > str3.length()) {
            strSubstring = strSubstring.substring(0, str2.length() - str3.length());
        }
        int i6 = 4096;
        byte[] bArr = new byte[4096];
        ArrayList arrayList = new ArrayList();
        FileInputStream fileInputStream2 = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                zipInputStream = new ZipInputStream(new BufferedInputStream(fileInputStream));
                i3 = 0;
                i4 = 1;
                fileOutputStream2 = null;
            } catch (IOException e) {
                e = e;
                i2 = 0;
                zipInputStream = null;
                bufferedOutputStream = null;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                zipInputStream = null;
                bufferedOutputStream = null;
                fileOutputStream = null;
            }
        } catch (IOException e2) {
            e = e2;
            i2 = 0;
            zipInputStream = null;
            bufferedOutputStream = null;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            zipInputStream = null;
            bufferedOutputStream = null;
            fileOutputStream = null;
        }
        while (true) {
            try {
                try {
                    nextEntry = zipInputStream.getNextEntry();
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = fileOutputStream2;
                }
            } catch (IOException e3) {
                e = e3;
                i2 = i5;
            }
            if (nextEntry == null) {
                i2 = i5;
                break;
            }
            String strReplaceAll = nextEntry.getName().replaceAll("\\\\", "/");
            File file = new File(strSubstring, strReplaceAll);
            String strNormalize = Normalizer.normalize(strReplaceAll, Normalizer.Form.NFKC);
            if (m57610h(strNormalize)) {
                break;
            }
            if (z && file.exists() && file.isFile()) {
                m57603c(file);
            }
            if (nextEntry.isDirectory()) {
                m57606e(file);
                arrayList.add(file);
                i2 = i5;
            } else {
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    m57606e(parentFile);
                }
                fileOutputStream = new FileOutputStream(file);
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    while (true) {
                        try {
                            try {
                                int i7 = zipInputStream.read(bArr, i5, i6);
                                if (i7 == -1) {
                                    i2 = i5;
                                    break;
                                }
                                i3 += i7;
                                if (i3 > j) {
                                    try {
                                        break;
                                    } catch (IOException e4) {
                                        e = e4;
                                        fileInputStream2 = fileInputStream;
                                        i2 = 0;
                                    }
                                } else {
                                    bufferedOutputStream.write(bArr, 0, i7);
                                    i5 = 0;
                                    i6 = 4096;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                fileInputStream2 = fileInputStream;
                                m57597a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                                throw th;
                            }
                        } catch (IOException e5) {
                            e = e5;
                            i2 = i5;
                        }
                    }
                    try {
                        arrayList.add(file);
                        bufferedOutputStream.flush();
                        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                        IOUtil.closeSecure((OutputStream) fileOutputStream);
                        bufferedOutputStream2 = bufferedOutputStream;
                        fileOutputStream2 = fileOutputStream;
                    } catch (IOException e6) {
                        e = e6;
                    }
                } catch (IOException e7) {
                    e = e7;
                    i2 = i5;
                    bufferedOutputStream = bufferedOutputStream2;
                } catch (Throwable th5) {
                    th = th5;
                    bufferedOutputStream = bufferedOutputStream2;
                    fileInputStream2 = fileInputStream;
                    m57597a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                    throw th;
                }
            }
            try {
                zipInputStream.closeEntry();
                i5 = i2;
                i6 = 4096;
            } catch (IOException e8) {
                e = e8;
            }
            fileOutputStream = fileOutputStream2;
            bufferedOutputStream = bufferedOutputStream2;
            fileInputStream2 = fileInputStream;
            try {
                LogsUtil.m57574e(TAG, "Unzip IOException : " + e.getMessage());
                m57597a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                z2 = i2;
                if (z2 == 0) {
                    m57601a(arrayList);
                }
                return z2;
            } catch (Throwable th6) {
                th = th6;
                m57597a(fileInputStream2, bufferedOutputStream, zipInputStream, fileOutputStream);
                throw th;
            }
        }
        IOUtil.closeSecure((InputStream) zipInputStream);
        IOUtil.closeSecure((InputStream) fileInputStream);
        m57597a(fileInputStream, bufferedOutputStream2, zipInputStream, fileOutputStream2);
        z2 = i4;
        if (z2 == 0) {
        }
        return z2;
    }

    public static List<File> unZipNew(String str, String str2, boolean z) throws SecurityCommonException {
        return unZipNew(str, str2, 104857600L, 100, z);
    }

    public static List<File> unZipNew(String str, String str2, long j, int i, boolean z) throws SecurityCommonException {
        if (!m57600a(str, str2, j, i)) {
            return null;
        }
        String str3 = File.separator;
        if (str2.endsWith(str3) && str2.length() > str3.length()) {
            str2 = str2.substring(0, str2.length() - str3.length());
        }
        return m57596a(m57608f(str), m57608f(str2), j, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00fe, code lost:
    
        com.huawei.secure.android.common.util.IOUtil.closeSecure(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0101, code lost:
    
        if (r5 != false) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012e  */
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<File> m57596a(File file, File file2, long j, boolean z) throws Throwable {
        ZipFile zipFile;
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        ZipFile zipFile2 = null;
        BufferedInputStream bufferedInputStream = null;
        zipFile2 = null;
        if (file == null || file2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        boolean z3 = true;
        try {
            zipFile = new ZipFile(file);
        } catch (IOException e) {
            e = e;
        } catch (Throwable th) {
            th = th;
            z2 = true;
        }
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            int i = 0;
            while (true) {
                if (!enumerationEntries.hasMoreElements()) {
                    z2 = z3;
                    break;
                }
                try {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    String name = zipEntryNextElement.getName();
                    if (!TextUtils.isEmpty(name)) {
                        String strNormalize = Normalizer.normalize(name, Normalizer.Form.NFKC);
                        if (m57610h(strNormalize)) {
                            Log.e(TAG, "zipPath is a invalid path: " + m57604d(strNormalize));
                            break;
                        }
                        File file3 = new File(file2, strNormalize.replaceAll("\\\\", "/"));
                        if (z && file3.exists() && file3.isFile()) {
                            m57603c(file3);
                        }
                        arrayList.add(file3);
                        if (zipEntryNextElement.isDirectory()) {
                            if (!m57602b(file3)) {
                                IOUtil.closeSecure(zipFile);
                                m57601a(arrayList);
                                return null;
                            }
                        } else {
                            if (!m57598a(file3)) {
                                IOUtil.closeSecure(zipFile);
                                m57601a(arrayList);
                                return null;
                            }
                            try {
                                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(zipFile.getInputStream(zipEntryNextElement));
                                try {
                                    fileOutputStream = new FileOutputStream(file3);
                                    try {
                                        bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                                        try {
                                            byte[] bArr = new byte[1024];
                                            while (true) {
                                                int i2 = bufferedInputStream2.read(bArr);
                                                if (i2 == -1) {
                                                    break;
                                                }
                                                i += i2;
                                                if (i > j) {
                                                    Log.e(TAG, "unzipFileNew: over than top size");
                                                    z3 = false;
                                                    break;
                                                }
                                                bufferedOutputStream.write(bArr, 0, i2);
                                            }
                                            IOUtil.closeSecure((InputStream) bufferedInputStream2);
                                            IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                                            IOUtil.closeSecure((OutputStream) fileOutputStream);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bufferedInputStream = bufferedInputStream2;
                                            IOUtil.closeSecure((InputStream) bufferedInputStream);
                                            IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                                            IOUtil.closeSecure((OutputStream) fileOutputStream);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        bufferedOutputStream = null;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    fileOutputStream = null;
                                    bufferedOutputStream = null;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                fileOutputStream = null;
                                bufferedOutputStream = null;
                            }
                        }
                    }
                } catch (IllegalArgumentException unused) {
                    Log.e(TAG, "entries.nextElement IllegalArgumentException");
                }
            }
        } catch (IOException e2) {
            e = e2;
            zipFile2 = zipFile;
            try {
                Log.e(TAG, "unzip new IOException : " + e.getMessage());
                IOUtil.closeSecure(zipFile2);
                m57601a(arrayList);
                return arrayList;
            } catch (Throwable th6) {
                th = th6;
                IOUtil.closeSecure(zipFile2);
                if (!z2) {
                    m57601a(arrayList);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            z2 = true;
            zipFile2 = zipFile;
            IOUtil.closeSecure(zipFile2);
            if (!z2) {
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m57604d(String str) {
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(File.separator)) == -1) ? str : str.substring(iLastIndexOf + 1);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m57598a(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m57602b(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            Log.e(TAG, "createOrExistsFile IOException ");
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m57607e(String str) {
        if (TextUtils.isEmpty(str) || !m57610h(str)) {
            return;
        }
        Log.e(TAG, "IllegalArgumentException--path is not a standard path");
        throw new IllegalArgumentException("path is not a standard path");
    }

    /* JADX INFO: renamed from: b */
    private static boolean m57602b(File file) {
        return file != null && (!file.exists() ? !file.mkdirs() : !file.isDirectory());
    }

    /* JADX INFO: renamed from: f */
    private static File m57608f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m57609g(str);
    }

    /* JADX INFO: renamed from: g */
    private static File m57609g(String str) {
        m57607e(str);
        return new File(str);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:24:0x0051
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: a */
    private static boolean m57599a(java.lang.String r11, long r12, int r14) {
        /*
            java.lang.String r0 = "close zipFile IOException "
            java.lang.String r1 = "ZipUtil"
            r2 = 0
            r3 = 0
            java.util.zip.ZipFile r4 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            r4.<init>(r11)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            java.util.Enumeration r11 = r4.entries()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L43
            r5 = 0
            r2 = r3
        L12:
            boolean r7 = r11.hasMoreElements()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L43
            r8 = 1
            if (r7 == 0) goto L4c
            java.lang.Object r7 = r11.nextElement()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L43
            java.util.zip.ZipEntry r7 = (java.util.zip.ZipEntry) r7     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L43
            long r9 = r7.getSize()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L43
            long r5 = r5 + r9
            int r2 = r2 + r8
            java.lang.String r8 = r7.getName()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L43
            boolean r8 = m57610h(r8)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L43
            if (r8 != 0) goto L46
            if (r2 >= r14) goto L46
            int r8 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r8 > 0) goto L46
            long r7 = r7.getSize()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L43
            r9 = -1
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L12
            goto L46
        L40:
            r11 = move-exception
            r2 = r4
            goto L76
        L43:
            r11 = move-exception
            r2 = r4
            goto L58
        L46:
            java.lang.String r11 = "File name is invalid or too many files or too big"
            com.huawei.secure.android.common.util.LogsUtil.m57574e(r1, r11)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L43
            goto L4d
        L4c:
            r3 = r8
        L4d:
            r4.close()     // Catch: java.io.IOException -> L51
            goto L75
        L51:
            com.huawei.secure.android.common.util.LogsUtil.m57574e(r1, r0)
            goto L75
        L55:
            r11 = move-exception
            goto L76
        L57:
            r11 = move-exception
        L58:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L55
            r12.<init>()     // Catch: java.lang.Throwable -> L55
            java.lang.String r13 = "not a valid zip file, IOException : "
            r12.append(r13)     // Catch: java.lang.Throwable -> L55
            java.lang.String r11 = r11.getMessage()     // Catch: java.lang.Throwable -> L55
            r12.append(r11)     // Catch: java.lang.Throwable -> L55
            java.lang.String r11 = r12.toString()     // Catch: java.lang.Throwable -> L55
            com.huawei.secure.android.common.util.LogsUtil.m57574e(r1, r11)     // Catch: java.lang.Throwable -> L55
            if (r2 == 0) goto L75
            r2.close()     // Catch: java.io.IOException -> L51
        L75:
            return r3
        L76:
            if (r2 == 0) goto L7f
            r2.close()     // Catch: java.io.IOException -> L7c
            goto L7f
        L7c:
            com.huawei.secure.android.common.util.LogsUtil.m57574e(r1, r0)
        L7f:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.util.ZipUtil.m57599a(java.lang.String, long, int):boolean");
    }

    /* JADX INFO: renamed from: c */
    private static void m57603c(File file) {
        if (file == null) {
            return;
        }
        if (file.isFile()) {
            m57605d(file);
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                m57605d(file);
                return;
            }
            for (File file2 : fileArrListFiles) {
                m57603c(file2);
            }
            m57605d(file);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m57600a(String str, String str2, long j, int i) throws SecurityCommonException {
        if (TextUtils.isEmpty(str) || m57610h(str)) {
            LogsUtil.m57574e(TAG, "zip file is not valid");
            return false;
        }
        if (TextUtils.isEmpty(str2) || m57610h(str2)) {
            LogsUtil.m57574e(TAG, "target directory is not valid");
            return false;
        }
        if (m57599a(str, j, i)) {
            return true;
        }
        LogsUtil.m57574e(TAG, "zip file contains valid chars or too many files");
        throw new SecurityCommonException("unsecure zipfile!");
    }

    /* JADX INFO: renamed from: a */
    private static boolean m57601a(List<File> list) {
        try {
            Iterator<File> it = list.iterator();
            while (it.hasNext()) {
                m57603c(it.next());
            }
            return true;
        } catch (Exception e) {
            LogsUtil.m57574e(TAG, "unzip fail delete file failed" + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m57597a(FileInputStream fileInputStream, BufferedOutputStream bufferedOutputStream, ZipInputStream zipInputStream, FileOutputStream fileOutputStream) {
        IOUtil.closeSecure((InputStream) fileInputStream);
        IOUtil.closeSecure((OutputStream) bufferedOutputStream);
        IOUtil.closeSecure((InputStream) zipInputStream);
        IOUtil.closeSecure((OutputStream) fileOutputStream);
    }

    /* JADX INFO: renamed from: d */
    private static void m57605d(File file) {
        if (file == null || file.delete()) {
            return;
        }
        LogsUtil.m57574e(TAG, "delete file error");
    }

    /* JADX INFO: renamed from: e */
    private static void m57606e(File file) {
        if (file == null || file.exists() || file.mkdirs()) {
            return;
        }
        LogsUtil.m57574e(TAG, "mkdirs error , files exists or IOException.");
    }

    /* JADX INFO: renamed from: h */
    private static boolean m57610h(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.contains(f53947B) || str.contains(f53948C) || str.contains("..") || str.contains("./") || str.contains(".\\.\\") || str.contains("%00");
        }
        Log.e(TAG, "isContainInvalidStr: name is null");
        return true;
    }
}
