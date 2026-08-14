package com.taobao.android.dinamicx.config;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.util.DXSharedPreferenceUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXConfigProxy implements IDXConfigInterface {
    private IDXConfigInterface orangeConfigInterface = DXGlobalCenter.getDxConfigInterface();

    @Override // com.taobao.android.dinamicx.config.IDXConfigInterface
    public String getConfig(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        IDXConfigInterface iDXConfigInterface = this.orangeConfigInterface;
        if (iDXConfigInterface == null) {
            return str3;
        }
        String config = iDXConfigInterface.getConfig(str, str2, str3);
        if (DXABGlobalManager.isOpenReleaseLog()) {
            DXLog.releaseLog("DXOrange key: " + str2 + " value： " + config);
        }
        DXSharedPreferenceUtil.putConfig(str, str2, config);
        return config;
    }

    @Override // com.taobao.android.dinamicx.config.IDXConfigInterface
    public Map<String, String> getConfigs(@NonNull String str) {
        IDXConfigInterface iDXConfigInterface = this.orangeConfigInterface;
        if (iDXConfigInterface == null) {
            return null;
        }
        return iDXConfigInterface.getConfigs(str);
    }

    @Override // com.taobao.android.dinamicx.config.IDXConfigInterface
    public String getCustomConfig(@NonNull String str, @Nullable String str2) {
        IDXConfigInterface iDXConfigInterface = this.orangeConfigInterface;
        return iDXConfigInterface == null ? str2 : iDXConfigInterface.getCustomConfig(str, str2);
    }

    @Override // com.taobao.android.dinamicx.config.IDXConfigInterface
    public void forceCheckUpdate() {
        IDXConfigInterface iDXConfigInterface = this.orangeConfigInterface;
        if (iDXConfigInterface == null) {
            return;
        }
        iDXConfigInterface.forceCheckUpdate();
    }

    @Override // com.taobao.android.dinamicx.config.IDXConfigInterface
    public void registerListener(@NonNull String[] strArr, @NonNull IConfigChangeListener iConfigChangeListener, boolean z) {
        IDXConfigInterface iDXConfigInterface = this.orangeConfigInterface;
        if (iDXConfigInterface == null) {
            return;
        }
        iDXConfigInterface.registerListener(strArr, iConfigChangeListener, z);
    }

    @Override // com.taobao.android.dinamicx.config.IDXConfigInterface
    public void unregisterListener(@NonNull String[] strArr, @NonNull IConfigChangeListener iConfigChangeListener) {
        this.orangeConfigInterface.unregisterListener(strArr, iConfigChangeListener);
    }

    @Override // com.taobao.android.dinamicx.config.IDXConfigInterface
    public void unregisterListener(@NonNull String[] strArr) {
        this.orangeConfigInterface.unregisterListener(strArr);
    }
}
