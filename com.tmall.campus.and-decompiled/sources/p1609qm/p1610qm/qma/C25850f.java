package p1609qm.p1610qm.qma;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import com.byazt.p545nl.PluginConstants;
import com.qumeng.advlib.common.C17418e;
import com.qumeng.advlib.common.C17419f;
import com.qumeng.advlib.core.QMConfig;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.login4android.qrcode.data.QrCodeData;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONObject;
import p1609qm.p1610qm.p1611qm.p1612qm.C25843a;

/* JADX INFO: renamed from: qm.qm.qma.f */
/* JADX INFO: loaded from: classes9.dex */
public class C25850f {

    /* JADX INFO: renamed from: a */
    private static final int f79014a = 0;

    /* JADX INFO: renamed from: b */
    private static final int f79015b = 1;

    /* JADX INFO: renamed from: c */
    private static String f79016c = null;

    /* JADX INFO: renamed from: d */
    private static final String f79017d = "temp_";

    /* JADX INFO: renamed from: qm.qm.qma.f$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ QMConfig f79018a;

        public a(QMConfig qMConfig) {
            this.f79018a = qMConfig;
        }

        @Override // java.lang.Runnable
        public void run() {
            C25850f.this.m86843a(this.f79018a);
            C17418e.m76352a(this, QrCodeData.QR_CODE_VALID_PERIOD);
        }
    }

    /* JADX INFO: renamed from: qm.qm.qma.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static C25850f f79020a = new C25850f(null);

        private b() {
        }
    }

    public /* synthetic */ C25850f(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static C25850f m86837a() {
        return b.f79020a;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m86842c(@NonNull File file) throws Throwable {
        ZipFile zipFile;
        try {
            zipFile = new ZipFile(file);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                boolean z = false;
                boolean z2 = false;
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    if (zipEntryNextElement.getName().equals("androidx.temp")) {
                        z = true;
                    } else if (zipEntryNextElement.getName().equals("android.temp")) {
                        z2 = true;
                    }
                    if (!z || !z2) {
                    }
                }
                try {
                    zipFile.close();
                } catch (IOException unused) {
                }
                boolean zM76366a = C17419f.m76366a();
                return zM76366a == z || (zM76366a ^ true) == z2;
            } catch (Throwable th) {
                th = th;
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            zipFile = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m86844b(QMConfig qMConfig) {
        C17418e.m76351a(new a(qMConfig));
    }

    private C25850f() {
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m86843a(QMConfig qMConfig) {
        String message;
        String name;
        String str;
        JSONObject jSONObjectM86836a;
        JSONObject jSONObject;
        int i;
        Context context = qMConfig.getContext();
        String str2 = null;
        try {
            jSONObjectM86836a = m86836a(context, qMConfig);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                try {
                    message = th.getMessage();
                } catch (Throwable th2) {
                    th = th2;
                    message = null;
                }
            } catch (Throwable th3) {
                th = th3;
                message = null;
            }
            try {
                name = th.getClass().getName();
                str2 = name;
            } catch (Throwable th4) {
                th = th4;
                try {
                    th.printStackTrace();
                } catch (Throwable th5) {
                    th = th5;
                    th.printStackTrace();
                    try {
                        message = th.getMessage();
                        name = th.getClass().getName();
                        str2 = name;
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                        str = str2;
                        str2 = message;
                        if (str2 != null) {
                        }
                    }
                    str = str2;
                    str2 = message;
                    if (str2 != null) {
                        return;
                    } else {
                        return;
                    }
                }
                str = str2;
                str2 = message;
                if (str2 != null) {
                }
            }
            str = str2;
            str2 = message;
        }
        if (jSONObjectM86836a == null) {
            return;
        }
        String strM76362a = C17419f.m76362a(C25852h.m86872f(), jSONObjectM86836a.toString());
        if (TextUtils.isEmpty(strM76362a) || (i = (jSONObject = new JSONObject(strM76362a)).getInt("action")) == 0) {
            return;
        }
        if (i != 1) {
            str = null;
            if (str2 != null || str == null) {
                return;
            }
            try {
                HashMap map = new HashMap();
                map.put("iclicashsid", "baadfaad");
                map.put("os", MUSConfig.ANDROID);
                map.put("v", URLEncoder.encode(Build.VERSION.RELEASE, "UTF-8"));
                map.put("op1", URLEncoder.encode(str2, "UTF-8"));
                map.put("op2", URLEncoder.encode(Build.BRAND, "UTF-8"));
                map.put("op3", URLEncoder.encode(Build.MODEL, "UTF-8"));
                C17418e.m76354b(context, URLEncoder.encode(str, "UTF-8"), map);
                return;
            } catch (Throwable th7) {
                th7.printStackTrace();
                return;
            }
        }
        String strOptString = jSONObject.optString("version");
        if (!TextUtils.isEmpty(strOptString) && Character.isDigit(strOptString.charAt(0))) {
            if (m86838a(context, C25843a.f78986b, strOptString)) {
                return;
            }
            String string = jSONObject.getString("target_url");
            C17418e.m76347a(context, "START", string, 0L);
            if (TextUtils.isEmpty(m86834a(context, string, C25852h.f79031h, C25852h.f79026c, jSONObject.optString("md5")))) {
                return;
            }
            C25852h.m86861b(context, strOptString);
            C25852h.m86854a(jSONObject);
            return;
        }
        C17418e.m76350a(context, "pullRemoteJar error", "checkLoadedVersion: get version failed: " + strOptString, C25852h.m86866d(), false, false);
    }

    /* JADX INFO: renamed from: b */
    private static void m86841b(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m86838a(Context context, String str, String str2) {
        try {
            String strSubstring = str.contains("-") ? str.substring(0, str.indexOf(45)) : str;
            String strSubstring2 = str2.contains("-") ? str2.substring(0, str2.indexOf(45)) : str2;
            String[] strArrSplit = strSubstring.split("\\.");
            String[] strArrSplit2 = strSubstring2.split("\\.");
            int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
            int i = 0;
            while (i < iMax) {
                int i2 = i < strArrSplit.length ? Integer.parseInt(strArrSplit[i].trim()) : 0;
                int i3 = i < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i].trim()) : 0;
                if (i2 != i3) {
                    return i2 > i3;
                }
                i++;
            }
            return str.length() >= str2.length();
        } catch (Throwable unused) {
            C17418e.m76348a(context, "DOWNLOAD_COMPARE_VERSION_ERR", "compareVersion:v1 = " + str + " ; v2 = " + str2, "", 0L);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m86836a(Context context, QMConfig qMConfig) {
        String strM76360a;
        File file = new File(C25852h.f79031h + "/" + C25852h.f79026c);
        try {
            if (file.length() <= 0) {
                strM76360a = "";
            } else {
                strM76360a = C17419f.m76360a(file);
            }
            String str = Build.VERSION.RELEASE;
            if (str != null) {
                String str2 = Build.BRAND;
                String str3 = Build.MODEL;
                String packageName = context.getPackageName();
                String strM86833a = m86833a(context);
                if (TextUtils.isEmpty(strM86833a)) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject();
                String strM86858b = C25852h.m86858b(context);
                Log.d("cold_start", "value=" + strM86858b);
                jSONObject.put("current_md5", strM76360a).put("brand", str2).put("model", str3).put(PluginConstants.KEY_SDK_VERSION, "3.481.10.447").put("os_version", str).put("package_name", packageName).put("app_version", strM86833a).put("local_version", C25852h.f79035l).put("remote_version", C25852h.f79036m).put("is_androidx", String.valueOf(C17419f.m76366a())).put("load_version", C25852h.f79037n).put("lib_pkg_name", C25847c.m86815a()).put("dda", URLEncoder.encode(Base64.encodeToString(strM86858b.getBytes(), 0)));
                return jSONObject;
            }
            throw new IllegalStateException();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m86833a(@NonNull Context context) {
        if (!TextUtils.isEmpty(f79016c)) {
            return f79016c;
        }
        String strM76368b = C17419f.m76368b(context);
        f79016c = strM76368b;
        return strM76368b;
    }

    /* JADX INFO: renamed from: a */
    public static String m86834a(Context context, String str, String str2, String str3, String str4) throws IOException {
        String strM76360a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        uRLConnectionOpenConnection.setConnectTimeout(30000);
        uRLConnectionOpenConnection.setReadTimeout(30000);
        try {
            File file = new File(str2 + "/" + str3);
            String strM76360a2 = (file.exists() && Build.VERSION.SDK_INT == 33) ? C17419f.m76360a(file) : "";
            File file2 = new File(str2 + "/" + m86835a(str3));
            m86841b(file2);
            file2.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
            C17419f.m76359a(inputStream, fileOutputStream);
            inputStream.close();
            fileOutputStream.flush();
            fileOutputStream.close();
            if (TextUtils.isEmpty(str4)) {
                m86841b(file2);
                C17418e.m76348a(context, "MD5_MISSING-1", "empty md5", str, System.currentTimeMillis() - jCurrentTimeMillis);
                try {
                    if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                        if (((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream() != null) {
                            ((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream().close();
                        }
                        ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                return "";
            }
            String strM76360a3 = C17419f.m76360a(file2);
            if (!str4.equals(strM76360a3)) {
                m86841b(file2);
                C17418e.m76348a(context, "MD5_MISMATCH-2", "expectedMd5 = " + str4 + " ; actualMd5 = " + strM76360a3, str, System.currentTimeMillis() - jCurrentTimeMillis);
                try {
                    if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                        if (((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream() != null) {
                            ((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream().close();
                        }
                        ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                return "";
            }
            if (!str.endsWith(".jar")) {
                file2 = m86832a(file2);
            }
            File file3 = file2;
            if (m86842c(file3)) {
                try {
                    strM76360a = C17419f.m76360a(file3);
                } catch (Throwable unused) {
                    strM76360a = null;
                }
                if (Build.VERSION.SDK_INT == 33) {
                    if (m86840a(strM76360a2, file3)) {
                        if (!m86839a(file, file3)) {
                            C17418e.m76348a(context, "RENAME_FILE_FAILED", "", str, System.currentTimeMillis() - jCurrentTimeMillis);
                            try {
                                if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                                    if (((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream() != null) {
                                        ((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream().close();
                                    }
                                    ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                                }
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                            return "";
                        }
                    } else {
                        m86841b(file3);
                        C17418e.m76348a(context, "READ_FILE", "", str, System.currentTimeMillis() - jCurrentTimeMillis);
                        try {
                            if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                                if (((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream() != null) {
                                    ((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream().close();
                                }
                                ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                            }
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                        return "";
                    }
                } else if (!m86839a(file, file3)) {
                    C17418e.m76348a(context, "RENAME_FILE_FAILED", "", str, System.currentTimeMillis() - jCurrentTimeMillis);
                    try {
                        if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                            if (((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream() != null) {
                                ((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream().close();
                            }
                            ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                        }
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                    return "";
                }
                if (!TextUtils.isEmpty(strM76360a)) {
                    try {
                        String strM76360a4 = C17419f.m76360a(file);
                        if (!strM76360a.equals(strM76360a4)) {
                            file.delete();
                            C17418e.m76348a(context, "MD5_MISMATCH-3", "preRenameMd5 = " + strM76360a + " ; postRenameMd5 = " + strM76360a4, str, System.currentTimeMillis() - jCurrentTimeMillis);
                            try {
                                if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                                    if (((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream() != null) {
                                        ((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream().close();
                                    }
                                    ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                                }
                            } catch (Throwable th6) {
                                th6.printStackTrace();
                            }
                            return "";
                        }
                    } catch (Throwable th7) {
                        C17418e.m76348a(context, "MD5_MISMATCH-error", "msg = " + th7.getMessage(), str, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }
                C17418e.m76347a(context, "FINISH", str, System.currentTimeMillis() - jCurrentTimeMillis);
                String str5 = str2 + str3;
                try {
                    if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                        if (((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream() != null) {
                            ((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream().close();
                        }
                        ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                    }
                } catch (Throwable th8) {
                    th8.printStackTrace();
                }
                return str5;
            }
            C17418e.m76348a(context, "NOT_MATCH", "androidx版本不匹配", str, System.currentTimeMillis() - jCurrentTimeMillis);
            m86841b(file3);
            try {
                if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                    if (((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream() != null) {
                        ((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream().close();
                    }
                    ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                }
            } catch (Throwable th9) {
                th9.printStackTrace();
            }
            return "";
        } finally {
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m86839a(File file, File file2) {
        if (file.exists()) {
            file.delete();
        }
        boolean zRenameTo = file2.renameTo(file);
        if (zRenameTo && Build.VERSION.SDK_INT >= 34) {
            file.setReadOnly();
        }
        return zRenameTo;
    }

    /* JADX INFO: renamed from: a */
    private static File m86832a(File file) {
        FileOutputStream fileOutputStream;
        Throwable th;
        FileInputStream fileInputStream;
        File file2 = new File(file.getParentFile(), "dec_" + file.getName());
        if (file2.exists()) {
            file2.delete();
        }
        try {
            file2.createNewFile();
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    C17419f.m76367b(fileInputStream, fileOutputStream);
                    fileOutputStream.flush();
                    try {
                        fileInputStream.close();
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    m86841b(file);
                    return file2;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        m86841b(file2);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable unused2) {
                                return file;
                            }
                        }
                        return file;
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    }
                }
            } catch (Throwable th3) {
                fileOutputStream = null;
                th = th3;
            }
        } catch (Throwable th4) {
            fileOutputStream = null;
            th = th4;
            fileInputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m86835a(String str) {
        return f79017d + str;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m86840a(String str, File file) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return !str.equals(C17419f.m76360a(file));
        } catch (Throwable unused) {
            return true;
        }
    }
}
