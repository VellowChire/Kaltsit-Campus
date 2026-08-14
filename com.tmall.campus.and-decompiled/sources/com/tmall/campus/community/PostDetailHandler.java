package com.tmall.campus.community;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.alibaba.fastjson.JSON;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.post.PostDetailCacheHelper;
import com.tmall.campus.community.post.track.PostDetailTracker;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.bean.PostInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostDetailHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b \u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00022\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/community/PostDetailHandler;", "", "", "initialize", "()V", "", "Lcom/tmall/campus/ui/bean/PostInfo;", "posts", "sendPostDetailMessage", "(Ljava/util/List;)V", "quitSafely", "Landroid/os/Handler;", "getWorkerHandler", "()Landroid/os/Handler;", "", "postId", "getPostDetailInfo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/HandlerThread;", "workerHandler", "Landroid/os/Handler;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "", "enablePreload$delegate", "Lkotlin/Lazy;", "getEnablePreload", "()Z", "enablePreload", "<init>", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPostDetailHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailHandler.kt\ncom/tmall/campus/community/PostDetailHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n766#2:95\n857#2,2:96\n1549#2:98\n1620#2,3:99\n1855#2,2:102\n*S KotlinDebug\n*F\n+ 1 PostDetailHandler.kt\ncom/tmall/campus/community/PostDetailHandler\n*L\n60#1:95\n60#1:96,2\n62#1:98\n62#1:99,3\n63#1:102,2\n*E\n"})
public final class PostDetailHandler {

    @NotNull
    public static final PostDetailHandler INSTANCE = new PostDetailHandler();

    @NotNull
    public static final CoroutineScope coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());

    /* JADX INFO: renamed from: enablePreload$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy enablePreload = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.tmall.campus.community.PostDetailHandler$enablePreload$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(ConfigUtils.readBoolConfig("enable_post_prepareLoad", true));
        }
    });

    @Nullable
    public static HandlerThread handlerThread;

    @Nullable
    public static Handler workerHandler;

    /* JADX INFO: renamed from: com.tmall.campus.community.PostDetailHandler$getPostDetailInfo$1 */
    /* JADX INFO: compiled from: PostDetailHandler.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.PostDetailHandler", m86453f = "PostDetailHandler.kt", m86454i = {0}, m86455l = {76}, m86456m = "getPostDetailInfo", m86457n = {"postId"}, m86458s = {"J$0"})
    public static final class C215811 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public C215811(Continuation<? super C215811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostDetailHandler.this.getPostDetailInfo(0L, this);
        }
    }

    public final boolean getEnablePreload() {
        return ((Boolean) enablePreload.getValue()).booleanValue();
    }

    public final void initialize() {
        if (getEnablePreload()) {
            HandlerThread handlerThread2 = handlerThread;
            if (handlerThread2 == null || handlerThread2 == null || !handlerThread2.isAlive()) {
                HandlerThread handlerThread3 = new HandlerThread("WorkerThread", 10);
                handlerThread3.start();
                handlerThread = handlerThread3;
                workerHandler = new Handler(handlerThread3.getLooper(), new Handler.Callback() { // from class: com.tmall.campus.community.PostDetailHandler$$ExternalSyntheticLambda0
                    @Override // android.os.Handler.Callback
                    public final boolean handleMessage(Message message) {
                        return PostDetailHandler.initialize$lambda$3$lambda$2(message);
                    }
                });
            }
        }
    }

    public static final boolean initialize$lambda$3$lambda$2(Message msg) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 1) {
            Object obj = msg.obj;
            String str = obj instanceof String ? (String) obj : null;
            if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PostDetailHandler$initialize$2$1$1$1(longOrNull.longValue(), null), 3, null);
            }
        }
        return true;
    }

    public final Handler getWorkerHandler() {
        Handler handler = workerHandler;
        if (handler != null) {
            return handler;
        }
        throw new IllegalStateException("PostDetailHandler not initialized. Call initialize() first.");
    }

    public final void sendPostDetailMessage(@Nullable List<PostInfo> posts) {
        ArrayList<PostInfo> arrayList;
        String preload;
        if (getEnablePreload()) {
            if (posts != null) {
                arrayList = new ArrayList();
                for (Object obj : posts) {
                    PostInfo postInfo = (PostInfo) obj;
                    if (postInfo != null && (preload = postInfo.getPreload()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(preload), Boolean.TRUE)) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            ArrayList<String> arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            for (PostInfo postInfo2 : arrayList) {
                arrayList2.add(postInfo2 != null ? postInfo2.getId() : null);
            }
            for (String str : arrayList2) {
                PostDetailHandler postDetailHandler = INSTANCE;
                Message messageObtainMessage = postDetailHandler.getWorkerHandler().obtainMessage(1, str);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                postDetailHandler.getWorkerHandler().sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPostDetailInfo(long j, Continuation<? super Unit> continuation) {
        C215811 c215811;
        if (continuation instanceof C215811) {
            c215811 = (C215811) continuation;
            int i = c215811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c215811.label = i - Integer.MIN_VALUE;
            } else {
                c215811 = new C215811(continuation);
            }
        }
        C215811 c2158112 = c215811;
        Object postDetail$default = c2158112.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2158112.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(postDetail$default);
            PostDetailCacheHelper postDetailCacheHelper = PostDetailCacheHelper.INSTANCE;
            if (postDetailCacheHelper.isDiskCacheOpen() && !postDetailCacheHelper.hasCacheForKey(String.valueOf(j))) {
                CommunityRepository communityRepository = CommunityRepository.INSTANCE;
                c2158112.J$0 = j;
                c2158112.label = 1;
                postDetail$default = CommunityRepository.getPostDetail$default(communityRepository, j, 1, 10, false, c2158112, 8, null);
                if (postDetail$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j = c2158112.J$0;
        ResultKt.throwOnFailure(postDetail$default);
        BaseResponse baseResponse = (BaseResponse) postDetail$default;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            PostInfo postInfo = (PostInfo) baseResponse.getData();
            if (postInfo != null) {
                postInfo.setPreloadTag(true);
            }
            PostDetailCacheHelper.INSTANCE.put(String.valueOf(j), baseResponse.getData());
            PostDetailTracker postDetailTracker = PostDetailTracker.INSTANCE;
            String jSONString = JSON.toJSONString(baseResponse);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            postDetailTracker.reportSuccess(jSONString);
        } else {
            PostDetailTracker postDetailTracker2 = PostDetailTracker.INSTANCE;
            String jSONString2 = JSON.toJSONString(baseResponse);
            Intrinsics.checkNotNullExpressionValue(jSONString2, "toJSONString(...)");
            postDetailTracker2.reportError(jSONString2);
        }
        return Unit.INSTANCE;
    }

    public final void quitSafely() {
        CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        HandlerThread handlerThread2 = handlerThread;
        if (handlerThread2 == null || !handlerThread2.isAlive()) {
            return;
        }
        handlerThread2.quitSafely();
    }
}
