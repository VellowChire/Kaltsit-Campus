package com.tmall.campus.community.publish;

import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.anythink.core.common.p115b.C4541e;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.apicenter.ResponseException;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.api.CommunityApiService;
import com.tmall.campus.community.post.PublishType;
import com.tmall.campus.community.post.bean.AIPostLocalRequest;
import com.tmall.campus.community.post.bean.AIPostRequest;
import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import com.tmall.campus.community.post.bean.CustomPostRequest;
import com.tmall.campus.community.post.bean.PostRequest;
import com.tmall.campus.community.post.bean.PublishProcess;
import com.tmall.campus.community.post.bean.PublishResult;
import com.tmall.campus.community.post.bean.PublishResultEvent;
import com.tmall.campus.community.post.bean.SystemPostRequest;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.photoselector.MediaFile;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SyncPublishHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b9\u0010:J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\nJ\"\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u000f\u0010\u0006J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0010\u0010\u0006J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0018\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u00042\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\"\u0010)\u001a\u0004\u0018\u00010\u00042\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R$\u0010-\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010,\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R#\u00108\u001a\n 3*\u0004\u0018\u000102028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u0006;"}, m86443d2 = {"Lcom/tmall/campus/community/publish/SyncPublishHelper;", "", "Lcom/tmall/campus/community/post/bean/PostRequest;", "postRequest", "Lcom/tmall/campus/community/post/bean/PublishResult;", "publishCustomPost", "(Lcom/tmall/campus/community/post/bean/PostRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest;", "postLocalRequest", "publishCustomRequestToServer", "(Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/community/post/PublishType;", "publishType", "handleFilesAndPublish", "(Lcom/tmall/campus/community/post/bean/PostRequest;Lcom/tmall/campus/community/post/PublishType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishSystemPost", "publishAIPost", "Lcom/tmall/campus/community/post/bean/AIPostLocalRequest;", "publishAIRequestToServer", "(Lcom/tmall/campus/community/post/bean/AIPostLocalRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "publishStart", "(Lcom/tmall/campus/community/post/PublishType;Lcom/tmall/campus/community/post/bean/PostRequest;)V", "postResult", "afterPublishSuccess", "(Lcom/tmall/campus/community/post/PublishType;Lcom/tmall/campus/community/post/bean/PostRequest;Lcom/tmall/campus/community/post/bean/PublishResult;)V", "Lcom/tmall/campus/community/post/bean/PublishResultEvent;", "publishResultEvent", "afterPublishFailed", "(Lcom/tmall/campus/community/post/bean/PostRequest;Lcom/tmall/campus/community/post/bean/PublishResultEvent;)V", "Lcom/tmall/campus/apicenter/ResponseException;", C4541e.f11120a, "handleResponseException", "(Lcom/tmall/campus/community/post/PublishType;Lcom/tmall/campus/apicenter/ResponseException;)Lcom/tmall/campus/community/post/bean/PublishResultEvent;", "handleOtherException", "(Lcom/tmall/campus/community/post/PublishType;)Lcom/tmall/campus/community/post/bean/PublishResultEvent;", "", "message", "makeFailedResult", "(Ljava/lang/String;)Lcom/tmall/campus/community/post/bean/PublishResult;", "type", "publishPost", "(Lcom/tmall/campus/community/post/PublishType;Lcom/tmall/campus/community/post/bean/PostRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recentRequest", "Lcom/tmall/campus/community/post/bean/PostRequest;", "recentReviewRequest", "getRecentReviewRequest", "()Lcom/tmall/campus/community/post/bean/PostRequest;", "setRecentReviewRequest", "(Lcom/tmall/campus/community/post/bean/PostRequest;)V", "Lcom/tmall/campus/community/api/CommunityApiService;", "kotlin.jvm.PlatformType", "communityApiService$delegate", "Lkotlin/Lazy;", "getCommunityApiService", "()Lcom/tmall/campus/community/api/CommunityApiService;", "communityApiService", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSyncPublishHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncPublishHelper.kt\ncom/tmall/campus/community/publish/SyncPublishHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,316:1\n1#2:317\n*E\n"})
public final class SyncPublishHelper {

