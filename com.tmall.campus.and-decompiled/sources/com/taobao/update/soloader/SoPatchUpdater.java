package com.taobao.update.soloader;

import android.app.Application;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.sopatch.p1461tb.env.TBSoPatchLauncher;
import com.taobao.update.datasource.UpdateListener;
import com.taobao.update.framework.UpdateLifeCycle;

/* JADX INFO: loaded from: classes7.dex */
public class SoPatchUpdater extends UpdateLifeCycle implements UpdateListener {
    public void init(Application application) {
    }

    @Override // com.taobao.update.datasource.UpdateListener
    public void patchProcessListener(UpdateListener.PatchListener patchListener) {
    }

    @Override // com.taobao.update.datasource.UpdateListener
    public void onUpdate(boolean z, JSONObject jSONObject, String str) {
        TBSoPatchLauncher.notifyFromUpdate(jSONObject.toJSONString());
    }

    public String registerName() {
        return "sopatch";
    }

    public static SoPatchUpdater instance() {
        return SoPatchUpdaterHolder.INSTANCE;
    }

    public static class SoPatchUpdaterHolder {
        public static final SoPatchUpdater INSTANCE = new SoPatchUpdater();
    }
}
