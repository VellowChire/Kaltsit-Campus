package com.tmall.common.community;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.util.Log;
import com.didi.drouter.api.DRouter;
import com.p1574uc.webview.export.media.CommandID;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.MD5Utils;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.UserCookieKV;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.p1590io.CloseableKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MediaPlayer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u0000 %2\u00020\u0001:\u0002%&B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0015\u001a\u00020\u000bJ\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u0004J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000eH\u0002J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0006\u0010\u001b\u001a\u00020\u000bJ\u0006\u0010\u001c\u001a\u00020\u000bJ\u000e\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0013J\u0010\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\tJ\u000e\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, m86443d2 = {"Lcom/tmall/common/community/MediaPlayer;", "", "()V", "isPlaying", "", "isPrepared", "mediaPlayer", "Landroid/media/MediaPlayer;", "playbackListener", "Lcom/tmall/common/community/MediaPlayer$PlaybackListener;", "checkAndNotifyVolumeStatus", "", "downloadAndPlay", "url", "", "downloadAudioFile", "destFile", "Ljava/io/File;", CommandID.getCurrentPosition, "", "getDuration", "pause", "playAudio", "filePath", "useCache", "playLocalAudio", "playNetworkAudio", "release", "resume", CommandID.seekTo, "position", "setPlaybackListener", "listener", "setSpeed", "speed", "", DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX, "Companion", "PlaybackListener", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMediaPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaPlayer.kt\ncom/tmall/common/community/MediaPlayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,619:1\n1#2:620\n29#3:621\n*S KotlinDebug\n*F\n+ 1 MediaPlayer.kt\ncom/tmall/common/community/MediaPlayer\n*L\n464#1:621\n*E\n"})
public final class MediaPlayer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<MediaPlayer> instance$delegate = LazyKt__LazyJVMKt.lazy(new Function0<MediaPlayer>() { // from class: com.tmall.common.community.MediaPlayer$Companion$instance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MediaPlayer invoke() {
            return new MediaPlayer(null);
        }
    });
    public boolean isPlaying;
    public boolean isPrepared;

    @Nullable
    public android.media.MediaPlayer mediaPlayer;

    @Nullable
    public PlaybackListener playbackListener;

    /* JADX INFO: compiled from: MediaPlayer.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, m86443d2 = {"Lcom/tmall/common/community/MediaPlayer$PlaybackListener;", "", "onPlaybackComplete", "", "onPlaybackError", "error", "", "onPlaybackPause", "onPlaybackResume", "onPlaybackStart", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface PlaybackListener {
        void onPlaybackComplete();

        void onPlaybackError(@NotNull String error);

        void onPlaybackPause();

        void onPlaybackResume();

        void onPlaybackStart();
    }

    public /* synthetic */ MediaPlayer(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MediaPlayer() {
    }

    /* JADX INFO: compiled from: MediaPlayer.kt */
    @Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/common/community/MediaPlayer$Companion;", "", "()V", "AUDIO_CACHE_DIR", "", "MAX_CACHE_SIZE", "", MUSConfig.INSTANCE, "Lcom/tmall/common/community/MediaPlayer;", "getInstance", "()Lcom/tmall/common/community/MediaPlayer;", "instance$delegate", "Lkotlin/Lazy;", "cleanCacheIfNeeded", "", "getAudioCacheDir", "Ljava/io/File;", "getAudioDuration", "", "filePath", "getCacheFileName", "url", "getCacheFilePath", "isAudioCached", "", "validateWavFile", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nMediaPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaPlayer.kt\ncom/tmall/common/community/MediaPlayer$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,619:1\n1#2:620\n6442#3:621\n*S KotlinDebug\n*F\n+ 1 MediaPlayer.kt\ncom/tmall/common/community/MediaPlayer$Companion\n*L\n98#1:621\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final MediaPlayer getInstance() {
            return (MediaPlayer) MediaPlayer.instance$delegate.getValue();
        }

        public final File getAudioCacheDir() {
            File file = new File(AppInfo.getAppContext().getCacheDir(), "audio_cache");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }

        public final String getCacheFileName(String url) {
            return MD5Utils.INSTANCE.md5(url) + '.' + StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.substringAfterLast(url, ".", "mp3"), "?", (String) null, 2, (Object) null);
        }

        @NotNull
        public final File getCacheFilePath(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new File(getAudioCacheDir(), getCacheFileName(url));
        }

        public final boolean isAudioCached(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            File cacheFilePath = getCacheFilePath(url);
            return cacheFilePath.exists() && cacheFilePath.length() > 0;
        }

        public final void cleanCacheIfNeeded() {
            try {
                File[] fileArrListFiles = getAudioCacheDir().listFiles();
                if (fileArrListFiles == null) {
                    return;
                }
                long length = 0;
                for (File file : fileArrListFiles) {
                    length += file.length();
                }
                if (length > 104857600) {
                    for (File file2 : ArraysKt___ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.tmall.common.community.MediaPlayer$Companion$cleanCacheIfNeeded$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((File) t).lastModified()), Long.valueOf(((File) t2).lastModified()));
                        }
                    })) {
                        if (length <= 8.388608E7d) {
                            return;
                        }
                        length -= file2.length();
                        file2.delete();
                    }
                }
            } catch (Exception e) {
                Log.e("MediaPlayer", "cleanCache: 清理缓存失败 " + e.getMessage());
            }
        }

        @NotNull
        public final String validateWavFile(@NotNull String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            try {
                File file = new File(filePath);
                if (!file.exists()) {
                    return "文件不存在";
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArrCopyOf = new byte[44];
                    int i = fileInputStream.read(bArrCopyOf);
                    if (i < 44) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i);
                        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    }
                    CloseableKt.closeFinally(fileInputStream, null);
                    if (bArrCopyOf.length < 44) {
                        return "文件太小，不是有效的WAV文件";
                    }
                    Charset charset = Charsets.UTF_8;
                    String str = new String(bArrCopyOf, 0, 4, charset);
                    if (!Intrinsics.areEqual(str, "RIFF")) {
                        return "缺少RIFF标识，实际: " + str;
                    }
                    String str2 = new String(bArrCopyOf, 8, 4, charset);
                    if (!Intrinsics.areEqual(str2, "WAVE")) {
                        return "缺少WAVE标识，实际: " + str2;
                    }
                    String str3 = new String(bArrCopyOf, 12, 4, charset);
                    if (!Intrinsics.areEqual(str3, "fmt ")) {
                        return "缺少fmt标识，实际: " + str3;
                    }
                    String str4 = new String(bArrCopyOf, 36, 4, charset);
                    if (!Intrinsics.areEqual(str4, "data")) {
                        return "缺少data标识，实际: " + str4;
                    }
                    int i2 = ((bArrCopyOf[7] & 255) << 24) | ((bArrCopyOf[6] & 255) << 16) | ((bArrCopyOf[5] & 255) << 8) | (bArrCopyOf[4] & 255);
                    int i3 = ((bArrCopyOf[43] & 255) << 24) | ((bArrCopyOf[42] & 255) << 16) | ((bArrCopyOf[41] & 255) << 8) | (bArrCopyOf[40] & 255);
                    return "WAV文件头验证通过 - 文件大小: " + ((int) file.length()) + "bytes, 头部记录大小: " + (i2 + 8) + "bytes, 数据大小: " + i3 + "bytes";
                } finally {
                }
            } catch (Exception e) {
                return "验证WAV文件头异常: " + e.getMessage();
            }
        }

        public final int getAudioDuration(@NotNull String filePath) {
            StringBuilder sb;
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            android.media.MediaPlayer mediaPlayer = null;
            try {
                try {
                    File file = new File(filePath);
                    if (!file.exists()) {
                        Log.e("MediaPlayer", "getAudioDuration: 文件不存在: " + filePath);
                        return -1;
                    }
                    Log.d("MediaPlayer", "getAudioDuration: 开始获取音频时长, 文件: " + filePath + ", 文件大小: " + file.length() + " bytes");
                    String strValidateWavFile = validateWavFile(filePath);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("getAudioDuration: WAV文件验证结果: ");
                    sb2.append(strValidateWavFile);
                    Log.d("MediaPlayer", sb2.toString());
                    android.media.MediaPlayer mediaPlayer2 = new android.media.MediaPlayer();
                    mediaPlayer2.setDataSource(filePath);
                    mediaPlayer2.prepare();
                    try {
                        int duration = mediaPlayer2.getDuration();
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(((double) duration) / 1000.0d);
                        Log.d("MediaPlayer", "getAudioDuration: 获取到音频时长: " + duration + "ms (" + iRoundToInt + "秒)");
                        try {
                            mediaPlayer2.release();
                        } catch (Exception e) {
                            Log.e("MediaPlayer", "getAudioDuration: 释放MediaPlayer失败: " + e.getMessage());
                        }
                        return iRoundToInt;
                    } catch (IOException e2) {
                        e = e2;
                        mediaPlayer = mediaPlayer2;
                        Log.e("MediaPlayer", "getAudioDuration: IOException: " + e.getMessage());
                        if (mediaPlayer == null) {
                            return -1;
                        }
                        try {
                            mediaPlayer.release();
                            return -1;
                        } catch (Exception e3) {
                            e = e3;
                            sb = new StringBuilder();
                            sb.append("getAudioDuration: 释放MediaPlayer失败: ");
                            sb.append(e.getMessage());
                            Log.e("MediaPlayer", sb.toString());
                            return -1;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        mediaPlayer = mediaPlayer2;
                        Log.e("MediaPlayer", "getAudioDuration: Exception: " + e.getMessage());
                        if (mediaPlayer == null) {
                            return -1;
                        }
                        try {
                            mediaPlayer.release();
                            return -1;
                        } catch (Exception e5) {
                            e = e5;
                            sb = new StringBuilder();
                            sb.append("getAudioDuration: 释放MediaPlayer失败: ");
                            sb.append(e.getMessage());
                            Log.e("MediaPlayer", sb.toString());
                            return -1;
                        }
                    } catch (Throwable th) {
                        th = th;
                        mediaPlayer = mediaPlayer2;
                        if (mediaPlayer != null) {
                            try {
                                mediaPlayer.release();
                            } catch (Exception e6) {
                                Log.e("MediaPlayer", "getAudioDuration: 释放MediaPlayer失败: " + e6.getMessage());
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e7) {
                e = e7;
            } catch (Exception e8) {
                e = e8;
            }
        }
    }

    public final void setPlaybackListener(@Nullable PlaybackListener listener) {
        PlaybackListener playbackListener = this.playbackListener;
        if (listener != playbackListener && this.isPlaying && playbackListener != null) {
            try {
                playbackListener.onPlaybackComplete();
            } catch (Exception unused) {
            }
        }
        this.playbackListener = listener;
    }

    public static /* synthetic */ boolean playAudio$default(MediaPlayer mediaPlayer, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return mediaPlayer.playAudio(str, z);
    }

    public final boolean playAudio(@NotNull String filePath, boolean useCache) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            if (StringsKt__StringsJVMKt.startsWith$default(filePath, "http", false, 2, null)) {
                if (useCache) {
                    Companion companion = INSTANCE;
                    if (companion.isAudioCached(filePath)) {
                        String absolutePath = companion.getCacheFilePath(filePath).getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        return playLocalAudio(absolutePath);
                    }
                }
                if (useCache) {
                    downloadAndPlay(filePath);
                    return true;
                }
                return playNetworkAudio(filePath);
            }
            if (!new File(filePath).exists()) {
                String str = "音频文件不存在: " + filePath;
                PlaybackListener playbackListener = this.playbackListener;
                if (playbackListener != null) {
                    playbackListener.onPlaybackError(str);
                }
                return false;
            }
            return playLocalAudio(filePath);
        } catch (IOException e) {
            String str2 = "播放音频文件失败: " + e.getMessage();
            PlaybackListener playbackListener2 = this.playbackListener;
            if (playbackListener2 != null) {
                playbackListener2.onPlaybackError(str2);
            }
            return false;
        } catch (Exception e2) {
            String str3 = "播放音频时发生未知错误: " + e2.getMessage();
            PlaybackListener playbackListener3 = this.playbackListener;
            if (playbackListener3 != null) {
                playbackListener3.onPlaybackError(str3);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.tmall.common.community.MediaPlayer$downloadAndPlay$1 */
    /* JADX INFO: compiled from: MediaPlayer.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.MediaPlayer$downloadAndPlay$1", m86453f = "MediaPlayer.kt", m86454i = {}, m86455l = {315, 322, com.bykv.p828vk.component.ttvideo.player.MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_PROBESIZE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C231041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;
        final /* synthetic */ MediaPlayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C231041(String str, MediaPlayer mediaPlayer, Continuation<? super C231041> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = mediaPlayer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C231041(this.$url, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C231041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Companion companion = MediaPlayer.INSTANCE;
                    File cacheFilePath = companion.getCacheFilePath(this.$url);
                    File file = new File(cacheFilePath.getParent(), cacheFilePath.getName() + ".tmp");
                    companion.cleanCacheIfNeeded();
                    if (this.this$0.downloadAudioFile(this.$url, file) && file.exists() && file.length() > 0) {
                        if (cacheFilePath.exists()) {
                            cacheFilePath.delete();
                        }
                        file.renameTo(cacheFilePath);
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, cacheFilePath, null);
                        this.label = 1;
                        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        file.delete();
                        Log.w("MediaPlayer", "downloadAndPlay: 下载失败，回退到流式播放");
                        MainCoroutineDispatcher main2 = Dispatchers.getMain();
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$url, null);
                        this.label = 2;
                        if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1 && i != 2 && i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                Log.e("MediaPlayer", "downloadAndPlay: 异常 " + e.getMessage());
                MainCoroutineDispatcher main3 = Dispatchers.getMain();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, this.$url, null);
                this.label = 3;
                if (BuildersKt.withContext(main3, anonymousClass3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.common.community.MediaPlayer$downloadAndPlay$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MediaPlayer.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.common.community.MediaPlayer$downloadAndPlay$1$1", m86453f = "MediaPlayer.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ File $cacheFile;
            int label;
            final /* synthetic */ MediaPlayer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MediaPlayer mediaPlayer, File file, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = mediaPlayer;
                this.$cacheFile = file;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$cacheFile, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MediaPlayer mediaPlayer = this.this$0;
                String absolutePath = this.$cacheFile.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                return Boxing.boxBoolean(mediaPlayer.playLocalAudio(absolutePath));
            }
        }

        /* JADX INFO: renamed from: com.tmall.common.community.MediaPlayer$downloadAndPlay$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: MediaPlayer.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.common.community.MediaPlayer$downloadAndPlay$1$2", m86453f = "MediaPlayer.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ String $url;
            int label;
            final /* synthetic */ MediaPlayer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(MediaPlayer mediaPlayer, String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = mediaPlayer;
                this.$url = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$url, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(this.this$0.playNetworkAudio(this.$url));
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.tmall.common.community.MediaPlayer$downloadAndPlay$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: MediaPlayer.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.common.community.MediaPlayer$downloadAndPlay$1$3", m86453f = "MediaPlayer.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ String $url;
            int label;
            final /* synthetic */ MediaPlayer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(MediaPlayer mediaPlayer, String str, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = mediaPlayer;
                this.$url = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$url, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(this.this$0.playNetworkAudio(this.$url));
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void downloadAndPlay(String url) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C231041(url, this, null), 3, null);
    }

    public final boolean downloadAudioFile(String url, File destFile) throws Throwable {
        String uIDSync;
        String cookie;
        HttpURLConnection httpURLConnection;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                IUserCenter iUserCenter = (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
                if (iUserCenter == null || (uIDSync = iUserCenter.getUIDSync()) == null) {
                    uIDSync = "";
                }
                cookie = UserCookieKV.INSTANCE.getCookie(uIDSync);
                URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("Cookie", "dd_sid=" + cookie);
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() != 200) {
                Log.e("MediaPlayer", "downloadAudioFile: HTTP错误 " + httpURLConnection.getResponseCode());
                httpURLConnection.disconnect();
                return false;
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                fileOutputStream = new FileOutputStream(destFile);
                try {
                    bArr = new byte[8192];
                } finally {
                }
            } finally {
            }
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileOutputStream.flush();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, null);
                    CloseableKt.closeFinally(inputStream, null);
                    httpURLConnection.disconnect();
                    return true;
                }
            }
        } catch (Exception e2) {
            httpURLConnection2 = httpURLConnection;
            e = e2;
            Log.e("MediaPlayer", "downloadAudioFile: 下载异常 " + e.getMessage());
            if (httpURLConnection2 == null) {
                return false;
            }
            httpURLConnection2.disconnect();
            return false;
        } catch (Throwable th2) {
            httpURLConnection2 = httpURLConnection;
            th = th2;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    public final boolean playLocalAudio(String filePath) throws IOException {
        if (this.isPlaying) {
            stop();
        }
        release();
        android.media.MediaPlayer mediaPlayer = new android.media.MediaPlayer();
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.tmall.common.community.MediaPlayer$$ExternalSyntheticLambda0
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(android.media.MediaPlayer mediaPlayer2) {
                MediaPlayer.playLocalAudio$lambda$6$lambda$3(this.f$0, mediaPlayer2);
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.tmall.common.community.MediaPlayer$$ExternalSyntheticLambda1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(android.media.MediaPlayer mediaPlayer2) {
                MediaPlayer.playLocalAudio$lambda$6$lambda$4(this.f$0, mediaPlayer2);
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.tmall.common.community.MediaPlayer$$ExternalSyntheticLambda2
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(android.media.MediaPlayer mediaPlayer2, int i, int i2) {
                return MediaPlayer.playLocalAudio$lambda$6$lambda$5(this.f$0, mediaPlayer2, i, i2);
            }
        });
        this.mediaPlayer = mediaPlayer;
        mediaPlayer.setDataSource(filePath);
        android.media.MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 == null) {
            return true;
        }
        mediaPlayer2.prepareAsync();
        return true;
    }

    public static final void playLocalAudio$lambda$6$lambda$3(MediaPlayer this$0, android.media.MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.isPrepared = true;
        this$0.checkAndNotifyVolumeStatus();
        mediaPlayer.start();
        this$0.isPlaying = true;
        PlaybackListener playbackListener = this$0.playbackListener;
        if (playbackListener != null) {
            playbackListener.onPlaybackStart();
        }
    }

    public static final void playLocalAudio$lambda$6$lambda$4(MediaPlayer this$0, android.media.MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.isPlaying = false;
        this$0.isPrepared = false;
        PlaybackListener playbackListener = this$0.playbackListener;
        if (playbackListener != null) {
            playbackListener.onPlaybackComplete();
        }
    }

    public static final boolean playLocalAudio$lambda$6$lambda$5(MediaPlayer this$0, android.media.MediaPlayer mediaPlayer, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = "播放错误: what=" + i + ", extra=" + i2;
        this$0.isPlaying = false;
        this$0.isPrepared = false;
        PlaybackListener playbackListener = this$0.playbackListener;
        if (playbackListener == null) {
            return true;
        }
        playbackListener.onPlaybackError(str);
        return true;
    }

    public final boolean playNetworkAudio(String url) throws IOException {
        String uIDSync;
        if (this.isPlaying) {
            stop();
        }
        release();
        android.media.MediaPlayer mediaPlayer = new android.media.MediaPlayer();
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.tmall.common.community.MediaPlayer$$ExternalSyntheticLambda3
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(android.media.MediaPlayer mediaPlayer2) {
                MediaPlayer.playNetworkAudio$lambda$10$lambda$7(this.f$0, mediaPlayer2);
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.tmall.common.community.MediaPlayer$$ExternalSyntheticLambda4
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(android.media.MediaPlayer mediaPlayer2) {
                MediaPlayer.playNetworkAudio$lambda$10$lambda$8(this.f$0, mediaPlayer2);
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.tmall.common.community.MediaPlayer$$ExternalSyntheticLambda5
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(android.media.MediaPlayer mediaPlayer2, int i, int i2) {
                return MediaPlayer.playNetworkAudio$lambda$10$lambda$9(this.f$0, mediaPlayer2, i, i2);
            }
        });
        this.mediaPlayer = mediaPlayer;
        IUserCenter iUserCenter = (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
        if (iUserCenter == null || (uIDSync = iUserCenter.getUIDSync()) == null) {
            uIDSync = "";
        }
        String cookie = UserCookieKV.INSTANCE.getCookie(uIDSync);
        HashMap map = new HashMap();
        map.put("Cookie", "dd_sid=" + cookie);
        android.media.MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 != null) {
            Context appContext = AppInfo.getAppContext();
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            mediaPlayer2.setDataSource(appContext, uri, map);
        }
        android.media.MediaPlayer mediaPlayer3 = this.mediaPlayer;
        if (mediaPlayer3 == null) {
            return true;
        }
        mediaPlayer3.prepareAsync();
        return true;
    }

    public static final void playNetworkAudio$lambda$10$lambda$7(MediaPlayer this$0, android.media.MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.isPrepared = true;
        this$0.checkAndNotifyVolumeStatus();
        mediaPlayer.start();
        this$0.isPlaying = true;
        PlaybackListener playbackListener = this$0.playbackListener;
        if (playbackListener != null) {
            playbackListener.onPlaybackStart();
        }
    }

    public static final void playNetworkAudio$lambda$10$lambda$8(MediaPlayer this$0, android.media.MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.isPlaying = false;
        this$0.isPrepared = false;
        PlaybackListener playbackListener = this$0.playbackListener;
        if (playbackListener != null) {
            playbackListener.onPlaybackComplete();
        }
    }

    public static final boolean playNetworkAudio$lambda$10$lambda$9(MediaPlayer this$0, android.media.MediaPlayer mediaPlayer, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = "播放错误: what=" + i + ", extra=" + i2;
        this$0.isPlaying = false;
        this$0.isPrepared = false;
        PlaybackListener playbackListener = this$0.playbackListener;
        if (playbackListener == null) {
            return true;
        }
        playbackListener.onPlaybackError(str);
        return true;
    }

    public final void pause() {
        android.media.MediaPlayer mediaPlayer;
        try {
            if (this.isPlaying && this.isPrepared && (mediaPlayer = this.mediaPlayer) != null && mediaPlayer.isPlaying()) {
                android.media.MediaPlayer mediaPlayer2 = this.mediaPlayer;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.pause();
                }
                this.isPlaying = false;
                PlaybackListener playbackListener = this.playbackListener;
                if (playbackListener != null) {
                    playbackListener.onPlaybackPause();
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void resume() {
        android.media.MediaPlayer mediaPlayer;
        try {
            if (this.isPlaying || !this.isPrepared || (mediaPlayer = this.mediaPlayer) == null) {
                return;
            }
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
            this.isPlaying = true;
            PlaybackListener playbackListener = this.playbackListener;
            if (playbackListener != null) {
                playbackListener.onPlaybackResume();
            }
        } catch (Exception unused) {
        }
    }

    public final void stop() {
        try {
            android.media.MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                if (this.isPlaying && mediaPlayer != null) {
                    mediaPlayer.stop();
                }
                this.isPlaying = false;
                this.isPrepared = false;
            }
        } catch (Exception unused) {
        }
    }

    public final void release() {
        try {
            android.media.MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                if (this.isPlaying) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            }
            this.mediaPlayer = null;
            this.isPlaying = false;
            this.isPrepared = false;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: isPlaying, reason: from getter */
    public final boolean getIsPlaying() {
        return this.isPlaying;
    }

    public final int getCurrentPosition() {
        android.media.MediaPlayer mediaPlayer;
        try {
            if (!this.isPrepared || (mediaPlayer = this.mediaPlayer) == null || mediaPlayer == null) {
                return 0;
            }
            return mediaPlayer.getCurrentPosition();
        } catch (Exception unused) {
            return 0;
        }
    }

    public final int getDuration() {
        android.media.MediaPlayer mediaPlayer;
        try {
            if (!this.isPrepared || (mediaPlayer = this.mediaPlayer) == null || mediaPlayer == null) {
                return 0;
            }
            return mediaPlayer.getDuration();
        } catch (Exception unused) {
            return 0;
        }
    }

    public final void setSpeed(float speed) {
        android.media.MediaPlayer mediaPlayer;
        PlaybackParams playbackParams;
        try {
            if (!this.isPrepared || (mediaPlayer = this.mediaPlayer) == null) {
                return;
            }
            PlaybackParams speed2 = (mediaPlayer == null || (playbackParams = mediaPlayer.getPlaybackParams()) == null) ? null : playbackParams.setSpeed(speed);
            android.media.MediaPlayer mediaPlayer2 = this.mediaPlayer;
            if (mediaPlayer2 == null || speed2 == null) {
                return;
            }
            mediaPlayer2.setPlaybackParams(speed2);
        } catch (Exception unused) {
        }
    }

    public final void seekTo(int position) {
        android.media.MediaPlayer mediaPlayer;
        try {
            if (!this.isPrepared || (mediaPlayer = this.mediaPlayer) == null || mediaPlayer == null) {
                return;
            }
            mediaPlayer.seekTo(position);
        } catch (Exception unused) {
        }
    }

    public final void checkAndNotifyVolumeStatus() {
        try {
            Object systemService = AppInfo.getAppContext().getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager == null || audioManager.getStreamVolume(3) == 0) {
                ToastUtils.showToast$default(Resource.getString(R$string.audio_too_low), 0, 2, null);
            }
        } catch (Exception unused) {
        }
    }
}
