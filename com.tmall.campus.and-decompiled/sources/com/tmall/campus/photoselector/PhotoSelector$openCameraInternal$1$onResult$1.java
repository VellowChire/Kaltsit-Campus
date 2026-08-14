package com.tmall.campus.photoselector;

import com.luck.picture.lib.entity.LocalMedia;
import com.tmall.campus.photoselector.PhotoSelector;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSelector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.photoselector.PhotoSelector$openCameraInternal$1$onResult$1", m86453f = "PhotoSelector.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nPhotoSelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSelector.kt\ncom/tmall/campus/photoselector/PhotoSelector$openCameraInternal$1$onResult$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,597:1\n1#2:598\n*E\n"})
public final class PhotoSelector$openCameraInternal$1$onResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhotoSelector.OnSelectResultListener $listener;
    final /* synthetic */ ArrayList<LocalMedia> $result;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoSelector$openCameraInternal$1$onResult$1(ArrayList<LocalMedia> arrayList, PhotoSelector.OnSelectResultListener onSelectResultListener, Continuation<? super PhotoSelector$openCameraInternal$1$onResult$1> continuation) {
        super(2, continuation);
        this.$result = arrayList;
        this.$listener = onSelectResultListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoSelector$openCameraInternal$1$onResult$1(this.$result, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PhotoSelector$openCameraInternal$1$onResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List<? extends LocalMedia> listFilterNotNull;
        PhotoSelector.OnSelectResultListener onSelectResultListener;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SelectorTracker.INSTANCE.reportOriginResult(String.valueOf(this.$result));
        ArrayList<LocalMedia> arrayList = this.$result;
        if (arrayList != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList)) != null && (onSelectResultListener = this.$listener) != null) {
            onSelectResultListener.onResult(listFilterNotNull);
        }
        return Unit.INSTANCE;
    }
}
