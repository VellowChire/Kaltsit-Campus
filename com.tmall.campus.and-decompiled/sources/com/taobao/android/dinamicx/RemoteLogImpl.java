package com.taobao.android.dinamicx;

import com.taobao.android.AliLogInterface;
import com.taobao.android.AliLogServiceFetcher;
import com.taobao.android.dinamic.log.IDinamicRemoteDebugLog;

/* JADX INFO: loaded from: classes6.dex */
public class RemoteLogImpl implements IDinamicRemoteDebugLog {
    private AliLogInterface logService = AliLogServiceFetcher.getLogService();

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logv(String str, String... strArr) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logv(str, strArr);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logd(String str, String... strArr) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logd(str, strArr);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logi(String str, String... strArr) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logi(str, strArr);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logw(String str, String... strArr) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logw(str, strArr);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void loge(String str, String... strArr) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.loge(str, strArr);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logv(String str, String str2) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logv(str, str2);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logd(String str, String str2) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logd(str, str2);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logi(String str, String str2) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logi(str, str2);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logw(String str, String str2) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logw(str, str2);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void loge(String str, String str2) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.loge(str, str2);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logv(String str, String str2, String str3) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logv(str, str2, str3);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logd(String str, String str2, String str3) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logd(str, str2, str3);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logi(String str, String str2, String str3) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logi(str, str2, str3);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logw(String str, String str2, String str3) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logw(str, str2, str3);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void loge(String str, String str2, String str3) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.loge(str, str2, str3);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void logw(String str, String str2, Throwable th) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.logw(str, str2, th);
    }

    @Override // com.taobao.android.dinamic.log.IDinamicRemoteDebugLog
    public void loge(String str, String str2, Throwable th) {
        AliLogInterface aliLogInterface = this.logService;
        if (aliLogInterface == null) {
            return;
        }
        aliLogInterface.loge(str, str2, th);
    }
}
