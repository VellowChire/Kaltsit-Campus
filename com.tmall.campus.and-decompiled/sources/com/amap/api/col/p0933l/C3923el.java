package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.view.View;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: renamed from: com.amap.api.col.3l.el */
/* JADX INFO: compiled from: WaterMarkerView.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3923el extends View {

    /* JADX INFO: renamed from: a */
    public Bitmap f6463a;

    /* JADX INFO: renamed from: b */
    public Bitmap f6464b;

    /* JADX INFO: renamed from: c */
    public Bitmap f6465c;

    /* JADX INFO: renamed from: d */
    public Bitmap f6466d;

    /* JADX INFO: renamed from: e */
    public Bitmap f6467e;

    /* JADX INFO: renamed from: f */
    public Bitmap f6468f;

    /* JADX INFO: renamed from: g */
    public Bitmap f6469g;

    /* JADX INFO: renamed from: h */
    public Paint f6470h;

    /* JADX INFO: renamed from: i */
    public boolean f6471i;

    /* JADX INFO: renamed from: j */
    public int f6472j;

    /* JADX INFO: renamed from: k */
    public int f6473k;

    /* JADX INFO: renamed from: l */
    public int f6474l;

    /* JADX INFO: renamed from: m */
    public int f6475m;

    /* JADX INFO: renamed from: n */
    public int f6476n;

    /* JADX INFO: renamed from: o */
    public int f6477o;

    /* JADX INFO: renamed from: p */
    public int f6478p;

    /* JADX INFO: renamed from: q */
    public int f6479q;

    /* JADX INFO: renamed from: r */
    public boolean f6480r;

    /* JADX INFO: renamed from: s */
    public boolean f6481s;

    /* JADX INFO: renamed from: t */
    public Context f6482t;

    /* JADX INFO: renamed from: u */
    public boolean f6483u;

    /* JADX INFO: renamed from: v */
    public float f6484v;

    /* JADX INFO: renamed from: w */
    public float f6485w;

    /* JADX INFO: renamed from: x */
    public boolean f6486x;

    /* JADX INFO: renamed from: y */
    public boolean f6487y;

    /* JADX INFO: renamed from: a */
    public final void m4135a() {
        try {
            Bitmap bitmap = this.f6463a;
            if (bitmap != null) {
                C3908dx.m3950a(bitmap);
                this.f6463a = null;
            }
            Bitmap bitmap2 = this.f6464b;
            if (bitmap2 != null) {
                C3908dx.m3950a(bitmap2);
                this.f6464b = null;
            }
            this.f6463a = null;
            this.f6464b = null;
            Bitmap bitmap3 = this.f6468f;
            if (bitmap3 != null) {
                C3908dx.m3950a(bitmap3);
                this.f6468f = null;
            }
            Bitmap bitmap4 = this.f6469g;
            if (bitmap4 != null) {
                C3908dx.m3950a(bitmap4);
                this.f6469g = null;
            }
            Bitmap bitmap5 = this.f6465c;
            if (bitmap5 != null) {
                C3908dx.m3950a(bitmap5);
            }
            this.f6465c = null;
            Bitmap bitmap6 = this.f6466d;
            if (bitmap6 != null) {
                C3908dx.m3950a(bitmap6);
            }
            this.f6466d = null;
            Bitmap bitmap7 = this.f6467e;
            if (bitmap7 != null) {
                bitmap7.recycle();
            }
            this.f6470h = null;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "WaterMarkerView", "destory");
            th.printStackTrace();
        }
    }

    public C3923el(Context context) {
        InputStream inputStream;
        InputStream inputStreamOpen;
        super(context);
        this.f6470h = new Paint();
        this.f6471i = false;
        this.f6472j = 0;
        this.f6473k = 0;
        this.f6474l = 0;
        this.f6475m = 10;
        this.f6476n = 0;
        this.f6477o = 0;
        this.f6478p = 10;
        this.f6479q = 8;
        this.f6480r = false;
        this.f6481s = false;
        this.f6483u = true;
        this.f6484v = 0.0f;
        this.f6485w = 0.0f;
        this.f6486x = true;
        this.f6487y = false;
        InputStream inputStreamOpen2 = null;
        try {
            this.f6482t = context.getApplicationContext();
            inputStreamOpen = C3902dr.m3890a(context).open("ap.data");
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
            this.f6468f = bitmapDecodeStream;
            this.f6463a = C3908dx.m3935a(bitmapDecodeStream, C4112w.f7976a);
            inputStreamOpen.close();
            inputStreamOpen2 = C3902dr.m3890a(context).open("ap1.data");
            Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStreamOpen2);
            this.f6469g = bitmapDecodeStream2;
            this.f6464b = C3908dx.m3935a(bitmapDecodeStream2, C4112w.f7976a);
            inputStreamOpen2.close();
            this.f6473k = this.f6464b.getWidth();
            this.f6472j = this.f6464b.getHeight();
            this.f6470h.setAntiAlias(true);
            this.f6470h.setColor(-16777216);
            this.f6470h.setStyle(Paint.Style.STROKE);
            AMapEngineUtils.LOGO_CUSTOM_ICON_DAY_NAME = context.getFilesDir() + "/icon_web_day.data";
            AMapEngineUtils.LOGO_CUSTOM_ICON_NIGHT_NAME = context.getFilesDir() + "/icon_web_night.data";
            C3906dv.m3917a().m3920a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.el.1
                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                public final void runTask() {
                    C3923el.this.m4138a(AMapEngineUtils.LOGO_CUSTOM_ICON_DAY_NAME, 0);
                    C3923el.this.m4138a(AMapEngineUtils.LOGO_CUSTOM_ICON_NIGHT_NAME, 1);
                    if ("".equals(C3898dn.m3864a(C3923el.this.f6482t, "amap_web_logo", "md5_day", ""))) {
                        if (C3923el.this.f6465c == null || C3923el.this.f6466d == null) {
                            C3898dn.m3865a(C3923el.this.f6482t, "amap_web_logo", "md5_day", (Object) "0b718b5f291b09d2b62be725dfb977b3");
                            C3898dn.m3865a(C3923el.this.f6482t, "amap_web_logo", "md5_night", (Object) "4b1405462a5c910de0e0723ffd96c018");
                            return;
                        }
                        C3898dn.m3865a(C3923el.this.f6482t, "amap_web_logo", "md5_day", (Object) C3952fn.m4464a(AMapEngineUtils.LOGO_CUSTOM_ICON_DAY_NAME));
                        String strM4464a = C3952fn.m4464a(AMapEngineUtils.LOGO_CUSTOM_ICON_NIGHT_NAME);
                        if (!"".equals(strM4464a)) {
                            C3898dn.m3865a(C3923el.this.f6482t, "amap_web_logo", "md5_night", (Object) strM4464a);
                        }
                        C3923el.this.m4147d(true);
                    }
                }
            });
            try {
                inputStreamOpen.close();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                inputStreamOpen2.close();
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = inputStreamOpen2;
            inputStreamOpen2 = inputStreamOpen;
            try {
                C3987gv.m4789b(th, "WaterMarkerView", AtomString.ATOM_EXT_create);
                if (inputStreamOpen2 != null) {
                    try {
                        inputStreamOpen2.close();
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final Bitmap m4149e() {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        return (!this.f6487y || (bitmap3 = this.f6467e) == null) ? this.f6471i ? (!this.f6481s || (bitmap2 = this.f6466d) == null) ? this.f6464b : bitmap2 : (!this.f6481s || (bitmap = this.f6465c) == null) ? this.f6463a : bitmap : bitmap3;
    }

    /* JADX INFO: renamed from: a */
    public final void m4139a(boolean z) {
        if (this.f6483u) {
            try {
                this.f6471i = z;
                if (z) {
                    this.f6470h.setColor(-1);
                } else {
                    this.f6470h.setColor(-16777216);
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "WaterMarkerView", "changeBitmap");
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final Point m4140b() {
        return new Point(this.f6475m, this.f6476n - 2);
    }

    /* JADX INFO: renamed from: a */
    public final void m4136a(int i) {
        this.f6477o = 0;
        this.f6474l = i;
        m4143c();
    }

    /* JADX INFO: renamed from: b */
    public final void m4141b(int i) {
        this.f6477o = 1;
        this.f6479q = i;
        m4143c();
    }

    /* JADX INFO: renamed from: c */
    public final void m4144c(int i) {
        this.f6477o = 1;
        this.f6478p = i;
        m4143c();
    }

    /* JADX INFO: renamed from: d */
    public final float m4146d(int i) {
        float f;
        if (!this.f6483u) {
            return 0.0f;
        }
        if (i == 0) {
            return this.f6484v;
        }
        if (i == 1) {
            f = this.f6484v;
        } else {
            if (i != 2) {
                return 0.0f;
            }
            f = this.f6485w;
        }
        return 1.0f - f;
    }

    /* JADX INFO: renamed from: a */
    public final void m4137a(int i, float f) {
        if (this.f6483u) {
            this.f6477o = 2;
            float fMax = Math.max(0.0f, Math.min(f, 1.0f));
            if (i == 0) {
                this.f6484v = fMax;
                this.f6486x = true;
            } else if (i == 1) {
                this.f6484v = 1.0f - fMax;
                this.f6486x = false;
            } else if (i == 2) {
                this.f6485w = 1.0f - fMax;
            }
            m4143c();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4143c() {
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        m4150f();
        postInvalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        try {
            if (!this.f6483u || getWidth() == 0 || getHeight() == 0 || this.f6464b == null) {
                return;
            }
            if (!this.f6480r) {
                m4150f();
                this.f6480r = true;
            }
            canvas.drawBitmap(m4149e(), this.f6475m, this.f6476n, this.f6470h);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "WaterMarkerView", "onDraw");
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4150f() {
        int i = this.f6477o;
        if (i == 0) {
            m4152h();
        } else if (i == 2) {
            m4151g();
        }
        this.f6475m = this.f6478p;
        int height = (getHeight() - this.f6479q) - this.f6472j;
        this.f6476n = height;
        if (this.f6475m < 0) {
            this.f6475m = 0;
        }
        if (height < 0) {
            this.f6476n = 0;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4151g() {
        if (this.f6486x) {
            this.f6478p = (int) (getWidth() * this.f6484v);
        } else {
            this.f6478p = (int) ((getWidth() * this.f6484v) - this.f6473k);
        }
        this.f6479q = (int) (getHeight() * this.f6485w);
    }

    /* JADX INFO: renamed from: h */
    public final void m4152h() {
        int i = this.f6474l;
        if (i == 1) {
            this.f6478p = (getWidth() - this.f6473k) / 2;
        } else if (i == 2) {
            this.f6478p = (getWidth() - this.f6473k) - 10;
        } else {
            this.f6478p = 10;
        }
        this.f6479q = 8;
    }

    /* JADX INFO: renamed from: a */
    public final void m4138a(String str, int i) {
        try {
            if (this.f6483u && new File(str).exists()) {
                if (i == 0) {
                    Bitmap bitmap = this.f6465c;
                    Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
                    this.f6468f = bitmapDecodeFile;
                    this.f6465c = C3908dx.m3935a(bitmapDecodeFile, C4112w.f7976a);
                    if (bitmap == null || bitmap.isRecycled()) {
                        return;
                    }
                    C3908dx.m3950a(bitmap);
                    return;
                }
                if (i == 1) {
                    Bitmap bitmap2 = this.f6466d;
                    Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(str);
                    this.f6468f = bitmapDecodeFile2;
                    this.f6466d = C3908dx.m3935a(bitmapDecodeFile2, C4112w.f7976a);
                    if (bitmap2 == null || bitmap2.isRecycled()) {
                        return;
                    }
                    C3908dx.m3950a(bitmap2);
                }
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "WaterMarkerView", AtomString.ATOM_EXT_create);
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4142b(boolean z) {
        if (this.f6483u) {
            this.f6487y = z;
            if (z) {
                Bitmap bitmap = this.f6467e;
                if (bitmap != null) {
                    this.f6473k = bitmap.getWidth();
                    this.f6472j = this.f6467e.getHeight();
                    return;
                }
                return;
            }
            this.f6473k = this.f6463a.getWidth();
            this.f6472j = this.f6463a.getHeight();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4145c(boolean z) {
        this.f6483u = z;
    }

    /* JADX INFO: renamed from: d */
    public final void m4147d(boolean z) {
        if (this.f6483u && this.f6481s != z) {
            this.f6481s = z;
            if (z) {
                if (this.f6471i) {
                    Bitmap bitmap = this.f6466d;
                    if (bitmap != null) {
                        this.f6473k = bitmap.getWidth();
                        this.f6472j = this.f6466d.getHeight();
                        return;
                    }
                    return;
                }
                Bitmap bitmap2 = this.f6465c;
                if (bitmap2 != null) {
                    this.f6473k = bitmap2.getWidth();
                    this.f6472j = this.f6465c.getHeight();
                    return;
                }
                return;
            }
            this.f6473k = this.f6463a.getWidth();
            this.f6472j = this.f6463a.getHeight();
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4148d() {
        return this.f6471i;
    }
}
