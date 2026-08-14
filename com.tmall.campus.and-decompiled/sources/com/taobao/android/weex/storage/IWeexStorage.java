package com.taobao.android.weex.storage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface IWeexStorage {
    boolean isFileExist(@NonNull String str);

    Object load(String str);

    @Nullable
    byte[] loadBytes(@NonNull String str);

    String loadString(String str);

    void removeAllCache();

    void removeCache(String str);

    boolean save(String str, Object obj);

    boolean saveBytes(String str, byte[] bArr);

    boolean saveString(String str, String str2);
}
