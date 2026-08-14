package com.tmall.campus.route;

import com.didi.drouter.api.DRouter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MainTabConfigUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/route/MainTabConfigUtils;", "", "()V", "mainTabConfig", "", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MainTabConfigUtils {

    @NotNull
    public static final MainTabConfigUtils INSTANCE = new MainTabConfigUtils();

    public final boolean mainTabConfig() {
        IMainTabConfig iMainTabConfig = (IMainTabConfig) DRouter.build(IMainTabConfig.class).getService(new Object[0]);
        if (iMainTabConfig != null) {
            return iMainTabConfig.existMallAndCommunityTab();
        }
        return false;
    }
}
