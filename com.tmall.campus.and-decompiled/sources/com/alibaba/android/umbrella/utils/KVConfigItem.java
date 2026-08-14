package com.alibaba.android.umbrella.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: classes2.dex */
public class KVConfigItem<T> {

    @NonNull
    public final IConfigItemConverter<T> converter;

    @NonNull
    public final String groupName;

    @NonNull
    public final String initRawValue;

    @NonNull
    public final String key;

    @Nullable
    public String remoteRawValue = null;

    @Nullable
    public T value = null;

    public KVConfigItem(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull IConfigItemConverter<T> iConfigItemConverter) {
        this.groupName = str;
        this.key = str2;
        this.initRawValue = str3;
        this.converter = iConfigItemConverter;
        refreshValue();
    }

    public void refreshValue() {
        performSetRawValue(this.initRawValue);
    }

    public final void performSetRawValue(@NonNull String str) {
        this.remoteRawValue = OrangeConfig.getInstance().getConfig(this.groupName, this.key, str);
        this.value = null;
    }

    @Nullable
    public final T getValue() {
        T t = this.value;
        if (t != null) {
            return t;
        }
        T tConvert = this.converter.convert(this.remoteRawValue);
        this.value = tConvert;
        return tConvert;
    }
}
