package org.libpag;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.extra.tools.AbstractC25671a;
import org.libpag.AbstractC25692c;
import org.libpag.PAGAnimator;
import org.libpag.PAGFile;

/* JADX INFO: loaded from: classes8.dex */
public class PAGImageView extends View implements PAGAnimator.Listener {

    /* JADX INFO: renamed from: A */
    private volatile int f78564A;

    /* JADX INFO: renamed from: B */
    private volatile int f78565B;

    /* JADX INFO: renamed from: C */
    Paint f78566C;

    /* JADX INFO: renamed from: D */
    private volatile boolean f78567D;

    /* JADX INFO: renamed from: E */
    private volatile boolean f78568E;

    /* JADX INFO: renamed from: F */
    private AtomicBoolean f78569F;

    /* JADX INFO: renamed from: G */
    private boolean f78570G;

    /* JADX INFO: renamed from: a */
    private PAGAnimator f78571a;

    /* JADX INFO: renamed from: b */
    private float f78572b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f78573c;

    /* JADX INFO: renamed from: d */
    protected volatile AbstractC25692c.a f78574d;

    /* JADX INFO: renamed from: e */
    private final Object f78575e;

    /* JADX INFO: renamed from: f */
    private volatile Bitmap f78576f;

    /* JADX INFO: renamed from: g */
    private volatile Bitmap f78577g;

    /* JADX INFO: renamed from: h */
    private volatile HardwareBuffer f78578h;

    /* JADX INFO: renamed from: i */
    private volatile Bitmap f78579i;

    /* JADX INFO: renamed from: j */
    private volatile HardwareBuffer f78580j;

    /* JADX INFO: renamed from: k */
    private Matrix f78581k;

    /* JADX INFO: renamed from: l */
    private final ConcurrentHashMap f78582l;

    /* JADX INFO: renamed from: m */
    private String f78583m;

    /* JADX INFO: renamed from: n */
    private PAGComposition f78584n;

    /* JADX INFO: renamed from: o */
    private int f78585o;

    /* JADX INFO: renamed from: p */
    private volatile Matrix f78586p;

    /* JADX INFO: renamed from: q */
    private float f78587q;

    /* JADX INFO: renamed from: r */
    private boolean f78588r;

    /* JADX INFO: renamed from: s */
    private volatile boolean f78589s;

    /* JADX INFO: renamed from: t */
    private int f78590t;

    /* JADX INFO: renamed from: u */
    private int f78591u;

    /* JADX INFO: renamed from: v */
    int f78592v;

    /* JADX INFO: renamed from: w */
    long f78593w;

    /* JADX INFO: renamed from: x */
    private final ArrayList f78594x;

    /* JADX INFO: renamed from: y */
    private volatile int f78595y;

    /* JADX INFO: renamed from: z */
    private volatile int f78596z;

    public interface PAGImageViewListener {
        void onAnimationCancel(PAGImageView pAGImageView);

        void onAnimationEnd(PAGImageView pAGImageView);

        void onAnimationRepeat(PAGImageView pAGImageView);

        void onAnimationStart(PAGImageView pAGImageView);

        void onAnimationUpdate(PAGImageView pAGImageView);
    }

    static {
        AbstractC25671a.m86683b("pag");
    }

    public PAGImageView(Context context) {
        super(context);
        this.f78572b = 30.0f;
        this.f78573c = new AtomicBoolean(false);
        this.f78574d = new AbstractC25692c.a();
        this.f78575e = new Object();
        this.f78582l = new ConcurrentHashMap();
        this.f78585o = 2;
        this.f78587q = 1.0f;
        this.f78588r = false;
        this.f78589s = false;
        this.f78591u = 0;
        this.f78592v = -1;
        this.f78593w = 0L;
        this.f78594x = new ArrayList();
        this.f78566C = null;
        this.f78567D = false;
        this.f78568E = false;
        this.f78569F = new AtomicBoolean(true);
        this.f78570G = false;
        m86732e();
    }

    private static native int ContentVersion(PAGComposition pAGComposition);

    @Deprecated
    public static long MaxDiskCache() {
        return PAGDiskCache.MaxDiskSize();
    }

