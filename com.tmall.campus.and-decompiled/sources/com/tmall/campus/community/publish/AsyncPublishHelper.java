package com.tmall.campus.community.publish;

import com.alibaba.fastjson.JSON;
import com.alibaba.wireless.security.SecExceptionCode;
import com.anythink.core.common.p115b.C4541e;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.apicenter.ResponseException;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.api.CommunityApiService;
import com.tmall.campus.community.post.PublishType;
import com.tmall.campus.community.post.bean.AIPostLocalRequest;
import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import com.tmall.campus.community.post.bean.CustomPostRequest;
import com.tmall.campus.community.post.bean.PostRequest;
import com.tmall.campus.community.post.bean.PublishProcess;
import com.tmall.campus.community.post.bean.PublishResult;
import com.tmall.campus.community.post.bean.PublishResultEvent;
import com.tmall.campus.community.post.bean.SystemPostRequest;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.photoselector.MediaFile;
import com.tmall.campus.utils.extensions.StringExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AsyncPublishHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b<\u0010%J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u000b\u0010\u0006J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\f\u0010\u0006J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b#\u0010\u0013J\r\u0010$\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0004¢\u0006\u0004\b&\u0010%J \u0010'\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b'\u0010(J\u001d\u0010,\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)¢\u0006\u0004\b,\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010/\u001a\u0004\b1\u00102\"\u0004\b3\u00104R#\u0010;\u001a\n 6*\u0004\u0018\u000105058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006="}, m86443d2 = {"Lcom/tmall/campus/community/publish/AsyncPublishHelper;", "", "Lcom/tmall/campus/community/post/bean/PostRequest;", "postRequest", "", "publishCustomPost", "(Lcom/tmall/campus/community/post/bean/PostRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest;", "postLocalRequest", "publishCustomRequestToServer", "(Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishSystemPost", "publishAIPost", "Lcom/tmall/campus/community/post/bean/AIPostLocalRequest;", "publishAIRequestToServer", "(Lcom/tmall/campus/community/post/bean/AIPostLocalRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/post/PublishType;", "publishType", "publishStart", "(Lcom/tmall/campus/community/post/PublishType;Lcom/tmall/campus/community/post/bean/PostRequest;)V", "Lcom/tmall/campus/community/post/bean/PublishResult;", "postResult", "afterPublishSuccess", "(Lcom/tmall/campus/community/post/PublishType;Lcom/tmall/campus/community/post/bean/PostRequest;Lcom/tmall/campus/community/post/bean/PublishResult;)V", "Lcom/tmall/campus/community/post/bean/PublishResultEvent;", "publishResultEvent", "afterPublishFailed", "(Lcom/tmall/campus/community/post/bean/PostRequest;Lcom/tmall/campus/community/post/bean/PublishResultEvent;)V", "Lcom/tmall/campus/apicenter/ResponseException;", C4541e.f11120a, "handleResponseException", "(Lcom/tmall/campus/community/post/PublishType;Lcom/tmall/campus/apicenter/ResponseException;)Lcom/tmall/campus/community/post/bean/PublishResultEvent;", "handleOtherException", "(Lcom/tmall/campus/community/post/PublishType;)Lcom/tmall/campus/community/post/bean/PublishResultEvent;", "type", "publishPost", "retryPublish", "()V", "clearReviewPost", "handleFilesAndPublish", "(Lcom/tmall/campus/community/post/bean/PostRequest;Lcom/tmall/campus/community/post/PublishType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "content", "imgPath", "publishStudentAuthInfo", "(Ljava/lang/String;Ljava/lang/String;)V", "recentRequest", "Lcom/tmall/campus/community/post/bean/PostRequest;", "recentReviewRequest", "getRecentReviewRequest", "()Lcom/tmall/campus/community/post/bean/PostRequest;", "setRecentReviewRequest", "(Lcom/tmall/campus/community/post/bean/PostRequest;)V", "Lcom/tmall/campus/community/api/CommunityApiService;", "kotlin.jvm.PlatformType", "communityApiService$delegate", "Lkotlin/Lazy;", "getCommunityApiService", "()Lcom/tmall/campus/community/api/CommunityApiService;", "communityApiService", "<init>", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAsyncPublishHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncPublishHelper.kt\ncom/tmall/campus/community/publish/AsyncPublishHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,318:1\n1#2:319\n*E\n"})
public final class AsyncPublishHelper {

