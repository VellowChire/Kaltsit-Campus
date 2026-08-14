package com.kwad.sdk.core.response.model;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class VideoPlayerStatus extends C15131a implements Serializable {
    private static final long serialVersionUID = -9021213312245598171L;
    public int mVideoPlayerBehavior = 1;
    public int mVideoPlayerType;

    public void setVideoPlayerType(int i) {
        this.mVideoPlayerType = i;
    }

    public void setVideoPlayerBehavior(int i) {
        this.mVideoPlayerBehavior = i;
    }
}
