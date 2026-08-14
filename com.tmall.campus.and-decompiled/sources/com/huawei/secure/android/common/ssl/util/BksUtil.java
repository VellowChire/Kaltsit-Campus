package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes5.dex */
public class BksUtil {

    /* JADX INFO: renamed from: a */
    private static final String f53890a = "BksUtil";

    /* JADX INFO: renamed from: b */
    private static final String f53891b = "com.huawei.hwid";

    /* JADX INFO: renamed from: c */
    private static final String f53892c = "com.huawei.hwid";

    /* JADX INFO: renamed from: d */
    private static final String f53893d = "com.huawei.hms";

    /* JADX INFO: renamed from: e */
    private static final String f53894e = "com.huawei.hwid.tv";

    /* JADX INFO: renamed from: g */
    private static final String f53896g = "files/hmsrootcas.bks";

    /* JADX INFO: renamed from: h */
    private static final String f53897h = "4.0.2.300";

    /* JADX INFO: renamed from: i */
    private static final String f53898i = "aegis";

    /* JADX INFO: renamed from: j */
    private static final String f53899j = "hmsrootcas.bks";

    /* JADX INFO: renamed from: k */
    private static final long f53900k = 604800000;

    /* JADX INFO: renamed from: l */
    private static final String f53901l = "last_update_time";

    /* JADX INFO: renamed from: m */
    private static final String f53902m = "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05";

    /* JADX INFO: renamed from: n */
    private static final String f53903n = "3517262215D8D3008CBF888750B6418EDC4D562AC33ED6874E0D73ABA667BC3C";

    /* JADX INFO: renamed from: q */
    private static final String f53906q = "";

    /* JADX INFO: renamed from: r */
    private static final String f53907r = "bks_hash";

    /* JADX INFO: renamed from: f */
    private static final Uri f53895f = Uri.parse("content://com.huawei.hwid");

    /* JADX INFO: renamed from: o */
    private static final String f53904o = "E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539";

    /* JADX INFO: renamed from: p */
    private static final String[] f53905p = {"B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05", f53904o};

