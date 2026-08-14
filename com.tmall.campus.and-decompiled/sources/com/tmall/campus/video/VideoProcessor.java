package com.tmall.campus.video;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import androidx.constraintlayout.motion.widget.Key;
import com.luck.picture.lib.config.PictureMimeType;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.FileUtils;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;
import p007cj.mobile.utils.videocache.sourcestorage.DatabaseSourceInfoStorage;

/* JADX INFO: compiled from: VideoProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b-\u0010.J`\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ*\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u001e\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001f\u0010 J'\u0010&\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J'\u0010(\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,¨\u0006/"}, m86443d2 = {"Lcom/tmall/campus/video/VideoProcessor;", "", "", "Lcom/tmall/campus/video/TranscodeJob;", "jobs", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "completed", "total", "", "onProgress", "", "processVideos", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "inputPath", "outputPath", "processVideo", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FileProvider.ATTR_PATH, "Lcom/tmall/campus/video/VideoInfo;", "getVideoInfo", "(Ljava/lang/String;)Lcom/tmall/campus/video/VideoInfo;", "getVideoRotation", "(Ljava/lang/String;)I", "filePath", "", "isMp4", "(Ljava/lang/String;)Z", Key.ROTATION, "transcodeVideoToMp4", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/media/MediaExtractor;", "extractor", "Landroid/media/MediaMuxer;", "muxer", "trackIndex", "processVideoTrackDirect", "(Landroid/media/MediaExtractor;Landroid/media/MediaMuxer;I)Z", "processAudioTrackDirect", "(Landroid/media/MediaExtractor;Landroid/media/MediaMuxer;I)V", "extractorFlags", "convertExtractorFlagsToCodecFlags", "(I)I", "<init>", "()V", "campus_video_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nVideoProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoProcessor.kt\ncom/tmall/campus/video/VideoProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,357:1\n1855#2,2:358\n314#3,11:360\n1#4:371\n*S KotlinDebug\n*F\n+ 1 VideoProcessor.kt\ncom/tmall/campus/video/VideoProcessor\n*L\n37#1:358,2\n51#1:360,11\n*E\n"})
public final class VideoProcessor {

    @NotNull
    public static final VideoProcessor INSTANCE = new VideoProcessor();

    /* JADX INFO: renamed from: com.tmall.campus.video.VideoProcessor$processVideos$1 */
    /* JADX INFO: compiled from: VideoProcessor.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.video.VideoProcessor", m86453f = "VideoProcessor.kt", m86454i = {0, 0, 0, 0}, m86455l = {39}, m86456m = "processVideos", m86457n = {"onProgress", "outputs", "completedCount", "totalCount"}, m86458s = {"L$0", "L$1", "L$2", "I$0"})
    public static final class C230421 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C230421(Continuation<? super C230421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoProcessor.this.processVideos(null, null, this);
        }
    }

    public final int convertExtractorFlagsToCodecFlags(int extractorFlags) {
        int i = (extractorFlags & 1) != 0 ? 1 : 0;
        return (extractorFlags & 4) != 0 ? i | 8 : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0 A[Catch: Exception -> 0x00ad, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ad, blocks: (B:12:0x0037, B:24:0x008b, B:26:0x008f, B:29:0x0096, B:31:0x00a0), top: B:38:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0088 -> B:24:0x008b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:33:0x00af
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object processVideos(@org.jetbrains.annotations.NotNull java.util.List<com.tmall.campus.video.TranscodeJob> r11, @org.jetbrains.annotations.Nullable kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.tmall.campus.video.VideoProcessor.C230421
            if (r0 == 0) goto L13
            r0 = r13
            com.tmall.campus.video.VideoProcessor$processVideos$1 r0 = (com.tmall.campus.video.VideoProcessor.C230421) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tmall.campus.video.VideoProcessor$processVideos$1 r0 = new com.tmall.campus.video.VideoProcessor$processVideos$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            int r11 = r0.I$0
            java.lang.Object r12 = r0.L$3
            java.util.Iterator r12 = (java.util.Iterator) r12
            java.lang.Object r2 = r0.L$2
            kotlin.jvm.internal.Ref$IntRef r2 = (kotlin.jvm.internal.Ref.IntRef) r2
            java.lang.Object r4 = r0.L$1
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> Lad
            goto L8b
        L3b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L43:
            kotlin.ResultKt.throwOnFailure(r13)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef
            r2.<init>()
            int r4 = r11.size()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            r9 = r12
            r12 = r11
            r11 = r4
            r4 = r13
            r13 = r9
        L5f:
            boolean r5 = r12.hasNext()
            if (r5 == 0) goto Lb1
            java.lang.Object r5 = r12.next()
            com.tmall.campus.video.TranscodeJob r5 = (com.tmall.campus.video.TranscodeJob) r5
            kotlinx.coroutines.CoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Exception -> Laf
            com.tmall.campus.video.VideoProcessor$processVideos$2$result$1 r7 = new com.tmall.campus.video.VideoProcessor$processVideos$2$result$1     // Catch: java.lang.Exception -> Laf
            r8 = 0
            r7.<init>(r5, r8)     // Catch: java.lang.Exception -> Laf
            r0.L$0 = r13     // Catch: java.lang.Exception -> Laf
            r0.L$1 = r4     // Catch: java.lang.Exception -> Laf
            r0.L$2 = r2     // Catch: java.lang.Exception -> Laf
            r0.L$3 = r12     // Catch: java.lang.Exception -> Laf
            r0.I$0 = r11     // Catch: java.lang.Exception -> Laf
            r0.label = r3     // Catch: java.lang.Exception -> Laf
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r0)     // Catch: java.lang.Exception -> Laf
            if (r5 != r1) goto L88
            return r1
        L88:
            r9 = r5
            r5 = r13
            r13 = r9
        L8b:
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Exception -> Lad
            if (r13 == 0) goto L9e
            boolean r6 = kotlin.text.StringsKt.isBlank(r13)     // Catch: java.lang.Exception -> Lad
            if (r6 == 0) goto L96
            goto L9e
        L96:
            r4.add(r13)     // Catch: java.lang.Exception -> Lad
            int r13 = r2.element     // Catch: java.lang.Exception -> Lad
            int r13 = r13 + r3
            r2.element = r13     // Catch: java.lang.Exception -> Lad
        L9e:
            if (r5 == 0) goto Lad
            int r13 = r2.element     // Catch: java.lang.Exception -> Lad
            java.lang.Integer r13 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r13)     // Catch: java.lang.Exception -> Lad
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r11)     // Catch: java.lang.Exception -> Lad
            r5.mo86887invoke(r13, r6)     // Catch: java.lang.Exception -> Lad
        Lad:
            r13 = r5
            goto L5f
        Laf:
            r5 = r13
            goto Lad
        Lb1:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tmall.campus.video.VideoProcessor.processVideos(java.util.List, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final VideoInfo getVideoInfo(@NotNull String path) {
        Long longOrNull;
        Long longOrNull2;
        Float floatOrNull;
        Float floatOrNull2;
        Intrinsics.checkNotNullParameter(path, "path");
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(path);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                if (strExtractMetadata == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strExtractMetadata)) == null) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception e) {
                        Logger.e$default(Logger.INSTANCE, "VideoProcessor", "release MediaMetadataRetriever error: " + e.getMessage(), null, 4, null);
                    }
                    return null;
                }
                long jLongValue = longOrNull.longValue();
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                if (strExtractMetadata2 == null || (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strExtractMetadata2)) == null) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception e2) {
                        Logger.e$default(Logger.INSTANCE, "VideoProcessor", "release MediaMetadataRetriever error: " + e2.getMessage(), null, 4, null);
                    }
                    return null;
                }
                long jLongValue2 = longOrNull2.longValue();
                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                Float fValueOf = (strExtractMetadata3 == null || (floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strExtractMetadata3)) == null) ? null : Float.valueOf(floatOrNull2.floatValue() / 1000.0f);
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(20);
                if (strExtractMetadata4 == null) {
                    strExtractMetadata4 = "0";
                }
                String str = strExtractMetadata4;
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(25);
                String fileExtensionFromPath = FileUtils.INSTANCE.getFileExtensionFromPath(path);
                Logger.d$default(Logger.INSTANCE, "VideoProcessor", "getVideoInfo: width=" + jLongValue + ", height=" + jLongValue2 + ", duration=" + fValueOf + ", bitrate=" + str + ", frameRate=" + strExtractMetadata5, null, 4, null);
                if (jLongValue > 0 && jLongValue2 > 0) {
                    VideoInfo videoInfo = new VideoInfo(str, String.valueOf(fileExtensionFromPath), jLongValue, jLongValue2, fValueOf, (strExtractMetadata5 == null || (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strExtractMetadata5)) == null) ? 30.0f : floatOrNull.floatValue());
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception e3) {
                        Logger.e$default(Logger.INSTANCE, "VideoProcessor", "release MediaMetadataRetriever error: " + e3.getMessage(), null, 4, null);
                    }
                    return videoInfo;
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception e4) {
                    Logger.e$default(Logger.INSTANCE, "VideoProcessor", "release MediaMetadataRetriever error: " + e4.getMessage(), null, 4, null);
                }
                return null;
            } finally {
            }
        } catch (Exception e5) {
            Logger.e$default(Logger.INSTANCE, "VideoProcessor", "getVideoInfo error: " + e5.getMessage(), null, 4, null);
            VideoLogger.INSTANCE.report(3601, "getVideoInfo", String.valueOf(e5.getMessage()));
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e6) {
                Logger.e$default(Logger.INSTANCE, "VideoProcessor", "release MediaMetadataRetriever error: " + e6.getMessage(), null, 4, null);
            }
            return null;
        }
    }

    public final int getVideoRotation(String path) {
        Integer intOrNull;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        int iIntValue = 0;
        try {
            try {
                mediaMetadataRetriever.setDataSource(path);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
                if (strExtractMetadata != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strExtractMetadata)) != null) {
                    iIntValue = intOrNull.intValue();
                }
                return iIntValue;
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "VideoProcessor", "getVideoRotation error: " + e.getMessage(), null, 4, null);
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception e2) {
                    Logger.e$default(Logger.INSTANCE, "VideoProcessor", "release MediaMetadataRetriever error: " + e2.getMessage(), null, 4, null);
                }
                return 0;
            }
        } finally {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                Logger.e$default(Logger.INSTANCE, "VideoProcessor", "release MediaMetadataRetriever error: " + e3.getMessage(), null, 4, null);
            }
        }
    }

    public final boolean isMp4(String filePath) {
        return StringsKt__StringsJVMKt.endsWith(filePath, PictureMimeType.MP4, true);
    }

    /* JADX INFO: renamed from: com.tmall.campus.video.VideoProcessor$transcodeVideoToMp4$2 */
    /* JADX INFO: compiled from: VideoProcessor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.video.VideoProcessor$transcodeVideoToMp4$2", m86453f = "VideoProcessor.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $inputPath;
        final /* synthetic */ String $outputPath;
        final /* synthetic */ int $rotation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230432(String str, String str2, int i, Continuation<? super C230432> continuation) {
            super(2, continuation);
            this.$inputPath = str;
            this.$outputPath = str2;
            this.$rotation = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230432(this.$inputPath, this.$outputPath, this.$rotation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C230432) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Throwable th;
            MediaExtractor mediaExtractor;
            MediaMuxer mediaMuxer;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MediaMuxer mediaMuxer2 = null;
            try {
                try {
                    mediaExtractor = new MediaExtractor();
                    try {
                        mediaExtractor.setDataSource(this.$inputPath);
                        mediaMuxer = new MediaMuxer(this.$outputPath, 0);
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    int i = this.$rotation;
                    if (i != 0) {
                        mediaMuxer.setOrientationHint(i);
                        Logger.d$default(Logger.INSTANCE, "VideoProcessor", "设置视频旋转角度: " + this.$rotation, null, 4, null);
                    }
                    int trackCount = mediaExtractor.getTrackCount();
                    int i2 = -1;
                    int iAddTrack = -1;
                    int i3 = -1;
                    int iAddTrack2 = -1;
                    for (int i4 = 0; i4 < trackCount; i4++) {
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(i4);
                        Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
                        String string = trackFormat.getString(DatabaseSourceInfoStorage.COLUMN_MIME);
                        if (string != null) {
                            if (StringsKt__StringsJVMKt.startsWith$default(string, "video/", false, 2, null)) {
                                iAddTrack = mediaMuxer.addTrack(trackFormat);
                                i2 = i4;
                            } else if (StringsKt__StringsJVMKt.startsWith$default(string, "audio/", false, 2, null)) {
                                iAddTrack2 = mediaMuxer.addTrack(trackFormat);
                                i3 = i4;
                            }
                        }
                    }
                    if (i2 == -1) {
                        Logger.e$default(Logger.INSTANCE, "VideoProcessor", "未找到视频轨道", null, 4, null);
                        Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                        try {
                            mediaMuxer.stop();
                            mediaMuxer.release();
                            mediaExtractor.release();
                        } catch (Exception e2) {
                            Logger.e$default(Logger.INSTANCE, "VideoProcessor", "释放资源时出错: " + e2.getMessage(), null, 4, null);
                        }
                        return boolBoxBoolean;
                    }
                    mediaMuxer.start();
                    mediaExtractor.selectTrack(i2);
                    VideoProcessor videoProcessor = VideoProcessor.INSTANCE;
                    if (!videoProcessor.processVideoTrackDirect(mediaExtractor, mediaMuxer, iAddTrack)) {
                        Logger.e$default(Logger.INSTANCE, "VideoProcessor", "处理视频轨道失败", null, 4, null);
                        Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
                        try {
                            mediaMuxer.stop();
                            mediaMuxer.release();
                            mediaExtractor.release();
                        } catch (Exception e3) {
                            Logger.e$default(Logger.INSTANCE, "VideoProcessor", "释放资源时出错: " + e3.getMessage(), null, 4, null);
                        }
                        return boolBoxBoolean2;
                    }
                    mediaExtractor.unselectTrack(i2);
                    if (i3 >= 0 && iAddTrack2 >= 0) {
                        mediaExtractor.selectTrack(i3);
                        videoProcessor.processAudioTrackDirect(mediaExtractor, mediaMuxer, iAddTrack2);
                        mediaExtractor.unselectTrack(i3);
                    }
                    Logger.d$default(Logger.INSTANCE, "VideoProcessor", "转码完成", null, 4, null);
                    Boolean boolBoxBoolean3 = Boxing.boxBoolean(true);
                    try {
                        mediaMuxer.stop();
                        mediaMuxer.release();
                        mediaExtractor.release();
                    } catch (Exception e4) {
                        Logger.e$default(Logger.INSTANCE, "VideoProcessor", "释放资源时出错: " + e4.getMessage(), null, 4, null);
                    }
                    return boolBoxBoolean3;
                } catch (Exception e5) {
                    e = e5;
                    mediaMuxer2 = mediaMuxer;
                    Logger.e$default(Logger.INSTANCE, "VideoProcessor", "转码过程中出错: " + e.getMessage(), null, 4, null);
                    Boolean boolBoxBoolean4 = Boxing.boxBoolean(false);
                    if (mediaMuxer2 != null) {
                        try {
                            mediaMuxer2.stop();
                        } catch (Exception e6) {
                            Logger.e$default(Logger.INSTANCE, "VideoProcessor", "释放资源时出错: " + e6.getMessage(), null, 4, null);
                            return boolBoxBoolean4;
                        }
                    }
                    if (mediaMuxer2 != null) {
                        mediaMuxer2.release();
                    }
                    if (mediaExtractor != null) {
                        mediaExtractor.release();
                    }
                    return boolBoxBoolean4;
                } catch (Throwable th3) {
                    th = th3;
                    mediaMuxer2 = mediaMuxer;
                    if (mediaMuxer2 != null) {
                        try {
                            mediaMuxer2.stop();
                        } catch (Exception e7) {
                            Logger.e$default(Logger.INSTANCE, "VideoProcessor", "释放资源时出错: " + e7.getMessage(), null, 4, null);
                            throw th;
                        }
                    }
                    if (mediaMuxer2 != null) {
                        mediaMuxer2.release();
                    }
                    if (mediaExtractor == null) {
                        throw th;
                    }
                    mediaExtractor.release();
                    throw th;
                }
            } catch (Exception e8) {
                e = e8;
                mediaExtractor = null;
            } catch (Throwable th4) {
                th = th4;
                mediaExtractor = null;
            }
        }
    }

    public final Object transcodeVideoToMp4(String str, String str2, int i, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C230432(str, str2, i, null), continuation);
    }

    public final boolean processVideoTrackDirect(MediaExtractor extractor, MediaMuxer muxer, int trackIndex) {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
        while (true) {
            try {
                try {
                    int sampleData = extractor.readSampleData(byteBufferAllocate, 0);
                    if (sampleData >= 0) {
                        bufferInfo.offset = 0;
                        bufferInfo.size = sampleData;
                        bufferInfo.presentationTimeUs = extractor.getSampleTime();
                        bufferInfo.flags = convertExtractorFlagsToCodecFlags(extractor.getSampleFlags());
                        muxer.writeSampleData(trackIndex, byteBufferAllocate, bufferInfo);
                        extractor.advance();
                    } else {
                        byteBufferAllocate.clear();
                        return true;
                    }
                } catch (Exception e) {
                    Logger.e$default(Logger.INSTANCE, "VideoProcessor", "处理视频轨道出错: " + e.getMessage(), null, 4, null);
                    byteBufferAllocate.clear();
                    return false;
                }
            } catch (Throwable th) {
                byteBufferAllocate.clear();
                throw th;
            }
        }
    }

    public final void processAudioTrackDirect(MediaExtractor extractor, MediaMuxer muxer, int trackIndex) {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
        while (true) {
            try {
                try {
                    int sampleData = extractor.readSampleData(byteBufferAllocate, 0);
                    if (sampleData < 0) {
                        break;
                    }
                    bufferInfo.offset = 0;
                    bufferInfo.size = sampleData;
                    bufferInfo.presentationTimeUs = extractor.getSampleTime();
                    bufferInfo.flags = convertExtractorFlagsToCodecFlags(extractor.getSampleFlags());
                    muxer.writeSampleData(trackIndex, byteBufferAllocate, bufferInfo);
                    extractor.advance();
                } catch (Exception e) {
                    Logger.e$default(Logger.INSTANCE, "VideoProcessor", "处理音频轨道出错: " + e.getMessage(), null, 4, null);
                }
            } finally {
                byteBufferAllocate.clear();
            }
        }
    }

    @Nullable
    public final Object processVideo(@Nullable String str, @Nullable String str2, @NotNull Continuation<? super String> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(cancellableContinuationImpl.getContext()), null, null, new VideoProcessor$processVideo$2$1(str, str2, cancellableContinuationImpl, null), 3, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
