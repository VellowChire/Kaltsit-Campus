package com.taobao.themis.uniapp.launch;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.launcher.TMSBaseLauncher;
import com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.manager.TMSInstanceManager;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSUniAppInstanceControlStep.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\nH\u0014J\b\u0010\f\u001a\u00020\nH\u0014¨\u0006\u000e"}, m86443d2 = {"Lcom/taobao/themis/uniapp/launch/TMSUniAppInstanceControlStep;", "Lcom/taobao/themis/kernel/launcher/step/TMSBaseLaunchStep;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "launcher", "Lcom/taobao/themis/kernel/launcher/TMSBaseLauncher;", "(Lcom/taobao/themis/kernel/TMSInstance;Lcom/taobao/themis/kernel/launcher/TMSBaseLauncher;)V", "getName", "", "onAfterExecute", "", "onBeforeExecute", "onExecuting", "Companion", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSUniAppInstanceControlStep extends TMSBaseLaunchStep {
    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    public void onAfterExecute() {
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    public void onBeforeExecute() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSUniAppInstanceControlStep(@NotNull TMSInstance instance, @NotNull TMSBaseLauncher launcher) {
        super(instance, launcher);
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    @NotNull
    public String getName() {
        return "TMSUniAppInstanceControlStep";
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    public void onExecuting() {
        AppManifest manifest;
        AppManifest.Container container;
        if (!TMSConfigUtils.enableInstanceControl()) {
            String str = this.mModuleName;
            String str2 = this.mParentTraceId;
            String str3 = this.mLogTraceId;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("breakMsg", "ORANGE_DISABLE");
            Unit unit = Unit.INSTANCE;
            TMSRemoteLogger.m78617i(str, "ON_CONTINUE", str2, str3, jSONObject);
            onSuccess();
            return;
        }
        TMSMetaInfoWrapper metaInfo = this.mInstance.getMetaInfo();
        AppManifest.InstanceControl instanceControl = null;
        if (metaInfo != null && (manifest = metaInfo.getManifest()) != null && (container = manifest.getContainer()) != null) {
            instanceControl = container.getInstanceControl();
        }
        if (instanceControl == null) {
            String str4 = this.mModuleName;
            String str5 = this.mParentTraceId;
            String str6 = this.mLogTraceId;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("breakMsg", "NO_CONFIG");
            Unit unit2 = Unit.INSTANCE;
            TMSRemoteLogger.m78617i(str4, "ON_CONTINUE", str5, str6, jSONObject2);
            onSuccess();
            return;
        }
        if (!Intrinsics.areEqual(instanceControl.getSingletonApp(), Boolean.TRUE)) {
            String str7 = this.mModuleName;
            String str8 = this.mParentTraceId;
            String str9 = this.mLogTraceId;
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("breakMsg", "NOT_SINGLE");
            Unit unit3 = Unit.INSTANCE;
            TMSRemoteLogger.m78617i(str7, "ON_CONTINUE", str8, str9, jSONObject3);
            onSuccess();
            return;
        }
        TMSInstance mInstance = this.mInstance;
        Intrinsics.checkNotNullExpressionValue(mInstance, "mInstance");
        TMSInstanceManager.executeInstanceControl(mInstance, TMSInstanceManager.InstanceControlStrategy.UNI_APP_SINGLETON);
        onSuccess();
    }
}
