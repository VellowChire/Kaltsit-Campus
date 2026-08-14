package android.taobao.windvane.config;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class WVAppParamsManager {
    public static WVAppParamsManager Instance;
    public WVAppParams params;
    public boolean paramsSet;

    public static WVAppParamsManager getInstance() {
        if (Instance == null) {
            synchronized (WVAppParamsManager.class) {
                try {
                    if (Instance == null) {
                        Instance = new WVAppParamsManager();
                    }
                } finally {
                }
            }
        }
        return Instance;
    }

    public void setParams(WVAppParams wVAppParams) {
        if (wVAppParams == null || TextUtils.isEmpty(wVAppParams.appKey) || TextUtils.isEmpty(wVAppParams.appVersion)) {
            return;
        }
        this.params = wVAppParams;
        this.paramsSet = true;
    }
}
