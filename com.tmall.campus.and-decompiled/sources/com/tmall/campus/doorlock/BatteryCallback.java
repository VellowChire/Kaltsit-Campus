package com.tmall.campus.doorlock;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VocCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/doorlock/BatteryCallback;", "", "onBatteryFailed", "", "code", "", "message", "onBatterySuccess", "battery", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface BatteryCallback {
    void onBatteryFailed(@Nullable String code, @Nullable String message);

    void onBatterySuccess(@Nullable String battery);
}