    @NotNull
    public static final AsyncPublishHelper INSTANCE = new AsyncPublishHelper();

    /* JADX INFO: renamed from: communityApiService$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy communityApiService = LazyKt__LazyJVMKt.lazy(new Function0<CommunityApiService>() { // from class: com.tmall.campus.community.publish.AsyncPublishHelper$communityApiService$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CommunityApiService invoke() {
            return (CommunityApiService) APICenter.get().create(CommunityApiService.class);
        }
    });

    @Nullable
    public static volatile PostRequest recentRequest;

    @Nullable
    public static volatile PostRequest recentReviewRequest;

    /* JADX INFO: renamed from: com.tmall.campus.community.publish.AsyncPublishHelper$handleFilesAndPublish$1 */
    /* JADX INFO: compiled from: AsyncPublishHelper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.publish.AsyncPublishHelper", m86453f = "AsyncPublishHelper.kt", m86454i = {0, 0, 1, 1, 2, 3, 4}, m86455l = {97, 99, 102, SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE}, m86456m = "handleFilesAndPublish", m86457n = {"postLocalRequest", "$this$handleFilesAndPublish_u24lambda_u242", "postLocalRequest", "mediaFileUploaded", "postLocalRequest", "postLocalRequest", "postLocalRequest"}, m86458s = {"L$0", "L$1", "L$0", "Z$0", "L$0", "L$0", "L$0"})
    public static final class C218801 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C218801(Continuation<? super C218801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AsyncPublishHelper.this.handleFilesAndPublish(null, null, this);
        }
    }

    @Nullable
    public final PostRequest getRecentReviewRequest() {
        return recentReviewRequest;
    }

    public final CommunityApiService getCommunityApiService() {
        return (CommunityApiService) communityApiService.getValue();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.publish.AsyncPublishHelper$publishPost$1 */
    /* JADX INFO: compiled from: AsyncPublishHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.publish.AsyncPublishHelper$publishPost$1", m86453f = "AsyncPublishHelper.kt", m86454i = {}, m86455l = {53, 54, 55}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PostRequest $postRequest;
        final /* synthetic */ PublishType $type;
        int label;

