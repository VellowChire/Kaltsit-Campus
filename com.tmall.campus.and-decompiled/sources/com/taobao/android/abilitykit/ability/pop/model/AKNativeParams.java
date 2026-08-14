package com.taobao.android.abilitykit.ability.pop.model;

import android.content.pm.ActivityInfo;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.utils.JsonUtil;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AKNativeParams.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AKNativeParams extends AKPopParams {

    @Nullable
    private ActivityInfo activityInfo;

    @Nullable
    private String droidFragmentTag;
    private boolean enablePadActTransition;

    @Nullable
    private String fragmentClass;
    private boolean recoverWindow;
    private boolean recreateOnSysChanged;
    private int showWithCode;

    public AKNativeParams(@Nullable JSONObject jSONObject) {
        super(jSONObject);
        this.showWithCode = -1;
        this.enablePadActTransition = true;
        JSONObject jSONObject2 = this.extConfig;
        if (jSONObject2 != null) {
            this.fragmentClass = JsonUtil.getString(jSONObject2, "fragmentClass", null);
            this.droidFragmentTag = JsonUtil.getString(this.extConfig, "droidFragmentTag", null);
            this.showWithCode = JsonUtil.getInt(this.extConfig, "showNativeWithCode", -1);
            this.recreateOnSysChanged = JsonUtil.getBoolean(this.extConfig, "recreateOnSysChanged", false);
            this.recoverWindow = JsonUtil.getBoolean(this.extConfig, "recoverWindow", false);
            this.enablePadActTransition = JsonUtil.getBoolean(this.extConfig, "enablePadActTransition", true);
        }
        if (this.content == null) {
            this.content = new JSONObject(0);
        }
    }

    @Nullable
    public final String getFragmentClass() {
        return this.fragmentClass;
    }

    public final void setFragmentClass(@Nullable String str) {
        this.fragmentClass = str;
    }

    @Nullable
    public final String getDroidFragmentTag() {
        return this.droidFragmentTag;
    }

    public final void setDroidFragmentTag(@Nullable String str) {
        this.droidFragmentTag = str;
    }

    public final int getShowWithCode() {
        return this.showWithCode;
    }

    public final void setShowWithCode(int i) {
        this.showWithCode = i;
    }

    public final boolean getRecoverWindow() {
        return this.recoverWindow;
    }

    public final void setRecoverWindow(boolean z) {
        this.recoverWindow = z;
    }

    @Nullable
    public final ActivityInfo getActivityInfo() {
        return this.activityInfo;
    }

    public final void setActivityInfo(@Nullable ActivityInfo activityInfo) {
        this.activityInfo = activityInfo;
    }

    public final boolean getRecreateOnSysChanged() {
        return this.recreateOnSysChanged;
    }

    public final void setRecreateOnSysChanged(boolean z) {
        this.recreateOnSysChanged = z;
    }

    public final boolean getEnablePadActTransition() {
        return this.enablePadActTransition;
    }

    public final void setEnablePadActTransition(boolean z) {
        this.enablePadActTransition = z;
    }
}
