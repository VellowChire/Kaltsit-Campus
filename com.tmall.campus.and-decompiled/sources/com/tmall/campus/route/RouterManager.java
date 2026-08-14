package com.tmall.campus.route;

import android.app.Application;
import com.didi.drouter.api.DRouter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RouterManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/route/RouterManager;", "", "()V", "initRouter", "", "application", "Landroid/app/Application;", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class RouterManager {

    @NotNull
    public static final RouterManager INSTANCE = new RouterManager();

    public final void initRouter(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        DRouter.init(application);
    }
}
