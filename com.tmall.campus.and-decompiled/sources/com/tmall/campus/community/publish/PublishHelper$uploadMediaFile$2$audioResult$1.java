package com.tmall.campus.community.publish;

import com.tmall.campus.community.post.AudioUtil;
import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import com.tmall.campus.community.post.bean.PostRequest;
import com.tmall.campus.fileuploader.FileUploader;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.photoselector.MediaFile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PublishHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.publish.PublishHelper$uploadMediaFile$2$audioResult$1", m86453f = "PublishHelper.kt", m86454i = {0}, m86455l = {131}, m86456m = "invokeSuspend", m86457n = {"audioFilePath"}, m86458s = {"L$0"})
public final class PublishHelper$uploadMediaFile$2$audioResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Ref.ObjectRef<CustomPostLocalRequest.AudioMediaItem> $audioMediaItem;
    final /* synthetic */ PostRequest $postLocalRequest;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishHelper$uploadMediaFile$2$audioResult$1(PostRequest postRequest, Ref.ObjectRef<CustomPostLocalRequest.AudioMediaItem> objectRef, Continuation<? super PublishHelper$uploadMediaFile$2$audioResult$1> continuation) {
        super(2, continuation);
        this.$postLocalRequest = postRequest;
        this.$audioMediaItem = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PublishHelper$uploadMediaFile$2$audioResult$1(this.$postLocalRequest, this.$audioMediaItem, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
        return ((PublishHelper$uploadMediaFile$2$audioResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [T, com.tmall.campus.community.post.bean.CustomPostLocalRequest$AudioMediaItem] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaFile audioFile = this.$postLocalRequest.getAudioFile();
            String filePath = audioFile != null ? audioFile.getFilePath() : null;
            if (audioFile == null || filePath == null || StringsKt__StringsJVMKt.isBlank(filePath)) {
                return Boxing.boxBoolean(true);
            }
            FileUploader fileUploader = FileUploader.INSTANCE;
            this.L$0 = filePath;
            this.label = 1;
            obj = FileUploader.upload$default(fileUploader, filePath, false, false, null, this, 8, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = filePath;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        OssResult ossResult = (OssResult) obj;
        CustomPostLocalRequest.AudioInfo audioInfo = AudioUtil.INSTANCE.getAudioInfo(str);
        String objectKey = ossResult != null ? ossResult.getObjectKey() : null;
        if (objectKey != null && !StringsKt__StringsJVMKt.isBlank(objectKey)) {
            this.$audioMediaItem.element = new CustomPostLocalRequest.AudioMediaItem(ossResult != null ? ossResult.getObjectKey() : null, "AUD", new CustomPostLocalRequest.AudioInfo(audioInfo != null ? audioInfo.getFormat() : null, String.valueOf(audioInfo != null ? audioInfo.getDuration() : null), audioInfo != null ? audioInfo.getBitrate() : null));
            return Boxing.boxBoolean(true);
        }
        return Boxing.boxBoolean(false);
    }
}
