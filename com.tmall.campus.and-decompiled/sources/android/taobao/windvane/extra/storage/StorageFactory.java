package android.taobao.windvane.extra.storage;

import android.taobao.windvane.config.WVCommonConfig;

/* JADX INFO: loaded from: classes.dex */
public class StorageFactory {
    public static IStorage createStorageInstance(String str) {
        if (WVCommonConfig.commonConfig.enableUseProtoDB) {
            return new ProtoDBStorageImpl(str);
        }
        return new WVStorageImpl(str);
    }
}
