package com.taobao.android.weex;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.config.WeexInstanceConfig;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WeexFactory {
    public static WeexEngine engine() {
        return WeexAbstractFactory.getInstance().getEngine();
    }

    public static WeexScriptDownloader downloader() {
        return WeexAbstractFactory.getInstance().getDownloader();
    }

    public static WeexValueFactory value() {
        return WeexAbstractFactory.getInstance().getValueFactory();
    }

    public static WeexInstance createInstance(Context context, String str, WeexInstanceMode weexInstanceMode, WeexRenderType weexRenderType, @Nullable JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig) {
        return WeexAbstractFactory.getInstance().createInstance(context, str, weexInstanceMode, weexRenderType, jSONObject, weexInstanceConfig);
    }

    public static WeexInstanceAsyncBuilder createInstanceAsync(Context context, String str, WeexInstanceMode weexInstanceMode, WeexRenderType weexRenderType, @Nullable JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig) {
        return WeexAbstractFactory.getInstance().createInstanceAsync(context, str, weexInstanceMode, weexRenderType, jSONObject, weexInstanceConfig);
    }

    @MainThread
    public static Result preCreateInstance(@NonNull Context context, @NonNull String str, @Nullable JSONObject jSONObject, JSONObject jSONObject2, WeexInstanceConfig weexInstanceConfig, WeexInstanceListener weexInstanceListener) {
        return WeexAbstractFactory.getInstance().preCreateInstance(context, str, jSONObject, jSONObject2, weexInstanceConfig, weexInstanceListener);
    }

    @MainThread
    public static WeexInstance getPreInstance(@NonNull Context context, @NonNull String str) {
        return WeexAbstractFactory.getInstance().getPreInstance(context, str);
    }

    @MainThread
    public static void destroyPreInstanceWithUrl(@NonNull String str) {
        WeexAbstractFactory.getInstance().destroyPreInstanceWithUrl(str);
    }

    public static class Result {
        protected String mErrorMsg;
        protected boolean mSuccess;

        public Result(boolean z, String str) {
            this.mSuccess = z;
            this.mErrorMsg = str;
        }

        public boolean isSuccess() {
            return this.mSuccess;
        }

        public String getErrorMsg() {
            return this.mErrorMsg;
        }
    }
}
