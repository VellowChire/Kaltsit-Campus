package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.smartdigimkt.p1330g2.C17946a0;
import com.smartdigimkt.p1330g2.C17948b0;
import com.smartdigimkt.p1330g2.C17950c0;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1396r1.InterfaceC18675m6;
import com.smartdigimkt.p1396r1.InterfaceC18683n6;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SwipeOverlayView extends FrameLayout {
    public static final int SWIPE_TYPE_ALL_DIRECTION = 3;
    public static final int SWIPE_TYPE_HORIZONTAL = 1;
    public static final int SWIPE_TYPE_VERTICAL = 2;

    /* JADX INFO: renamed from: a */
    public int f69481a;

    /* JADX INFO: renamed from: b */
    public int f69482b;

    /* JADX INFO: renamed from: c */
    public boolean f69483c;

    /* JADX INFO: renamed from: d */
    public boolean f69484d;

    /* JADX INFO: renamed from: e */
    public boolean f69485e;

    /* JADX INFO: renamed from: f */
    public List f69486f;

    /* JADX INFO: renamed from: g */
    public float f69487g;

    /* JADX INFO: renamed from: h */
    public float f69488h;

    /* JADX INFO: renamed from: i */
    public long f69489i;

    /* JADX INFO: renamed from: j */
    public InterfaceC18683n6 f69490j;

    /* JADX INFO: renamed from: k */
    public InterfaceC18675m6 f69491k;

    public SwipeOverlayView(Context context) {
        super(context);
        setBackgroundColor(0);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77804a(float f, float f2) {
        try {
            List list = this.f69486f;
            if (list != null && !list.isEmpty()) {
                getLocationOnScreen(new int[2]);
                int i = (int) (r2[0] + f);
                int i2 = (int) (r2[1] + f2);
                this.f69486f.size();
                for (int i3 = 0; i3 < this.f69486f.size(); i3++) {
                    View view = (View) this.f69486f.get(i3);
                    if (view != null) {
                        if (view.getVisibility() != 0) {
                            view.getVisibility();
                        } else {
                            int[] iArr = new int[2];
                            view.getLocationOnScreen(iArr);
                            int i4 = iArr[0];
                            int i5 = iArr[1];
                            int width = view.getWidth() + i4;
                            int height = view.getHeight() + i5;
                            if (i >= i4 && i < width && i2 >= i5 && i2 < height) {
                                return true;
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public boolean checkSwipeTrigger(float f, float f2) {
        int i = this.f69481a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                if (Math.sqrt((f2 * f2) + (f * f)) < this.f69482b) {
                    return false;
                }
            } else if (Math.abs(f2) < this.f69482b) {
                return false;
            }
        } else if (Math.abs(f) < this.f69482b) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        if (r6.getY() >= (getHeight() / 2)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        if (r6 <= r1) goto L29;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        if (motionEvent.getAction() != 0) {
            return this.f69484d;
        }
        List list = this.f69486f;
        if (list != null && !list.isEmpty() && m77804a(motionEvent.getX(), motionEvent.getY())) {
            this.f69484d = false;
            return false;
        }
        if (this.f69485e) {
            if (!(!AbstractC19247k.m78340f(getContext()))) {
                float width = getWidth() / 4.0f;
                float f = (r1 * 3) / 4.0f;
                float x = motionEvent.getX();
                if (x >= width) {
                }
                this.f69484d = false;
                return false;
            }
        }
        this.f69484d = true;
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null || !this.f69484d) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f69487g = motionEvent.getX();
            this.f69488h = motionEvent.getY();
            this.f69489i = System.currentTimeMillis();
            this.f69483c = false;
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                if (this.f69483c) {
                    return true;
                }
                if (checkSwipeTrigger(motionEvent.getX() - this.f69487g, motionEvent.getY() - this.f69488h)) {
                    this.f69483c = true;
                    InterfaceC18683n6 interfaceC18683n6 = this.f69490j;
                    if (interfaceC18683n6 != null) {
                        C17950c0 c17950c0 = ((C17946a0) interfaceC18683n6).f66446a;
                        c17950c0.getClass();
                        try {
                            InterfaceC17953e interfaceC17953e = c17950c0.f66470h;
                            if (interfaceC17953e != null) {
                                interfaceC17953e.mo76567a(18, 51);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        if (m77804a(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long jCurrentTimeMillis = System.currentTimeMillis();
        float f = x - this.f69487g;
        float f2 = y - this.f69488h;
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        long j = jCurrentTimeMillis - this.f69489i;
        if (fSqrt > 10.0f || j > 300) {
            return false;
        }
        InterfaceC18675m6 interfaceC18675m6 = this.f69491k;
        if (interfaceC18675m6 != null) {
            C17950c0 c17950c02 = ((C17948b0) interfaceC18675m6).f66449a;
            c17950c02.getClass();
            try {
                InterfaceC17953e interfaceC17953e2 = c17950c02.f66470h;
                if (interfaceC17953e2 != null) {
                    interfaceC17953e2.mo76567a(1, 3);
                }
            } catch (Throwable unused2) {
            }
        }
        return true;
    }

    public void setEndCardClickArea(int i) {
        this.f69485e = i == 1;
    }

    public void setExcludeViews(List<View> list) {
        if (list != null) {
            this.f69486f = list;
        }
    }

    public void setOnCommonClickListener(InterfaceC18675m6 interfaceC18675m6) {
        this.f69491k = interfaceC18675m6;
    }

    public void setOnSwipeClickListener(InterfaceC18683n6 interfaceC18683n6) {
        this.f69490j = interfaceC18683n6;
    }

    public void setSwipeThreshold(int i) {
        this.f69482b = i;
    }

    public void setSwipeType(int i) {
        this.f69481a = i;
    }
}
