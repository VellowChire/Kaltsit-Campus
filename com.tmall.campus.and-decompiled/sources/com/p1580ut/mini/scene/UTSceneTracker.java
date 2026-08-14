package com.p1580ut.mini.scene;

import android.text.TextUtils;
import com.ali.user.mobile.utils.UTConstans;
import com.alibaba.analytics.utils.Logger;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTHitBuilders;
import com.p1580ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class UTSceneTracker {
    private static final String TAG = "UTSceneTracker";
    private Map<String, SceneInfo> mSceneInfoMap = new HashMap();

    public void beginScene(String str, Map<String, String> map, Map<String, String> map2) {
        Logger.m1865d(TAG, "beginScene", str, "properties", map, "propertiesRule", map2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mSceneInfoMap.containsKey(str)) {
            Logger.m1873w(TAG, "repeat beginScene", str);
            return;
        }
        this.mSceneInfoMap.put(str, new SceneInfo(str, map, map2));
        UTTrackerListenerMgr.getInstance().beginScene(str, map);
    }

    public void beginScene(String str, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        Logger.m1865d(TAG, "beginScene", str, "properties", map, "propertiesRule", map2, "tmpProperties", map3);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mSceneInfoMap.containsKey(str)) {
            Logger.m1873w(TAG, "repeat beginScene", str);
            return;
        }
        removeIllegalTmpProperties(map3);
        SceneInfo sceneInfo = new SceneInfo(str, map, map2);
        sceneInfo.updateTmpProperties(map3);
        this.mSceneInfoMap.put(str, sceneInfo);
        UTTrackerListenerMgr.getInstance().beginScene(str, map);
    }

    public void updateScene(String str, Map<String, String> map) {
        Logger.m1865d(TAG, "updateScene", str, "properties", map);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!this.mSceneInfoMap.containsKey(str)) {
            Logger.m1873w(TAG, "need beginScene", str);
            return;
        }
        SceneInfo sceneInfo = this.mSceneInfoMap.get(str);
        if (sceneInfo != null) {
            sceneInfo.updateProperties(map);
            UTTrackerListenerMgr.getInstance().updateScene(str, map);
        }
    }

    public void updateTmpScene(String str, Map<String, String> map) {
        Logger.m1865d(TAG, "updateTmpScene", str, "tmpProperties", map);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!this.mSceneInfoMap.containsKey(str)) {
            Logger.m1873w(TAG, "need beginScene", str);
            return;
        }
        SceneInfo sceneInfo = this.mSceneInfoMap.get(str);
        if (sceneInfo != null) {
            removeIllegalTmpProperties(map);
            sceneInfo.updateTmpProperties(map);
        }
    }

    public Map<String, String> endScene(String str) {
        Map<String, String> sceneProperties;
        Logger.m1865d(TAG, "endScene", str);
        HashMap map = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        SceneInfo sceneInfo = this.mSceneInfoMap.get(str);
        if (sceneInfo != null && (sceneProperties = sceneInfo.getSceneProperties()) != null && sceneProperties.size() > 0) {
            map = new HashMap(sceneProperties);
        }
        this.mSceneInfoMap.remove(str);
        UTTrackerListenerMgr.getInstance().endScene(str, map);
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str);
        uTCustomHitBuilder.setEventPage("UT_Scene");
        uTCustomHitBuilder.setProperties(map);
        UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
        return map;
    }

    public Map<String, String> eventDispatch(Map<String, String> map) {
        Map<String, SceneInfo> map2 = this.mSceneInfoMap;
        if (map2 == null || map2.size() < 1 || map == null || map.size() < 1) {
            return null;
        }
        HashMap map3 = new HashMap();
        Iterator<Map.Entry<String, SceneInfo>> it = this.mSceneInfoMap.entrySet().iterator();
        while (it.hasNext()) {
            SceneInfo value = it.next().getValue();
            if (value != null) {
                value.updatePropertiesByRule(map);
                Map<String, String> sceneProperties = value.getSceneProperties();
                if (sceneProperties != null) {
                    map3.putAll(sceneProperties);
                }
            }
        }
        return map3;
    }

    private void removeIllegalTmpProperties(Map<String, String> map) {
        if (map != null) {
            map.remove(UTConstans.Args.UT_SPM);
            map.remove("spm-cnt");
            map.remove("spm-url");
            map.remove("spm-pre");
            map.remove("utparam-cnt");
            map.remove("utparam-url");
            map.remove("utparam-pre");
        }
    }
}
