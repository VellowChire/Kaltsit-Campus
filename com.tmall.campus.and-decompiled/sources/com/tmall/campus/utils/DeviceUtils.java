package com.tmall.campus.utils;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.location.LocationManager;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowManager;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.byazt.p549nr.BaseConstants;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DeviceUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b$\u0010%J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001a\u0010\u0019J!\u0010\u001c\u001a\u00020\u00132\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010#\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0004¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/utils/DeviceUtils;", "", "", "getScreenWidth", "()I", "getScreenHeight", "getStatusBarHeightInDP", "", "getLanguage", "()Ljava/lang/String;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "isLocationEnabled", "(Landroid/content/Context;)Z", "isBluetoothEnabled", "()Z", "Landroid/content/res/Configuration;", "configuration", "", "adjustFontScale", "(Landroid/content/Context;Landroid/content/res/Configuration;)V", "Landroid/app/Activity;", "activity", "forbiddenScreenshot", "(Landroid/app/Activity;)V", "resumeScreenshot", "packageName", "goToAppMarket", "(Landroid/content/Context;Ljava/lang/String;)V", "goCleanUpRom", "(Landroid/content/Context;)V", "screenW$delegate", "Lkotlin/Lazy;", "getScreenW", "screenW", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class DeviceUtils {

    @NotNull
    public static final DeviceUtils INSTANCE = new DeviceUtils();

    /* JADX INFO: renamed from: screenW$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy screenW = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.tmall.campus.utils.DeviceUtils$screenW$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf(DeviceUtils.INSTANCE.getScreenWidth());
        }
    });

    public final int getScreenW() {
        return ((Number) screenW.getValue()).intValue();
    }

    public final int getScreenWidth() {
        return AppInfo.getAppContext().getResources().getDisplayMetrics().widthPixels;
    }

    public final int getScreenHeight() {
        DisplayMetrics displayMetrics = AppInfo.getAppContext().getResources().getDisplayMetrics();
        return displayMetrics.heightPixels + ((int) (getStatusBarHeightInDP() * displayMetrics.density));
    }

    public final int getStatusBarHeightInDP() {
        Resources resources = AppInfo.getAppContext().getResources();
        if (resources.getIdentifier("status_bar_height", "dimen", "android") > 0) {
            return (int) (resources.getDimensionPixelSize(r1) / resources.getDisplayMetrics().density);
        }
        return 0;
    }

    @NotNull
    public final String getLanguage() {
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        return language;
    }

    public final boolean isLocationEnabled(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return ((LocationManager) systemService).isProviderEnabled(GeocodeSearch.GPS);
    }

    public final boolean isBluetoothEnabled() {
        return BluetoothAdapter.getDefaultAdapter().isEnabled();
    }

    public final void adjustFontScale(@NotNull Context context, @NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        if (configuration.fontScale == 1.0f) {
            return;
        }
        configuration.fontScale = 1.0f;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        Object systemService = context.getSystemService(AtomString.ATOM_EXT_window);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        displayMetrics.scaledDensity = configuration.fontScale * displayMetrics.density;
        context.getResources().updateConfiguration(configuration, displayMetrics);
    }

    public final void forbiddenScreenshot(@Nullable Activity activity) {
        Window window;
        if (AppInfo.INSTANCE.isAllowCodeScreenshot() || activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.addFlags(8192);
    }

    public final void resumeScreenshot(@Nullable Activity activity) {
        Window window;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.clearFlags(8192);
    }

    public static /* synthetic */ void goToAppMarket$default(DeviceUtils deviceUtils, Context context, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            context = AppInfo.getAppContext();
        }
        if ((i & 2) != 0) {
            str = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(str, "getPackageName(...)");
        }
        deviceUtils.goToAppMarket(context, str);
    }

    public final void goToAppMarket(@NotNull Context context, @NotNull String packageName) {
        Uri uri;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            if (InstallAppUtil.INSTANCE.isAppInstalled("com.xiaomi.market")) {
                uri = Uri.parse("market://details/detailmini?id=" + packageName);
            } else {
                uri = Uri.parse(BaseConstants.MARKET_PREFIX + packageName);
            }
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            String string = context.getResources().getString(R$string.no_market);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtils.showToast$default(string, 0, 2, null);
            e.printStackTrace();
        }
    }

    public final void goCleanUpRom(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            context.startActivity(new Intent("android.settings.INTERNAL_STORAGE_SETTINGS"));
        } catch (Exception unused) {
            String string = context.getResources().getString(R$string.open_storage_setting_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtils.showToast$default(string, 0, 2, null);
        }
    }
}
