package com.smartdigimkt.p1442y4;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: renamed from: com.smartdigimkt.y4.q */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19253q {
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fb A[PHI: r3
  0x00fb: PHI (r3v2 java.io.File) = (r3v1 java.io.File), (r3v1 java.io.File), (r3v7 java.io.File) binds: [B:29:0x0064, B:31:0x006a, B:48:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File m78353a(Context context) {
        File absoluteFile;
        File externalFilesDir;
        if (context == null) {
            return new File("");
        }
        File file = null;
        try {
            externalFilesDir = context.getExternalFilesDir(null);
        } catch (Throwable unused) {
        }
        if (externalFilesDir != null) {
            File file2 = new File(externalFilesDir, UUID.randomUUID() + "");
            if (file2.exists()) {
                file2.delete();
            }
            if (file2.mkdirs()) {
                file2.delete();
                absoluteFile = externalFilesDir.getAbsoluteFile();
            } else {
                absoluteFile = null;
            }
            if (absoluteFile != null) {
                try {
                    String path = absoluteFile.getPath();
                    if (path != null && !path.isEmpty()) {
                        File file3 = new File(absoluteFile, "sdm_adx_rp_files");
                        if (!file3.exists()) {
                            file3.mkdirs();
                        }
                        return file3;
                    }
                    return absoluteFile;
                } catch (Throwable unused2) {
                }
            }
        } else {
            absoluteFile = null;
        }
        if (absoluteFile == null && m78356b(context)) {
            File file4 = new File(Environment.getExternalStorageDirectory().getPath() + File.separator + context.getPackageName());
            StringBuilder sb = new StringBuilder();
            sb.append(UUID.randomUUID());
            sb.append("");
            File file5 = new File(file4, sb.toString());
            if (file5.exists()) {
                file5.delete();
            }
            if (file5.mkdirs()) {
                file5.delete();
                absoluteFile = file4.getAbsoluteFile();
            } else {
                absoluteFile = null;
            }
            long availableBlocks = 0;
            if ("mounted".equals(Environment.getExternalStorageState()) && m78356b(context)) {
                try {
                    StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                    availableBlocks = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
                } catch (Error unused3) {
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (availableBlocks > 31457280) {
            }
        } else {
            file = absoluteFile;
        }
        if (file == null) {
            File filesDir = context.getFilesDir();
            if (filesDir == null) {
                return new File("");
            }
            file = new File(filesDir.getAbsoluteFile().getAbsolutePath());
        }
        String path2 = file.getPath();
        if (path2 == null || path2.isEmpty()) {
            return file;
        }
        File file6 = new File(file, "sdm_adx_rp_files");
        if (!file6.exists()) {
            file6.mkdirs();
        }
        return file6;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m78356b(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", context.getPackageName()) == 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m78357c(File file) throws Throwable {
        IOException e;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    try {
                        file = new StringBuffer();
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                file.append(line + "\n");
                            } catch (IOException e2) {
                                e = e2;
                                try {
                                    e.printStackTrace();
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                        file = file;
                                    }
                                    if (file == 0) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedReader2 = bufferedReader;
                                    bufferedReader = bufferedReader2;
                                    if (bufferedReader != null) {
                                    }
                                    throw th;
                                }
                            }
                        }
                        bufferedReader.close();
                        file = file;
                    } catch (IOException e3) {
                        e = e3;
                        file = 0;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            }
        } catch (IOException e4) {
            e = e4;
            file = 0;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = bufferedReader2;
            if (bufferedReader != null) {
            }
            throw th;
        }
        if (file == 0) {
            return file.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static long m78355b(File file) throws Throwable {
        long jM78352a;
        File[] fileArrListFiles = file.listFiles();
        long j = 0;
        if (fileArrListFiles != null) {
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    jM78352a = m78355b(fileArrListFiles[i]);
                } else {
                    jM78352a = m78352a(fileArrListFiles[i]);
                }
                j = jM78352a + j;
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: a */
    public static long m78352a(File file) throws Throwable {
        FileInputStream fileInputStream;
        long jAvailable = 0;
        FileInputStream fileInputStream2 = null;
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            try {
                if (file.exists()) {
                    fileInputStream = new FileInputStream(file);
                    try {
                        jAvailable = fileInputStream.available();
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        fileInputStream2 = fileInputStream;
                        e.printStackTrace();
                        if (fileInputStream2 != null) {
                            fileInputStream2.close();
                        }
                        return jAvailable;
                    } catch (Throwable th) {
                        th = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } else {
                    file.createNewFile();
                }
            } catch (Exception e4) {
                e = e4;
            }
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            return jAvailable;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m78354a(byte[] bArr, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                if (file.getParentFile() != null && !file.exists()) {
                    file.getParentFile().mkdirs();
                }
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            fileOutputStream.write(bArr);
            try {
                fileOutputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            throw th;
        }
    }
}