    private BksUtil() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: a */
    private static void m57495a(InputStream inputStream, Context context) throws Throwable {
        FileOutputStream fileOutputStream;
        if (inputStream == null || context == null) {
            return;
        }
        String strM57493a = m57493a(context);
        if (!new File(strM57493a).exists()) {
            m57492a(strM57493a);
        }
        File file = new File(strM57493a, "hmsrootcas.bks");
        if (file.exists()) {
            file.delete();
        }
        ?? r7 = 0;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                C12777g.m57540c(f53890a, "write output stream ");
                fileOutputStream = new FileOutputStream(file);
                r7 = 2048;
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException unused) {
        }
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int i = inputStream.read(bArr, 0, 2048);
                if (i == -1) {
                    break;
                } else {
                    fileOutputStream.write(bArr, 0, i);
                }
            }
            AbstractC12776f.m57531a((OutputStream) fileOutputStream);
        } catch (IOException unused2) {
            fileOutputStream2 = fileOutputStream;
            C12777g.m57539b(f53890a, " IOException");
            AbstractC12776f.m57531a((OutputStream) fileOutputStream2);
            r7 = fileOutputStream2;
        } catch (Throwable th2) {
            th = th2;
            r7 = fileOutputStream;
            AbstractC12776f.m57531a((OutputStream) r7);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m57496a(int i) {
        return i >= 40002300;
    }

    /* JADX INFO: renamed from: b */
    private static String m57498b(Context context) {
        return m57493a(context) + File.separator + "hmsrootcas.bks";
    }

    /* JADX INFO: renamed from: c */
    private static boolean m57503c(Context context) {
        return new File(m57493a(context) + File.separator + "hmsrootcas.bks").exists();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:21|(2:23|(3:25|26|27))|62|28|66|29|30|64|31|(7:32|(1:34)(1:69)|51|52|53|54|55)|35|68|36|(1:44)(1:41)|45|53|54|55) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c8, code lost:
    
        r7 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c9, code lost:
    
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e4, code lost:
    
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0101, code lost:
    
        com.huawei.secure.android.common.ssl.util.AbstractC12776f.m57530a(r3);
        com.huawei.secure.android.common.ssl.util.AbstractC12776f.m57531a((java.io.OutputStream) r2);
        com.huawei.secure.android.common.ssl.util.AbstractC12776f.m57530a((java.io.InputStream) r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x010a, code lost:
    
        throw r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized InputStream getBksFromTss(Context context) {
        InputStream inputStreamOpenInputStream;
        byte[] bArr;
        try {
            C12777g.m57540c(f53890a, "get bks from tss begin");
            if (context != null) {
                C12773c.m57517a(context);
            }
            Context contextM57516a = C12773c.m57516a();
            ByteArrayInputStream byteArrayInputStream = null;
            if (contextM57516a == null) {
                C12777g.m57539b(f53890a, "context is null");
                return null;
            }
            if (!m57501b(C12778h.m57543a("com.huawei.hwid")) && !m57501b(C12778h.m57543a("com.huawei.hms"))) {
                C12777g.m57539b(f53890a, "hms version code is too low : " + C12778h.m57543a("com.huawei.hwid"));
                return null;
            }
            boolean zM57504c = m57504c(contextM57516a, "com.huawei.hwid");
            ?? byteArrayOutputStream = zM57504c;
            if (!zM57504c) {
                boolean zM57500b = m57500b(contextM57516a, "com.huawei.hms");
                byteArrayOutputStream = zM57500b;
                if (!zM57500b) {
                    C12777g.m57539b(f53890a, "hms sign error");
                    return null;
                }
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    inputStreamOpenInputStream = contextM57516a.getContentResolver().openInputStream(Uri.withAppendedPath(f53895f, f53896g));
                    try {
                        bArr = new byte[1024];
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    inputStreamOpenInputStream = null;
                } catch (Throwable th) {
                    th = th;
                    inputStreamOpenInputStream = null;
                }
                while (true) {
                    int i = inputStreamOpenInputStream.read(bArr);
                    if (i <= -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                    C12777g.m57539b(f53890a, "Get bks from HMS_VERSION_CODE exception : No content provider");
                    AbstractC12776f.m57530a(inputStreamOpenInputStream);
                    AbstractC12776f.m57531a((OutputStream) byteArrayOutputStream);
                    AbstractC12776f.m57530a((InputStream) byteArrayInputStream);
                    return getFilesBksIS(contextM57516a);
                }
                byteArrayOutputStream.flush();
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                String strM57547a = C12779i.m57547a(f53907r, "", contextM57516a);
                String strM57499b = m57499b(byteArrayOutputStream.toByteArray());
                if (m57503c(contextM57516a) && strM57547a.equals(strM57499b)) {
                    C12777g.m57540c(f53890a, "bks not update");
                } else {
                    C12777g.m57540c(f53890a, "update bks and sp");
                    m57495a(byteArrayInputStream2, contextM57516a);
                    C12779i.m57553b(f53907r, strM57499b, contextM57516a);
                }
                AbstractC12776f.m57530a(inputStreamOpenInputStream);
                AbstractC12776f.m57531a((OutputStream) byteArrayOutputStream);
                AbstractC12776f.m57530a((InputStream) byteArrayInputStream2);
                return getFilesBksIS(contextM57516a);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static InputStream getFilesBksIS(Context context) {
        if (!m57503c(context)) {
            return null;
        }
        C12777g.m57540c(f53890a, "getFilesBksIS ");
        try {
            return new FileInputStream(m57498b(context));
        } catch (FileNotFoundException unused) {
            C12777g.m57539b(f53890a, "FileNotFoundExceptio: ");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m57501b(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C12777g.m57540c(f53890a, "hms version code is : " + str);
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = f53897h.split("\\.");
        int length = strArrSplit.length;
        int length2 = strArrSplit2.length;
        int iMax = Math.max(length, length2);
        int i2 = 0;
        while (i2 < iMax) {
            if (i2 < length) {
                try {
                    i = Integer.parseInt(strArrSplit[i2]);
                } catch (Exception e) {
                    C12777g.m57539b(f53890a, " exception : " + e.getMessage());
                    return i2 >= length2;
                }
            } else {
                i = 0;
            }
            int i3 = i2 < length2 ? Integer.parseInt(strArrSplit2[i2]) : 0;
            if (i < i3) {
                return false;
            }
            if (i > i3) {
                return true;
            }
            i2++;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m57504c(Context context, String str) {
        byte[] bArrM57497a = m57497a(context, str);
        for (String str2 : f53905p) {
            if (str2.equalsIgnoreCase(m57502c(bArrM57497a))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private static String m57502c(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        try {
            return m57494a(MessageDigest.getInstance("SHA-256").digest(bArr));
        } catch (NoSuchAlgorithmException e) {
            Log.e(f53890a, "NoSuchAlgorithmException" + e.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m57500b(Context context, String str) {
        return f53904o.equalsIgnoreCase(m57502c(m57497a(context, str)));
    }

    /* JADX INFO: renamed from: a */
    private static int m57492a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        File file = new File(str);
        if (file.exists()) {
            C12777g.m57542e(f53890a, "The directory  has already exists");
            return 1;
        }
        if (file.mkdirs()) {
            C12777g.m57537a(f53890a, "create directory  success");
            return 0;
        }
        C12777g.m57539b(f53890a, "create directory  failed");
        return -1;
    }

    /* JADX INFO: renamed from: b */
    private static String m57499b(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            return m57494a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            C12777g.m57539b(f53890a, "inputstraem exception");
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m57493a(Context context) {
        return context.createDeviceProtectedStorageContext().getFilesDir() + File.separator + f53898i;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m57497a(Context context, String str) {
        PackageInfo packageInfo;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (packageInfo = packageManager.getPackageInfo(str, 64)) != null) {
                    return packageInfo.signatures[0].toByteArray();
                }
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(f53890a, "PackageManager.NameNotFoundException : " + e.getMessage());
            } catch (Exception e2) {
                Log.e(f53890a, "get pm exception : " + e2.getMessage());
            }
            return new byte[0];
        }
        Log.e(f53890a, "packageName is null or context is null");
        return new byte[0];
    }

    /* JADX INFO: renamed from: a */
    private static String m57494a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }
}
