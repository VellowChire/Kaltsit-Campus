package com.tmall.campus.utils;

import android.os.IBinder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseSoftKeyBoardHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\tJ\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bH&R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/utils/BaseSoftKeyBoardHelper;", "", "()V", "isKeyBoardShow", "", "()Z", "setKeyBoardShow", "(Z)V", "onSoftKeyBoardChangeListener", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "getOnSoftKeyBoardChangeListener", "()Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "setOnSoftKeyBoardChangeListener", "(Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;)V", "hideKeyboard", "", "token", "Landroid/os/IBinder;", "isShouldHideKeyboard", "view", "Landroid/view/View;", "event", "Landroid/view/MotionEvent;", "setListener", "listener", "showKeyboard", "editText", "Landroid/widget/EditText;", "Companion", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public abstract class BaseSoftKeyBoardHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public boolean isKeyBoardShow;

    @Nullable
    public SoftKeyBoardHelper.OnSoftKeyBoardChangeListener onSoftKeyBoardChangeListener;

    public abstract void hideKeyboard(@Nullable IBinder token);

    public abstract void showKeyboard(@NotNull EditText editText);

    /* JADX INFO: compiled from: BaseSoftKeyBoardHelper.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/utils/BaseSoftKeyBoardHelper$Companion;", "", "()V", "KEYBOARD_HEIGHT", "", "getKeyboardHeight", "", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final int getKeyboardHeight() {
            return ((Number) KVPreferences.INSTANCE.get("KeyboardHeight", 0)).intValue();
        }
    }

    @Nullable
    public final SoftKeyBoardHelper.OnSoftKeyBoardChangeListener getOnSoftKeyBoardChangeListener() {
        return this.onSoftKeyBoardChangeListener;
    }

    public final void setOnSoftKeyBoardChangeListener(@Nullable SoftKeyBoardHelper.OnSoftKeyBoardChangeListener onSoftKeyBoardChangeListener) {
        this.onSoftKeyBoardChangeListener = onSoftKeyBoardChangeListener;
    }

    /* JADX INFO: renamed from: isKeyBoardShow, reason: from getter */
    public final boolean getIsKeyBoardShow() {
        return this.isKeyBoardShow;
    }

    public final void setKeyBoardShow(boolean z) {
        this.isKeyBoardShow = z;
    }

    public final void setListener(@NotNull SoftKeyBoardHelper.OnSoftKeyBoardChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onSoftKeyBoardChangeListener = listener;
    }

    public final boolean isShouldHideKeyboard(@Nullable View view, @Nullable MotionEvent event) {
        if (view == null || !(view instanceof EditText)) {
            return false;
        }
        int[] iArr = {0, 0};
        EditText editText = (EditText) view;
        editText.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int height = editText.getHeight() + i2;
        int width = editText.getWidth() + i;
        if (event != null) {
            return event.getRawX() <= ((float) i) || event.getRawX() >= ((float) width) || event.getRawY() <= ((float) i2) || event.getRawY() >= ((float) height);
        }
        return false;
    }
}
