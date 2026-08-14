package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import com.kwad.sdk.core.p1107d.C14994c;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.Closeable;

/* JADX INFO: renamed from: com.kwad.sdk.utils.by */
/* JADX INFO: loaded from: classes5.dex */
public final class C15599by {
    private static final Handler brv = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: oe */
    private static long f59718oe = 400;

    public static void runOnUiThread(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            brv.post(runnable);
        }
    }

    public static void postOnUiThread(Runnable runnable) {
        brv.post(runnable);
    }

    public static void runOnUiThreadDelay(Runnable runnable, long j) {
        brv.postDelayed(runnable, j);
    }

    /* JADX INFO: renamed from: b */
    public static void m71278b(Runnable runnable) {
        brv.removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: a */
    public static void m71276a(Runnable runnable, Object obj, long j) {
        Handler handler = brv;
        Message messageObtain = Message.obtain(handler, runnable);
        messageObtain.obj = obj;
        handler.sendMessageDelayed(messageObtain, j);
    }

    /* JADX INFO: renamed from: s */
    public static void m71282s(Object obj) {
        brv.removeCallbacksAndMessages(obj);
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public static void m71275a(Context context, Vibrator vibrator) {
        vibrate(context, vibrator, f59718oe);
    }

    @SuppressLint({"MissingPermission"})
    public static void vibrate(Context context, Vibrator vibrator, long j) {
        if (vibrator != null) {
            try {
                if (C15568aw.m71051aA(context, "android.permission.VIBRATE") == 0) {
                    vibrator.vibrate(VibrationEffect.createOneShot(j, -1));
                }
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: b */
    public static void m71277b(Context context, Vibrator vibrator) {
        if (vibrator == null || C15568aw.m71051aA(context, "android.permission.VIBRATE") != 0) {
            return;
        }
        vibrator.cancel();
    }

    /* JADX INFO: renamed from: c */
    public static void m71279c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ir */
    public static boolean m71281ir(String str) {
        return TextUtils.isEmpty(str) || str.contains(TextNode.PADDING_TEXT) || !URLUtil.isNetworkUrl(str);
    }

    /* JADX INFO: renamed from: y */
    public static String m71284y(Throwable th) {
        try {
            String stackTraceString = Log.getStackTraceString(th);
            return TextUtils.isEmpty(stackTraceString) ? th.toString() : stackTraceString;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m71280e(DialogInterface dialogInterface) {
        try {
            dialogInterface.dismiss();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m71283t(Object obj) {
        brv.removeCallbacksAndMessages(obj);
    }
}
