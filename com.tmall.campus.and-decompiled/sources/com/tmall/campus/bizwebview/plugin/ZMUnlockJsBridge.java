package com.tmall.campus.bizwebview.plugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSON;
import com.mvlock.supriseble.bluetooth.MvLockManager;
import com.mvlock.supriseble.bluetooth.data.JsonData;
import com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$MvResultCallBack;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.bizwebview.plugin.bean.UnlockParams;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ZMUnlockJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J&\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/ZMUnlockJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "disConnectBle", "", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "isValidMacAddress", "mac", MessageID.onDestroy, "unlock", "Lkotlinx/coroutines/Job;", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ZMUnlockJsBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (Intrinsics.areEqual(action, "unlock")) {
            unlock(params, callback);
            return true;
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError(callback, "the method: " + action + " is not supported!");
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.ZMUnlockJsBridge$unlock$1 */
    /* JADX INFO: compiled from: ZMUnlockJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.ZMUnlockJsBridge$unlock$1", m86453f = "ZMUnlockJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;
        final /* synthetic */ ZMUnlockJsBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215611(String str, ZMUnlockJsBridge zMUnlockJsBridge, WVCallBackContext wVCallBackContext, Continuation<? super C215611> continuation) {
            super(2, continuation);
            this.$params = str;
            this.this$0 = zMUnlockJsBridge;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215611(this.$params, this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            UnlockParams unlockParams;
            String macAddress;
            String syncData;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                unlockParams = (UnlockParams) JSON.parseObject(this.$params, UnlockParams.class);
                macAddress = unlockParams.getMacAddress();
            } catch (Exception e) {
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            if (macAddress != null && macAddress.length() != 0 && (syncData = unlockParams.getSyncData()) != null && syncData.length() != 0) {
                if (!this.this$0.isValidMacAddress(unlockParams.getMacAddress())) {
                    WindVaneExtensionsKt.safeError(this.$callback, "mac address invalid params!");
                    return Unit.INSTANCE;
                }
                MvLockManager.Companion companion = MvLockManager.INSTANCE;
                companion.getManager().registMvLock(AppInfo.INSTANCE.getApplication());
                MvLockManager manager = companion.getManager();
                String macAddress2 = unlockParams.getMacAddress();
                String syncData2 = unlockParams.getSyncData();
                final ZMUnlockJsBridge zMUnlockJsBridge = this.this$0;
                final WVCallBackContext wVCallBackContext = this.$callback;
                manager.openLock(macAddress2, syncData2, new MvLockCallBack$MvResultCallBack() { // from class: com.tmall.campus.bizwebview.plugin.ZMUnlockJsBridge.unlock.1.1
                    @Override // com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$MvResultCallBack
                    public void onSuccess(@NotNull String result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        zMUnlockJsBridge.disConnectBle();
                        WindVaneExtensionsKt.safeSuccess(wVCallBackContext, result);
                    }

                    @Override // com.mvlock.supriseble.bluetooth.interfaces.MvLockCallBack$MvResultCallBack
                    public void onFail(@NotNull String result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        zMUnlockJsBridge.disConnectBle();
                        try {
                            JsonData jsonData = (JsonData) JSON.parseObject(result, JsonData.class);
                            StringBuilder sb = new StringBuilder();
                            sb.append("resultCode:");
                            sb.append(jsonData != null ? Integer.valueOf(jsonData.getResultCode()) : null);
                            sb.append(", resultMsg:");
                            sb.append(jsonData != null ? jsonData.getResultMsg() : null);
                            sb.append(", resultData:");
                            sb.append(jsonData != null ? jsonData.getResultData() : null);
                            WindVaneExtensionsKt.safeError(wVCallBackContext, sb.toString());
                        } catch (Exception unused) {
                            WindVaneExtensionsKt.safeError(wVCallBackContext, result);
                        }
                    }
                });
                return Unit.INSTANCE;
            }
            WindVaneExtensionsKt.safeError(this.$callback, "invalid params!");
            return Unit.INSTANCE;
        }
    }

    public final Job unlock(String params, WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C215611(params, this, callback, null), 2, null);
        }
        return null;
    }

    public final void disConnectBle() {
        try {
            MvLockManager.Companion companion = MvLockManager.INSTANCE;
            companion.getManager().disConnectMvLockBle();
            companion.getManager().cancelBle();
            companion.getManager().unRegistMvLock();
        } catch (Exception unused) {
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        super.onDestroy();
        try {
            MvLockManager.INSTANCE.getManager().unRegistMvLock();
        } catch (Exception unused) {
        }
    }

    public final boolean isValidMacAddress(String mac) {
        return new Regex("^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$").matches(mac);
    }
}
