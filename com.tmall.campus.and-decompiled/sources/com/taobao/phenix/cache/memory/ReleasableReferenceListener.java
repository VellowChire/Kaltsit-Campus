package com.taobao.phenix.cache.memory;

/* JADX INFO: loaded from: classes6.dex */
public interface ReleasableReferenceListener {
    void onReferenceDowngrade2Passable(ReleasableBitmapDrawable releasableBitmapDrawable);

    void onReferenceReleased(ReleasableBitmapDrawable releasableBitmapDrawable);
}
