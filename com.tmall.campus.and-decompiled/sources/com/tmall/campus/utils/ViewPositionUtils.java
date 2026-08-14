package com.tmall.campus.utils;

import android.view.MotionEvent;
import android.view.View;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ViewPositionUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/utils/ViewPositionUtils;", "", "()V", "getSideOfScreen", "Lcom/tmall/campus/utils/ViewPositionUtils$ViewSide;", "view", "Landroid/view/View;", "isClickInView", "", "v", "event", "Landroid/view/MotionEvent;", "ViewSide", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ViewPositionUtils {

    @NotNull
    public static final ViewPositionUtils INSTANCE = new ViewPositionUtils();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ViewPositionUtils.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/utils/ViewPositionUtils$ViewSide;", "", "(Ljava/lang/String;I)V", "LEFT", "RIGHT", "UNDEFINED", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class ViewSide {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ViewSide[] $VALUES;
        public static final ViewSide LEFT = new ViewSide("LEFT", 0);
        public static final ViewSide RIGHT = new ViewSide("RIGHT", 1);
        public static final ViewSide UNDEFINED = new ViewSide("UNDEFINED", 2);

        private static final /* synthetic */ ViewSide[] $values() {
            return new ViewSide[]{LEFT, RIGHT, UNDEFINED};
        }

        @NotNull
        public static EnumEntries<ViewSide> getEntries() {
            return $ENTRIES;
        }

        public static ViewSide valueOf(String str) {
            return (ViewSide) Enum.valueOf(ViewSide.class, str);
        }

        public static ViewSide[] values() {
            return (ViewSide[]) $VALUES.clone();
        }

        private ViewSide(String str, int i) {
        }

        static {
            ViewSide[] viewSideArr$values = $values();
            $VALUES = viewSideArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(viewSideArr$values);
        }
    }

    @NotNull
    public final ViewSide getSideOfScreen(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!view.isAttachedToWindow()) {
            return ViewSide.UNDEFINED;
        }
        int screenWidth = DeviceUtils.INSTANCE.getScreenWidth() / 2;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int width = iArr[0] + (view.getWidth() / 2);
        if (width < screenWidth) {
            return ViewSide.LEFT;
        }
        if (width >= screenWidth) {
            return ViewSide.RIGHT;
        }
        return ViewSide.UNDEFINED;
    }

    public final boolean isClickInView(@Nullable View v, @Nullable MotionEvent event) {
        if (v == null) {
            return false;
        }
        int[] iArr = {0, 0};
        v.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return event != null && event.getRawX() > ((float) i) && event.getRawX() < ((float) (v.getWidth() + i)) && event.getRawY() > ((float) i2) && event.getRawY() < ((float) (v.getHeight() + i2));
    }
}
