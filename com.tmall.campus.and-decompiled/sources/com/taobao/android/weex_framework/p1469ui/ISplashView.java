package com.taobao.android.weex_framework.p1469ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface ISplashView {
    @Nullable
    View createSplashView(@NonNull Context context, @Nullable Bundle bundle);

    void transitionToFlutter(@NonNull Runnable runnable);
}
