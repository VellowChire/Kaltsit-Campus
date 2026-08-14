package com.kwad.sdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15320b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* JADX INFO: renamed from: com.kwad.sdk.utils.cg */
/* JADX INFO: loaded from: classes5.dex */
public final class C15614cg {
    public static void zipFile(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        String absolutePath = file.getAbsolutePath();
        if (absolutePath.endsWith(".zip")) {
            return;
        }
        if (zip(file, new File(absolutePath + ".zip"))) {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m71330a(File[] fileArr, File file) {
        if (file == null) {
            return false;
        }
        a aVar = null;
        try {
            byte[] bArr = new byte[4096];
            a aVar2 = new a(new BufferedOutputStream(new FileOutputStream(file, false)));
            for (int i = 0; i <= 0; i++) {
                try {
                    m71329a(aVar2, fileArr[0], null, bArr);
                } catch (Throwable th) {
                    th = th;
                    aVar = aVar2;
                    try {
                        C14994c.m68250e("ZipUtils", "error zip", th);
                        return false;
                    } finally {
                        C15320b.closeQuietly(aVar);
                    }
                }
            }
            aVar2.flush();
            aVar2.closeEntry();
            C15320b.closeQuietly(aVar2);
            return true;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean zip(File file, File file2) {
        return m71330a(new File[]{file}, file2);
    }

    /* JADX INFO: renamed from: a */
    private static void m71329a(ZipOutputStream zipOutputStream, File file, String str, byte[] bArr) throws IOException {
        File[] fileArrListFiles;
        BufferedInputStream bufferedInputStream;
        if (zipOutputStream == null || file == null) {
            C14994c.m68250e("ZipUtils", "", new IOException("(dozip:179) I/O Object got NullPointerException"));
            return;
        }
        if (!file.exists()) {
            C14994c.m68250e("ZipUtils", file.toString(), new FileNotFoundException("(doZip:142)Target File is missing"));
            return;
        }
        String strM71332is = TextUtils.isEmpty(str) ? m71332is(file.getName()) : str + File.separator + m71332is(file.getName());
        if (file.isFile()) {
            BufferedInputStream bufferedInputStream2 = null;
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            } catch (IOException e) {
                e = e;
            }
            try {
                zipOutputStream.putNextEntry(new ZipEntry(strM71332is));
                while (true) {
                    int i = bufferedInputStream.read(bArr, 0, bArr.length);
                    if (-1 != i) {
                        zipOutputStream.write(bArr, 0, i);
                    } else {
                        C15320b.closeQuietly(bufferedInputStream);
                        return;
                    }
                }
            } catch (IOException e2) {
                e = e2;
                bufferedInputStream2 = bufferedInputStream;
                C14994c.m68250e("ZipUtils", "error doZip", e);
                C15320b.closeQuietly(bufferedInputStream2);
                throw e;
            }
        } else {
            if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                m71329a(zipOutputStream, file2, strM71332is, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: is */
    private static String m71332is(String str) {
        return ((!TextUtils.isEmpty(str) || str.length() <= 1) && !TextUtils.isEmpty(str) && str.charAt(0) == '.') ? str.substring(1) : str;
    }

    /* JADX INFO: renamed from: eH */
    public static String m71331eH(Context context) {
        try {
            String str = context.getFilesDir() + File.separator + "ksdsdk_ziptmp";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdir();
            }
            return str;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean unZip(Context context, InputStream inputStream, String str) throws Throwable {
        BufferedInputStream bufferedInputStream;
        ZipInputStream zipInputStream;
        byte[] bArr;
        FileOutputStream fileOutputStream;
        String str2 = "ziptmp_" + str.hashCode();
        String strM71331eH = m71331eH(context);
        if (strM71331eH == null) {
            return false;
        }
        String str3 = strM71331eH + File.separator + str2;
        File file = new File(str3);
        if (!file.exists()) {
            file.mkdirs();
        }
        Closeable closeable = null;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(inputStream);
                try {
                    zipInputStream = new ZipInputStream(bufferedInputStream);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                bArr = new byte[1024];
            } catch (IOException e2) {
                e = e2;
                closeable = zipInputStream;
                C14994c.m68250e("ZipUtils", "error unZip", e);
                C15320b.closeQuietly(closeable);
            } catch (Throwable th2) {
                th = th2;
                closeable = zipInputStream;
                C15320b.closeQuietly(closeable);
                C15320b.closeQuietly(bufferedInputStream);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            bufferedInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = null;
        }
        try {
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    break;
                }
                String name = nextEntry.getName();
                if (!name.contains("../")) {
                    if (nextEntry.isDirectory()) {
                        new File(str3 + File.separator + name).mkdirs();
                    } else {
                        File file2 = new File(str3 + File.separator + name);
                        if (!file2.getParentFile().exists()) {
                            file2.getParentFile().mkdirs();
                        }
                        try {
                            fileOutputStream = new FileOutputStream(file2);
                            while (true) {
                                try {
                                    try {
                                        int i = zipInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        fileOutputStream.write(bArr, 0, i);
                                    } catch (IOException e4) {
                                        e = e4;
                                        C14994c.m68250e("ZipUtils", "error unZip when write", e);
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    closeable = fileOutputStream;
                                    C15320b.closeQuietly(closeable);
                                    throw th;
                                }
                            }
                            fileOutputStream.flush();
                            fileOutputStream.getFD().sync();
                        } catch (IOException e5) {
                            e = e5;
                            fileOutputStream = null;
                        } catch (Throwable th5) {
                            th = th5;
                        }
                        C15320b.closeQuietly(fileOutputStream);
                        zipInputStream.closeEntry();
                    }
                }
                C15320b.closeQuietly(bufferedInputStream);
                C15633u.m71434e(file, new File(str));
                return true;
            }
            C15633u.m71434e(file, new File(str));
            return true;
        } catch (IOException e6) {
            C14994c.printStackTraceOnly(e6);
            return false;
        }
        C15320b.closeQuietly(zipInputStream);
        C15320b.closeQuietly(bufferedInputStream);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.cg$a */
    public static class a extends ZipOutputStream {
        private Map<String, Integer> brI;

        public a(OutputStream outputStream) {
            super(outputStream);
            this.brI = new HashMap();
        }

        @Override // java.util.zip.ZipOutputStream
        public final void putNextEntry(ZipEntry zipEntry) throws IOException {
            ZipEntry zipEntry2;
            Integer numValueOf;
            String name = zipEntry.getName();
            Integer num = this.brI.get(name);
            if (num != null && num.intValue() > 0) {
                zipEntry2 = new ZipEntry(zipEntry.getName().replaceFirst("\\.", "(" + num + ")."));
                numValueOf = Integer.valueOf(num.intValue() + 1);
            } else {
                zipEntry2 = zipEntry;
                numValueOf = 1;
            }
            this.brI.put(name, numValueOf);
            super.putNextEntry(zipEntry2);
        }
    }
}
