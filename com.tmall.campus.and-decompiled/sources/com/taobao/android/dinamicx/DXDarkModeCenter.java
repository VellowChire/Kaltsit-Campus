package com.taobao.android.dinamicx;

import android.content.Context;
import android.os.Build;
import android.view.View;
import androidx.annotation.ColorInt;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public class DXDarkModeCenter {
    public static final int DRAW_TYPE_BACKGROUND = 1;
    public static final int DRAW_TYPE_TEXT = 0;
    public static final int DRAW_TYPE_UNSPECIFIED = 2;
    static IDXDarkModeInterface dxDarkModeInterface;
    static boolean enableDarkModeSupport;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXDrawType {
    }

    public static boolean isDark(DXRuntimeContext dXRuntimeContext) {
        DinamicXEngine engine;
        if (dXRuntimeContext != null && (engine = dXRuntimeContext.getEngine()) != null && engine.getIdxDarkModeInterface() != null) {
            Context context = dXRuntimeContext.getContext();
            IDXDarkModeInterface idxDarkModeInterface = engine.getIdxDarkModeInterface();
            if (context == null) {
                context = DinamicXEngine.getApplicationContext();
            }
            return idxDarkModeInterface.isDark(context);
        }
        if (hasSwitchInterface()) {
            return dxDarkModeInterface.isDark(DinamicXEngine.getApplicationContext());
        }
        return (DinamicXEngine.getApplicationContext().getResources().getConfiguration().uiMode & 48) == 32;
    }

    @ColorInt
    public static int switchDarkModeColor(int i, @ColorInt int i2) {
        IDXDarkModeInterface iDXDarkModeInterface = dxDarkModeInterface;
        return iDXDarkModeInterface != null ? iDXDarkModeInterface.switchDarkModeColor(i, i2) : i2;
    }

    public static boolean isSupportDarkMode() {
        return enableDarkModeSupport;
    }

    public static boolean hasSwitchInterface() {
        return dxDarkModeInterface != null;
    }

    public static void disableForceDark(DXRuntimeContext dXRuntimeContext, View view) {
        DinamicXEngine engine;
        if (dXRuntimeContext != null && (engine = dXRuntimeContext.getEngine()) != null && engine.getIdxDarkModeInterface() != null) {
            engine.getIdxDarkModeInterface().disableForceDark(view);
        } else if (hasSwitchInterface()) {
            dxDarkModeInterface.disableForceDark(view);
        } else if (Build.VERSION.SDK_INT >= 29) {
            view.setForceDarkAllowed(false);
        }
    }
}
