package com.taobao.android.weex;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexFactory;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex_framework.util.MUSLog;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WeexAbstractFactory {
    private static final WeexAbstractFactory INST;

    public abstract WeexInstance createInstance(Context context, String str, WeexInstanceMode weexInstanceMode, WeexRenderType weexRenderType, @Nullable JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig);

    public abstract WeexInstanceAsyncBuilder createInstanceAsync(Context context, String str, WeexInstanceMode weexInstanceMode, WeexRenderType weexRenderType, @Nullable JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig);

    public abstract void destroyPreInstanceWithUrl(@NonNull String str);

    public abstract WeexScriptDownloader getDownloader();

    public abstract WeexEngine getEngine();

    public abstract WeexInstance getPreInstance(@NonNull Context context, @NonNull String str);

    public abstract WeexValueFactory getValueFactory();

    public abstract WeexFactory.Result preCreateInstance(@NonNull Context context, @NonNull String str, @Nullable JSONObject jSONObject, JSONObject jSONObject2, WeexInstanceConfig weexInstanceConfig, WeexInstanceListener weexInstanceListener);

    static {
        WeexAbstractFactory weexAbstractFactory;
        try {
            weexAbstractFactory = (WeexAbstractFactory) WeexFactoryImpl.class.newInstance();
        } catch (Throwable th) {
            Log.e(MUSLog.TAG, "WeexFactory Init failed", th);
            weexAbstractFactory = null;
        }
        INST = weexAbstractFactory;
    }

    public static WeexAbstractFactory getInstance() {
        return INST;
    }
}
