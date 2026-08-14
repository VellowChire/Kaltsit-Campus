package com.taobao.android.dinamicx_v4.animation.spec;

import androidx.annotation.NonNull;
import com.taobao.android.dinamicx_v4.animation.IDXAnimation;
import com.taobao.android.dinamicx_v4.animation.IDXAnimationSpec;
import com.taobao.android.dinamicx_v4.animation.impl.DXSpringAnimation;

/* JADX INFO: loaded from: classes6.dex */
public class DXSpringSpec implements IDXAnimationSpec<Float> {
    public final float dampingRatio;
    public final float stiffness;

    public static DXSpringSpec create(float f, float f2) {
        return new DXSpringSpec(f, f2);
    }

    public DXSpringSpec(float f, float f2) {
        this.dampingRatio = f;
        this.stiffness = f2;
    }

    @Override // com.taobao.android.dinamicx_v4.animation.IDXAnimationSpec
    @NonNull
    public IDXAnimation<Float> createAnimation() {
        return new DXSpringAnimation(this);
    }
}
