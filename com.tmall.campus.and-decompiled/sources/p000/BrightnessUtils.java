package p000;

import android.app.Activity;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.MainThread;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BrightnessUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0007¨\u0006\u000b"}, m86443d2 = {"LBrightnessUtils;", "", "()V", "getCurrScreenBrightness", "", "activity", "Landroid/app/Activity;", "restoreLastBrightness", "", "updateScreenBrightness", "brightnessPercent", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BrightnessUtils {

    @NotNull
    public static final BrightnessUtils INSTANCE = new BrightnessUtils();

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    @MainThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateScreenBrightness(@Nullable Activity activity, float brightnessPercent) {
        WindowManager.LayoutParams attributes;
        if (activity != null) {
            try {
                Window window = activity.getWindow();
                attributes = window != null ? window.getAttributes() : null;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (attributes != null && getCurrScreenBrightness(activity) < brightnessPercent) {
            attributes.screenBrightness = brightnessPercent;
            Window window2 = activity.getWindow();
            if (window2 == null) {
                return;
            }
            window2.setAttributes(attributes);
        }
    }

    public final float getCurrScreenBrightness(Activity activity) {
        return (Settings.System.getInt(activity.getContentResolver(), "screen_brightness", 125) * 1.0f) / 255;
    }

    public final void restoreLastBrightness(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            Window window = activity.getWindow();
            WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
            if (attributes == null) {
                return;
            }
            attributes.screenBrightness = -1.0f;
            Window window2 = activity.getWindow();
            if (window2 == null) {
                return;
            }
            window2.setAttributes(attributes);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
