package com.taobao.android.dinamicx.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.taobao.android.dinamicx.widget.viewpager.LazyViewPagerAdapter;
import com.taobao.android.dinamicx.widget.viewpager.tab.view.TabLayout;

/* JADX INFO: loaded from: classes6.dex */
public class DXNativeViewPagerView extends ViewPager {
    private static final float DEFAULT_OFFSET = 0.1f;
    private boolean enableScroll_Android;

    @TabLayout.TabSelectedIndexChangeType
    private int mIndexChangeType;
    private LazyViewPagerAdapter mLazyPagerAdapter;
    private boolean scrollable;

    public DXNativeViewPagerView(Context context) {
        super(context);
        this.scrollable = true;
        this.enableScroll_Android = true;
        this.mIndexChangeType = 0;
    }

    public DXNativeViewPagerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.scrollable = true;
        this.enableScroll_Android = true;
        this.mIndexChangeType = 0;
    }

    public void setScrollable(boolean z) {
        this.scrollable = z;
    }

    public void setEnableScroll_Android(boolean z) {
        this.enableScroll_Android = z;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(PagerAdapter pagerAdapter) {
        super.setAdapter(pagerAdapter);
        this.mLazyPagerAdapter = pagerAdapter instanceof LazyViewPagerAdapter ? (LazyViewPagerAdapter) pagerAdapter : null;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.scrollable && super.canScrollHorizontally(i);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void onPageScrolled(int i, float f, int i2) {
        if (this.mLazyPagerAdapter != null) {
            if (getCurrentItem() == i) {
                int i3 = i + 1;
                if (this.mLazyPagerAdapter.isLazyItem(i3) && f >= 0.1f) {
                    this.mLazyPagerAdapter.startUpdate((ViewGroup) this);
                    this.mLazyPagerAdapter.renderView(this, i3);
                    this.mLazyPagerAdapter.finishUpdate((ViewGroup) this);
                }
            } else if (getCurrentItem() > i && this.mLazyPagerAdapter.isLazyItem(i) && 1.0f - f >= 0.1f) {
                this.mLazyPagerAdapter.startUpdate((ViewGroup) this);
                this.mLazyPagerAdapter.renderView(this, i);
                this.mLazyPagerAdapter.finishUpdate((ViewGroup) this);
            }
        }
        super.onPageScrolled(i, f, i2);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.enableScroll_Android && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.enableScroll_Android && super.onTouchEvent(motionEvent);
    }

    @TabLayout.TabSelectedIndexChangeType
    public int getIndexChangeType() {
        return this.mIndexChangeType;
    }

    public void setCurrentItem(int i, @TabLayout.TabSelectedIndexChangeType int i2) {
        this.mIndexChangeType = i2;
        super.setCurrentItem(i);
    }

    public void setCurrentItem(int i, boolean z, @TabLayout.TabSelectedIndexChangeType int i2) {
        this.mIndexChangeType = i2;
        super.setCurrentItem(i, z);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) {
        this.mIndexChangeType = 0;
        super.setCurrentItem(i);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i, boolean z) {
        this.mIndexChangeType = 0;
        super.setCurrentItem(i, z);
    }
}
