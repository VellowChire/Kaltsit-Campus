package com.kuaishou.weapon.p887p0;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.kuaishou.weapon.p887p0.jni.Engine;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.r */
/* JADX INFO: loaded from: classes5.dex */
public class C13007r {

    /* JADX INFO: renamed from: c */
    private static C13007r f54707c;

    /* JADX INFO: renamed from: d */
    private static Application f54708d;

    /* JADX INFO: renamed from: a */
    public boolean f54712a;

    /* JADX INFO: renamed from: e */
    private String f54713e;

    /* JADX INFO: renamed from: f */
    private static Random f54709f = new Random();

    /* JADX INFO: renamed from: g */
    private static Map<String, C13008s> f54710g = new ConcurrentHashMap();

    /* JADX INFO: renamed from: h */
    private static Map<String, C13008s> f54711h = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public static List<Integer> f54706b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static C13007r m58701a(Context context, boolean z) {
        try {
            if (f54707c == null) {
                f54708d = (Application) context.getApplicationContext();
                f54707c = new C13007r();
            }
        } catch (Throwable unused) {
        }
        return f54707c;
    }

    private C13007r() {
    }

    /* JADX INFO: renamed from: a */
    public static C13007r m58700a() {
        return f54707c;
    }

    /* JADX INFO: renamed from: a */
    public boolean m58706a(C13008s c13008s, boolean z) {
        this.f54712a = z;
        this.f54713e = c13008s.f54717d;
        return m58704a(c13008s);
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m58704a(C13008s c13008s) {
        boolean z;
        if (c13008s != null) {
            if (!TextUtils.isEmpty(c13008s.f54718e)) {
                C13008s c13008s2 = f54710g.get(c13008s.f54718e);
                if (c13008s2 != null) {
                    if (c13008s2.f54717d.equals(c13008s.f54717d)) {
                        return true;
                    }
                    m58707a(c13008s2.f54718e);
                }
                try {
                    c13008s.f54719f = f54708d;
                    if (c13008s.f54729p == 1) {
                        try {
                            try {
                                if (TextUtils.isEmpty(c13008s.f54716c) || TextUtils.isEmpty(c13008s.f54718e)) {
                                    throw new RuntimeException("apkPackageName or apkPkgPath is null");
                                }
                                c13008s.f54726m = f54708d.getFilesDir().getCanonicalPath() + C12930bg.f54270j + c13008s.f54714a;
                                String str = c13008s.f54726m + "/dex";
                                String str2 = c13008s.f54726m + "/lib/" + this.f54713e;
                                C12989dl.m58547c(c13008s.f54726m + "/lib");
                                String str3 = str2 + "/" + f54709f.nextInt();
                                m58705e(str);
                                C12989dl.m58541a(str, Boolean.FALSE);
                                m58705e(str3);
                                m58703a(c13008s, str3, str, false);
                                f54711h.put(c13008s.f54716c, c13008s);
                                f54710g.put(c13008s.f54718e, c13008s);
                                z = false;
                            } catch (Throwable unused) {
                                return false;
                            }
                        } catch (Throwable unused2) {
                            m58707a(c13008s.f54718e);
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                    if (c13008s.f54729p != 1 || z) {
                        PackageInfo packageArchiveInfo = c13008s.f54731r;
                        if (packageArchiveInfo == null || TextUtils.isEmpty(packageArchiveInfo.packageName) || TextUtils.isEmpty(packageArchiveInfo.versionName)) {
                            packageArchiveInfo = f54708d.getPackageManager().getPackageArchiveInfo(c13008s.f54718e, 1);
                        }
                        if (TextUtils.isEmpty(packageArchiveInfo.packageName) || !packageArchiveInfo.packageName.startsWith("com.kuaishou.weapon")) {
                            throw new Exception("weapon package name check failed");
                        }
                        if (c13008s.f54729p != 1 && c13008s.f54715b != 1 && !((Boolean) m58699a(c13008s.f54723j, c13008s.f54718e).first).booleanValue()) {
                            return false;
                        }
                        c13008s.f54716c = packageArchiveInfo.packageName;
                        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
                        c13008s.f54728o = applicationInfo.className;
                        c13008s.f54717d = packageArchiveInfo.versionName;
                        c13008s.f54725l = packageArchiveInfo.activities;
                        c13008s.f54730q = applicationInfo.theme;
                        c13008s.f54726m = f54708d.getFilesDir().getCanonicalPath() + C12930bg.f54270j + c13008s.f54714a;
                        String str4 = c13008s.f54726m + "/dex";
                        String str5 = c13008s.f54726m + "/lib/" + this.f54713e;
                        C12989dl.m58547c(c13008s.f54726m + "/lib");
                        String str6 = str5 + "/" + f54709f.nextInt();
                        m58705e(str4);
                        C12989dl.m58541a(str4, Boolean.FALSE);
                        m58705e(str6);
                        m58703a(c13008s, str6, str4, true);
                        f54711h.put(c13008s.f54716c, c13008s);
                        f54710g.put(c13008s.f54718e, c13008s);
                        f54706b.add(Integer.valueOf(c13008s.f54714a));
                    }
                    return true;
                } catch (Throwable unused3) {
                    m58707a(c13008s.f54718e);
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private Pair<Boolean, String> m58699a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return new Pair<>(Boolean.FALSE, "");
        }
        File file = new File(str2);
        if (!C12989dl.m58542a(file)) {
            return new Pair<>(Boolean.FALSE, "");
        }
        String strM58582a = C12994f.m58582a(file);
        if (TextUtils.isEmpty(strM58582a)) {
            return new Pair<>(Boolean.FALSE, "");
        }
        if (!strM58582a.equalsIgnoreCase(str)) {
            return new Pair<>(Boolean.FALSE, strM58582a);
        }
        return new Pair<>(Boolean.TRUE, "");
    }

    /* JADX INFO: renamed from: a */
    public boolean m58707a(String str) {
        C13008s c13008s = f54710g.get(str);
        if (c13008s == null) {
            return false;
        }
        f54710g.remove(str);
        f54711h.remove(c13008s.f54716c);
        C12989dl.m58547c(c13008s.f54726m);
        Application application = f54708d;
        if (application == null) {
            return true;
        }
        C12989dl.m58547c(application.getFileStreamPath(c13008s.f54716c).getAbsolutePath());
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m58709b(String str) {
        C13008s c13008s = f54711h.get(str);
        if (c13008s == null) {
            return false;
        }
        f54710g.remove(c13008s.f54718e);
        f54711h.remove(str);
        C12989dl.m58547c(c13008s.f54726m);
        Application application = f54708d;
        if (application == null) {
            return true;
        }
        C12989dl.m58547c(application.getFileStreamPath(c13008s.f54716c).getAbsolutePath());
        return true;
    }

    /* JADX INFO: renamed from: c */
    public C13008s m58710c(String str) {
        try {
            return f54710g.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public C13008s m58711d(String str) {
        try {
            return f54711h.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m58705e(String str) {
        try {
            File file = new File(str);
            if (file.exists() && !file.isDirectory()) {
                file.delete();
            }
            if (file.exists()) {
                return true;
            }
            file.mkdirs();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public Map<String, C13008s> m58708b() {
        return f54711h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x0251, code lost:
    
        if (r18 != 0) goto L130;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0253 A[PHI: r11 r17 r18 r21 r22
  0x0253: PHI (r11v11 ??) = (r11v8 ??), (r11v9 ??), (r11v12 ??), (r11v16 ??) binds: [B:152:0x02bf, B:172:0x02ff, B:163:0x02e1, B:129:0x0251] A[DONT_GENERATE, DONT_INLINE]
  0x0253: PHI (r17v12 java.io.InputStream) = (r17v9 java.io.InputStream), (r17v10 java.io.InputStream), (r17v13 java.io.InputStream), (r17v20 java.io.InputStream) binds: [B:152:0x02bf, B:172:0x02ff, B:163:0x02e1, B:129:0x0251] A[DONT_GENERATE, DONT_INLINE]
  0x0253: PHI (r18v9 ??) = (r18v6 ??), (r18v7 ??), (r18v10 ??), (r18v14 ??) binds: [B:152:0x02bf, B:172:0x02ff, B:163:0x02e1, B:129:0x0251] A[DONT_GENERATE, DONT_INLINE]
  0x0253: PHI (r21v8 ??) = (r21v4 ??), (r21v5 ??), (r21v9 ??), (r21v19 ??) binds: [B:152:0x02bf, B:172:0x02ff, B:163:0x02e1, B:129:0x0251] A[DONT_GENERATE, DONT_INLINE]
  0x0253: PHI (r22v8 java.lang.String) = (r22v4 java.lang.String), (r22v5 java.lang.String), (r22v9 java.lang.String), (r22v19 java.lang.String) binds: [B:152:0x02bf, B:172:0x02ff, B:163:0x02e1, B:129:0x0251] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0401 A[Catch: all -> 0x0477, TryCatch #15 {all -> 0x0477, blocks: (B:201:0x03e0, B:202:0x03f3, B:204:0x0401, B:206:0x040b, B:210:0x0455, B:211:0x0476, B:208:0x0415), top: B:241:0x03e0, inners: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0477 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0375 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r11v46 */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v20 */
    /* JADX WARN: Type inference failed for: r18v21 */
    /* JADX WARN: Type inference failed for: r18v22 */
    /* JADX WARN: Type inference failed for: r18v23 */
    /* JADX WARN: Type inference failed for: r18v24 */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v26 */
    /* JADX WARN: Type inference failed for: r18v27 */
    /* JADX WARN: Type inference failed for: r18v28 */
    /* JADX WARN: Type inference failed for: r18v29 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v30 */
    /* JADX WARN: Type inference failed for: r18v31 */
    /* JADX WARN: Type inference failed for: r18v32 */
    /* JADX WARN: Type inference failed for: r18v33 */
    /* JADX WARN: Type inference failed for: r18v34 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v15 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v17 */
    /* JADX WARN: Type inference failed for: r21v18 */
    /* JADX WARN: Type inference failed for: r21v19 */
    /* JADX WARN: Type inference failed for: r21v20 */
    /* JADX WARN: Type inference failed for: r21v21 */
    /* JADX WARN: Type inference failed for: r21v22 */
    /* JADX WARN: Type inference failed for: r21v23 */
    /* JADX WARN: Type inference failed for: r21v24 */
    /* JADX WARN: Type inference failed for: r21v27 */
    /* JADX WARN: Type inference failed for: r21v28 */
    /* JADX WARN: Type inference failed for: r21v29 */
    /* JADX WARN: Type inference failed for: r21v31 */
    /* JADX WARN: Type inference failed for: r21v33 */
    /* JADX WARN: Type inference failed for: r21v35 */
    /* JADX WARN: Type inference failed for: r21v36 */
    /* JADX WARN: Type inference failed for: r21v37 */
    /* JADX WARN: Type inference failed for: r21v38 */
    /* JADX WARN: Type inference failed for: r21v39 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v40 */
    /* JADX WARN: Type inference failed for: r21v41 */
    /* JADX WARN: Type inference failed for: r21v42 */
    /* JADX WARN: Type inference failed for: r21v43 */
    /* JADX WARN: Type inference failed for: r21v44 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m58703a(C13008s c13008s, String str, String str2, boolean z) throws Throwable {
        boolean z2;
        ?? r18;
        InputStream inputStream;
        String str3;
        ZipFile zipFile;
        ZipFile zipFile2;
        ZipFile zipFile3;
        Object obj;
        ?? r182;
        Object obj2;
        Object obj3;
        ?? r21;
        String str4;
        String str5;
        String str6;
        ?? r212;
        String str7;
        ?? r213;
        File file;
        String str8;
        String str9;
        String string;
        InputStream inputStream2;
        String str10 = ".so";
        ?? r11 = "armeabi";
        HashSet<String> hashSet = new HashSet<>();
        if (z || TextUtils.isEmpty(c13008s.f54727n)) {
            z2 = true;
        } else {
            File file2 = new File(c13008s.f54727n);
            if (file2.exists() && file2.isFile()) {
                z2 = false;
            }
        }
        String str11 = "";
        String strReplace = !TextUtils.isEmpty(c13008s.f54717d) ? c13008s.f54717d.replace(".", "") : "";
        StringBuilder sb = new StringBuilder();
        if (!z2) {
            sb.append(c13008s.f54727n);
        }
        byte[] bArr = new byte[4096];
        ?? r16 = 0;
        str = null;
        String str12 = null;
        try {
            try {
                try {
                    ZipFile zipFile4 = new ZipFile(c13008s.f54718e);
                    try {
                        Enumeration<? extends ZipEntry> enumerationEntries = zipFile4.entries();
                        inputStream = null;
                        r182 = 0;
                        r11 = r11;
                        while (enumerationEntries.hasMoreElements()) {
                            try {
                                try {
                                    try {
                                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                                        ?? name = zipEntryNextElement.getName();
                                        Enumeration<? extends ZipEntry> enumeration = enumerationEntries;
                                        if (name.contains("../")) {
                                            str7 = str10;
                                            r213 = r11;
                                            str3 = str11;
                                        } else {
                                            if (!name.startsWith("lib/") || zipEntryNextElement.isDirectory()) {
                                                str7 = str10;
                                                r213 = r11;
                                                str3 = str11;
                                                r182 = r182;
                                            } else {
                                                String str13 = Build.CPU_ABI;
                                                try {
                                                    str8 = Build.CPU_ABI2;
                                                } catch (Throwable unused) {
                                                    str8 = null;
                                                }
                                                if (name.contains(str13)) {
                                                    str3 = str11;
                                                } else {
                                                    try {
                                                        if (TextUtils.isEmpty(str8)) {
                                                            str3 = str11;
                                                            str9 = str8;
                                                        } else {
                                                            str3 = str11;
                                                            str9 = str8;
                                                            try {
                                                                if (!name.contains(str9)) {
                                                                }
                                                            } catch (EOFException unused2) {
                                                                r212 = r11;
                                                                r11 = zipFile4;
                                                                r182 = r182;
                                                                r21 = r212;
                                                                m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                                                                if (r11 != 0) {
                                                                }
                                                                if (inputStream != null) {
                                                                }
                                                                if (r182 != 0) {
                                                                }
                                                                str4 = Build.CPU_ABI;
                                                                if (hashSet.contains(str4)) {
                                                                }
                                                                if (TextUtils.isEmpty(str5)) {
                                                                }
                                                                c13008s.f54721h = str5;
                                                                c13008s.f54727n = sb.toString();
                                                                try {
                                                                    String absolutePath = new File(str2, "apkDex").getAbsolutePath();
                                                                    C12989dl.m58547c(absolutePath);
                                                                    m58705e(absolutePath);
                                                                    String strM58538a = C12988dk.m58538a(f54708d);
                                                                    if (TextUtils.isEmpty(c13008s.f54727n)) {
                                                                    }
                                                                } catch (Throwable unused3) {
                                                                    return;
                                                                }
                                                            } catch (FileNotFoundException | ZipException unused4) {
                                                                r212 = r11;
                                                                r11 = zipFile4;
                                                                r182 = r182;
                                                                r21 = r212;
                                                                m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                                                                if (r11 != 0) {
                                                                }
                                                                if (inputStream != null) {
                                                                }
                                                                if (r182 != 0) {
                                                                }
                                                                str4 = Build.CPU_ABI;
                                                                if (hashSet.contains(str4)) {
                                                                }
                                                                if (TextUtils.isEmpty(str5)) {
                                                                }
                                                                c13008s.f54721h = str5;
                                                                c13008s.f54727n = sb.toString();
                                                                String absolutePath2 = new File(str2, "apkDex").getAbsolutePath();
                                                                C12989dl.m58547c(absolutePath2);
                                                                m58705e(absolutePath2);
                                                                String strM58538a2 = C12988dk.m58538a(f54708d);
                                                                if (TextUtils.isEmpty(c13008s.f54727n)) {
                                                                }
                                                            } catch (IOException unused5) {
                                                                r212 = r11;
                                                                r11 = zipFile4;
                                                                r182 = r182;
                                                                r21 = r212;
                                                                m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                                                                if (r11 != 0) {
                                                                }
                                                                if (inputStream != null) {
                                                                }
                                                                if (r182 != 0) {
                                                                }
                                                                str4 = Build.CPU_ABI;
                                                                if (hashSet.contains(str4)) {
                                                                }
                                                                if (TextUtils.isEmpty(str5)) {
                                                                }
                                                                c13008s.f54721h = str5;
                                                                c13008s.f54727n = sb.toString();
                                                                String absolutePath22 = new File(str2, "apkDex").getAbsolutePath();
                                                                C12989dl.m58547c(absolutePath22);
                                                                m58705e(absolutePath22);
                                                                String strM58538a22 = C12988dk.m58538a(f54708d);
                                                                if (TextUtils.isEmpty(c13008s.f54727n)) {
                                                                }
                                                            }
                                                        }
                                                        if (!name.contains(r11) || (!"armeabi-v7a".equalsIgnoreCase(str13) && (TextUtils.isEmpty(str9) || !"armeabi-v7a".equalsIgnoreCase(str9)))) {
                                                            str7 = str10;
                                                            r213 = r11;
                                                        }
                                                    } catch (EOFException unused6) {
                                                        str3 = str11;
                                                    } catch (FileNotFoundException | ZipException unused7) {
                                                        str3 = str11;
                                                    } catch (IOException unused8) {
                                                        str3 = str11;
                                                    }
                                                }
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append(str);
                                                r212 = r11;
                                                try {
                                                    try {
                                                        sb2.append(name.substring(3).replace(str10, strReplace + str10));
                                                        string = sb2.toString();
                                                        String strSubstring = string.substring(0, string.lastIndexOf(47));
                                                        hashSet.add(strSubstring.substring(strSubstring.lastIndexOf(47) + 1));
                                                        m58705e(strSubstring);
                                                        new File(string).delete();
                                                        inputStream2 = zipFile4.getInputStream(zipEntryNextElement);
                                                    } catch (FileNotFoundException | ZipException unused9) {
                                                    }
                                                } catch (EOFException unused10) {
                                                } catch (IOException unused11) {
                                                }
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(string);
                                                    str7 = str10;
                                                    while (true) {
                                                        try {
                                                            int i = inputStream2.read(bArr);
                                                            if (i <= 0) {
                                                                break;
                                                            }
                                                            inputStream = inputStream2;
                                                            try {
                                                                fileOutputStream.write(bArr, 0, i);
                                                                inputStream2 = inputStream;
                                                            } catch (EOFException unused12) {
                                                                r11 = zipFile4;
                                                                r182 = fileOutputStream;
                                                                r21 = r212;
                                                                m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                                                                if (r11 != 0) {
                                                                }
                                                                if (inputStream != null) {
                                                                }
                                                                if (r182 != 0) {
                                                                }
                                                                str4 = Build.CPU_ABI;
                                                                if (hashSet.contains(str4)) {
                                                                }
                                                                if (TextUtils.isEmpty(str5)) {
                                                                }
                                                                c13008s.f54721h = str5;
                                                                c13008s.f54727n = sb.toString();
                                                                String absolutePath222 = new File(str2, "apkDex").getAbsolutePath();
                                                                C12989dl.m58547c(absolutePath222);
                                                                m58705e(absolutePath222);
                                                                String strM58538a222 = C12988dk.m58538a(f54708d);
                                                                if (TextUtils.isEmpty(c13008s.f54727n)) {
                                                                }
                                                            } catch (FileNotFoundException | ZipException unused13) {
                                                                r11 = zipFile4;
                                                                r182 = fileOutputStream;
                                                                r21 = r212;
                                                                m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                                                                if (r11 != 0) {
                                                                }
                                                                if (inputStream != null) {
                                                                }
                                                                if (r182 != 0) {
                                                                }
                                                                str4 = Build.CPU_ABI;
                                                                if (hashSet.contains(str4)) {
                                                                }
                                                                if (TextUtils.isEmpty(str5)) {
                                                                }
                                                                c13008s.f54721h = str5;
                                                                c13008s.f54727n = sb.toString();
                                                                String absolutePath2222 = new File(str2, "apkDex").getAbsolutePath();
                                                                C12989dl.m58547c(absolutePath2222);
                                                                m58705e(absolutePath2222);
                                                                String strM58538a2222 = C12988dk.m58538a(f54708d);
                                                                if (TextUtils.isEmpty(c13008s.f54727n)) {
                                                                }
                                                            } catch (IOException unused14) {
                                                                r11 = zipFile4;
                                                                r182 = fileOutputStream;
                                                                r21 = r212;
                                                                m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                                                                if (r11 != 0) {
                                                                }
                                                                if (inputStream != null) {
                                                                }
                                                                if (r182 != 0) {
                                                                }
                                                                str4 = Build.CPU_ABI;
                                                                if (hashSet.contains(str4)) {
                                                                }
                                                                if (TextUtils.isEmpty(str5)) {
                                                                }
                                                                c13008s.f54721h = str5;
                                                                c13008s.f54727n = sb.toString();
                                                                String absolutePath22222 = new File(str2, "apkDex").getAbsolutePath();
                                                                C12989dl.m58547c(absolutePath22222);
                                                                m58705e(absolutePath22222);
                                                                String strM58538a22222 = C12988dk.m58538a(f54708d);
                                                                if (TextUtils.isEmpty(c13008s.f54727n)) {
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                r16 = zipFile4;
                                                                r18 = fileOutputStream;
                                                                if (r16 != 0) {
                                                                    r16.close();
                                                                }
                                                                if (inputStream != null) {
                                                                    inputStream.close();
                                                                }
                                                                if (r18 != 0) {
                                                                    r18.close();
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (EOFException unused15) {
                                                            inputStream = inputStream2;
                                                        } catch (FileNotFoundException | ZipException unused16) {
                                                            inputStream = inputStream2;
                                                        } catch (IOException unused17) {
                                                            inputStream = inputStream2;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            inputStream = inputStream2;
                                                        }
                                                    }
                                                    inputStream = inputStream2;
                                                    C12989dl.m58541a(string, Boolean.TRUE);
                                                    r182 = fileOutputStream;
                                                    r213 = r212;
                                                } catch (EOFException unused18) {
                                                    inputStream = inputStream2;
                                                    r11 = zipFile4;
                                                    r182 = r182;
                                                    r21 = r212;
                                                    m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                                                    if (r11 != 0) {
                                                    }
                                                    if (inputStream != null) {
                                                    }
                                                    if (r182 != 0) {
                                                    }
                                                    str4 = Build.CPU_ABI;
                                                    if (hashSet.contains(str4)) {
                                                    }
                                                    if (TextUtils.isEmpty(str5)) {
                                                    }
                                                    c13008s.f54721h = str5;
                                                    c13008s.f54727n = sb.toString();
                                                    String absolutePath222222 = new File(str2, "apkDex").getAbsolutePath();
                                                    C12989dl.m58547c(absolutePath222222);
                                                    m58705e(absolutePath222222);
                                                    String strM58538a222222 = C12988dk.m58538a(f54708d);
                                                    if (TextUtils.isEmpty(c13008s.f54727n)) {
                                                    }
                                                } catch (FileNotFoundException | ZipException unused19) {
                                                    inputStream = inputStream2;
                                                    r11 = zipFile4;
                                                    r182 = r182;
                                                    r21 = r212;
                                                    m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                                                    if (r11 != 0) {
                                                    }
                                                    if (inputStream != null) {
                                                    }
                                                    if (r182 != 0) {
                                                    }
                                                    str4 = Build.CPU_ABI;
                                                    if (hashSet.contains(str4)) {
                                                    }
                                                    if (TextUtils.isEmpty(str5)) {
                                                    }
                                                    c13008s.f54721h = str5;
                                                    c13008s.f54727n = sb.toString();
                                                    String absolutePath2222222 = new File(str2, "apkDex").getAbsolutePath();
                                                    C12989dl.m58547c(absolutePath2222222);
                                                    m58705e(absolutePath2222222);
                                                    String strM58538a2222222 = C12988dk.m58538a(f54708d);
                                                    if (TextUtils.isEmpty(c13008s.f54727n)) {
                                                    }
                                                } catch (IOException unused20) {
                                                    inputStream = inputStream2;
                                                    r11 = zipFile4;
                                                    r182 = r182;
                                                    r21 = r212;
                                                    m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                                                    if (r11 != 0) {
                                                    }
                                                    if (inputStream != null) {
                                                    }
                                                    if (r182 != 0) {
                                                    }
                                                    str4 = Build.CPU_ABI;
                                                    if (hashSet.contains(str4)) {
                                                    }
                                                    if (TextUtils.isEmpty(str5)) {
                                                    }
                                                    c13008s.f54721h = str5;
                                                    c13008s.f54727n = sb.toString();
                                                    String absolutePath22222222 = new File(str2, "apkDex").getAbsolutePath();
                                                    C12989dl.m58547c(absolutePath22222222);
                                                    m58705e(absolutePath22222222);
                                                    String strM58538a22222222 = C12988dk.m58538a(f54708d);
                                                    if (TextUtils.isEmpty(c13008s.f54727n)) {
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    inputStream = inputStream2;
                                                    r16 = zipFile4;
                                                    r18 = r182;
                                                    if (r16 != 0) {
                                                    }
                                                    if (inputStream != null) {
                                                    }
                                                    if (r18 != 0) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                            try {
                                                if (name.endsWith(".dex") && !zipEntryNextElement.isDirectory() && z2) {
                                                    String str14 = c13008s.f54726m;
                                                    m58705e(str14);
                                                    file = new File(str14, c13008s.f54714a + "-" + c13008s.f54717d + ".dex");
                                                    try {
                                                        InputStream inputStream3 = zipFile4.getInputStream(zipEntryNextElement);
                                                        try {
                                                            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                                                            while (true) {
                                                                try {
                                                                    int i2 = inputStream3.read(bArr);
                                                                    if (i2 <= 0) {
                                                                        break;
                                                                    }
                                                                    try {
                                                                        fileOutputStream2.write(bArr, 0, i2);
                                                                    } catch (Throwable unused21) {
                                                                        inputStream = inputStream3;
                                                                        r182 = fileOutputStream2;
                                                                        if (file != null && file.exists()) {
                                                                            file.delete();
                                                                        }
                                                                        enumerationEntries = enumeration;
                                                                        r11 = r213;
                                                                        str11 = str3;
                                                                        str10 = str7;
                                                                        r182 = r182;
                                                                    }
                                                                } catch (Throwable unused22) {
                                                                }
                                                            }
                                                            fileOutputStream2.close();
                                                            inputStream3.close();
                                                            sb.append(file.getAbsolutePath());
                                                            C12989dl.m58541a(sb.toString(), Boolean.TRUE);
                                                            inputStream = inputStream3;
                                                            r182 = fileOutputStream2;
                                                        } catch (Throwable unused23) {
                                                            inputStream = inputStream3;
                                                            r182 = r182;
                                                        }
                                                    } catch (Throwable unused24) {
                                                        r182 = r182;
                                                    }
                                                }
                                            } catch (Throwable unused25) {
                                                file = null;
                                                r182 = r182;
                                            }
                                            enumerationEntries = enumeration;
                                            r11 = r213;
                                            str11 = str3;
                                            str10 = str7;
                                            r182 = r182;
                                        }
                                        enumerationEntries = enumeration;
                                        r11 = r213;
                                        str11 = str3;
                                        str10 = str7;
                                        r182 = r182;
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                } catch (FileNotFoundException | ZipException unused26) {
                                    r212 = r11;
                                    str3 = str11;
                                }
                            } catch (EOFException unused27) {
                                r212 = r11;
                                str3 = str11;
                            } catch (IOException unused28) {
                                r212 = r11;
                                str3 = str11;
                            }
                        }
                        r21 = r11;
                        str3 = str11;
                        zipFile4.close();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (EOFException unused29) {
                        obj3 = "armeabi";
                        str3 = "";
                        zipFile3 = zipFile4;
                        inputStream = null;
                        r182 = inputStream;
                        r11 = zipFile3;
                        r21 = obj3;
                        m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                        if (r11 != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (r182 != 0) {
                        }
                        str4 = Build.CPU_ABI;
                        if (hashSet.contains(str4)) {
                        }
                        if (TextUtils.isEmpty(str5)) {
                        }
                        c13008s.f54721h = str5;
                        c13008s.f54727n = sb.toString();
                        String absolutePath222222222 = new File(str2, "apkDex").getAbsolutePath();
                        C12989dl.m58547c(absolutePath222222222);
                        m58705e(absolutePath222222222);
                        String strM58538a222222222 = C12988dk.m58538a(f54708d);
                        if (TextUtils.isEmpty(c13008s.f54727n)) {
                        }
                    } catch (FileNotFoundException | ZipException unused30) {
                        obj2 = "armeabi";
                        str3 = "";
                        zipFile2 = zipFile4;
                        inputStream = null;
                        r182 = inputStream;
                        r11 = zipFile2;
                        r21 = obj2;
                        m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                        if (r11 != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (r182 != 0) {
                        }
                        str4 = Build.CPU_ABI;
                        if (hashSet.contains(str4)) {
                        }
                        if (TextUtils.isEmpty(str5)) {
                        }
                        c13008s.f54721h = str5;
                        c13008s.f54727n = sb.toString();
                        String absolutePath2222222222 = new File(str2, "apkDex").getAbsolutePath();
                        C12989dl.m58547c(absolutePath2222222222);
                        m58705e(absolutePath2222222222);
                        String strM58538a2222222222 = C12988dk.m58538a(f54708d);
                        if (TextUtils.isEmpty(c13008s.f54727n)) {
                        }
                    } catch (IOException unused31) {
                        obj = "armeabi";
                        str3 = "";
                        zipFile = zipFile4;
                        inputStream = null;
                        r182 = inputStream;
                        r11 = zipFile;
                        r21 = obj;
                        m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                        if (r11 != 0) {
                        }
                        if (inputStream != null) {
                        }
                        if (r182 != 0) {
                        }
                        str4 = Build.CPU_ABI;
                        if (hashSet.contains(str4)) {
                        }
                        if (TextUtils.isEmpty(str5)) {
                        }
                        c13008s.f54721h = str5;
                        c13008s.f54727n = sb.toString();
                        String absolutePath22222222222 = new File(str2, "apkDex").getAbsolutePath();
                        C12989dl.m58547c(absolutePath22222222222);
                        m58705e(absolutePath22222222222);
                        String strM58538a22222222222 = C12988dk.m58538a(f54708d);
                        if (TextUtils.isEmpty(c13008s.f54727n)) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        inputStream = null;
                        r182 = 0;
                    }
                } catch (IOException e) {
                    Object obj4 = "armeabi";
                    str3 = "";
                    try {
                        throw new FileNotFoundException(e.getMessage() + "--backupFile not exists");
                    } catch (EOFException unused32) {
                        zipFile3 = null;
                        inputStream = null;
                        obj3 = obj4;
                        r182 = inputStream;
                        r11 = zipFile3;
                        r21 = obj3;
                        m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                        if (r11 != 0) {
                            r11.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (r182 != 0) {
                            r182.close();
                        }
                        str4 = Build.CPU_ABI;
                        if (hashSet.contains(str4)) {
                            String str15 = str + "/" + str4;
                            try {
                                String str16 = Build.CPU_ABI2;
                                if (hashSet.contains(str16)) {
                                    str12 = str + "/" + str16;
                                }
                            } catch (Throwable unused33) {
                            }
                            String str17 = str12;
                            if (str17 != null) {
                                str5 = str15 + SymbolExpUtil.SYMBOL_COLON + str17 + SymbolExpUtil.SYMBOL_COLON + System.getProperty("java.library.path");
                            } else {
                                str5 = str15 + SymbolExpUtil.SYMBOL_COLON + System.getProperty("java.library.path");
                            }
                        } else {
                            try {
                                str6 = Build.CPU_ABI2;
                            } catch (Throwable unused34) {
                            }
                            if (hashSet.contains(str6)) {
                                str5 = str + "/" + str6 + SymbolExpUtil.SYMBOL_COLON + System.getProperty("java.library.path");
                            } else {
                                str5 = str3;
                            }
                        }
                        if (TextUtils.isEmpty(str5)) {
                            ?? r1 = r21;
                            if (("armeabi-v7a".equals(Build.CPU_ABI) && hashSet.contains(r1)) || ("armeabi-v7a".equals(Build.CPU_ABI2) && hashSet.contains(r1))) {
                                str5 = str + "/armeabi:" + System.getProperty("java.library.path");
                            }
                        }
                        c13008s.f54721h = str5;
                        c13008s.f54727n = sb.toString();
                        String absolutePath222222222222 = new File(str2, "apkDex").getAbsolutePath();
                        C12989dl.m58547c(absolutePath222222222222);
                        m58705e(absolutePath222222222222);
                        String strM58538a222222222222 = C12988dk.m58538a(f54708d);
                        if (TextUtils.isEmpty(c13008s.f54727n)) {
                            if (c13008s.f54716c.endsWith("v7") || c13008s.f54716c.endsWith("v8")) {
                                C12990dm.m58548a(getClass().getClassLoader(), new File(str + "/" + strM58538a222222222222));
                                Engine.soPath = str + "/" + strM58538a222222222222;
                                Engine.soVersion = c13008s.f54717d;
                                Engine.getInstance(f54708d);
                            }
                        }
                    } catch (FileNotFoundException | ZipException unused35) {
                        zipFile2 = null;
                        inputStream = null;
                        obj2 = obj4;
                        r182 = inputStream;
                        r11 = zipFile2;
                        r21 = obj2;
                        m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                        if (r11 != 0) {
                            r11.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (r182 != 0) {
                        }
                        str4 = Build.CPU_ABI;
                        if (hashSet.contains(str4)) {
                        }
                        if (TextUtils.isEmpty(str5)) {
                        }
                        c13008s.f54721h = str5;
                        c13008s.f54727n = sb.toString();
                        String absolutePath2222222222222 = new File(str2, "apkDex").getAbsolutePath();
                        C12989dl.m58547c(absolutePath2222222222222);
                        m58705e(absolutePath2222222222222);
                        String strM58538a2222222222222 = C12988dk.m58538a(f54708d);
                        if (TextUtils.isEmpty(c13008s.f54727n)) {
                        }
                    } catch (IOException unused36) {
                        zipFile = null;
                        inputStream = null;
                        obj = obj4;
                        r182 = inputStream;
                        r11 = zipFile;
                        r21 = obj;
                        m58702a(c13008s, str, strReplace, hashSet, bArr, sb, z2);
                        if (r11 != 0) {
                            r11.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (r182 != 0) {
                        }
                        str4 = Build.CPU_ABI;
                        if (hashSet.contains(str4)) {
                        }
                        if (TextUtils.isEmpty(str5)) {
                        }
                        c13008s.f54721h = str5;
                        c13008s.f54727n = sb.toString();
                        String absolutePath22222222222222 = new File(str2, "apkDex").getAbsolutePath();
                        C12989dl.m58547c(absolutePath22222222222222);
                        m58705e(absolutePath22222222222222);
                        String strM58538a22222222222222 = C12988dk.m58538a(f54708d);
                        if (TextUtils.isEmpty(c13008s.f54727n)) {
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                inputStream = null;
                r18 = 0;
            }
        } catch (Throwable th7) {
            th = th7;
            r16 = r11;
            r18 = r182;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0137 A[EDGE_INSN: B:102:0x0137->B:53:0x0137 BREAK  A[LOOP:2: B:77:0x012c->B:52:0x0132], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0132 A[Catch: all -> 0x0156, LOOP:2: B:77:0x012c->B:52:0x0132, LOOP_END, TryCatch #1 {all -> 0x0156, blocks: (B:50:0x012c, B:52:0x0132, B:53:0x0137, B:55:0x0141, B:56:0x0144), top: B:77:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0141 A[Catch: all -> 0x0156, TryCatch #1 {all -> 0x0156, blocks: (B:50:0x012c, B:52:0x0132, B:53:0x0137, B:55:0x0141, B:56:0x0144), top: B:77:0x012c }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m58702a(C13008s c13008s, String str, String str2, HashSet<String> hashSet, byte[] bArr, StringBuilder sb, boolean z) throws Throwable {
        File file;
        FileOutputStream fileOutputStream;
        int i;
        String str3;
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(c13008s.f54718e));
        FileOutputStream fileOutputStream2 = null;
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    break;
                }
                String name = nextEntry.getName();
                if (!name.contains("../")) {
                    if (name.startsWith("lib/") && !nextEntry.isDirectory()) {
                        String str4 = Build.CPU_ABI;
                        try {
                            str3 = Build.CPU_ABI2;
                        } catch (Throwable unused) {
                            str3 = null;
                        }
                        if (!name.contains(str4) && (TextUtils.isEmpty(str3) || !name.contains(str3))) {
                            if (!name.contains("armeabi") || (!"armeabi-v7a".equalsIgnoreCase(str4) && (TextUtils.isEmpty(str3) || !"armeabi-v7a".equalsIgnoreCase(str3)))) {
                            }
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append(name.substring(3).replace(".so", str2 + ".so"));
                        String string = sb2.toString();
                        String strSubstring = string.substring(0, string.lastIndexOf(47));
                        hashSet.add(strSubstring.substring(strSubstring.lastIndexOf(47) + 1));
                        m58705e(strSubstring);
                        File file2 = new File(string);
                        file2.delete();
                        file2.createNewFile();
                        FileOutputStream fileOutputStream3 = new FileOutputStream(string);
                        while (true) {
                            try {
                                int i2 = zipInputStream.read(bArr);
                                if (i2 <= 0) {
                                    break;
                                } else {
                                    fileOutputStream3.write(bArr, 0, i2);
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream2 = fileOutputStream3;
                                zipInputStream.close();
                                if (fileOutputStream2 != null) {
                                    fileOutputStream2.close();
                                }
                                throw th;
                            }
                        }
                        fileOutputStream3.close();
                        C12989dl.m58541a(string, Boolean.TRUE);
                        fileOutputStream2 = fileOutputStream3;
                        if (name.endsWith(".dex")) {
                            String str5 = c13008s.f54726m;
                            m58705e(str5);
                            file = new File(str5, c13008s.f54714a + "-" + c13008s.f54717d + ".dex");
                            file.delete();
                            file.createNewFile();
                            fileOutputStream = new FileOutputStream(file);
                            while (true) {
                                i = zipInputStream.read(bArr);
                                if (i > 0) {
                                }
                                fileOutputStream.write(bArr, 0, i);
                            }
                            fileOutputStream.close();
                            if (sb.length() > 0) {
                            }
                            sb.append(file.getAbsolutePath());
                            C12989dl.m58541a(sb.toString(), Boolean.TRUE);
                            fileOutputStream2 = fileOutputStream;
                        }
                        zipInputStream.closeEntry();
                    } else {
                        try {
                            if (name.endsWith(".dex") && !nextEntry.isDirectory() && z) {
                                String str52 = c13008s.f54726m;
                                m58705e(str52);
                                file = new File(str52, c13008s.f54714a + "-" + c13008s.f54717d + ".dex");
                                try {
                                    file.delete();
                                    file.createNewFile();
                                    fileOutputStream = new FileOutputStream(file);
                                    while (true) {
                                        try {
                                            i = zipInputStream.read(bArr);
                                            if (i > 0) {
                                                break;
                                            } else {
                                                fileOutputStream.write(bArr, 0, i);
                                            }
                                        } catch (Throwable unused2) {
                                            fileOutputStream2 = fileOutputStream;
                                            if (file != null && file.exists()) {
                                                file.delete();
                                            }
                                        }
                                    }
                                    fileOutputStream.close();
                                    if (sb.length() > 0) {
                                        sb.setLength(0);
                                    }
                                    sb.append(file.getAbsolutePath());
                                    C12989dl.m58541a(sb.toString(), Boolean.TRUE);
                                    fileOutputStream2 = fileOutputStream;
                                } catch (Throwable unused3) {
                                }
                            }
                        } catch (Throwable unused4) {
                            file = null;
                        }
                        zipInputStream.closeEntry();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        zipInputStream.close();
        if (fileOutputStream2 != null) {
            fileOutputStream2.close();
        }
    }
}
