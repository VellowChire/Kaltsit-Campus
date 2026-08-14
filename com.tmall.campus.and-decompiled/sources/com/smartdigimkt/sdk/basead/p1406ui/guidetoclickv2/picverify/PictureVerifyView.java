package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.picverify;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.mxchip.nordicscanner.ScanResult;
import com.smartdigimkt.p1310d2.C17687o0;
import com.smartdigimkt.p1317e2.AbstractC17790a;
import com.smartdigimkt.p1317e2.C17791b;
import com.smartdigimkt.p1317e2.C17793d;
import com.smartdigimkt.p1317e2.InterfaceC17792c;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public class PictureVerifyView extends RoundImageView {

    /* JADX INFO: renamed from: c */
    public int f69777c;

    /* JADX INFO: renamed from: d */
    public C17793d f69778d;

    /* JADX INFO: renamed from: e */
    public C17793d f69779e;

    /* JADX INFO: renamed from: f */
    public Bitmap f69780f;

    /* JADX INFO: renamed from: g */
    public Path f69781g;

    /* JADX INFO: renamed from: h */
    public final Paint f69782h;

    /* JADX INFO: renamed from: i */
    public final Paint f69783i;

    /* JADX INFO: renamed from: j */
    public final Paint f69784j;

    /* JADX INFO: renamed from: k */
    public int f69785k;

    /* JADX INFO: renamed from: l */
    public InterfaceC17792c f69786l;

    /* JADX INFO: renamed from: m */
    public AbstractC17790a f69787m;

    /* JADX INFO: renamed from: n */
    public int f69788n;

    public PictureVerifyView(Context context) {
        this(context, null);
    }

    public void callback(InterfaceC17792c interfaceC17792c) {
        this.f69786l = interfaceC17792c;
    }

    public void down(int i) {
        if (this.f69779e != null) {
            System.currentTimeMillis();
            this.f69777c = 1;
            C17793d c17793d = this.f69779e;
            int width = getWidth() - this.f69785k;
            c17793d.f65887a = (int) (((i / 100.0f) * (width - (r2 * 2))) + this.f69779e.f65889c);
            postInvalidate();
        }
    }

    public void loose() {
        C17793d c17793d;
        InterfaceC17953e interfaceC17953e;
        this.f69777c = 3;
        System.currentTimeMillis();
        C17793d c17793d2 = this.f69779e;
        if (c17793d2 == null || (c17793d = this.f69778d) == null || Math.abs(c17793d2.f65887a - c17793d.f65887a) >= 20 || Math.abs(this.f69779e.f65888b - this.f69778d.f65888b) >= 20) {
            this.f69777c = 6;
            postInvalidate();
        } else {
            this.f69777c = 5;
            postInvalidate();
            InterfaceC17792c interfaceC17792c = this.f69786l;
            if (interfaceC17792c != null && (interfaceC17953e = ((C17687o0) interfaceC17792c).f65540a.f69657e) != null) {
                interfaceC17953e.mo76567a(11, 16);
            }
        }
        postInvalidate();
    }

    public void move(int i) {
        C17793d c17793d;
        if (this.f69788n == i || (c17793d = this.f69779e) == null) {
            return;
        }
        this.f69788n = i;
        this.f69777c = 2;
        int width = getWidth() - this.f69785k;
        c17793d.f65887a = (int) (((i / 100.0f) * (width - (r2 * 2))) + this.f69779e.f65889c);
        postInvalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x012b  */
    @Override // com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView, com.smartdigimkt.sdk.core.common.res.image.RecycleImageView, android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        C17793d c17793d;
        Bitmap bitmapCreateBitmap;
        if (getDrawable() != null && getWidth() > 0 && getHeight() >= 0) {
            if (this.f69778d == null) {
                AbstractC17790a abstractC17790a = this.f69787m;
                int width = getWidth();
                int height = getHeight();
                int i = this.f69785k;
                ((C17791b) abstractC17790a).getClass();
                this.f69778d = new C17793d((width - i) - ((int) (((double) width) * 0.15d)), (int) ((((double) height) / 2.0d) - (((double) i) * 1.5d)));
            }
            if (this.f69779e == null) {
                AbstractC17790a abstractC17790a2 = this.f69787m;
                int width2 = getWidth();
                int height2 = getHeight();
                int i2 = this.f69785k;
                ((C17791b) abstractC17790a2).getClass();
                this.f69779e = new C17793d((int) (((double) width2) * 0.15d), (int) ((((double) height2) / 2.0d) - (((double) i2) * 1.5d)));
            }
            if (this.f69781g == null) {
                AbstractC17790a abstractC17790a3 = this.f69787m;
                int i3 = this.f69785k;
                ((C17791b) abstractC17790a3).getClass();
                Path path = new Path();
                path.moveTo(0.0f, 0.0f);
                float f = i3;
                path.rLineTo(f, 0.0f);
                path.rLineTo(0.0f, f);
                float f2 = -i3;
                path.rLineTo(f2, 0.0f);
                path.rLineTo(0.0f, f2);
                path.close();
                this.f69781g = path;
                C17793d c17793d2 = this.f69778d;
                path.offset(c17793d2.f65887a, c17793d2.f65888b);
            }
            if (this.f69780f == null) {
                if (getDrawable() != null) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                    getDrawable().setBounds(0, 0, getWidth(), getHeight());
                    canvas2.clipPath(this.f69781g);
                    getDrawable().draw(canvas2);
                    AbstractC17790a abstractC17790a4 = this.f69787m;
                    Context context = getContext();
                    Path path2 = this.f69781g;
                    ((C17791b) abstractC17790a4).getClass();
                    Paint paint = new Paint();
                    paint.setColor(Color.parseColor("#FFFFFF"));
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(AbstractC19247k.m78321a(context, 2.0f));
                    paint.setPathEffect(new DashPathEffect(new float[]{20.0f, 20.0f}, 10.0f));
                    canvas2.drawPath(new Path(path2), paint);
                    C17793d c17793d3 = this.f69778d;
                    if (c17793d3 != null) {
                        int i4 = c17793d3.f65887a;
                        int i5 = c17793d3.f65888b;
                        int i6 = this.f69785k;
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap2, i4, i5, i6, i6);
                        bitmapCreateBitmap2.recycle();
                    } else {
                        bitmapCreateBitmap = null;
                    }
                    this.f69780f = bitmapCreateBitmap;
                }
            }
        }
        if (getDrawable() == null) {
            return;
        }
        if (this.f69777c != 5 && this.f69778d != null) {
            canvas.drawPath(this.f69781g, this.f69783i);
            C17793d c17793d4 = this.f69778d;
            int i7 = c17793d4.f65887a;
            int i8 = c17793d4.f65888b;
            int i9 = this.f69785k;
            canvas.drawRect(i7, i8, i7 + i9, i8 + i9, this.f69784j);
        }
        int i10 = this.f69777c;
        if ((i10 == 2 || i10 == 4 || i10 == 1 || i10 == 6) && (c17793d = this.f69779e) != null) {
            canvas.drawBitmap(this.f69780f, c17793d.f65887a, c17793d.f65888b, this.f69782h);
        }
    }

    public void setBitmap(Bitmap bitmap) {
        this.f69781g = null;
        this.f69779e = null;
        this.f69778d = null;
        this.f69780f.recycle();
        this.f69780f = null;
        setImageBitmap(bitmap);
    }

    public void setBlockSize(int i) {
        this.f69785k = i;
        this.f69781g = null;
        this.f69779e = null;
        this.f69778d = null;
        this.f69780f = null;
        postInvalidate();
    }

    public void setCaptchaStrategy(AbstractC17790a abstractC17790a) {
        this.f69787m = abstractC17790a;
    }

    public void setTouchEnable(boolean z) {
    }

    public PictureVerifyView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PictureVerifyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69777c = 4;
        this.f69785k = 50;
        this.f69788n = -1;
        this.f69787m = new C17791b();
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#000000"));
        paint.setAlpha(ScanResult.TX_POWER_NOT_PRESENT);
        this.f69783i = paint;
        Paint paint2 = new Paint();
        this.f69784j = paint2;
        paint2.setColor(Color.parseColor("#B5B5B5"));
        paint2.setStrokeWidth(AbstractC19247k.m78321a(getContext(), 1.0f));
        paint2.setStyle(Paint.Style.STROKE);
        ((C17791b) this.f69787m).getClass();
        this.f69782h = new Paint();
    }
}
