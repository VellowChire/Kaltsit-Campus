package com.tmall.campus.community.publish;

import com.tmall.campus.fileuploader.FileUploader;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.tmall.campus.utils.FileUtils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PublishHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.publish.PublishHelper$doUpload$2$1", m86453f = "PublishHelper.kt", m86454i = {}, m86455l = {250}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class PublishHelper$doUpload$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CancellableContinuation<Pair<Boolean, String>> $continuation;
    final /* synthetic */ String $filePath;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PublishHelper$doUpload$2$1(String str, CancellableContinuation<? super Pair<Boolean, String>> cancellableContinuation, Continuation<? super PublishHelper$doUpload$2$1> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PublishHelper$doUpload$2$1(this.$filePath, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PublishHelper$doUpload$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FileUploader fileUploader = FileUploader.INSTANCE;
            final String str = this.$filePath;
            final CancellableContinuation<Pair<Boolean, String>> cancellableContinuation = this.$continuation;
            Function1<OssResult, Unit> function1 = new Function1<OssResult, Unit>() { // from class: com.tmall.campus.community.publish.PublishHelper$doUpload$2$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(OssResult ossResult) {
                    invoke2(ossResult);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull OssResult it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    String objectKey = it.getObjectKey();
                    if (objectKey != null && !StringsKt__StringsJVMKt.isBlank(objectKey)) {
                        ContinuationExtensionsKt.safeResume$default(cancellableContinuation, new Pair(Boolean.TRUE, it.getObjectKey()), null, 2, null);
                    } else {
                        FileUtils.INSTANCE.delete(str);
                        ContinuationExtensionsKt.safeResume$default(cancellableContinuation, new Pair(Boolean.FALSE, null), null, 2, null);
                    }
                }
            };
            this.label = 1;
            if (fileUploader.uploadAsync(str, (8 & 2) != 0, (8 & 4) != 0, (8 & 8) != 0 ? null : null, function1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
