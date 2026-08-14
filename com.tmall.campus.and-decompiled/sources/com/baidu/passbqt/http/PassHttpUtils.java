package com.baidu.passbqt.http;

import android.util.Log;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class PassHttpUtils {

    /* JADX INFO: renamed from: b */
    public static final String f22070b = "PassHttpUtils";

    /* JADX INFO: renamed from: c */
    public static final Pattern f22071c = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* JADX INFO: renamed from: a */
    public static boolean f22069a = false;

    /* JADX INFO: renamed from: a */
    public static void m18893a(String str, String str2) {
        if (f22069a) {
            Log.e(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18892a(String str) {
        m18893a(f22070b, str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m18894b(String str) {
        return f22071c.matcher(str).matches();
    }
}
