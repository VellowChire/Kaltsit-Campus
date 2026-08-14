package com.byazt.p577p;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.byazt.p356et.C7702vf;
import com.byazt.p532mx.C9018t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.FileInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.p.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 751, 73})
public class C9431i {
    /* JADX INFO: renamed from: vf */
    public static PackageInfo m45051vf(@NonNull File file) {
        FileInputStream fileInputStream;
        ZipInputStream zipInputStream;
        ZipEntry nextEntry;
        int iM45062a;
        long j;
        C9434vf c9434vf = null;
        String strM45054vf = null;
        c9434vf = null;
        c9434vf = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                ZipInputStream zipInputStream2 = new ZipInputStream(fileInputStream);
                while (true) {
                    nextEntry = zipInputStream2.getNextEntry();
                    if (nextEntry == null) {
                        zipInputStream = null;
                        break;
                    }
                    if (nextEntry.isDirectory()) {
                        try {
                            zipInputStream2.closeEntry();
                        } catch (Throwable unused) {
                        }
                    } else {
                        if ("AndroidManifest.xml".equals(nextEntry.getName())) {
                            zipInputStream = zipInputStream2;
                            break;
                        }
                        zipInputStream2.closeEntry();
                    }
                }
                if (nextEntry != null) {
                    try {
                        if ("AndroidManifest.xml".equals(nextEntry.getName())) {
                            C9434vf c9434vf2 = new C9434vf();
                            try {
                                c9434vf2.m45069vf(zipInputStream);
                                do {
                                    iM45062a = c9434vf2.m45062a();
                                    if (iM45062a == 1) {
                                        throw new C9433t("已达到END_DOCUMENT");
                                    }
                                } while (iM45062a != 2);
                                int iM45065i = c9434vf2.m45065i();
                                String strM45054vf2 = null;
                                String strM45054vf3 = null;
                                for (int i = 0; i != iM45065i; i++) {
                                    if ("versionName".equals(c9434vf2.m45067vf(i))) {
                                        strM45054vf3 = m45054vf(c9434vf2, i);
                                    } else if ("versionCode".equals(c9434vf2.m45067vf(i))) {
                                        strM45054vf = m45054vf(c9434vf2, i);
                                    } else if ("package".equals(c9434vf2.m45067vf(i))) {
                                        strM45054vf2 = m45054vf(c9434vf2, i);
                                    }
                                }
                                try {
                                    j = Long.parseLong(strM45054vf);
                                } catch (C9433t unused2) {
                                    j = -1;
                                }
                                if (j == -1) {
                                    throw new C9433t("versionCode获取失败: ".concat(String.valueOf(strM45054vf)));
                                }
                                PackageInfo packageInfo = new PackageInfo();
                                packageInfo.versionName = strM45054vf3;
                                packageInfo.versionCode = (int) j;
                                packageInfo.packageName = strM45054vf2;
                                try {
                                    zipInputStream2.closeEntry();
                                } catch (Throwable unused3) {
                                }
                                try {
                                    c9434vf2.m45068vf();
                                } catch (Throwable unused4) {
                                }
                                if (zipInputStream != null) {
                                    try {
                                        zipInputStream.close();
                                    } catch (Throwable unused5) {
                                    }
                                }
                                try {
                                    fileInputStream.close();
                                } catch (Throwable unused6) {
                                }
                                return packageInfo;
                            } catch (Throwable th) {
                                th = th;
                                c9434vf = c9434vf2;
                                try {
                                    throw new C9433t("throwable: " + th.getMessage() + th.toString());
                                } finally {
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                throw new C9433t("没有找到AndroidManifest.xml entry");
            } catch (Throwable th3) {
                th = th3;
                zipInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
            zipInputStream = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static PackageInfo m45050vf(@NonNull Context context, @NonNull File file, int i) {
        C7702vf.m33461vf(268435456);
        return m45049a(context, file, i);
    }

    /* JADX INFO: renamed from: a */
    private static PackageInfo m45049a(@NonNull Context context, @NonNull File file, int i) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            m45055vf("unzip_getpackagearchiveinfo", "packageManager == null");
            return null;
        }
        try {
            return packageManager.getPackageArchiveInfo(file.getPath(), i);
        } catch (Throwable th) {
            m45055vf("unzip_getpackagearchiveinfo", "pm.getPackageArchiveInfo failed: " + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m45055vf(@NonNull String str, @NonNull String str2) {
        if (C9018t.m42243mj() == null) {
            return;
        }
        try {
            new JSONObject().put("message", str2);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m45052vf(int i) {
        if ((i >>> 24) == 1) {
            return "android:";
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    private static String m45054vf(C9434vf c9434vf, int i) {
        int iM45063a = c9434vf.m45063a(i);
        int iM45066t = c9434vf.m45066t(i);
        if (iM45063a == 3) {
            return c9434vf.m45064dt(i);
        }
        if (iM45063a == 2) {
            return String.format("?%s%08X", m45052vf(iM45066t), Integer.valueOf(iM45066t));
        }
        if (iM45063a >= 16 && iM45063a <= 31) {
            return String.valueOf(iM45066t);
        }
        return String.format("<0x%X, type 0x%02X>", Integer.valueOf(iM45066t), Integer.valueOf(iM45063a));
    }

    /* JADX INFO: renamed from: vf */
    public static String m45053vf(Context context, PackageInfo packageInfo, String str) {
        ApplicationInfo applicationInfo;
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
            return null;
        }
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        try {
            return applicationInfo.loadLabel(context.getPackageManager()).toString();
        } catch (OutOfMemoryError e) {
            m45055vf("getPackageInfo::fail_load_label", e.getMessage());
            return null;
        }
    }
}
