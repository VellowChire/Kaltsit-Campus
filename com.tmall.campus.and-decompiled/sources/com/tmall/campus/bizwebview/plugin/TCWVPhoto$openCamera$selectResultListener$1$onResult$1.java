package com.tmall.campus.bizwebview.plugin;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.luck.picture.lib.entity.LocalMedia;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.photoselector.R$string;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TCWVPhoto.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.TCWVPhoto$openCamera$selectResultListener$1$onResult$1", m86453f = "TCWVPhoto.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE}, m86456m = "invokeSuspend", m86457n = {ContentProviderManager.PROVIDER_URI}, m86458s = {"L$0"})
@SourceDebugExtension({"SMAP\nTCWVPhoto.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TCWVPhoto.kt\ncom/tmall/campus/bizwebview/plugin/TCWVPhoto$openCamera$selectResultListener$1$onResult$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,347:1\n29#2:348\n*S KotlinDebug\n*F\n+ 1 TCWVPhoto.kt\ncom/tmall/campus/bizwebview/plugin/TCWVPhoto$openCamera$selectResultListener$1$onResult$1\n*L\n136#1:348\n*E\n"})
public final class TCWVPhoto$openCamera$selectResultListener$1$onResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WVCallBackContext $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ List<LocalMedia> $result;
    Object L$0;
    int label;
    final /* synthetic */ TCWVPhoto this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TCWVPhoto$openCamera$selectResultListener$1$onResult$1(List<? extends LocalMedia> list, Context context, TCWVPhoto tCWVPhoto, WVCallBackContext wVCallBackContext, Continuation<? super TCWVPhoto$openCamera$selectResultListener$1$onResult$1> continuation) {
        super(2, continuation);
        this.$result = list;
        this.$context = context;
        this.this$0 = tCWVPhoto;
        this.$callback = wVCallBackContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new TCWVPhoto$openCamera$selectResultListener$1$onResult$1(this.$result, this.$context, this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((TCWVPhoto$openCamera$selectResultListener$1$onResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Uri uri;
        Uri uri2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$result.isEmpty()) {
                String path = this.$result.get(0).getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                uri = Uri.parse(path);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                if (PhotoSelector.INSTANCE.isVideo(FileUtils.INSTANCE.getMimeType(this.$context, uri))) {
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C215521 c215521 = new C215521(this.this$0, this.$context, null);
                    this.L$0 = uri;
                    this.label = 1;
                    if (BuildersKt.withContext(main, c215521, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    uri2 = uri;
                }
                this.this$0.verifyAndCompressFile(this.$context, uri, this.$callback);
                return Unit.INSTANCE;
            }
            WVCallBackContext wVCallBackContext = this.$callback;
            if (wVCallBackContext != null) {
                WindVaneExtensionsKt.safeError(wVCallBackContext, "HY_FAILED", Resource.getString(R$string.file_common_error), "FILE_ERROR");
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        uri2 = (Uri) this.L$0;
        ResultKt.throwOnFailure(obj);
        uri = uri2;
        this.this$0.verifyAndCompressFile(this.$context, uri, this.$callback);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.TCWVPhoto$openCamera$selectResultListener$1$onResult$1$1 */
    /* JADX INFO: compiled from: TCWVPhoto.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.TCWVPhoto$openCamera$selectResultListener$1$onResult$1$1", m86453f = "TCWVPhoto.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;
        final /* synthetic */ TCWVPhoto this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215521(TCWVPhoto tCWVPhoto, Context context, Continuation<? super C215521> continuation) {
            super(2, continuation);
            this.this$0 = tCWVPhoto;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215521(this.this$0, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.loading(this.$context);
            return Unit.INSTANCE;
        }
    }
}
