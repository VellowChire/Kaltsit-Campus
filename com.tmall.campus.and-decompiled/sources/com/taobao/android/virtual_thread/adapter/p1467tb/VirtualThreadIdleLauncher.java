package com.taobao.android.virtual_thread.adapter.p1467tb;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.android.virtual_thread.adapter.common.Constants;
import com.taobao.android.virtual_thread.adapter.monitor.VirtualThreadMonitor;
import com.taobao.android.virtual_thread.adapter.strategy.GrayScaleExperimentVirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.trans.File2MapTransfer;
import com.taobao.android.virtual_thread.adapter.utils.EnvUtils;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.logger.Logger;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class VirtualThreadIdleLauncher {
    private static final String ORANGE_NAMESPACE = "VirtualThread";
    private static final String TAG = "VirtualThread";

    public static void init(Application application, @NonNull HashMap<String, Object> map) {
        if (EnvUtils.shouldVirtualThread()) {
            Switcher switcher = new Switcher(loadConfig(application));
            VirtualThreadStrategy virtualThreadStrategyCreateStrategy = createStrategy(application, switcher, map);
            Logger.m78509e("VirtualThread", virtualThreadStrategyCreateStrategy.getClass().getSimpleName());
            if (switcher.value("useMonitorVirtualThread", virtualThreadStrategyCreateStrategy.virtualThreadDefaultValue())) {
                VirtualThreadMonitor.doRegister();
            }
            OrangeConfig.getInstance().getConfigs("VirtualThread");
            OrangeConfig.getInstance().registerListener(new String[]{"VirtualThread"}, new OrangeListener(application), true);
        }
    }

    public static class OrangeListener implements OConfigListener {
        private final Map<String, String> abMap = new HashMap();
        private final Application application;

        public OrangeListener(Application application) {
            this.application = application;
        }

        @Override // com.taobao.orange.OConfigListener
        public void onConfigUpdate(String str, Map<String, String> map) {
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs("VirtualThread");
            if (configs == null || configs.size() <= 0) {
                return;
            }
            this.abMap.putAll(configs);
            onUpdate(this.abMap);
        }

        private void onUpdate(Map<String, String> map) {
            if (map == null || map.size() <= 0) {
                return;
            }
            saveOrangeConfig(map);
        }

        private void saveOrangeConfig(Map<String, String> map) {
            try {
                File file = new File(this.application.getFilesDir(), Constants.LOCAL_FILE_CONFIG);
                if (isEq(File2MapTransfer.create().load(file), map)) {
                    return;
                }
                File2MapTransfer.create().store(map, file);
            } catch (Throwable th) {
                Logger.printThrowable(th);
            }
        }

        private boolean isEq(Map<String, String> map, Map<String, String> map2) {
            if (map.size() != map2.size()) {
                return false;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.equals(entry.getValue(), map2.get(entry.getKey()))) {
                    return false;
                }
            }
            return true;
        }
    }

    public static Map<String, String> loadConfig(Application application) {
        try {
            Map<String, String> mapLoad = File2MapTransfer.create().load(new File("/data/local/tmp/", Constants.LOCAL_FILE_CONFIG));
            if (mapLoad.size() > 0) {
                return mapLoad;
            }
            return File2MapTransfer.create().load(new File(application.getFilesDir(), Constants.LOCAL_FILE_CONFIG));
        } catch (Throwable th) {
            Logger.printThrowable(th);
            return new HashMap();
        }
    }

    private static VirtualThreadStrategy createStrategy(Context context, Switcher switcher, HashMap map) {
        if (map == null) {
            map = new HashMap();
        }
        String strValue = new Switcher(map).value("appVersion", "1.0.0");
        Logger.m78509e("VirtualThread", strValue);
        if (strValue.split("\\.").length > 3) {
            return new GrayScaleExperimentVirtualThreadStrategy(switcher);
        }
        return new VirtualThreadStrategy(switcher);
    }
}
