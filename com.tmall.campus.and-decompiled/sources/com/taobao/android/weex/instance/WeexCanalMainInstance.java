package com.taobao.android.weex.instance;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexInstanceInit;
import com.taobao.android.weex.bridge.WeexPlatformInstanceBridge;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex.ext.WeexInstanceGroupExt;
import com.taobao.android.weex.ext.WeexInstanceUnicornExt;
import com.taobao.android.weex.ext.WeexUnicornExtendImpl;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex.util.WeexUrlUtil;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.WeexInstanceGroup;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.util.WeexWatchUtil;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexCanalMainInstance extends WeexScriptOnlyInstance implements WeexInstanceGroupExt {
    private WeexInstanceGroup.IWeexEngineGroup mEngineGroup;
    private final ArrayList<String> mUnicornConfigStrings;

    public static WeexCanalMainInstance create(WeexInstanceInit weexInstanceInit) {
        WeexCanalMainInstance weexCanalMainInstance = new WeexCanalMainInstance(weexInstanceInit);
        WeexInstanceImpl.postInstanceCreate(weexCanalMainInstance, weexInstanceInit.adapterInstance);
        WeexWatchUtil.recordInput(weexCanalMainInstance.getInstanceId(), IMUSWeexWatchAdapter.RECORD_CREATE_CANAL_MAIN_INSTANCE, weexInstanceInit.bundleUrl, weexInstanceInit.option);
        return weexCanalMainInstance;
    }

    private WeexCanalMainInstance(WeexInstanceInit weexInstanceInit) {
        super(weexInstanceInit);
        ArrayList<String> arrayList = new ArrayList<>();
        this.mUnicornConfigStrings = arrayList;
        HashMap map = new HashMap();
        map.put("enable-share-thread", "false");
        WeexUnicornExtendImpl.initUnicornConfigsStrings(arrayList, map, getInstanceId() + "");
        arrayList.addAll(getRenderEngineOptions());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.weex.instance.WeexScriptOnlyInstance, com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public <T> T getExtend(Class<T> cls) {
        return cls == WeexInstanceGroupExt.class ? this : (T) super.getExtend(cls);
    }

    public WeexInstanceGroup.IWeexEngineGroup getEngineGroup() {
        return this.mEngineGroup;
    }

    public void setEngineGroup(WeexInstanceGroup.IWeexEngineGroup iWeexEngineGroup) {
        this.mEngineGroup = iWeexEngineGroup;
    }

    public ArrayList<String> getUnicornConfigStrings() {
        return this.mUnicornConfigStrings;
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void onDestroyStart() {
        WeexInstanceGroup.IWeexEngineGroup iWeexEngineGroup = this.mEngineGroup;
        if (iWeexEngineGroup != null) {
            iWeexEngineGroup.destroyMainEngine();
        }
        super.onDestroyStart();
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceGroupExt
    public WeexInstance createChildInstance(Context context, String str, @Nullable JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig) {
        Pair<String, String> url = WeexUrlUtil.parseUrl(str);
        WeexCanalSubInstance weexCanalSubInstanceCreate = WeexCanalSubInstance.create(context, (String) url.first, (String) url.second, this, jSONObject, weexInstanceConfig, new MUSDKAdapterInstance(context, null), null, 0);
        WeexWatchUtil.recordInput(weexCanalSubInstanceCreate.getInstanceId(), IMUSWeexWatchAdapter.RECORD_CREATE_CANAL_CHILD_INSTANCE, Integer.valueOf(getInstanceId()), str, jSONObject, weexCanalSubInstanceCreate);
        WeexWatchUtil.recordInput(weexCanalSubInstanceCreate.getInstanceId(), IMUSWeexWatchAdapter.RECORD_ENVIRONMENT, null, null, MUSEnvironment.getWXConfig());
        return weexCanalSubInstanceCreate;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceGroupExt
    public WeexInstance createChildInstance(Context context, String str, @Nullable JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig, WeexInstance weexInstance, int i) {
        Pair<String, String> url = WeexUrlUtil.parseUrl(str);
        WeexUnicornExtendImpl weexUnicornExtendImpl = (WeexUnicornExtendImpl) weexInstance.getExtend(WeexInstanceUnicornExt.class);
        WeexCanalSubInstance weexCanalSubInstanceCreate = WeexCanalSubInstance.create(context, (String) url.first, (String) url.second, this, jSONObject, weexInstanceConfig, new MUSDKAdapterInstance(context, null), (WeexInstanceImpl) weexInstance, i);
        weexUnicornExtendImpl.setWidgetInstance(i, weexCanalSubInstanceCreate);
        return weexCanalSubInstanceCreate;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceGroupExt
    public void registerSourceMapURL(@NonNull String str, @NonNull String str2) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.registerSourceMapURL(this.mNativePtr, str, str2);
    }
}
