package com.taobao.phenix.cache.memory;

import android.content.res.Resources;
import com.taobao.pexode.animate.AnimatedImage;
import com.taobao.phenix.animate.AnimatedImageDrawable;

/* JADX INFO: loaded from: classes6.dex */
public class AnimatedCachedImage extends CachedRootImage {
    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public int getSize() {
        return 0;
    }

    public AnimatedCachedImage(AnimatedImage animatedImage, String str, String str2, int i, int i2) {
        super(str, str2, i, i2);
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public PassableBitmapDrawable newBitmapDrawable(String str, String str2, int i, int i2, boolean z, Resources resources) {
        return new AnimatedImageDrawable(str, str2, i, i2, null);
    }
}
