package com.kwad.sdk.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15319a;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.crash.utils.C15326h;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.utils.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C15637y {
    public static final BigInteger boS;
    public static final BigInteger boT;
    public static final BigInteger boU;
    public static final BigInteger boV;
    public static final BigInteger boW;
    public static final BigInteger boX;
    public static final char boY;
    public static final BigInteger boZ;
    public static final BigInteger bpa;
    public static final File[] bpb;
    public static final String bpc;
    private static final char bpd;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(1024L);
        boS = bigIntegerValueOf;
        BigInteger bigIntegerMultiply = bigIntegerValueOf.multiply(bigIntegerValueOf);
        boT = bigIntegerMultiply;
        BigInteger bigIntegerMultiply2 = bigIntegerValueOf.multiply(bigIntegerMultiply);
        boU = bigIntegerMultiply2;
        BigInteger bigIntegerMultiply3 = bigIntegerValueOf.multiply(bigIntegerMultiply2);
        boV = bigIntegerMultiply3;
        BigInteger bigIntegerMultiply4 = bigIntegerValueOf.multiply(bigIntegerMultiply3);
        boW = bigIntegerMultiply4;
        boX = bigIntegerValueOf.multiply(bigIntegerMultiply4);
        BigInteger bigIntegerMultiply5 = BigInteger.valueOf(1024L).multiply(BigInteger.valueOf(1152921504606846976L));
        boZ = bigIntegerMultiply5;
        bpa = bigIntegerValueOf.multiply(bigIntegerMultiply5);
        bpb = new File[0];
        bpc = Character.toString('.');
        bpd = File.separatorChar;
        if (m71450UP()) {
            boY = DXTemplateNamePathUtil.DIR;
        } else {
            boY = DinamicTokenizer.TokenESC;
        }
    }

    /* JADX INFO: renamed from: hF */
    public static BufferedInputStream m71472hF(String str) {
        FileInputStream fileInputStream;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || file.isDirectory()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Exception unused) {
            fileInputStream = null;
        }
        if (fileInputStream == null) {
            return null;
        }
        return new BufferedInputStream(fileInputStream);
    }

    /* JADX INFO: renamed from: hG */
    public static boolean m71473hG(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    /* JADX INFO: renamed from: hH */
    public static boolean m71474hH(String str) {
        return !TextUtils.isEmpty(str) && m71444Q(new File(str));
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m71444Q(File file) {
        return file != null && file.exists() && file.length() > 0;
    }

    /* JADX INFO: renamed from: R */
    public static boolean m71445R(File file) {
        return file.exists();
    }

    /* JADX INFO: renamed from: g */
    private static boolean m71470g(File file, File file2) throws Throwable {
        if (file.renameTo(file2)) {
            return true;
        }
        try {
            m71471h(file, file2);
            try {
                file.delete();
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
            return true;
        } catch (Exception e2) {
            C14994c.printStackTraceOnly(e2);
            return false;
        }
    }

    /* JADX INFO: renamed from: S */
    private static FileInputStream m71446S(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            if (!file.canRead()) {
                throw new IOException("File '" + file + "' cannot be read");
            }
            return new FileInputStream(file);
        }
        throw new FileNotFoundException("File '" + file + "' does not exist");
    }

    /* JADX INFO: renamed from: T */
    private static FileOutputStream m71447T(File file) {
        return m71456a(file, false);
    }

    /* JADX INFO: renamed from: a */
    public static FileOutputStream m71456a(File file, boolean z) throws IOException {
        m71449U(file);
        return new FileOutputStream(file, z);
    }

    /* JADX INFO: renamed from: U */
    public static void m71449U(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                throw new IOException("Directory '" + parentFile + "' could not be created");
            }
            file.createNewFile();
            return;
        }
        throw new IOException("Could not find parent directory");
    }

    /* JADX INFO: renamed from: s */
    private static void m71478s(File file) throws IOException {
        if (!file.exists()) {
            C15320b.closeQuietly(m71447T(file));
        }
        if (file.setLastModified(System.currentTimeMillis())) {
            return;
        }
        throw new IOException("Unable to set the last modification time for " + file);
    }

    /* JADX INFO: renamed from: h */
    public static void m71471h(File file, File file2) throws Throwable {
        m71466b(file, file2, true);
    }

    /* JADX INFO: renamed from: b */
    private static void m71466b(File file, File file2, boolean z) throws Throwable {
        C15571az.m71063g(file, "Source");
        C15571az.m71063g(file2, "Destination");
        if (!file.exists()) {
            throw new FileNotFoundException("Source '" + file + "' does not exist");
        }
        if (file.isDirectory()) {
            throw new IOException("Source '" + file + "' exists but is a directory");
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            throw new IOException("Source '" + file + "' and destination '" + file2 + "' are the same");
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
            throw new IOException("Destination '" + parentFile + "' directory cannot be created");
        }
        if (file2.exists() && !file2.canWrite()) {
            throw new IOException("Destination '" + file2 + "' exists but is read-only");
        }
        m71468c(file, file2, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.io.Closeable, java.nio.channels.FileChannel, java.nio.channels.ReadableByteChannel] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable, java.nio.channels.FileChannel] */
    /* JADX INFO: renamed from: c */
    private static void m71468c(File file, File file2, boolean z) throws Throwable {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        ?? channel;
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
        ?? channel2 = 0;
        channel2 = 0;
        channel2 = 0;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    channel = fileInputStream.getChannel();
                } catch (Throwable th) {
                    th = th;
                    channel = 0;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
                channel = fileOutputStream;
                C15320b.closeQuietly((Closeable) channel2);
                C15320b.closeQuietly(fileOutputStream);
                C15320b.closeQuietly((Closeable) channel);
                C15320b.closeQuietly(fileInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
            fileOutputStream = null;
        }
        try {
            channel2 = fileOutputStream.getChannel();
            long size = channel.size();
            long jTransferFrom = 0;
            while (jTransferFrom < size) {
                long j = size - jTransferFrom;
                jTransferFrom += channel2.transferFrom(channel, jTransferFrom, j > 31457280 ? 31457280L : j);
            }
            C15320b.closeQuietly((Closeable) channel2);
            C15320b.closeQuietly(fileOutputStream);
            C15320b.closeQuietly((Closeable) channel);
            C15320b.closeQuietly(fileInputStream);
            if (file.length() == file2.length()) {
                if (z) {
                    file2.setLastModified(file.lastModified());
                }
            } else {
                throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + DXBindingXConstant.SINGLE_QUOTE);
            }
        } catch (Throwable th4) {
            th = th4;
            C15320b.closeQuietly((Closeable) channel2);
            C15320b.closeQuietly(fileOutputStream);
            C15320b.closeQuietly((Closeable) channel);
            C15320b.closeQuietly(fileInputStream);
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m71477i(File file, File file2) throws Throwable {
        m71469d(file, file2, true);
    }

    /* JADX INFO: renamed from: d */
    private static void m71469d(File file, File file2, boolean z) throws Throwable {
        m71459a(file, file2, (FileFilter) null, true);
    }

    /* JADX INFO: renamed from: a */
    private static void m71459a(File file, File file2, FileFilter fileFilter, boolean z) throws Throwable {
        ArrayList arrayList;
        File[] fileArrListFiles;
        C15571az.m71063g(file, "Source");
        C15571az.m71063g(file2, "Destination");
        if (!file.exists()) {
            throw new FileNotFoundException("Source '" + file + "' does not exist");
        }
        if (!file.isDirectory()) {
            throw new IOException("Source '" + file + "' exists but is not a directory");
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            throw new IOException("Source '" + file + "' and destination '" + file2 + "' are the same");
        }
        if (!file2.getCanonicalPath().startsWith(file.getCanonicalPath()) || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(fileArrListFiles.length);
            for (File file3 : fileArrListFiles) {
                arrayList.add(new File(file2, file3.getName()).getCanonicalPath());
            }
        }
        m71460a(file, file2, null, z, arrayList);
    }

    /* JADX INFO: renamed from: a */
    private static void m71460a(File file, File file2, FileFilter fileFilter, boolean z, List<String> list) throws Throwable {
        File[] fileArrListFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
        if (fileArrListFiles == null) {
            throw new IOException("Failed to list contents of " + file);
        }
        if (file2.exists()) {
            if (!file2.isDirectory()) {
                throw new IOException("Destination '" + file2 + "' exists but is not a directory");
            }
        } else if (!file2.mkdirs() && !file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' directory cannot be created");
        }
        if (!file2.canWrite()) {
            throw new IOException("Destination '" + file2 + "' cannot be written to");
        }
        for (File file3 : fileArrListFiles) {
            File file4 = new File(file2, file3.getName());
            if (list == null || !list.contains(file3.getCanonicalPath())) {
                if (file3.isDirectory()) {
                    m71460a(file3, file4, fileFilter, z, list);
                } else {
                    m71468c(file3, file4, z);
                }
            }
        }
        if (z) {
            file2.setLastModified(file.lastModified());
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m71467b(InputStream inputStream, File file) throws Throwable {
        FileOutputStream fileOutputStreamM71447T;
        try {
            fileOutputStreamM71447T = m71447T(file);
        } catch (Throwable th) {
            th = th;
            fileOutputStreamM71447T = null;
        }
        try {
            C15326h.m69885e(inputStream, fileOutputStreamM71447T);
            C15320b.closeQuietly(fileOutputStreamM71447T);
            C15320b.closeQuietly(inputStream);
        } catch (Throwable th2) {
            th = th2;
            C15320b.closeQuietly(fileOutputStreamM71447T);
            C15320b.closeQuietly(inputStream);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71458a(Context context, String str, File file) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Asset path is empty.");
        }
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            m71467b(inputStreamOpen, file);
        } finally {
            C15320b.closeQuietly(inputStreamOpen);
        }
    }

    /* JADX INFO: renamed from: M */
    private static void m71442M(File file) throws IOException {
        if (file.exists()) {
            if (!m71464ac(file)) {
                m71443N(file);
            }
            if (file.delete()) {
                return;
            }
            throw new IOException("Unable to delete directory " + file + ".");
        }
    }

    public static boolean delete(String str) {
        return m71451V(new File(str));
    }

    /* JADX INFO: renamed from: V */
    public static boolean m71451V(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.isDirectory()) {
                m71443N(file);
            }
        } catch (Exception unused) {
        }
        try {
            return file.delete();
        } catch (Exception unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: W */
    public static boolean m71452W(File file) {
        return m71451V(file);
    }

    /* JADX INFO: renamed from: N */
    public static void m71443N(File file) throws IOException {
        if (!file.exists()) {
            throw new IllegalArgumentException(file + " does not exist");
        }
        if (!file.isDirectory()) {
            throw new IllegalArgumentException(file + " is not a directory");
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("Failed to list contents of " + file);
        }
        IOException e = null;
        for (File file2 : fileArrListFiles) {
            try {
                m71455Z(file2);
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (e != null) {
            throw e;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m71457a(File file, Charset charset) throws Throwable {
        FileInputStream fileInputStreamM71446S;
        try {
            fileInputStreamM71446S = m71446S(file);
            try {
                String strM69877a = C15326h.m69877a(fileInputStreamM71446S, C15319a.m69820a(charset));
                C15320b.closeQuietly(fileInputStreamM71446S);
                return strM69877a;
            } catch (Throwable th) {
                th = th;
                C15320b.closeQuietly(fileInputStreamM71446S);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStreamM71446S = null;
        }
    }

    /* JADX INFO: renamed from: X */
    public static byte[] m71453X(File file) {
        return m71454Y(file).getBytes();
    }

    /* JADX INFO: renamed from: Y */
    public static String m71454Y(File file) {
        return m71457a(file, Charset.defaultCharset());
    }

    /* JADX INFO: renamed from: a */
    public static void m71461a(File file, String str, Charset charset, boolean z) throws Throwable {
        FileOutputStream fileOutputStreamM71456a;
        try {
            fileOutputStreamM71456a = m71456a(file, false);
            try {
                C15326h.m69880a(str, fileOutputStreamM71456a, charset);
                C15320b.closeQuietly(fileOutputStreamM71456a);
            } catch (Throwable th) {
                th = th;
                C15320b.closeQuietly(fileOutputStreamM71456a);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStreamM71456a = null;
        }
    }

    /* JADX INFO: renamed from: Z */
    private static void m71455Z(File file) throws IOException {
        if (file.isDirectory()) {
            m71442M(file);
            return;
        }
        boolean zExists = file.exists();
        if (file.delete()) {
            return;
        }
        if (!zExists) {
            throw new FileNotFoundException("File does not exist: " + file);
        }
        throw new IOException("Unable to delete file: " + file);
    }

    /* JADX INFO: renamed from: aa */
    public static void m71462aa(File file) throws IOException {
        if (file == null) {
            throw new IOException("Dir is null.");
        }
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!m71451V(file)) {
                throw new IOException("Fail to delete existing file, file = " + file.getAbsolutePath());
            }
            file.mkdir();
        } else {
            file.mkdirs();
        }
        if (file.exists() && file.isDirectory()) {
            return;
        }
        throw new IOException("Fail to create dir, dir = " + file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: ab */
    public static void m71463ab(File file) throws IOException {
        m71451V(file);
        m71478s(file);
        if (!file.exists()) {
            throw new IOException("Create file fail");
        }
    }

    /* JADX INFO: renamed from: ac */
    private static boolean m71464ac(File file) {
        C15571az.checkNotNull(file);
        if (m71450UP()) {
            return false;
        }
        if (file.getParent() != null) {
            file = new File(file.getParentFile().getCanonicalFile(), file.getName());
        }
        return !file.getCanonicalFile().equals(file.getAbsoluteFile());
    }

    /* JADX INFO: renamed from: UP */
    private static boolean m71450UP() {
        return bpd == '\\';
    }

    /* JADX INFO: renamed from: hI */
    private static int m71475hI(String str) {
        if (str == null) {
            return -1;
        }
        return Math.max(str.lastIndexOf(47), str.lastIndexOf(92));
    }

    /* JADX INFO: renamed from: hJ */
    private static int m71476hJ(String str) {
        int iLastIndexOf;
        if (str != null && m71475hI(str) <= (iLastIndexOf = str.lastIndexOf(46))) {
            return iLastIndexOf;
        }
        return -1;
    }

    public static String getExtension(String str) {
        if (str == null) {
            return null;
        }
        int iM71476hJ = m71476hJ(str);
        if (iM71476hJ == -1) {
            return "";
        }
        return str.substring(iM71476hJ + 1);
    }

    public static void deleteContents(@NonNull File file) {
        File[] fileArrListFiles;
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    deleteContents(file2);
                }
                file2.delete();
            }
        }
    }

    /* JADX INFO: renamed from: ad */
    public static boolean m71465ad(File file) throws Throwable {
        File file2 = new File(file.getAbsolutePath() + System.currentTimeMillis());
        m71470g(file, file2);
        return m71451V(file2);
    }

    /* JADX INFO: renamed from: T */
    public static String m71448T(@NonNull Context context, String str) {
        return "/data/data/" + context.getPackageName() + "/" + str + "/";
    }
}
