package com.alibaba.android.bindingx.plugin.android;

import android.content.Context;
import androidx.annotation.NonNull;
import com.alibaba.android.bindingx.core.PlatformManager;
import com.alibaba.android.bindingx.core.internal.AbstractScrollEventHandler;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;

/* JADX INFO: loaded from: classes2.dex */
public class BindingXScrollHandler extends AbstractScrollEventHandler implements PlatformManager.ScrollListener {
    public int mLastDx;
    public int mLastDy;
    public int mTx;
    public int mTy;

    public final boolean isSameDirection(int i, int i2) {
        if (i == i2) {
            return true;
        }
        if (i <= 0 || i2 <= 0) {
            return i < 0 && i2 < 0;
        }
        return true;
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public void onStart(@NonNull String str, @NonNull String str2) {
    }

    public BindingXScrollHandler(Context context, PlatformManager platformManager, Object... objArr) {
        super(context, platformManager, objArr);
        this.mTx = 0;
        this.mTy = 0;
        this.mLastDx = 0;
        this.mLastDy = 0;
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public boolean onCreate(@NonNull String str, @NonNull String str2) {
        PlatformManager.IScrollFactory scrollFactory = this.mPlatformManager.getScrollFactory();
        if (scrollFactory == null) {
            return false;
        }
        scrollFactory.addScrollListenerWith(str, this);
        return true;
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractScrollEventHandler, com.alibaba.android.bindingx.core.IEventHandler
    public boolean onDisable(@NonNull String str, @NonNull String str2) {
        PlatformManager.IScrollFactory scrollFactory = this.mPlatformManager.getScrollFactory();
        if (scrollFactory == null) {
            return false;
        }
        scrollFactory.removeScrollListenerWith(str, this);
        return super.onDisable(str, str2);
    }

    @Override // com.alibaba.android.bindingx.core.PlatformManager.ScrollListener
    public void onScrolled(float f, float f2) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = (int) (f - this.mContentOffsetX);
        int i6 = (int) (f2 - this.mContentOffsetY);
        this.mContentOffsetX = (int) f;
        this.mContentOffsetY = (int) f2;
        if (i5 == 0 && i6 == 0) {
            return;
        }
        boolean z2 = true;
        if (isSameDirection(i6, this.mLastDy)) {
            z = false;
        } else {
            this.mTy = this.mContentOffsetY;
            z = true;
        }
        if (isSameDirection(i5, this.mLastDx)) {
            z2 = z;
        } else {
            this.mTx = this.mContentOffsetX;
        }
        int i7 = this.mContentOffsetX;
        int i8 = i7 - this.mTx;
        int i9 = this.mContentOffsetY;
        int i10 = i9 - this.mTy;
        this.mLastDx = i5;
        this.mLastDy = i6;
        if (z2) {
            i2 = i6;
            i4 = i5;
            i = i10;
            i3 = i8;
            super.fireEventByState("turn", i7, i9, i5, i6, i8, i10, new Object[0]);
        } else {
            i = i10;
            i2 = i6;
            i3 = i8;
            i4 = i5;
        }
        super.handleScrollEvent(this.mContentOffsetX, this.mContentOffsetY, i4, i2, i3, i);
    }

    @Override // com.alibaba.android.bindingx.core.PlatformManager.ScrollListener
    public void onScrollStart() {
        super.fireEventByState(DXBindingXConstant.STATE_SCROLL_START, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, new Object[0]);
    }

    @Override // com.alibaba.android.bindingx.core.PlatformManager.ScrollListener
    public void onScrollEnd(float f, float f2) {
        super.fireEventByState(DXBindingXConstant.STATE_SCROLL_END, f, f2, 0.0d, 0.0d, 0.0d, 0.0d, new Object[0]);
    }
}
