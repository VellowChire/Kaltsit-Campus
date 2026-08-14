package com.taobao.android.weex;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexInstanceInit {

    @Nullable
    public String bundleUrl;

    @Nullable
    public WeexInstanceConfig config;

    @Nullable
    public Context context;
    public long createStartUpTime;

    @Nullable
    public WeexInstanceImpl embedParent;
    public int instanceId;

    @Nullable
    public WeexInstanceInternalMode mode;
    public int nodeId;

    @Nullable
    public JSONObject option;

    @Nullable
    public WeexInstanceImpl parent;

    @Nullable
    public WeexRenderType renderType;

    @Nullable
    public String scriptUrl;
    public boolean isAsyncCreate = false;
    public MUSDKAdapterInstance adapterInstance = null;

    public static void preloadClass() {
    }

    public WeexInstanceInit(int i, long j, @Nullable Context context, @Nullable String str, @Nullable String str2, @Nullable WeexInstanceInternalMode weexInstanceInternalMode, @Nullable WeexRenderType weexRenderType) {
        this.instanceId = i;
        this.createStartUpTime = j;
        this.context = context;
        this.bundleUrl = str;
        this.scriptUrl = str2;
        this.mode = weexInstanceInternalMode;
        this.renderType = weexRenderType;
    }
}
