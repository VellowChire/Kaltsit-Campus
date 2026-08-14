package com.tmall.campus.community.publish;

import android.os.Build;
import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import com.tmall.campus.fileuploader.FileUploader;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.photoselector.MediaFile;
import com.tmall.campus.utils.ImageUtil;
import com.tmall.campus.utils.extensions.StringExtensionsKt;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PublishHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.publish.PublishHelper$uploadMediaFile$2$imageUploadResults$1$1", m86453f = "PublishHelper.kt", m86454i = {0}, m86455l = {65}, m86456m = "invokeSuspend", m86457n = {"imagePath"}, m86458s = {"L$0"})
public final class PublishHelper$uploadMediaFile$2$imageUploadResults$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ MediaFile $item;
    final /* synthetic */ CopyOnWriteArrayList<CustomPostLocalRequest.MediaItemWithIndex> $mediaList;
    final /* synthetic */ CopyOnWriteArrayList<MediaFile> $successFiles;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishHelper$uploadMediaFile$2$imageUploadResults$1$1(MediaFile mediaFile, CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList, CopyOnWriteArrayList<CustomPostLocalRequest.MediaItemWithIndex> copyOnWriteArrayList2, Continuation<? super PublishHelper$uploadMediaFile$2$imageUploadResults$1$1> continuation) {
        super(2, continuation);
        this.$item = mediaFile;
        this.$successFiles = copyOnWriteArrayList;
        this.$mediaList = copyOnWriteArrayList2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PublishHelper$uploadMediaFile$2$imageUploadResults$1$1(this.$item, this.$successFiles, this.$mediaList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
        return ((PublishHelper$uploadMediaFile$2$imageUploadResults$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String convertImagePath;
        Object objUpload$default;
        String objectKey;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String filePath = this.$item.getFilePath();
            if (filePath == null || StringsKt__StringsJVMKt.isBlank(filePath)) {
                return Boxing.boxBoolean(false);
            }
            convertImagePath = Build.VERSION.SDK_INT >= 28 ? ImageUtil.INSTANCE.getConvertImagePath(this.$item.getFilePath()) : this.$item.getFilePath();
            if (convertImagePath == null) {
                return Boxing.boxBoolean(false);
            }
            FileUploader fileUploader = FileUploader.INSTANCE;
            this.L$0 = convertImagePath;
            this.label = 1;
            objUpload$default = FileUploader.upload$default(fileUploader, convertImagePath, false, false, null, this, 12, null);
            if (objUpload$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            convertImagePath = str;
            objUpload$default = obj;
        }
        OssResult ossResult = (OssResult) objUpload$default;
        String objectKey2 = ossResult != null ? ossResult.getObjectKey() : null;
        if (objectKey2 != null && !StringsKt__StringsJVMKt.isBlank(objectKey2)) {
            this.$successFiles.add(this.$item);
            if (ossResult != null && (objectKey = ossResult.getObjectKey()) != null) {
                CopyOnWriteArrayList<CustomPostLocalRequest.MediaItemWithIndex> copyOnWriteArrayList = this.$mediaList;
                MediaFile mediaFile = this.$item;
                Pair<Integer, Integer> wHParam = PublishHelper.INSTANCE.getWHParam(convertImagePath);
                int iIntValue = wHParam.component1().intValue();
                int iIntValue2 = wHParam.component2().intValue();
                Boxing.boxBoolean(copyOnWriteArrayList.add(new CustomPostLocalRequest.MediaItemWithIndex(CommunitySourceType.IMG.getType(), StringExtensionsKt.addOrReplaceQueryParam(StringExtensionsKt.addOrReplaceQueryParam(objectKey, "tmxy_width", String.valueOf(iIntValue)), "tmxy_height", String.valueOf(iIntValue2)), Boxing.boxInt(iIntValue), Boxing.boxInt(iIntValue2), null, null, null, null, mediaFile.getIndex())));
            }
            PublishLogger.INSTANCE.reportProcess("uploadMediaFile", "upload image success", convertImagePath);
            return Boxing.boxBoolean(true);
        }
        PublishLogger.INSTANCE.reportProcess("uploadMediaFile", "upload image failed", convertImagePath);
        return Boxing.boxBoolean(false);
    }
}
