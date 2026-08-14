package com.baidu.mobads.sdk.internal.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.mobads.sdk.internal.widget.ViewPager2;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class ScrollEventAdapter extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    private static final int f21732a = 0;

    /* JADX INFO: renamed from: b */
    private static final int f21733b = 1;

    /* JADX INFO: renamed from: c */
    private static final int f21734c = 2;

    /* JADX INFO: renamed from: d */
    private static final int f21735d = 3;

    /* JADX INFO: renamed from: e */
    private static final int f21736e = 4;

    /* JADX INFO: renamed from: f */
    private static final int f21737f = -1;

    /* JADX INFO: renamed from: g */
    private ViewPager2.OnPageChangeCallback f21738g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final ViewPager2 f21739h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final RecyclerView f21740i;

    /* JADX INFO: renamed from: j */
    @NonNull
    private final LinearLayoutManager f21741j;

    /* JADX INFO: renamed from: k */
    private int f21742k;

    /* JADX INFO: renamed from: l */
    private int f21743l;

    /* JADX INFO: renamed from: m */
    private ScrollEventValues f21744m;

    /* JADX INFO: renamed from: n */
    private int f21745n;

    /* JADX INFO: renamed from: o */
    private int f21746o;

    /* JADX INFO: renamed from: p */
    private boolean f21747p;

    /* JADX INFO: renamed from: q */
    private boolean f21748q;

    /* JADX INFO: renamed from: r */
    private boolean f21749r;

    /* JADX INFO: renamed from: s */
    private boolean f21750s;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AdapterState {
    }

    public ScrollEventAdapter(@NonNull ViewPager2 viewPager2) {
        this.f21739h = viewPager2;
        RecyclerView recyclerView = viewPager2.f21765j;
        this.f21740i = recyclerView;
        this.f21741j = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f21744m = new ScrollEventValues();
        m18656i();
    }

    /* JADX INFO: renamed from: i */
    private void m18656i() {
        this.f21742k = 0;
        this.f21743l = 0;
        this.f21744m.m18670a();
        this.f21745n = -1;
        this.f21746o = -1;
        this.f21747p = false;
        this.f21748q = false;
        this.f21750s = false;
        this.f21749r = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
        if ((this.f21742k != 1 || this.f21743l != 1) && i == 1) {
            m18654a(false);
            return;
        }
        if (m18658k() && i == 2) {
            if (this.f21748q) {
                m18652a(2);
                this.f21747p = true;
                return;
            }
            return;
        }
        if (m18658k() && i == 0) {
            m18657j();
            if (!this.f21748q) {
                int i2 = this.f21744m.f21751a;
                if (i2 != -1) {
                    m18653a(i2, 0.0f, 0);
                }
            } else {
                ScrollEventValues scrollEventValues = this.f21744m;
                if (scrollEventValues.f21753c == 0) {
                    int i3 = this.f21745n;
                    int i4 = scrollEventValues.f21751a;
                    if (i3 != i4) {
                        m18655b(i4);
                    }
                }
            }
            m18652a(0);
            m18656i();
        }
        if (this.f21742k == 2 && i == 0 && this.f21749r) {
            m18657j();
            ScrollEventValues scrollEventValues2 = this.f21744m;
            if (scrollEventValues2.f21753c == 0) {
                int i5 = this.f21746o;
                int i6 = scrollEventValues2.f21751a;
                if (i5 != i6) {
                    if (i6 == -1) {
                        i6 = 0;
                    }
                    m18655b(i6);
                }
                m18652a(0);
                m18656i();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
        int i3;
        this.f21748q = true;
        m18657j();
        if (this.f21747p) {
            this.f21747p = false;
            if (i2 > 0) {
                ScrollEventValues scrollEventValues = this.f21744m;
                i3 = scrollEventValues.f21753c != 0 ? scrollEventValues.f21751a + 1 : this.f21744m.f21751a;
                this.f21746o = i3;
                if (this.f21745n != i3) {
                    m18655b(i3);
                }
            } else {
                if (i2 == 0) {
                    if ((i < 0) == this.f21739h.m18680c()) {
                    }
                }
                this.f21746o = i3;
                if (this.f21745n != i3) {
                }
            }
        } else if (this.f21742k == 0) {
            int i4 = this.f21744m.f21751a;
            if (i4 == -1) {
                i4 = 0;
            }
            m18655b(i4);
        }
        ScrollEventValues scrollEventValues2 = this.f21744m;
        int i5 = scrollEventValues2.f21751a;
        if (i5 == -1) {
            i5 = 0;
        }
        m18653a(i5, scrollEventValues2.f21752b, scrollEventValues2.f21753c);
        ScrollEventValues scrollEventValues3 = this.f21744m;
        int i6 = scrollEventValues3.f21751a;
        int i7 = this.f21746o;
        if ((i6 == i7 || i7 == -1) && scrollEventValues3.f21753c == 0 && this.f21743l != 1) {
            m18652a(0);
            m18656i();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m18657j() {
        int top2;
        ScrollEventValues scrollEventValues = this.f21744m;
        int iFindFirstVisibleItemPosition = this.f21741j.findFirstVisibleItemPosition();
        scrollEventValues.f21751a = iFindFirstVisibleItemPosition;
        if (iFindFirstVisibleItemPosition == -1) {
            scrollEventValues.m18670a();
            return;
        }
        View viewFindViewByPosition = this.f21741j.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            scrollEventValues.m18670a();
            return;
        }
        int leftDecorationWidth = this.f21741j.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = this.f21741j.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = this.f21741j.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = this.f21741j.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        if (this.f21741j.getOrientation() == 0) {
            top2 = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - this.f21740i.getPaddingLeft();
            if (this.f21739h.m18680c()) {
                top2 = -top2;
            }
            height = width;
        } else {
            top2 = (viewFindViewByPosition.getTop() - topDecorationHeight) - this.f21740i.getPaddingTop();
        }
        int i = -top2;
        scrollEventValues.f21753c = i;
        if (i < 0) {
            if (new AnimateLayoutChangeDetector(this.f21741j).m18628a()) {
                throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
            }
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(scrollEventValues.f21753c)));
        }
        scrollEventValues.f21752b = height == 0 ? 0.0f : i / height;
    }

    /* JADX INFO: renamed from: a */
    private void m18654a(boolean z) {
        this.f21750s = z;
        this.f21742k = z ? 4 : 1;
        int i = this.f21746o;
        if (i != -1) {
            this.f21745n = i;
            this.f21746o = -1;
        } else if (this.f21745n == -1) {
            this.f21745n = m18659l();
        }
        m18652a(1);
    }

    /* JADX INFO: renamed from: a */
    public void m18660a() {
        this.f21749r = true;
    }

    /* JADX INFO: renamed from: a */
    public void m18661a(int i, boolean z) {
        this.f21742k = z ? 2 : 3;
        this.f21750s = false;
        boolean z2 = this.f21746o != i;
        this.f21746o = i;
        m18652a(2);
        if (z2) {
            m18655b(i);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18663b() {
        this.f21742k = 4;
        m18654a(true);
    }

    /* JADX INFO: renamed from: c */
    public void m18664c() {
        if (!m18667f() || this.f21750s) {
            this.f21750s = false;
            m18657j();
            ScrollEventValues scrollEventValues = this.f21744m;
            if (scrollEventValues.f21753c == 0) {
                int i = scrollEventValues.f21751a;
                if (i != this.f21745n) {
                    m18655b(i);
                }
                m18652a(0);
                m18656i();
                return;
            }
            m18652a(2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18662a(ViewPager2.OnPageChangeCallback onPageChangeCallback) {
        this.f21738g = onPageChangeCallback;
    }

    /* JADX INFO: renamed from: d */
    public int m18665d() {
        return this.f21743l;
    }

    /* JADX INFO: renamed from: e */
    public boolean m18666e() {
        return this.f21743l == 0;
    }

    /* JADX INFO: renamed from: f */
    public boolean m18667f() {
        return this.f21743l == 1;
    }

    /* JADX INFO: renamed from: g */
    public boolean m18668g() {
        return this.f21750s;
    }

    /* JADX INFO: renamed from: k */
    private boolean m18658k() {
        int i = this.f21742k;
        return i == 1 || i == 4;
    }

    /* JADX INFO: renamed from: h */
    public double m18669h() {
        m18657j();
        ScrollEventValues scrollEventValues = this.f21744m;
        return ((double) scrollEventValues.f21751a) + ((double) scrollEventValues.f21752b);
    }

    /* JADX INFO: renamed from: a */
    private void m18652a(int i) {
        if ((this.f21742k == 3 && this.f21743l == 0) || this.f21743l == i) {
            return;
        }
        this.f21743l = i;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f21738g;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageScrollStateChanged(i);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m18655b(int i) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f21738g;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageSelected(i);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m18653a(int i, float f, int i2) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f21738g;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageScrolled(i, f, i2);
        }
    }

    /* JADX INFO: renamed from: l */
    private int m18659l() {
        return this.f21741j.findFirstVisibleItemPosition();
    }

    public static final class ScrollEventValues {

        /* JADX INFO: renamed from: a */
        int f21751a;

        /* JADX INFO: renamed from: b */
        float f21752b;

        /* JADX INFO: renamed from: c */
        int f21753c;

        /* JADX INFO: renamed from: a */
        public void m18670a() {
            this.f21751a = -1;
            this.f21752b = 0.0f;
            this.f21753c = 0;
        }
    }
}
