package com.taobao.themis.kernel.manager;

import android.app.Activity;
import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.entity.InstanceStartParams;
import com.taobao.themis.kernel.extension.page.TMSReloadExtension;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.monitor.RumPerformanceMonitor;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.mtop.intf.Mtop;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSInstanceManager.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSInstanceManager {

    @NotNull
    public static final TMSInstanceManager INSTANCE = new TMSInstanceManager();

    @NotNull
    public static final ConcurrentHashMap<String, WeakReference<TMSInstance>> mInstanceMap = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: TMSInstanceManager.kt */
    public enum InstanceControlStrategy {
        UNI_APP_SINGLETON
    }

    /* JADX INFO: compiled from: TMSInstanceManager.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstanceControlStrategy.values().length];
            iArr[InstanceControlStrategy.UNI_APP_SINGLETON.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    @NotNull
    public static final TMSInstance createInstance(@NotNull Activity activity, @NotNull InstanceStartParams startParams, @NotNull TMSContainerType containerType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(startParams, "startParams");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        TMSInstance tMSInstance = new TMSInstance(activity, startParams, containerType);
        tMSInstance.registerExtension(new RumPerformanceMonitor(tMSInstance));
        tMSInstance.addLifecycleListener(new TMSReloadExtension(tMSInstance));
        ConcurrentHashMap<String, WeakReference<TMSInstance>> concurrentHashMap = mInstanceMap;
        String instanceId = tMSInstance.getInstanceId();
        Intrinsics.checkNotNullExpressionValue(instanceId, "instance.instanceId");
        concurrentHashMap.put(instanceId, new WeakReference<>(tMSInstance));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("instanceId", tMSInstance.mInstanceId);
        jSONObject.put("url", tMSInstance.getUrl());
        jSONObject.put("containerType", containerType.name());
        Unit unit = Unit.INSTANCE;
        TMSRemoteLogger.m78617i("Themis/Global/AppContainer", Mtop.InterfaceC25476Id.OPEN, "TMS_Global", "TMS_1", jSONObject);
        return tMSInstance;
    }

    @JvmStatic
    @Nullable
    public static final TMSInstance findInstanceById(@Nullable String str) {
        WeakReference<TMSInstance> weakReference = mInstanceMap.get(str);
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @JvmStatic
    public static final void removeInstance(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        mInstanceMap.remove(instance.getInstanceId());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("instanceId", instance.mInstanceId);
        jSONObject.put("url", instance.getUrl());
        Unit unit = Unit.INSTANCE;
        TMSRemoteLogger.m78617i("Themis/Global/AppContainer", "CLOSE", "TMS_Global", "TMS_1", jSONObject);
    }

    @JvmStatic
    public static final void executeInstanceControl(@NotNull TMSInstance newInstance, @NotNull InstanceControlStrategy controlStrategy) {
        Intrinsics.checkNotNullParameter(newInstance, "newInstance");
        Intrinsics.checkNotNullParameter(controlStrategy, "controlStrategy");
        if (WhenMappings.$EnumSwitchMapping$0[controlStrategy.ordinal()] == 1) {
            Iterator<Map.Entry<String, WeakReference<TMSInstance>>> it = mInstanceMap.entrySet().iterator();
            while (it.hasNext()) {
                TMSInstance tMSInstance = it.next().getValue().get();
                if (tMSInstance != null && tMSInstance.getSolutionType() == TMSSolutionType.UNIAPP && Intrinsics.areEqual(tMSInstance.getUniAppId(), newInstance.getUniAppId()) && tMSInstance.getContainerType() == TMSContainerType.GENERIC && !Intrinsics.areEqual(tMSInstance.mInstanceId, newInstance.mInstanceId)) {
                    tMSInstance.getPageManager().exitAllPage();
                }
            }
        }
    }
}