    @Deprecated
    public static void SetMaxDiskCache(long j) {
        PAGDiskCache.SetMaxDiskSize(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m86725a(String str, float f, PAGFile.LoadListener loadListener) {
        setPath(str, f);
        if (loadListener != null) {
            loadListener.onLoad((PAGFile) this.f78584n);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m86729b() {
        PAGComposition pAGComposition;
        boolean z = false;
        if (this.f78589s) {
            this.f78589s = false;
            z = true;
        }
        if (this.f78583m == null && (pAGComposition = this.f78584n) != null) {
            int iContentVersion = ContentVersion(pAGComposition);
            int i = this.f78592v;
            boolean z2 = (i < 0 || i == iContentVersion) ? z : true;
            this.f78592v = iContentVersion;
            z = z2;
        }
        if (z) {
            this.f78582l.clear();
            if (this.f78574d.m86752a()) {
                return;
            }
            PAGComposition pAGCompositionM86724a = this.f78584n;
            if (pAGCompositionM86724a == null) {
                pAGCompositionM86724a = m86724a(this.f78583m);
            }
            this.f78574d.m86756a(pAGCompositionM86724a, this.f78595y, this.f78596z, this.f78572b);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m86730c() {
        boolean z = this.f78567D && isShown() && m86731d();
        if (this.f78570G == z) {
            return;
        }
        this.f78570G = z;
        if (!z) {
            this.f78571a.setDuration(0L);
            return;
        }
        PAGComposition pAGComposition = this.f78584n;
        this.f78571a.setDuration(pAGComposition != null ? pAGComposition.duration() : this.f78593w);
        this.f78571a.update();
    }

    /* JADX INFO: renamed from: d */
    private boolean m86731d() {
        return this.f78595y > 0 && this.f78596z > 0;
    }

    /* JADX INFO: renamed from: e */
    private void m86732e() {
        this.f78566C = new Paint(6);
        this.f78571a = PAGAnimator.m86711a(getContext(), this);
    }

    /* JADX INFO: renamed from: g */
    private void m86733g() {
        int i = this.f78585o;
        if (i == 0) {
            return;
        }
        this.f78586p = AbstractC25692c.m86751a(i, this.f78574d.f78615a, this.f78574d.f78616b, this.f78595y, this.f78596z);
    }

    /* JADX INFO: renamed from: h */
    private void m86734h() {
        if (!this.f78574d.m86757b() && this.f78591u == 0 && this.f78595y > 0) {
            m86737f();
        }
        if (this.f78574d.m86757b() && this.f78574d.m86752a()) {
            this.f78591u = this.f78574d.m86758c();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m86735i() {
        synchronized (this.f78575e) {
            try {
                this.f78576f = null;
                this.f78577g = null;
                this.f78579i = null;
                if (this.f78578h != null) {
                    this.f78578h.close();
                    this.f78578h = null;
                }
                if (this.f78580j != null) {
                    this.f78580j.close();
                    this.f78580j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m86736j() {
        if (m86727a()) {
            this.f78574d.m86759d();
        }
    }

    public void addListener(PAGImageViewListener pAGImageViewListener) {
        synchronized (this) {
            this.f78594x.add(pAGImageViewListener);
        }
    }

    public boolean cacheAllFramesInMemory() {
        return this.f78588r;
    }

    public int currentFrame() {
        return this.f78590t;
    }

    public Bitmap currentImage() {
        return this.f78576f;
    }

    /* JADX INFO: renamed from: f */
    public void m86737f() {
        synchronized (this.f78574d) {
            try {
                if (!this.f78574d.m86757b()) {
                    if (this.f78584n == null) {
                        this.f78584n = m86724a(this.f78583m);
                    }
                    if (this.f78574d.m86756a(this.f78584n, this.f78595y, this.f78596z, this.f78572b) && this.f78583m != null) {
                        this.f78584n = null;
                    }
                    if (!this.f78574d.m86757b()) {
                        return;
                    }
                }
                m86733g();
                this.f78573c.set(false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public boolean flush() {
        if (!this.f78574d.m86757b()) {
            m86737f();
            if (!this.f78574d.m86757b()) {
                postInvalidate();
                return false;
            }
        }
        if (this.f78574d.m86752a()) {
            this.f78591u = this.f78574d.m86758c();
        }
        int iM86750a = AbstractC25692c.m86750a(this.f78571a.progress(), this.f78591u);
        this.f78590t = iM86750a;
        if (!m86728a(iM86750a)) {
            this.f78568E = false;
            return false;
        }
        this.f78568E = false;
        postInvalidate();
        return true;
    }

    public PAGComposition getComposition() {
        if (this.f78583m != null) {
            return null;
        }
        return this.f78584n;
    }

    public String getPath() {
        return this.f78583m;
    }

    public boolean isPlaying() {
        return this.f78571a.isRunning();
    }

    public Matrix matrix() {
        return this.f78586p;
    }

    public int numFrames() {
        m86734h();
        return this.f78591u;
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationCancel(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f78594x);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGImageViewListener) it.next()).onAnimationCancel(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationEnd(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f78594x);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGImageViewListener) it.next()).onAnimationEnd(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationRepeat(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f78594x);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGImageViewListener) it.next()).onAnimationRepeat(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationStart(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f78594x);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGImageViewListener) it.next()).onAnimationStart(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationUpdate(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        PAGComposition pAGComposition;
        if (this.f78567D) {
            if (this.f78570G && (pAGComposition = this.f78584n) != null) {
                pAGAnimator.setDuration(pAGComposition.duration());
            }
            flush();
            synchronized (this) {
                arrayList = new ArrayList(this.f78594x);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((PAGImageViewListener) it.next()).onAnimationUpdate(this);
            }
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        this.f78567D = true;
        super.onAttachedToWindow();
        m86730c();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.f78567D = false;
        super.onDetachedFromWindow();
        m86730c();
        this.f78574d.m86760e();
        if (this.f78571a.isRunning()) {
            m86735i();
        }
        this.f78582l.clear();
        this.f78592v = -1;
        this.f78589s = false;
        this.f78573c.set(false);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f78573c.get() || this.f78576f == null || this.f78576f.isRecycled()) {
            return;
        }
        super.onDraw(canvas);
        int saveCount = canvas.getSaveCount();
        canvas.save();
        Matrix matrix = this.f78581k;
        if (matrix != null) {
            canvas.concat(matrix);
        }
        if (this.f78586p != null) {
            canvas.concat(this.f78586p);
        }
        try {
            canvas.drawBitmap(this.f78576f, 0.0f, 0.0f, this.f78566C);
        } catch (Exception e) {
            e.printStackTrace();
        }
        canvas.restoreToCount(saveCount);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f78573c.set(true);
        this.f78574d.m86760e();
        this.f78564A = i;
        this.f78565B = i2;
        this.f78595y = (int) (this.f78587q * i);
        this.f78596z = (int) (this.f78587q * i2);
        m86735i();
        this.f78568E = true;
        m86730c();
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        m86730c();
    }

    public void pause() {
        this.f78571a.cancel();
    }

    public void play() {
        this.f78571a.m86712a();
    }

    public void removeListener(PAGImageViewListener pAGImageViewListener) {
        synchronized (this) {
            this.f78594x.remove(pAGImageViewListener);
        }
    }

    public float renderScale() {
        return this.f78587q;
    }

    public int repeatCount() {
        return this.f78571a.repeatCount();
    }

    public int scaleMode() {
        return this.f78585o;
    }

    public void setCacheAllFramesInMemory(boolean z) {
        this.f78589s = z != this.f78588r;
        this.f78588r = z;
    }

    public void setComposition(PAGComposition pAGComposition) {
        setComposition(pAGComposition, 30.0f);
    }

    public void setCurrentFrame(int i) {
        int i2;
        m86734h();
        if (this.f78591u == 0 || !this.f78574d.m86757b() || i < 0 || i >= (i2 = this.f78591u)) {
            return;
        }
        this.f78590t = i;
        this.f78571a.setProgress(AbstractC25692c.m86749a(i, i2));
        this.f78571a.update();
    }

    public void setMatrix(Matrix matrix) {
        this.f78586p = matrix;
        this.f78585o = 0;
        if (m86731d()) {
            postInvalidate();
        }
    }

    public boolean setPath(String str) {
        return setPath(str, 30.0f);
    }

    public void setPathAsync(String str, PAGFile.LoadListener loadListener) {
        setPathAsync(str, 30.0f, loadListener);
    }

    public void setRenderScale(float f) {
        if (this.f78587q == f) {
            return;
        }
        if (f < 0.0f || f > 1.0f) {
            f = 1.0f;
        }
        this.f78587q = f;
        this.f78595y = (int) (this.f78564A * f);
        this.f78596z = (int) (this.f78565B * f);
        m86733g();
        if (f < 1.0f) {
            Matrix matrix = new Matrix();
            this.f78581k = matrix;
            float f2 = 1.0f / f;
            matrix.setScale(f2, f2);
        }
    }

    public void setRepeatCount(int i) {
        this.f78571a.setRepeatCount(i);
    }

    public void setScaleMode(int i) {
        if (i == this.f78585o) {
            return;
        }
        this.f78585o = i;
        if (!m86731d()) {
            this.f78586p = null;
        } else {
            m86733g();
            postInvalidate();
        }
    }

    public void setComposition(PAGComposition pAGComposition, float f) {
        m86726a((String) null, pAGComposition, f);
    }

    public boolean setPath(String str, float f) {
        PAGComposition pAGCompositionM86724a = m86724a(str);
        m86726a(str, pAGCompositionM86724a, f);
        return pAGCompositionM86724a != null;
    }

    public void setPathAsync(final String str, final float f, final PAGFile.LoadListener loadListener) {
        NativeTask.Run(new Runnable() { // from class: org.libpag.PAGImageView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m86725a(str, f, loadListener);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private PAGComposition m86724a(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("assets://")) {
            return PAGFile.Load(getContext().getAssets(), str.substring(9));
        }
        return PAGFile.Load(str);
    }

    /* JADX INFO: renamed from: a */
    private void m86726a(String str, PAGComposition pAGComposition, float f) {
        this.f78573c.set(true);
        this.f78574d.m86760e();
        this.f78572b = f;
        this.f78586p = null;
        m86735i();
        this.f78583m = str;
        this.f78584n = pAGComposition;
        this.f78590t = 0;
        this.f78571a.setProgress(pAGComposition == null ? 0.0d : pAGComposition.getProgress());
        PAGComposition pAGComposition2 = this.f78584n;
        long jDuration = pAGComposition2 == null ? 0L : pAGComposition2.duration();
        this.f78593w = jDuration;
        if (this.f78570G) {
            this.f78571a.setDuration(jDuration);
        }
        this.f78571a.update();
    }

    /* JADX INFO: renamed from: a */
    private boolean m86727a() {
        if (this.f78574d.m86757b() && this.f78574d.m86752a()) {
            this.f78591u = this.f78574d.m86758c();
        }
        return this.f78582l.size() == this.f78591u;
    }

    /* JADX INFO: renamed from: a */
    private boolean m86728a(int i) {
        HardwareBuffer hardwareBuffer;
        Bitmap bitmap;
        if (!this.f78574d.m86757b() || this.f78573c.get()) {
            return false;
        }
        m86729b();
        m86736j();
        Bitmap bitmap2 = (Bitmap) this.f78582l.get(Integer.valueOf(i));
        if (bitmap2 != null) {
            this.f78576f = bitmap2;
            return true;
        }
        if (this.f78573c.get() || !this.f78574d.m86752a()) {
            return false;
        }
        if (!this.f78568E && !this.f78574d.m86753a(i)) {
            return true;
        }
        synchronized (this.f78575e) {
            try {
                if (this.f78577g == null || this.f78588r) {
                    Pair pairM86746a = AbstractC25690a.m86746a(this.f78574d.f78615a, this.f78574d.f78616b, false);
                    Object obj = pairM86746a.first;
                    if (obj == null) {
                        return false;
                    }
                    this.f78577g = (Bitmap) obj;
                    this.f78578h = (HardwareBuffer) pairM86746a.second;
                }
                if (this.f78577g == null) {
                    return false;
                }
                if (!this.f78588r) {
                    if (this.f78579i == null) {
                        Pair pairM86746a2 = AbstractC25690a.m86746a(this.f78574d.f78615a, this.f78574d.f78616b, false);
                        if (pairM86746a2.first == null) {
                            return false;
                        }
                        this.f78580j = (HardwareBuffer) pairM86746a2.second;
                        this.f78579i = (Bitmap) pairM86746a2.first;
                    }
                    if (this.f78569F.get()) {
                        bitmap = this.f78577g;
                        hardwareBuffer = this.f78578h;
                    } else {
                        bitmap = this.f78579i;
                        hardwareBuffer = this.f78580j;
                    }
                    this.f78569F.set(!r5.get());
                } else {
                    hardwareBuffer = this.f78578h;
                    bitmap = this.f78577g;
                }
                if (hardwareBuffer != null) {
                    if (!this.f78574d.m86754a(i, hardwareBuffer)) {
                        return false;
                    }
                } else {
                    if (!this.f78574d.m86755a(bitmap, i)) {
                        return false;
                    }
                    bitmap.prepareToDraw();
                }
                this.f78576f = bitmap;
                if (this.f78588r && this.f78576f != null) {
                    this.f78582l.put(Integer.valueOf(i), this.f78576f);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public PAGImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f78572b = 30.0f;
        this.f78573c = new AtomicBoolean(false);
        this.f78574d = new AbstractC25692c.a();
        this.f78575e = new Object();
        this.f78582l = new ConcurrentHashMap();
        this.f78585o = 2;
        this.f78587q = 1.0f;
        this.f78588r = false;
        this.f78589s = false;
        this.f78591u = 0;
        this.f78592v = -1;
        this.f78593w = 0L;
        this.f78594x = new ArrayList();
        this.f78566C = null;
        this.f78567D = false;
        this.f78568E = false;
        this.f78569F = new AtomicBoolean(true);
        this.f78570G = false;
        m86732e();
    }

    public PAGImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f78572b = 30.0f;
        this.f78573c = new AtomicBoolean(false);
        this.f78574d = new AbstractC25692c.a();
        this.f78575e = new Object();
        this.f78582l = new ConcurrentHashMap();
        this.f78585o = 2;
        this.f78587q = 1.0f;
        this.f78588r = false;
        this.f78589s = false;
        this.f78591u = 0;
        this.f78592v = -1;
        this.f78593w = 0L;
        this.f78594x = new ArrayList();
        this.f78566C = null;
        this.f78567D = false;
        this.f78568E = false;
        this.f78569F = new AtomicBoolean(true);
        this.f78570G = false;
        m86732e();
    }
}
