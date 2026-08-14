package com.amap.api.col.p0933l;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: renamed from: com.amap.api.col.3l.ha */
/* JADX INFO: compiled from: SPConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3993ha {

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> f7187a = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static void m4859a(Context context, C3956fr c3956fr, String str, String str2) {
        if (c3956fr == null || TextUtils.isEmpty(c3956fr.m4505a())) {
            return;
        }
        String str3 = str + c3956fr.m4505a();
        f7187a.put(c3956fr.m4505a() + str, str2);
        if (context == null || TextUtils.isEmpty(str3) || TextUtils.isEmpty("d7afbc6a38848a6801f6e449f3ec8e53") || TextUtils.isEmpty(str2)) {
            return;
        }
        String strM4553g = C3957fs.m4553g(C3943fe.m4268a(C3957fs.m4537a(str2)));
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("d7afbc6a38848a6801f6e449f3ec8e53", 0).edit();
        editorEdit.putString(str3, strM4553g);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a */
    public static String m4858a(Context context, C3956fr c3956fr, String str) {
        if (c3956fr == null || TextUtils.isEmpty(c3956fr.m4505a())) {
            return null;
        }
        String str2 = f7187a.get(c3956fr.m4505a() + str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String str3 = str + c3956fr.m4505a();
        return (context == null || TextUtils.isEmpty(str3)) ? "" : C3957fs.m4528a(C3943fe.m4270b(C3957fs.m4547d(context.getSharedPreferences("d7afbc6a38848a6801f6e449f3ec8e53", 0).getString(str3, ""))));
    }
}
