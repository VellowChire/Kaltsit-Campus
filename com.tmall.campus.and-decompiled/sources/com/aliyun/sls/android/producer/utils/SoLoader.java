package com.aliyun.sls.android.producer.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public class SoLoader {
    public static SoLoader instance() {
        return new SoLoader();
    }

    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    public void loadLibrary(Context context, String str) throws Throwable {
        try {
            System.loadLibrary(str);
        } catch (UnsatisfiedLinkError unused) {
            if (context == null) {
                return;
            }
            File libraryFile = getLibraryFile(context, str);
            if (!libraryFile.exists()) {
                cleanup(context, str);
            }
            installLibrary(context, str);
            System.load(libraryFile.getAbsolutePath());
        }
    }

    public final void cleanup(Context context, String str) {
        File libraryDir = getLibraryDir(context);
        if (libraryDir.exists()) {
            File libraryFile = getLibraryFile(context, str);
            final String strMapLibraryName = mapLibraryName(str);
            File[] fileArrListFiles = libraryDir.listFiles(new FilenameFilter() { // from class: com.aliyun.sls.android.producer.utils.SoLoader.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str2) {
                    return str2.startsWith(strMapLibraryName);
                }
            });
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (!file.getAbsolutePath().equals(libraryFile.getAbsolutePath())) {
                    file.delete();
                }
            }
        }
    }

    @SuppressLint({"SetWorldReadable", "SetWorldWritable"})
    public final void installLibrary(Context context, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        long jCopy;
        String[] supportABIs = getSupportABIs();
        String strMapLibraryName = mapLibraryName(str);
        File libraryFile = getLibraryFile(context, str);
        ZipFileInEntry zipFileInEntry = getZipFileInEntry(context, supportABIs, strMapLibraryName);
        if (zipFileInEntry == null) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i >= 5) {
                try {
                    zipFileInEntry.zipFile.close();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            try {
                if (libraryFile.exists() || libraryFile.createNewFile()) {
                    InputStream inputStream = null;
                    try {
                        fileOutputStream = new FileOutputStream(libraryFile);
                    } catch (IOException unused2) {
                        fileOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = null;
                    }
                    try {
                        inputStream = zipFileInEntry.zipFile.getInputStream(zipFileInEntry.zipEntry);
                        jCopy = copy(inputStream, fileOutputStream);
                        fileOutputStream.getFD().sync();
                    } catch (IOException unused3) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        if (fileOutputStream != null) {
                        }
                        i = i2;
                    } catch (Throwable th2) {
                        th = th2;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused5) {
                            }
                        }
                        if (fileOutputStream == null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (Throwable unused6) {
                            throw th;
                        }
                    }
                    if (jCopy == libraryFile.length()) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused7) {
                            }
                        }
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused8) {
                        }
                        libraryFile.setReadable(true, false);
                        libraryFile.setExecutable(true, false);
                        libraryFile.setWritable(true, false);
                        return;
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable unused9) {
                        }
                    }
                    fileOutputStream.close();
                }
            } catch (Throwable unused10) {
            }
            i = i2;
        }
    }

    public final long copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                outputStream.write(bArr, 0, i);
                j += (long) i;
            } else {
                outputStream.flush();
                return j;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        r5.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ZipFileInEntry getZipFileInEntry(Context context, String[] strArr, String str) {
        ZipFile zipFile;
        String[] aPKFiles = getAPKFiles(context);
        int length = aPKFiles.length;
        int i = 0;
        while (i < length) {
            String str2 = aPKFiles[i];
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= 5) {
                    zipFile = null;
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i2 = i3;
                }
            }
            if (zipFile == null) {
                return null;
            }
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                if (i4 < 5) {
                    for (String str3 : strArr) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("lib");
                        char c = File.separatorChar;
                        sb.append(c);
                        sb.append(str3);
                        sb.append(c);
                        sb.append(str);
                        ZipEntry entry = zipFile.getEntry(sb.toString());
                        if (entry != null) {
                            return new ZipFileInEntry(zipFile, entry);
                        }
                    }
                    i4 = i5;
                } else {
                    try {
                        break;
                    } catch (IOException unused2) {
                    }
                }
            }
        }
        return null;
        i++;
    }

    public final File getLibraryFile(Context context, String str) {
        return new File(getLibraryDir(context), mapLibraryName(str));
    }

    public final File getLibraryDir(Context context) {
        return context.getDir("libs", 0);
    }

    public final String mapLibraryName(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    public final String[] getSupportABIs() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        if (!TextUtils.isEmpty(str)) {
            return new String[]{Build.CPU_ABI, str};
        }
        return new String[]{Build.CPU_ABI};
    }

    public final String[] getAPKFiles(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null && strArr.length != 0) {
            String[] strArr2 = new String[strArr.length + 1];
            strArr2[0] = applicationInfo.sourceDir;
            System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
            return strArr2;
        }
        return new String[]{applicationInfo.sourceDir};
    }

    public static class ZipFileInEntry {
        public ZipEntry zipEntry;
        public ZipFile zipFile;

        public ZipFileInEntry(ZipFile zipFile, ZipEntry zipEntry) {
            this.zipFile = zipFile;
            this.zipEntry = zipEntry;
        }
    }
}
