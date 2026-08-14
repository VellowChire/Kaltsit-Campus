package com.tmall.campus.bizwebview.storage;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: StorageJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001c\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001c\u0010\r\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/storage/StorageJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "getValue", "", "putValue", EngineStorageAbility.API_REMOVE, "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class StorageJsBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -847413691) {
                if (iHashCode != -688781993) {
                    if (iHashCode == 1089391545 && action.equals("setStorage")) {
                        putValue(params, callback);
                        return true;
                    }
                } else if (action.equals("removeStorage")) {
                    remove(params, callback);
                    return true;
                }
            } else if (action.equals("getStorage")) {
                getValue(params, callback);
                return true;
            }
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the action: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.storage.StorageJsBridge$getValue$1 */
    /* JADX INFO: compiled from: StorageJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.storage.StorageJsBridge$getValue$1", m86453f = "StorageJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215621(String str, WVCallBackContext wVCallBackContext, Continuation<? super C215621> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215621(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String string;
            String str = "";
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                string = JSON.parseObject(this.$params).getString("key");
            } catch (Exception e) {
                e.printStackTrace();
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            if (TextUtils.isEmpty(string)) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "invalid key!", null, null, 6, null);
                return Unit.INSTANCE;
            }
            StorageKVPreferences storageKVPreferences = StorageKVPreferences.INSTANCE;
            Intrinsics.checkNotNull(string);
            String str2 = storageKVPreferences.get(string, "");
            if (str2 != null) {
                str = str2;
            }
            WindVaneExtensionsKt.safeSuccess(this.$callback, str);
            return Unit.INSTANCE;
        }
    }

    public final void getValue(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C215621(params, callback, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.storage.StorageJsBridge$remove$1 */
    /* JADX INFO: compiled from: StorageJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.storage.StorageJsBridge$remove$1", m86453f = "StorageJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215641(String str, WVCallBackContext wVCallBackContext, Continuation<? super C215641> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215641(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String string;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                string = JSON.parseObject(this.$params).getString("key");
            } catch (Exception e) {
                e.printStackTrace();
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            if (TextUtils.isEmpty(string)) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "invalid key!", null, null, 6, null);
                return Unit.INSTANCE;
            }
            StorageKVPreferences storageKVPreferences = StorageKVPreferences.INSTANCE;
            Intrinsics.checkNotNull(string);
            storageKVPreferences.remove(string);
            WindVaneExtensionsKt.safeSuccess(this.$callback, (JSONObject) null);
            return Unit.INSTANCE;
        }
    }

    public final void remove(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C215641(params, callback, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.storage.StorageJsBridge$putValue$1 */
    /* JADX INFO: compiled from: StorageJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.storage.StorageJsBridge$putValue$1", m86453f = "StorageJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215631(String str, WVCallBackContext wVCallBackContext, Continuation<? super C215631> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215631(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String string;
            String string2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                com.alibaba.fastjson.JSONObject object = JSON.parseObject(this.$params);
                string = object.getString("key");
                string2 = object.getString("value");
            } catch (JSONException e) {
                e.printStackTrace();
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            if (TextUtils.isEmpty(string)) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "invalid key!", null, null, 6, null);
                return Unit.INSTANCE;
            }
            StorageKVPreferences storageKVPreferences = StorageKVPreferences.INSTANCE;
            Intrinsics.checkNotNull(string);
            storageKVPreferences.put(string, string2);
            WindVaneExtensionsKt.safeSuccess(this.$callback, (JSONObject) null);
            return Unit.INSTANCE;
        }
    }

    public final void putValue(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C215631(params, callback, null), 2, null);
        }
    }
}
