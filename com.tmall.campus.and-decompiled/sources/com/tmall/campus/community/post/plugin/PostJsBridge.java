package com.tmall.campus.community.post.plugin;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.community.post.IPublisher;
import com.tmall.campus.community.post.config.ConfigInfo;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002R\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/community/post/plugin/PostJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "publisher", "Lcom/tmall/campus/community/post/IPublisher;", "getPublisher", "()Lcom/tmall/campus/community/post/IPublisher;", "publisher$delegate", "Lkotlin/Lazy;", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "publishPost", "Lkotlinx/coroutines/Job;", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PostJsBridge extends WVApiPlugin {

    /* JADX INFO: renamed from: publisher$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy publisher = LazyKt__LazyJVMKt.lazy(new Function0<IPublisher>() { // from class: com.tmall.campus.community.post.plugin.PostJsBridge$publisher$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final IPublisher invoke() {
            return (IPublisher) DRouter.build(IPublisher.class).getService(new Object[0]);
        }
    });

    public final IPublisher getPublisher() {
        return (IPublisher) this.publisher.getValue();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (Intrinsics.areEqual(action, "publishPost")) {
            publishPost(params, callback);
            return true;
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.plugin.PostJsBridge$publishPost$1 */
    /* JADX INFO: compiled from: PostJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.plugin.PostJsBridge$publishPost$1", m86453f = "PostJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostJsBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostJsBridge.kt\ncom/tmall/campus/community/post/plugin/PostJsBridge$publishPost$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
    public static final class C217611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;
        final /* synthetic */ PostJsBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217611(String str, WVCallBackContext wVCallBackContext, PostJsBridge postJsBridge, Continuation<? super C217611> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
            this.this$0 = postJsBridge;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C217611(this.$params, this.$callback, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ConfigInfo configInfo;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                configInfo = (ConfigInfo) JSON.parseObject(this.$params, ConfigInfo.class);
            } catch (Exception unused) {
                configInfo = null;
            }
            Logger.d$default(Logger.INSTANCE, "PostJsBridge", "publishPost: " + configInfo, null, 4, null);
            Context context = this.$callback.getWebview().getContext();
            if (context == null) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "invalid params", null, null, 6, null);
                return Unit.INSTANCE;
            }
            PublishConfig publishConfigBuild = configInfo != null ? new PublishConfig.Builder().setConfigInfo(configInfo).build() : null;
            IPublisher publisher = this.this$0.getPublisher();
            if (publisher != null) {
                publisher.openPublisher(context, publishConfigBuild, this.$callback);
            }
            return Unit.INSTANCE;
        }
    }

    public final Job publishPost(String params, WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C217611(params, callback, this, null), 2, null);
        }
        return null;
    }
}
