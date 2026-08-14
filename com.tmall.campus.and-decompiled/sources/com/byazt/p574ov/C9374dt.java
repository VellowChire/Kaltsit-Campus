package com.byazt.p574ov;

import android.content.pm.PackageInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10894mj;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import java.io.File;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.byazt.ov.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 206, 71})
public class C9374dt {
    /* JADX INFO: renamed from: vf */
    public static C9375i m44293vf(File file) {
        ZipFile zipFile;
        C9377vf c9377vf;
        PackageInfo packageArchiveInfo;
        int iM44307a;
        int i;
        try {
            if (!file.exists()) {
                ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, file.getAbsolutePath() + " not exists!");
                C10894mj.m53188vf((ZipFile) null);
                return null;
            }
            ZipFile zipFile2 = new ZipFile(file);
            try {
                ZipEntry entry = zipFile2.getEntry("AndroidManifest.xml");
                if (entry == null) {
                    ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "没有找到AndroidManifest.xml entry");
                    C10894mj.m53188vf(zipFile2);
                    return null;
                }
                c9377vf = new C9377vf();
                try {
                    c9377vf.m44314vf(zipFile2.getInputStream(entry));
                    do {
                        iM44307a = c9377vf.m44307a();
                        if (iM44307a == 1) {
                            ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "已达到END_DOCUMENT");
                            try {
                                c9377vf.m44313vf();
                            } catch (Throwable unused) {
                            }
                            C10894mj.m53188vf(zipFile2);
                            return null;
                        }
                    } while (iM44307a != 2);
                    int iM44310t = c9377vf.m44310t();
                    String strM44295vf = null;
                    String strM44295vf2 = null;
                    for (int i2 = 0; i2 != iM44310t; i2++) {
                        if ("versionCode".equals(c9377vf.m44312vf(i2))) {
                            strM44295vf = m44295vf(c9377vf, i2);
                        } else if ("package".equals(c9377vf.m44312vf(i2))) {
                            strM44295vf2 = m44295vf(c9377vf, i2);
                        }
                    }
                    try {
                        i = Integer.parseInt(strM44295vf);
                    } catch (Throwable unused2) {
                        i = -1;
                    }
                    if (i == -1) {
                        ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "versionCode获取失败:".concat(String.valueOf(strM44295vf)));
                        try {
                            c9377vf.m44313vf();
                        } catch (Throwable unused3) {
                        }
                        C10894mj.m53188vf(zipFile2);
                        return null;
                    }
                    C9375i c9375i = new C9375i(strM44295vf2, i);
                    try {
                        c9377vf.m44313vf();
                    } catch (Throwable unused4) {
                    }
                    C10894mj.m53188vf(zipFile2);
                    return c9375i;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    zipFile = zipFile2;
                    th = th2;
                    try {
                        packageArchiveInfo = Zeus.getAppApplication().getPackageManager().getPackageArchiveInfo(file.getPath(), 0);
                    } catch (Throwable unused5) {
                        packageArchiveInfo = null;
                    }
                    try {
                        if (packageArchiveInfo == null) {
                            ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "packageArchiveInfo == null", th);
                            return null;
                        }
                        C9375i c9375i2 = new C9375i(packageArchiveInfo.packageName, packageArchiveInfo.versionCode);
                        if (c9377vf != null) {
                            try {
                                c9377vf.m44313vf();
                            } catch (Throwable unused6) {
                            }
                        }
                        C10894mj.m53188vf(zipFile);
                        return c9375i2;
                    } finally {
                        if (c9377vf != null) {
                            try {
                                c9377vf.m44313vf();
                            } catch (Throwable unused7) {
                            }
                        }
                        C10894mj.m53188vf(zipFile);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                c9377vf = null;
            }
        } catch (Throwable th4) {
            th = th4;
            zipFile = null;
            c9377vf = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m44294vf(int i) {
        if ((i >>> 24) == 1) {
            return "android:";
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    private static String m44295vf(C9377vf c9377vf, int i) {
        int iM44308a = c9377vf.m44308a(i);
        int iM44311t = c9377vf.m44311t(i);
        if (iM44308a == 3) {
            return c9377vf.m44309dt(i);
        }
        if (iM44308a == 2) {
            return String.format("?%s%08X", m44294vf(iM44311t), Integer.valueOf(iM44311t));
        }
        if (iM44308a >= 16 && iM44308a <= 31) {
            return String.valueOf(iM44311t);
        }
        return String.format("<0x%X, type 0x%02X>", Integer.valueOf(iM44311t), Integer.valueOf(iM44308a));
    }
}
