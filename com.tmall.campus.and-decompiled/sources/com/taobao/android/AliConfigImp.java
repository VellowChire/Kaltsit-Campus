package com.taobao.android;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.orange.OrangeConfig;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AliConfigImp implements AliConfigInterface {
    private static final String TAG = "AliConfigImp";
    private static final AliConfigImp sInstance = new AliConfigImp(OrangeConfig.getInstance());
    private final HashMap<AliConfigListener, AliConfigListenerAdapter> mAliConfigListenerAdaptersMap = new HashMap<>();
    private final OrangeConfig mOrangeConfig;

    public static AliConfigImp getInstance() {
        return sInstance;
    }

    public AliConfigImp(OrangeConfig orangeConfig) {
        this.mOrangeConfig = orangeConfig;
    }

    @Override // com.taobao.android.AliConfigInterface
    public String getConfig(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        String config;
        if (TextUtils.isEmpty(str2)) {
            config = this.mOrangeConfig.getCustomConfig(str, str3);
        } else {
            config = this.mOrangeConfig.getConfig(str, str2, str3);
        }
        Log.d(TAG, "getConfig(" + str + ", " + str2 + ", " + str3 + ")=" + config);
        return config;
    }

    @Override // com.taobao.android.AliConfigInterface
    public Map<String, String> getConfigs(@NonNull String str) {
        Map<String, String> configs = this.mOrangeConfig.getConfigs(str);
        Log.d(TAG, "getConfigs(" + str + ")=" + configs);
        return configs;
    }

    @Override // com.taobao.android.AliConfigInterface
    public void registerListener(@NonNull String[] strArr, @NonNull AliConfigListener aliConfigListener) {
        synchronized (this.mAliConfigListenerAdaptersMap) {
            try {
                AliConfigListenerAdapter aliConfigListenerAdapter = this.mAliConfigListenerAdaptersMap.get(aliConfigListener);
                if (aliConfigListenerAdapter == null) {
                    aliConfigListenerAdapter = new AliConfigListenerAdapter(aliConfigListener);
                    this.mAliConfigListenerAdaptersMap.put(aliConfigListener, aliConfigListenerAdapter);
                }
                this.mOrangeConfig.registerListener(strArr, aliConfigListenerAdapter, false);
                Log.d(TAG, "registerListener(" + Arrays.toString(strArr) + ", " + aliConfigListener + ")");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.android.AliConfigInterface
    public void unregisterListener(@NonNull String[] strArr, @NonNull AliConfigListener aliConfigListener) {
        synchronized (this.mAliConfigListenerAdaptersMap) {
            try {
                AliConfigListenerAdapter aliConfigListenerAdapter = this.mAliConfigListenerAdaptersMap.get(aliConfigListener);
                if (aliConfigListenerAdapter != null) {
                    this.mOrangeConfig.unregisterListener(strArr, aliConfigListenerAdapter);
                    this.mAliConfigListenerAdaptersMap.remove(aliConfigListener);
                    Log.d(TAG, "unregisterListener(" + Arrays.toString(strArr) + ", " + aliConfigListener + ")");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
