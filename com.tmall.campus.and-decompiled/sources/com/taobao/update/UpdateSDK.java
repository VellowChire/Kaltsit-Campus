package com.taobao.update;

import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListener;
import com.taobao.update.adapter.UpdateAdapter;
import com.taobao.update.apk.ApkUpdater;
import com.taobao.update.cmd.CmdAction;
import com.taobao.update.datasource.UpdateConstant;
import com.taobao.update.datasource.UpdateDataSource;
import com.taobao.update.framework.UpdateLifeCycle;
import com.taobao.update.framework.UpdateRuntime;
import com.taobao.update.instantpatch.InstantPatchUpdater;
import com.taobao.update.lifecycle.DataSourceLifeCycle;
import com.taobao.update.soloader.SoPatchUpdater;
import com.taobao.update.utils.CpuArchUtils;
import com.taobao.update.utils.UpdateUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateSDK {
    public List<UpdateLifeCycle> updateLifeCycles = new ArrayList();

    public UpdateSDK(UpdateBuilder updateBuilder) throws Throwable {
        Config config = updateBuilder.config;
        if (config == null) {
            return;
        }
        if (!UpdateDataSource.inited) {
            UpdateDataSource.getInstance().init(config.application, config.group, config.ttid, config.isOutApk, new UpdateAdapter());
            this.updateLifeCycles.add(new DataSourceLifeCycle(config));
        }
        initCpuArchFeature(config);
        if (updateBuilder.apkUpdateEnabled) {
            this.updateLifeCycles.add(new ApkUpdater());
        }
        this.updateLifeCycles.add(new CmdAction());
        InstantPatchUpdater.instance().init(config.application);
        UpdateDataSource.getInstance().registerListener("instantpatch", InstantPatchUpdater.instance());
        this.updateLifeCycles.add(InstantPatchUpdater.instance());
        if (config.enabledSoLoader) {
            SoPatchUpdater soPatchUpdaterInstance = SoPatchUpdater.instance();
            soPatchUpdaterInstance.init(config.application);
            UpdateDataSource.getInstance().registerListener(soPatchUpdaterInstance.registerName(), soPatchUpdaterInstance);
            this.updateLifeCycles.add(soPatchUpdaterInstance);
        }
    }

    public final void initCpuArchFeature(Config config) throws Throwable {
        int currentRuntimeCpuArchValue = CpuArchUtils.getCurrentRuntimeCpuArchValue(config.application);
        String versionName = UpdateUtils.getVersionName();
        if (PreferenceManager.getDefaultSharedPreferences(config.application).getInt(versionName.concat("_bit_runtime"), 0) == 0) {
            AppMonitor.Counter.commit("update-sdk", "bit-runtime", currentRuntimeCpuArchValue);
            PreferenceManager.getDefaultSharedPreferences(config.application).edit().putInt(versionName.concat("_bit_runtime"), currentRuntimeCpuArchValue).apply();
        }
    }

    public void init(UpdateBuilder updateBuilder) {
        for (UpdateLifeCycle updateLifeCycle : this.updateLifeCycles) {
            try {
                updateLifeCycle.init(updateBuilder.config.application);
            } catch (Throwable th) {
                Log.e("UpdateSDK", " updateLifeCycle:" + updateLifeCycle.getClass().getName(), th);
            }
        }
        if (updateBuilder.checkUpdateOnStartUp) {
            UpdateDataSource.getInstance().startUpdate(true, false);
        }
        initSwitchConfig(updateBuilder.config);
    }

    public final void initSwitchConfig(final Config config) {
        OrangeConfig.getInstance().registerListener(new String[]{UpdateConstant.UPDATE_CONFIG_GROUP}, new OrangeConfigListener() { // from class: com.taobao.update.UpdateSDK.1
            @Override // com.taobao.orange.OrangeConfigListener
            public void onConfigUpdate(String str) {
                String config2 = OrangeConfig.getInstance().getConfig(UpdateConstant.UPDATE_CONFIG_GROUP, UpdateConstant.AUTO_START_BUNDLES, "");
                if (!TextUtils.isEmpty(config2)) {
                    PreferenceManager.getDefaultSharedPreferences(config.application).edit().putString(UpdateConstant.AUTO_START_BUNDLES, config2).apply();
                }
                String config3 = OrangeConfig.getInstance().getConfig(UpdateConstant.UPDATE_CONFIG_GROUP, UpdateConstant.DISABLED_PATCH_CLASSES, "");
                if (TextUtils.isEmpty(config3)) {
                    return;
                }
                InstantPatchUpdater.instance().setDisabledPatchClazzes(config3);
            }
        });
    }

    public void onForeground() {
        UpdateRuntime.execute(new Runnable() { // from class: com.taobao.update.UpdateSDK.2
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = UpdateSDK.this.updateLifeCycles.iterator();
                while (it.hasNext()) {
                    ((UpdateLifeCycle) it.next()).onForeground();
                }
            }
        });
    }

    public void onBackground() {
        Iterator<UpdateLifeCycle> it = this.updateLifeCycles.iterator();
        while (it.hasNext()) {
            it.next().onBackground();
        }
    }
}
