package com.tmall.campus.player;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.p834ui.StyledPlayerView;
import com.luck.picture.lib.interfaces.OnPlayerListener;
import com.p1574uc.webview.export.media.CommandID;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.player.ExoPlayerPool;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: VideoPlayerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010*\u0001\u0012\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0016J\u0006\u0010\u001c\u001a\u00020\u0019J\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u0004\u0018\u00010\fJ\u0006\u0010 \u001a\u00020\u001eJ\b\u0010!\u001a\u00020\u0019H\u0002J\u0006\u0010\"\u001a\u00020\u0010J\u0006\u0010#\u001a\u00020\u0019J\u0006\u0010$\u001a\u00020\u0019J\u0010\u0010%\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010&J\u0006\u0010'\u001a\u00020\u0019J\u000e\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u001eJ\u000e\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0010J\u0006\u0010,\u001a\u00020\u0019J\u000e\u0010-\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\u0010J\u000e\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u0010J@\u00101\u001a\u00020\u00192\b\u00102\u001a\u0004\u0018\u00010\f2\b\b\u0002\u00103\u001a\u00020\u00102\b\b\u0002\u00104\u001a\u00020\u00102\b\b\u0002\u00105\u001a\u00020\u00102\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, m86443d2 = {"Lcom/tmall/campus/player/VideoPlayerView;", "Lcom/google/android/exoplayer2/ui/StyledPlayerView;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "currentUrl", "", "exoPlayer", "Lcom/google/android/exoplayer2/ExoPlayer;", "isInit", "", "listener", "com/tmall/campus/player/VideoPlayerView$listener$1", "Lcom/tmall/campus/player/VideoPlayerView$listener$1;", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/luck/picture/lib/interfaces/OnPlayerListener;", "onFirstFrameReady", "Lkotlin/Function0;", "", "addPlayListener", "playerListener", "detach", CommandID.getCurrentPosition, "", "getCurrentUrl", "getDuration", "init", "isPlaying", "pause", "release", "removePlayListener", "Lcom/tmall/campus/player/OnPlayStateListener;", "resume", CommandID.seekTo, "positionMs", "setAutoPlay", "autoPlay", "setCenterCropMode", "setLooping", "looping", "setSoundEnabled", "enabled", "startPlay", FileProvider.ATTR_PATH, "isLooping", "isAutoPlay", "enableSound", "campus_player_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nVideoPlayerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayerView.kt\ncom/tmall/campus/player/VideoPlayerView\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,253:1\n29#2:254\n1855#3,2:255\n*S KotlinDebug\n*F\n+ 1 VideoPlayerView.kt\ncom/tmall/campus/player/VideoPlayerView\n*L\n149#1:254\n163#1:255,2\n*E\n"})
public final class VideoPlayerView extends StyledPlayerView {

    @Nullable
    public String currentUrl;

    @Nullable
    public ExoPlayer exoPlayer;
    public boolean isInit;

    @NotNull
    public final VideoPlayerView$listener$1 listener;

    @NotNull
    public final CopyOnWriteArrayList<OnPlayerListener> listeners;

