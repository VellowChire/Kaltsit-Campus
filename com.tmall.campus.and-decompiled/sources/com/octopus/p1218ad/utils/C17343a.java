package com.octopus.p1218ad.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.taobao.android.sopatch.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: renamed from: com.octopus.ad.utils.a */
/* JADX INFO: compiled from: LibraryLoader.java */
/* JADX INFO: loaded from: classes6.dex */
public final class C17343a {

    /* JADX INFO: renamed from: a */
    private static final Object f64316a = new Object();

    /* JADX INFO: renamed from: b */
    private static final Map<String, String> f64317b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    private static final Set<String> f64318c = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: renamed from: d */
    private static final Set<String> f64319d = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: renamed from: e */
    private static final ExecutorService f64320e = Executors.newFixedThreadPool(2);

    /* JADX INFO: renamed from: f */
    private static final ExecutorService f64321f = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: com.octopus.ad.utils.a$a */
    /* JADX INFO: compiled from: LibraryLoader.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo74440a(File file);

        /* JADX INFO: renamed from: a */
        void mo74441a(Throwable th);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m75669a(int i) {
        return (i >= 48 && i <= 57) || (i >= 97 && i <= 122) || ((i >= 65 && i <= 90) || i == 46 || i == 95 || i == 45 || i == 43);
    }

    /* JADX INFO: renamed from: com.octopus.ad.utils.a$b */
    /* JADX INFO: compiled from: LibraryLoader.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f64331a;

        /* JADX INFO: renamed from: b */
        public final String f64332b;

        /* JADX INFO: renamed from: c */
        public final String f64333c;

        /* JADX INFO: renamed from: d */
        public final String f64334d;

        /* JADX INFO: renamed from: e */
        public final boolean f64335e;

        public b(String str, String str2, String str3, String str4, boolean z) {
            this.f64331a = str;
            this.f64332b = str2;
            this.f64333c = str3;
            this.f64334d = str4;
            this.f64335e = z;
        }

