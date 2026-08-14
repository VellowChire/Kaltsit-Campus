package com.taobao.android.dinamicx_v4.animation;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXAnimation<T> {

    public interface OnAnimationListener<T> {
        void onSingleTargetAnimationEnd(@NonNull DXAnimatedValue<T> dXAnimatedValue, boolean z);

        void onSingleTargetAnimationStart(@NonNull DXAnimatedValue<T> dXAnimatedValue);
    }

    public interface TargetValueTransformer<T> {
        @NonNull
        T transformPropertyTargetValue(@NonNull String str, @NonNull View view, @NonNull T t);
    }

    void cancel();

    @NonNull
    IDXAnimationSpec<T> getAnimationSpec();

    @Nullable
    T getTargetValue();

    @Nullable
    List<DXAnimationTarget> getTargets();

    void setOnAnimationListener(@Nullable OnAnimationListener<T> onAnimationListener);

    void setTargetValue(@NonNull T t);

    void setTargetValueTransformer(@Nullable TargetValueTransformer<T> targetValueTransformer);

    void setTargets(@NonNull List<DXAnimationTarget> list);

    void start();
}
