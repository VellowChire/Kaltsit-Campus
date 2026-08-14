package com.alibaba.android.ultron.trade.theme;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class ThemeManager {
    public Context mContext;
    public IConfiguration mThemeConfig;
    public Map<String, List<String>> mThemeMap = new HashMap();

    public ThemeManager(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("param context can not be null");
        }
        this.mContext = context;
        this.mThemeConfig = new DefaultConfiguration();
        mergeThemeKVs();
    }

    public final void mergeThemeKVs() {
        IConfiguration iConfiguration = this.mThemeConfig;
        if (iConfiguration != null) {
            JSONObject configurationJson = getConfigurationJson(iConfiguration.getConfigurationPath(), this.mContext);
            if (configurationJson != null) {
                for (String str : configurationJson.keySet()) {
                    String string = configurationJson.getString(str);
                    if (!TextUtils.isEmpty(string)) {
                        putThemeKV(str, string.split(SymbolExpUtil.SYMBOL_VERTICALBAR));
                    }
                }
            }
            putCustomThemeKV(this.mThemeConfig.getCustomKV());
        }
    }

    public void putCustomThemeKV(Map<String, List<String>> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.mThemeMap.putAll(map);
    }

    public void putThemeKV(String str, String[] strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            return;
        }
        this.mThemeMap.put(str, arrayToList(strArr));
    }

    public final List<String> arrayToList(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public List<String> getThemeValue(String str) {
        return this.mThemeMap.get(str);
    }

    public final JSONObject getConfigurationJson(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                } else {
                    return JSON.parseObject(sb.toString());
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static class DefaultConfiguration implements IConfiguration {
        @Override // com.alibaba.android.ultron.trade.theme.IConfiguration
        public Map<String, List<String>> getCustomKV() {
            return null;
        }

        public DefaultConfiguration() {
        }

        @Override // com.alibaba.android.ultron.trade.theme.IConfiguration
        public String getConfigurationPath() {
            return "theme/configuration.json";
        }
    }
}
