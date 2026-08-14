package com.taobao.android.tbabilitykit.windvane.pop.render;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.taobao.windvane.extra.p001uc.WVUCWebChromeClient;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.C19606R;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.ability.pop.render.ActivityLifeCycleCbRender;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRenderCallback;
import com.taobao.android.abilitykit.ability.pop.render.PopErrorView;
import com.taobao.android.abilitykit.utils.OrangeUtil;
import com.taobao.android.tbabilitykit.C20185R;
import com.taobao.android.tbabilitykit.pop.ActivityResultDispatcher;
import com.taobao.android.tbabilitykit.pop.ActivityResultListener;
import com.taobao.browser.BrowserHybridWebView;

/* JADX INFO: loaded from: classes6.dex */
public class TAKWindvaneRender<PARAMS extends AKPopParams, CONTEXT extends AKUIAbilityRuntimeContext> extends ActivityLifeCycleCbRender<PARAMS, CONTEXT> {
    CONTEXT mAkCtx;
    WVUCWebView mWebView;
    boolean mCanScroll = false;
    ActivityResultListener mActRetListener = null;

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onSizeChanged(int i, int i2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.abilitykit.ability.pop.render.ActivityLifeCycleCbRender
    public void doCreateView(@NonNull CONTEXT context, @NonNull PARAMS params, @Nullable View view, @NonNull IAKPopRenderCallback iAKPopRenderCallback) {
        this.mAkCtx = context;
        AKPopParams aKPopParams = this.mParams;
        if (aKPopParams == null || TextUtils.isEmpty(aKPopParams.url)) {
            iAKPopRenderCallback.onRenderFailed(new AKAbilityError(AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR, "WindVane url is empty"), null);
            return;
        }
        Context context2 = this.mAkCtx.getContext();
        if (context2 == 0) {
            iAKPopRenderCallback.onRenderFailed(new AKAbilityError(90001, "WV render context is null"), null);
            return;
        }
        BrowserHybridWebView browserHybridWebView = new BrowserHybridWebView(context2) { // from class: com.taobao.android.tbabilitykit.windvane.pop.render.TAKWindvaneRender.1
            public boolean coreDispatchTouchEvent(MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() == 0 || motionEvent.getPointerCount() > 1) {
                    TAKWindvaneRender.this.mCanScroll = true;
                }
                return super.coreDispatchTouchEvent(motionEvent);
            }

            public boolean coreOverScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
                TAKWindvaneRender tAKWindvaneRender = TAKWindvaneRender.this;
                boolean z2 = i6 > 0 && i4 > 0;
                tAKWindvaneRender.mCanScroll = z2;
                requestDisallowInterceptTouchEvent(z2);
                return super.coreOverScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
            }
        };
        this.mWebView = browserHybridWebView;
        browserHybridWebView.getView().setTag(C20185R.id.tak_pop_ability_engine_tag, context.getAbilityEngine());
        this.mWebView.getWvUIModel().setLoadingView(View.inflate(context.getContext(), C19606R.layout.ability_kit_loading, null));
        this.mWebView.setWebChromeClient(new WVUCWebChromeClient());
        this.mWebView.setWebViewClient(new WVUCWebViewClient(context2));
        this.mWebView.loadUrl(this.mParams.url);
        iAKPopRenderCallback.onRenderSuccess(this.mWebView);
        this.mWebView.getWvUIModel().setErrorView(new PopErrorView(context2, params));
        if (context2 instanceof ActivityResultDispatcher) {
            ActivityResultListener activityResultListener = new ActivityResultListener() { // from class: com.taobao.android.tbabilitykit.windvane.pop.render.TAKWindvaneRender.2
                @Override // com.taobao.android.tbabilitykit.pop.ActivityResultListener
                public void onActivityResult(int i, int i2, @org.jetbrains.annotations.Nullable Intent intent) {
                    TAKWindvaneRender.this.mWebView.onActivityResult(i, i2, intent);
                }
            };
            this.mActRetListener = activityResultListener;
            ((ActivityResultDispatcher) context2).addListener(activityResultListener);
        }
        if (params.popConfig.isOpaque()) {
            return;
        }
        this.mWebView.getView().setBackgroundColor(0);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public boolean canContentViewScrollVertically(@NonNull View view, int i) {
        return this.mCanScroll;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.ActivityLifeCycleCbRender, com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onViewDetached(@Nullable View view) {
        CONTEXT context;
        super.onViewDetached(view);
        WVUCWebView wVUCWebView = this.mWebView;
        if (wVUCWebView != null) {
            wVUCWebView.destroy();
        }
        if (this.mActRetListener == null || (context = this.mAkCtx) == null) {
            return;
        }
        Object context2 = context.getContext();
        if (context2 instanceof ActivityResultDispatcher) {
            ((ActivityResultDispatcher) context2).removeListener(this.mActRetListener);
        }
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.BaseRender, com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
    public void onLifecycleCallback(String str, @Nullable JSONObject jSONObject) {
        WVUCWebView wVUCWebView;
        super.onLifecycleCallback(str, jSONObject);
        if (IAKPopRender.LifecycleType.ANIMATION_POSITION_CHANGE.equals(str) || (wVUCWebView = this.mWebView) == null) {
            return;
        }
        wVUCWebView.fireEvent(str, jSONObject != null ? jSONObject.toJSONString() : null);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.ActivityLifeCycleCbRender
    public void onActivityLifeCycleEvent(@NonNull String str, @Nullable Bundle bundle) {
        if (this.mWebView == null || !OrangeUtil.isPopCbActivityLifeCycleEv()) {
            return;
        }
        str.hashCode();
        if (str.equals("onPaused")) {
            this.mWebView.onPause();
        } else if (str.equals("onResume")) {
            this.mWebView.onResume();
        }
    }
}
