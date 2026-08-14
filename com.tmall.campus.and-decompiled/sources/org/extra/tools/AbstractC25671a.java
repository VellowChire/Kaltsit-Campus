package org.extra.tools;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.extra.relinker.AbstractC25654c;

/* JADX INFO: renamed from: org.extra.tools.a */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC25671a {

    /* JADX INFO: renamed from: a */
    public static final String f78519a = "a";

    /* JADX INFO: renamed from: b */
    public static Context f78520b;

    /* JADX INFO: renamed from: a */
    public static Context m86679a() {
        return f78520b;
    }

    /* JADX INFO: renamed from: b */
    public static void m86683b(String str) {
        try {
            f78520b = ((Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext();
        } catch (Exception unused) {
        }
        m86682b(f78520b, str);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m86684c(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                AbstractC25654c.m86649a(context, str);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86681a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            System.loadLibrary(str);
            return true;
        } catch (Throwable th) {
            Log.i(f78519a, "loadLibrary " + str + " fail! Error: " + th.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m86682b(Context context, String str) {
        if (m86681a(str) || m86680a(context, str)) {
            return;
        }
        m86684c(context, str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86680a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            System.load((context.getApplicationInfo().dataDir + "/lib") + File.separator + "lib" + str + ".so");
            return true;
        } catch (Throwable th) {
            Log.i(f78519a, "load  fail! Error: " + th.getMessage());
            return false;
        }
    }
}