    @Nullable
    public Function0<Unit> onFirstFrameReady;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.tmall.campus.player.VideoPlayerView$listener$1] */
    public VideoPlayerView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.listeners = new CopyOnWriteArrayList<>();
        this.listener = new Player.Listener() { // from class: com.tmall.campus.player.VideoPlayerView$listener$1
            @Override // com.google.android.exoplayer2.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                String str;
                if (playbackState == 1) {
                    str = "ExoPlayer.STATE_IDLE";
                } else if (playbackState == 2) {
                    Context context2 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    CoroutineExtensionsKt.launch$default(context2, Dispatchers.getMain(), (CoroutineStart) null, new VideoPlayerView$listener$1$onPlaybackStateChanged$stateString$1(this.this$0, null), 2, (Object) null);
                    str = "ExoPlayer.STATE_BUFFERING";
                } else if (playbackState == 3) {
                    Iterator it = this.this$0.listeners.iterator();
                    while (it.hasNext()) {
                        ((OnPlayerListener) it.next()).onPlayerReady();
                    }
                    str = "ExoPlayer.STATE_READY";
                } else if (playbackState != 4) {
                    str = "UNKNOWN_STATE";
                } else {
                    Iterator it2 = this.this$0.listeners.iterator();
                    while (it2.hasNext()) {
                        ((OnPlayerListener) it2.next()).onPlayerEnd();
                    }
                    str = "ExoPlayer.STATE_ENDED";
                }
                PlayerTracker.INSTANCE.m78663d("changed state to " + str);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public void onPlayerError(@NotNull PlaybackException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Iterator it = this.this$0.listeners.iterator();
                while (it.hasNext()) {
                    ((OnPlayerListener) it.next()).onPlayerError();
                }
                PlayerTracker.INSTANCE.m78664e("ExoPlayer error: " + error.getCause());
                error.printStackTrace();
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public void onIsPlayingChanged(boolean isPlaying) {
                super.onIsPlayingChanged(isPlaying);
                for (OnPlayerListener onPlayerListener : this.this$0.listeners) {
                    OnPlayStateListener onPlayStateListener = onPlayerListener instanceof OnPlayStateListener ? (OnPlayStateListener) onPlayerListener : null;
                    if (onPlayStateListener != null) {
                        onPlayStateListener.isPlayChanged(isPlaying);
                    }
                }
                PlayerTracker.INSTANCE.m78663d("changed isPlaying to " + isPlaying);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public void onRenderedFirstFrame() {
                super.onRenderedFirstFrame();
                Function0 function0 = this.this$0.onFirstFrameReady;
                if (function0 != null) {
                    function0.invoke();
                }
                this.this$0.onFirstFrameReady = null;
                for (OnPlayerListener onPlayerListener : this.this$0.listeners) {
                    OnPlayStateListener onPlayStateListener = onPlayerListener instanceof OnPlayStateListener ? (OnPlayStateListener) onPlayerListener : null;
                    if (onPlayStateListener != null) {
                        onPlayStateListener.onRenderedFirstFrame();
                    }
                }
                PlayerTracker.INSTANCE.m78663d("onRenderedFirstFrame");
            }
        };
        init();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.tmall.campus.player.VideoPlayerView$listener$1] */
    public VideoPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.listeners = new CopyOnWriteArrayList<>();
        this.listener = new Player.Listener() { // from class: com.tmall.campus.player.VideoPlayerView$listener$1
            @Override // com.google.android.exoplayer2.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                String str;
                if (playbackState == 1) {
                    str = "ExoPlayer.STATE_IDLE";
                } else if (playbackState == 2) {
                    Context context2 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    CoroutineExtensionsKt.launch$default(context2, Dispatchers.getMain(), (CoroutineStart) null, new VideoPlayerView$listener$1$onPlaybackStateChanged$stateString$1(this.this$0, null), 2, (Object) null);
                    str = "ExoPlayer.STATE_BUFFERING";
                } else if (playbackState == 3) {
                    Iterator it = this.this$0.listeners.iterator();
                    while (it.hasNext()) {
                        ((OnPlayerListener) it.next()).onPlayerReady();
                    }
                    str = "ExoPlayer.STATE_READY";
                } else if (playbackState != 4) {
                    str = "UNKNOWN_STATE";
                } else {
                    Iterator it2 = this.this$0.listeners.iterator();
                    while (it2.hasNext()) {
                        ((OnPlayerListener) it2.next()).onPlayerEnd();
                    }
                    str = "ExoPlayer.STATE_ENDED";
                }
                PlayerTracker.INSTANCE.m78663d("changed state to " + str);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public void onPlayerError(@NotNull PlaybackException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Iterator it = this.this$0.listeners.iterator();
                while (it.hasNext()) {
                    ((OnPlayerListener) it.next()).onPlayerError();
                }
                PlayerTracker.INSTANCE.m78664e("ExoPlayer error: " + error.getCause());
                error.printStackTrace();
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public void onIsPlayingChanged(boolean isPlaying) {
                super.onIsPlayingChanged(isPlaying);
                for (OnPlayerListener onPlayerListener : this.this$0.listeners) {
                    OnPlayStateListener onPlayStateListener = onPlayerListener instanceof OnPlayStateListener ? (OnPlayStateListener) onPlayerListener : null;
                    if (onPlayStateListener != null) {
                        onPlayStateListener.isPlayChanged(isPlaying);
                    }
                }
                PlayerTracker.INSTANCE.m78663d("changed isPlaying to " + isPlaying);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public void onRenderedFirstFrame() {
                super.onRenderedFirstFrame();
                Function0 function0 = this.this$0.onFirstFrameReady;
                if (function0 != null) {
                    function0.invoke();
                }
                this.this$0.onFirstFrameReady = null;
                for (OnPlayerListener onPlayerListener : this.this$0.listeners) {
                    OnPlayStateListener onPlayStateListener = onPlayerListener instanceof OnPlayStateListener ? (OnPlayStateListener) onPlayerListener : null;
                    if (onPlayStateListener != null) {
                        onPlayStateListener.onRenderedFirstFrame();
                    }
                }
                PlayerTracker.INSTANCE.m78663d("onRenderedFirstFrame");
            }
        };
        init();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.tmall.campus.player.VideoPlayerView$listener$1] */
    public VideoPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.listeners = new CopyOnWriteArrayList<>();
        this.listener = new Player.Listener() { // from class: com.tmall.campus.player.VideoPlayerView$listener$1
            @Override // com.google.android.exoplayer2.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                String str;
                if (playbackState == 1) {
                    str = "ExoPlayer.STATE_IDLE";
                } else if (playbackState == 2) {
                    Context context2 = this.this$0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    CoroutineExtensionsKt.launch$default(context2, Dispatchers.getMain(), (CoroutineStart) null, new VideoPlayerView$listener$1$onPlaybackStateChanged$stateString$1(this.this$0, null), 2, (Object) null);
                    str = "ExoPlayer.STATE_BUFFERING";
                } else if (playbackState == 3) {
                    Iterator it = this.this$0.listeners.iterator();
                    while (it.hasNext()) {
                        ((OnPlayerListener) it.next()).onPlayerReady();
                    }
                    str = "ExoPlayer.STATE_READY";
                } else if (playbackState != 4) {
                    str = "UNKNOWN_STATE";
                } else {
                    Iterator it2 = this.this$0.listeners.iterator();
                    while (it2.hasNext()) {
                        ((OnPlayerListener) it2.next()).onPlayerEnd();
                    }
                    str = "ExoPlayer.STATE_ENDED";
                }
                PlayerTracker.INSTANCE.m78663d("changed state to " + str);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public void onPlayerError(@NotNull PlaybackException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Iterator it = this.this$0.listeners.iterator();
                while (it.hasNext()) {
                    ((OnPlayerListener) it.next()).onPlayerError();
                }
                PlayerTracker.INSTANCE.m78664e("ExoPlayer error: " + error.getCause());
                error.printStackTrace();
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public void onIsPlayingChanged(boolean isPlaying) {
                super.onIsPlayingChanged(isPlaying);
                for (OnPlayerListener onPlayerListener : this.this$0.listeners) {
                    OnPlayStateListener onPlayStateListener = onPlayerListener instanceof OnPlayStateListener ? (OnPlayStateListener) onPlayerListener : null;
                    if (onPlayStateListener != null) {
                        onPlayStateListener.isPlayChanged(isPlaying);
                    }
                }
                PlayerTracker.INSTANCE.m78663d("changed isPlaying to " + isPlaying);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public void onRenderedFirstFrame() {
                super.onRenderedFirstFrame();
                Function0 function0 = this.this$0.onFirstFrameReady;
                if (function0 != null) {
                    function0.invoke();
                }
                this.this$0.onFirstFrameReady = null;
                for (OnPlayerListener onPlayerListener : this.this$0.listeners) {
                    OnPlayStateListener onPlayStateListener = onPlayerListener instanceof OnPlayStateListener ? (OnPlayStateListener) onPlayerListener : null;
                    if (onPlayStateListener != null) {
                        onPlayStateListener.onRenderedFirstFrame();
                    }
                }
                PlayerTracker.INSTANCE.m78663d("onRenderedFirstFrame");
            }
        };
        init();
    }

    public final void init() {
        if (this.isInit) {
            return;
        }
        this.isInit = true;
        setUseController(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void startPlay$default(VideoPlayerView videoPlayerView, String str, boolean z, boolean z2, boolean z3, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        boolean z4 = z;
        boolean z5 = (i & 4) != 0 ? true : z2;
        boolean z6 = (i & 8) != 0 ? true : z3;
        if ((i & 16) != 0) {
            function0 = null;
        }
        videoPlayerView.startPlay(str, z4, z5, z6, function0);
    }

    public final void startPlay(@Nullable String path, boolean isLooping, boolean isAutoPlay, boolean enableSound, @Nullable Function0<Unit> onFirstFrameReady) {
        Uri uriFromFile;
        if (path == null || StringsKt__StringsJVMKt.isBlank(path)) {
            return;
        }
        try {
            setPlayer(null);
            this.currentUrl = path;
            ExoPlayerPool exoPlayerPool = ExoPlayerPool.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ExoPlayerPool.PooledPlayer player = exoPlayerPool.getPlayer(context, path);
            ExoPlayer player2 = player.getPlayer();
            this.exoPlayer = player2;
            if (player2 != null) {
                player2.addListener(this.listener);
            }
            setAutoPlay(isAutoPlay);
            setLooping(isLooping);
            setSoundEnabled(enableSound);
            setPlayer(this.exoPlayer);
            if (Intrinsics.areEqual(player.getUrl(), path)) {
                ExoPlayer exoPlayer = this.exoPlayer;
                if (exoPlayer == null || !exoPlayer.isPlaying()) {
                    seekTo(getCurrentPosition());
                }
                ExoPlayer exoPlayer2 = this.exoPlayer;
                if (exoPlayer2 != null) {
                    exoPlayer2.play();
                }
                if (onFirstFrameReady != null) {
                    onFirstFrameReady.invoke();
                    return;
                }
                return;
            }
            this.onFirstFrameReady = onFirstFrameReady;
            player.setUrl(path);
            if (!StringsKt__StringsJVMKt.startsWith$default(path, "/", false, 2, null)) {
                uriFromFile = Uri.parse(path);
                Intrinsics.checkNotNullExpressionValue(uriFromFile, "parse(this)");
            } else {
                uriFromFile = Uri.fromFile(new File(path));
            }
            ExoPlayer exoPlayer3 = this.exoPlayer;
            if (exoPlayer3 != null) {
                exoPlayer3.stop();
            }
            ExoPlayer exoPlayer4 = this.exoPlayer;
            if (exoPlayer4 != null) {
                exoPlayer4.clearMediaItems();
            }
            MediaItem mediaItemBuild = new MediaItem.Builder().setUri(uriFromFile).build();
            Intrinsics.checkNotNullExpressionValue(mediaItemBuild, "build(...)");
            ExoPlayer exoPlayer5 = this.exoPlayer;
            if (exoPlayer5 != null) {
                exoPlayer5.setMediaItem(mediaItemBuild);
            }
            ExoPlayer exoPlayer6 = this.exoPlayer;
            if (exoPlayer6 != null) {
                exoPlayer6.prepare();
            }
            ExoPlayer exoPlayer7 = this.exoPlayer;
            if (exoPlayer7 != null) {
                exoPlayer7.play();
            }
        } catch (Exception e) {
            PlayerTracker.INSTANCE.m78664e("Failed to start video: " + e.getMessage());
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((OnPlayerListener) it.next()).onPlayerError();
            }
        }
    }

    public final void detach() {
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.removeListener(this.listener);
        }
        setPlayer(null);
    }

    public final void release() {
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
        ExoPlayer exoPlayer2 = this.exoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.removeListener(this.listener);
        }
        ExoPlayerPool.INSTANCE.releasePlayerByUrl(this.currentUrl);
        this.exoPlayer = null;
        setPlayer(null);
        this.currentUrl = null;
    }

    public final boolean isPlaying() {
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            return exoPlayer.isPlaying();
        }
        return false;
    }

    public final void resume() {
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.play();
        }
    }

    public final void pause() {
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
    }

    public final void setLooping(boolean looping) {
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer == null) {
            return;
        }
        exoPlayer.setRepeatMode(looping ? 2 : 0);
    }

    public final void setAutoPlay(boolean autoPlay) {
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer == null) {
            return;
        }
        exoPlayer.setPlayWhenReady(autoPlay);
    }

    public final void addPlayListener(@NotNull OnPlayerListener playerListener) {
        Intrinsics.checkNotNullParameter(playerListener, "playerListener");
        if (this.listeners.contains(playerListener)) {
            return;
        }
        this.listeners.add(playerListener);
    }

    public final void removePlayListener(@Nullable OnPlayStateListener playerListener) {
        if (playerListener != null) {
            this.listeners.remove(playerListener);
        } else {
            this.listeners.clear();
        }
    }

    @Nullable
    public final String getCurrentUrl() {
        return this.currentUrl;
    }

    public final long getCurrentPosition() {
        ExoPlayer exoPlayer = this.exoPlayer;
        return Math.max(0L, exoPlayer != null ? exoPlayer.getCurrentPosition() : 0L);
    }

    public final long getDuration() {
        ExoPlayer exoPlayer = this.exoPlayer;
        return Math.max(0L, exoPlayer != null ? exoPlayer.getDuration() : 0L);
    }

    public final void seekTo(long positionMs) {
        long jMax = Math.max(0L, positionMs);
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.seekTo(jMax);
        }
    }

    public final void setSoundEnabled(boolean enabled) {
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer == null) {
            return;
        }
        exoPlayer.setVolume(enabled ? 1.0f : 0.0f);
    }

    public final void setCenterCropMode() {
        setResizeMode(4);
    }
}
