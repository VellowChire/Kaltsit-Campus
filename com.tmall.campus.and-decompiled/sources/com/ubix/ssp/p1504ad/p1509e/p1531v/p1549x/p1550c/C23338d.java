package com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c.p1551f.C23340a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c.p1551f.C23341b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.c.d */
/* JADX INFO: loaded from: classes7.dex */
public class C23338d implements Serializable {

    /* JADX INFO: renamed from: a */
    private long f73040a;

    /* JADX INFO: renamed from: b */
    private String f73041b;

    /* JADX INFO: renamed from: c */
    private String f73042c;

    /* JADX INFO: renamed from: d */
    private String f73043d;

    /* JADX INFO: renamed from: e */
    private float f73044e;

    /* JADX INFO: renamed from: f */
    private int f73045f;

    /* JADX INFO: renamed from: g */
    private int f73046g;

    /* JADX INFO: renamed from: h */
    private int f73047h;

    /* JADX INFO: renamed from: i */
    private double f73048i;

    /* JADX INFO: renamed from: j */
    private int f73049j;

    /* JADX INFO: renamed from: k */
    private boolean f73050k;

    /* JADX INFO: renamed from: l */
    private List<C23341b> f73051l;

    /* JADX INFO: renamed from: m */
    Set<String> f73052m;

