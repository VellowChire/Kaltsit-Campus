package p007cj.mobile;

import android.graphics.Rect;
import android.os.Handler;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.AbsListView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;

/* JADX INFO: loaded from: classes.dex */
public final class _l9 {

    /* JADX INFO: renamed from: _p */
    public static final ConcurrentHashMap f1751_p = new ConcurrentHashMap();

    /* JADX INFO: renamed from: _a */
    public final PtgVideoView f1752_a;

    /* JADX INFO: renamed from: _b */
    public ViewGroup f1753_b;

    /* JADX INFO: renamed from: _c */
    public boolean f1754_c;

    /* JADX INFO: renamed from: _d */
    public int f1755_d;

    /* JADX INFO: renamed from: _e */
    public int f1756_e;

    /* JADX INFO: renamed from: _f */
    public boolean f1757_f;

    /* JADX INFO: renamed from: _g */
    public int f1758_g;

    /* JADX INFO: renamed from: _h */
    public int f1759_h;

    /* JADX INFO: renamed from: _l */
    public Runnable f1763_l;

    /* JADX INFO: renamed from: _i */
    public boolean f1760_i = true;

    /* JADX INFO: renamed from: _j */
    public final ViewTreeObserverOnGlobalLayoutListenerC1635_a f1761_j = new ViewTreeObserverOnGlobalLayoutListenerC1635_a();

    /* JADX INFO: renamed from: _k */
    public final Handler f1762_k = new Handler();

    /* JADX INFO: renamed from: _m */
    public final ViewTreeObserverOnScrollChangedListenerC1636_b f1764_m = new ViewTreeObserverOnScrollChangedListenerC1636_b();

    /* JADX INFO: renamed from: _n */
    public final AtomicInteger f1765_n = new AtomicInteger();

    /* JADX INFO: renamed from: _o */
    public final AtomicBoolean f1766_o = new AtomicBoolean();

