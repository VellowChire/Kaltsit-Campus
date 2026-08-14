package com.octopus.p1218ad.internal.p1264e;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.p1219a.C17088d;
import com.octopus.p1218ad.p1232d.C17187i;

/* JADX INFO: renamed from: com.octopus.ad.internal.e.h */
/* JADX INFO: compiled from: ViewTouchListener.java */
/* JADX INFO: loaded from: classes6.dex */
public class ViewOnTouchListenerC17294h implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    private long f64140a;

    /* JADX INFO: renamed from: b */
    private float f64141b;

    /* JADX INFO: renamed from: c */
    private float f64142c;

    /* JADX INFO: renamed from: d */
    private boolean f64143d;

    /* JADX INFO: renamed from: e */
    private boolean f64144e = false;

    /* JADX INFO: renamed from: f */
    private final boolean f64145f;

    /* JADX INFO: renamed from: g */
    private final a f64146g;

    /* JADX INFO: renamed from: h */
    private final C17088d f64147h;

    /* JADX INFO: renamed from: com.octopus.ad.internal.e.h$a */
    /* JADX INFO: compiled from: ViewTouchListener.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo74314a(View view, C17088d c17088d);
    }

    public ViewOnTouchListenerC17294h(View view, boolean z, a aVar) {
        this.f64145f = z;
        this.f64146g = aVar;
        C17088d c17088d = new C17088d(1);
        this.f64147h = c17088d;
        if (view != null && view.getWidth() > 0 && view.getHeight() > 0) {
            c17088d.m73926e(view.getWidth());
            c17088d.m73928f(view.getHeight());
        } else {
            c17088d.m73926e(ViewUtil.getScreenWidth(C17306q.m75560a().m75598l()));
            c17088d.m73928f(ViewUtil.getScreenHeight(C17306q.m75560a().m75598l()));
        }
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f64140a = System.currentTimeMillis();
            this.f64141b = motionEvent.getX();
            this.f64142c = motionEvent.getY();
            this.f64147h.m73913a((int) motionEvent.getRawX());
            this.f64147h.m73917b((int) motionEvent.getRawY());
            this.f64147h.m73915a(String.valueOf(System.currentTimeMillis()));
            this.f64147h.m73924d(String.valueOf(System.currentTimeMillis()));
            this.f64147h.m73921c(String.valueOf(System.currentTimeMillis() / 1000));
            this.f64143d = true;
            if (this.f64145f && !this.f64144e) {
                int iM74540a = C17187i.m74540a(150) + 50;
                this.f64147h.m73920c((int) motionEvent.getRawX());
                this.f64147h.m73923d((int) motionEvent.getRawY());
                this.f64147h.m73918b(String.valueOf(System.currentTimeMillis() + ((long) iM74540a)));
                m75508a(view);
                this.f64144e = true;
            }
        } else if (action != 1) {
            if (action == 2 && this.f64143d && m75507a(this.f64141b, this.f64142c, motionEvent.getX(), motionEvent.getY()) > 15.0f) {
                this.f64143d = false;
            }
        } else if (System.currentTimeMillis() - this.f64140a < 1000 && this.f64143d && (!this.f64145f || this.f64144e)) {
            this.f64147h.m73920c((int) motionEvent.getRawX());
            this.f64147h.m73923d((int) motionEvent.getRawY());
            this.f64147h.m73918b(String.valueOf(System.currentTimeMillis()));
            m75508a(view);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m75508a(View view) {
        a aVar = this.f64146g;
        if (aVar != null) {
            aVar.mo74314a(view, this.f64147h);
        }
    }

    /* JADX INFO: renamed from: a */
    public static float m75507a(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return m75506a((float) Math.sqrt((f5 * f5) + (f6 * f6)));
    }

    /* JADX INFO: renamed from: a */
    private static float m75506a(float f) {
        return f / C17306q.m75560a().m75605s().density;
    }
}
