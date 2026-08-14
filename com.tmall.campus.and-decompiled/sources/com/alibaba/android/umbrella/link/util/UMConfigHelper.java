package com.alibaba.android.umbrella.link.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.UMStringUtils;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class UMConfigHelper {
    public final Map<String, String> memConfigs = new ConcurrentHashMap();

    public UMConfigHelper(final String str) {
        OrangeConfig.getInstance().registerListener(new String[]{str}, new OrangeConfigListenerV1() { // from class: com.alibaba.android.umbrella.link.util.UMConfigHelper.1
            @Override // com.taobao.orange.OrangeConfigListenerV1
            public void onConfigUpdate(String str2, boolean z) {
                UMConfigHelper.this.refreshConfigs(str);
            }
        });
        refreshConfigs(str);
    }

    public final void refreshConfigs(String str) {
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
        this.memConfigs.clear();
        if (configs == null) {
            return;
        }
        this.memConfigs.putAll(configs);
    }

    @NonNull
    public final String getOrDefault(@Nullable String str, @NonNull String str2) {
        String str3;
        return (UMStringUtils.isEmpty(str) || !this.memConfigs.containsKey(str) || (str3 = this.memConfigs.get(str)) == null) ? str2 : str3;
    }

    public double getDouble(String str, double d) {
        try {
            return Double.parseDouble(getOrDefault(str, String.valueOf(d)));
        } catch (NumberFormatException unused) {
            return d;
        }
    }

    @Nullable
    public Integer getInt(String str) {
        String orDefault = getOrDefault(str, "");
        if (!UMStringUtils.isNotEmpty(orDefault)) {
            return null;
        }
        try {
            return Integer.valueOf(orDefault);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public Boolean getBool(String str) {
        String orDefault = getOrDefault(str, "");
        if (UMStringUtils.isEmpty(orDefault)) {
            return null;
        }
        return Boolean.valueOf(orDefault);
    }
}
