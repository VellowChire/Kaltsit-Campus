package com.byazt.p399gv;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p290bv.C7282a;
import com.byazt.p323dg.C7503a;
import com.byazt.p399gv.C8074w;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p794yq.C10944h;
import com.kwad.sdk.collector.AppStatusRules;
import dalvik.system.BaseDexClassLoader;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Method;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.gv.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 35, 120})
public class C8071mj {

    /* JADX INFO: renamed from: a */
    public static Method f34836a = null;

    /* JADX INFO: renamed from: t */
    public static boolean f34837t = m36178vf().exists();

    /* JADX INFO: renamed from: vf */
    public static Boolean f34838vf;

    /* JADX INFO: renamed from: vf */
    public static File m36178vf() {
        return new File(C8821mj.m41059vf(C9390c.getContext(), false, null), ".csj_so");
    }

    /* JADX INFO: renamed from: vf */
    public static void m36180vf(final String str) {
        if (C9390c.m44357a().m52342os() == 1) {
            if (!C8074w.m36189vf(str) && C9390c.m44357a().m52300jc() == 1) {
                C9400jq.f41844vf = false;
                if ("maparmor".equals(str) || "panglearmor".equals(str)) {
                    throw new C8074w.t("SoVerfailed: ".concat(String.valueOf(str)));
                }
            }
        } else if (C9390c.m44357a().m52342os() == 2) {
            C10182i.m49728vf(new AbstractRunnableC10183mj("har") { // from class: com.byazt.gv.mj.1
                @Override // java.lang.Runnable
                public void run() {
                    C8074w.m36189vf(str);
                }
            }, 5000);
        }
        try {
            if (f34837t && !TextUtils.equals(str, "pangleflipped") && m36177a(str)) {
                return;
            }
            System.loadLibrary(str);
        } catch (Throwable th) {
            if (th instanceof C8074w.t) {
                throw th;
            }
            th.printStackTrace();
            m36183vf(str, th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m36177a(String str) {
        try {
            if (f34836a == null) {
                Method declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class);
                f34836a = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) C8071mj.class.getClassLoader();
            if (f34836a != null && baseDexClassLoader != null) {
                String strFindLibrary = baseDexClassLoader.findLibrary(str);
                synchronized (C8071mj.class) {
                    f34836a.invoke(null, strFindLibrary, baseDexClassLoader);
                }
                return true;
            }
        } catch (Throwable th) {
            f34837t = false;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("lib", str);
                jSONObject.putOpt("msg", "lock load failed!");
            } catch (JSONException unused) {
            }
            C10944h.m53426vf().m53489vf("so_load_fail", jSONObject, th);
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m36183vf(String str, Throwable th) {
        String strM44757mj = C9414td.m44757mj();
        String str2 = "lib" + str + ".so";
        File file = new File(strM44757mj, "/lib/".concat(String.valueOf(str2)));
        if (file.exists() && file.length() > 0) {
            return m36182vf(str, file.getAbsolutePath());
        }
        File file2 = new File(strM44757mj, "apk/base-1.apk");
        if (file2.exists() && file2.length() > 0) {
            m36179vf(file2, file, str2);
            File file3 = new File(strM44757mj, "/lib/".concat(String.valueOf(str2)));
            if (file3.exists() && file3.length() > 0) {
                try {
                    System.loadLibrary(str);
                    return true;
                } catch (Throwable unused) {
                    return m36182vf(str, file3.getAbsolutePath());
                }
            }
            m36181vf(str, str2 + " unzip failed !", th);
            return false;
        }
        m36181vf(str, "load so filed! apk not exist! ", th);
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m36182vf(String str, String str2) {
        try {
            System.load(str2);
            return true;
        } catch (Throwable th) {
            new File(str2).delete();
            m36181vf(str, "load so " + str + " filed! ", th);
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m36179vf(File file, File file2, String str) {
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream;
        Throwable th;
        BufferedOutputStream bufferedOutputStream;
        try {
            ZipFile zipFile = new ZipFile(file);
            ZipEntry entry = zipFile.getEntry("lib/" + C7282a.m30267vf() + "/" + str);
            if (entry == null) {
                entry = zipFile.getEntry("lib/armeabi/".concat(String.valueOf(str)));
            }
            if (entry == null) {
                return;
            }
            file2.getParentFile().mkdirs();
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(entry));
                    try {
                        bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = null;
                    }
                    try {
                        byte[] bArr = new byte[AppStatusRules.UploadConfig.DEFAULT_FILE_MAX_SIZE];
                        while (true) {
                            int i = bufferedInputStream.read(bArr);
                            if (i != -1) {
                                bufferedOutputStream.write(bArr, 0, i);
                            } else {
                                C7503a.m32099vf(bufferedInputStream);
                                C7503a.m32099vf(bufferedOutputStream);
                                C7503a.m32099vf(fileOutputStream);
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        C7503a.m32099vf(bufferedInputStream);
                        C7503a.m32099vf(bufferedOutputStream);
                        C7503a.m32099vf(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th4) {
                    bufferedInputStream = null;
                    th = th4;
                    bufferedOutputStream = null;
                }
            } catch (Throwable th5) {
                bufferedInputStream = null;
                fileOutputStream = null;
                th = th5;
                bufferedOutputStream = null;
            }
        } catch (Throwable th6) {
            C8826qa.m41123a("SoLoaderUtil", th6);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m36181vf(String str, String str2, Throwable th) {
        if ("maparmor".equals(str)) {
            C9400jq.f41844vf = false;
        }
        if (m36176a()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("lib", str);
            jSONObject.putOpt("msg", str2);
        } catch (JSONException unused) {
        }
        C10944h.m53426vf().m53489vf("so_load_fail", jSONObject, th);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m36176a() {
        Boolean bool = f34838vf;
        if (bool != null) {
            return bool.booleanValue();
        }
        f34838vf = Boolean.FALSE;
        try {
            Context context = C9390c.getContext();
            if ((context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).applicationInfo.flags & 1) != 0) {
                f34838vf = Boolean.TRUE;
            }
        } catch (Exception e) {
            C8826qa.m41123a("SoLoaderUtil", e);
        }
        return f34838vf.booleanValue();
    }
}
