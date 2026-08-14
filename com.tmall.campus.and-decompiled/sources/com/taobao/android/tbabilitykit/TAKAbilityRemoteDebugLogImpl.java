package com.taobao.android.tbabilitykit;

import com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: classes6.dex */
public class TAKAbilityRemoteDebugLogImpl implements AKIAbilityRemoteDebugLog {
    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logd(String str, String str2, String str3) {
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logd(String str, String... strArr) {
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void loge(String str, String str2, String str3) {
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void loge(String str, String str2, Throwable th) {
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void loge(String str, String... strArr) {
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logi(String str, String str2, String str3) {
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logi(String str, String... strArr) {
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logv(String str, String str2, String str3) {
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logv(String str, String... strArr) {
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logw(String str, String str2, String str3) {
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logw(String str, String str2, Throwable th) {
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logw(String str, String... strArr) {
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logv(String str, String str2) {
        TLog.logv("AbilityKit", str, str2);
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logd(String str, String str2) {
        TLog.logd("AbilityKit", str, str2);
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logi(String str, String str2) {
        TLog.logi("AbilityKit", str, str2);
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void logw(String str, String str2) {
        TLog.logw("AbilityKit", str, str2);
    }

    @Override // com.taobao.android.abilitykit.AKIAbilityRemoteDebugLog
    public void loge(String str, String str2) {
        TLog.loge("AbilityKit", str, str2);
    }
}
