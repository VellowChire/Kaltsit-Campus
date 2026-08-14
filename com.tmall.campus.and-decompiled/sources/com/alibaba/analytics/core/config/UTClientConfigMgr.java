package com.alibaba.analytics.core.config;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.analytics.utils.TaskExecutor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UTClientConfigMgr {
    public static UTClientConfigMgr mInstance;
    public boolean bInit = false;
    public Map<String, String> mConfigMap = Collections.synchronizedMap(new HashMap());
    public Map<String, List<IConfigChangeListener>> mListeners = Collections.synchronizedMap(new HashMap());

    public interface IConfigChangeListener {
        String getKey();

        void onChange(String str);
    }

    public static UTClientConfigMgr getInstance() {
        if (mInstance == null) {
            synchronized (UTClientConfigMgr.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTClientConfigMgr();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public synchronized void init() {
        if (this.bInit) {
            return;
        }
        try {
            Context context = ClientVariables.getInstance().getContext();
            if (context == null) {
                return;
            }
            context.registerReceiver(new ConfigReceiver(), new IntentFilter("com.alibaba.analytics.config.change"));
            this.bInit = true;
            Logger.m1865d("UTClientConfigMgr", "registerReceiver");
        } catch (Throwable th) {
            Logger.m1872w("UTClientConfigMgr", th, new Object[0]);
        }
    }

    public synchronized String get(String str) {
        return this.mConfigMap.get(str);
    }

    public synchronized void registerConfigChangeListener(IConfigChangeListener iConfigChangeListener) {
        List<IConfigChangeListener> arrayList;
        if (iConfigChangeListener != null) {
            try {
                if (!StringUtils.isEmpty(iConfigChangeListener.getKey())) {
                    String key = iConfigChangeListener.getKey();
                    if (this.mConfigMap.containsKey(key)) {
                        iConfigChangeListener.onChange(this.mConfigMap.get(key));
                    }
                    if (this.mListeners.get(key) == null) {
                        arrayList = new ArrayList<>();
                    } else {
                        arrayList = this.mListeners.get(key);
                    }
                    if (!arrayList.contains(iConfigChangeListener)) {
                        arrayList.add(iConfigChangeListener);
                    }
                    this.mListeners.put(key, arrayList);
                }
            } finally {
            }
        }
    }

    public class ConfigReceiver extends BroadcastReceiver {
        public ConfigReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, final Intent intent) {
            TaskExecutor.getInstance().submit(new Runnable() { // from class: com.alibaba.analytics.core.config.UTClientConfigMgr.ConfigReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String packageName = context.getPackageName();
                        if (TextUtils.isEmpty(packageName)) {
                            return;
                        }
                        String str = intent.getPackage();
                        if (!TextUtils.isEmpty(str) && packageName.equalsIgnoreCase(str)) {
                            UTClientConfigMgr.this.dispatchConfig(intent.getStringExtra("key"), intent.getStringExtra("value"));
                        }
                    } catch (Throwable th) {
                        Logger.m1867e("UTClientConfigMgr", th, new Object[0]);
                    }
                }
            });
        }
    }

    public final synchronized void dispatchConfig(String str, String str2) {
        Logger.m1865d("UTClientConfigMgr", "dispatchConfig key", str, "value", str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mConfigMap.put(str, str2);
        List<IConfigChangeListener> list = this.mListeners.get(str);
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                list.get(i).onChange(str2);
            }
        }
    }
}
