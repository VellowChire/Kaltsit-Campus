package com.taobao.android.weex.storage;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexStorageFactoryImpl implements IWeexStorageFactory {
    @Override // com.taobao.android.weex.storage.IWeexStorageFactory
    public IWeexStorage createCache(String str) {
        return new WeexStorage(str);
    }
}
