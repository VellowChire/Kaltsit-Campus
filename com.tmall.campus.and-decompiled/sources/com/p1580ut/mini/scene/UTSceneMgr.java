package com.p1580ut.mini.scene;

import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.module.plugin.UTPlugin;
import com.p1580ut.mini.module.plugin.UTPluginMgr;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class UTSceneMgr {
    public static void init() {
        UTPluginMgr.getInstance().registerPlugin(new UTPlugin() { // from class: com.ut.mini.scene.UTSceneMgr.1
            @Override // com.p1580ut.mini.module.plugin.UTPlugin
            public String getPluginName() {
                return "UTSceneTracker";
            }

            @Override // com.p1580ut.mini.module.plugin.UTPlugin
            public int[] getAttentionEventIds() {
                return new int[]{2001};
            }

            @Override // com.p1580ut.mini.module.plugin.UTPlugin
            public Map<String, String> onEventDispatch(String str, int i, String str2, String str3, String str4, Map<String, String> map) {
                return UTAnalytics.getInstance().getUTSceneTracker().eventDispatch(map);
            }
        });
    }
}
