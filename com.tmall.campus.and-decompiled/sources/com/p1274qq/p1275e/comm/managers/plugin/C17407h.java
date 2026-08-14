package com.p1274qq.p1275e.comm.managers.plugin;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.p1274qq.p1275e.comm.managers.status.SDKStatus;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/* JADX INFO: renamed from: com.qq.e.comm.managers.plugin.h */
/* JADX INFO: loaded from: classes6.dex */
class C17407h {

    /* JADX INFO: renamed from: a */
    public static String f64844a = C17408i.m76280a("e_qq_com_plugin");

    /* JADX INFO: renamed from: b */
    public static String f64845b = C17408i.m76280a("e_qq_com_dex");

    /* JADX INFO: renamed from: a */
    public static boolean m76269a(InputStream inputStream, File file) throws Throwable {
        if (inputStream == null || file == null) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                GDTLogger.m76282e("parent dir not exists " + parentFile.getAbsolutePath());
                return false;
            }
            if (!file.canWrite()) {
                file.setWritable(true);
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[16384];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i <= 0) {
                        m76264a(inputStream);
                        m76264a(fileOutputStream2);
                        return true;
                    }
                    fileOutputStream2.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                try {
                    GDTLogger.m76283e("Exception while copy from InputStream to File", th);
                    throw th;
                } finally {
                    m76264a(inputStream);
                    m76264a(fileOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m76271b(Context context) {
        try {
            File file = new File(m76276g(context), "stub_ver");
            if (TextUtils.equals(m76262a(file), SDKStatus.getSDKVersion())) {
                return;
            }
            m76266a(SDKStatus.getSDKVersion(), file);
            m76263a(context);
        } catch (Throwable th) {
            GDTLogger.m76286w(th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static File m76272c(Context context) {
        return context.getDir(f64845b, 0);
    }

    /* JADX INFO: renamed from: d */
    public static File m76273d(Context context) {
        return new File(m76276g(context), "update_lc");
    }

    /* JADX INFO: renamed from: e */
    public static File m76274e(Context context) {
        return new File(m76276g(context), "gdt_plugin.next");
    }

    /* JADX INFO: renamed from: f */
    public static File m76275f(Context context) {
        return new File(m76276g(context), "gdt_plugin.next.sig");
    }

    /* JADX INFO: renamed from: g */
    public static File m76276g(Context context) {
        return context.getDir(f64844a, 0);
    }

    /* JADX INFO: renamed from: h */
    public static File m76277h(Context context) {
        return new File(m76276g(context), "gdt_plugin.jar");
    }

    /* JADX INFO: renamed from: i */
    public static File m76278i(Context context) {
        return new File(m76276g(context), "gdt_plugin.jar.sig");
    }

    /* JADX INFO: renamed from: a */
    public static void m76265a(File file, boolean z) {
        File[] fileArrListFiles;
        if (file == null || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m76265a(file2, true);
            } else {
                file2.delete();
            }
        }
        if (z) {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m76270b() {
        return "gdtadv2.jar";
    }

    /* JADX INFO: renamed from: a */
    public static void m76263a(Context context) {
        try {
            File fileM76276g = m76276g(context);
            if (new File(fileM76276g, "disdoat").exists()) {
                return;
            }
            m76265a(m76272c(context), false);
            m76265a(new File(fileM76276g, "oat"), false);
        } catch (Throwable th) {
            GDTLogger.m76286w(th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m76261a() {
        return "gdt_plugin";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX INFO: renamed from: a */
    public static String m76262a(File file) throws Throwable {
        ?? r4;
        if (file != null) {
            try {
                if (file.exists()) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));
                        try {
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                            }
                            String string = sb.toString();
                            try {
                                bufferedReader.close();
                            } catch (Exception unused) {
                            }
                            return string;
                        } catch (IOException e) {
                            throw e;
                        }
                    } catch (IOException e2) {
                        throw e2;
                    } catch (Throwable th) {
                        th = th;
                        r4 = 0;
                        if (r4 != 0) {
                            try {
                                r4.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r4 = file;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m76268a(File file, File file2, Context context, boolean z) {
        if (file == null || file2 == null || !file.exists()) {
            return false;
        }
        if (file.renameTo(file2)) {
            if (z) {
                return m76267a(file2, context);
            }
            return true;
        }
        try {
            boolean zM76269a = m76269a(new FileInputStream(file), file2);
            if (!z) {
                return zM76269a;
            }
            if (zM76269a) {
                return m76267a(file2, context);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m76267a(File file, Context context) {
        if (Build.VERSION.SDK_INT < 34 || context == null || context.getApplicationInfo() == null || context.getApplicationInfo().targetSdkVersion < 34) {
            return true;
        }
        return file.setReadOnly();
    }

    /* JADX INFO: renamed from: a */
    public static void m76264a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76266a(String str, File file) throws Throwable {
        if (file == null) {
            throw new IOException("Target File Can not be null in StringUtil.writeTo");
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        OutputStreamWriter outputStreamWriter = null;
        try {
            OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(file), "UTF-8");
            try {
                outputStreamWriter2.write(str);
                m76264a(outputStreamWriter2);
            } catch (Throwable th) {
                th = th;
                outputStreamWriter = outputStreamWriter2;
                m76264a(outputStreamWriter);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
