package com.taobao.android;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface AliConfigListener {
    public static final String CONFIG_VERSION = "configVersion";
    public static final String FROM_CACHE = "fromCache";

    void onConfigUpdate(String str, Map<String, String> map);
}
