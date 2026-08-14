package com.tmall.campus.player;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.luck.picture.lib.config.SelectorConfig;
import com.luck.picture.lib.config.SelectorProviders;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnPlayerListener;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VideoPlayerEngine.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0018\u0010\u0016\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/player/VideoPlayerEngine;", "Lcom/luck/picture/lib/engine/VideoPlayerEngine;", "Lcom/tmall/campus/player/VideoPlayerView;", "()V", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/luck/picture/lib/interfaces/OnPlayerListener;", "playerView", "addPlayListener", "", "playerListener", "destroy", "player", "isPlaying", "", "onCreateVideoPlayer", AtomString.ATOM_EXT_context, "Landroid/content/Context;", MessageID.onPause, "onPlayerAttachedToWindow", "onPlayerDetachedFromWindow", "onResume", "onStarPlayer", "media", "Lcom/luck/picture/lib/entity/LocalMedia;", "removePlayListener", "campus_player_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nVideoPlayerEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayerEngine.kt\ncom/tmall/campus/player/VideoPlayerEngine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n1855#2,2:80\n*S KotlinDebug\n*F\n+ 1 VideoPlayerEngine.kt\ncom/tmall/campus/player/VideoPlayerEngine\n*L\n64#1:80,2\n*E\n"})
public final class VideoPlayerEngine implements com.luck.picture.lib.engine.VideoPlayerEngine<VideoPlayerView> {

    @NotNull
    public final CopyOnWriteArrayList<OnPlayerListener> listeners = new CopyOnWriteArrayList<>();

    @Nullable
    public VideoPlayerView playerView;

    @Override // com.luck.picture.lib.engine.VideoPlayerEngine
    @NotNull
    public VideoPlayerView onCreateVideoPlayer(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.video_player_view, (ViewGroup) null);
        return viewInflate instanceof VideoPlayerView ? (VideoPlayerView) viewInflate : new VideoPlayerView(context);
    }

    @Override // com.luck.picture.lib.engine.VideoPlayerEngine
    public void onStarPlayer(@NotNull VideoPlayerView player, @NotNull LocalMedia media) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(media, "media");
        try {
            String availablePath = media.getAvailablePath();
            SelectorConfig selectorConfig = SelectorProviders.getInstance().getSelectorConfig();
            VideoPlayerView.startPlay$default(player, availablePath, selectorConfig.isLoopAutoPlay, selectorConfig.isAutoVideoPlay, false, null, 24, null);
            PlayerTracker.INSTANCE.m78663d("onStarPlayer");
        } catch (Exception e) {
            PlayerTracker.INSTANCE.m78664e("Failed to start player: " + e.getMessage());
        }
    }

    @Override // com.luck.picture.lib.engine.VideoPlayerEngine
    public void onResume(@NotNull VideoPlayerView player) {
        Intrinsics.checkNotNullParameter(player, "player");
        player.resume();
    }

    @Override // com.luck.picture.lib.engine.VideoPlayerEngine
    public void onPause(@NotNull VideoPlayerView player) {
        Intrinsics.checkNotNullParameter(player, "player");
        player.pause();
    }

    @Override // com.luck.picture.lib.engine.VideoPlayerEngine
    public boolean isPlaying(@NotNull VideoPlayerView player) {
        Intrinsics.checkNotNullParameter(player, "player");
        return player.isPlaying();
    }

    @Override // com.luck.picture.lib.engine.VideoPlayerEngine
    public void addPlayListener(@NotNull OnPlayerListener playerListener) {
        Intrinsics.checkNotNullParameter(playerListener, "playerListener");
        if (this.listeners.contains(playerListener)) {
            return;
        }
        this.listeners.add(playerListener);
    }

    @Override // com.luck.picture.lib.engine.VideoPlayerEngine
    public void removePlayListener(@Nullable OnPlayerListener playerListener) {
        if (playerListener != null) {
            this.listeners.remove(playerListener);
        } else {
            this.listeners.clear();
        }
    }

    @Override // com.luck.picture.lib.engine.VideoPlayerEngine
    public void onPlayerAttachedToWindow(@NotNull VideoPlayerView player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.playerView = player;
        for (OnPlayerListener onPlayerListener : this.listeners) {
            Intrinsics.checkNotNull(onPlayerListener);
            player.addPlayListener(onPlayerListener);
        }
        PlayerTracker.INSTANCE.m78663d("onPlayerAttachedToWindow");
    }

    @Override // com.luck.picture.lib.engine.VideoPlayerEngine
    public void onPlayerDetachedFromWindow(@NotNull VideoPlayerView player) {
        Intrinsics.checkNotNullParameter(player, "player");
        player.pause();
        player.detach();
        PlayerTracker.INSTANCE.m78663d("onPlayerDetachedFromWindow");
    }

    @Override // com.luck.picture.lib.engine.VideoPlayerEngine
    public void destroy(@NotNull VideoPlayerView player) {
        Intrinsics.checkNotNullParameter(player, "player");
        player.release();
    }
}
