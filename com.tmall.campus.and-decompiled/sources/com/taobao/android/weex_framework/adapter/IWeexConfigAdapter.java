package com.taobao.android.weex_framework.adapter;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IWeexConfigAdapter {

    public interface ConfigListener {
        void onConfigUpdate(Map<String, String> map);
    }

    String getConfig(String str, String str2, String str3);

    Map<String, String> getConfigs(String str);

    void registerListener(String str, ConfigListener configListener);
}
