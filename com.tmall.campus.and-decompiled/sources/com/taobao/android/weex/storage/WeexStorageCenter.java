package com.taobao.android.weex.storage;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexAdapterFactory;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexStorageCenter {
    private static final String LOG_TAG = "WeexStorage";
    private static final HashMap<String, IWeexStorage> sStorage = new HashMap<>();

    @NonNull
    public static synchronized IWeexStorage getStorage(String str) {
        IWeexStorage iWeexStorageCreateCache;
        HashMap<String, IWeexStorage> map = sStorage;
        iWeexStorageCreateCache = map.get(str);
        if (iWeexStorageCreateCache == null) {
            iWeexStorageCreateCache = WeexAdapterFactory.getStorageFactoryAdapter().createCache(str);
            map.put(str, iWeexStorageCreateCache);
        }
        return iWeexStorageCreateCache;
    }
}
