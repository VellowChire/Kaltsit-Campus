package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.ef */
/* JADX INFO: compiled from: IndoorFloorSwitchView.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3917ef extends ScrollView {

    /* JADX INFO: renamed from: b */
    public int f6380b;

    /* JADX INFO: renamed from: c */
    public Context f6381c;

    /* JADX INFO: renamed from: d */
    public LinearLayout f6382d;

    /* JADX INFO: renamed from: e */
    public int f6383e;

    /* JADX INFO: renamed from: f */
    public List<String> f6384f;

    /* JADX INFO: renamed from: g */
    public int f6385g;

    /* JADX INFO: renamed from: h */
    public int f6386h;

    /* JADX INFO: renamed from: i */
    public Bitmap f6387i;

    /* JADX INFO: renamed from: j */
    public int f6388j;

    /* JADX INFO: renamed from: k */
    public int f6389k;

    /* JADX INFO: renamed from: l */
    public int f6390l;

    /* JADX INFO: renamed from: m */
    public int f6391m;

    /* JADX INFO: renamed from: n */
    public int f6392n;

    /* JADX INFO: renamed from: o */
    public int f6393o;

    /* JADX INFO: renamed from: p */
    public Runnable f6394p;

    /* JADX INFO: renamed from: q */
    public int f6395q;

    /* JADX INFO: renamed from: r */
    public a f6396r;

    /* JADX INFO: renamed from: com.amap.api.col.3l.ef$a */
    /* JADX INFO: compiled from: IndoorFloorSwitchView.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo4072a(int i);
    }

    public C3917ef(Context context) {
        super(context);
        this.f6383e = 0;
        this.f6385g = -1;
        this.f6387i = null;
        this.f6388j = Color.parseColor("#eeffffff");
        this.f6389k = Color.parseColor("#44383838");
        this.f6390l = 4;
        this.f6391m = 1;
        this.f6380b = 1;
        this.f6395q = 50;
        m4057a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m4057a(Context context) {
        this.f6381c = context;
        setVerticalScrollBarEnabled(false);
        try {
            if (this.f6387i == null) {
                InputStream inputStreamOpen = C3902dr.m3890a(context).open("map_indoor_select.png");
                this.f6387i = BitmapFactory.decodeStream(inputStreamOpen);
                inputStreamOpen.close();
            }
        } catch (Throwable unused) {
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.f6382d = linearLayout;
        linearLayout.setOrientation(1);
        addView(this.f6382d);
        this.f6394p = new Runnable() { // from class: com.amap.api.col.3l.ef.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C3917ef.this.f6393o - C3917ef.this.getScrollY() == 0) {
                    if (C3917ef.this.f6383e == 0) {
                        return;
                    }
                    final int i = C3917ef.this.f6393o % C3917ef.this.f6383e;
                    final int i2 = C3917ef.this.f6393o / C3917ef.this.f6383e;
                    if (i != 0) {
                        if (i > C3917ef.this.f6383e / 2) {
                            C3917ef.this.post(new Runnable() { // from class: com.amap.api.col.3l.ef.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C3917ef c3917ef = C3917ef.this;
                                    c3917ef.smoothScrollTo(0, (c3917ef.f6393o - i) + C3917ef.this.f6383e);
                                    C3917ef c3917ef2 = C3917ef.this;
                                    c3917ef2.f6380b = i2 + c3917ef2.f6391m + 1;
                                    C3917ef.this.m4067f();
                                }
                            });
                            return;
                        } else {
                            C3917ef.this.post(new Runnable() { // from class: com.amap.api.col.3l.ef.1.2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C3917ef c3917ef = C3917ef.this;
                                    c3917ef.smoothScrollTo(0, c3917ef.f6393o - i);
                                    C3917ef c3917ef2 = C3917ef.this;
                                    c3917ef2.f6380b = i2 + c3917ef2.f6391m;
                                    C3917ef.this.m4067f();
                                }
                            });
                            return;
                        }
                    }
                    C3917ef c3917ef = C3917ef.this;
                    c3917ef.f6380b = i2 + c3917ef.f6391m;
                    C3917ef.this.m4067f();
                    return;
                }
                C3917ef c3917ef2 = C3917ef.this;
                c3917ef2.f6393o = c3917ef2.getScrollY();
                C3917ef c3917ef3 = C3917ef.this;
                c3917ef3.postDelayed(c3917ef3.f6394p, C3917ef.this.f6395q);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public final void m4064c() {
        this.f6393o = getScrollY();
        postDelayed(this.f6394p, this.f6395q);
    }

    /* JADX INFO: renamed from: d */
    public final void m4065d() {
        List<String> list = this.f6384f;
        if (list == null || list.size() == 0) {
            return;
        }
        this.f6382d.removeAllViews();
        this.f6392n = (this.f6391m * 2) + 1;
        for (int size = this.f6384f.size() - 1; size >= 0; size--) {
            this.f6382d.addView(m4062b(this.f6384f.get(size)));
        }
        m4056a(0);
    }

    /* JADX INFO: renamed from: b */
    public final TextView m4062b(String str) {
        TextView textView = new TextView(this.f6381c);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        textView.setSingleLine(true);
        textView.setTextSize(2, 16.0f);
        textView.setText(str);
        textView.setGravity(17);
        textView.getPaint().setFakeBoldText(true);
        int iM4039a = m4039a(this.f6381c, 8.0f);
        int iM4039a2 = m4039a(this.f6381c, 6.0f);
        textView.setPadding(iM4039a, iM4039a2, iM4039a, iM4039a2);
        if (this.f6383e == 0) {
            this.f6383e = m4040a(textView);
            this.f6382d.setLayoutParams(new FrameLayout.LayoutParams(-2, this.f6383e * this.f6392n));
            setLayoutParams(new LinearLayout.LayoutParams(-2, this.f6383e * this.f6392n));
        }
        return textView;
    }

    /* JADX INFO: renamed from: a */
    public final void m4056a(int i) {
        int i2 = this.f6383e;
        if (i2 == 0) {
            return;
        }
        int i3 = this.f6391m;
        int i4 = (i / i2) + i3;
        int i5 = i % i2;
        int i6 = i / i2;
        if (i5 == 0) {
            i4 = i6 + i3;
        } else if (i5 > i2 / 2) {
            i4 = i6 + i3 + 1;
        }
        int childCount = this.f6382d.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            TextView textView = (TextView) this.f6382d.getChildAt(i7);
            if (textView == null) {
                return;
            }
            if (i4 == i7) {
                textView.setTextColor(Color.parseColor("#0288ce"));
            } else {
                textView.setTextColor(Color.parseColor("#bbbbbb"));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4061a(String[] strArr) {
        if (this.f6384f == null) {
            this.f6384f = new ArrayList();
        }
        this.f6384f.clear();
        for (String str : strArr) {
            this.f6384f.add(str);
        }
        for (int i = 0; i < this.f6391m; i++) {
            this.f6384f.add(0, "");
            this.f6384f.add("");
        }
        m4065d();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f6388j = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m4055a() {
        Bitmap bitmap = this.f6387i;
        if (bitmap != null && !bitmap.isRecycled()) {
            C3908dx.m3950a(this.f6387i);
            this.f6387i = null;
        }
        if (this.f6396r != null) {
            this.f6396r = null;
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f6386h == 0) {
            try {
                WindowManager windowManager = (WindowManager) this.f6381c.getSystemService(AtomString.ATOM_EXT_window);
                if (windowManager != null) {
                    this.f6386h = windowManager.getDefaultDisplay().getWidth();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        super.setBackgroundDrawable(new Drawable() { // from class: com.amap.api.col.3l.ef.2
            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return 0;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i) {
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                try {
                    m4069a(canvas);
                    m4070b(canvas);
                    m4071c(canvas);
                } catch (Throwable unused) {
                }
            }

            /* JADX INFO: renamed from: a */
            public final void m4069a(Canvas canvas) {
                canvas.drawColor(C3917ef.this.f6388j);
            }

            /* JADX INFO: renamed from: b */
            public final void m4070b(Canvas canvas) {
                Paint paint = new Paint();
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                rect.left = 0;
                rect.top = 0;
                rect.right = C3917ef.this.f6387i.getWidth();
                rect.bottom = C3917ef.this.f6387i.getHeight();
                rect2.left = 0;
                rect2.top = C3917ef.this.m4066e()[0];
                rect2.right = C3917ef.this.f6386h;
                rect2.bottom = C3917ef.this.m4066e()[1];
                canvas.drawBitmap(C3917ef.this.f6387i, rect, rect2, paint);
            }

            /* JADX INFO: renamed from: c */
            public final void m4071c(Canvas canvas) {
                Paint paint = new Paint();
                Rect clipBounds = canvas.getClipBounds();
                paint.setColor(C3917ef.this.f6389k);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(C3917ef.this.f6390l);
                canvas.drawRect(clipBounds, paint);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final int[] m4066e() {
        int i = this.f6383e;
        int i2 = this.f6391m;
        return new int[]{i * i2, i * (i2 + 1)};
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f6386h = i;
        try {
            setBackgroundDrawable(null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        m4056a(i2);
        if (i2 > i4) {
            this.f6385g = 1;
        } else {
            this.f6385g = 0;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4067f() {
        a aVar = this.f6396r;
        if (aVar != null) {
            try {
                aVar.mo4072a(m4068g());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4059a(String str) {
        List<String> list = this.f6384f;
        if (list == null || list.size() == 0) {
            return;
        }
        int iIndexOf = this.f6384f.indexOf(str);
        int size = this.f6384f.size();
        final int i = ((size - r1) - 1) - iIndexOf;
        this.f6380b = this.f6391m + i;
        post(new Runnable() { // from class: com.amap.api.col.3l.ef.3
            @Override // java.lang.Runnable
            public final void run() {
                C3917ef c3917ef = C3917ef.this;
                c3917ef.smoothScrollTo(0, i * c3917ef.f6383e);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final int m4068g() {
        List<String> list = this.f6384f;
        if (list == null || list.size() == 0) {
            return 0;
        }
        return Math.min(this.f6384f.size() - (this.f6391m * 2), Math.max(0, ((this.f6384f.size() - 1) - this.f6380b) - this.f6391m));
    }

    @Override // android.widget.ScrollView
    public void fling(int i) {
        super.fling(i / 3);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            m4064c();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: a */
    public final void m4058a(a aVar) {
        this.f6396r = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static int m4039a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static int m4040a(View view) {
        m4044b(view);
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: b */
    public static void m4044b(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
    }

    /* JADX INFO: renamed from: a */
    public final void m4060a(boolean z) {
        setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4063b() {
        return getVisibility() == 0;
    }
}
