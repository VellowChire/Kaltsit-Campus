package p1609qm.p1610qm.qma;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.qumeng.advlib.common.C17418e;
import com.qumeng.advlib.common.C17419f;
import com.qumeng.advlib.core.QMConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p1609qm.p1610qm.p1611qm.p1612qm.C25843a;

/* JADX INFO: renamed from: qm.qm.qma.e */
/* JADX INFO: loaded from: classes9.dex */
public class C25849e {

    /* JADX INFO: renamed from: a */
    private static final String f79010a = "Prepare";

    /* JADX INFO: renamed from: qm.qm.qma.e$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ QMConfig f79011a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ b f79012b;

        public a(QMConfig qMConfig, b bVar) {
            this.f79011a = qMConfig;
            this.f79012b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C25849e.this.m86819a(this.f79011a, this.f79012b);
        }
    }

    /* JADX INFO: renamed from: qm.qm.qma.e$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo76294a();
    }

    /* JADX INFO: renamed from: b */
    private boolean m86826b(Context context) {
        if (context == null) {
            return false;
        }
        if (C25852h.f79031h == null) {
            C25852h.m86870e(context);
        }
        File file = new File(C25852h.f79031h + "/" + C25852h.f79026c);
        return file.exists() && file.length() > 0;
    }

    /* JADX INFO: renamed from: c */
    public boolean m86831c(Context context) throws IOException {
        return !TextUtils.isEmpty(m86828a(context, "", C25852h.f79031h, C25852h.f79025b));
    }

