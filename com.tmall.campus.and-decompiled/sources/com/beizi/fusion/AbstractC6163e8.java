package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.util.Set;
import org.json.HTTP;

/* JADX INFO: renamed from: com.beizi.fusion.e8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6163e8 {
    /* JADX INFO: renamed from: a */
    public static File[] m21010a(File file, final long j) {
        if (file != null && file.exists() && file.isDirectory()) {
            return file.listFiles(new FileFilter() { // from class: com.beizi.fusion.e8$$ExternalSyntheticLambda1
                @Override // java.io.FileFilter
                public final boolean accept(File file2) {
                    return AbstractC6163e8.m21007a(j, file2);
                }
            });
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21013b(File file, String str) {
        File[] fileArrM21011a = m21011a(file, str);
        return fileArrM21011a != null && fileArrM21011a.length > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m21007a(long j, File file) {
        return file.lastModified() < j;
    }

    /* JADX INFO: renamed from: b */
    public static String m21012b(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (file.exists() && file.canRead()) {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    String strM20132a = AbstractC6086be.m20132a((InputStream) fileInputStream);
                    AbstractC6086be.m20134a((Closeable) fileInputStream);
                    return strM20132a;
                } catch (IOException e) {
                    e = e;
                    try {
                        AbstractC6556rm.m24193a(e);
                        AbstractC6086be.m20134a((Closeable) fileInputStream);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        fileInputStream = fileInputStream2;
                        AbstractC6086be.m20134a((Closeable) fileInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    AbstractC6086be.m20134a((Closeable) fileInputStream);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = fileInputStream2;
                AbstractC6086be.m20134a((Closeable) fileInputStream);
                throw th;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static File[] m21011a(File file, final String str) {
        if (file == null || !file.exists() || !file.isDirectory() || TextUtils.isEmpty(str)) {
            return null;
        }
        return file.listFiles(new FilenameFilter() { // from class: com.beizi.fusion.e8$$ExternalSyntheticLambda0
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) {
                return AbstractC6163e8.m21009a(str, file2, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m21009a(String str, File file, String str2) {
        return str2.equals(str);
    }

    /* JADX INFO: renamed from: a */
    public static long m21003a(File file) {
        long jM21003a;
        File[] fileArrListFiles = file.listFiles();
        long j = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    jM21003a = file2.length();
                } else if (file2.isDirectory()) {
                    jM21003a = m21003a(file2);
                }
                j += jM21003a;
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: a */
    public static File m21004a(Context context) {
        return context.getFilesDir();
    }

    /* JADX INFO: renamed from: a */
    public static File m21005a(String str) {
        File file = new File(str);
        if (!file.exists()) {
            try {
                file.createNewFile();
                return file;
            } catch (IOException e) {
                AbstractC6556rm.m24193a(e);
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m21008a(String str, long j, String str2) throws Throwable {
        Throwable th;
        Writer writer;
        BufferedWriter bufferedWriter;
        Writer fileWriter;
        Writer writer2 = null;
        try {
            fileWriter = new FileWriter(m21005a(str), true);
            try {
                bufferedWriter = new BufferedWriter(fileWriter);
            } catch (IOException e) {
                e = e;
                bufferedWriter = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
            bufferedWriter = null;
        } catch (Throwable th3) {
            th = th3;
            writer = null;
            fileWriter = writer;
            AbstractC6086be.m20134a(writer2);
            AbstractC6086be.m20134a(fileWriter);
            throw th;
        }
        try {
            bufferedWriter.write(AbstractC6531qo.m24032a(j));
            bufferedWriter.write(HTTP.CRLF);
            bufferedWriter.write("------------------crash----------------------");
            bufferedWriter.write(HTTP.CRLF);
            bufferedWriter.write(str2);
            bufferedWriter.write(HTTP.CRLF);
            bufferedWriter.write("-------------------end-----------------------");
            bufferedWriter.newLine();
            AbstractC6086be.m20134a(bufferedWriter);
            AbstractC6086be.m20134a(fileWriter);
            return true;
        } catch (IOException e3) {
            e = e3;
            writer2 = fileWriter;
            try {
                AbstractC6556rm.m24193a(e);
                AbstractC6086be.m20134a(bufferedWriter);
                AbstractC6086be.m20134a(writer2);
                return false;
            } catch (Throwable th4) {
                th = th4;
                Writer writer3 = writer2;
                writer2 = bufferedWriter;
                writer = writer3;
                fileWriter = writer;
                AbstractC6086be.m20134a(writer2);
                AbstractC6086be.m20134a(fileWriter);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            writer2 = bufferedWriter;
            AbstractC6086be.m20134a(writer2);
            AbstractC6086be.m20134a(fileWriter);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21006a(File file, Set set) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (set == null || !set.contains(name)) {
                try {
                    file2.delete();
                } catch (Throwable th) {
                    AbstractC6556rm.m24193a(th);
                }
            }
        }
    }
}
