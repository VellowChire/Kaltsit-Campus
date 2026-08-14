package com.byazt.p424hw;

import android.content.Context;
import com.byazt.p295cb.C7321l;
import com.byazt.p425hx.C8187vf;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9031ju;
import com.byazt.p620r.C9693dt;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.hw.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 709, 15})
public class C8176t {
    /* JADX INFO: renamed from: vf */
    public static void m37037vf() throws Throwable {
        List<DownloadInfo> listM46316vf = C9693dt.m46296z().m46316vf(C7321l.getContext());
        if (listM46316vf == null || listM46316vf.size() <= 0) {
            return;
        }
        for (int i = 0; i < listM46316vf.size(); i++) {
            DownloadInfo downloadInfo = listM46316vf.get(i);
            File file = new File(downloadInfo.getTempPath(), downloadInfo.getTempName());
            long jLastModified = file.lastModified();
            long jM37116vf = ((long) C8187vf.m37102vf(downloadInfo.getId()).m37116vf("download_file_expire_hours", 0)) * C12930bg.f54279s;
            if (jM37116vf <= 0) {
                jM37116vf = 604800000;
            }
            if (file.isFile() && file.exists() && System.currentTimeMillis() - jLastModified >= jM37116vf) {
                m37039vf(file);
                Downloader.getInstance(C7321l.getContext()).clearDownloadData(downloadInfo.getId());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m37036a() throws Throwable {
        List successedDownloadInfosWithMimeType = Downloader.getInstance(C7321l.getContext()).getSuccessedDownloadInfosWithMimeType(AdBaseConstants.MIME_APK);
        if (successedDownloadInfosWithMimeType == null || successedDownloadInfosWithMimeType.isEmpty()) {
            return;
        }
        for (int i = 0; i < successedDownloadInfosWithMimeType.size(); i++) {
            DownloadInfo downloadInfo = (DownloadInfo) successedDownloadInfosWithMimeType.get(i);
            if (downloadInfo != null) {
                String str = downloadInfo.getSavePath() + File.separator + downloadInfo.getName();
                File file = new File(str);
                if (file.exists()) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - file.lastModified();
                    long jM37116vf = ((long) C8187vf.m37102vf(downloadInfo.getId()).m37116vf("download_complete_file_expire_hours", 0)) * C12930bg.f54279s;
                    if (jM37116vf <= 0) {
                        jM37116vf = 604800000;
                    }
                    if (jCurrentTimeMillis >= jM37116vf || C9031ju.m42426w(C7321l.getContext(), str)) {
                        m37039vf(file);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m37038vf(Context context) {
        File externalCacheDir;
        if (context == null || (externalCacheDir = context.getExternalCacheDir()) == null) {
            return;
        }
        try {
            m37040vf(externalCacheDir.getPath());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0031 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m37039vf(File file) throws Throwable {
        FileOutputStream fileOutputStream;
        Exception e;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write("1".getBytes());
                    fileOutputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    C8826qa.m41139vf(e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e3) {
                            C8826qa.m41139vf(e3);
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Exception e4) {
                        C8826qa.m41139vf(e4);
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            fileOutputStream = null;
            e = e5;
        } catch (Throwable th2) {
            th = th2;
            if (fileOutputStream2 != null) {
            }
            throw th;
        }
        file.delete();
    }

    /* JADX INFO: renamed from: vf */
    private static void m37040vf(String str) {
        File file = new File(str);
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            String[] list = file.list();
            if (list == null) {
                return;
            }
            for (String str2 : list) {
                if (str2 != null) {
                    String str3 = File.separator;
                    String str4 = str.endsWith(str3) ? str + str2 : str + str3 + str2;
                    File file2 = new File(str4);
                    if (file2.isFile()) {
                        file2.delete();
                    }
                    if (file2.isDirectory()) {
                        m37040vf(str4);
                    }
                }
            }
            file.delete();
        }
    }
}
