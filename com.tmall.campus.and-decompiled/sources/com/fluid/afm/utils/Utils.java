package com.fluid.afm.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.NonNull;
import com.fluid.afm.ContextHolder;
import com.fluid.afm.func.Callback;
import com.fluid.afm.handler.EventHandlerManager;
import java.util.concurrent.ThreadPoolExecutor;
import org.commonmark.node.Node;

/* JADX INFO: loaded from: classes4.dex */
public class Utils {
    public static final float FONT_HEIGHT_IN_LINE = 0.8888889f;
    public static final float FONT_SPACING_IN_LINE = 0.11111111f;
    private static final String TAG = "Utils";
    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static Integer screenWidth = null;
    private static Integer screenHeight = null;

    public static int dpToPx(float f) {
        return dpToPx(ContextHolder.getContext(), f);
    }

    public static int dpToPx(Context context, float f) {
        if (context != null) {
            return Math.round(f * context.getResources().getDisplayMetrics().density);
        }
        MDLogger.m55716i(TAG, "dpToPx context == null, return dp*2");
        return Math.round(f * 2.0f);
    }

    public static float rpxToPx(float f) {
        return rpxToPx(f, ContextHolder.getContext());
    }

    public static float rpxToPx(float f, Context context) {
        return f * (context.getResources().getDisplayMetrics().widthPixels / 750.0f);
    }

    public static boolean isNumeric(String str) {
        return str != null && str.matches("[0-9]+");
    }

    public static boolean runOnUiThread(View view, Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        try {
            if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
                runnable.run();
                return true;
            }
            if (view != null) {
                view.post(runnable);
                return true;
            }
            MAIN_HANDLER.post(runnable);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static Drawable loadImageSync(Context context, String str, Drawable drawable) throws InterruptedException {
        Drawable drawableLoadImageSync = EventHandlerManager.getImageHandler().loadImageSync(context, str);
        return drawableLoadImageSync == null ? drawable : drawableLoadImageSync;
    }

    public static Drawable loadImageSync(Context context, String str, int i, int i2, Drawable drawable) throws InterruptedException {
        Drawable drawableLoadImageSync = EventHandlerManager.getImageHandler().loadImageSync(context, str, i, i2);
        return drawableLoadImageSync == null ? drawable : drawableLoadImageSync;
    }

    public static int getScreenWidth() {
        return getScreenWidth(ContextHolder.getContext());
    }

    public static int getScreenWidth(Context context) {
        if (screenWidth == null) {
            screenWidth = Integer.valueOf(context.getResources().getDisplayMetrics().widthPixels);
        }
        return screenWidth.intValue();
    }

    public static int getScreenHeight() {
        return getScreenHeight(ContextHolder.getContext());
    }

    public static int getScreenHeight(Context context) {
        if (screenHeight == null) {
            screenHeight = Integer.valueOf(context.getResources().getDisplayMetrics().heightPixels);
        }
        return screenHeight.intValue();
    }

    public static ThreadPoolExecutor acquireNormalThreadPoolExecutor() {
        return EventHandlerManager.getBackgroundTaskHandler().acquireNormalThreadPoolExecutor();
    }

    public static float getDensity(Context context) {
        if (context != null) {
            return context.getResources().getDisplayMetrics().density;
        }
        return 3.0f;
    }

    public static void loadImageAsyn(Context context, String str, Callback<Drawable> callback) {
        EventHandlerManager.getImageHandler().loadImage(context, str, callback);
    }

    public static void loadImageAsyn(Context context, String str, int i, int i2, Callback<Drawable> callback) {
        EventHandlerManager.getImageHandler().loadImage(context, str, i, i2, callback);
    }

    public static Resources getResources() {
        return ContextHolder.getContext().getResources();
    }

    public static boolean isInTableNode(@NonNull Node node) {
        return isInTableNode(node, 0);
    }

    private static boolean isInTableNode(@NonNull Node node, int i) {
        Node parent = node.getParent();
        if (parent != null && parent.getClass().getSimpleName().equals("TableCell")) {
            return true;
        }
        if (parent == null || i >= 5) {
            return false;
        }
        return isInTableNode(parent, i + 1);
    }
}