        /* JADX INFO: renamed from: a */
        public boolean m75725a() {
            if (TextUtils.isEmpty(this.f64331a)) {
                return false;
            }
            if (this.f64335e) {
                return true;
            }
            return (TextUtils.isEmpty(this.f64332b) || TextUtils.isEmpty(this.f64333c) || TextUtils.isEmpty(this.f64334d)) ? false : true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75659a(final Context context, final b bVar, final a aVar) {
        if (context == null) {
            m75680b(aVar, new IllegalArgumentException("context == null"));
            return;
        }
        if (bVar == null || !bVar.m75725a()) {
            m75680b(aVar, new IllegalArgumentException("invalid so config"));
            return;
        }
        final String strM75697d = m75697d(bVar.f64331a);
        if (bVar.f64335e) {
            m75677b(context, strM75697d);
            m75679b(aVar, (File) null);
            return;
        }
        String strM75695d = m75695d();
        if (!strM75695d.equalsIgnoreCase(bVar.f64332b)) {
            m75680b(aVar, new IllegalStateException("abi mismatch, current=" + strM75695d + ", config=" + bVar.f64332b));
            return;
        }
        File file = new File(context.getFilesDir(), "dva_so");
        final File file2 = new File(file, Constants.Stage.DOWNLOAD);
        final File file3 = new File(file, "install/" + bVar.f64332b + "/" + strM75697d);
        final File file4 = new File(file, "staging/" + bVar.f64332b + "/" + strM75697d);
        m75699d(file2);
        m75699d(file3);
        m75699d(file4);
        f64320e.execute(new Runnable() { // from class: com.octopus.ad.utils.a.1
            @Override // java.lang.Runnable
            public void run() {
                final File file5 = new File(file2, strM75697d + "_" + bVar.f64332b + ".pkg");
                try {
                    boolean z = false;
                    if (file5.exists() && file5.isFile()) {
                        try {
                            String strM75689c = C17343a.m75689c(file5);
                            if (bVar.f64334d.equalsIgnoreCase(strM75689c)) {
                                z = true;
                                C17177f.m74451b("DvaSoUpdateDemo", "reuse downloaded package: " + file5.getAbsolutePath());
                            } else {
                                C17177f.m74452c("DvaSoUpdateDemo", "cached package md5 mismatch, redownload. expected=" + bVar.f64334d + ", actual=" + strM75689c);
                            }
                        } catch (Throwable th) {
                            C17177f.m74452c("DvaSoUpdateDemo", "cached package md5 check failed, redownload: " + file5.getAbsolutePath() + "error: " + th);
                        }
                    }
                    if (!z) {
                        C17343a.m75684b(bVar.f64333c, file5);
                    }
                    String strM75689c2 = C17343a.m75689c(file5);
                    if (!bVar.f64334d.equalsIgnoreCase(strM75689c2) && z) {
                        C17177f.m74452c("DvaSoUpdateDemo", "cached package invalid after check, retry download once: " + file5.getAbsolutePath());
                        C17343a.m75684b(bVar.f64333c, file5);
                        strM75689c2 = C17343a.m75689c(file5);
                    }
                    if (bVar.f64334d.equalsIgnoreCase(strM75689c2)) {
                        C17343a.f64321f.execute(new Runnable() { // from class: com.octopus.ad.utils.a.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                File fileM75675b;
                                AnonymousClass1 anonymousClass1;
                                try {
                                    File file6 = file5;
                                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                    fileM75675b = C17343a.m75675b(file6, file4, strM75697d);
                                    anonymousClass1 = AnonymousClass1.this;
                                } finally {
                                    try {
                                    } finally {
                                    }
                                }
                                if (C17343a.m75685b(context, strM75697d, fileM75675b)) {
                                    C17343a.m75679b(aVar, (File) null);
                                } else {
                                    File file7 = file5;
                                    AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                                    File fileM75675b2 = C17343a.m75675b(file7, file3, strM75697d);
                                    AnonymousClass1 anonymousClass14 = AnonymousClass1.this;
                                    C17343a.m75692c(context, strM75697d, fileM75675b2.getAbsolutePath());
                                    AnonymousClass1 anonymousClass15 = AnonymousClass1.this;
                                    C17343a.m75678b(context, strM75697d, false);
                                    if (!C17343a.m75723q(strM75697d)) {
                                        if (C17343a.m75687b(strM75697d, fileM75675b2.getAbsolutePath(), context)) {
                                            C17177f.m74451b("DvaSoUpdateDemo", "load success: " + fileM75675b2.getAbsolutePath());
                                        } else {
                                            C17177f.m74452c("DvaSoUpdateDemo", "updated so installed, but activation failed. fallback to default in current process");
                                        }
                                        C17343a.m75679b(aVar, fileM75675b2);
                                        return;
                                    }
                                    C17177f.m74451b("DvaSoUpdateDemo", "so already loaded in this process, update will take effect next process: " + strM75697d);
                                    C17343a.m75679b(aVar, fileM75675b2);
                                }
                            }
                        });
                        return;
                    }
                    throw new IOException("md5 check failed, expected=" + bVar.f64334d + ", actual=" + strM75689c2);
                } catch (Throwable th2) {
                    C17343a.m75680b(aVar, th2);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static boolean m75668a() {
        return m75670a(m75704f(), "octopus");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m75670a(Context context, String str) {
        String strM75697d = m75697d(str);
        if (context == null) {
            context = m75704f();
        }
        synchronized (f64316a) {
            try {
                if (f64318c.contains(strM75697d)) {
                    return true;
                }
                if (f64319d.contains(strM75697d)) {
                    return false;
                }
                if (m75716j(context, strM75697d)) {
                    C17177f.m74452c("DvaSoUpdateDemo", "detected previous native crash with updated so, force downgrade: " + strM75697d);
                    m75678b(context, strM75697d, true);
                    m75691c(context, strM75697d);
                    m75712h(context, strM75697d);
                }
                if (m75707f(context, strM75697d)) {
                    System.loadLibrary(strM75697d);
                    m75722p(strM75697d);
                    m75698d(context, strM75697d, "default");
                    m75712h(context, strM75697d);
                    C17177f.m74451b("DvaSoUpdateDemo", "force downgrade, load default so: " + strM75697d);
                    return false;
                }
                String str2 = f64317b.get(strM75697d);
                if (m75687b(strM75697d, str2, context)) {
                    return true;
                }
                String strM75696d = m75696d(context, strM75697d);
                if (!TextUtils.equals(str2, strM75696d) && m75687b(strM75697d, strM75696d, context)) {
                    return true;
                }
                System.loadLibrary(strM75697d);
                m75722p(strM75697d);
                m75698d(context, strM75697d, "default");
                m75712h(context, strM75697d);
                C17177f.m74451b("DvaSoUpdateDemo", "load default so: " + strM75697d);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m75677b(Context context, String str) {
        String strM75697d = m75697d(str);
        m75678b(context, strM75697d, true);
        m75703e(new File(context.getFilesDir(), "dva_so"));
        m75691c(context, strM75697d);
        synchronized (f64316a) {
            f64318c.remove(strM75697d);
            f64319d.remove(strM75697d);
        }
        m75712h(context, strM75697d);
        m75698d(context, strM75697d, "default");
        C17177f.m74452c("DvaSoUpdateDemo", "downgrade requested for so: " + strM75697d);
    }

    /* JADX INFO: renamed from: b */
    public static void m75676b() {
        m75666a("octopus");
    }

    /* JADX INFO: renamed from: c */
    public static void m75690c() {
        m75683b("octopus");
    }

    /* JADX INFO: renamed from: a */
    public static void m75666a(String str) {
        Context contextM75704f;
        String strM75697d = m75697d(str);
        if (m75724r(strM75697d) && (contextM75704f = m75704f()) != null) {
            m75693c(contextM75704f, strM75697d, true);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m75683b(String str) {
        Context contextM75704f = m75704f();
        if (contextM75704f == null) {
            return;
        }
        m75712h(contextM75704f, m75697d(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static File m75675b(File file, File file2, String str) throws Exception {
        String lowerCase = file.getName().toLowerCase(Locale.US);
        if (lowerCase.endsWith(".zip") || lowerCase.endsWith(".vsv") || lowerCase.endsWith(".pkg")) {
            m75703e(file2);
            m75665a(file, file2);
            File fileM75657a = m75657a(file2, str);
            if (fileM75657a != null) {
                return fileM75657a;
            }
            throw new IOException("can not find target so: " + str + " in " + file2.getAbsolutePath());
        }
        if (file.getName().endsWith(".so")) {
            m75703e(file2);
            File file3 = new File(file2, file.getName());
            m75682b(file, file3);
            return file3;
        }
        throw new IOException("unsupported package: " + file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: a */
    private static File m75657a(File file, String str) {
        if (file != null && file.exists()) {
            String strM75701e = m75701e(str);
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return null;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    File fileM75657a = m75657a(file2, str);
                    if (fileM75657a != null) {
                        return fileM75657a;
                    }
                } else if (strM75701e.equals(file2.getName())) {
                    return file2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m75684b(String str, File file) throws Throwable {
        HttpURLConnection httpURLConnection;
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() != 200) {
                    throw new IOException("http code=" + httpURLConnection.getResponseCode());
                }
                bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i = bufferedInputStream.read(bArr);
                            if (i != -1) {
                                fileOutputStream2.write(bArr, 0, i);
                            } else {
                                fileOutputStream2.flush();
                                m75664a(fileOutputStream2);
                                m75664a(bufferedInputStream);
                                httpURLConnection.disconnect();
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        m75664a(fileOutputStream);
                        m75664a(bufferedInputStream);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
            bufferedInputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m75665a(File file, File file2) throws Throwable {
        ZipInputStream zipInputStream;
        Closeable closeable = null;
        try {
            zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file)));
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    File file3 = new File(file2, nextEntry.getName());
                    if (nextEntry.isDirectory()) {
                        m75699d(file3);
                    } else {
                        File parentFile = file3.getParentFile();
                        if (parentFile != null) {
                            m75699d(parentFile);
                        }
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file3);
                            while (true) {
                                try {
                                    int i = zipInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, i);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    closeable = fileOutputStream;
                                    m75664a(closeable);
                                    throw th;
                                }
                            }
                            fileOutputStream.flush();
                            m75664a(fileOutputStream);
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    zipInputStream.closeEntry();
                } else {
                    m75664a(zipInputStream);
                    return;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            closeable = zipInputStream;
            m75664a(closeable);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static String m75689c(File file) throws Exception {
        FileInputStream fileInputStream;
        int i;
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i2);
            }
            m75664a(fileInputStream);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            m75664a(fileInputStream2);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m75682b(File file, File file2) throws Throwable {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileOutputStream.flush();
                    m75664a(fileOutputStream);
                    m75664a(fileInputStream);
                    return;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            m75664a(fileOutputStream2);
            m75664a(fileInputStream);
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m75695d() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr != null && strArr.length > 0) {
            return strArr[0];
        }
        return Build.CPU_ABI;
    }

    /* JADX INFO: renamed from: d */
    private static void m75699d(File file) {
        if (file == null) {
            throw new IllegalArgumentException("dir == null");
        }
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            throw new IllegalStateException("not a dir: " + file.getAbsolutePath());
        }
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        throw new IllegalStateException("mkdir failed: " + file.getAbsolutePath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static void m75703e(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            m75706f(file2);
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m75706f(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                m75706f(file2);
            }
        }
        if (file.delete() || !file.exists()) {
            return;
        }
        C17177f.m74452c("DvaSoUpdateDemo", "delete failed: " + file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: a */
    private static void m75664a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m75697d(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("soName is empty");
        }
        if (str.endsWith(".so") && str.length() > 3) {
            str = str.substring(0, str.length() - 3);
        }
        return (!str.startsWith("lib") || str.length() <= 3) ? str : str.substring(3);
    }

    /* JADX INFO: renamed from: e */
    private static String m75701e(String str) {
        return "lib" + m75697d(str) + ".so";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m75685b(Context context, String str, File file) {
        String strM75709g = m75709g(file);
        if (TextUtils.isEmpty(strM75709g)) {
            StringBuilder sb = new StringBuilder();
            sb.append("candidate so version missing, allow update. soFile=");
            sb.append(file == null ? "null" : file.getAbsolutePath());
            C17177f.m74452c("DvaSoUpdateDemo", sb.toString());
            return true;
        }
        String strM75642a = OctUtil.m75641a().m75642a(context, 1010);
        if (TextUtils.isEmpty(strM75642a)) {
            C17177f.m74451b("DvaSoUpdateDemo", "current so version missing, allow update. soName=" + str + ", candidateVersion=" + strM75709g);
            return false;
        }
        if (m75653a(strM75709g, strM75642a) >= 0) {
            return false;
        }
        C17177f.m74451b("DvaSoUpdateDemo", "skip lower version so update. soName=" + str + ", candidateVersion=" + strM75709g + ", currentVersion=" + strM75642a);
        return true;
    }

    /* JADX INFO: renamed from: g */
    private static String m75709g(File file) {
        FileInputStream fileInputStream;
        if (file == null || !file.exists() || !file.isFile()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th) {
            th = th;
            fileInputStream = null;
        }
        try {
            byte[] bytes = "OCTOPUS_SO_VERSION=".getBytes(StandardCharsets.US_ASCII);
            byte[] bArr = new byte[8192];
            StringBuilder sb = new StringBuilder();
            boolean z = false;
            int i = 0;
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 != -1) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = bArr[i3] & 255;
                        if (!z) {
                            int i5 = 1;
                            if (i4 == (bytes[i] & 255)) {
                                i++;
                                if (i == bytes.length) {
                                    sb.setLength(0);
                                    z = true;
                                }
                            } else {
                                if (i4 != (bytes[0] & 255)) {
                                    i5 = 0;
                                }
                                i = i5;
                            }
                        } else {
                            if (!m75669a(i4)) {
                                return m75705f(sb.toString());
                            }
                            if (sb.length() >= 64) {
                                return m75705f(sb.toString());
                            }
                            sb.append((char) i4);
                        }
                    }
                } else if (z) {
                    return m75705f(sb.toString());
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                C17177f.m74452c("DvaSoUpdateDemo", "readSoVersionFromFile failed: " + file.getAbsolutePath() + " error: " + th);
                return null;
            } finally {
                m75664a(fileInputStream);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static String m75705f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strTrim = str.trim();
        if (TextUtils.isEmpty(strTrim) || "unknown".equalsIgnoreCase(strTrim)) {
            return null;
        }
        return strTrim;
    }

    /* JADX INFO: renamed from: a */
    private static int m75653a(String str, String str2) {
        String strM75705f = m75705f(str);
        String strM75705f2 = m75705f(str2);
        int i = 0;
        if (TextUtils.equals(strM75705f, strM75705f2)) {
            return 0;
        }
        if (TextUtils.isEmpty(strM75705f)) {
            return -1;
        }
        if (TextUtils.isEmpty(strM75705f2)) {
            return 1;
        }
        if (m75710g(strM75705f) && m75710g(strM75705f2)) {
            return m75688c(m75711h(strM75705f), m75711h(strM75705f2));
        }
        String[] strArrSplit = strM75705f.split("[^0-9A-Za-z]+");
        String[] strArrSplit2 = strM75705f2.split("[^0-9A-Za-z]+");
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        while (i < iMax) {
            int iM75673b = m75673b(i < strArrSplit.length ? strArrSplit[i] : "0", i < strArrSplit2.length ? strArrSplit2[i] : "0");
            if (iM75673b != 0) {
                return iM75673b;
            }
            i++;
        }
        return strM75705f.compareToIgnoreCase(strM75705f2);
    }

    /* JADX INFO: renamed from: b */
    private static int m75673b(String str, String str2) {
        boolean zM75710g = m75710g(str);
        boolean zM75710g2 = m75710g(str2);
        if (zM75710g && zM75710g2) {
            return m75688c(m75713i(str), m75713i(str2));
        }
        if (zM75710g != zM75710g2) {
            return zM75710g ? 1 : -1;
        }
        return str.compareToIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: g */
    private static boolean m75710g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private static String m75711h(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.length() == 12) {
            return str.substring(0, 10) + "00" + str.substring(10);
        }
        return m75713i(str);
    }

    /* JADX INFO: renamed from: i */
    private static String m75713i(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int i = 0;
        while (i < str.length() - 1 && str.charAt(i) == '0') {
            i++;
        }
        return str.substring(i);
    }

    /* JADX INFO: renamed from: c */
    private static int m75688c(String str, String str2) {
        String strM75713i = m75713i(str);
        String strM75713i2 = m75713i(str2);
        if (strM75713i.length() != strM75713i2.length()) {
            return strM75713i.length() > strM75713i2.length() ? 1 : -1;
        }
        return strM75713i.compareTo(strM75713i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m75687b(String str, String str2, Context context) {
        if (TextUtils.isEmpty(str2) || !m75686b(context, str, str2)) {
            return false;
        }
        File file = new File(str2);
        if (!file.exists() || !file.isFile()) {
            m75691c(context, str);
            return false;
        }
        try {
            System.load(str2);
            m75692c(context, str, str2);
            m75678b(context, str, false);
            m75721o(str);
            m75698d(context, str, C25842a.f78984d);
            C17177f.m74451b("DvaSoUpdateDemo", "load updated so success: " + str2);
            return true;
        } catch (Throwable th) {
            C17177f.m74450a("DvaSoUpdateDemo", "load updated so failed, fallback to default. soPath=" + str2, th);
            m75691c(context, str);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m75686b(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        if (context == null) {
            return true;
        }
        long jM75700e = m75700e(context, str);
        if (jM75700e == -1) {
            C17177f.m74452c("DvaSoUpdateDemo", "updated so host version missing, discard stale cache. soPath=" + str2);
            m75691c(context, str);
            return false;
        }
        long jM75654a = m75654a(context);
        if (jM75654a == -1) {
            return false;
        }
        if (jM75700e == jM75654a) {
            return true;
        }
        C17177f.m74451b("DvaSoUpdateDemo", "host version changed, prefer bundled so. soName=" + str + ", recordedHostVersion=" + jM75700e + ", currentHostVersion=" + jM75654a + ", soPath=" + str2);
        m75691c(context, str);
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static long m75654a(Context context) {
        PackageInfo packageInfoM75655a;
        if (context == null) {
            return -1L;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfoM75655a = m75655a(packageManager, context.getPackageName())) == null) {
                return -1L;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                return packageInfoM75655a.getLongVersionCode();
            }
            return packageInfoM75655a.versionCode;
        } catch (Throwable th) {
            C17177f.m74452c("DvaSoUpdateDemo", "getHostVersionCode failed error: " + th);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    private static PackageInfo m75655a(PackageManager packageManager, String str) throws Exception {
        if (Build.VERSION.SDK_INT < 33) {
            return packageManager.getPackageInfo(str, 0);
        }
        Class<?> cls = Class.forName("android.content.pm.PackageManager$PackageInfoFlags");
        Object objInvoke = PackageManager.class.getMethod("getPackageInfo", String.class, cls).invoke(packageManager, str, cls.getMethod(AtomString.ATOM_of, Long.TYPE).invoke(null, 0L));
        if (objInvoke instanceof PackageInfo) {
            return (PackageInfo) objInvoke;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static SharedPreferences m75674b(Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("dva_so_demo_meta", 0);
    }

    /* JADX INFO: renamed from: j */
    private static String m75715j(String str) {
        return "active_so_path_" + str;
    }

    /* JADX INFO: renamed from: k */
    private static String m75717k(String str) {
        return "active_host_version_" + str;
    }

    /* JADX INFO: renamed from: l */
    private static String m75718l(String str) {
        return "force_downgrade_" + str;
    }

    /* JADX INFO: renamed from: m */
    private static String m75719m(String str) {
        return "last_load_source_" + str;
    }

    /* JADX INFO: renamed from: n */
    private static String m75720n(String str) {
        return "pending_native_call_" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m75692c(Context context, String str, String str2) {
        f64317b.put(str, str2);
        SharedPreferences sharedPreferencesM75674b = m75674b(context);
        if (sharedPreferencesM75674b != null) {
            SharedPreferences.Editor editorPutString = sharedPreferencesM75674b.edit().putString(m75715j(str), str2);
            long jM75654a = m75654a(context);
            if (jM75654a != -1) {
                editorPutString.putLong(m75717k(str), jM75654a);
            } else {
                editorPutString.remove(m75717k(str));
            }
            editorPutString.apply();
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m75691c(Context context, String str) {
        f64317b.remove(str);
        SharedPreferences sharedPreferencesM75674b = m75674b(context);
        if (sharedPreferencesM75674b != null) {
            sharedPreferencesM75674b.edit().remove(m75715j(str)).remove(m75717k(str)).apply();
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m75696d(Context context, String str) {
        Map<String, String> map = f64317b;
        String str2 = map.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        SharedPreferences sharedPreferencesM75674b = m75674b(context);
        if (sharedPreferencesM75674b == null) {
            return null;
        }
        String string = sharedPreferencesM75674b.getString(m75715j(str), null);
        if (!TextUtils.isEmpty(string)) {
            map.put(str, string);
        }
        return string;
    }

    /* JADX INFO: renamed from: e */
    private static long m75700e(Context context, String str) {
        SharedPreferences sharedPreferencesM75674b = m75674b(context);
        if (sharedPreferencesM75674b == null || !sharedPreferencesM75674b.contains(m75717k(str))) {
            return -1L;
        }
        return sharedPreferencesM75674b.getLong(m75717k(str), -1L);
    }

    /* JADX INFO: renamed from: f */
    private static boolean m75707f(Context context, String str) {
        SharedPreferences sharedPreferencesM75674b = m75674b(context);
        return sharedPreferencesM75674b != null && sharedPreferencesM75674b.getBoolean(m75718l(str), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m75678b(Context context, String str, boolean z) {
        SharedPreferences sharedPreferencesM75674b = m75674b(context);
        if (sharedPreferencesM75674b != null) {
            sharedPreferencesM75674b.edit().putBoolean(m75718l(str), z).apply();
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m75698d(Context context, String str, String str2) {
        SharedPreferences sharedPreferencesM75674b = m75674b(context);
        if (sharedPreferencesM75674b != null) {
            sharedPreferencesM75674b.edit().putString(m75719m(str), str2).apply();
        }
    }

    /* JADX INFO: renamed from: g */
    private static String m75708g(Context context, String str) {
        SharedPreferences sharedPreferencesM75674b = m75674b(context);
        if (sharedPreferencesM75674b == null) {
            return null;
        }
        return sharedPreferencesM75674b.getString(m75719m(str), null);
    }

    /* JADX INFO: renamed from: c */
    private static void m75693c(Context context, String str, boolean z) {
        SharedPreferences sharedPreferencesM75674b = m75674b(context);
        if (sharedPreferencesM75674b != null) {
            sharedPreferencesM75674b.edit().putBoolean(m75720n(str), z).apply();
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m75712h(Context context, String str) {
        SharedPreferences sharedPreferencesM75674b = m75674b(context);
        if (sharedPreferencesM75674b != null) {
            sharedPreferencesM75674b.edit().remove(m75720n(str)).apply();
        }
    }

    /* JADX INFO: renamed from: i */
    private static boolean m75714i(Context context, String str) {
        SharedPreferences sharedPreferencesM75674b = m75674b(context);
        return sharedPreferencesM75674b != null && sharedPreferencesM75674b.getBoolean(m75720n(str), false);
    }

    /* JADX INFO: renamed from: o */
    private static void m75721o(String str) {
        f64319d.remove(str);
        f64318c.add(str);
    }

    /* JADX INFO: renamed from: p */
    private static void m75722p(String str) {
        f64318c.remove(str);
        f64319d.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static boolean m75723q(String str) {
        boolean z;
        synchronized (f64316a) {
            try {
                z = f64318c.contains(str) || f64319d.contains(str);
            } finally {
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: r */
    private static boolean m75724r(String str) {
        boolean zContains;
        synchronized (f64316a) {
            zContains = f64318c.contains(str);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m75716j(Context context, String str) {
        return context != null && m75714i(context, str) && C25842a.f78984d.equals(m75708g(context, str));
    }

    /* JADX INFO: renamed from: f */
    private static Context m75704f() {
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke instanceof Context) {
                Context context = (Context) objInvoke;
                Context applicationContext = context.getApplicationContext();
                return applicationContext == null ? context : applicationContext;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m75679b(a aVar, File file) {
        if (aVar == null) {
            return;
        }
        try {
            aVar.mo74440a(file);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m75680b(a aVar, Throwable th) {
        C17177f.m74450a("DvaSoUpdateDemo", "updateAndLoad error", th);
        if (aVar == null) {
            return;
        }
        try {
            aVar.mo74441a(th);
        } catch (Throwable unused) {
        }
    }
}
