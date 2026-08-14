package com.taobao.android.abilitykit;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class AKAbilityRuntimeContext {
    private WeakReference<AKAbilityEngine> abilityEngineWeakReference;
    private JSONObject chainStorage;
    private AKIContainer container;
    private WeakReference<Context> contextWeakReference;
    private AKUserContext userContext;
    private AKIViewModel viewModel;

    public Context getContext() {
        WeakReference<Context> weakReference = this.contextWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void setContext(Context context) {
        this.contextWeakReference = new WeakReference<>(context);
    }

    public AKIContainer getContainer() {
        return this.container;
    }

    public void setContainer(AKIContainer aKIContainer) {
        this.container = aKIContainer;
    }

    public AKIViewModel getViewModel() {
        return this.viewModel;
    }

    public void setViewModel(AKIViewModel aKIViewModel) {
        this.viewModel = aKIViewModel;
    }

    public JSONObject getChainStorage() {
        if (this.chainStorage == null) {
            this.chainStorage = new JSONObject();
        }
        return this.chainStorage;
    }

    public void setChainStorage(JSONObject jSONObject) {
        this.chainStorage = jSONObject;
    }

    public AKAbilityEngine getAbilityEngine() {
        WeakReference<AKAbilityEngine> weakReference = this.abilityEngineWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void setAbilityEngine(AKAbilityEngine aKAbilityEngine) {
        this.abilityEngineWeakReference = new WeakReference<>(aKAbilityEngine);
    }

    public <T> AKUserContext<T> getUserContext() {
        return this.userContext;
    }

    public void setUserContext(AKUserContext aKUserContext) {
        this.userContext = aKUserContext;
    }
}
