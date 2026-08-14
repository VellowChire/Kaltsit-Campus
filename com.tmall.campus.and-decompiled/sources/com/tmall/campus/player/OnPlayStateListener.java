package com.tmall.campus.player;

import com.luck.picture.lib.interfaces.OnPlayerListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnPlayStateListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/player/OnPlayStateListener;", "Lcom/luck/picture/lib/interfaces/OnPlayerListener;", "isPlayChanged", "", "isPlaying", "", "onRenderedFirstFrame", "campus_player_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface OnPlayStateListener extends OnPlayerListener {
    void isPlayChanged(boolean isPlaying);

    void onRenderedFirstFrame();
}
