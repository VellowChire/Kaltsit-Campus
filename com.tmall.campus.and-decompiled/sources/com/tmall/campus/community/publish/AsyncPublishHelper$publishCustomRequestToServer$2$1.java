package com.tmall.campus.community.publish;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.apicenter.ResponseException;
import com.tmall.campus.community.post.PublishType;
import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import com.tmall.campus.community.post.bean.CustomPostRequest;
import com.tmall.campus.community.post.bean.PublishResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AsyncPublishHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.publish.AsyncPublishHelper$publishCustomRequestToServer$2$1", m86453f = "AsyncPublishHelper.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class AsyncPublishHelper$publishCustomRequestToServer$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CustomPostLocalRequest $postLocalRequest;
    final /* synthetic */ CustomPostRequest $this_run;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncPublishHelper$publishCustomRequestToServer$2$1(CustomPostRequest customPostRequest, CustomPostLocalRequest customPostLocalRequest, Continuation<? super AsyncPublishHelper$publishCustomRequestToServer$2$1> continuation) {
        super(2, continuation);
        this.$this_run = customPostRequest;
        this.$postLocalRequest = customPostLocalRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AsyncPublishHelper$publishCustomRequestToServer$2$1(this.$this_run, this.$postLocalRequest, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AsyncPublishHelper$publishCustomRequestToServer$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            AsyncPublishHelper asyncPublishHelper = AsyncPublishHelper.INSTANCE;
            APICall<PublishResult> aPICallPublishCustomPost = asyncPublishHelper.getCommunityApiService().publishCustomPost(this.$this_run.getBizType(), this.$this_run.getCategory(), this.$this_run.getSubCategory(), this.$this_run.getThreeLevelClassification(), this.$this_run.getTitle(), this.$this_run.getContent(), this.$this_run.getOssKeys(), this.$this_run.getCampusAreaId(), this.$this_run.getTopicTags(), this.$this_run.getSameCampusVisible(), this.$this_run.getIdempotentId(), this.$this_run.getVote(), this.$this_run.getLinkTags(), this.$this_run.getAiPhotoStyleId(), this.$this_run.getExtra(), JSON.toJSONString(this.$postLocalRequest.getPaidContent()), JSON.toJSONString(this.$postLocalRequest.getMediaList()), JSON.toJSONString(this.$postLocalRequest.getAudioMediaItem()), this.$this_run.isVoicePost(), this.$this_run.getMentionList());
            PublishResult publishResultBody = (aPICallPublishCustomPost == null || (aPIResponseExecute = aPICallPublishCustomPost.execute()) == null) ? null : aPIResponseExecute.body();
            if (publishResultBody == null || (success = publishResultBody.getSuccess()) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(success), Boxing.boxBoolean(true))) {
                asyncPublishHelper.afterPublishFailed(this.$postLocalRequest, asyncPublishHelper.handleOtherException(PublishType.CUSTOM_POST));
            } else {
                asyncPublishHelper.afterPublishSuccess(PublishType.CUSTOM_POST, this.$postLocalRequest, publishResultBody);
            }
        } catch (ResponseException e) {
            AsyncPublishHelper asyncPublishHelper2 = AsyncPublishHelper.INSTANCE;
            asyncPublishHelper2.afterPublishFailed(this.$postLocalRequest, asyncPublishHelper2.handleResponseException(PublishType.CUSTOM_POST, e));
        } catch (Exception unused) {
            AsyncPublishHelper asyncPublishHelper3 = AsyncPublishHelper.INSTANCE;
            asyncPublishHelper3.afterPublishFailed(this.$postLocalRequest, asyncPublishHelper3.handleOtherException(PublishType.CUSTOM_POST));
        }
        return Unit.INSTANCE;
    }
}