    @NotNull
    public static final SyncPublishHelper INSTANCE = new SyncPublishHelper();

    /* JADX INFO: renamed from: communityApiService$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy communityApiService = LazyKt__LazyJVMKt.lazy(new Function0<CommunityApiService>() { // from class: com.tmall.campus.community.publish.SyncPublishHelper$communityApiService$2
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

    /* JADX INFO: renamed from: com.tmall.campus.community.publish.SyncPublishHelper$publishAIPost$1 */
    /* JADX INFO: compiled from: SyncPublishHelper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.publish.SyncPublishHelper", m86453f = "SyncPublishHelper.kt", m86454i = {}, m86455l = {223, 225}, m86456m = "publishAIPost", m86457n = {}, m86458s = {})
    public static final class C218881 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C218881(Continuation<? super C218881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SyncPublishHelper.this.publishAIPost(null, this);
        }
    }

    public final CommunityApiService getCommunityApiService() {
        return (CommunityApiService) communityApiService.getValue();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.publish.SyncPublishHelper$publishPost$2 */
    /* JADX INFO: compiled from: SyncPublishHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/community/post/bean/PublishResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.publish.SyncPublishHelper$publishPost$2", m86453f = "SyncPublishHelper.kt", m86454i = {}, m86455l = {47, 48, 49}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218912 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PublishResult>, Object> {
        final /* synthetic */ PostRequest $postRequest;
        final /* synthetic */ PublishType $type;
        int label;

