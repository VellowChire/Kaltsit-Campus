package com.taobao.themis.container.app.page.swiper;

import androidx.viewpager.widget.ViewPager;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ThresholdPageListener.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\nH&J \u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/swiper/ThresholdPageListener;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "threshold", "", "(F)V", "mScrollState", "Lcom/taobao/themis/container/app/page/swiper/ThresholdPageListener$State;", "onPageScrollStateChanged", "", "state", "", "onPageScrollThreshold", "position", "onPageScrolled", "positionOffset", "positionOffsetPixels", "State", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public abstract class ThresholdPageListener implements ViewPager.OnPageChangeListener {

    @NotNull
    public final State mScrollState = new State();
    public final float threshold;

    public abstract void onPageScrollThreshold(int position);

    public ThresholdPageListener(float f) {
        this.threshold = f;
    }

    /* JADX INFO: compiled from: ThresholdPageListener.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0013\u001a\u00020\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/swiper/ThresholdPageListener$State;", "", "()V", "hasTriggered", "", "getHasTriggered", "()Z", "setHasTriggered", "(Z)V", "isInitialState", "setInitialState", "isScrolling", "setScrolling", "positionOffset", "", "getPositionOffset", "()F", "setPositionOffset", "(F)V", DXBindingXConstant.RESET, "", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
    public static final class State {
        public boolean hasTriggered;
        public boolean isInitialState = true;
        public boolean isScrolling;
        public float positionOffset;

        public final float getPositionOffset() {
            return this.positionOffset;
        }

        public final void setPositionOffset(float f) {
            this.positionOffset = f;
        }

        /* JADX INFO: renamed from: isScrolling, reason: from getter */
        public final boolean getIsScrolling() {
            return this.isScrolling;
        }

        public final void setScrolling(boolean z) {
            this.isScrolling = z;
        }

        public final boolean getHasTriggered() {
            return this.hasTriggered;
        }

        public final void setHasTriggered(boolean z) {
            this.hasTriggered = z;
        }

        /* JADX INFO: renamed from: isInitialState, reason: from getter */
        public final boolean getIsInitialState() {
            return this.isInitialState;
        }

        public final void setInitialState(boolean z) {
            this.isInitialState = z;
        }

        public final void reset() {
            this.positionOffset = 0.0f;
            this.isScrolling = false;
            this.hasTriggered = false;
            this.isInitialState = true;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        if (this.mScrollState.getIsScrolling()) {
            if (this.mScrollState.getIsInitialState()) {
                this.mScrollState.setInitialState(false);
            } else if (this.mScrollState.getPositionOffset() < positionOffset) {
                if (!this.mScrollState.getHasTriggered() && positionOffset >= this.threshold) {
                    this.mScrollState.setHasTriggered(true);
                    onPageScrollThreshold(position + 1);
                }
            } else if (!this.mScrollState.getHasTriggered() && 1 - positionOffset >= this.threshold) {
                this.mScrollState.setHasTriggered(true);
                onPageScrollThreshold(position);
            }
            this.mScrollState.setPositionOffset(positionOffset);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
        if (state == 0) {
            this.mScrollState.reset();
        } else {
            this.mScrollState.setScrolling(state == 1);
        }
    }
}
