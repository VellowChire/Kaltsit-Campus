package com.baidu.mobads.sdk.internal.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.mobads.sdk.internal.concrete.ViewCompatDelegate;
import com.google.android.material.badge.BadgeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public static final int f21754a = 0;

    /* JADX INFO: renamed from: b */
    public static final int f21755b = 1;

    /* JADX INFO: renamed from: c */
    public static final int f21756c = 0;

    /* JADX INFO: renamed from: d */
    public static final int f21757d = 1;

    /* JADX INFO: renamed from: e */
    public static final int f21758e = 2;

    /* JADX INFO: renamed from: f */
    public static final int f21759f = -1;

    /* JADX INFO: renamed from: g */
    static boolean f21760g = true;

    /* JADX INFO: renamed from: A */
    private boolean f21761A;

    /* JADX INFO: renamed from: B */
    private int f21762B;

    /* JADX INFO: renamed from: h */
    int f21763h;

    /* JADX INFO: renamed from: i */
    boolean f21764i;

    /* JADX INFO: renamed from: j */
    RecyclerView f21765j;

    /* JADX INFO: renamed from: k */
    ScrollEventAdapter f21766k;

    /* JADX INFO: renamed from: l */
    AccessibilityProvider f21767l;

    /* JADX INFO: renamed from: m */
    private final Rect f21768m;

    /* JADX INFO: renamed from: n */
    private final Rect f21769n;

    /* JADX INFO: renamed from: o */
    private final int[] f21770o;

    /* JADX INFO: renamed from: p */
    private CompositeOnPageChangeCallback f21771p;

    /* JADX INFO: renamed from: q */
    private RecyclerView.AdapterDataObserver f21772q;

    /* JADX INFO: renamed from: r */
    private LinearLayoutManager f21773r;

    /* JADX INFO: renamed from: s */
    private int f21774s;

    /* JADX INFO: renamed from: t */
    private Parcelable f21775t;

    /* JADX INFO: renamed from: u */
    private PagerSnapHelper f21776u;

    /* JADX INFO: renamed from: v */
    private CompositeOnPageChangeCallback f21777v;

    /* JADX INFO: renamed from: w */
    private FakeDrag f21778w;

    /* JADX INFO: renamed from: x */
    private PageTransformerAdapter f21779x;

    /* JADX INFO: renamed from: y */
    private RecyclerView.ItemAnimator f21780y;

    /* JADX INFO: renamed from: z */
    private boolean f21781z;

    @IntRange(from = 1)
    @Retention(RetentionPolicy.SOURCE)
    public @interface OffscreenPageLimit {
    }

    public interface OnOverScrollListener {
        void onOverScrollEnd();

        void onOverScrollStart();
    }

    public static abstract class OnPageChangeCallback {
        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, @Px int i2) {
        }

        public void onPageSelected(int i) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Orientation {
    }

    public interface PageTransformer {
        void transformPage(@NonNull View view, float f);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ScrollState {
    }

    public ViewPager2(@NonNull Context context) {
        super(context);
        this.f21768m = new Rect();
        this.f21769n = new Rect();
        this.f21770o = new int[2];
        this.f21771p = new CompositeOnPageChangeCallback(3);
        this.f21764i = false;
        this.f21772q = new DataSetChangeObserver() { // from class: com.baidu.mobads.sdk.internal.widget.ViewPager2.1
            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                ViewPager2 viewPager2 = ViewPager2.this;
                viewPager2.f21764i = true;
                viewPager2.f21766k.m18660a();
            }
        };
        this.f21774s = -1;
        this.f21780y = null;
        this.f21781z = false;
        this.f21761A = true;
        this.f21762B = -1;
        m18671a(context, (AttributeSet) null);
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21768m = new Rect();
        this.f21769n = new Rect();
        this.f21770o = new int[2];
        this.f21771p = new CompositeOnPageChangeCallback(3);
        this.f21764i = false;
        this.f21772q = new DataSetChangeObserver() { // from class: com.baidu.mobads.sdk.internal.widget.ViewPager2.1
            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                ViewPager2 viewPager2 = ViewPager2.this;
                viewPager2.f21764i = true;
                viewPager2.f21766k.m18660a();
            }
        };
        this.f21774s = -1;
        this.f21780y = null;
        this.f21781z = false;
        this.f21761A = true;
        this.f21762B = -1;
        m18671a(context, attributeSet);
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f21768m = new Rect();
        this.f21769n = new Rect();
        this.f21770o = new int[2];
        this.f21771p = new CompositeOnPageChangeCallback(3);
        this.f21764i = false;
        this.f21772q = new DataSetChangeObserver() { // from class: com.baidu.mobads.sdk.internal.widget.ViewPager2.1
            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                ViewPager2 viewPager2 = ViewPager2.this;
                viewPager2.f21764i = true;
                viewPager2.f21766k.m18660a();
            }
        };
        this.f21774s = -1;
        this.f21780y = null;
        this.f21781z = false;
        this.f21761A = true;
        this.f21762B = -1;
        m18671a(context, attributeSet);
    }

    @RequiresApi(21)
    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f21768m = new Rect();
        this.f21769n = new Rect();
        this.f21770o = new int[2];
        this.f21771p = new CompositeOnPageChangeCallback(3);
        this.f21764i = false;
        this.f21772q = new DataSetChangeObserver() { // from class: com.baidu.mobads.sdk.internal.widget.ViewPager2.1
            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                ViewPager2 viewPager2 = ViewPager2.this;
                viewPager2.f21764i = true;
                viewPager2.f21766k.m18660a();
            }
        };
        this.f21774s = -1;
        this.f21780y = null;
        this.f21781z = false;
        this.f21761A = true;
        this.f21762B = -1;
        m18671a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    private void m18671a(Context context, AttributeSet attributeSet) {
        this.f21767l = new BasicAccessibilityProvider();
        RecyclerViewImpl recyclerViewImpl = new RecyclerViewImpl(context);
        this.f21765j = recyclerViewImpl;
        recyclerViewImpl.setId(ViewCompatDelegate.generateViewId());
        this.f21765j.setDescendantFocusability(131072);
        LinearLayoutManagerImpl linearLayoutManagerImpl = new LinearLayoutManagerImpl(context);
        this.f21773r = linearLayoutManagerImpl;
        this.f21765j.setLayoutManager(linearLayoutManagerImpl);
        this.f21765j.setScrollingTouchSlop(1);
        setOrientation(0);
        this.f21765j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f21765j.addOnChildAttachStateChangeListener(m18675e());
        ScrollEventAdapter scrollEventAdapter = new ScrollEventAdapter(this);
        this.f21766k = scrollEventAdapter;
        this.f21778w = new FakeDrag(this, scrollEventAdapter, this.f21765j);
        PagerSnapHelperImpl pagerSnapHelperImpl = new PagerSnapHelperImpl();
        this.f21776u = pagerSnapHelperImpl;
        pagerSnapHelperImpl.attachToRecyclerView(this.f21765j);
        this.f21765j.addOnScrollListener(this.f21766k);
        CompositeOnPageChangeCallback compositeOnPageChangeCallback = new CompositeOnPageChangeCallback(3);
        this.f21777v = compositeOnPageChangeCallback;
        this.f21766k.m18662a(compositeOnPageChangeCallback);
        OnPageChangeCallback onPageChangeCallback = new OnPageChangeCallback() { // from class: com.baidu.mobads.sdk.internal.widget.ViewPager2.2
            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i) {
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.f21763h != i) {
                    viewPager2.f21763h = i;
                    viewPager2.f21767l.m18693e();
                }
            }

            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int i) {
                if (i == 0) {
                    ViewPager2.this.m18677a();
                }
            }
        };
        OnPageChangeCallback onPageChangeCallback2 = new OnPageChangeCallback() { // from class: com.baidu.mobads.sdk.internal.widget.ViewPager2.3
            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i) {
                ViewPager2.this.clearFocus();
                if (ViewPager2.this.hasFocus()) {
                    ViewPager2.this.f21765j.requestFocus(2);
                }
            }
        };
        this.f21777v.m18630a(onPageChangeCallback);
        this.f21777v.m18630a(onPageChangeCallback2);
        this.f21767l.m18685a(this.f21777v, this.f21765j);
        this.f21777v.m18630a(this.f21771p);
        PageTransformerAdapter pageTransformerAdapter = new PageTransformerAdapter(this.f21773r);
        this.f21779x = pageTransformerAdapter;
        this.f21777v.m18630a(pageTransformerAdapter);
        RecyclerView recyclerView = this.f21765j;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    /* JADX INFO: renamed from: e */
    private RecyclerView.OnChildAttachStateChangeListener m18675e() {
        return new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.baidu.mobads.sdk.internal.widget.ViewPager2.4
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewDetachedFromWindow(@NonNull View view) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewAttachedToWindow(@NonNull View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) layoutParams).width != -1 || ((ViewGroup.MarginLayoutParams) layoutParams).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    @RequiresApi(23)
    public CharSequence getAccessibilityClassName() {
        if (this.f21767l.m18686a()) {
            return this.f21767l.m18688b();
        }
        return super.getAccessibilityClassName();
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f21797a = this.f21765j.getId();
        int i = this.f21774s;
        if (i == -1) {
            i = this.f21763h;
        }
        savedState.f21798b = i;
        Parcelable parcelable = this.f21775t;
        if (parcelable != null) {
            savedState.f21799c = parcelable;
        } else {
            Object adapter = this.f21765j.getAdapter();
            if (adapter instanceof StatefulAdapter) {
                savedState.f21799c = ((StatefulAdapter) adapter).saveState();
            }
        }
        return savedState;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f21774s = savedState.f21798b;
        this.f21775t = savedState.f21799c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    private void m18676f() {
        RecyclerView.Adapter adapter;
        if (this.f21774s == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f21775t;
        if (parcelable != null) {
            if (adapter instanceof StatefulAdapter) {
                ((StatefulAdapter) adapter).restoreState(parcelable);
            }
            this.f21775t = null;
        }
        int iMax = Math.max(0, Math.min(this.f21774s, adapter.getItemCount() - 1));
        this.f21763h = iMax;
        this.f21774s = -1;
        this.f21765j.scrollToPosition(iMax);
        this.f21767l.m18691c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i = ((SavedState) parcelable).f21797a;
            sparseArray.put(this.f21765j.getId(), sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m18676f();
    }

    public static class SavedState extends View.BaseSavedState {

        /* JADX INFO: renamed from: d */
        public static final Parcelable.Creator<SavedState> f21796d = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.baidu.mobads.sdk.internal.widget.ViewPager2.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* JADX INFO: renamed from: a */
        int f21797a;

        /* JADX INFO: renamed from: b */
        int f21798b;

        /* JADX INFO: renamed from: c */
        Parcelable f21799c;

        @RequiresApi(24)
        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m18696a(parcel, classLoader);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            m18696a(parcel, null);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: a */
        private void m18696a(Parcel parcel, ClassLoader classLoader) {
            this.f21797a = parcel.readInt();
            this.f21798b = parcel.readInt();
            this.f21799c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f21797a);
            parcel.writeInt(this.f21798b);
            parcel.writeParcelable(this.f21799c, i);
        }
    }

    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.f21765j.getAdapter();
        this.f21767l.m18689b(adapter2);
        m18674b(adapter2);
        this.f21765j.setAdapter(adapter);
        this.f21763h = 0;
        m18676f();
        this.f21767l.m18684a((RecyclerView.Adapter<?>) adapter);
        m18672a((RecyclerView.Adapter<?>) adapter);
    }

    /* JADX INFO: renamed from: a */
    private void m18672a(@Nullable RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.f21772q);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m18674b(@Nullable RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.f21772q);
        }
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.f21765j.getAdapter();
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(getClass().getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        measureChild(this.f21765j, i, i2);
        int measuredWidth = this.f21765j.getMeasuredWidth();
        int measuredHeight = this.f21765j.getMeasuredHeight();
        int measuredState = this.f21765j.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.f21765j.getMeasuredWidth();
        int measuredHeight = this.f21765j.getMeasuredHeight();
        this.f21768m.left = getPaddingLeft();
        this.f21768m.right = (i3 - i) - getPaddingRight();
        this.f21768m.top = getPaddingTop();
        this.f21768m.bottom = (i4 - i2) - getPaddingBottom();
        Gravity.apply(BadgeDrawable.TOP_START, measuredWidth, measuredHeight, this.f21768m, this.f21769n);
        RecyclerView recyclerView = this.f21765j;
        Rect rect = this.f21769n;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f21764i) {
            m18677a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18677a() {
        PagerSnapHelper pagerSnapHelper = this.f21776u;
        if (pagerSnapHelper == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewFindSnapView = pagerSnapHelper.findSnapView(this.f21773r);
        if (viewFindSnapView == null) {
            return;
        }
        int position = this.f21773r.getPosition(viewFindSnapView);
        if (position != this.f21763h && getScrollState() == 0) {
            this.f21777v.onPageSelected(position);
        }
        this.f21764i = false;
    }

    /* JADX INFO: renamed from: b */
    public int m18679b() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f21765j;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public void setOrientation(int i) {
        this.f21773r.setOrientation(i);
        this.f21767l.m18692d();
    }

    public int getOrientation() {
        return this.f21773r.getOrientation();
    }

    /* JADX INFO: renamed from: c */
    public boolean m18680c() {
        return this.f21773r.getLayoutDirection() == 1;
    }

    public void setCurrentItem(int i) {
        setCurrentItem(i, true);
    }

    public void setCurrentItem(int i, boolean z) {
        if (isFakeDragging()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        m18678a(i, z);
    }

    /* JADX INFO: renamed from: a */
    public void m18678a(int i, boolean z) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.f21774s != -1) {
                this.f21774s = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
        if (iMin == this.f21763h && this.f21766k.m18666e()) {
            return;
        }
        int i2 = this.f21763h;
        if (iMin == i2 && z) {
            return;
        }
        double dM18669h = i2;
        this.f21763h = iMin;
        this.f21767l.m18693e();
        if (!this.f21766k.m18666e()) {
            dM18669h = this.f21766k.m18669h();
        }
        this.f21766k.m18661a(iMin, z);
        if (!z) {
            this.f21765j.scrollToPosition(iMin);
            return;
        }
        double d = iMin;
        if (Math.abs(d - dM18669h) > 3.0d) {
            this.f21765j.scrollToPosition(d > dM18669h ? iMin - 3 : iMin + 3);
            RecyclerView recyclerView = this.f21765j;
            recyclerView.post(new SmoothScrollToPosition(iMin, recyclerView));
            return;
        }
        this.f21765j.smoothScrollToPosition(iMin);
    }

    public int getCurrentItem() {
        return this.f21763h;
    }

    public int getScrollState() {
        return this.f21766k.m18665d();
    }

    public int getOverScrolledDirection() {
        int[] iArr = this.f21770o;
        int i = iArr[0];
        return i == 0 ? iArr[1] : i;
    }

    public boolean beginFakeDrag() {
        return this.f21778w.m18636b();
    }

    public boolean fakeDragBy(@Px @SuppressLint({"SupportAnnotationUsage"}) float f) {
        return this.f21778w.m18635a(f);
    }

    public boolean endFakeDrag() {
        return this.f21778w.m18637c();
    }

    public boolean isFakeDragging() {
        return this.f21778w.m18634a();
    }

    /* JADX INFO: renamed from: d */
    public void m18681d() {
        View viewFindSnapView = this.f21776u.findSnapView(this.f21773r);
        if (viewFindSnapView == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = this.f21776u.calculateDistanceToFinalSnap(this.f21773r, viewFindSnapView);
        int i = iArrCalculateDistanceToFinalSnap[0];
        if (i == 0 && iArrCalculateDistanceToFinalSnap[1] == 0) {
            return;
        }
        this.f21765j.smoothScrollBy(i, iArrCalculateDistanceToFinalSnap[1]);
    }

    public void setUserInputEnabled(boolean z) {
        this.f21761A = z;
        this.f21767l.m18694f();
    }

    public boolean isUserInputEnabled() {
        return this.f21761A;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f21762B = i;
        this.f21765j.requestLayout();
    }

    public int getOffscreenPageLimit() {
        return this.f21762B;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.f21765j.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.f21765j.canScrollVertically(i);
    }

    public void registerOnPageChangeCallback(@NonNull OnPageChangeCallback onPageChangeCallback) {
        this.f21771p.m18630a(onPageChangeCallback);
    }

    public void unregisterOnPageChangeCallback(@NonNull OnPageChangeCallback onPageChangeCallback) {
        this.f21771p.m18631b(onPageChangeCallback);
    }

    public void setPageTransformer(@Nullable PageTransformer pageTransformer) {
        if (pageTransformer != null) {
            if (!this.f21781z) {
                this.f21780y = this.f21765j.getItemAnimator();
                this.f21781z = true;
            }
            this.f21765j.setItemAnimator(null);
        } else if (this.f21781z) {
            this.f21765j.setItemAnimator(this.f21780y);
            this.f21780y = null;
            this.f21781z = false;
        }
        if (pageTransformer == this.f21779x.m18638a()) {
            return;
        }
        this.f21779x.m18639a(pageTransformer);
        requestTransform();
    }

    public void requestTransform() {
        if (this.f21779x.m18638a() == null) {
            return;
        }
        double dM18669h = this.f21766k.m18669h();
        int i = (int) dM18669h;
        float f = (float) (dM18669h - ((double) i));
        this.f21779x.onPageScrolled(i, f, Math.round(m18679b() * f));
    }

    @Override // android.view.View
    @RequiresApi(17)
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.f21767l.m18695g();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f21767l.m18683a(accessibilityNodeInfo);
    }

    @Override // android.view.View
    @RequiresApi(16)
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (this.f21767l.m18687a(i, bundle)) {
            return this.f21767l.m18690b(i, bundle);
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public class RecyclerViewImpl extends RecyclerView {
        public RecyclerViewImpl(@NonNull Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        @RequiresApi(23)
        public CharSequence getAccessibilityClassName() {
            if (ViewPager2.this.f21767l.handlesRvGetAccessibilityClassName()) {
                return ViewPager2.this.f21767l.onRvGetAccessibilityClassName();
            }
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f21763h);
            accessibilityEvent.setToIndex(ViewPager2.this.f21763h);
            ViewPager2.this.f21767l.m18682a(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.isUserInputEnabled() && super.onTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.isUserInputEnabled() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, androidx.core.view.NestedScrollingChild2
        public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
            ViewPager2.this.f21770o[1] = ViewPager2.this.f21770o[0];
            if (1 == ViewPager2.this.getOrientation()) {
                ViewPager2.this.f21770o[0] = i4;
            } else {
                ViewPager2.this.f21770o[0] = i3;
            }
            return super.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
        }
    }

    public class LinearLayoutManagerImpl extends LinearLayoutManager {
        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z, boolean z2) {
            return false;
        }

        public LinearLayoutManagerImpl(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean performAccessibilityAction(@NonNull RecyclerView.Recycler recycler, @NonNull RecyclerView.State state, int i, @Nullable Bundle bundle) {
            if (ViewPager2.this.f21767l.handlesLmPerformAccessibilityAction(i)) {
                return ViewPager2.this.f21767l.onLmPerformAccessibilityAction(i);
            }
            return super.performAccessibilityAction(recycler, state, i, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onInitializeAccessibilityNodeInfo(@NonNull RecyclerView.Recycler recycler, @NonNull RecyclerView.State state, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(recycler, state, accessibilityNodeInfoCompat);
            ViewPager2.this.f21767l.onLmInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public int getExtraLayoutSpace(RecyclerView.State state) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                return super.getExtraLayoutSpace(state);
            }
            return ViewPager2.this.m18679b() * offscreenPageLimit;
        }
    }

    public class PagerSnapHelperImpl extends PagerSnapHelper {
        public PagerSnapHelperImpl() {
        }

        @Override // com.baidu.mobads.sdk.internal.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        @Nullable
        public View findSnapView(RecyclerView.LayoutManager layoutManager) {
            if (ViewPager2.this.isFakeDragging()) {
                return null;
            }
            return super.findSnapView(layoutManager);
        }
    }

    public static class SmoothScrollToPosition implements Runnable {

        /* JADX INFO: renamed from: a */
        private final int f21800a;

        /* JADX INFO: renamed from: b */
        private final RecyclerView f21801b;

        public SmoothScrollToPosition(int i, RecyclerView recyclerView) {
            this.f21800a = i;
            this.f21801b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21801b.smoothScrollToPosition(this.f21800a);
        }
    }

    public void addItemDecoration(@NonNull RecyclerView.ItemDecoration itemDecoration) {
        this.f21765j.addItemDecoration(itemDecoration);
    }

    public void addItemDecoration(@NonNull RecyclerView.ItemDecoration itemDecoration, int i) {
        this.f21765j.addItemDecoration(itemDecoration, i);
    }

    @NonNull
    public RecyclerView.ItemDecoration getItemDecorationAt(int i) {
        return this.f21765j.getItemDecorationAt(i);
    }

    public int getItemDecorationCount() {
        return this.f21765j.getItemDecorationCount();
    }

    public void invalidateItemDecorations() {
        this.f21765j.invalidateItemDecorations();
    }

    public void removeItemDecorationAt(int i) {
        this.f21765j.removeItemDecorationAt(i);
    }

    public void removeItemDecoration(@NonNull RecyclerView.ItemDecoration itemDecoration) {
        this.f21765j.removeItemDecoration(itemDecoration);
    }

    public abstract class AccessibilityProvider {
        /* JADX INFO: renamed from: a */
        public void m18682a(@NonNull AccessibilityEvent accessibilityEvent) {
        }

        /* JADX INFO: renamed from: a */
        public void m18683a(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* JADX INFO: renamed from: a */
        public void m18684a(@Nullable RecyclerView.Adapter<?> adapter) {
        }

        /* JADX INFO: renamed from: a */
        public void m18685a(@NonNull CompositeOnPageChangeCallback compositeOnPageChangeCallback, @NonNull RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: a */
        public boolean m18686a() {
            return false;
        }

        /* JADX INFO: renamed from: a */
        public boolean m18687a(int i, Bundle bundle) {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public void m18689b(@Nullable RecyclerView.Adapter<?> adapter) {
        }

        /* JADX INFO: renamed from: c */
        public void m18691c() {
        }

        /* JADX INFO: renamed from: d */
        public void m18692d() {
        }

        /* JADX INFO: renamed from: e */
        public void m18693e() {
        }

        /* JADX INFO: renamed from: f */
        public void m18694f() {
        }

        /* JADX INFO: renamed from: g */
        public void m18695g() {
        }

        public boolean handlesLmPerformAccessibilityAction(int i) {
            return false;
        }

        public boolean handlesRvGetAccessibilityClassName() {
            return false;
        }

        public void onLmInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        }

        private AccessibilityProvider() {
        }

        /* JADX INFO: renamed from: b */
        public String m18688b() {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: b */
        public boolean m18690b(int i, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        public boolean onLmPerformAccessibilityAction(int i) {
            throw new IllegalStateException("Not implemented.");
        }

        public CharSequence onRvGetAccessibilityClassName() {
            throw new IllegalStateException("Not implemented.");
        }
    }

    public class BasicAccessibilityProvider extends AccessibilityProvider {
        @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.AccessibilityProvider
        public boolean handlesRvGetAccessibilityClassName() {
            return true;
        }

        public BasicAccessibilityProvider() {
            super();
        }

        @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.AccessibilityProvider
        public boolean handlesLmPerformAccessibilityAction(int i) {
            return (i == 8192 || i == 4096) && !ViewPager2.this.isUserInputEnabled();
        }

        @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.AccessibilityProvider
        public boolean onLmPerformAccessibilityAction(int i) {
            if (handlesLmPerformAccessibilityAction(i)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.AccessibilityProvider
        public void onLmInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (ViewPager2.this.isUserInputEnabled()) {
                return;
            }
            accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
            accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfoCompat.setScrollable(false);
        }

        @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.AccessibilityProvider
        public CharSequence onRvGetAccessibilityClassName() {
            if (!handlesRvGetAccessibilityClassName()) {
                throw new IllegalStateException();
            }
            return "androidx.viewpager.widget.ViewPager";
        }
    }

    public static abstract class DataSetChangeObserver extends RecyclerView.AdapterDataObserver {
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, @Nullable Object obj) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            onChanged();
        }
    }

    public void setOnOverScrollListener(final OnOverScrollListener onOverScrollListener) {
        if (onOverScrollListener == null) {
            return;
        }
        registerOnPageChangeCallback(new OnPageChangeCallback() { // from class: com.baidu.mobads.sdk.internal.widget.ViewPager2.5

            /* JADX INFO: renamed from: a */
            boolean f21786a = false;

            /* JADX INFO: renamed from: b */
            boolean f21787b = false;

            /* JADX INFO: renamed from: c */
            boolean f21788c = false;

            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int i) {
                if (i != 0) {
                    if (i == 1) {
                        this.f21788c = true;
                        return;
                    } else {
                        if (i != 2) {
                            return;
                        }
                        this.f21786a = false;
                        this.f21787b = false;
                        return;
                    }
                }
                RecyclerView.Adapter adapter = ViewPager2.this.getAdapter();
                if (adapter == null || adapter.getItemCount() <= 0 || !this.f21788c) {
                    return;
                }
                if (1 == ViewPager2.this.getOrientation()) {
                    if (!ViewPager2.this.canScrollVertically(-1) && ViewPager2.this.getOverScrolledDirection() < 0) {
                        onOverScrollListener.onOverScrollStart();
                    } else if (!ViewPager2.this.canScrollVertically(1) && ViewPager2.this.getOverScrolledDirection() > 0) {
                        onOverScrollListener.onOverScrollEnd();
                    }
                } else if (ViewPager2.this.getOrientation() == 0) {
                    if (!ViewPager2.this.canScrollHorizontally(-1) && ViewPager2.this.getOverScrolledDirection() < 0) {
                        onOverScrollListener.onOverScrollStart();
                    } else if (!ViewPager2.this.canScrollHorizontally(1) && ViewPager2.this.getOverScrolledDirection() > 0) {
                        onOverScrollListener.onOverScrollEnd();
                    }
                }
                this.f21788c = false;
            }
        });
    }
}
