package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.content.Context;
import android.graphics.Color;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.k */
/* JADX INFO: loaded from: classes7.dex */
public class C23320k {

    /* JADX INFO: renamed from: a */
    private int f72870a;

    /* JADX INFO: renamed from: b */
    private int f72871b;

    /* JADX INFO: renamed from: c */
    private boolean f72872c;

    /* JADX INFO: renamed from: d */
    private Context f72873d;

    /* JADX INFO: renamed from: e */
    private WindowManager f72874e;

    /* JADX INFO: renamed from: f */
    private View f72875f;

    /* JADX INFO: renamed from: g */
    private b f72876g;

    /* JADX INFO: renamed from: h */
    private a f72877h;

    /* JADX INFO: renamed from: i */
    boolean f72878i = false;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.k$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m80120a();
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.k$b */
    public class b extends FrameLayout {
        public b(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            KeyEvent.DispatcherState keyDispatcherState;
            if (keyEvent.getKeyCode() == 4 && getKeyDispatcherState() != null) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() != 1 || (keyDispatcherState = getKeyDispatcherState()) == null || !keyDispatcherState.isTracking(keyEvent) || keyEvent.isCanceled()) {
                    return super.dispatchKeyEvent(keyEvent);
                }
                C23320k c23320k = C23320k.this;
                if (c23320k.f72878i) {
                    c23320k.m80116a();
                }
                return true;
            }
            return super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return super.dispatchTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if ((motionEvent.getAction() != 0 || (x >= 0 && x < getWidth() && y >= 0 && y < getHeight())) && motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            return true;
        }
    }

    public C23320k(int i, int i2) {
        this.f72870a = i;
        this.f72871b = i2;
    }

    public C23320k(View view, int i, int i2) {
        this.f72870a = -2;
        this.f72871b = -2;
        if (view != null) {
            Context context = view.getContext();
            this.f72873d = context;
            this.f72874e = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        }
        m80117a(view);
        this.f72870a = i;
        this.f72871b = i2;
    }

    /* JADX INFO: renamed from: a */
    private int m80110a(int i) {
        return (i & (-8815129)) | 1073742368;
    }

    /* JADX INFO: renamed from: a */
    private WindowManager.LayoutParams m80111a(IBinder iBinder) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.flags = m80110a(layoutParams.flags);
        layoutParams.type = 1000;
        layoutParams.token = iBinder;
        layoutParams.format = -3;
        layoutParams.setTitle("PopupWindow:" + Integer.toHexString(hashCode()));
        return layoutParams;
    }

    /* JADX INFO: renamed from: a */
    private b m80112a(View view, int i) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = C23326q.m80167j(view.getContext());
        layoutParams.gravity = i;
        b bVar = new b(this.f72873d);
        bVar.addView(view, layoutParams);
        bVar.setClipChildren(false);
        bVar.setClipToPadding(false);
        bVar.invalidate();
        bVar.setBackgroundColor(Color.parseColor("#A6020202"));
        return bVar;
    }

    /* JADX INFO: renamed from: a */
    private void m80113a(View view, ViewGroup viewGroup, View view2) {
        if (view.getParent() != null) {
            this.f72874e.removeViewImmediate(view);
        }
        if (viewGroup != null) {
            viewGroup.removeView(view2);
        }
        ((ViewGroup) view2).removeAllViews();
        this.f72876g = null;
        this.f72875f = null;
        this.f72873d = null;
    }

    /* JADX INFO: renamed from: a */
    private void m80114a(WindowManager.LayoutParams layoutParams) {
        Context context = this.f72873d;
        if (context != null) {
            layoutParams.packageName = context.getPackageName();
        }
        this.f72874e.addView(this.f72876g, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    private void m80115b(WindowManager.LayoutParams layoutParams) {
        View view = this.f72875f;
        if (view == null || this.f72873d == null || this.f72874e == null) {
            throw new IllegalStateException("You must specify a valid content view by calling setContentView() before attempting to show the popup.");
        }
        this.f72876g = m80112a(view, layoutParams.gravity);
    }

    /* JADX INFO: renamed from: a */
    public void m80116a() {
        synchronized (this) {
            try {
                if (m80119b()) {
                    b bVar = this.f72876g;
                    View view = this.f72875f;
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    this.f72872c = false;
                    m80113a(bVar, viewGroup, view);
                    a aVar = this.f72877h;
                    if (aVar != null) {
                        aVar.m80120a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80117a(View view) {
        if (m80119b()) {
            return;
        }
        this.f72875f = view;
        if (this.f72873d == null && view != null) {
            this.f72873d = view.getContext();
        }
        if (this.f72874e != null || this.f72875f == null) {
            return;
        }
        this.f72874e = (WindowManager) this.f72873d.getSystemService(AtomString.ATOM_EXT_window);
    }

    /* JADX INFO: renamed from: b */
    public void m80118b(View view, int i) {
        synchronized (this) {
            try {
                if (!m80119b() && this.f72875f != null) {
                    this.f72872c = true;
                    WindowManager.LayoutParams layoutParamsM80111a = m80111a(view.getWindowToken());
                    if (i != 0) {
                        layoutParamsM80111a.gravity = i;
                    }
                    m80115b(layoutParamsM80111a);
                    layoutParamsM80111a.x = 0;
                    layoutParamsM80111a.y = 0;
                    m80114a(layoutParamsM80111a);
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m80119b() {
        return this.f72872c;
    }
}
