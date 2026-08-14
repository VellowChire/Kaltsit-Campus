package com.taobao.themis.web.external;

import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IWebControllerExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016JP\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0012"}, m86443d2 = {"Lcom/taobao/themis/web/external/WebGestureListener;", "", "dispatchTouchEvent", "", "event", "Landroid/view/MotionEvent;", "overScrollBy", "deltaX", "", "deltaY", "scrollX", "scrollY", "scrollRangeX", "scrollRangeY", "maxOverScrollX", "maxOverScrollY", "isTouchEvent", "", "themis_web_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public interface WebGestureListener {

    /* JADX INFO: compiled from: IWebControllerExtension.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static void dispatchTouchEvent(@NotNull WebGestureListener webGestureListener, @Nullable MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(webGestureListener, "this");
        }

        public static void overScrollBy(@NotNull WebGestureListener webGestureListener, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
            Intrinsics.checkNotNullParameter(webGestureListener, "this");
        }
    }

    void dispatchTouchEvent(@Nullable MotionEvent event);

    void overScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent);
}
