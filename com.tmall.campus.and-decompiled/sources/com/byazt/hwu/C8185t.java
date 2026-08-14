package com.byazt.hwu;

import android.app.Application;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xlv.C10755a;
import com.byazt.xml.C10766g;
import com.byazt.ydj.C10890g;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: renamed from: com.byazt.hwu.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1198, 15})
public class C8185t {

    /* JADX INFO: renamed from: a */
    public static File f35647a;

    /* JADX INFO: renamed from: t */
    public static File f35648t;

    /* JADX INFO: renamed from: vf */
    public static File f35649vf;

    /* JADX INFO: renamed from: i */
    private static void m37081i() {
        if (f35649vf == null) {
            File file = new File(Zeus.getAppApplication().getFilesDir(), MediationConstant.ADN_PANGLE + C10766g.f49240t);
            f35649vf = file;
            m37086vf(file);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m37086vf(File file) {
        if (file == null) {
            return null;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getPath();
    }

    /* JADX INFO: renamed from: vf */
    private static String m37090vf(String... strArr) {
        m37081i();
        File file = f35649vf;
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    file = new File(file, str);
                }
            }
        }
        return m37086vf(file);
    }

    /* JADX INFO: renamed from: vf */
    public static String m37085vf() {
        m37081i();
        return f35649vf.getPath();
    }

    /* JADX INFO: renamed from: a */
    public static String m37074a() {
        Application appApplication = Zeus.getAppApplication();
        if (f35647a == null) {
            File downloadDir = GlobalParam.getInstance().getDownloadDir();
            if (downloadDir == null) {
                downloadDir = new File(appApplication.getFilesDir(), ".pangle" + C10766g.f49237a);
            }
            f35647a = downloadDir;
        }
        return m37086vf(f35647a);
    }

    /* JADX INFO: renamed from: t */
    public static String m37083t() {
        Application appApplication = Zeus.getAppApplication();
        if (f35648t == null) {
            f35648t = new File(appApplication.getFilesDir(), ".pangle" + C10766g.f49241vf);
        }
        return m37086vf(f35648t);
    }

    /* JADX INFO: renamed from: dt */
    public static String m37076dt() {
        Application appApplication = Zeus.getAppApplication();
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return null;
            }
            File externalFilesDir = appApplication.getExternalFilesDir(".pangle" + C10766g.f49237a);
            if (externalFilesDir != null) {
                return m37086vf(externalFilesDir);
            }
            return null;
        } catch (Exception e) {
            C7565w.m32366vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m37088vf(String str, int i) {
        m37081i();
        File file = f35649vf;
        String[] strArr = {str, "version-".concat(String.valueOf(i))};
        for (int i2 = 0; i2 < 2; i2++) {
            String str2 = strArr[i2];
            if (!TextUtils.isEmpty(str2)) {
                file = new File(file, str2);
            }
        }
        if (file != null) {
            return file.getPath();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static String m37087vf(String str) {
        return m37090vf(str);
    }

    /* JADX INFO: renamed from: a */
    public static String m37075a(String str, int i) {
        return new File(m37090vf(str, "version-".concat(String.valueOf(i)), "apk"), "base-1.apk").getPath();
    }

    /* JADX INFO: renamed from: t */
    public static String m37084t(String str, int i) {
        if (C10890g.m53129ju()) {
            return m37090vf(str, "version-".concat(String.valueOf(i)), "apk", "oat", C10755a.m52773vf());
        }
        return m37090vf(str, "version-".concat(String.valueOf(i)), "dalvik-cache");
    }

    /* JADX INFO: renamed from: dt */
    public static String m37077dt(String str, int i) {
        return m37090vf(str, "version-".concat(String.valueOf(i)), "lib");
    }

    /* JADX INFO: renamed from: i */
    public static String m37080i(String str, int i) {
        return new File(m37090vf(str, "version-".concat(String.valueOf(i)), "apk", "temp"), "base-1.apk").getPath();
    }

    /* JADX INFO: renamed from: w */
    public static String m37091w(String str, int i) {
        return new File(m37090vf(str, "version-".concat(String.valueOf(i)), "apk")).getPath();
    }

    /* JADX INFO: renamed from: mj */
    public static String m37082mj(String str, int i) {
        return new File(m37090vf(str, "version-".concat(String.valueOf(i)), "apk", "temp")).getPath();
    }

    /* JADX INFO: renamed from: y */
    public static String m37092y(String str, int i) {
        if (C10890g.m53129ju()) {
            return m37090vf(str, "version-".concat(String.valueOf(i)), "apk", "temp", "oat", C10755a.m52773vf());
        }
        return m37090vf(str, "version-".concat(String.valueOf(i)), "dalvik-cache");
    }

    /* JADX INFO: renamed from: g */
    public static boolean m37079g(@NonNull String str, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(m37085vf());
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append("version-");
        sb.append(i);
        return new File(sb.toString()).exists();
    }

    /* JADX INFO: renamed from: vf */
    public static String m37089vf(String str, int i, String str2) {
        return new File(m37090vf(str, "version-".concat(String.valueOf(i)), "dex"), str2).getPath();
    }

    /* JADX INFO: renamed from: fo */
    public static File[] m37078fo(String str, int i) {
        String strM37090vf = m37090vf(str, "version-".concat(String.valueOf(i)), "dex");
        if (TextUtils.isEmpty(strM37090vf)) {
            return null;
        }
        return new File(strM37090vf).listFiles(new FileFilter() { // from class: com.byazt.hwu.t.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file.isFile() && file.getName().endsWith(".dex");
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public static String m37093z(String str, int i) {
        return new File(m37090vf(str, "version-".concat(String.valueOf(i)), WeexContainerFragment.KEY_CONFIG), "config.json").getPath();
    }
}
