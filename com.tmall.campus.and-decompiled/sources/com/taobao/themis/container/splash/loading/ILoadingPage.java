package com.taobao.themis.container.splash.loading;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ILoadingPage.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, m86443d2 = {"Lcom/taobao/themis/container/splash/loading/ILoadingPage;", "", "", "logo", "", "setLogo", "(Ljava/lang/String;)V", "name", "setAppName", "developer", "setDeveloper", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public interface ILoadingPage {
    void setAppName(@NotNull String name);

    void setDeveloper(@NotNull String developer);

    void setLogo(@NotNull String logo);
}
