package com.tmall.campus.p1481ad.plugin;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.IWVWebView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.bean.AdNodeInfo;
import com.tmall.campus.p1481ad.takuad.incentivead.TakuIncentiveAdManager;
import com.tmall.campus.p1481ad.takuad.incentivead.util.TakuIncentiveAd;
import com.tmall.campus.p1481ad.takuad.insertad.TakuInsertAdManager;
import com.tmall.campus.p1481ad.util.AdWVDataTransferUtil;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(4)
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J&\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u001c\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u001c\u0010\u0010\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\u001c\u0010\u0016\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ad/plugin/AdBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "adWVResult", "Landroid/taobao/windvane/jsbridge/WVResult;", "adValue", "", IMUSWeexWatchAdapter.RECORD_EXECUTE, "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "getAdResource", "", "getIncentiveAd", "getInsertAdResource", "getOperateAdid", "nodeInfo", "Lcom/tmall/campus/ad/bean/AdNodeInfo;", "getProgramAdid", MessageID.onDestroy, "preloadIncentiveAd", "Companion", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdBridge extends WVApiPlugin {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (action != null) {
            switch (action.hashCode()) {
                case -1134674504:
                    if (action.equals("getIncentiveAd")) {
                        getIncentiveAd(params, callback);
                        return true;
                    }
                    break;
                case 518722656:
                    if (action.equals("getInsertAdResource")) {
                        getInsertAdResource(params, callback);
                        return true;
                    }
                    break;
                case 1482037575:
                    if (action.equals("getAdResource")) {
                        getAdResource(params, callback);
                        return true;
                    }
                    break;
                case 1757102373:
                    if (action.equals("preloadIncentiveAd")) {
                        preloadIncentiveAd(params, callback);
                        return true;
                    }
                    break;
            }
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.plugin.AdBridge$getAdResource$1 */
    /* JADX INFO: compiled from: AdBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.plugin.AdBridge$getAdResource$1", m86453f = "AdBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;
        final /* synthetic */ AdBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211021(String str, WVCallBackContext wVCallBackContext, AdBridge adBridge, Continuation<? super C211021> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
            this.this$0 = adBridge;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211021(this.$params, this.$callback, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211021) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                AdNodeInfo adNodeInfo = (AdNodeInfo) JSON.parseObject(this.$params, AdNodeInfo.class);
                if (adNodeInfo != null && adNodeInfo.isInValid()) {
                    WindVaneExtensionsKt.safeError$default(this.$callback, "invalid params!", null, null, 6, null);
                }
                AdBridge adBridge = this.this$0;
                Intrinsics.checkNotNull(adNodeInfo);
                boolean operateAdid = adBridge.getOperateAdid(adNodeInfo);
                boolean programAdid = this.this$0.getProgramAdid(adNodeInfo);
                if (operateAdid || programAdid) {
                    WindVaneExtensionsKt.safeSuccess(this.$callback, this.this$0.adWVResult(true));
                } else {
                    WindVaneExtensionsKt.safeSuccess(this.$callback, this.this$0.adWVResult(false));
                }
            } catch (Exception e) {
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            return Unit.INSTANCE;
        }
    }

    public final void getAdResource(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C211021(params, callback, this, null), 2, null);
        }
    }

    public final boolean getOperateAdid(AdNodeInfo nodeInfo) {
        String adid$default;
        String node = nodeInfo.getNode();
        return (node == null || StringsKt__StringsJVMKt.isBlank(node) || (adid$default = CampusAd.getAdid$default(nodeInfo.getNode(), null, null, null, 14, null)) == null || StringsKt__StringsJVMKt.isBlank(adid$default)) ? false : true;
    }

    public final boolean getProgramAdid(AdNodeInfo nodeInfo) {
        String adid$default;
        String programNode = nodeInfo.getProgramNode();
        return (programNode == null || StringsKt__StringsJVMKt.isBlank(programNode) || (adid$default = CampusAd.getAdid$default(null, nodeInfo.getProgramNode(), null, null, 13, null)) == null || StringsKt__StringsJVMKt.isBlank(adid$default)) ? false : true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.plugin.AdBridge$getInsertAdResource$1 */
    /* JADX INFO: compiled from: AdBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.plugin.AdBridge$getInsertAdResource$1", m86453f = "AdBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nAdBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdBridge.kt\ncom/tmall/campus/ad/plugin/AdBridge$getInsertAdResource$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
    public static final class C211041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211041(WVCallBackContext wVCallBackContext, String str, Continuation<? super C211041> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
            this.$params = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211041(this.$callback, this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String programNode;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                IWVWebView webview = this.$callback.getWebview();
                Context context = webview != null ? webview.getContext() : null;
                AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                AdNodeInfo adNodeInfo = (AdNodeInfo) JSON.parseObject(this.$params, AdNodeInfo.class);
                if (adNodeInfo != null && adNodeInfo.isInValid()) {
                    WindVaneExtensionsKt.safeError$default(this.$callback, "invalid params!", null, null, 6, null);
                }
                String adid$default = CampusAd.getAdid$default(adNodeInfo.getNode(), null, null, null, 14, null);
                if (adid$default != null && !StringsKt__StringsJVMKt.isBlank(adid$default)) {
                    CampusAd campusAd = CampusAd.INSTANCE;
                    Context context2 = this.$callback.getWebview().getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    FragmentManager supportFragmentManager = appCompatActivity != null ? appCompatActivity.getSupportFragmentManager() : null;
                    final WVCallBackContext wVCallBackContext = this.$callback;
                    campusAd.show(context2, null, adid$default, (32 & 8) != 0 ? null : null, (32 & 16) != 0 ? null : supportFragmentManager, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? null : new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ad.plugin.AdBridge.getInsertAdResource.1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            invoke(bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean z) {
                            if (z) {
                                WindVaneExtensionsKt.safeSuccess(wVCallBackContext, AdWVDataTransferUtil.INSTANCE.adWVResult(true));
                            } else {
                                WindVaneExtensionsKt.safeSuccess(wVCallBackContext, (JSONObject) null);
                            }
                        }
                    });
                } else {
                    String adid$default2 = CampusAd.getAdid$default(null, adNodeInfo.getProgramNode(), null, null, 13, null);
                    if (adid$default2 != null && !StringsKt__StringsJVMKt.isBlank(adid$default2) && (programNode = adNodeInfo.getProgramNode()) != null) {
                        TakuInsertAdManager.INSTANCE.loadWebViewInsertAd(programNode, this.$callback);
                    }
                }
            } catch (Exception e) {
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            return Unit.INSTANCE;
        }
    }

    public final void getInsertAdResource(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C211041(callback, params, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.plugin.AdBridge$preloadIncentiveAd$1 */
    /* JADX INFO: compiled from: AdBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.plugin.AdBridge$preloadIncentiveAd$1", m86453f = "AdBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C211051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211051(WVCallBackContext wVCallBackContext, String str, Continuation<? super C211051> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
            this.$params = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211051(this.$callback, this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211051) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String programNode;
            Unit unit;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                IWVWebView webview = this.$callback.getWebview();
                Context context = webview != null ? webview.getContext() : null;
                AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                AdNodeInfo adNodeInfo = (AdNodeInfo) JSON.parseObject(this.$params, AdNodeInfo.class);
                if (adNodeInfo != null && adNodeInfo.isProgramInValid()) {
                    WindVaneExtensionsKt.safeError$default(this.$callback, "invalid params!", null, null, 6, null);
                }
                String adid$default = CampusAd.getAdid$default(null, adNodeInfo.getProgramNode(), null, null, 13, null);
                if (adid$default != null && !StringsKt__StringsJVMKt.isBlank(adid$default) && (programNode = adNodeInfo.getProgramNode()) != null && !StringsKt__StringsJVMKt.isBlank(programNode)) {
                    TakuIncentiveAdManager takuIncentiveAdManager = TakuIncentiveAdManager.INSTANCE;
                    if (takuIncentiveAdManager.enablePreload()) {
                        if (takuIncentiveAdManager.isValidAdExist(adNodeInfo.getProgramNode())) {
                            WindVaneExtensionsKt.safeSuccess(this.$callback, (JSONObject) null);
                        } else {
                            if (appCompatActivity != null) {
                                WVCallBackContext wVCallBackContext = this.$callback;
                                takuIncentiveAdManager.setWVCallback(adNodeInfo.getProgramNode(), wVCallBackContext);
                                takuIncentiveAdManager.preloadIncentiveAd(adNodeInfo.getProgramNode(), appCompatActivity);
                                WindVaneExtensionsKt.safeSuccess(wVCallBackContext, (JSONObject) null);
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            if (unit == null) {
                                WindVaneExtensionsKt.safeError$default(this.$callback, "context is null", null, null, 6, null);
                            }
                        }
                    } else {
                        WindVaneExtensionsKt.safeError$default(this.$callback, "not allow preload ad!", null, null, 6, null);
                    }
                } else {
                    WindVaneExtensionsKt.safeError$default(this.$callback, "programAdid and programNode is null or empty", null, null, 6, null);
                }
            } catch (Exception unused) {
                WindVaneExtensionsKt.safeError(this.$callback, (String) null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void preloadIncentiveAd(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C211051(callback, params, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.plugin.AdBridge$getIncentiveAd$1 */
    /* JADX INFO: compiled from: AdBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.plugin.AdBridge$getIncentiveAd$1", m86453f = "AdBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nAdBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdBridge.kt\ncom/tmall/campus/ad/plugin/AdBridge$getIncentiveAd$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
    public static final class C211031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C211031(WVCallBackContext wVCallBackContext, String str, Continuation<? super C211031> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
            this.$params = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C211031(this.$callback, this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C211031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Unit unit;
            AppCompatActivity appCompatActivity;
            String adid$default;
            String programNode;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                IWVWebView webview = this.$callback.getWebview();
                unit = null;
                Context context = webview != null ? webview.getContext() : null;
                appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                AdNodeInfo adNodeInfo = (AdNodeInfo) JSON.parseObject(this.$params, AdNodeInfo.class);
                if (adNodeInfo != null && adNodeInfo.isProgramInValid()) {
                    WindVaneExtensionsKt.safeError$default(this.$callback, "invalid params!", null, null, 6, null);
                }
                adid$default = CampusAd.getAdid$default(null, adNodeInfo.getProgramNode(), null, null, 13, null);
                programNode = adNodeInfo.getProgramNode();
            } catch (Exception e) {
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            if (adid$default != null && !StringsKt__StringsJVMKt.isBlank(adid$default)) {
                if (programNode != null && !StringsKt__StringsJVMKt.isBlank(programNode)) {
                    TakuIncentiveAdManager takuIncentiveAdManager = TakuIncentiveAdManager.INSTANCE;
                    if (takuIncentiveAdManager.isValidAdExist(programNode)) {
                        takuIncentiveAdManager.setWVCallback(programNode, this.$callback);
                        if (appCompatActivity != null) {
                            takuIncentiveAdManager.showAd(appCompatActivity);
                            unit = Unit.INSTANCE;
                        }
                        if (unit == null) {
                            WindVaneExtensionsKt.safeError$default(this.$callback, "context is null", null, null, 6, null);
                        }
                    } else {
                        TakuIncentiveAd.INSTANCE.loadAd(programNode, this.$callback);
                    }
                    return Unit.INSTANCE;
                }
                WindVaneExtensionsKt.safeError$default(this.$callback, "programNode is null", null, null, 6, null);
                return Unit.INSTANCE;
            }
            WindVaneExtensionsKt.safeError$default(this.$callback, "programAdid is null", null, null, 6, null);
            return Unit.INSTANCE;
        }
    }

    public final void getIncentiveAd(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C211031(callback, params, null), 2, null);
        }
    }

    public final WVResult adWVResult(boolean adValue) {
        HashMap map = new HashMap();
        WVResult wVResult = new WVResult();
        map.put("adResource", Boolean.valueOf(adValue));
        try {
            wVResult.addData("data", new JSONObject((Map<?, ?>) map));
        } catch (Exception e) {
            e.printStackTrace();
            wVResult.addData("data", new JSONObject());
        }
        return wVResult;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        super.onDestroy();
        TakuIncentiveAd.INSTANCE.destroy();
        TakuInsertAdManager takuInsertAdManager = TakuInsertAdManager.INSTANCE;
        takuInsertAdManager.destroy();
        takuInsertAdManager.destroy();
        TakuIncentiveAdManager.INSTANCE.destroy();
    }
}
