package com.tmall.campus.and.main;

import com.didi.drouter.annotation.Service;
import com.tmall.campus.and.main.manager.MainTabManager;
import com.tmall.campus.route.IMainTabConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: MainTabConfigService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Service(function = {IMainTabConfig.class})
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/and/main/MainTabConfigService;", "Lcom/tmall/campus/route/IMainTabConfig;", "()V", "existMallAndCommunityTab", "", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MainTabConfigService implements IMainTabConfig {
    @Override // com.tmall.campus.route.IMainTabConfig
    public boolean existMallAndCommunityTab() {
        MainTabManager mainTabManager = MainTabManager.INSTANCE;
        return mainTabManager.enableCommunityTab() && mainTabManager.enableWdTab();
    }
}
