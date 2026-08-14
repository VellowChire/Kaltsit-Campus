package com.byazt.xlv;

import android.content.Context;
import android.content.SharedPreferences;
import com.byazt.p335du.C7565w;
import com.byazt.p610qo.C9628w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10890g;
import com.bytedance.pangle.util.MethodUtils;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.byazt.xlv.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1009, 63})
public class C10755a {

    /* JADX INFO: renamed from: a */
    public static int f49185a = 2;

    /* JADX INFO: renamed from: vf */
    public static int f49186vf = 1;

    /* JADX INFO: renamed from: vf */
    public static SharedPreferences m52772vf(Context context) {
        return C9628w.getKVStore(context.getApplicationContext(), "plugin_oat_info", 0);
    }

    /* JADX INFO: renamed from: vf */
    public static String[] m52777vf(String str, String str2, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("dex2oat");
        arrayList.add("--runtime-arg");
        arrayList.add("-classpath");
        arrayList.add("--runtime-arg");
        arrayList.add("&");
        arrayList.add("--instruction-set=" + m52773vf());
        if (i == f49186vf) {
            if (C10890g.m53129ju()) {
                arrayList.add("--compiler-filter=quicken");
            } else {
                arrayList.add("--compiler-filter=interpret-only");
            }
        } else if (i == f49185a) {
            arrayList.add("--compiler-filter=speed");
        }
        arrayList.add("--dex-file=".concat(String.valueOf(str)));
        arrayList.add("--oat-file=".concat(String.valueOf(str2)));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: renamed from: vf */
    public static String m52773vf() {
        try {
            return (String) MethodUtils.invokeStaticMethod(Class.forName("dalvik.system.VMRuntime"), "getCurrentInstructionSet", new Object[0]);
        } catch (Exception e) {
            C7565w.m32366vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m52774vf(String str) {
        String strSubstring = str.substring(str.lastIndexOf("/") + 1);
        String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf("."));
        if (".dex".equals(strSubstring2)) {
            return strSubstring;
        }
        if (".zip".equals(strSubstring2) || ".apk".equals(strSubstring2)) {
            return strSubstring.replace(strSubstring2, ".odex");
        }
        return strSubstring + ".odex";
    }

    /* JADX INFO: renamed from: a */
    public static String m52771a(String str) {
        String strSubstring = str.substring(str.lastIndexOf("."));
        if (".dex".equals(strSubstring)) {
            return strSubstring;
        }
        if (".zip".equals(strSubstring) || ".apk".equals(strSubstring)) {
            return ".odex";
        }
        return str + ".odex";
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m52775vf(String str, String str2) {
        return C10759vf.m52804vf(m52777vf(str, str2, f49186vf));
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m52776vf(String... strArr) {
        for (String str : strArr) {
            File file = new File(str);
            if (!file.exists() || !C10760w.m52811vf(file)) {
                return false;
            }
        }
        return true;
    }
}