    /* JADX INFO: renamed from: a */
    public void m86829a(QMConfig qMConfig, b bVar, boolean z) {
        if (qMConfig == null || qMConfig.getContext() == null) {
            Log.d(f79010a, "config or context is null");
            m86820a(bVar);
            return;
        }
        if (TextUtils.isEmpty("")) {
            Log.d(f79010a, "url is null");
            m86820a(bVar);
            return;
        }
        int[] iArrM86865c = C25852h.m86865c(qMConfig.getContext());
        if (iArrM86865c[1] == 1 && m86826b(qMConfig.getContext())) {
            Log.d(f79010a, "本地已存在RD文件");
            m86820a(bVar);
            return;
        }
        if (iArrM86865c[0] == 1 && m86822a(qMConfig.getContext())) {
            Log.d(f79010a, "本地已存在");
            m86820a(bVar);
        } else if (m86830a(qMConfig.getContext(), "qumeng")) {
            Log.d(f79010a, "asset已存在");
            m86820a(bVar);
        } else if (z) {
            C17418e.m76351a(new a(qMConfig, bVar));
        } else {
            m86819a(qMConfig, bVar);
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m86827c(File file) throws Throwable {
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
    private static void m86825b(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    /* JADX INFO: renamed from: a */
    private void m86820a(b bVar) {
        if (bVar != null) {
            bVar.mo76294a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m86819a(QMConfig qMConfig, b bVar) {
        try {
            if (C25852h.f79031h == null) {
                C25852h.m86870e(qMConfig.getContext());
            }
            m86831c(qMConfig.getContext());
        } catch (Throwable th) {
            Log.d(f79010a, "下载失败 : " + th.getMessage());
        }
        m86820a(bVar);
    }

    /* JADX INFO: renamed from: a */
    private boolean m86822a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            if (C25852h.f79031h == null) {
                C25852h.m86870e(context);
            }
            File file = new File(C25852h.f79031h + "/" + C25852h.f79025b);
            if (file.exists()) {
                return file.length() > 0;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m86830a(Context context, String str) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            if (inputStreamOpen == null) {
                return true;
            }
            try {
                inputStreamOpen.close();
                return true;
            } catch (Throwable unused) {
                return true;
            }
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m86828a(Context context, String str, String str2, String str3) throws Throwable {
        String strM76360a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        try {
            File file = new File(str2 + "/" + str3);
            String strM76360a2 = (file.exists() && Build.VERSION.SDK_INT == 33) ? C17419f.m76360a(file) : "";
            File file2 = new File(str2 + "/" + m86818a(str3));
            m86825b(file2);
            file2.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
            C17419f.m76359a(inputStream, fileOutputStream);
            inputStream.close();
            fileOutputStream.flush();
            fileOutputStream.close();
            if (TextUtils.isEmpty("")) {
                m86825b(file2);
                C17418e.m76348a(context, "PRELOAD MD5_MISSING-1", "empty md5", str, System.currentTimeMillis() - jCurrentTimeMillis);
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
            if (!"".equals(strM76360a3)) {
                m86825b(file2);
                C17418e.m76348a(context, "PRELOAD MD5_MISMATCH-2", "expectedMd5 =  ; actualMd5 = " + strM76360a3, str, System.currentTimeMillis() - jCurrentTimeMillis);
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
                try {
                    file2 = m86817a(file2);
                } catch (Throwable th3) {
                    th = th3;
                    Throwable th4 = th;
                    if (uRLConnectionOpenConnection != null) {
                        try {
                            if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                                if (((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream() != null) {
                                    ((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream().close();
                                }
                                ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                                throw th4;
                            }
                            throw th4;
                        } catch (Throwable th5) {
                            th5.printStackTrace();
                            throw th4;
                        }
                    }
                    throw th4;
                }
            }
            File file3 = file2;
            if (m86827c(file3)) {
                try {
                    strM76360a = C17419f.m76360a(file3);
                } catch (Throwable unused) {
                    strM76360a = null;
                }
                if (Build.VERSION.SDK_INT == 33) {
                    if (m86824a(strM76360a2, file3)) {
                        if (!m86823a(context, file, file3)) {
                            C17418e.m76348a(context, "PRELOAD RENAME_FILE_FAILED", "", str, System.currentTimeMillis() - jCurrentTimeMillis);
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
                    } else {
                        m86825b(file3);
                        C17418e.m76348a(context, "PRELOAD READ_FILE", "", str, System.currentTimeMillis() - jCurrentTimeMillis);
                        try {
                            if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                                if (((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream() != null) {
                                    ((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream().close();
                                }
                                ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                            }
                        } catch (Throwable th7) {
                            th7.printStackTrace();
                        }
                        return "";
                    }
                } else if (!m86823a(context, file, file3)) {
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
                    return "";
                }
                if (!TextUtils.isEmpty(strM76360a)) {
                    try {
                        String strM76360a4 = C17419f.m76360a(file);
                        if (!strM76360a.equals(strM76360a4)) {
                            file.delete();
                            C17418e.m76348a(context, "PRELOAD MD5_MISMATCH-3", "preRenameMd5 = " + strM76360a + " ; postRenameMd5 = " + strM76360a4, str, System.currentTimeMillis() - jCurrentTimeMillis);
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
                        }
                    } catch (Throwable unused2) {
                    }
                }
                C17418e.m76347a(context, "PRELOAD FINISH", str, System.currentTimeMillis() - jCurrentTimeMillis);
                String str4 = str2 + str3;
                try {
                    if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                        if (((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream() != null) {
                            ((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream().close();
                        }
                        ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                    }
                } catch (Throwable th10) {
                    th10.printStackTrace();
                }
                return str4;
            }
            C17418e.m76348a(context, "PRELOAD NOT_MATCH", "androidx版本不匹配", str, System.currentTimeMillis() - jCurrentTimeMillis);
            m86825b(file3);
            try {
                if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                    if (((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream() != null) {
                        ((HttpURLConnection) uRLConnectionOpenConnection).getErrorStream().close();
                    }
                    ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                }
            } catch (Throwable th11) {
                th11.printStackTrace();
            }
            return "";
        } catch (Throwable th12) {
            th = th12;
        }
    }

    /* JADX INFO: renamed from: a */
    private File m86817a(File file) {
        FileOutputStream fileOutputStream;
        Throwable th;
        FileInputStream fileInputStream;
        File file2 = new File(file.getParentFile(), "temp_" + file.getName());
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
                    fileInputStream.close();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    try {
                        fileInputStream.close();
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    m86825b(file);
                    return file2;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        m86825b(file2);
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
    private static boolean m86823a(Context context, File file, File file2) {
        if (file.exists()) {
            file.delete();
        }
        boolean zRenameTo = file2.renameTo(file);
        if (zRenameTo && Build.VERSION.SDK_INT >= 34) {
            file.setReadOnly();
        }
        if (zRenameTo) {
            C25852h.m86848a(context, C25843a.f78986b);
            Log.d(f79010a, "success!");
        }
        return zRenameTo;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m86824a(String str, File file) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return !str.equals(C17419f.m76360a(file));
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m86818a(String str) {
        return "pretemp_" + str;
    }
}
