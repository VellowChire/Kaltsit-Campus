package com.baidu.mobads.sdk.internal.widget;

import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.mobads.sdk.internal.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class PageTransformerAdapter extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: a */
    private final LinearLayoutManager f21713a;

    /* JADX INFO: renamed from: b */
    private ViewPager2.PageTransformer f21714b;

    @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrollStateChanged(int i) {
    }

    @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
    }

    public PageTransformerAdapter(LinearLayoutManager linearLayoutManager) {
        this.f21713a = linearLayoutManager;
    }

    /* JADX INFO: renamed from: a */
    public ViewPager2.PageTransformer m18638a() {
        return this.f21714b;
    }

    /* JADX INFO: renamed from: a */
    public void m18639a(@Nullable ViewPager2.PageTransformer pageTransformer) {
        this.f21714b = pageTransformer;
    }

    @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrolled(int i, float f, int i2) {
        if (this.f21714b == null) {
            return;
        }
        float f2 = -f;
        for (int i3 = 0; i3 < this.f21713a.getChildCount(); i3++) {
            View childAt = this.f21713a.getChildAt(i3);
            if (childAt == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(this.f21713a.getChildCount())));
            }
            this.f21714b.transformPage(childAt, (this.f21713a.getPosition(childAt) - i) + f2);
        }
    }
}
