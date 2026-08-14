package com.tmall.campus.video;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import com.luck.picture.lib.config.PictureMimeType;
import com.p1574uc.webview.internal.interfaces.IWebViewExtension;
import com.tmall.campus.utils.AppInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p1590io.FilesKt__UtilsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: VideoUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJn\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022:\b\u0002\u0010\u0017\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0011H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010!R\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R\u0017\u0010(\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/video/VideoUtil;", "", "", "videoPath", "Landroid/graphics/Bitmap;", "getVideoCover", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "Ljava/io/File;", "getVideoCoverFile", "(Ljava/lang/String;)Ljava/io/File;", "filePath", "", "getVideoDuration", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "inputPaths", "outputPath", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "completed", "total", "", "onProgress", "transcodeVideo", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FileProvider.ATTR_PATH, "Lcom/tmall/campus/video/VideoInfo;", "getVideoInfo", "(Ljava/lang/String;)Lcom/tmall/campus/video/VideoInfo;", IWebViewExtension.SNAPSHOT_BUNDLE_KEY_BITMAP, "fileName", "saveBitmapToFile", "(Landroid/graphics/Bitmap;Ljava/lang/String;)Ljava/io/File;", "COVER_PATH", "Ljava/lang/String;", "getCOVER_PATH", "()Ljava/lang/String;", "TRANSCODE_VIDEO_PATH", "getTRANSCODE_VIDEO_PATH", "COMPRESS_VIDEO_PATH", "getCOMPRESS_VIDEO_PATH", "<init>", "()V", "campus_video_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nVideoUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoUtil.kt\ncom/tmall/campus/video/VideoUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n1855#2,2:103\n*S KotlinDebug\n*F\n+ 1 VideoUtil.kt\ncom/tmall/campus/video/VideoUtil\n*L\n85#1:103,2\n*E\n"})
public final class VideoUtil {

    @NotNull
    public static final VideoUtil INSTANCE = new VideoUtil();

    @NotNull
    public static final String COVER_PATH = AppInfo.getAppContext().getExternalCacheDir() + "/cover";

    @NotNull
    public static final String TRANSCODE_VIDEO_PATH = AppInfo.getAppContext().getExternalCacheDir() + "/transcode_video";

    @NotNull
    public static final String COMPRESS_VIDEO_PATH = AppInfo.getAppContext().getExternalCacheDir() + "/compress_video";

    /* JADX INFO: renamed from: com.tmall.campus.video.VideoUtil$transcodeVideo$1 */
    /* JADX INFO: compiled from: VideoUtil.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.video.VideoUtil", m86453f = "VideoUtil.kt", m86454i = {}, m86455l = {92}, m86456m = "transcodeVideo", m86457n = {}, m86458s = {})
    public static final class C230441 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C230441(Continuation<? super C230441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoUtil.this.transcodeVideo(null, null, null, this);
        }
    }

    @NotNull
    public final String getCOMPRESS_VIDEO_PATH() {
        return COMPRESS_VIDEO_PATH;
    }

    @Nullable
    public final Bitmap getVideoCover(@NotNull String videoPath) throws IOException {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(videoPath);
                return mediaMetadataRetriever.getFrameAtTime(0L);
            } catch (Exception e) {
                e.printStackTrace();
                mediaMetadataRetriever.release();
                return null;
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    @Nullable
    public final File getVideoCoverFile(@NotNull String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        return saveBitmapToFile(getVideoCover(videoPath), FilesKt__UtilsKt.getNameWithoutExtension(new File(videoPath)) + "_cover");
    }

    public final File saveBitmapToFile(Bitmap bitmap, String fileName) {
        if (bitmap == null) {
            return null;
        }
        File file = new File(COVER_PATH);
        try {
            if (!file.exists() && !file.mkdirs()) {
                return null;
            }
            File file2 = new File(file, fileName + PictureMimeType.JPG);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file2;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final Integer getVideoDuration(@Nullable String filePath) {
        if (filePath == null) {
            return null;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(filePath);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            return strExtractMetadata != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(strExtractMetadata) : null;
        } catch (Exception unused) {
            return 0;
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object transcodeVideo$default(VideoUtil videoUtil, List list, String str, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            function2 = null;
        }
        return videoUtil.transcodeVideo(list, str, function2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object transcodeVideo(@Nullable List<String> list, @Nullable String str, @Nullable Function2<? super Integer, ? super Integer, Unit> function2, @NotNull Continuation<? super List<String>> continuation) {
        C230441 c230441;
        if (continuation instanceof C230441) {
            c230441 = (C230441) continuation;
            int i = c230441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c230441.label = i - Integer.MIN_VALUE;
            } else {
                c230441 = new C230441(continuation);
            }
        }
        Object objProcessVideos = c230441.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c230441.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objProcessVideos);
                List<String> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                File file = new File(TRANSCODE_VIDEO_PATH);
                if (!file.exists()) {
                    file.mkdirs();
                }
                for (String str2 : list) {
                    String absolutePath = str == null ? new File(file, FilesKt__UtilsKt.getNameWithoutExtension(new File(str2)) + "_transcode.mp4").getAbsolutePath() : str;
                    File file2 = new File(absolutePath);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    file2.createNewFile();
                    Intrinsics.checkNotNull(absolutePath);
                    arrayList.add(new TranscodeJob(str2, absolutePath));
                }
                VideoProcessor videoProcessor = VideoProcessor.INSTANCE;
                c230441.label = 1;
                objProcessVideos = videoProcessor.processVideos(arrayList, function2, c230441);
                if (objProcessVideos == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objProcessVideos);
            }
            return (List) objProcessVideos;
        } catch (Exception unused) {
            Log.d("VideoUtil", "transcodeVideo: create file failed");
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @Nullable
    public final VideoInfo getVideoInfo(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return VideoProcessor.INSTANCE.getVideoInfo(path);
    }
}