    /* JADX INFO: renamed from: cj.mobile._l9$_a */
    public class ViewTreeObserverOnGlobalLayoutListenerC1635_a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC1635_a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            _l9 _l9Var = _l9.this;
            if (_l9Var.f1752_a != null) {
                _l9Var.m871_a();
                _l9 _l9Var2 = _l9.this;
                if (_l9Var2.f1755_d <= 0 || _l9Var2.f1756_e <= 0) {
                    return;
                }
                _l9Var2.f1752_a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._l9$_b */
    public class ViewTreeObserverOnScrollChangedListenerC1636_b implements ViewTreeObserver.OnScrollChangedListener {

        /* JADX INFO: renamed from: cj.mobile._l9$_b$_a */
        public class _a implements Runnable {
            public _a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                _l9 _l9Var = _l9.this;
                ConcurrentHashMap concurrentHashMap = _l9.f1751_p;
                _l9Var.m871_a();
            }
        }

        public ViewTreeObserverOnScrollChangedListenerC1636_b() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            _l9 _l9Var = _l9.this;
            if (_l9Var.f1752_a == null || _l9Var.f1753_b == null) {
                return;
            }
            Runnable runnable = _l9Var.f1763_l;
            if (runnable != null) {
                _l9Var.f1762_k.removeCallbacks(runnable);
            }
            _l9 _l9Var2 = _l9.this;
            _a _aVar = new _a();
            _l9Var2.f1763_l = _aVar;
            _l9Var2.f1762_k.postDelayed(_aVar, 16L);
        }
    }

    public _l9(PtgVideoView ptgVideoView) {
        this.f1752_a = ptgVideoView;
    }

    /* JADX INFO: renamed from: _a */
    public final void m872_a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = f1751_p;
        synchronized (concurrentHashMap) {
            try {
                List<PtgVideoView> list = (List) concurrentHashMap.get(Integer.valueOf(System.identityHashCode(viewGroup)));
                if (list != null && !list.isEmpty()) {
                    PtgVideoView ptgVideoView = null;
                    int i = Integer.MAX_VALUE;
                    for (PtgVideoView ptgVideoView2 : list) {
                        _l9 _l9Var = ptgVideoView2.f2781_k;
                        int i2 = (_l9Var == null || !_l9Var.f1754_c) ? -1 : _l9Var.f1758_g;
                        if (i2 < i && i2 > -1) {
                            ptgVideoView = ptgVideoView2;
                            i = i2;
                        }
                    }
                    for (PtgVideoView ptgVideoView3 : list) {
                        if (ptgVideoView == ptgVideoView3) {
                            m873_a(ptgVideoView3);
                        } else if (ptgVideoView3 != null && 2 != ptgVideoView3.getLastState()) {
                            ptgVideoView3.setLastState(2);
                            ptgVideoView3.m1248_a();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m874_b() {
        try {
            if (this.f1752_a != null) {
                m871_a();
                if (this.f1753_b != null) {
                    this.f1752_a.getViewTreeObserver().addOnScrollChangedListener(this.f1764_m);
                } else {
                    this.f1752_a.getViewTreeObserver().removeOnScrollChangedListener(this.f1764_m);
                }
                this.f1752_a.getViewTreeObserver().addOnGlobalLayoutListener(this.f1761_j);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _c */
    public final void m875_c() {
        try {
            PtgVideoView ptgVideoView = this.f1752_a;
            if (ptgVideoView != null) {
                ViewTreeObserver viewTreeObserver = ptgVideoView.getViewTreeObserver();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    ViewTreeObserverOnScrollChangedListenerC1636_b viewTreeObserverOnScrollChangedListenerC1636_b = this.f1764_m;
                    if (viewTreeObserverOnScrollChangedListenerC1636_b != null) {
                        viewTreeObserver.removeOnScrollChangedListener(viewTreeObserverOnScrollChangedListenerC1636_b);
                    }
                    ViewTreeObserverOnGlobalLayoutListenerC1635_a viewTreeObserverOnGlobalLayoutListenerC1635_a = this.f1761_j;
                    if (viewTreeObserverOnGlobalLayoutListenerC1635_a != null) {
                        viewTreeObserver.removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1635_a);
                    }
                }
                ViewGroup viewGroup = this.f1753_b;
                PtgVideoView ptgVideoView2 = this.f1752_a;
                if (viewGroup != null && ptgVideoView2 != null) {
                    ConcurrentHashMap concurrentHashMap = f1751_p;
                    synchronized (concurrentHashMap) {
                        try {
                            List list = (List) concurrentHashMap.get(Integer.valueOf(System.identityHashCode(viewGroup)));
                            if (list != null && list.contains(ptgVideoView2)) {
                                list.remove(ptgVideoView2);
                                if (2 != ptgVideoView2.getLastState()) {
                                    ptgVideoView2.setLastState(2);
                                    ptgVideoView2.m1248_a();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0065 A[Catch: Exception -> 0x00b5, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x00b5, blocks: (B:8:0x0021, B:9:0x0025, B:11:0x0029, B:16:0x0033, B:21:0x003d, B:26:0x0047, B:57:0x00b2, B:35:0x0065, B:44:0x0083, B:56:0x00ac, B:24:0x0043, B:19:0x0039, B:14:0x002f), top: B:156:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083 A[Catch: Exception -> 0x00b5, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x00b5, blocks: (B:8:0x0021, B:9:0x0025, B:11:0x0029, B:16:0x0033, B:21:0x003d, B:26:0x0047, B:57:0x00b2, B:35:0x0065, B:44:0x0083, B:56:0x00ac, B:24:0x0043, B:19:0x0039, B:14:0x002f), top: B:156:0x0021 }] */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m871_a() {
        ViewGroup viewGroup;
        int i;
        int iSqrt;
        PtgVideoView ptgVideoView = this.f1752_a;
        if (ptgVideoView == null) {
            return;
        }
        this.f1757_f = ptgVideoView.hasWindowFocus();
        this.f1755_d = this.f1752_a.getWidth();
        this.f1756_e = this.f1752_a.getHeight();
        PtgVideoView ptgVideoView2 = this.f1752_a;
        if (ptgVideoView2 == null) {
            viewGroup = null;
        } else {
            try {
                for (ViewParent parent = ptgVideoView2.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                    ViewGroup viewGroup2 = (ViewGroup) parent;
                    if (viewGroup2 == null || !(viewGroup2 instanceof ScrollView)) {
                        ViewGroup viewGroup3 = (ViewGroup) parent;
                        if (viewGroup3 == null || !(viewGroup3 instanceof HorizontalScrollView)) {
                            ViewGroup viewGroup4 = (ViewGroup) parent;
                            if (viewGroup4 == null || !(viewGroup4 instanceof AbsListView)) {
                                ViewGroup viewGroup5 = (ViewGroup) parent;
                                if (viewGroup5 != null) {
                                    try {
                                        int i2 = RecyclerView.HORIZONTAL;
                                    } catch (Exception unused) {
                                    }
                                    if (!RecyclerView.class.isInstance(viewGroup5)) {
                                        try {
                                            if (Class.forName("android.support.v7.widget.RecyclerView").isInstance(viewGroup5)) {
                                            }
                                        } catch (Exception unused2) {
                                        }
                                    }
                                } else {
                                    ViewGroup viewGroup6 = (ViewGroup) parent;
                                    if (viewGroup6 != null) {
                                        try {
                                            int i3 = NestedScrollView.$r8$clinit;
                                        } catch (Exception unused3) {
                                        }
                                        if (!NestedScrollView.class.isInstance(viewGroup6)) {
                                            try {
                                                if (Class.forName("android.support.v4.widget.NestedScrollView").isInstance(viewGroup6)) {
                                                }
                                            } catch (Exception unused4) {
                                            }
                                        }
                                    } else {
                                        ViewGroup viewGroup7 = (ViewGroup) parent;
                                        if (viewGroup7 != null) {
                                            try {
                                                int i4 = ViewPager.SCROLL_STATE_IDLE;
                                            } catch (Exception unused5) {
                                            }
                                            if (!ViewPager.class.isInstance(viewGroup7)) {
                                                try {
                                                    int i5 = ViewPager2.ORIENTATION_HORIZONTAL;
                                                } catch (Exception unused6) {
                                                }
                                                if (!ViewPager2.class.isInstance(viewGroup7)) {
                                                    try {
                                                        if (Class.forName("android.support.v4.view.ViewPager").isInstance(viewGroup7)) {
                                                        }
                                                    } catch (Exception unused7) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    viewGroup = (ViewGroup) parent;
                }
            } catch (Exception unused8) {
            }
            viewGroup = null;
        }
        this.f1753_b = viewGroup;
        int i6 = this.f1755_d;
        if (i6 <= 0 || (i = this.f1756_e) <= 0) {
            return;
        }
        if (this.f1752_a != null) {
            Rect rect = new Rect();
            if (this.f1752_a.getGlobalVisibleRect(rect)) {
                this.f1754_c = ((float) (rect.height() * rect.width())) > ((float) (i6 * i)) * 0.5f;
            } else {
                this.f1754_c = false;
            }
        }
        if (!this.f1766_o.get() && this.f1757_f && this.f1754_c) {
            this.f1766_o.set(true);
        }
        ViewGroup viewGroup8 = this.f1753_b;
        if (viewGroup8 == null) {
            m873_a(this.f1752_a);
            return;
        }
        if (this.f1754_c) {
            PtgVideoView ptgVideoView3 = this.f1752_a;
            if (ptgVideoView3 != null && ptgVideoView3.getVisibility() == 0) {
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                try {
                    viewGroup8.getLocationOnScreen(iArr);
                    ptgVideoView3.getLocationOnScreen(iArr2);
                    int width = (viewGroup8.getWidth() / 2) + iArr[0];
                    int height = (viewGroup8.getHeight() / 2) + iArr[1];
                    int width2 = ((ptgVideoView3.getWidth() / 2) + iArr2[0]) - width;
                    int height2 = ((ptgVideoView3.getHeight() / 2) + iArr2[1]) - height;
                    iSqrt = (int) Math.sqrt((height2 * height2) + (width2 * width2));
                } catch (Exception unused9) {
                    iSqrt = 0;
                }
            } else {
                iSqrt = 0;
            }
            this.f1758_g = iSqrt;
            boolean z = iSqrt != this.f1759_h;
            this.f1759_h = iSqrt;
            ViewGroup viewGroup9 = this.f1753_b;
            PtgVideoView ptgVideoView4 = this.f1752_a;
            ConcurrentHashMap concurrentHashMap = f1751_p;
            synchronized (concurrentHashMap) {
                try {
                    int iIdentityHashCode = System.identityHashCode(viewGroup9);
                    List arrayList = (List) concurrentHashMap.get(Integer.valueOf(iIdentityHashCode));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        concurrentHashMap.put(Integer.valueOf(iIdentityHashCode), arrayList);
                    }
                    if (!arrayList.contains(ptgVideoView4)) {
                        arrayList.add(ptgVideoView4);
                    }
                } finally {
                }
            }
            if (z) {
                m872_a(this.f1753_b);
                return;
            }
            return;
        }
        PtgVideoView ptgVideoView5 = this.f1752_a;
        if (ptgVideoView5 == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap2 = f1751_p;
        synchronized (concurrentHashMap2) {
            try {
                List list = (List) concurrentHashMap2.get(Integer.valueOf(System.identityHashCode(viewGroup8)));
                if (list != null && list.contains(ptgVideoView5)) {
                    list.remove(ptgVideoView5);
                    if (2 != ptgVideoView5.getLastState()) {
                        ptgVideoView5.setLastState(2);
                        ptgVideoView5.m1248_a();
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m873_a(PtgVideoView ptgVideoView) {
        PtgCoreVideo ptgCoreVideo;
        if (!this.f1760_i || ptgVideoView == null || !_in.m796_a(ptgVideoView.f2772_b) || (ptgCoreVideo = ptgVideoView.f2780_j) == null || ptgCoreVideo.getCurrStatus() == 7 || ptgVideoView.f2780_j.getCurrStatus() == 3 || 1 == ptgVideoView.getLastState() || !ptgVideoView.hasWindowFocus()) {
            return;
        }
        ptgVideoView.setLastState(1);
        _fv.f1043_a.post(new _l0(ptgVideoView));
    }
}
