package com.anythink.core.common.inner.mixad.p135f;

import android.view.MotionEvent;
import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.f.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4727b {

    /* JADX INFO: renamed from: a */
    public static int f14018a = 0;

    /* JADX INFO: renamed from: b */
    public static int f14019b = 1;

    /* JADX INFO: renamed from: c */
    public static int f14020c = 2;

    /* JADX INFO: renamed from: d */
    public static int f14021d = 3;

    /* JADX INFO: renamed from: e */
    public static int f14022e = 4;

    /* JADX INFO: renamed from: f */
    public static int f14023f = 5;

    /* JADX INFO: renamed from: g */
    public static int f14024g = 1;

    /* JADX INFO: renamed from: h */
    public static int f14025h = 2;

    /* JADX INFO: renamed from: i */
    private static final String f14026i = "b";

    /* JADX INFO: renamed from: j */
    private List<View> f14027j;

    /* JADX INFO: renamed from: k */
    private View f14028k;

    /* JADX INFO: renamed from: l */
    private View f14029l;

    /* JADX INFO: renamed from: m */
    private View f14030m;

    /* JADX INFO: renamed from: n */
    private float f14031n;

    /* JADX INFO: renamed from: o */
    private float f14032o;

    /* JADX INFO: renamed from: p */
    private float f14033p;

    /* JADX INFO: renamed from: q */
    private float f14034q;

    /* JADX INFO: renamed from: r */
    private int f14035r;

    public /* synthetic */ C4727b(byte b) {
        this();
    }

    private C4727b() {
        this.f14035r = f14018a;
    }

    /* JADX INFO: renamed from: a */
    public final void m11019a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f14035r = f14023f;
            this.f14032o = (int) motionEvent.getRawX();
            this.f14034q = (int) motionEvent.getRawY();
            this.f14031n = (int) motionEvent.getX();
            this.f14033p = (int) motionEvent.getY();
            return;
        }
        if (action == 1 || action == 3) {
            try {
                float f = this.f14032o;
                float f2 = this.f14034q;
                if (m11015a(f, f2, this.f14028k)) {
                    this.f14035r = f14020c;
                    return;
                }
                if (m11015a(f, f2, this.f14029l)) {
                    this.f14035r = f14021d;
                    return;
                }
                if (m11015a(f, f2, this.f14030m)) {
                    this.f14035r = f14022e;
                    return;
                }
                List<View> list = this.f14027j;
                if (list == null || list.size() <= 0) {
                    return;
                }
                for (int i = 0; i < this.f14027j.size(); i++) {
                    if (m11015a(f, f2, this.f14027j.get(i))) {
                        this.f14035r = f14019b;
                        return;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11014a(float f, float f2) {
        if (m11015a(f, f2, this.f14028k)) {
            this.f14035r = f14020c;
            return;
        }
        if (m11015a(f, f2, this.f14029l)) {
            this.f14035r = f14021d;
            return;
        }
        if (m11015a(f, f2, this.f14030m)) {
            this.f14035r = f14022e;
            return;
        }
        List<View> list = this.f14027j;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i = 0; i < this.f14027j.size(); i++) {
            if (m11015a(f, f2, this.f14027j.get(i))) {
                this.f14035r = f14019b;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m11018a() {
        return this.f14035r;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m11015a(float f, float f2, View view) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float f3 = iArr[0];
        float f4 = iArr[1];
        return f >= f3 && f <= ((float) view.getWidth()) + f3 && f2 >= f4 && f2 <= ((float) view.getHeight()) + f4;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.f.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private List<View> f14036a;

        /* JADX INFO: renamed from: b */
        private View f14037b;

        /* JADX INFO: renamed from: c */
        private View f14038c;

        /* JADX INFO: renamed from: d */
        private View f14039d;

        /* JADX INFO: renamed from: a */
        public final a m11021a(List<View> list) {
            this.f14036a = list;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11020a(View view) {
            this.f14037b = view;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m11023b(View view) {
            this.f14038c = view;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m11024c(View view) {
            this.f14039d = view;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C4727b m11022a() {
            C4727b c4727b = new C4727b((byte) 0);
            c4727b.f14027j = this.f14036a;
            c4727b.f14028k = this.f14037b;
            c4727b.f14029l = this.f14038c;
            c4727b.f14030m = this.f14039d;
            return c4727b;
        }
    }
}