    public C23338d(View view) {
        Rect rectM80268a;
        this.f73050k = false;
        this.f73051l = null;
        this.f73052m = null;
        try {
            this.f73040a = System.currentTimeMillis();
            this.f73051l = new ArrayList();
            this.f73052m = new HashSet();
            this.f73041b = view.getWidth() + "x" + view.getHeight();
            Rect rectM80279a = C23339e.m80279a(view);
            Point point = new Point();
            point.x = rectM80279a.left;
            point.y = rectM80279a.top;
            this.f73042c = point.x + "x" + point.y;
            if (!m80271a(view) && (rectM80268a = m80268a(view, rectM80279a)) != null) {
                rectM80279a = rectM80268a;
            }
            this.f73044e = view.getAlpha();
            this.f73045f = view.isShown() ? 1 : 0;
            Rect rectM80278a = C23339e.m80278a(view.getContext());
            Rect rect = new Rect();
            rect.setIntersect(rectM80279a, rectM80278a);
            this.f73043d = Math.abs(rect.right - rect.left) + "x" + Math.abs(rect.bottom - rect.top);
            boolean zM80273c = m80273c(view);
            this.f73050k = zM80273c;
            if (zM80273c) {
                m80275e(view);
                double dM80285a = this.f73051l.size() > 0 ? new C23340a().m80285a(this.f73051l) : 0.0d;
                view.getGlobalVisibleRect(new Rect());
                double width = view.getWidth() * view.getHeight();
                this.f73048i = Math.round(((dM80285a + (width - ((double) ((r0.right - r0.left) * (r0.bottom - r0.top))))) / width) * 100.0d) / 100.0d;
            } else {
                this.f73048i = 1.0d;
            }
            this.f73046g = C23339e.m80281b(view) ? 1 : 0;
            this.f73047h = view.hasWindowFocus() ? 1 : 0;
            view.getLocalVisibleRect(new Rect());
            this.f73051l = null;
            this.f73052m = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private int m80267a(View view, ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        int i = 0;
        while (i < childCount && viewGroup.getChildAt(i) != view) {
            i++;
        }
        return i;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    private Rect m80268a(View view, Rect rect) {
        while (view.getParent() instanceof ViewGroup) {
            try {
                view = (ViewGroup) view.getParent();
                Rect rect2 = new Rect();
                view.getGlobalVisibleRect(rect2);
                ViewGroup viewGroup = view.getParent() instanceof ViewGroup ? (ViewGroup) view.getParent() : null;
                if (viewGroup != null && viewGroup.getClipChildren()) {
                    Rect rect3 = new Rect();
                    rect3.setIntersect(rect, rect2);
                    rect = rect3;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return rect;
    }

    /* JADX INFO: renamed from: a */
    private void m80269a(Rect rect, Rect rect2) {
        int iMax = Math.max(rect.left, rect2.left);
        int iMax2 = Math.max(rect.top, rect2.top);
        int iMin = Math.min(rect.right, rect2.right);
        int iMin2 = Math.min(rect.bottom, rect2.bottom);
        this.f73052m.add(iMax + "X" + iMax2 + "X" + Math.abs(iMin - iMax) + "X" + Math.abs(iMin2 - iMax2));
        Rect rect3 = new Rect();
        rect3.setIntersect(rect, rect2);
        C23341b c23341b = new C23341b();
        c23341b.f73075a = (double) rect3.left;
        c23341b.f73076b = (double) rect3.top;
        c23341b.f73077c = (double) rect3.right;
        c23341b.f73078d = (double) rect3.bottom;
        this.f73051l.add(c23341b);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    private void m80270a(View view, View view2) {
        int paddingLeft;
        int paddingTop;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        Point point = new Point();
        view2.getGlobalVisibleRect(rect2, point);
        if ((view2.getParent() instanceof ViewGroup) && (viewGroup = (ViewGroup) view2.getParent()) != null && (viewGroup.getParent() instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewGroup.getParent()) != null && !viewGroup2.getClipChildren()) {
            rect2.left = point.x;
            rect2.top = point.y;
        }
        if (view2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup3 = (ViewGroup) view2.getParent();
            paddingLeft = viewGroup3.getPaddingLeft();
            paddingTop = viewGroup3.getPaddingTop();
        } else {
            paddingLeft = 0;
            paddingTop = 0;
        }
        if (paddingLeft != 0 || paddingTop != 0) {
            Rect rect3 = new Rect();
            view2.getLocalVisibleRect(rect3);
            rect2.left += rect3.left + paddingLeft;
            rect2.top += rect3.top + paddingTop;
        }
        if (Rect.intersects(rect, rect2)) {
            m80269a(rect, rect2);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m80271a(View view) {
        Rect rect;
        try {
            rect = new Rect();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return view.getGlobalVisibleRect(rect, new Point()) && (rect.bottom - rect.top >= view.getMeasuredHeight()) && (rect.right - rect.left >= view.getMeasuredWidth());
    }

    /* JADX INFO: renamed from: b */
    private boolean m80272b(View view) {
        try {
            if (view.getVisibility() != 0) {
                return false;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup.getBackground() != null) {
                    if (viewGroup.getChildCount() < 1) {
                    }
                }
                return false;
            }
            if (view.getAlpha() <= 0.1f) {
                return false;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private boolean m80273c(View view) {
        return view.getGlobalVisibleRect(new Rect(), new Point());
    }

    /* JADX INFO: renamed from: d */
    private boolean m80274d(View view) {
        return view.getGlobalVisibleRect(new Rect()) && m80272b(view);
    }

    /* JADX INFO: renamed from: e */
    private void m80275e(View view) {
        View view2 = view;
        while (view2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            int iM80267a = m80267a(view2, viewGroup);
            int childCount = viewGroup.getChildCount();
            while (true) {
                iM80267a++;
                if (iM80267a < childCount) {
                    View childAt = viewGroup.getChildAt(iM80267a);
                    boolean zM80274d = m80274d(childAt);
                    if (zM80274d) {
                        m80270a(view, childAt);
                        if (childAt instanceof ViewGroup) {
                            m80276a(view, (ViewGroup) childAt, this.f73052m);
                        }
                    } else {
                        this.f73050k = zM80274d;
                    }
                }
            }
            view2 = viewGroup;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80276a(View view, ViewGroup viewGroup, Set<String> set) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (m80274d(childAt)) {
                m80270a(view, childAt);
                if (childAt instanceof ViewGroup) {
                    m80276a(view, (ViewGroup) childAt, set);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m80277a(float f) {
        if (this.f73048i <= f && this.f73045f == 1 && this.f73044e > 0.001d && this.f73046g == 1 && this.f73047h == 1) {
            this.f73049j = 1;
        } else {
            this.f73049j = 0;
        }
        return this.f73049j == 1;
    }

    public String toString() {
        return "[ 2t=" + this.f73040a + ",2k=" + this.f73041b + ",2d=" + this.f73042c + ",2o=" + this.f73043d + ",2n=" + this.f73048i + ",2l=" + this.f73044e + ",2m=" + this.f73045f + ",2r=" + this.f73046g + ",2s=" + this.f73047h + "]";
    }
}
