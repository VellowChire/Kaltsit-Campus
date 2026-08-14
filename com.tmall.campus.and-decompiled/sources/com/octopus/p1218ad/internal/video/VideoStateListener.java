package com.octopus.p1218ad.internal.video;

import com.octopus.p1218ad.p1232d.p1256b.C17177f;

/* JADX INFO: loaded from: classes6.dex */
public abstract class VideoStateListener {
    public void onVideoReady() {
        C17177f.m74451b("VideoStateListener", "onVideoReady");
    }

    public void onVideoStart() {
        C17177f.m74451b("VideoStateListener", "onVideoStart");
    }

    public void onVideoPause() {
        C17177f.m74451b("VideoStateListener", "onVideoPause");
    }

    public void onVideoResume() {
        C17177f.m74451b("VideoStateListener", "onVideoResume");
    }

    public void onVideoError(int i, int i2) {
        C17177f.m74451b("VideoStateListener", "onVideoError");
    }

    public void onVideoCompleted() {
        C17177f.m74451b("VideoStateListener", "onVideoCompleted");
    }
}
