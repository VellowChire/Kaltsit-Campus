package p007cj.mobile.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class SPUtils {
    public static SharedPreferences.Editor editor;

    public static SharedPreferences.Editor getEditor(Context context) {
        if (editor == null) {
            editor = context.getSharedPreferences("cj_sp" + context.getPackageName(), 0).edit();
        }
        return editor;
    }

    public static int getGDTCount(Context context) {
        if (context == null) {
            return 0;
        }
        return context.getSharedPreferences("cj_sp" + context.getPackageName(), 0).getInt("gdt-reward" + new SimpleDateFormat(oOO000o.OooO00o).format(new Date()), 0);
    }

    public static int getIndex(Context context, String str) {
        if (context == null) {
            return 0;
        }
        return context.getSharedPreferences("cj_sp" + context.getPackageName(), 0).getInt(str + "index", 0);
    }

    public static int getInt(Context context, String str) {
        if (context == null) {
            return 0;
        }
        return context.getSharedPreferences("cj_sp" + context.getPackageName(), 0).getInt(str, 0);
    }

    public static String getString(Context context, String str) {
        if (context == null) {
            return "";
        }
        return context.getSharedPreferences("cj_sp" + context.getPackageName(), 0).getString(str, "");
    }

    public static void putGDTAddCount(final Context context) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.utils.SPUtils.4
            @Override // java.lang.Runnable
            public void run() {
                Context context2 = context;
                if (context2 == null) {
                    return;
                }
                int gDTCount = SPUtils.getGDTCount(context2);
                SharedPreferences.Editor editor2 = SPUtils.getEditor(context);
                editor2.putInt("gdt-reward" + new SimpleDateFormat(oOO000o.OooO00o).format(new Date()), gDTCount + 1);
                editor2.apply();
            }
        });
    }

    public static void putIndex(final Context context, final String str, final int i) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.utils.SPUtils.3
            @Override // java.lang.Runnable
            public void run() {
                Context context2 = context;
                if (context2 == null) {
                    return;
                }
                SharedPreferences.Editor editor2 = SPUtils.getEditor(context2);
                editor2.putInt(str + "index", i);
                editor2.apply();
            }
        });
    }

    public static void putInt(final Context context, final String str, final int i) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.utils.SPUtils.2
            @Override // java.lang.Runnable
            public void run() {
                Context context2 = context;
                if (context2 == null) {
                    return;
                }
                SharedPreferences.Editor editor2 = SPUtils.getEditor(context2);
                editor2.putInt(str, i);
                editor2.apply();
            }
        });
    }

    public static void putString(final Context context, final String str, final String str2) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.utils.SPUtils.1
            @Override // java.lang.Runnable
            public void run() {
                Context context2 = context;
                if (context2 == null) {
                    return;
                }
                SharedPreferences.Editor editor2 = SPUtils.getEditor(context2);
                editor2.putString(str, str2);
                editor2.apply();
            }
        });
    }
}
