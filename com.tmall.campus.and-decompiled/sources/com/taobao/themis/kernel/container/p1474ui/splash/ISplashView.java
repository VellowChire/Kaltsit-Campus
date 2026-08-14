package com.taobao.themis.kernel.container.p1474ui.splash;

import com.taobao.themis.kernel.TMSError;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ISplashView.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ISplashView {

    /* JADX INFO: compiled from: ISplashView.kt */
    public enum Status {
        LAUNCH,
        LOADING,
        ERROR,
        EXIT
    }

    void exit();

    void onLaunchError(@NotNull TMSError tMSError, @Nullable Map<String, String> map);

    void showLaunch();
}
