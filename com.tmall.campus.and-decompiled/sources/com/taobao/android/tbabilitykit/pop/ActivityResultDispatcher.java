package com.taobao.android.tbabilitykit.pop;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ActivityCtnUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface ActivityResultDispatcher {
    void addListener(@NotNull ActivityResultListener activityResultListener);

    @NotNull
    List<ActivityResultListener> getListeners();

    void removeListener(@NotNull ActivityResultListener activityResultListener);

    /* JADX INFO: compiled from: ActivityCtnUtils.kt */
    public static final class DefaultImpls {
        public static void removeListener(@NotNull ActivityResultDispatcher activityResultDispatcher, @NotNull ActivityResultListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            activityResultDispatcher.getListeners().remove(listener);
        }

        public static void addListener(@NotNull ActivityResultDispatcher activityResultDispatcher, @NotNull ActivityResultListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            activityResultDispatcher.getListeners().add(listener);
        }
    }
}
