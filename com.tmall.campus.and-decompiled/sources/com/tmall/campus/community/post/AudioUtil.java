package com.tmall.campus.community.post;

import android.media.MediaMetadataRetriever;
import android.util.Log;
import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AudioUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/community/post/AudioUtil;", "", "", "filePath", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioInfo;", "getAudioInfo", "(Ljava/lang/String;)Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$AudioInfo;", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AudioUtil {

    @NotNull
    public static final AudioUtil INSTANCE = new AudioUtil();

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0053: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:18:0x0053 */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CustomPostLocalRequest.AudioInfo getAudioInfo(@NotNull String filePath) {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2;
        Integer intOrNull;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        MediaMetadataRetriever mediaMetadataRetriever3 = null;
        try {
            try {
                if (!new File(filePath).exists()) {
                    Log.e("AudioUtil", "getAudioInfo: 文件不存在: " + filePath);
                    return null;
                }
                mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(filePath);
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(12);
                    String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(9);
                    long jLongValue = (strExtractMetadata2 == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strExtractMetadata2)) == null) ? 0L : longOrNull.longValue();
                    String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(20);
                    CustomPostLocalRequest.AudioInfo audioInfo = new CustomPostLocalRequest.AudioInfo(strExtractMetadata, String.valueOf(MathKt__MathJVMKt.roundToInt(jLongValue / 1000.0d)), String.valueOf((strExtractMetadata3 == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strExtractMetadata3)) == null) ? 0 : intOrNull.intValue()));
                    Log.d("AudioUtil", "getAudioInfo: 成功获取音频信息 - " + audioInfo);
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception e) {
                        Log.e("AudioUtil", "getAudioInfo: 释放MediaMetadataRetriever失败: " + e.getMessage());
                    }
                    return audioInfo;
                } catch (Exception e2) {
                    e = e2;
                    Log.e("AudioUtil", "getAudioInfo: 获取音频信息失败: " + e.getMessage());
                    if (mediaMetadataRetriever == null) {
                        return null;
                    }
                    try {
                        mediaMetadataRetriever.release();
                        return null;
                    } catch (Exception e3) {
                        Log.e("AudioUtil", "getAudioInfo: 释放MediaMetadataRetriever失败: " + e3.getMessage());
                        return null;
                    }
                }
            } catch (Throwable th) {
                th = th;
                mediaMetadataRetriever3 = mediaMetadataRetriever2;
                if (mediaMetadataRetriever3 != null) {
                    try {
                        mediaMetadataRetriever3.release();
                    } catch (Exception e4) {
                        Log.e("AudioUtil", "getAudioInfo: 释放MediaMetadataRetriever失败: " + e4.getMessage());
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            mediaMetadataRetriever = null;
        } catch (Throwable th2) {
            th = th2;
            if (mediaMetadataRetriever3 != null) {
            }
            throw th;
        }
    }
}
