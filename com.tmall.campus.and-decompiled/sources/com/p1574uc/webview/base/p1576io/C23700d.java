package com.p1574uc.webview.base.p1576io;

import android.content.Context;
import com.baidu.mobads.sdk.internal.C5741bt;
import com.p1574uc.webview.base.C23687a;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.uc.webview.base.io.d */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23700d {
    /* JADX INFO: renamed from: a */
    public static void m81636a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m81641a(ZipFile zipFile) {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static File m81634a(File file, String str) {
        return m81633a(new File(file, str));
    }

    /* JADX INFO: renamed from: a */
    public static File m81633a(File file) {
        int i = 3;
        while (true) {
            if (file.exists() || file.mkdirs()) {
                break;
            }
            i--;
            if (i <= 0) {
                Log.rInfo(C5741bt.f21335a, String.format("Directory [%s] mkdir failed. (free: %s)", file.getAbsolutePath(), m81650d(file)));
                ErrorCode.MKDIR_FAILED.report();
                break;
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81643a(File file, boolean z) {
        return (z || PathUtils.getFileCoreDex(file).exists()) && PathUtils.getFileCoreLib(PathUtils.getDirCoreLib(file)).exists();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81646b(File file) {
        if (!file.exists()) {
            return false;
        }
        try {
            m81641a(new ZipFile(file));
            return true;
        } catch (Exception unused) {
            m81641a((ZipFile) null);
            return false;
        } catch (Throwable th) {
            m81641a((ZipFile) null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81642a(File file, String str, File file2) {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        if (!file2.exists()) {
            m81633a(file2);
        }
        ZipFile zipFile = null;
        try {
            ZipFile zipFile2 = new ZipFile(file);
            try {
                ZipEntry entry = zipFile2.getEntry(str);
                if (entry != null && !entry.isDirectory()) {
                    File file3 = new File(file2, str);
                    inputStream = zipFile2.getInputStream(entry);
                    try {
                        fileOutputStream = new FileOutputStream(file3);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = inputStream.read(bArr);
                                if (i <= 0) {
                                    boolean zExists = file3.exists();
                                    m81641a(zipFile2);
                                    m81636a(inputStream);
                                    m81636a(fileOutputStream);
                                    return zExists;
                                }
                                fileOutputStream.write(bArr, 0, i);
                            }
                        } catch (Throwable th) {
                            th = th;
                            zipFile = zipFile2;
                            try {
                                Log.m81522w(C5741bt.f21335a, "extrat failed", th);
                                return false;
                            } finally {
                                m81641a(zipFile);
                                m81636a(inputStream);
                                m81636a(fileOutputStream);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                }
                m81641a(zipFile2);
                m81636a((Closeable) null);
                m81636a((Closeable) null);
                return false;
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81637a(String str, File file) {
        m81638a(str, file, false, (ArrayList<File>) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m81638a(String str, File file, boolean z, ArrayList<File> arrayList) {
        if (file.exists()) {
            Log.m81515d(str, "recursiveDelete toDelete:" + file + "\n  onlySubFiles:" + z + "\n  notDeleteFiles:" + arrayList);
            ArrayList arrayList2 = new ArrayList(20);
            File[] fileArrListFiles = (z && file.isDirectory()) ? file.listFiles() : new File[]{file};
            int i = -1;
            do {
                for (File file2 : fileArrListFiles) {
                    if (arrayList == null || !m81644a(arrayList, file2)) {
                        if (file2.isDirectory()) {
                            if (!file2.getName().replace(".", "").replace("/", "").replace(TextNode.PADDING_TEXT, "").isEmpty()) {
                                arrayList2.add(file2);
                            }
                        } else {
                            m81649c(str, file2);
                        }
                    }
                }
                i++;
                fileArrListFiles = i < arrayList2.size() ? ((File) arrayList2.get(i)).listFiles() : null;
                if (fileArrListFiles == null) {
                    break;
                }
            } while (i < 256);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                m81649c(str, (File) arrayList2.get(size));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81644a(ArrayList<File> arrayList, File file) {
        if (file != null && arrayList != null && arrayList.size() != 0) {
            try {
                for (File file2 : arrayList) {
                    if (file2 != null && file.getCanonicalPath().equals(file2.getCanonicalPath())) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                Log.m81522w(C5741bt.f21335a, "containsFile failed", th);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m81635a(Context context) {
        if (context == null) {
            return "context is null";
        }
        StringBuilder sb = new StringBuilder();
        File dirRoot = PathUtils.getDirRoot(context);
        if (dirRoot == null) {
            sb.append(dirRoot.getAbsolutePath() + " get failed");
        } else {
            sb.append(dirRoot.getAbsolutePath());
            sb.append(" (free:");
            sb.append(m81650d(dirRoot));
            sb.append(")");
            m81640a(sb, dirRoot, "  ", true);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m81639a(StringBuilder sb, File file) {
        m81640a(sb, file, "  ", false);
    }

    /* JADX INFO: renamed from: a */
    private static void m81640a(StringBuilder sb, File file, String str, boolean z) {
        try {
            if (!file.exists()) {
                sb.append("\n".concat(String.valueOf(str)));
                sb.append(file.getName());
                sb.append(" [Not Exists]");
                return;
            }
            if (file.isDirectory()) {
                sb.append("\n".concat(String.valueOf(str)));
                sb.append(file.getName());
                sb.append(" [dir]");
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    String str2 = str + "  ";
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            m81640a(sb, file2, str2, z);
                        } else {
                            sb.append("\n".concat(String.valueOf(str2)));
                            sb.append(m81645b(file2, z));
                        }
                    }
                    return;
                }
                return;
            }
            sb.append("\n".concat(String.valueOf(str)));
            sb.append(m81645b(file, z));
        } catch (Throwable th) {
            sb.append("listAllFiles failed:" + Log.m81509a(th));
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m81645b(File file, boolean z) {
        try {
            long length = file.length();
            StringBuilder sb = new StringBuilder();
            sb.append(Log.m81507a(file.lastModified()));
            sb.append(TextNode.PADDING_TEXT);
            sb.append(length);
            sb.append(TextNode.PADDING_TEXT);
            sb.append(file.getName());
            if (z && !file.isDirectory() && length > 0) {
                sb.append(" (");
                C23687a.b bVarM81532b = C23687a.b.m81532b();
                bVarM81532b.f74059b = file;
                sb.append(bVarM81532b.m81535c());
                sb.append(")");
            }
            return sb.toString();
        } catch (Throwable th) {
            return file.getName() + ", failed:" + th.getMessage();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81647b(String str, File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.exists()) {
                return true;
            }
            file.createNewFile();
            Log.m81515d(str, "!!createFile [" + file.getAbsolutePath() + "]");
            return true;
        } catch (Throwable th) {
            Log.m81522w(str, "createFile failed:" + file.getAbsolutePath(), th);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m81649c(String str, File file) {
        if (file == null) {
            return false;
        }
        try {
            if (!file.exists() && !Files.isSymbolicLink(file.toPath())) {
                return true;
            }
            file.delete();
            boolean zExists = file.exists();
            StringBuilder sb = new StringBuilder("!!delete [");
            sb.append(file.getAbsolutePath());
            sb.append("] ");
            sb.append(zExists ? "fail" : AtomString.ATOM_ok);
            Log.m81515d(str, sb.toString());
            return zExists;
        } catch (Throwable th) {
            Log.m81522w(str, "delete failed:" + file.getAbsolutePath(), th);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m81648c(File file) {
        long length = 0;
        try {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    length += file2.isFile() ? file2.length() : m81648c(file2);
                }
            }
        } catch (Throwable unused) {
        }
        return length;
    }

    /* JADX INFO: renamed from: d */
    public static String m81650d(File file) {
        return String.format("%.2f MB", Float.valueOf((file.getFreeSpace() / 1024.0f) / 1024.0f));
    }
}
