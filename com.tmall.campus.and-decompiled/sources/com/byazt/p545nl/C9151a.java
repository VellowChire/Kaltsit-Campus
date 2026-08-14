package com.byazt.p545nl;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.p335du.C7565w;
import com.byazt.p610qo.C9628w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.FileFilter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.byazt.nl.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1029, 63})
public final class C9151a {
    /* JADX INFO: renamed from: vf */
    private static File m42949vf(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: vf */
    public static File m42946vf(Context context) {
        return m42949vf(new File(context.getFilesDir(), "pangle_com.byted.pangle"));
    }

    /* JADX INFO: renamed from: vf */
    public static File m42947vf(Context context, String str) {
        return m42949vf(new File(context.getExternalFilesDir(str), "pangle_com.byted.pangle"));
    }

    /* JADX INFO: renamed from: a */
    public static File m42943a(Context context) {
        return m42949vf(new File(context.getCacheDir(), "pangle_com.byted.pangle"));
    }

    /* JADX INFO: renamed from: t */
    public static File m42945t(Context context) {
        return m42949vf(new File(context.getExternalCacheDir(), "pangle_com.byted.pangle"));
    }

    /* JADX INFO: renamed from: vf */
    public static File m42948vf(Context context, String str, int i) {
        return i == 0 ? m42949vf(new File(context.getDir(str, i), "pangle_com.byted.pangle")) : context.getDir(str, i);
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m42942a(Context context, String str, int i) {
        return i == 0 ? C9628w.getKVStore(context, m42950vf(str), i) : C9628w.getKVStore(context, str, i);
    }

    /* JADX INFO: renamed from: vf */
    private static String m42950vf(String str) {
        return "pangle_com.byted.pangle_" + str;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m42944dt(Context context) {
        File file = new File(context.getFilesDir(), "/pangle_p/com.byted.pangle");
        if (!file.exists()) {
            return false;
        }
        final StringBuilder sb = new StringBuilder("^version-(\\d+)$");
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.byazt.nl.a.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                if (file2 == null) {
                    return false;
                }
                try {
                    Matcher matcher = Pattern.compile(sb.toString()).matcher(file2.getName());
                    String strGroup = matcher.find() ? matcher.group() : "";
                    if (!TextUtils.isEmpty(strGroup)) {
                        if (Integer.parseInt(strGroup.substring(8)) > 7611) {
                            return true;
                        }
                    }
                    return false;
                } catch (Exception e) {
                    C7565w.m32366vf(e);
                    return file2.getName().matches(sb.toString());
                }
            }
        });
        return (fileArrListFiles == null || fileArrListFiles.length == 0) ? false : true;
    }
}
