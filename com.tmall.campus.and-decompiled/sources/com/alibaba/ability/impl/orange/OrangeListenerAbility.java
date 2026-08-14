package com.alibaba.ability.impl.orange;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.AliConfigListener;
import com.taobao.android.abilityidl.ability.AbsOrangeListenerAbility;
import com.taobao.android.abilityidl.ability.IOrangeListenerListener;
import com.taobao.android.abilityidl.ability.OrangeListenerListenerInfo;
import com.taobao.android.abilityidl.ability.OrangeListenerUpdateInfo;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OrangeListenerAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class OrangeListenerAbility extends AbsOrangeListenerAbility {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public ConfigListenerImpl mListener;

    /* JADX INFO: compiled from: OrangeListenerAbility.kt */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: OrangeListenerAbility.kt */
    public final class ConfigListenerImpl implements OConfigListener {
        public IOrangeListenerListener callback;

        @NotNull
        public String groupName;
        public final /* synthetic */ OrangeListenerAbility this$0;

        public ConfigListenerImpl(@NotNull OrangeListenerAbility orangeListenerAbility, @NotNull String groupName, IOrangeListenerListener callback) {
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.this$0 = orangeListenerAbility;
            this.groupName = groupName;
            this.callback = callback;
        }

        @NotNull
        public final String getGroupName() {
            return this.groupName;
        }

        @Override // com.taobao.orange.OConfigListener
        public void onConfigUpdate(@NotNull String namespace, @NotNull Map<String, String> args) {
            Intrinsics.checkNotNullParameter(namespace, "namespace");
            Intrinsics.checkNotNullParameter(args, "args");
            try {
                OrangeListenerUpdateInfo orangeListenerUpdateInfo = new OrangeListenerUpdateInfo();
                orangeListenerUpdateInfo.group = namespace;
                orangeListenerUpdateInfo.configVersion = String.valueOf(args.get(AliConfigListener.CONFIG_VERSION));
                orangeListenerUpdateInfo.fromCache = Boolean.parseBoolean(String.valueOf(args.get(AliConfigListener.FROM_CACHE)));
                this.callback.onUpdate(orangeListenerUpdateInfo);
            } catch (Exception e) {
                LoggingUtils.INSTANCE.logE("OrangeListenerAbility", "onConfigUpdate error: " + e.getMessage());
            }
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsOrangeListenerAbility
    public void setListener(@NotNull IAbilityContext context, @NotNull OrangeListenerListenerInfo params, @NotNull IOrangeListenerListener callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            synchronized (this) {
                try {
                    if (this.mListener != null) {
                        OrangeConfig orangeConfig = OrangeConfig.getInstance();
                        ConfigListenerImpl configListenerImpl = this.mListener;
                        Intrinsics.checkNotNull(configListenerImpl);
                        String[] strArr = {configListenerImpl.getGroupName()};
                        ConfigListenerImpl configListenerImpl2 = this.mListener;
                        Intrinsics.checkNotNull(configListenerImpl2);
                        orangeConfig.unregisterListener(strArr, configListenerImpl2);
                    }
                    this.mListener = new ConfigListenerImpl(this, params.group, callback);
                    OrangeConfig orangeConfig2 = OrangeConfig.getInstance();
                    ConfigListenerImpl configListenerImpl3 = this.mListener;
                    Intrinsics.checkNotNull(configListenerImpl3);
                    String[] strArr2 = {configListenerImpl3.getGroupName()};
                    ConfigListenerImpl configListenerImpl4 = this.mListener;
                    Intrinsics.checkNotNull(configListenerImpl4);
                    orangeConfig2.registerListener(strArr2, configListenerImpl4, true);
                    Unit unit = Unit.INSTANCE;
                } finally {
                }
            }
        } catch (Exception e) {
            callback.onError(new ErrorResult("500", "未知错误: " + e.getMessage(), (Map) null, 4, (DefaultConstructorMarker) null));
        }
    }

    @Override // com.taobao.android.abilityidl.ability.AbsOrangeListenerAbility
    public void unsetListener(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            synchronized (this) {
                try {
                    if (this.mListener != null) {
                        OrangeConfig orangeConfig = OrangeConfig.getInstance();
                        ConfigListenerImpl configListenerImpl = this.mListener;
                        Intrinsics.checkNotNull(configListenerImpl);
                        String[] strArr = {configListenerImpl.getGroupName()};
                        ConfigListenerImpl configListenerImpl2 = this.mListener;
                        Intrinsics.checkNotNull(configListenerImpl2);
                        orangeConfig.unregisterListener(strArr, configListenerImpl2);
                        this.mListener = null;
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                }
            }
        } catch (Exception e) {
            callback.onError(new ErrorResult("500", "未知错误: " + e.getMessage(), (Map) null, 4, (DefaultConstructorMarker) null));
        }
    }

    @Override // com.taobao.android.abilityidl.AbsAbilityLifecycle, com.taobao.android.abilityidl.IAbilityLifecycle
    public void onDestroy() {
        super.onDestroy();
        try {
            synchronized (this) {
                try {
                    if (this.mListener != null) {
                        OrangeConfig orangeConfig = OrangeConfig.getInstance();
                        ConfigListenerImpl configListenerImpl = this.mListener;
                        Intrinsics.checkNotNull(configListenerImpl);
                        String[] strArr = {configListenerImpl.getGroupName()};
                        ConfigListenerImpl configListenerImpl2 = this.mListener;
                        Intrinsics.checkNotNull(configListenerImpl2);
                        orangeConfig.unregisterListener(strArr, configListenerImpl2);
                        this.mListener = null;
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                }
            }
        } catch (Exception e) {
            LoggingUtils.INSTANCE.logE("OrangeListenerAbility", "onDestroy error: " + e.getMessage());
        }
    }
}
