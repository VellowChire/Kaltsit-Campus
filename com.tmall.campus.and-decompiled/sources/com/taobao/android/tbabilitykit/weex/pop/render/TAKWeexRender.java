package com.taobao.android.tbabilitykit.weex.pop.render;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.ability.pop.render.ActivityLifeCycleCbRender;
import com.taobao.android.abilitykit.ability.pop.render.BaseRender;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRenderCallback;
import com.taobao.android.abilitykit.ability.pop.render.PopErrorView;
import com.taobao.android.abilitykit.utils.OrangeUtil;
import com.taobao.android.tbabilitykit.C20185R;
import com.taobao.weex.IWXRenderListener;
import com.taobao.weex.WXSDKInstance;
import com.taobao.weex.WXSDKManager;
import com.taobao.weex.common.WXErrorCode;
import com.taobao.weex.common.WXRenderStrategy;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TAKWeexRender<PARAMS extends AKPopParams, CONTEXT extends AKUIAbilityRuntimeContext> extends ActivityLifeCycleCbRender<PARAMS, CONTEXT> {
    private final String TAG = "TAKWeexPopRender";
    CONTEXT abilityContext;
    private Weex1ComputeScreenAdapter adapter;
    private WXSDKInstance mInstance;

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public boolean canContentViewScrollVertically(@NonNull View view, int i) {
        return false;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.ActivityLifeCycleCbRender
    public void doCreateView(@NonNull CONTEXT context, @NonNull PARAMS params, @Nullable View view, @NonNull final IAKPopRenderCallback iAKPopRenderCallback) {
        this.abilityContext = context;
        AKPopParams aKPopParams = this.mParams;
        if (aKPopParams == null || TextUtils.isEmpty(aKPopParams.url)) {
            iAKPopRenderCallback.onRenderFailed(new AKAbilityError(AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR, "url is empty"), null);
            return;
        }
        final Context context2 = context.getContext();
        if (context2 == null) {
            iAKPopRenderCallback.onRenderFailed(new AKAbilityError(AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR, "context is null"), null);
            return;
        }
        boolean zDowngradeListenWeex1 = OrangeUtil.downgradeListenWeex1();
        if (this.mInstance == null) {
            this.mInstance = new WXSDKInstance(context2);
            final AKAbilityEngine abilityEngine = context.getAbilityEngine();
            this.mInstance.registerRenderListener(new IWXRenderListener() { // from class: com.taobao.android.tbabilitykit.weex.pop.render.TAKWeexRender.1
                public void onRefreshSuccess(WXSDKInstance wXSDKInstance, int i, int i2) {
                }

                public void onRenderSuccess(WXSDKInstance wXSDKInstance, int i, int i2) {
                }

                public void onViewCreated(WXSDKInstance wXSDKInstance, View view2) {
                    if (view2 != null) {
                        view2.setTag(C20185R.id.tak_pop_ability_engine_tag, abilityEngine);
                        view2.setClickable(true);
                        iAKPopRenderCallback.onRenderSuccess(view2);
                        return;
                    }
                    iAKPopRenderCallback.onRenderFailed(new AKAbilityError(10000, "weex view create failed"), null);
                }

                public void onException(WXSDKInstance wXSDKInstance, String str, String str2) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (str.equals(WXErrorCode.WX_DEGRAD_ERR.getErrorCode()) || str.equals(WXErrorCode.WX_DEGRAD_ERR_INSTANCE_CREATE_FAILED.getErrorCode()) || str.equals(WXErrorCode.WX_DEGRAD_ERR_NETWORK_BUNDLE_DOWNLOAD_FAILED.getErrorCode()) || str.equals(WXErrorCode.WX_DEGRAD_ERR_BUNDLE_CONTENTTYPE_ERROR.getErrorCode()) || str.equals(WXErrorCode.WX_DEGRAD_ERR_NETWORK_CHECK_CONTENT_LENGTH_FAILED.getErrorCode())) {
                        iAKPopRenderCallback.onRenderFailed(new AKAbilityError(10000, "weex error:" + str), new PopErrorView(context2, ((BaseRender) TAKWeexRender.this).mParams));
                    }
                }
            });
            this.adapter = new Weex1ComputeScreenAdapter();
            if (!zDowngradeListenWeex1) {
                this.mInstance.setPageName(this.mParams.url);
                this.mInstance.setInitListener(new WXSDKManager.IInitListener() { // from class: com.taobao.android.tbabilitykit.weex.pop.render.TAKWeexRender.2
                    public void onInitSuccess() {
                        TAKWeexRender.this.mInstance.setComputeScreenAdapter(TAKWeexRender.this.adapter);
                        TAKWeexRender.this.mInstance.renderByUrl("TAKWeexPopRender", ((BaseRender) TAKWeexRender.this).mParams.url, (Map) null, (String) null, WXRenderStrategy.APPEND_ASYNC);
                    }

                    public void onInitFail(String str, String str2) {
                        iAKPopRenderCallback.onRenderFailed(new AKAbilityError(10000, "weex error:" + str), new PopErrorView(context2, ((BaseRender) TAKWeexRender.this).mParams));
                    }
                });
            }
        }
        if (zDowngradeListenWeex1) {
            this.mInstance.setComputeScreenAdapter(this.adapter);
            this.mInstance.renderByUrl("TAKWeexPopRender", this.mParams.url, (Map) null, (String) null, WXRenderStrategy.APPEND_ASYNC);
        }
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onSizeChanged(int i, int i2) {
        Weex1ComputeScreenAdapter weex1ComputeScreenAdapter;
        if (this.mInstance == null || this.abilityContext == null || this.mParams == null || i <= 0 || i2 <= 0 || (weex1ComputeScreenAdapter = this.adapter) == null) {
            return;
        }
        weex1ComputeScreenAdapter.rect = new Rect(0, 0, i, i2);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.ActivityLifeCycleCbRender, com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onViewDetached(@Nullable View view) {
        super.onViewDetached(view);
        WXSDKInstance wXSDKInstance = this.mInstance;
        if (wXSDKInstance == null || wXSDKInstance.isDestroy()) {
            return;
        }
        this.mInstance.destroy();
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.BaseRender, com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onLifecycleCallback(String str, @Nullable JSONObject jSONObject) {
        WXSDKInstance wXSDKInstance;
        super.onLifecycleCallback(str, jSONObject);
        if (IAKPopRender.LifecycleType.ANIMATION_POSITION_CHANGE.equals(str) || (wXSDKInstance = this.mInstance) == null) {
            return;
        }
        wXSDKInstance.fireGlobalEventCallback(str, jSONObject);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.ActivityLifeCycleCbRender
    public void onActivityLifeCycleEvent(@NonNull String str, @Nullable Bundle bundle) {
        if (this.mInstance == null) {
        }
        str.hashCode();
        switch (str) {
            case "onCreated":
                this.mInstance.onActivityCreate();
                break;
            case "onStarted":
                this.mInstance.onActivityStart();
                break;
            case "onStopped":
                this.mInstance.onActivityStop();
                break;
            case "onPaused":
                this.mInstance.onActivityPause();
                break;
            case "onResume":
                this.mInstance.onActivityResume();
                break;
            case "onDestroyed":
                this.mInstance.onActivityDestroy();
                break;
        }
    }
}
