package com.tmall.campus.asr.player;

import android.media.MediaPlayer;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.tmall.campus.asr.utils.ASRLogger;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MediaPlayer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0017\u0010\rJ\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/asr/player/MediaPlayer;", "", "Lcom/tmall/campus/asr/player/MediaPlayer$PlaybackListener;", "listener", "", "setPlaybackListener", "(Lcom/tmall/campus/asr/player/MediaPlayer$PlaybackListener;)V", "", "filePath", "", "playAudio", "(Ljava/lang/String;)Z", DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX, "()V", "release", "Landroid/media/MediaPlayer;", "mediaPlayer", "Landroid/media/MediaPlayer;", "isPlaying", "Z", "isPrepared", "playbackListener", "Lcom/tmall/campus/asr/player/MediaPlayer$PlaybackListener;", "<init>", "PlaybackListener", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MediaPlayer {
    public boolean isPlaying;
    public boolean isPrepared;

    @Nullable
    public android.media.MediaPlayer mediaPlayer;

    @Nullable
    public PlaybackListener playbackListener;

    /* JADX INFO: compiled from: MediaPlayer.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/asr/player/MediaPlayer$PlaybackListener;", "", "", "onPlaybackStart", "()V", "onPlaybackComplete", "", "error", "onPlaybackError", "(Ljava/lang/String;)V", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public interface PlaybackListener {
        void onPlaybackComplete();

        void onPlaybackError(@NotNull String error);

        void onPlaybackStart();
    }

    public final void setPlaybackListener(@Nullable PlaybackListener listener) {
        this.playbackListener = listener;
    }

    public final boolean playAudio(@NotNull final String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            if (!new File(filePath).exists()) {
                String str = "音频文件不存在: " + filePath;
                ASRLogger.INSTANCE.m78649e(str);
                PlaybackListener playbackListener = this.playbackListener;
                if (playbackListener != null) {
                    playbackListener.onPlaybackError(str);
                }
                return false;
            }
            if (this.isPlaying) {
                stop();
            }
            release();
            android.media.MediaPlayer mediaPlayer = new android.media.MediaPlayer();
            mediaPlayer.setDataSource(filePath);
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.tmall.campus.asr.player.MediaPlayer$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(android.media.MediaPlayer mediaPlayer2) {
                    MediaPlayer.playAudio$lambda$3$lambda$0(this.f$0, filePath, mediaPlayer2);
                }
            });
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.tmall.campus.asr.player.MediaPlayer$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(android.media.MediaPlayer mediaPlayer2) {
                    MediaPlayer.playAudio$lambda$3$lambda$1(this.f$0, filePath, mediaPlayer2);
                }
            });
            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.tmall.campus.asr.player.MediaPlayer$$ExternalSyntheticLambda2
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(android.media.MediaPlayer mediaPlayer2, int i, int i2) {
                    return MediaPlayer.playAudio$lambda$3$lambda$2(this.f$0, mediaPlayer2, i, i2);
                }
            });
            mediaPlayer.prepareAsync();
            this.mediaPlayer = mediaPlayer;
            return true;
        } catch (IOException e) {
            String str2 = "播放音频文件失败: " + e.getMessage();
            ASRLogger.INSTANCE.m78649e(str2);
            PlaybackListener playbackListener2 = this.playbackListener;
            if (playbackListener2 != null) {
                playbackListener2.onPlaybackError(str2);
            }
            return false;
        } catch (Exception e2) {
            String str3 = "播放音频时发生未知错误: " + e2.getMessage();
            ASRLogger.INSTANCE.m78649e(str3);
            PlaybackListener playbackListener3 = this.playbackListener;
            if (playbackListener3 != null) {
                playbackListener3.onPlaybackError(str3);
            }
            return false;
        }
    }

    public static final void playAudio$lambda$3$lambda$0(MediaPlayer this$0, String filePath, android.media.MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(filePath, "$filePath");
        this$0.isPrepared = true;
        mediaPlayer.start();
        this$0.isPlaying = true;
        ASRLogger.INSTANCE.m78648d("开始播放音频: " + filePath);
        PlaybackListener playbackListener = this$0.playbackListener;
        if (playbackListener != null) {
            playbackListener.onPlaybackStart();
        }
    }

    public static final void playAudio$lambda$3$lambda$1(MediaPlayer this$0, String filePath, android.media.MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(filePath, "$filePath");
        this$0.isPlaying = false;
        this$0.isPrepared = false;
        ASRLogger.INSTANCE.m78648d("音频播放完成: " + filePath);
        PlaybackListener playbackListener = this$0.playbackListener;
        if (playbackListener != null) {
            playbackListener.onPlaybackComplete();
        }
    }

    public static final boolean playAudio$lambda$3$lambda$2(MediaPlayer this$0, android.media.MediaPlayer mediaPlayer, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = "播放错误: what=" + i + ", extra=" + i2;
        ASRLogger.INSTANCE.m78649e(str);
        this$0.isPlaying = false;
        this$0.isPrepared = false;
        PlaybackListener playbackListener = this$0.playbackListener;
        if (playbackListener == null) {
            return true;
        }
        playbackListener.onPlaybackError(str);
        return true;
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
                ASRLogger.INSTANCE.m78648d("停止播放");
            }
        } catch (Exception e) {
            ASRLogger.INSTANCE.m78649e("停止播放失败: " + e.getMessage());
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
                ASRLogger.INSTANCE.m78648d("释放MediaPlayer资源");
            }
            this.mediaPlayer = null;
            this.isPlaying = false;
            this.isPrepared = false;
        } catch (Exception e) {
            ASRLogger.INSTANCE.m78649e("释放资源失败: " + e.getMessage());
        }
    }
}
