package com.ubix.ssp.p1504ad.p1509e.p1530u;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.p1504ad.p1509e.C23173e;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23320k;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.a */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnClickListenerC23262a extends AbstractViewOnClickListenerC23267f implements View.OnClickListener {

    /* JADX INFO: renamed from: A */
    int f72590A;

    /* JADX INFO: renamed from: g */
    private ImageView f72591g;

    /* JADX INFO: renamed from: h */
    private TextView f72592h;

    /* JADX INFO: renamed from: i */
    private TextView f72593i;

    /* JADX INFO: renamed from: j */
    private TextView f72594j;

    /* JADX INFO: renamed from: k */
    private ImageView f72595k;

    /* JADX INFO: renamed from: l */
    private int f72596l;

    /* JADX INFO: renamed from: m */
    Matrix f72597m;

    /* JADX INFO: renamed from: n */
    float f72598n;

    /* JADX INFO: renamed from: o */
    float f72599o;

    /* JADX INFO: renamed from: p */
    long f72600p;

    /* JADX INFO: renamed from: q */
    HandlerThread f72601q;

    /* JADX INFO: renamed from: r */
    private Handler f72602r;

    /* JADX INFO: renamed from: s */
    Bitmap f72603s;

    /* JADX INFO: renamed from: t */
    private int f72604t;

    /* JADX INFO: renamed from: u */
    boolean f72605u;

    /* JADX INFO: renamed from: v */
    int f72606v;

    /* JADX INFO: renamed from: w */
    float f72607w;

    /* JADX INFO: renamed from: x */
    boolean f72608x;

    /* JADX INFO: renamed from: y */
    private boolean f72609y;

    /* JADX INFO: renamed from: z */
    int f72610z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.a$a */
    public class a implements AbstractC23206e.b {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z) {
            C23329t.m80216b("onResourcesLoaded");
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78767a(AdError adError) {
            C23329t.m80216b("onResourcesLoadFailed");
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (ViewOnClickListenerC23262a.this.f72609y) {
                    return;
                }
                ViewOnClickListenerC23262a viewOnClickListenerC23262a = ViewOnClickListenerC23262a.this;
                if (viewOnClickListenerC23262a.f72606v == -99) {
                    viewOnClickListenerC23262a.f72606v = 3;
                }
                if (viewOnClickListenerC23262a.f72606v <= 0) {
                    viewOnClickListenerC23262a.f72602r.postDelayed(this, 1500L);
                    ViewOnClickListenerC23262a.this.f72606v = -99;
                    return;
                }
                if (viewOnClickListenerC23262a.findViewById(10004) != null) {
                    ViewOnClickListenerC23262a viewOnClickListenerC23262a2 = ViewOnClickListenerC23262a.this;
                    if (viewOnClickListenerC23262a2.f72610z * viewOnClickListenerC23262a2.f72590A <= 0) {
                        viewOnClickListenerC23262a2.f72610z = (viewOnClickListenerC23262a2.findViewById(10004).getRight() / 3) * 2;
                        ViewOnClickListenerC23262a viewOnClickListenerC23262a3 = ViewOnClickListenerC23262a.this;
                        viewOnClickListenerC23262a3.f72590A = viewOnClickListenerC23262a3.findViewById(10004).getBottom() - ((ViewOnClickListenerC23262a.this.findViewById(10004).getBottom() - ViewOnClickListenerC23262a.this.findViewById(10004).getTop()) / 2);
                    }
                }
                ViewOnClickListenerC23262a.this.postInvalidate();
                ViewOnClickListenerC23262a.this.f72602r.postDelayed(this, ViewOnClickListenerC23262a.this.f72604t);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public ViewOnClickListenerC23262a(Context context) {
        super(context);
        this.f72597m = new Matrix();
        this.f72598n = 2.5f;
        this.f72599o = 50.0f;
        this.f72601q = new HandlerThread("ConfirmViewDraw");
        this.f72604t = 16;
        this.f72605u = false;
        this.f72606v = 3;
        this.f72607w = 0.2f;
        this.f72609y = false;
        this.f72596l = (int) (((double) Math.min(C23326q.m80161a().m80174h(context), C23326q.m80161a().m80169c(context))) * 0.8d);
        this.f72591g = new ImageView(getContext());
        this.f72595k = new ImageView(getContext());
        this.f72592h = new TextView(getContext());
        this.f72593i = new TextView(getContext());
        this.f72594j = new TextView(getContext());
        this.f72591g.setId(10001);
        this.f72595k.setId(10005);
        this.f72592h.setId(10002);
        this.f72593i.setId(10003);
        this.f72594j.setId(10004);
        this.f72594j.setTextColor(-1);
        this.f72594j.setBackground(C23312c.m79972a(getContext(), -12542209, 6));
        setBackground(C23312c.m79972a(getContext(), -1, 6));
        setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        m79813c();
    }

    /* JADX INFO: renamed from: c */
    private void m79813c() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (((double) this.f72596l) * 0.8d), -2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) (((double) this.f72596l) * 0.8d), -2);
        int i = this.f72596l;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((i / 3) * 2, i / 8);
        this.f72594j.setZ(4.0f);
        addView(this.f72591g);
        addView(this.f72592h, layoutParams);
        addView(this.f72593i, layoutParams2);
        addView(this.f72594j, layoutParams3);
        addView(this.f72595k);
        addView(m79835b(), new ViewGroup.LayoutParams((int) (((double) this.f72596l) * 0.9d), -2));
        this.f72591g.setOnClickListener(this);
        this.f72592h.setOnClickListener(this);
        this.f72593i.setOnClickListener(this);
        this.f72594j.setOnClickListener(this);
        this.f72595k.setOnClickListener(this);
        setOnClickListener(this);
    }

    /* JADX INFO: renamed from: d */
    private void m79814d() {
        try {
            if (this.f72608x) {
                this.f72609y = true;
                HandlerThread handlerThread = this.f72601q;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    /* JADX INFO: renamed from: a */
    public void mo79815a(Dialog dialog, AbstractViewOnClickListenerC23267f.a aVar) {
        this.f72675d = dialog;
        this.f72676e = aVar;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    /* JADX INFO: renamed from: a */
    public void mo79816a(C23320k c23320k, AbstractViewOnClickListenerC23267f.a aVar) {
        this.f72674c = c23320k;
        this.f72676e = aVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f;
        super.dispatchDraw(canvas);
        try {
            Matrix matrix = this.f72597m;
            float f2 = this.f72598n + this.f72607w;
            matrix.setScale(f2, f2);
            if (this.f72605u) {
                this.f72607w += 0.02f;
                float f3 = this.f72599o;
                if (f3 >= 50.0f) {
                    this.f72599o = 50.0f;
                    this.f72605u = false;
                    this.f72606v--;
                } else {
                    f = f3 >= 40.0f ? f3 + 2.0f : f3 >= 30.0f ? f3 + 2.5f : f3 + 3.0f;
                    this.f72599o = f;
                }
            } else {
                this.f72607w -= 0.02f;
                float f4 = this.f72599o;
                if (f4 <= 0.0f) {
                    this.f72599o = 0.0f;
                    this.f72605u = true;
                } else {
                    f = f4 <= 10.0f ? f4 - 2.0f : f4 <= 20.0f ? f4 - 2.5f : f4 - 3.0f;
                    this.f72599o = f;
                }
            }
            Matrix matrix2 = this.f72597m;
            float f5 = this.f72610z;
            float f6 = this.f72599o;
            matrix2.postTranslate(f5 + f6, this.f72590A + f6);
            if (this.f72606v > 0) {
                canvas.drawBitmap(this.f72603s, this.f72597m, null);
            } else {
                canvas.drawColor(0);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m79817e() {
        this.f72603s = C23180l.m79243a(getContext(), "ubix/ic_slide_hand.webp");
        setWillNotDraw(false);
        this.f72600p = System.currentTimeMillis();
        b bVar = new b();
        this.f72601q.start();
        Handler handler = new Handler(this.f72601q.getLooper());
        this.f72602r = handler;
        handler.postDelayed(bVar, this.f72604t);
        if (findViewById(10004) != null) {
            this.f72610z = (findViewById(10004).getRight() / 3) * 2;
            this.f72590A = findViewById(10004).getBottom() - ((findViewById(10004).getBottom() - findViewById(10004).getTop()) / 2);
        }
    }

    public int getContentHeight() {
        return this.f72596l;
    }

    public int getContentWidth() {
        return this.f72596l;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0061 A[PHI: r3
  0x0061: PHI (r3v10 com.ubix.ssp.ad.e.u.f$a) = (r3v5 com.ubix.ssp.ad.e.u.f$a), (r3v14 com.ubix.ssp.ad.e.u.f$a) binds: [B:37:0x005f, B:21:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        AbstractViewOnClickListenerC23267f.a aVar;
        int id = view.getId();
        if (id == 10004) {
            C23320k c23320k = this.f72674c;
            if (c23320k != null && c23320k.m80119b()) {
                this.f72674c.m80116a();
            }
            Dialog dialog = this.f72675d;
            if (dialog != null && dialog.isShowing()) {
                this.f72675d.dismiss();
            }
            AbstractViewOnClickListenerC23267f.a aVar2 = this.f72676e;
            if (aVar2 != null) {
                aVar2.mo78771a(null, null);
            }
            aVar = this.f72676e;
            if (aVar != null) {
            }
        } else {
            if (id != 10005) {
                return;
            }
            C23320k c23320k2 = this.f72674c;
            if (c23320k2 != null && c23320k2.m80119b()) {
                this.f72674c.m80116a();
            }
            Dialog dialog2 = this.f72675d;
            if (dialog2 != null && dialog2.isShowing()) {
                this.f72675d.dismiss();
            }
            AbstractViewOnClickListenerC23267f.a aVar3 = this.f72676e;
            if (aVar3 != null) {
                aVar3.mo78770a(null);
            }
            aVar = this.f72676e;
            if (aVar != null) {
                aVar.mo78773b(null);
            }
        }
        m79814d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m79814d();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            int i11 = this.f72596l / 5;
            int id = childAt.getId();
            if (id != 920101) {
                switch (id) {
                    case 10001:
                        int i12 = this.f72596l;
                        int i13 = i12 / 8;
                        childAt.layout((i12 - i11) / 2, i13, (i12 + i11) / 2, i11 + i13);
                        continue;
                    case 10002:
                        i5 = (int) (((double) this.f72596l) * 0.1d);
                        int bottom = findViewById(10001).getBottom();
                        int i14 = this.f72596l;
                        i6 = bottom + (i14 / 14);
                        i7 = (int) (((double) i14) * 0.9d);
                        int bottom2 = findViewById(10001).getBottom();
                        int i15 = this.f72596l;
                        i8 = bottom2 + (i15 / 14);
                        i9 = i15 / 10;
                        break;
                    case 10003:
                        i5 = (int) (((double) this.f72596l) * 0.1d);
                        int bottom3 = findViewById(10002).getBottom();
                        int i16 = this.f72596l;
                        i6 = bottom3 + (i16 / 36);
                        i7 = (int) (((double) i16) * 0.9d);
                        int bottom4 = findViewById(10002).getBottom();
                        int i17 = this.f72596l;
                        i8 = bottom4 + (i17 / 36);
                        i9 = i17 / 4;
                        break;
                    case 10004:
                        int i18 = this.f72596l;
                        i5 = (i18 - ((i18 * 2) / 3)) / 2;
                        int bottom5 = findViewById(10003).getBottom();
                        int i19 = this.f72596l;
                        i6 = bottom5 + (i19 / 20);
                        i7 = (i19 + ((i19 * 2) / 3)) / 2;
                        int bottom6 = findViewById(10003).getBottom();
                        int i20 = this.f72596l;
                        i8 = bottom6 + (i20 / 20);
                        i9 = i20 / 8;
                        break;
                    case 10005:
                        int i21 = this.f72596l;
                        int i22 = i21 / 22;
                        int i23 = i21 - i22;
                        int i24 = i21 / 10;
                        childAt.layout(i23 - i24, i22, i23, i24 + i22);
                        continue;
                }
                childAt.layout(i5, i6, i7, i8 + i9);
            } else {
                double d = this.f72596l;
                int i25 = (int) (0.05d * d);
                double measuredHeight = ((int) (d * 1.1d)) - childAt.getMeasuredHeight();
                double d2 = this.f72673b * 4.0d;
                double d3 = this.f72596l;
                childAt.layout(i25, (int) (measuredHeight - d2), (int) (0.95d * d3), (int) ((d3 * 1.1d) - d2));
                childAt.getLayoutParams().height = childAt.getMeasuredHeight();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f72596l;
        setMeasuredDimension(i3, (int) (((double) i3) * 1.1d));
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    public void setData(Bundle bundle) {
        boolean z;
        String strM80097a;
        String str;
        String str2;
        boolean z2 = bundle.getBoolean("IS_DOWNLOAD", false);
        String string = bundle.getString("ICON_URL");
        String string2 = bundle.getString("TITLE");
        String string3 = bundle.getString("SUB_TITLE");
        String string4 = bundle.getString("BUTTON_TEXT");
        try {
            AbstractC23206e.m79414b().mo79399a(string, this.f72591g, -1, new a());
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (z2) {
            String string5 = bundle.getString("DOWNLOAD_APP_NAME");
            String string6 = bundle.getString("DOWNLOAD_APP_VERSION");
            String string7 = bundle.getString("DOWNLOAD_APP_PUBLISHER");
            String string8 = bundle.getString("DOWNLOAD_APP_LCP_NUMBER");
            String string9 = bundle.getString("DOWNLOAD_APP_SUITABLE_AGE");
            long j = bundle.getLong("DOWNLOAD_APP_SIZE");
            try {
                TextView textView = (TextView) findViewById(920101);
                if (textView == null) {
                    return;
                }
                String str3 = "";
                if (j > 0) {
                    strM80097a = C23319j.m80097a(j);
                    z = true;
                } else {
                    z = false;
                    strM80097a = "";
                }
                Object[] objArr = new Object[6];
                objArr[0] = string5;
                objArr[1] = string6;
                objArr[2] = string7;
                if (TextUtils.isEmpty(string8)) {
                    str = "";
                } else {
                    str = "丨备案号:" + string8;
                }
                objArr[3] = str;
                if (TextUtils.isEmpty(string9)) {
                    str2 = "";
                } else {
                    str2 = "丨适用年龄:" + string9;
                }
                objArr[4] = str2;
                if (z) {
                    str3 = "丨应用大小:" + strM80097a;
                }
                objArr[5] = str3;
                textView.setText(new C23173e(String.format("应用名称:%s丨应用版本:%s丨开发者:%s%s%s%s丨权限丨隐私丨功能介绍", objArr)).m79166a(this.f72676e));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        this.f72592h.setText(string2);
        this.f72593i.setText(string3);
        TextView textView2 = this.f72594j;
        if (TextUtils.isEmpty(string4)) {
            string4 = z2 ? "立即下载" : "查看详情";
        }
        textView2.setText(string4);
        this.f72594j.setSingleLine();
        TextView textView3 = this.f72594j;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView3.setEllipsize(truncateAt);
        this.f72592h.setEllipsize(truncateAt);
        this.f72593i.setEllipsize(truncateAt);
        this.f72594j.setGravity(17);
        this.f72592h.setMaxLines(1);
        this.f72593i.setMaxLines(3);
        this.f72592h.setTextColor(-13421773);
        this.f72593i.setTextColor(-8158333);
        this.f72592h.setGravity(17);
        this.f72593i.setGravity(17);
        this.f72592h.setTextSize(20.0f);
        this.f72593i.setTextSize(18.0f);
        this.f72595k.setImageDrawable(C23180l.m79245a("ubix/ic_close.webp"));
        boolean z3 = bundle.getBoolean("HAS_INDICATE");
        this.f72608x = z3;
        if (z3) {
            m79817e();
        }
    }
}
