package com.taobao.android.weex_ability;

import com.taobao.android.weex.module.WeexModuleManager;
import com.taobao.android.weex_ability.connection.MUSConnectionModule;
import com.taobao.android.weex_ability.modules.WXAPMModule;
import com.taobao.android.weex_ability.modules.WeexMegaBridgeModule;
import com.taobao.android.weex_ability.modules.WeexZipModule;
import com.taobao.android.weex_ability.mtop.MUSMtopModule;
import com.taobao.android.weex_ability.page.AliMSNavigationBarModule;
import com.taobao.android.weex_ability.page.AliMUSPageModule;
import com.taobao.android.weex_ability.page.MUSEventModule;
import com.taobao.android.weex_ability.page.MUSLiteAppModule;
import com.taobao.android.weex_ability.windvane.WXWindVaneModule;
import com.taobao.android.weex_framework.MUSEngine;
import com.taobao.android.weex_framework.monitor.IOrangeModuleInvoke;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: classes6.dex */
public class AliMUSEngine {
    private static volatile boolean sInit = false;

    public static synchronized void init() {
        if (sInit) {
            return;
        }
        sInit = true;
        MUSMonitor.setOrangeModuleInvoke(new IOrangeModuleInvoke() { // from class: com.taobao.android.weex_ability.AliMUSEngine.1
            @Override // com.taobao.android.weex_framework.monitor.IOrangeModuleInvoke
            public boolean isOpenModuleInvoke() {
                try {
                    return "true".equals(OrangeConfig.getInstance().getConfig("open_ability_common", "open_ability_monitor", "true"));
                } catch (Throwable unused) {
                    return false;
                }
            }
        });
        WeexModuleManager.registerInnerModule(WXAPMModule.NAME, WXAPMModule.class);
        WeexModuleManager.registerInnerModule("windvane", WXWindVaneModule.class);
        WeexModuleManager.registerInnerModule(WXUserTrackModule.NAME, WXUserTrackModule.class);
        WeexModuleManager.registerInnerModule(WXBroadcastModule.NAME, WXBroadcastModule.class);
        MUSEngine.registerModule("mtop", MUSMtopModule.class);
        MUSEngine.registerModule(MUSConnectionModule.NAME, MUSConnectionModule.class);
        MUSEngine.registerModule(AliMSNavigationBarModule.NAME, AliMSNavigationBarModule.class);
        MUSEngine.registerModule(AliMUSPageModule.NAME, AliMUSPageModule.class);
        MUSEngine.registerModule("share", AliMUShareModule.class);
        MUSEngine.registerModule("event", MUSEventModule.class);
        MUSEngine.registerModule(MUSLiteAppModule.NAME, MUSLiteAppModule.class);
        MUSEngine.registerModule(WeexZipModule.NAME, WeexZipModule.class);
        try {
            WeexModuleManager.registerInnerModule(WeexMegaBridgeModule.NAME, WeexMegaBridgeModule.class);
        } catch (Throwable th) {
            MUSLog.m78524e(MUSLog.exceptionToMsg(th));
        }
    }
}