        /* JADX INFO: renamed from: com.tmall.campus.community.publish.SyncPublishHelper$publishPost$2$WhenMappings */
        /* JADX INFO: compiled from: SyncPublishHelper.kt */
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
                    iArr[PublishType.SYSTEM_POST.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PublishType.AI_POST.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PublishType.SECOND_HAND_TRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218912(PostRequest postRequest, PublishType publishType, Continuation<? super C218912> continuation) {
            super(2, continuation);
            this.$postRequest = postRequest;
            this.$type = publishType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C218912(this.$postRequest, this.$type, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super PublishResult> continuation) {
            return ((C218912) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return (PublishResult) obj;
                }
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return (PublishResult) obj;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return (PublishResult) obj;
            }
            ResultKt.throwOnFailure(obj);
            SyncPublishHelper syncPublishHelper = SyncPublishHelper.INSTANCE;
            SyncPublishHelper.recentRequest = this.$postRequest;
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.$type.ordinal()];
            if (i2 == 1) {
                SyncPublishHelper syncPublishHelper2 = SyncPublishHelper.INSTANCE;
                PostRequest postRequest = this.$postRequest;
                this.label = 1;
                obj = syncPublishHelper2.publishCustomPost(postRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (PublishResult) obj;
            }
            if (i2 == 2) {
                SyncPublishHelper syncPublishHelper3 = SyncPublishHelper.INSTANCE;
                PostRequest postRequest2 = this.$postRequest;
                this.label = 2;
                obj = syncPublishHelper3.publishSystemPost(postRequest2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (PublishResult) obj;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            SyncPublishHelper syncPublishHelper4 = SyncPublishHelper.INSTANCE;
            PostRequest postRequest3 = this.$postRequest;
            this.label = 3;
            obj = syncPublishHelper4.publishAIPost(postRequest3, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (PublishResult) obj;
        }
    }

    @Nullable
    public final Object publishPost(@NotNull PublishType publishType, @NotNull PostRequest postRequest, @NotNull Continuation<? super PublishResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C218912(postRequest, publishType, null), continuation);
    }

    public final Object publishCustomPost(PostRequest postRequest, Continuation<? super PublishResult> continuation) {
        if (!(postRequest instanceof CustomPostLocalRequest)) {
            return null;
        }
        PublishLogger publishLogger = PublishLogger.INSTANCE;
        String jSONString = JSON.toJSONString(postRequest);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        publishLogger.reportStart("sync", "custom_post", jSONString);
        PublishType publishType = PublishType.CUSTOM_POST;
        publishStart(publishType, postRequest);
        List<MediaFile> mediaFiles = postRequest.getMediaFiles();
        if (mediaFiles != null && !mediaFiles.isEmpty()) {
            return handleFilesAndPublish(postRequest, publishType, continuation);
        }
        Object objPublishCustomRequestToServer = publishCustomRequestToServer((CustomPostLocalRequest) postRequest, continuation);
        return objPublishCustomRequestToServer == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPublishCustomRequestToServer : (PublishResult) objPublishCustomRequestToServer;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.publish.SyncPublishHelper$publishCustomRequestToServer$2 */
    /* JADX INFO: compiled from: SyncPublishHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/community/post/bean/PublishResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.publish.SyncPublishHelper$publishCustomRequestToServer$2", m86453f = "SyncPublishHelper.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218902 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PublishResult>, Object> {
        final /* synthetic */ CustomPostLocalRequest $postLocalRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218902(CustomPostLocalRequest customPostLocalRequest, Continuation<? super C218902> continuation) {
            super(2, continuation);
            this.$postLocalRequest = customPostLocalRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C218902(this.$postLocalRequest, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super PublishResult> continuation) {
            return ((C218902) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            CustomPostRequest customPostRequest = this.$postLocalRequest.getCustomPostRequest();
            CustomPostLocalRequest customPostLocalRequest = this.$postLocalRequest;
            try {
                SyncPublishHelper syncPublishHelper = SyncPublishHelper.INSTANCE;
                APICall<PublishResult> aPICallPublishCustomPost = syncPublishHelper.getCommunityApiService().publishCustomPost(customPostRequest.getBizType(), customPostRequest.getCategory(), customPostRequest.getSubCategory(), customPostRequest.getThreeLevelClassification(), customPostRequest.getTitle(), customPostRequest.getContent(), customPostRequest.getOssKeys(), customPostRequest.getCampusAreaId(), customPostRequest.getTopicTags(), customPostRequest.getSameCampusVisible(), customPostRequest.getIdempotentId(), customPostRequest.getVote(), customPostRequest.getLinkTags(), customPostRequest.getAiPhotoStyleId(), customPostRequest.getExtra(), JSON.toJSONString(customPostLocalRequest.getPaidContent()), JSON.toJSONString(customPostLocalRequest.getMediaList()), JSON.toJSONString(customPostLocalRequest.getAudioFile()), customPostRequest.isVoicePost(), customPostRequest.getMentionList());
                PublishResult publishResultBody = (aPICallPublishCustomPost == null || (aPIResponseExecute = aPICallPublishCustomPost.execute()) == null) ? null : aPIResponseExecute.body();
                if (publishResultBody != null && (success = publishResultBody.getSuccess()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(success), Boxing.boxBoolean(true))) {
                    syncPublishHelper.afterPublishSuccess(PublishType.CUSTOM_POST, customPostLocalRequest, publishResultBody);
                    return publishResultBody;
                }
                PublishType publishType = PublishType.CUSTOM_POST;
                syncPublishHelper.afterPublishFailed(customPostLocalRequest, syncPublishHelper.handleOtherException(publishType));
                return new PublishResult(null, "false", null, null, syncPublishHelper.handleOtherException(publishType).getErrorTip());
            } catch (ResponseException e) {
                SyncPublishHelper syncPublishHelper2 = SyncPublishHelper.INSTANCE;
                PublishResultEvent publishResultEventHandleResponseException = syncPublishHelper2.handleResponseException(PublishType.CUSTOM_POST, e);
                syncPublishHelper2.afterPublishFailed(customPostLocalRequest, publishResultEventHandleResponseException);
                return new PublishResult(null, "false", null, null, publishResultEventHandleResponseException.getErrorTip());
            } catch (Exception unused) {
                SyncPublishHelper syncPublishHelper3 = SyncPublishHelper.INSTANCE;
                PublishResultEvent publishResultEventHandleOtherException = syncPublishHelper3.handleOtherException(PublishType.CUSTOM_POST);
                syncPublishHelper3.afterPublishFailed(customPostLocalRequest, publishResultEventHandleOtherException);
                return new PublishResult(null, "false", null, null, publishResultEventHandleOtherException.getErrorTip());
            }
        }
    }

    public final Object publishCustomRequestToServer(CustomPostLocalRequest customPostLocalRequest, Continuation<? super PublishResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C218902(customPostLocalRequest, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.publish.SyncPublishHelper$handleFilesAndPublish$2 */
    /* JADX INFO: compiled from: SyncPublishHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/community/post/bean/PublishResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.publish.SyncPublishHelper$handleFilesAndPublish$2", m86453f = "SyncPublishHelper.kt", m86454i = {0, 1, 2, 3}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, 165, 167}, m86456m = "invokeSuspend", m86457n = {"publishResult", "publishResult", "publishResult", "publishResult"}, m86458s = {"L$0", "L$0", "L$0", "L$0"})
    public static final class C218872 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PublishResult>, Object> {
        final /* synthetic */ PostRequest $postLocalRequest;
        final /* synthetic */ PublishType $publishType;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218872(PublishType publishType, PostRequest postRequest, Continuation<? super C218872> continuation) {
            super(2, continuation);
            this.$publishType = publishType;
            this.$postLocalRequest = postRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C218872(this.$publishType, this.$postLocalRequest, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super PublishResult> continuation) {
            return ((C218872) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00bb A[Catch: Exception -> 0x00f2, TryCatch #4 {Exception -> 0x00f2, blocks: (B:18:0x004a, B:45:0x00d0, B:21:0x0057, B:39:0x009d, B:41:0x00bb, B:46:0x00d4), top: B:78:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00d4 A[Catch: Exception -> 0x00f2, TRY_LEAVE, TryCatch #4 {Exception -> 0x00f2, blocks: (B:18:0x004a, B:45:0x00d0, B:21:0x0057, B:39:0x009d, B:41:0x00bb, B:46:0x00d4), top: B:78:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0133 A[Catch: Exception -> 0x003b, TRY_LEAVE, TryCatch #1 {Exception -> 0x003b, blocks: (B:14:0x0036, B:55:0x012b, B:57:0x0133, B:63:0x014c), top: B:73:0x0036 }] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x014c A[Catch: Exception -> 0x003b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x003b, blocks: (B:14:0x0036, B:55:0x012b, B:57:0x0133, B:63:0x014c), top: B:73:0x0036 }] */
        /* JADX WARN: Type inference failed for: r11v11, types: [T, com.tmall.campus.community.post.bean.PublishResult] */
        /* JADX WARN: Type inference failed for: r11v14, types: [T] */
        /* JADX WARN: Type inference failed for: r11v19, types: [T, com.tmall.campus.community.post.bean.PublishResult] */
        /* JADX WARN: Type inference failed for: r11v2, types: [T, com.tmall.campus.community.post.bean.PublishResult] */
        /* JADX WARN: Type inference failed for: r11v23, types: [T, com.tmall.campus.community.post.bean.PublishResult] */
        /* JADX WARN: Type inference failed for: r11v24, types: [T] */
        /* JADX WARN: Type inference failed for: r11v26 */
        /* JADX WARN: Type inference failed for: r11v27 */
        /* JADX WARN: Type inference failed for: r11v29 */
        /* JADX WARN: Type inference failed for: r11v30 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [com.tmall.campus.community.post.bean.PostRequest] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.internal.Ref$ObjectRef] */
        /* JADX WARN: Type inference failed for: r2v24 */
        /* JADX WARN: Type inference failed for: r2v25 */
        /* JADX WARN: Type inference failed for: r2v26 */
        /* JADX WARN: Type inference failed for: r2v27 */
        /* JADX WARN: Type inference failed for: r2v28 */
        /* JADX WARN: Type inference failed for: r2v6 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            ?? r2;
            Ref.ObjectRef objectRef;
            PostRequest postRequest;
            Ref.ObjectRef objectRef2;
            Object obj2;
            Ref.ObjectRef objectRef3;
            Object obj3;
            PostRequest postRequest2;
            boolean zBooleanValue;
            Ref.ObjectRef objectRef4;
            ?? r11;
            Ref.ObjectRef objectRef5;
            Ref.ObjectRef objectRef6;
            ?? r112;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            ?? r22 = 4;
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
                    PublishType publishType = this.$publishType;
                    PublishType publishType2 = PublishType.CUSTOM_POST;
                    if (publishType == publishType2 && !(this.$postLocalRequest instanceof CustomPostLocalRequest)) {
                        objectRef7.element = null;
                    }
                    if (publishType == PublishType.AI_POST && !(this.$postLocalRequest instanceof AIPostLocalRequest)) {
                        objectRef7.element = null;
                    }
                    if (publishType == publishType2) {
                        PostRequest postRequest3 = this.$postLocalRequest;
                        Intrinsics.checkNotNull(postRequest3, "null cannot be cast to non-null type com.tmall.campus.community.post.bean.CustomPostLocalRequest");
                        CustomPostLocalRequest customPostLocalRequest = (CustomPostLocalRequest) postRequest3;
                        PostRequest postRequest4 = this.$postLocalRequest;
                        try {
                            PublishHelper publishHelper = PublishHelper.INSTANCE;
                            this.L$0 = objectRef7;
                            this.L$1 = postRequest4;
                            this.label = 1;
                            Object objUploadMediaFile = publishHelper.uploadMediaFile(customPostLocalRequest, this);
                            if (objUploadMediaFile == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objectRef3 = objectRef7;
                            obj3 = objUploadMediaFile;
                            postRequest2 = postRequest4;
                            zBooleanValue = ((Boolean) obj3).booleanValue();
                            Log.d("SyncPublishHelper", "handleFilesAndPublish: mediaFileUpload: " + zBooleanValue);
                            if (!zBooleanValue) {
                            }
                        } catch (Exception unused) {
                            r1 = postRequest4;
                            r22 = objectRef7;
                            SyncPublishHelper syncPublishHelper = SyncPublishHelper.INSTANCE;
                            syncPublishHelper.afterPublishFailed(r1, new PublishResultEvent(PublishType.CUSTOM_POST, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error)));
                            r22.element = SyncPublishHelper.makeFailedResult$default(syncPublishHelper, null, 1, null);
                            r2 = r22;
                        }
                    } else {
                        PostRequest postRequest5 = this.$postLocalRequest;
                        Intrinsics.checkNotNull(postRequest5, "null cannot be cast to non-null type com.tmall.campus.community.post.bean.AIPostLocalRequest");
                        AIPostLocalRequest aIPostLocalRequest = (AIPostLocalRequest) postRequest5;
                        PostRequest postRequest6 = this.$postLocalRequest;
                        try {
                            PublishHelper publishHelper2 = PublishHelper.INSTANCE;
                            this.L$0 = objectRef7;
                            this.L$1 = postRequest6;
                            this.label = 3;
                            Object objUploadMediaFile2 = publishHelper2.uploadMediaFile(aIPostLocalRequest, this);
                            if (objUploadMediaFile2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objectRef2 = objectRef7;
                            obj2 = objUploadMediaFile2;
                            postRequest = postRequest6;
                            if (!((Boolean) obj2).booleanValue()) {
                            }
                        } catch (Exception unused2) {
                            objectRef = objectRef7;
                            postRequest = postRequest6;
                            SyncPublishHelper syncPublishHelper2 = SyncPublishHelper.INSTANCE;
                            syncPublishHelper2.afterPublishFailed(postRequest, new PublishResultEvent(PublishType.AI_POST, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error)));
                            objectRef.element = SyncPublishHelper.makeFailedResult$default(syncPublishHelper2, null, 1, null);
                            r2 = objectRef;
                        }
                    }
                } else if (r1 == 1) {
                    postRequest2 = (PostRequest) this.L$1;
                    Ref.ObjectRef objectRef8 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objectRef3 = objectRef8;
                    obj3 = obj;
                    zBooleanValue = ((Boolean) obj3).booleanValue();
                    Log.d("SyncPublishHelper", "handleFilesAndPublish: mediaFileUpload: " + zBooleanValue);
                    if (!zBooleanValue) {
                        this.L$0 = objectRef3;
                        this.L$1 = postRequest2;
                        this.L$2 = objectRef3;
                        this.label = 2;
                        Object objPublishCustomRequestToServer = SyncPublishHelper.INSTANCE.publishCustomRequestToServer((CustomPostLocalRequest) postRequest2, this);
                        if (objPublishCustomRequestToServer == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objectRef4 = objectRef3;
                        objectRef5 = objectRef3;
                        r11 = objPublishCustomRequestToServer;
                        objectRef4.element = r11;
                        r2 = objectRef5;
                    } else {
                        PublishResultEvent publishResultEvent = new PublishResultEvent(PublishType.CUSTOM_POST, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error));
                        SyncPublishHelper syncPublishHelper3 = SyncPublishHelper.INSTANCE;
                        syncPublishHelper3.afterPublishFailed(postRequest2, publishResultEvent);
                        objectRef3.element = SyncPublishHelper.makeFailedResult$default(syncPublishHelper3, null, 1, null);
                        r2 = objectRef3;
                    }
                } else if (r1 == 2) {
                    Ref.ObjectRef objectRef9 = (Ref.ObjectRef) this.L$2;
                    Ref.ObjectRef objectRef10 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objectRef4 = objectRef9;
                    objectRef5 = objectRef10;
                    r11 = obj;
                    objectRef4.element = r11;
                    r2 = objectRef5;
                } else if (r1 == 3) {
                    postRequest = (PostRequest) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        obj2 = obj;
                        if (!((Boolean) obj2).booleanValue()) {
                            this.L$0 = objectRef2;
                            this.L$1 = postRequest;
                            this.L$2 = objectRef2;
                            this.label = 4;
                            Object objPublishAIRequestToServer = SyncPublishHelper.INSTANCE.publishAIRequestToServer((AIPostLocalRequest) postRequest, this);
                            if (objPublishAIRequestToServer == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objectRef6 = objectRef2;
                            objectRef = objectRef6;
                            r112 = objPublishAIRequestToServer;
                            objectRef6.element = r112;
                            r2 = objectRef;
                        } else {
                            PublishResultEvent publishResultEvent2 = new PublishResultEvent(PublishType.AI_POST, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error));
                            SyncPublishHelper syncPublishHelper4 = SyncPublishHelper.INSTANCE;
                            syncPublishHelper4.afterPublishFailed(postRequest, publishResultEvent2);
                            objectRef2.element = SyncPublishHelper.makeFailedResult$default(syncPublishHelper4, null, 1, null);
                            r2 = objectRef2;
                        }
                    } catch (Exception unused3) {
                        objectRef = objectRef2;
                        SyncPublishHelper syncPublishHelper22 = SyncPublishHelper.INSTANCE;
                        syncPublishHelper22.afterPublishFailed(postRequest, new PublishResultEvent(PublishType.AI_POST, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error)));
                        objectRef.element = SyncPublishHelper.makeFailedResult$default(syncPublishHelper22, null, 1, null);
                        r2 = objectRef;
                    }
                } else {
                    if (r1 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef6 = (Ref.ObjectRef) this.L$2;
                    postRequest = (PostRequest) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objectRef = objectRef;
                        r112 = obj;
                        objectRef6.element = r112;
                        r2 = objectRef;
                    } catch (Exception unused4) {
                        SyncPublishHelper syncPublishHelper222 = SyncPublishHelper.INSTANCE;
                        syncPublishHelper222.afterPublishFailed(postRequest, new PublishResultEvent(PublishType.AI_POST, PublishProcess.PUBLISH_FAILED, null, Resource.getString(R$string.publish_unknown_error)));
                        objectRef.element = SyncPublishHelper.makeFailedResult$default(syncPublishHelper222, null, 1, null);
                        r2 = objectRef;
                    }
                }
            } catch (Exception unused5) {
            }
            return r2.element;
        }
    }

    public final Object handleFilesAndPublish(PostRequest postRequest, PublishType publishType, Continuation<? super PublishResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C218872(publishType, postRequest, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.publish.SyncPublishHelper$publishSystemPost$2 */
    /* JADX INFO: compiled from: SyncPublishHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/community/post/bean/PublishResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.publish.SyncPublishHelper$publishSystemPost$2", m86453f = "SyncPublishHelper.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218922 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PublishResult>, Object> {
        final /* synthetic */ PostRequest $postRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218922(PostRequest postRequest, Continuation<? super C218922> continuation) {
            super(2, continuation);
            this.$postRequest = postRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C218922(this.$postRequest, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super PublishResult> continuation) {
            return ((C218922) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, com.tmall.campus.community.post.bean.PublishResult] */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, com.tmall.campus.community.post.bean.PublishResult] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            T tMakeFailedResult$default;
            String success;
            APIResponse<PublishResult> aPIResponseExecute;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            PostRequest postRequest = this.$postRequest;
            if (postRequest instanceof SystemPostRequest) {
                SyncPublishHelper syncPublishHelper = SyncPublishHelper.INSTANCE;
                PublishType publishType = PublishType.SYSTEM_POST;
                syncPublishHelper.publishStart(publishType, postRequest);
                try {
                    PostRequest postRequest2 = this.$postRequest;
                    SystemPostRequest systemPostRequest = (SystemPostRequest) postRequest2;
                    APICall<PublishResult> aPICallPublishSystemPost = syncPublishHelper.getCommunityApiService().publishSystemPost(systemPostRequest.getBizType(), systemPostRequest.getTemplateId(), systemPostRequest.getCampusAreaId(), systemPostRequest.getSameSchoolVisible(), systemPostRequest.getIdempotentId(), systemPostRequest.getExtra());
                    PublishResult publishResultBody = (aPICallPublishSystemPost == null || (aPIResponseExecute = aPICallPublishSystemPost.execute()) == null) ? null : aPIResponseExecute.body();
                    if (publishResultBody == null || (success = publishResultBody.getSuccess()) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(success), Boxing.boxBoolean(true))) {
                        syncPublishHelper.afterPublishFailed(systemPostRequest, syncPublishHelper.handleOtherException(publishType));
                        tMakeFailedResult$default = SyncPublishHelper.makeFailedResult$default(syncPublishHelper, null, 1, null);
                    } else {
                        syncPublishHelper.afterPublishSuccess(publishType, postRequest2, publishResultBody);
                        tMakeFailedResult$default = publishResultBody;
                    }
                    objectRef.element = tMakeFailedResult$default;
                } catch (ResponseException e) {
                    SyncPublishHelper syncPublishHelper2 = SyncPublishHelper.INSTANCE;
                    syncPublishHelper2.afterPublishFailed(this.$postRequest, syncPublishHelper2.handleResponseException(PublishType.SYSTEM_POST, e));
                    objectRef.element = SyncPublishHelper.makeFailedResult$default(syncPublishHelper2, null, 1, null);
                } catch (Exception unused) {
                    SyncPublishHelper syncPublishHelper3 = SyncPublishHelper.INSTANCE;
                    syncPublishHelper3.afterPublishFailed(this.$postRequest, syncPublishHelper3.handleOtherException(PublishType.SYSTEM_POST));
                    objectRef.element = SyncPublishHelper.makeFailedResult$default(syncPublishHelper3, null, 1, null);
                }
            }
            return objectRef.element;
        }
    }

    public final Object publishSystemPost(PostRequest postRequest, Continuation<? super PublishResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C218922(postRequest, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object publishAIPost(PostRequest postRequest, Continuation<? super PublishResult> continuation) {
        C218881 c218881;
        if (continuation instanceof C218881) {
            c218881 = (C218881) continuation;
            int i = c218881.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c218881.label = i - Integer.MIN_VALUE;
            } else {
                c218881 = new C218881(continuation);
            }
        }
        Object objPublishAIRequestToServer = c218881.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c218881.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(objPublishAIRequestToServer);
                return (PublishResult) objPublishAIRequestToServer;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPublishAIRequestToServer);
            return (PublishResult) objPublishAIRequestToServer;
        }
        ResultKt.throwOnFailure(objPublishAIRequestToServer);
        if (!(postRequest instanceof AIPostLocalRequest)) {
            return null;
        }
        PublishLogger publishLogger = PublishLogger.INSTANCE;
        String jSONString = JSON.toJSONString(postRequest);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        publishLogger.reportStart("sync", "ai_post", jSONString);
        PublishType publishType = PublishType.AI_POST;
        publishStart(publishType, postRequest);
        List<MediaFile> mediaFiles = postRequest.getMediaFiles();
        if (mediaFiles != null && !mediaFiles.isEmpty()) {
            c218881.label = 1;
            objPublishAIRequestToServer = handleFilesAndPublish(postRequest, publishType, c218881);
            if (objPublishAIRequestToServer == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (PublishResult) objPublishAIRequestToServer;
        }
        c218881.label = 2;
        objPublishAIRequestToServer = publishAIRequestToServer((AIPostLocalRequest) postRequest, c218881);
        if (objPublishAIRequestToServer == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (PublishResult) objPublishAIRequestToServer;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.publish.SyncPublishHelper$publishAIRequestToServer$2 */
    /* JADX INFO: compiled from: SyncPublishHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/community/post/bean/PublishResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.publish.SyncPublishHelper$publishAIRequestToServer$2", m86453f = "SyncPublishHelper.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218892 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PublishResult>, Object> {
        final /* synthetic */ AIPostLocalRequest $postLocalRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218892(AIPostLocalRequest aIPostLocalRequest, Continuation<? super C218892> continuation) {
            super(2, continuation);
            this.$postLocalRequest = aIPostLocalRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C218892(this.$postLocalRequest, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super PublishResult> continuation) {
            return ((C218892) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            AIPostRequest aiPostRequest = this.$postLocalRequest.getAiPostRequest();
            AIPostLocalRequest aIPostLocalRequest = this.$postLocalRequest;
            try {
                SyncPublishHelper syncPublishHelper = SyncPublishHelper.INSTANCE;
                APICall<PublishResult> aPICallPublishAIPost = syncPublishHelper.getCommunityApiService().publishAIPost(aiPostRequest.getBizType(), aiPostRequest.getCategory(), aiPostRequest.getSubCategory(), aiPostRequest.getAiKeywords(), aiPostRequest.getAiCategory(), aiPostRequest.getTitle(), aiPostRequest.getContent(), aiPostRequest.getOssKeys(), aiPostRequest.getCampusAreaId(), aiPostRequest.getTopicTags(), aiPostRequest.getSameCampusVisible(), aiPostRequest.getIdempotentId(), aiPostRequest.getExtra(), JSON.toJSONString(aIPostLocalRequest.getMediaList()));
                PublishResult publishResultBody = (aPICallPublishAIPost == null || (aPIResponseExecute = aPICallPublishAIPost.execute()) == null) ? null : aPIResponseExecute.body();
                if (publishResultBody == null || (success = publishResultBody.getSuccess()) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(success), Boxing.boxBoolean(true))) {
                    syncPublishHelper.afterPublishFailed(aIPostLocalRequest, syncPublishHelper.handleOtherException(PublishType.AI_POST));
                    return SyncPublishHelper.makeFailedResult$default(syncPublishHelper, null, 1, null);
                }
                syncPublishHelper.afterPublishSuccess(PublishType.AI_POST, aIPostLocalRequest, publishResultBody);
                return publishResultBody;
            } catch (ResponseException e) {
                SyncPublishHelper syncPublishHelper2 = SyncPublishHelper.INSTANCE;
                syncPublishHelper2.afterPublishFailed(aIPostLocalRequest, syncPublishHelper2.handleResponseException(PublishType.AI_POST, e));
                return SyncPublishHelper.makeFailedResult$default(syncPublishHelper2, null, 1, null);
            } catch (Exception unused) {
                SyncPublishHelper syncPublishHelper3 = SyncPublishHelper.INSTANCE;
                syncPublishHelper3.afterPublishFailed(aIPostLocalRequest, syncPublishHelper3.handleOtherException(PublishType.AI_POST));
                return SyncPublishHelper.makeFailedResult$default(syncPublishHelper3, null, 1, null);
            }
        }
    }

    public final Object publishAIRequestToServer(AIPostLocalRequest aIPostLocalRequest, Continuation<? super PublishResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C218892(aIPostLocalRequest, null), continuation);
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

    public static /* synthetic */ PublishResult makeFailedResult$default(SyncPublishHelper syncPublishHelper, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return syncPublishHelper.makeFailedResult(str);
    }

    public final PublishResult makeFailedResult(String message) {
        return new PublishResult(null, "false", null, null, message);
    }
}
