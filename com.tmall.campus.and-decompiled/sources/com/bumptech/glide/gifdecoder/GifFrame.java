package com.bumptech.glide.gifdecoder;

import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes3.dex */
class GifFrame {
    static final int DISPOSAL_BACKGROUND = 2;
    static final int DISPOSAL_NONE = 1;
    static final int DISPOSAL_PREVIOUS = 3;
    static final int DISPOSAL_UNSPECIFIED = 0;
    int bufferFrameStart;
    int delay;
    int dispose;

    /* JADX INFO: renamed from: ih */
    int f28064ih;
    boolean interlace;

    /* JADX INFO: renamed from: iw */
    int f28065iw;

    /* JADX INFO: renamed from: ix */
    int f28066ix;

    /* JADX INFO: renamed from: iy */
    int f28067iy;

    @ColorInt
    int[] lct;
    int transIndex;
    boolean transparency;
}
