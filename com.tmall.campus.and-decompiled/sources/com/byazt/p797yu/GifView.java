package com.byazt.p797yu;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0;
import com.bumptech.glide.load.resource.drawable.AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8834y;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p823zt.C11196i;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"AppCompatCustomView"})
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1116})
public class GifView extends ImageView {

    /* JADX INFO: renamed from: a */
    public long f50213a;

    /* JADX INFO: renamed from: dt */
    public AnimatedImageDrawable f50214dt;

    /* JADX INFO: renamed from: fo */
    public int f50215fo;

    /* JADX INFO: renamed from: g */
    public float f50216g;

    /* JADX INFO: renamed from: h */
    public boolean f50217h;

    /* JADX INFO: renamed from: i */
    public boolean f50218i;

    /* JADX INFO: renamed from: ju */
    public boolean f50219ju;

    /* JADX INFO: renamed from: l */
    public volatile boolean f50220l;

    /* JADX INFO: renamed from: mj */
    public float f50221mj;

    /* JADX INFO: renamed from: t */
    public int f50222t;

    /* JADX INFO: renamed from: vf */
    public Movie f50223vf;

    /* JADX INFO: renamed from: w */
    public boolean f50224w;

    /* JADX INFO: renamed from: y */
    public float f50225y;

    /* JADX INFO: renamed from: z */
    public int f50226z;

    /* JADX INFO: renamed from: com.byazt.yu.GifView$vf */
    public interface InterfaceC10968vf {
        /* JADX INFO: renamed from: vf */
        void mo53633vf(Drawable drawable);
    }

