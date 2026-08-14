package com.taobao.android.weex_framework.adapter.impl;

import com.taobao.android.weex_framework.adapter.IWeexConfigAdapter;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class OrangeConfigAdapter implements IWeexConfigAdapter {
    final OrangeConfig orangeConfig = OrangeConfig.getInstance();

    @Override // com.taobao.android.weex_framework.adapter.IWeexConfigAdapter
    public String getConfig(String str, String str2, String str3) {
        return this.orangeConfig.getConfig(str, str2, str3);
    }

    @Override // com.taobao.android.weex_framework.adapter.IWeexConfigAdapter
    public Map<String, String> getConfigs(String str) {
        return this.orangeConfig.getConfigs(str);
    }

    @Override // com.taobao.android.weex_framework.adapter.IWeexConfigAdapter
    public void registerListener(final String str, final IWeexConfigAdapter.ConfigListener configListener) {
        this.orangeConfig.registerListener(new String[]{str}, new OConfigListener() { // from class: com.taobao.android.weex_framework.adapter.impl.OrangeConfigAdapter.1
            @Override // com.taobao.orange.OConfigListener
            public void onConfigUpdate(String str2, Map<String, String> map) {
                if (str2.equals(str)) {
                    Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str2);
                    IWeexConfigAdapter.ConfigListener configListener2 = configListener;
                    if (configListener2 != null) {
                        configListener2.onConfigUpdate(configs);
                    }
                }
            }
        }, true);
    }
}
