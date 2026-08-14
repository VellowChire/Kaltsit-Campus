package com.taobao.android.abilitykit.ability.pop.render.util;

import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes6.dex */
public interface IGestureHandler {
    boolean onInterceptTouchEvent(@NonNull MotionEvent motionEvent, @NonNull View view);

    boolean onTouchEvent(@NonNull MotionEvent motionEvent, @NonNull View view);
}
