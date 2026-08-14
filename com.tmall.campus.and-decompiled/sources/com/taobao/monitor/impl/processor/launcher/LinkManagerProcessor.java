package com.taobao.monitor.impl.processor.launcher;

import android.app.Activity;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class LinkManagerProcessor extends LauncherProcessor {
    public LinkManagerProcessor(long j) {
        super(j);
    }

    public LinkManagerProcessor(String str, long j) {
        super(str, j);
    }

    @Override // com.taobao.monitor.impl.processor.launcher.LauncherProcessor, com.taobao.monitor.impl.trace.ActivityLifeCycleDispatcher.IActivityLifeCycle
    public void onActivityCreated(Activity activity, Map<String, Object> map, long j) {
        super.onActivityCreated(activity, map, j);
        Object obj = map.get("blackPage");
        if (obj != null && activity.getClass().getName().equals(obj.toString())) {
            this.launcherActivityName = null;
        }
        if (map.containsKey("isAfcColdContext")) {
            this.procedure.addProperty("isAfcColdContext", map.get("isAfcColdContext"));
        }
    }
}