    public GifView(Context context) {
        super(context);
        this.f50218i = Build.VERSION.SDK_INT >= 28;
        this.f50224w = false;
        this.f50219ju = true;
        this.f50217h = true;
        m53631vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m53631vf() {
        if (this.f50218i) {
            return;
        }
        setLayerType(1, null);
    }

    /* JADX INFO: renamed from: vf */
    public void m53632vf(byte[] bArr, boolean z) {
        this.f50220l = z;
        if (bArr == null) {
            return;
        }
        if (!this.f50218i) {
            this.f50223vf = m53623vf(bArr);
        } else {
            m53629vf(bArr, new InterfaceC10968vf() { // from class: com.byazt.yu.GifView.1
                @Override // com.byazt.p797yu.GifView.InterfaceC10968vf
                /* JADX INFO: renamed from: vf */
                public void mo53633vf(final Drawable drawable) {
                    GifView.this.post(new Runnable() { // from class: com.byazt.yu.GifView.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            GifView.this.setDrawable(drawable);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        setImageDrawable(drawable);
        if (Build.VERSION.SDK_INT >= 28 && AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline0.m26401m(drawable)) {
            AnimatedImageDrawable animatedImageDrawableM26402m = AnimatedWebpDecoder$$ExternalSyntheticApiModelOutline1.m26402m(drawable);
            this.f50214dt = animatedImageDrawableM26402m;
            if (!this.f50220l) {
                animatedImageDrawableM26402m.start();
            }
            if (!this.f50217h) {
                animatedImageDrawableM26402m.setRepeatCount(0);
            }
        }
        m53621t();
    }

    public void setRepeatConfig(boolean z) {
        AnimatedImageDrawable animatedImageDrawable;
        this.f50217h = z;
        if (z) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 28 || (animatedImageDrawable = this.f50214dt) == null) {
                return;
            }
            animatedImageDrawable.setRepeatCount(0);
        } catch (Exception e) {
            C8826qa.m41128t("GifView", "setRepeatConfig error", e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private Movie m53623vf(byte[] bArr) {
        try {
            return Movie.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m53629vf(final byte[] bArr, final InterfaceC10968vf interfaceC10968vf) {
        if (bArr == null) {
            return;
        }
        C11196i.m54935vf(new AbstractRunnableC10183mj("createGifApi28WithByteArrayBySafely") { // from class: com.byazt.yu.GifView.2
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC10968vf interfaceC10968vf2 = interfaceC10968vf;
                if (interfaceC10968vf2 != null) {
                    GifView gifView = GifView.this;
                    interfaceC10968vf2.mo53633vf(gifView.m53624vf(gifView.m53619a(bArr)));
                }
            }
        }, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|32|3|(1:5)(1:8)|9|(3:38|10|(4:12|34|13|14))|36|17|22|(1:(0))) */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImageDecoder.Source m53619a(byte[] bArr) {
        FileOutputStream fileOutputStream;
        File fileM53626vf;
        try {
            fileM53626vf = m53626vf(getContext(), C9914vf.m47892vf().m47896t().mo44666l() ? "GIF_AD_CACHE/" : "/GIF_CACHE/", "TT_GIF_FILE");
            fileOutputStream = new FileOutputStream(fileM53626vf);
        } catch (Throwable th) {
            th = th;
            fileOutputStream = null;
        }
        try {
            fileOutputStream.write(bArr, 0, bArr.length);
            if (Build.VERSION.SDK_INT >= 28) {
                ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(fileM53626vf);
                try {
                    fileOutputStream.close();
                } catch (Throwable unused) {
                }
                return sourceCreateSource;
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                C8826qa.m41128t("GifView", "GifView  getSourceByFile fail : ", th);
                if (fileOutputStream != null) {
                }
                return null;
            } catch (Throwable th3) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused2) {
                    }
                }
                throw th3;
            }
        }
        fileOutputStream.close();
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static File m53626vf(Context context, String str, String str2) {
        int iMo44673z = C9914vf.m47892vf().m47896t().mo44673z();
        boolean zMo44666l = C9914vf.m47892vf().m47896t().mo44666l();
        if (iMo44673z == 1) {
            C8826qa.m41125dt("splashLoadAd", "视频存储使用内部存储");
            return C8834y.m41179a(context, zMo44666l, str, str2);
        }
        C8826qa.m41125dt("splashLoadAd", "视频存储使用外存储");
        return C8834y.m41187vf(context, zMo44666l, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public Drawable m53624vf(ImageDecoder.Source source) {
        try {
            if (Build.VERSION.SDK_INT < 28) {
                return null;
            }
            return ImageDecoder.decodeDrawable(source);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53630a() {
        if (this.f50223vf == null || !this.f50220l) {
            return;
        }
        this.f50220l = false;
        if (!this.f50218i) {
            this.f50213a = SystemClock.uptimeMillis() - ((long) this.f50222t);
            invalidate();
            return;
        }
        AnimatedImageDrawable animatedImageDrawable = this.f50214dt;
        if (animatedImageDrawable == null || animatedImageDrawable.isRunning()) {
            return;
        }
        this.f50214dt.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        Movie movie;
        int size;
        int size2;
        super.onMeasure(i, i2);
        if (this.f50218i || (movie = this.f50223vf) == null) {
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.f50223vf.height();
        float fMax = 1.0f / Math.max((View.MeasureSpec.getMode(i) == 0 || iWidth <= (size2 = View.MeasureSpec.getSize(i))) ? 1.0f : iWidth / size2, (View.MeasureSpec.getMode(i2) == 0 || iHeight <= (size = View.MeasureSpec.getSize(i2))) ? 1.0f : iHeight / size);
        this.f50216g = fMax;
        int i3 = (int) (iWidth * fMax);
        this.f50215fo = i3;
        int i4 = (int) (iHeight * fMax);
        this.f50226z = i4;
        setMeasuredDimension(i3, i4);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f50223vf != null && !this.f50218i) {
            this.f50221mj = (getWidth() - this.f50215fo) / 2.0f;
            this.f50225y = (getHeight() - this.f50226z) / 2.0f;
        }
        this.f50219ju = getVisibility() == 0;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f50223vf != null && !this.f50218i) {
            try {
                if (!this.f50220l) {
                    m53620dt();
                    m53627vf(canvas);
                    m53621t();
                    return;
                }
                m53627vf(canvas);
                return;
            } catch (Throwable th) {
                C8826qa.m41128t("GifView", "onDraw->Throwable->", th);
                return;
            }
        }
        super.onDraw(canvas);
    }

    /* JADX INFO: renamed from: t */
    private void m53621t() {
        if (this.f50223vf == null || this.f50218i || !this.f50219ju) {
            return;
        }
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: dt */
    private void m53620dt() {
        if (this.f50223vf == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f50213a == 0) {
            this.f50213a = jUptimeMillis;
        }
        int iDuration = this.f50223vf.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        if (!this.f50217h && Math.abs(iDuration - this.f50222t) < 60) {
            this.f50222t = iDuration;
            this.f50220l = true;
        } else {
            this.f50222t = (int) ((jUptimeMillis - this.f50213a) % ((long) iDuration));
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m53627vf(Canvas canvas) {
        Movie movie = this.f50223vf;
        if (movie == null) {
            return;
        }
        movie.setTime(this.f50222t);
        float f = this.f50216g;
        if (f == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.f50223vf.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f, f);
            Movie movie2 = this.f50223vf;
            float f2 = this.f50221mj;
            float f3 = this.f50216g;
            movie2.draw(canvas, f2 / f3, this.f50225y / f3);
        }
        canvas.restore();
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (this.f50223vf != null) {
            this.f50219ju = i == 1;
            m53621t();
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (this.f50223vf != null) {
            this.f50219ju = i == 0;
            m53621t();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.f50223vf != null) {
            this.f50219ju = i == 0;
            m53621t();
        }
    }
}
