package com.byazt.p588pm;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.byazt.p471jx.InterfaceC8579a;
import com.byazt.p477kd.AbstractC8590g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.pm.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 192, 15})
public abstract class AbstractC9499t<Decoder extends AbstractC8590g<?, ?>> extends Drawable implements InterfaceC9498a, AbstractC8590g.vf {

    /* JADX INFO: renamed from: vf */
    public static final String f42483vf = "t";

    /* JADX INFO: renamed from: a */
    public final Paint f42484a;

    /* JADX INFO: renamed from: dt */
    public final DrawFilter f42485dt;

    /* JADX INFO: renamed from: fo */
    public boolean f42486fo;

    /* JADX INFO: renamed from: g */
    public final Runnable f42487g;

    /* JADX INFO: renamed from: i */
    public final Matrix f42488i;

    /* JADX INFO: renamed from: l */
    public boolean f42489l;

    /* JADX INFO: renamed from: mj */
    public Bitmap f42490mj;

    /* JADX INFO: renamed from: t */
    public final Decoder f42491t;

    /* JADX INFO: renamed from: w */
    public final Set<Object> f42492w;

    /* JADX INFO: renamed from: y */
    public final Handler f42493y;

    /* JADX INFO: renamed from: z */
    public final Set<WeakReference<Drawable.Callback>> f42494z;

    /* JADX INFO: renamed from: a */
    public abstract Decoder mo45432a(InterfaceC8579a interfaceC8579a, AbstractC8590g.vf vfVar);

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public AbstractC9499t(InterfaceC8579a interfaceC8579a) {
        Paint paint = new Paint();
        this.f42484a = paint;
        this.f42485dt = new PaintFlagsDrawFilter(0, 3);
        this.f42488i = new Matrix();
        this.f42492w = new HashSet();
        this.f42493y = new Handler(Looper.getMainLooper()) { // from class: com.byazt.pm.t.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    Iterator it = new ArrayList(AbstractC9499t.this.f42492w).iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                } else {
                    if (i != 2) {
                        return;
                    }
                    Iterator it2 = new ArrayList(AbstractC9499t.this.f42492w).iterator();
                    while (it2.hasNext()) {
                        it2.next();
                    }
                }
            }
        };
        this.f42487g = new Runnable() { // from class: com.byazt.pm.t.2
            @Override // java.lang.Runnable
            public void run() {
                AbstractC9499t.this.invalidateSelf();
            }
        };
        this.f42486fo = true;
        this.f42494z = new HashSet();
        this.f42489l = false;
        paint.setAntiAlias(true);
        this.f42491t = (Decoder) mo45432a(interfaceC8579a, this);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f42491t.m39773fo()) {
            this.f42491t.m39774g();
        }
        this.f42491t.m39785z();
        m45430t();
    }

    /* JADX INFO: renamed from: t */
    private void m45430t() {
        this.f42491t.m39782vf(this);
        if (this.f42486fo) {
            this.f42491t.m39784y();
        } else {
            if (this.f42491t.m39773fo()) {
                return;
            }
            this.f42491t.m39784y();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m45428dt();
    }

    /* JADX INFO: renamed from: dt */
    private void m45428dt() {
        this.f42491t.m39771a(this);
        if (this.f42486fo) {
            this.f42491t.m39774g();
        } else {
            this.f42491t.m39775i();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f42491t.m39773fo();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f42490mj;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.setDrawFilter(this.f42485dt);
        canvas.drawBitmap(this.f42490mj, this.f42488i, this.f42484a);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        boolean zM39772a = this.f42491t.m39772a(getBounds().width(), getBounds().height());
        this.f42488i.setScale(((getBounds().width() * 1.0f) * this.f42491t.m39776l()) / this.f42491t.m39783w().width(), ((getBounds().height() * 1.0f) * this.f42491t.m39776l()) / this.f42491t.m39783w().height());
        if (zM39772a) {
            this.f42490mj = Bitmap.createBitmap(this.f42491t.m39783w().width() / this.f42491t.m39776l(), this.f42491t.m39783w().height() / this.f42491t.m39776l(), Bitmap.Config.ARGB_4444);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f42484a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f42484a.setColorFilter(colorFilter);
    }

    @Override // com.byazt.p477kd.AbstractC8590g.vf
    /* JADX INFO: renamed from: vf */
    public void mo39788vf() {
        Message.obtain(this.f42493y, 1).sendToTarget();
    }

    @Override // com.byazt.p477kd.AbstractC8590g.vf
    /* JADX INFO: renamed from: a */
    public void mo39787a(ByteBuffer byteBuffer) {
        if (isRunning()) {
            Bitmap bitmap = this.f42490mj;
            if (bitmap == null || bitmap.isRecycled()) {
                this.f42490mj = Bitmap.createBitmap(this.f42491t.m39783w().width() / this.f42491t.m39776l(), this.f42491t.m39783w().height() / this.f42491t.m39776l(), Bitmap.Config.ARGB_4444);
            }
            byteBuffer.rewind();
            if (byteBuffer.remaining() < this.f42490mj.getByteCount()) {
                C8826qa.m41125dt(f42483vf, "onRender:Buffer not large enough for pixels");
            } else {
                this.f42490mj.copyPixelsFromBuffer(byteBuffer);
                this.f42493y.post(this.f42487g);
            }
        }
    }

    @Override // com.byazt.p477kd.AbstractC8590g.vf
    /* JADX INFO: renamed from: a */
    public void mo39786a() {
        Message.obtain(this.f42493y, 2).sendToTarget();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        m45429i();
        if (this.f42486fo) {
            if (z) {
                if (!isRunning()) {
                    m45430t();
                }
            } else if (isRunning()) {
                m45428dt();
            }
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f42489l) {
            return -1;
        }
        try {
            return this.f42491t.m39783w().width();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f42489l) {
            return -1;
        }
        try {
            return this.f42491t.m39783w().height();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.Callback getCallback() {
        return super.getCallback();
    }

    /* JADX INFO: renamed from: i */
    private void m45429i() {
        ArrayList arrayList = new ArrayList();
        Drawable.Callback callback = getCallback();
        boolean z = false;
        for (WeakReference weakReference : new HashSet(this.f42494z)) {
            Drawable.Callback callback2 = (Drawable.Callback) weakReference.get();
            if (callback2 == null) {
                arrayList.add(weakReference);
            } else if (callback2 == callback) {
                z = true;
            } else {
                callback2.invalidateDrawable(this);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f42494z.remove((WeakReference) it.next());
        }
        if (z) {
            return;
        }
        this.f42494z.add(new WeakReference<>(callback));
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        Iterator it = new HashSet(this.f42494z).iterator();
        while (it.hasNext()) {
            Drawable.Callback callback = (Drawable.Callback) ((WeakReference) it.next()).get();
            if (callback != null && callback != getCallback()) {
                callback.invalidateDrawable(this);
            }
        }
    }
}
