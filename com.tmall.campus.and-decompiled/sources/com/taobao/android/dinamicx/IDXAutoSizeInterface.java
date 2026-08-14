package com.taobao.android.dinamicx;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXAutoSizeInterface {
    public static final String LARGE = "large";
    public static final String MAX = "max";
    public static final String MEDIUM = "medium";
    public static final String MIN = "min";
    public static final String SMALL = "small";

    float getScalingRatio(@NonNull Activity activity);

    String getScreenType(@NonNull Context context);

    int getScreenWidth(Context context, boolean z);

    String getWindowType(@NonNull Activity activity);

    int getWindowWidth(@NonNull Activity activity);

    boolean isFoldDevice(Context context);

    boolean isPortraitLayout(@NonNull Context context);

    boolean isTablet(@NonNull Context context);
}
