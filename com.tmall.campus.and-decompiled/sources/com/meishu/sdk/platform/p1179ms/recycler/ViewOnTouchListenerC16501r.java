package com.meishu.sdk.platform.p1179ms.recycler;

import android.view.MotionEvent;
import android.view.View;
import com.meishu.sdk.core.utils.C16122t1;
import com.meishu.sdk.core.utils.LogUtil;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.r */
/* JADX INFO: compiled from: SlideClickTouchEventWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class ViewOnTouchListenerC16501r implements View.OnTouchListener {

    /* JADX INFO: renamed from: m */
    public static final String f61377m = "r";

    /* JADX INFO: renamed from: a */
    public final View f61378a;

    /* JADX INFO: renamed from: b */
    public final List<View> f61379b;

    /* JADX INFO: renamed from: c */
    public boolean f61380c;

    /* JADX INFO: renamed from: d */
    public boolean f61381d;

    /* JADX INFO: renamed from: e */
    public float f61382e;

    /* JADX INFO: renamed from: f */
    public float f61383f;

    /* JADX INFO: renamed from: g */
    public float f61384g;

    /* JADX INFO: renamed from: h */
    public float f61385h;

    /* JADX INFO: renamed from: i */
    public int f61386i;

    /* JADX INFO: renamed from: j */
    public long f61387j;

    /* JADX INFO: renamed from: k */
    public final int f61388k;

    /* JADX INFO: renamed from: l */
    public volatile boolean f61389l;

    public ViewOnTouchListenerC16501r(View view, int i) {
        this(view, i, null);
    }

    /* JADX INFO: renamed from: a */
    public void mo72258a(float f, float f2, long j, float f3, float f4, int i) {
    }

    /* JADX INFO: renamed from: a */
    public void mo72269a(MotionEvent motionEvent) {
    }

    /* JADX INFO: renamed from: b */
    public void m72270b(MotionEvent motionEvent) {
        View view;
        this.f61389l = false;
        this.f61382e = 0.0f;
        this.f61383f = 0.0f;
        this.f61384g = 0.0f;
        this.f61385h = 0.0f;
        this.f61386i = 0;
        if (motionEvent == null) {
            return;
        }
        if (!this.f61381d || (view = this.f61378a) == null || view.isShown()) {
            List<View> list = this.f61379b;
            if (list != null && !list.isEmpty()) {
                List<View> list2 = this.f61379b;
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                if (list2 != null) {
                    try {
                        if (list2.isEmpty()) {
                            return;
                        }
                        Iterator<View> it = list2.iterator();
                        while (it.hasNext()) {
                            if (C16122t1.m71985a(it.next(), rawX, rawY)) {
                            }
                        }
                        return;
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                }
                return;
            }
            this.f61382e = motionEvent.getX();
            this.f61383f = motionEvent.getY();
            this.f61384g = motionEvent.getRawX();
            this.f61385h = motionEvent.getRawY();
            this.f61386i = 0;
            this.f61387j = System.currentTimeMillis();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View view2;
        if (this.f61378a != null && this.f61388k > 0) {
            try {
                if (motionEvent.getAction() == 0) {
                    mo72269a(motionEvent);
                    m72270b(motionEvent);
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    float f = this.f61378a.getContext().getResources().getDisplayMetrics().density;
                    int iMax = (int) Math.max(Math.abs(this.f61384g - motionEvent.getRawX()), Math.abs(this.f61385h - motionEvent.getRawY()));
                    this.f61386i = iMax;
                    if (iMax / f > this.f61388k && this.f61382e > 0.0f && this.f61383f > 0.0f && !this.f61389l) {
                        this.f61389l = true;
                        mo72258a(this.f61382e, this.f61383f, this.f61387j, motionEvent.getX(), motionEvent.getY(), this.f61386i);
                        return this.f61380c;
                    }
                }
            } catch (Throwable th) {
                LogUtil.dev(f61377m, th);
            }
            try {
                if (!this.f61381d || (view2 = this.f61378a) == null || view2.isShown()) {
                    View view3 = this.f61378a;
                    this.f61378a.dispatchTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getX() - view3.getLeft(), motionEvent.getY() - view3.getTop(), motionEvent.getMetaState()));
                }
                return this.f61380c;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public ViewOnTouchListenerC16501r(View view, int i, List<View> list) {
        this.f61380c = true;
        this.f61381d = false;
        this.f61389l = false;
        this.f61378a = view;
        this.f61388k = i;
        this.f61379b = list;
    }
}