        /* JADX INFO: renamed from: com.tmall.campus.community.publish.AsyncPublishHelper$publishPost$1$WhenMappings */
        /* JADX INFO: compiled from: AsyncPublishHelper.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PublishType.values().length];
                try {
                    iArr[PublishType.CUSTOM_POST.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PublishType.SECOND_HAND_TRADE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PublishType.SYSTEM_POST.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PublishType.AI_POST.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218811(PostRequest postRequest, PublishType publishType, Continuation<? super C218811> continuation) {
            super(2, continuation);
            this.$postRequest = postRequest;
            this.$type = publishType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C218811(this.$postRequest, this.$type, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AsyncPublishHelper asyncPublishHelper = AsyncPublishHelper.INSTANCE;
                AsyncPublishHelper.recentRequest = this.$postRequest;
                int i2 = WhenMappings.$EnumSwitchMapping$0[this.$type.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    AsyncPublishHelper asyncPublishHelper2 = AsyncPublishHelper.INSTANCE;
                    PostRequest postRequest = this.$postRequest;
                    this.label = 1;
                    if (asyncPublishHelper2.publishCustomPost(postRequest, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i2 == 3) {
                    AsyncPublishHelper asyncPublishHelper3 = AsyncPublishHelper.INSTANCE;
                    PostRequest postRequest2 = this.$postRequest;
                    this.label = 2;
                    if (asyncPublishHelper3.publishSystemPost(postRequest2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i2 == 4) {
                    AsyncPublishHelper asyncPublishHelper4 = AsyncPublishHelper.INSTANCE;
                    PostRequest postRequest3 = this.$postRequest;
                    this.label = 3;
                    if (asyncPublishHelper4.publishAIPost(postRequest3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void publishPost(@NotNull PublishType type, @NotNull PostRequest postRequest) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(postRequest, "postRequest");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new C218811(postRequest, type, null), 2, null);
    }

    public final void retryPublish() {
        PublishType publishType;
        PostRequest postRequest;
        if (recentRequest == null) {
            return;
        }
        PostRequest postRequest2 = recentRequest;
        if (postRequest2 instanceof CustomPostLocalRequest) {
            publishType = PublishType.CUSTOM_POST;
        } else if (postRequest2 instanceof SystemPostRequest) {
            publishType = PublishType.SYSTEM_POST;
        } else {
            publishType = postRequest2 instanceof AIPostLocalRequest ? PublishType.AI_POST : null;
        }
        if (publishType == null || (postRequest = recentRequest) == null) {
            return;
        }
        INSTANCE.publishPost(publishType, postRequest);
    }

    public final void clearReviewPost() {
        recentReviewRequest = null;
    }

    public final Object publishCustomPost(PostRequest postRequest, Continuation<? super Unit> continuation) {
        CustomPostLocalRequest customPostLocalRequest;
        String paidFileZipPath;
        if (!(postRequest instanceof CustomPostLocalRequest)) {
            return Unit.INSTANCE;
        }
        PublishLogger publishLogger = PublishLogger.INSTANCE;
        String jSONString = JSON.toJSONString(postRequest);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        publishLogger.reportStart(AtomString.ATOM_async, "custom_post", jSONString);
        PublishType publishType = PublishType.CUSTOM_POST;
        publishStart(publishType, postRequest);
        List<MediaFile> mediaFiles = postRequest.getMediaFiles();
        if ((mediaFiles != null && !mediaFiles.isEmpty()) || (((paidFileZipPath = (customPostLocalRequest = (CustomPostLocalRequest) postRequest).getPaidFileZipPath()) != null && !StringsKt__StringsJVMKt.isBlank(paidFileZipPath)) || postRequest.getAudioFile() != null)) {
            Object objHandleFilesAndPublish = handleFilesAndPublish(postRequest, publishType, continuation);
            return objHandleFilesAndPublish == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleFilesAndPublish : Unit.INSTANCE;
        }
        Object objPublishCustomRequestToServer = publishCustomRequestToServer(customPostLocalRequest, continuation);
        return objPublishCustomRequestToServer == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPublishCustomRequestToServer : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d9 A[Catch: Exception -> 0x005f, TryCatch #0 {Exception -> 0x005f, blocks: (B:27:0x005b, B:55:0x00bd, B:58:0x00c7, B:62:0x00d9, B:63:0x00e6, B:31:0x006a, B:51:0x00a3), top: B:81:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012d A[Catch: Exception -> 0x0152, TryCatch #2 {Exception -> 0x0152, blocks: (B:16:0x0036, B:21:0x0047, B:70:0x0125, B:72:0x012d, B:75:0x013d, B:67:0x0118), top: B:81:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013d A[Catch: Exception -> 0x0152, TRY_LEAVE, TryCatch #2 {Exception -> 0x0152, blocks: (B:16:0x0036, B:21:0x0047, B:70:0x0125, B:72:0x012d, B:75:0x013d, B:67:0x0118), top: B:81:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.tmall.campus.community.post.bean.PostRequest, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.tmall.campus.community.post.bean.PostRequest] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v16, types: [com.tmall.campus.community.post.bean.PostRequest, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v11, types: [com.tmall.campus.community.post.bean.PostRequest, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2, types: [com.tmall.campus.community.publish.AsyncPublishHelper] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v17, types: [com.tmall.campus.community.publish.AsyncPublishHelper] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v26, types: [com.tmall.campus.community.publish.AsyncPublishHelper] */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleFilesAndPublish(@NotNull PostRequest postRequest, @NotNull PublishType publishType, @NotNull Continuation<? super Unit> continuation) {
        C218801 c218801;
        ?? r12;
        CustomPostLocalRequest customPostLocalRequest;
        Object objUploadPaidContentFile;
        boolean z;
        ?? r122;
        boolean zBooleanValue;
        ?? r11;
        if (continuation instanceof C218801) {
            c218801 = (C218801) continuation;
            int i = c218801.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c218801.label = i - Integer.MIN_VALUE;
            } else {
                c218801 = new C218801(continuation);
            }
        }
        Object objUploadMediaFile = c218801.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c218801.label;
        try {
            try {
                try {
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(objUploadMediaFile);
                        PublishType publishType2 = PublishType.CUSTOM_POST;
                        if (publishType == publishType2 && !(postRequest instanceof CustomPostLocalRequest)) {
                            return Unit.INSTANCE;
                        }
                        if (publishType == PublishType.AI_POST && !(postRequest instanceof AIPostLocalRequest)) {
                            return Unit.INSTANCE;
                        }
                        if (publishType == publishType2) {
                            Intrinsics.checkNotNull(postRequest, "null cannot be cast to non-null type com.tmall.campus.community.post.bean.CustomPostLocalRequest");
                            CustomPostLocalRequest customPostLocalRequest2 = (CustomPostLocalRequest) postRequest;
                            PublishHelper publishHelper = PublishHelper.INSTANCE;
                            c218801.L$0 = postRequest;
                            c218801.L$1 = customPostLocalRequest2;
                            c218801.label = 1;
                            objUploadMediaFile = publishHelper.uploadMediaFile(customPostLocalRequest2, c218801);
                            if (objUploadMediaFile == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r12 = postRequest;
                            customPostLocalRequest = customPostLocalRequest2;
                            boolean zBooleanValue2 = ((Boolean) objUploadMediaFile).booleanValue();
                            PublishHelper publishHelper2 = PublishHelper.INSTANCE;
                            c218801.L$0 = r12;
                            c218801.L$1 = null;
                            c218801.Z$0 = zBooleanValue2;
                            c218801.label = 2;
                            objUploadPaidContentFile = publishHelper2.uploadPaidContentFile(customPostLocalRequest, c218801);
                            if (objUploadPaidContentFile != coroutine_suspended) {
                            }
                        } else {
                            Intrinsics.checkNotNull(postRequest, "null cannot be cast to non-null type com.tmall.campus.community.post.bean.AIPostLocalRequest");
                            AIPostLocalRequest aIPostLocalRequest = (AIPostLocalRequest) postRequest;
                            PublishHelper publishHelper3 = PublishHelper.INSTANCE;
                            c218801.L$0 = postRequest;
                            c218801.label = 4;
                            objUploadMediaFile = publishHelper3.uploadMediaFile(aIPostLocalRequest, c218801);
                            r11 = postRequest;
                            if (objUploadMediaFile == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (!((Boolean) objUploadMediaFile).booleanValue()) {
                            }
                        }
                    } else if (i2 == 1) {
                        customPostLocalRequest = (CustomPostLocalRequest) c218801.L$1;
                        PostRequest postRequest2 = (PostRequest) c218801.L$0;
                        ResultKt.throwOnFailure(objUploadMediaFile);
                        r12 = postRequest2;
                        boolean zBooleanValue22 = ((Boolean) objUploadMediaFile).booleanValue();
                        PublishHelper publishHelper22 = PublishHelper.INSTANCE;
                        c218801.L$0 = r12;
                        c218801.L$1 = null;
                        c218801.Z$0 = zBooleanValue22;
                        c218801.label = 2;
                        objUploadPaidContentFile = publishHelper22.uploadPaidContentFile(customPostLocalRequest, c218801);
                        if (objUploadPaidContentFile != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objUploadMediaFile = objUploadPaidContentFile;
                        z = zBooleanValue22;
                        r122 = r12;
                        zBooleanValue = ((Boolean) objUploadMediaFile).booleanValue();
                        if (!z) {
                            if (!zBooleanValue) {
                            }
                            INSTANCE.afterPublishFailed(r122, new PublishResultEvent(PublishType.CUSTOM_POST, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error)));
                        }
                    } else if (i2 == 2) {
                        z = c218801.Z$0;
                        PostRequest postRequest3 = (PostRequest) c218801.L$0;
                        ResultKt.throwOnFailure(objUploadMediaFile);
                        r122 = postRequest3;
                        zBooleanValue = ((Boolean) objUploadMediaFile).booleanValue();
                        if (!z && zBooleanValue) {
                            c218801.L$0 = r122;
                            c218801.label = 3;
                            if (INSTANCE.publishCustomRequestToServer((CustomPostLocalRequest) r122, c218801) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (!zBooleanValue) {
                                ((CustomPostLocalRequest) r122).setPaidFileZipPath(((CustomPostLocalRequest) r122).getPaidFileZipPath());
                            }
                            INSTANCE.afterPublishFailed(r122, new PublishResultEvent(PublishType.CUSTOM_POST, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error)));
                        }
                    } else if (i2 == 3) {
                        ResultKt.throwOnFailure(objUploadMediaFile);
                    } else if (i2 == 4) {
                        PostRequest postRequest4 = (PostRequest) c218801.L$0;
                        ResultKt.throwOnFailure(objUploadMediaFile);
                        r11 = postRequest4;
                        if (!((Boolean) objUploadMediaFile).booleanValue()) {
                            c218801.L$0 = r11;
                            c218801.label = 5;
                            if (INSTANCE.publishAIRequestToServer((AIPostLocalRequest) r11, c218801) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            INSTANCE.afterPublishFailed(r11, new PublishResultEvent(PublishType.AI_POST, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error)));
                        }
                    } else {
                        if (i2 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objUploadMediaFile);
                    }
                } catch (Exception unused) {
                    postRequest = publishType;
                    INSTANCE.afterPublishFailed(postRequest, new PublishResultEvent(PublishType.CUSTOM_POST, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error)));
                    return Unit.INSTANCE;
                }
            } catch (Exception unused2) {
                INSTANCE.afterPublishFailed(postRequest, new PublishResultEvent(PublishType.CUSTOM_POST, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error)));
                return Unit.INSTANCE;
            }
        } catch (Exception unused3) {
            INSTANCE.afterPublishFailed(postRequest, new PublishResultEvent(PublishType.AI_POST, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error)));
        }
        return Unit.INSTANCE;
    }

    public final Object publishCustomRequestToServer(CustomPostLocalRequest customPostLocalRequest, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AsyncPublishHelper$publishCustomRequestToServer$2$1(customPostLocalRequest.getCustomPostRequest(), customPostLocalRequest, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object publishSystemPost(PostRequest postRequest, Continuation<? super Unit> continuation) {
        if (!(postRequest instanceof SystemPostRequest)) {
            return Unit.INSTANCE;
        }
        publishStart(PublishType.SYSTEM_POST, postRequest);
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C218822(postRequest, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.publish.AsyncPublishHelper$publishSystemPost$2 */
    /* JADX INFO: compiled from: AsyncPublishHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.publish.AsyncPublishHelper$publishSystemPost$2", m86453f = "AsyncPublishHelper.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218822 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PostRequest $postRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218822(PostRequest postRequest, Continuation<? super C218822> continuation) {
            super(2, continuation);
            this.$postRequest = postRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C218822(this.$postRequest, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218822) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String success;
            APIResponse<PublishResult> aPIResponseExecute;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                PostRequest postRequest = this.$postRequest;
                SystemPostRequest systemPostRequest = (SystemPostRequest) postRequest;
                AsyncPublishHelper asyncPublishHelper = AsyncPublishHelper.INSTANCE;
                APICall<PublishResult> aPICallPublishSystemPost = asyncPublishHelper.getCommunityApiService().publishSystemPost(systemPostRequest.getBizType(), systemPostRequest.getTemplateId(), systemPostRequest.getCampusAreaId(), systemPostRequest.getSameSchoolVisible(), systemPostRequest.getIdempotentId(), systemPostRequest.getExtra());
                PublishResult publishResultBody = (aPICallPublishSystemPost == null || (aPIResponseExecute = aPICallPublishSystemPost.execute()) == null) ? null : aPIResponseExecute.body();
                if (publishResultBody == null || (success = publishResultBody.getSuccess()) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(success), Boxing.boxBoolean(true))) {
                    asyncPublishHelper.afterPublishFailed(postRequest, asyncPublishHelper.handleOtherException(PublishType.SYSTEM_POST));
                } else {
                    asyncPublishHelper.afterPublishSuccess(PublishType.SYSTEM_POST, postRequest, publishResultBody);
                }
            } catch (ResponseException e) {
                AsyncPublishHelper asyncPublishHelper2 = AsyncPublishHelper.INSTANCE;
                asyncPublishHelper2.afterPublishFailed(this.$postRequest, asyncPublishHelper2.handleResponseException(PublishType.SYSTEM_POST, e));
            } catch (Exception unused) {
                AsyncPublishHelper asyncPublishHelper3 = AsyncPublishHelper.INSTANCE;
                asyncPublishHelper3.afterPublishFailed(this.$postRequest, asyncPublishHelper3.handleOtherException(PublishType.SYSTEM_POST));
            }
            return Unit.INSTANCE;
        }
    }

    public final Object publishAIPost(PostRequest postRequest, Continuation<? super Unit> continuation) {
        if (!(postRequest instanceof AIPostLocalRequest)) {
            return Unit.INSTANCE;
        }
        PublishLogger publishLogger = PublishLogger.INSTANCE;
        String jSONString = JSON.toJSONString(postRequest);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        publishLogger.reportStart(AtomString.ATOM_async, "ai_post", jSONString);
        PublishType publishType = PublishType.AI_POST;
        publishStart(publishType, postRequest);
        List<MediaFile> mediaFiles = postRequest.getMediaFiles();
        if (mediaFiles != null && !mediaFiles.isEmpty()) {
            Object objHandleFilesAndPublish = handleFilesAndPublish(postRequest, publishType, continuation);
            return objHandleFilesAndPublish == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleFilesAndPublish : Unit.INSTANCE;
        }
        Object objPublishAIRequestToServer = publishAIRequestToServer((AIPostLocalRequest) postRequest, continuation);
        return objPublishAIRequestToServer == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPublishAIRequestToServer : Unit.INSTANCE;
    }

    public final Object publishAIRequestToServer(AIPostLocalRequest aIPostLocalRequest, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AsyncPublishHelper$publishAIRequestToServer$2$1(aIPostLocalRequest.getAiPostRequest(), aIPostLocalRequest, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void publishStart(PublishType publishType, PostRequest postRequest) {
        PostRequest postRequest2 = recentRequest;
        if (Intrinsics.areEqual(postRequest2 != null ? postRequest2.getIdempotentId() : null, postRequest.getIdempotentId())) {
            LiveEventBus.send$default(LiveEventBus.INSTANCE, new PublishResultEvent(publishType, PublishProcess.PUBLISH_START, null, null, 12, null), false, false, 4, null);
        }
    }

    public final void afterPublishSuccess(PublishType publishType, PostRequest postRequest, PublishResult postResult) {
        recentReviewRequest = postRequest;
        PostRequest postRequest2 = recentReviewRequest;
        if (postRequest2 != null) {
            postRequest2.setId(postResult.getPostId());
        }
        PostUtils postUtils = PostUtils.INSTANCE;
        int publishedPostCount = postUtils.getPublishedPostCount();
        if (!postUtils.hasAlreadyShowInfoDialog()) {
            KVPreferences.INSTANCE.put("published_post_count", Integer.valueOf(publishedPostCount + 1));
        }
        String idempotentId = postRequest.getIdempotentId();
        PostRequest postRequest3 = recentRequest;
        if (Intrinsics.areEqual(idempotentId, postRequest3 != null ? postRequest3.getIdempotentId() : null)) {
            recentRequest = null;
            LiveEventBus.send$default(LiveEventBus.INSTANCE, new PublishResultEvent(publishType, PublishProcess.PUBLISH_SUCCESS, postResult.getPost(), null, 8, null), false, false, 4, null);
        }
    }

    public final void afterPublishFailed(PostRequest postRequest, PublishResultEvent publishResultEvent) {
        String idempotentId = postRequest.getIdempotentId();
        PostRequest postRequest2 = recentRequest;
        if (Intrinsics.areEqual(idempotentId, postRequest2 != null ? postRequest2.getIdempotentId() : null)) {
            LiveEventBus.send$default(LiveEventBus.INSTANCE, publishResultEvent, false, false, 4, null);
        }
    }

    public final PublishResultEvent handleResponseException(PublishType publishType, ResponseException e) {
        String strCode = e.code();
        if (Intrinsics.areEqual(strCode, Resource.getString(com.tmall.campus.apicenter.R$string.error_no_network)) || Intrinsics.areEqual(strCode, Resource.getString(com.tmall.campus.apicenter.R$string.error_network_timeout)) || Intrinsics.areEqual(strCode, Resource.getString(com.tmall.campus.apicenter.R$string.error_network_async_timeout))) {
            return new PublishResultEvent(publishType, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_network_error));
        }
        String strCode2 = e.code();
        Intrinsics.checkNotNullExpressionValue(strCode2, "code(...)");
        if (StringsKt__StringsJVMKt.startsWith$default(strCode2, Resource.getString(com.tmall.campus.apicenter.R$string.error_server_failed_prefix), false, 2, null)) {
            Intrinsics.checkNotNullExpressionValue(e.message(), "message(...)");
            if (!StringsKt__StringsJVMKt.isBlank(r0)) {
                return new PublishResultEvent(publishType, PublishProcess.PUBLISH_FAILED, null, e.message());
            }
        }
        return new PublishResultEvent(publishType, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error));
    }

    public final PublishResultEvent handleOtherException(PublishType publishType) {
        return new PublishResultEvent(publishType, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error));
    }

    public final void publishStudentAuthInfo(@NotNull String content, @NotNull String imgPath) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        String strRemoveLineBreakAndSpace = StringExtensionsKt.removeLineBreakAndSpace(content);
        String campusId = SchoolUtils.INSTANCE.getCampusId();
        CustomPostRequest customPostRequest = new CustomPostRequest(1, 9L, null, null, null, strRemoveLineBreakAndSpace, null, campusId != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(campusId) : null, null, Boolean.FALSE, null, null, null, null, null, null, null, 65536, null);
        MediaFile mediaFile = new MediaFile(imgPath, "image", 0, 4, null);
        CustomPostLocalRequest customPostLocalRequest = new CustomPostLocalRequest(customPostRequest, null, null);
        customPostLocalRequest.setMediaFiles(CollectionsKt__CollectionsJVMKt.listOf(mediaFile));
        publishPost(PublishType.CUSTOM_POST, customPostLocalRequest);
    }
}
