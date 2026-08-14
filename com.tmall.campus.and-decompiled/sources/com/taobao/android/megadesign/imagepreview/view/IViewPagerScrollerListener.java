package com.taobao.android.megadesign.imagepreview.view;

/* JADX INFO: loaded from: classes6.dex */
public interface IViewPagerScrollerListener {
    void loadMore(int i);

    void onPageScrollEnd();

    boolean onPageScrollJump();

    void onPageScrollJumpBefore();

    void onPageScrollStateChanged(int i);

    void onPageScrolled(int i, float f, int i2);

    void onPageSelected(int i);
}
