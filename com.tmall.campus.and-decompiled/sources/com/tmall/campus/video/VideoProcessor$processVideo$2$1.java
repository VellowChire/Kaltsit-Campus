package com.tmall.campus.video;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VideoProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.video.VideoProcessor$processVideo$2$1", m86453f = "VideoProcessor.kt", m86454i = {}, m86455l = {83}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class VideoProcessor$processVideo$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CancellableContinuation<String> $continuation;
    final /* synthetic */ String $inputPath;
    final /* synthetic */ String $outputPath;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoProcessor$processVideo$2$1(String str, String str2, CancellableContinuation<? super String> cancellableContinuation, Continuation<? super VideoProcessor$processVideo$2$1> continuation) {
        super(2, continuation);
        this.$inputPath = str;
        this.$outputPath = str2;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VideoProcessor$processVideo$2$1(this.$inputPath, this.$outputPath, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((VideoProcessor$processVideo$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x015f A[Catch: Exception -> 0x019e, TryCatch #1 {Exception -> 0x019e, blocks: (B:33:0x0157, B:35:0x015f, B:39:0x01a1, B:29:0x0129), top: B:51:0x0129 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a1 A[Catch: Exception -> 0x019e, TRY_LEAVE, TryCatch #1 {Exception -> 0x019e, blocks: (B:33:0x0157, B:35:0x015f, B:39:0x01a1, B:29:0x0129), top: B:51:0x0129 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01fb  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        int i;
        Unit unit;
        CancellableContinuation<String> cancellableContinuation;
        CancellableContinuation<String> cancellableContinuation2;
        Object objTranscodeVideoToMp4;
        String str2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Logger logger = Logger.INSTANCE;
            Logger.d$default(logger, "VideoProcessor", "processVideo: inputPath: " + this.$inputPath + ", outputPath: " + this.$outputPath, null, 4, null);
            VideoLogger videoLogger = VideoLogger.INSTANCE;
            videoLogger.report(3600, "inputPath: " + this.$inputPath + ", outputPath: " + this.$outputPath);
            String str3 = this.$inputPath;
            if (str3 == null || StringsKt__StringsJVMKt.isBlank(str3) || (str = this.$outputPath) == null || StringsKt__StringsJVMKt.isBlank(str)) {
                Logger.d$default(logger, "VideoProcessor", "processVideo: 输入或输出路径为空", null, 4, null);
                ContinuationExtensionsKt.safeResume$default(this.$continuation, null, null, 2, null);
                return Unit.INSTANCE;
            }
            VideoProcessor videoProcessor = VideoProcessor.INSTANCE;
            VideoInfo videoInfo = videoProcessor.getVideoInfo(this.$inputPath);
            Logger.d$default(logger, "VideoProcessor", "视频信息: " + videoInfo, null, 4, null);
            videoLogger.report(3600, "videoInfo: " + JSON.toJSONString(videoInfo));
            if (videoInfo != null) {
                String str4 = this.$inputPath;
                CancellableContinuation<String> cancellableContinuation3 = this.$continuation;
                String str5 = this.$outputPath;
                boolean zIsMp4 = videoProcessor.isMp4(str4);
                videoLogger.report(3600, "isMp4: " + zIsMp4);
                if (zIsMp4) {
                    Logger.d$default(logger, "VideoProcessor", "视频已是MP4格式，直接使用原文件。", null, 4, null);
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuation3, str4, null, 2, null);
                    return Unit.INSTANCE;
                }
                cancellableContinuation = cancellableContinuation3;
                Logger.d$default(logger, "VideoProcessor", "视频需要转码为MP4格式", null, 4, null);
                try {
                    int videoRotation = videoProcessor.getVideoRotation(str4);
                    Logger.d$default(logger, "VideoProcessor", "视频旋转角度: " + videoRotation, null, 4, null);
                    this.L$0 = cancellableContinuation;
                    this.L$1 = str5;
                    this.label = 1;
                    objTranscodeVideoToMp4 = videoProcessor.transcodeVideoToMp4(str4, str5, videoRotation, this);
                    if (objTranscodeVideoToMp4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = str5;
                    if (!((Boolean) objTranscodeVideoToMp4).booleanValue()) {
                    }
                    i = 2;
                } catch (Exception e) {
                    e = e;
                    cancellableContinuation2 = cancellableContinuation;
                    Logger.d$default(Logger.INSTANCE, "VideoProcessor", "processVideo: " + e, null, 4, null);
                    VideoLogger.INSTANCE.report(3601, String.valueOf(e.getMessage()));
                    i = 2;
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuation2, null, null, 2, null);
                }
            } else {
                i = 2;
                unit = null;
                if (unit == null) {
                    ContinuationExtensionsKt.safeResume$default(this.$continuation, null, null, i, null);
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) this.L$1;
            cancellableContinuation2 = (CancellableContinuation) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                cancellableContinuation = cancellableContinuation2;
                objTranscodeVideoToMp4 = obj;
                if (!((Boolean) objTranscodeVideoToMp4).booleanValue()) {
                    Logger.d$default(Logger.INSTANCE, "VideoProcessor", "转码成功！输出文件: " + str2, null, 4, null);
                    VideoLogger.INSTANCE.report(3602, "outputPath: " + str2);
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuation, str2, null, 2, null);
                } else {
                    Logger.e$default(Logger.INSTANCE, "VideoProcessor", "转码失败", null, 4, null);
                    VideoLogger.INSTANCE.report(3601, "转码失败");
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuation, null, null, 2, null);
                }
                i = 2;
            } catch (Exception e2) {
                e = e2;
                Logger.d$default(Logger.INSTANCE, "VideoProcessor", "processVideo: " + e, null, 4, null);
                VideoLogger.INSTANCE.report(3601, String.valueOf(e.getMessage()));
                i = 2;
                ContinuationExtensionsKt.safeResume$default(cancellableContinuation2, null, null, 2, null);
            }
        }
        unit = Unit.INSTANCE;
        if (unit == null) {
        }
        return Unit.INSTANCE;
    }
}
