package com.taobao.android.weex_ability.modules;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexModuleInterface;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.ext.WeexInstanceUnicornExt;
import com.taobao.android.weex.ext.WeexUnicornExtendImpl;
import com.taobao.android.weex.mega.MegaModule;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.WeexTracing;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class WeexMegaBridgeModule extends WeexInnerModule implements MegaModule {
    public static final String NAME = "megabilityBridge";
    private AbilityEnv mAbilityEnv;
    private AbilityHubAdapter mAbilityHubAdapter;
    AbilityContext mInvokeContext;
    public static final String[] METHODS = {"asyncCall", "syncCall"};
    private static final IOnCallbackListener sEmtpyCallback = new IOnCallbackListener() { // from class: com.taobao.android.weex_ability.modules.WeexMegaBridgeModule.1
        @Override // com.alibaba.ability.callback.IOnCallbackListener
        public void onCallback(@NonNull ExecuteResult executeResult) {
        }
    };

    @Override // com.taobao.android.weex.module.WeexInnerModule, com.taobao.android.weex.WeexModule
    @SuppressLint({"WrongThread"})
    public void onInit(String str, WeexModuleInterface weexModuleInterface) {
        super.onInit(str, weexModuleInterface);
        WeexInstanceImpl weexInstanceImpl = (WeexInstanceImpl) getWeexInstance();
        this.mAbilityEnv = new AbilityEnv(getWeexInstance().getBusinessId(), TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX);
        this.mAbilityHubAdapter = new AbilityHubAdapter(this.mAbilityEnv);
        this.mAbilityEnv.withContext(getWeexInstance().getContext());
        this.mInvokeContext = new AbilityContext(this.mAbilityEnv);
        this.mInvokeContext.setUserContext(buildCommonUserContext());
        this.mInvokeContext.setUserDataMap(buildCommonUserData());
        View rootView = weexInstanceImpl.getRootView();
        if (weexInstanceImpl.getExtend(WeexInstanceUnicornExt.class) instanceof WeexUnicornExtendImpl) {
            WeexUnicornExtendImpl weexUnicornExtendImpl = (WeexUnicornExtendImpl) weexInstanceImpl.getExtend(WeexInstanceUnicornExt.class);
            if (weexUnicornExtendImpl.getEmbedParent() != null) {
                rootView = weexUnicornExtendImpl.getEmbedParent().getRootView();
            }
        }
        this.mInvokeContext.withInvokeView(rootView);
    }

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception {
        if ("asyncCall".equals(str2)) {
            argCount(weexValueArr, 4);
            asyncCall(getArg(weexValueArr, 0).toStringValueOrNull(), getArg(weexValueArr, 1).toStringValueOrNull(), getArg(weexValueArr, 2).toJSONObjectOrNull(), getCallback(weexValueArr, 3));
            return null;
        }
        if (!"syncCall".equals(str2)) {
            return null;
        }
        argCount(weexValueArr, 3);
        return syncCall(getArg(weexValueArr, 0).toStringValueOrNull(), getArg(weexValueArr, 1).toStringValueOrNull(), getArg(weexValueArr, 2).toJSONObjectOrNull());
    }

    @Override // com.taobao.android.weex.mega.MegaModule
    public void asyncCall(@Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject, @Nullable final WeexCallback weexCallback) {
        WeexTracing.begin("MegaAdapterAsyncCall");
        this.mAbilityEnv.withContext(getWeexInstance().getContext());
        this.mAbilityHubAdapter.asyncCall(str, str2, this.mInvokeContext, jSONObject, new IOnCallbackListener() { // from class: com.taobao.android.weex_ability.modules.WeexMegaBridgeModule.2
            @Override // com.alibaba.ability.callback.IOnCallbackListener
            public void onCallback(@NotNull ExecuteResult executeResult) {
                WeexCallback weexCallback2 = weexCallback;
                if (weexCallback2 != null) {
                    weexCallback2.invokeAndKeepAlive(executeResult.toFormattedData());
                }
            }
        }, false);
        WeexTracing.end("MegaAdapterAsyncCall");
    }

    @Override // com.taobao.android.weex.mega.MegaModule
    public WeexValue syncCall(@Nullable String str, @Nullable String str2, @Nullable JSONObject jSONObject) {
        WeexTracing.begin("MegaAdapterSyncCall");
        this.mAbilityEnv.withContext(getWeexInstance().getContext());
        ExecuteResult executeResultSyncCall = this.mAbilityHubAdapter.syncCall(str, str2, this.mInvokeContext, jSONObject, sEmtpyCallback);
        WeexTracing.end("MegaAdapterSyncCall");
        WeexTracing.begin("MegaToFormattedData");
        JSONObject jSONObject2 = new JSONObject(executeResultSyncCall.toFormattedData());
        WeexTracing.end("MegaToFormattedData");
        return WeexValueImpl.ofJSONObject(jSONObject2);
    }

    private String getOriginURLString(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Uri uri = Uri.parse(str);
        StringBuilder sb = new StringBuilder();
        if (uri.isHierarchical()) {
            sb.append(uri.getScheme());
            sb.append("://");
            sb.append(uri.getAuthority());
        }
        return sb.toString();
    }

    private Map<String, Object> buildCommonUserContext() {
        HashMap map = new HashMap();
        map.put(MUSConfig.INSTANCE, getWeexInstance());
        return map;
    }

    private Map<String, Object> buildCommonUserData() {
        HashMap map = new HashMap();
        if (getWeexInstance() instanceof WeexInstance) {
            WeexInstanceImpl weexInstanceImpl = (WeexInstanceImpl) getWeexInstance();
            map.put("url", weexInstanceImpl.getBundleUrl());
            map.put("pageId", String.valueOf(weexInstanceImpl.getInstanceId()));
            map.put("ut_page_object", weexInstanceImpl.getTag("ut_page_object"));
        }
        return map;
    }

    @Override // com.taobao.android.weex.module.WeexInnerModule, com.taobao.android.weex.WeexModule
    public void onMainThreadDestroy() {
        super.onMainThreadDestroy();
        this.mAbilityHubAdapter.destroy();
    }
}
