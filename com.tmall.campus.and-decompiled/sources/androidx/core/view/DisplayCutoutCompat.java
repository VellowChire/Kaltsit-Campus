package androidx.core.view;

import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.Insets;
import androidx.core.os.BuildCompat;
import androidx.core.util.ObjectsCompat;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DisplayCutoutCompat {
    private final Object mDisplayCutout;

    public DisplayCutoutCompat(Rect safeInsets, List<Rect> boundingRects) {
        this(Build.VERSION.SDK_INT >= 28 ? DisplayCutoutCompat$$ExternalSyntheticApiModelOutline7.m194m(safeInsets, boundingRects) : null);
    }

    public DisplayCutoutCompat(@NonNull Insets safeInsets, @Nullable Rect boundLeft, @Nullable Rect boundTop, @Nullable Rect boundRight, @Nullable Rect boundBottom, @NonNull Insets waterfallInsets) {
        this(constructDisplayCutout(safeInsets, boundLeft, boundTop, boundRight, boundBottom, waterfallInsets));
    }

    private static DisplayCutout constructDisplayCutout(@NonNull Insets safeInsets, @Nullable Rect boundLeft, @Nullable Rect boundTop, @Nullable Rect boundRight, @Nullable Rect boundBottom, @NonNull Insets waterfallInsets) {
        if (BuildCompat.isAtLeastR()) {
            DisplayCutoutCompat$$ExternalSyntheticApiModelOutline10.m188m();
            return DisplayCutoutCompat$$ExternalSyntheticApiModelOutline8.m195m(safeInsets.toPlatformInsets(), boundLeft, boundTop, boundRight, boundBottom, waterfallInsets.toPlatformInsets());
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            DisplayCutoutCompat$$ExternalSyntheticApiModelOutline10.m188m();
            return DisplayCutoutCompat$$ExternalSyntheticApiModelOutline9.m196m(safeInsets.toPlatformInsets(), boundLeft, boundTop, boundRight, boundBottom);
        }
        if (i < 28) {
            return null;
        }
        Rect rect = new Rect(safeInsets.left, safeInsets.f79079top, safeInsets.right, safeInsets.bottom);
        ArrayList arrayList = new ArrayList();
        if (boundLeft != null) {
            arrayList.add(boundLeft);
        }
        if (boundTop != null) {
            arrayList.add(boundTop);
        }
        if (boundRight != null) {
            arrayList.add(boundRight);
        }
        if (boundBottom != null) {
            arrayList.add(boundBottom);
        }
        return DisplayCutoutCompat$$ExternalSyntheticApiModelOutline7.m194m(rect, arrayList);
    }

    private DisplayCutoutCompat(Object displayCutout) {
        this.mDisplayCutout = displayCutout;
    }

    public int getSafeInsetTop() {
        if (Build.VERSION.SDK_INT >= 28) {
            return DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0.m186m(this.mDisplayCutout).getSafeInsetTop();
        }
        return 0;
    }

    public int getSafeInsetBottom() {
        if (Build.VERSION.SDK_INT >= 28) {
            return DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0.m186m(this.mDisplayCutout).getSafeInsetBottom();
        }
        return 0;
    }

    public int getSafeInsetLeft() {
        if (Build.VERSION.SDK_INT >= 28) {
            return DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0.m186m(this.mDisplayCutout).getSafeInsetLeft();
        }
        return 0;
    }

    public int getSafeInsetRight() {
        if (Build.VERSION.SDK_INT >= 28) {
            return DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0.m186m(this.mDisplayCutout).getSafeInsetRight();
        }
        return 0;
    }

    @NonNull
    public List<Rect> getBoundingRects() {
        if (Build.VERSION.SDK_INT >= 28) {
            return DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0.m186m(this.mDisplayCutout).getBoundingRects();
        }
        return Collections.emptyList();
    }

    @NonNull
    public Insets getWaterfallInsets() {
        if (BuildCompat.isAtLeastR()) {
            return Insets.toCompatInsets(DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0.m186m(this.mDisplayCutout).getWaterfallInsets());
        }
        return Insets.NONE;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || DisplayCutoutCompat.class != o.getClass()) {
            return false;
        }
        return ObjectsCompat.equals(this.mDisplayCutout, ((DisplayCutoutCompat) o).mDisplayCutout);
    }

    public int hashCode() {
        Object obj = this.mDisplayCutout;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.mDisplayCutout + C3781i.f5608d;
    }

    public static DisplayCutoutCompat wrap(Object displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new DisplayCutoutCompat(displayCutout);
    }

    @RequiresApi(api = 28)
    public DisplayCutout unwrap() {
        return DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0.m186m(this.mDisplayCutout);
    }
}
