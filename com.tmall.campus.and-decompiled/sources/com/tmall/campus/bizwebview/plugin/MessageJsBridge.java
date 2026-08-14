package com.tmall.campus.bizwebview.plugin;

import android.content.Context;
import android.content.Intent;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.text.Html;
import android.text.Spanned;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.didi.drouter.router.Result;
import com.didi.drouter.router.RouterCallback;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.Messager;
import com.tmall.campus.messager.service.api.OrderResponses;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.widget.dialog.DialogExtensionsKt;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.campus.webview.annotations.Version;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: MessageJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J&\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J#\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010\u000e¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/MessageJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "createConversation", "", "params", "", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "getCustomerServerRedPoint", "", "(Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Lkotlin/Unit;", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMessageJsBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageJsBridge.kt\ncom/tmall/campus/bizwebview/plugin/MessageJsBridge\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,118:1\n32#2,2:119\n*S KotlinDebug\n*F\n+ 1 MessageJsBridge.kt\ncom/tmall/campus/bizwebview/plugin/MessageJsBridge\n*L\n79#1:119,2\n*E\n"})
public final class MessageJsBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (Intrinsics.areEqual(action, "createConversation")) {
            createConversation(params, callback);
            return true;
        }
        if (Intrinsics.areEqual(action, "getCustomerServerRedPoint")) {
            getCustomerServerRedPoint(params, callback);
            return true;
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    public final Unit getCustomerServerRedPoint(String params, WVCallBackContext callback) {
        if (params == null || params.length() == 0) {
            if (callback == null) {
                return null;
            }
            WindVaneExtensionsKt.safeError(callback, (String) null);
            return Unit.INSTANCE;
        }
        if (callback == null) {
            return null;
        }
        try {
            Integer value = Messager.INSTANCE.getUnReadCustomerServiceMessageCount().getValue();
            if (value == null) {
                value = 0;
            }
            WindVaneExtensionsKt.safeSuccess(callback, value.intValue());
            return Unit.INSTANCE;
        } catch (Exception e) {
            e.printStackTrace();
            Logger.d$default(Logger.INSTANCE, "MessageJsBridge", "getCustomerServerRedPoint: error " + params, null, 4, null);
            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r7v8, types: [T, java.lang.Object] */
    public final Object createConversation(String params, WVCallBackContext callback) {
        if (params == null || params.length() == 0) {
            if (callback == null) {
                return null;
            }
            WindVaneExtensionsKt.safeError(callback, (String) null);
            return Unit.INSTANCE;
        }
        try {
            Logger.d$default(Logger.INSTANCE, "MessageJsBridge", "createConversation: " + params, null, 4, null);
            JSONObject jSONObject = new JSONObject(params);
            String string = jSONObject.getString("bizType");
            String string2 = jSONObject.getString("receiverId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("extension");
            HashMap map = new HashMap();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (Intrinsics.areEqual(next, DXDataParserVideoControlConfig.ORDER)) {
                    objectRef.element = JSON.parseObject(jSONObject2.getString(next), OrderResponses.class);
                } else {
                    Intrinsics.checkNotNull(next);
                    String string3 = jSONObject2.getString(next);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    map.put(next, string3);
                }
            }
            if (callback != null) {
                return WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C215362(string2, string, map, objectRef, this, callback, null), 2, null);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            Logger.d$default(Logger.INSTANCE, "MessageJsBridge", "createConversation: error " + params, null, 4, null);
            if (callback == null) {
                return null;
            }
            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.MessageJsBridge$createConversation$2 */
    /* JADX INFO: compiled from: MessageJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.MessageJsBridge$createConversation$2", m86453f = "MessageJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215362 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bizType;
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ HashMap<String, String> $extensionMap;
        final /* synthetic */ Ref.ObjectRef<OrderResponses> $order;
        final /* synthetic */ String $receiverId;
        int label;
        final /* synthetic */ MessageJsBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215362(String str, String str2, HashMap<String, String> map, Ref.ObjectRef<OrderResponses> objectRef, MessageJsBridge messageJsBridge, WVCallBackContext wVCallBackContext, Continuation<? super C215362> continuation) {
            super(2, continuation);
            this.$receiverId = str;
            this.$bizType = str2;
            this.$extensionMap = map;
            this.$order = objectRef;
            this.this$0 = messageJsBridge;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215362(this.$receiverId, this.$bizType, this.$extensionMap, this.$order, this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215362) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Request request = (Request) ((Request) ((Request) ((Request) ((Request) DRouter.build("/chat/customerServiceDetails").putExtra("uid", this.$receiverId)).putExtra("bizType", this.$bizType)).putExtra("extension", this.$extensionMap)).putExtra("needDecode", false)).putExtra(DXDataParserVideoControlConfig.ORDER, this.$order.element);
            Context context = this.this$0.getContext();
            final MessageJsBridge messageJsBridge = this.this$0;
            final WVCallBackContext wVCallBackContext = this.$callback;
            request.start(context, new RouterCallback.ActivityCallback() { // from class: com.tmall.campus.bizwebview.plugin.MessageJsBridge.createConversation.2.1
                @Override // com.didi.drouter.router.RouterCallback.ActivityCallback
                public void onActivityResult(int resultCode, @Nullable Intent data) {
                    KVPreferences kVPreferences = KVPreferences.INSTANCE;
                    if (((Boolean) kVPreferences.get("findMessageTipShowed", Boolean.FALSE)).booleanValue()) {
                        return;
                    }
                    Spanned spannedFromHtml = Html.fromHtml(messageJsBridge.getContext().getString(R$string.find_message_tip), 63);
                    Context context2 = messageJsBridge.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    DialogExtensionsKt.showAlertDialog$default(context2, messageJsBridge.getContext().getString(R$string.find_message_title), spannedFromHtml, messageJsBridge.getContext().getString(R$string.real_education_known), null, null, null, 112, null);
                    kVPreferences.put("findMessageTipShowed", Boolean.TRUE);
                }

                @Override // com.didi.drouter.router.RouterCallback.ActivityCallback, com.didi.drouter.router.RouterCallback
                public void onResult(@NotNull Result result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (result.isActivityStarted()) {
                        WindVaneExtensionsKt.safeSuccess(wVCallBackContext, "HY_SUCCESS");
                    } else {
                        WindVaneExtensionsKt.safeError$default(wVCallBackContext, "HY_FAILED", null, null, 6, null);
                    }
                }
            });
            return Unit.INSTANCE;
        }
    }
}
