package org.libpag;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.opengl.EGLContext;
import android.util.AttributeSet;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.Iterator;
import org.extra.tools.C25672b;
import org.extra.tools.InterfaceC25674d;
import org.libpag.PAGAnimator;
import org.libpag.PAGFile;

/* JADX INFO: loaded from: classes8.dex */
public class PAGView extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC25674d, PAGAnimator.Listener {

    /* JADX INFO: renamed from: a */
    private TextureView.SurfaceTextureListener f78601a;

    /* JADX INFO: renamed from: b */
    private PAGPlayer f78602b;

    /* JADX INFO: renamed from: c */
    private PAGSurface f78603c;

    /* JADX INFO: renamed from: d */
    private PAGAnimator f78604d;

    /* JADX INFO: renamed from: e */
    private String f78605e;

    /* JADX INFO: renamed from: f */
    private boolean f78606f;

    /* JADX INFO: renamed from: g */
    private EGLContext f78607g;

    /* JADX INFO: renamed from: h */
    private ArrayList f78608h;

    /* JADX INFO: renamed from: i */
    private ArrayList f78609i;

    /* JADX INFO: renamed from: j */
    private boolean f78610j;

    @Deprecated
    public interface PAGFlushListener {
        void onFlush();
    }

    public interface PAGViewListener {
        void onAnimationCancel(PAGView pAGView);

        void onAnimationEnd(PAGView pAGView);

        void onAnimationRepeat(PAGView pAGView);

        void onAnimationStart(PAGView pAGView);

        void onAnimationUpdate(PAGView pAGView);
    }

    /* JADX INFO: renamed from: org.libpag.PAGView$a */
    public class RunnableC25686a implements Runnable {
        public RunnableC25686a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zIsOpaque = PAGView.this.isOpaque();
            PAGView.this.setOpaque(!zIsOpaque);
            PAGView.this.setOpaque(zIsOpaque);
        }
    }

    /* JADX INFO: renamed from: org.libpag.PAGView$b */
    public class RunnableC25687b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SurfaceTexture f78612a;

        public RunnableC25687b(SurfaceTexture surfaceTexture) {
            this.f78612a = surfaceTexture;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f78612a.release();
        }
    }

    /* JADX INFO: renamed from: org.libpag.PAGView$c */
    public class RunnableC25688c implements Runnable {
        public RunnableC25688c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList;
            synchronized (PAGView.this) {
                arrayList = new ArrayList(PAGView.this.f78609i);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((PAGFlushListener) it.next()).onFlush();
            }
        }
    }

    public PAGView(Context context) {
        super(context);
        this.f78605e = "";
        this.f78606f = false;
        this.f78607g = null;
        this.f78608h = new ArrayList();
        this.f78609i = new ArrayList();
        this.f78610j = false;
        m86741b();
    }

    /* JADX INFO: renamed from: b */
    private void m86741b() {
        C25672b.m86685a().m86686a(this);
        setOpaque(false);
        this.f78602b = new PAGPlayer();
        setSurfaceTextureListener(this);
        this.f78604d = PAGAnimator.m86711a(getContext(), this);
    }

    /* JADX INFO: renamed from: c */
    private void m86742c() {
        post(new RunnableC25686a());
    }

    public void addListener(PAGViewListener pAGViewListener) {
        synchronized (this) {
            this.f78608h.add(pAGViewListener);
        }
    }

    @Deprecated
    public void addPAGFlushListener(PAGFlushListener pAGFlushListener) {
        synchronized (this) {
            this.f78609i.add(pAGFlushListener);
        }
    }

    public boolean cacheEnabled() {
        return this.f78602b.cacheEnabled();
    }

    public float cacheScale() {
        return this.f78602b.cacheScale();
    }

    public long currentFrame() {
        return this.f78602b.currentFrame();
    }

    public long duration() {
        return this.f78602b.duration();
    }

    public boolean flush() {
        return this.f78602b.flush();
    }

    public void freeCache() {
        PAGSurface pAGSurface = this.f78603c;
        if (pAGSurface != null) {
            pAGSurface.freeCache();
        }
    }

    public RectF getBounds(PAGLayer pAGLayer) {
        return pAGLayer != null ? this.f78602b.getBounds(pAGLayer) : new RectF();
    }

    public PAGComposition getComposition() {
        return this.f78602b.getComposition();
    }

    public PAGLayer[] getLayersUnderPoint(float f, float f2) {
        return this.f78602b.getLayersUnderPoint(f, f2);
    }

    public String getPath() {
        return this.f78605e;
    }

    public double getProgress() {
        return this.f78602b.getProgress();
    }

    public boolean isPlaying() {
        return this.f78604d.isRunning();
    }

    public boolean isSync() {
        return this.f78604d.isSync();
    }

    public Bitmap makeSnapshot() {
        PAGSurface pAGSurface = this.f78603c;
        if (pAGSurface != null) {
            return pAGSurface.makeSnapshot();
        }
        return null;
    }

    public Matrix matrix() {
        return this.f78602b.matrix();
    }

    public float maxFrameRate() {
        return this.f78602b.maxFrameRate();
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationCancel(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f78608h);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGViewListener) it.next()).onAnimationCancel(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationEnd(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f78608h);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGViewListener) it.next()).onAnimationEnd(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationRepeat(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f78608h);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGViewListener) it.next()).onAnimationRepeat(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationStart(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f78608h);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PAGViewListener) it.next()).onAnimationStart(this);
        }
    }

    @Override // org.libpag.PAGAnimator.Listener
    public void onAnimationUpdate(PAGAnimator pAGAnimator) {
        ArrayList arrayList;
        this.f78602b.setProgress(pAGAnimator.progress());
        synchronized (this) {
            try {
                if (this.f78606f) {
                    if (this.f78610j) {
                        pAGAnimator.setDuration(this.f78602b.duration());
                    }
                    if (flush()) {
                        m86742c();
                    }
                    synchronized (this) {
                        arrayList = new ArrayList(this.f78608h);
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((PAGViewListener) it.next()).onAnimationUpdate(this);
                    }
                    if (this.f78609i.isEmpty()) {
                        return;
                    }
                    post(new RunnableC25688c());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        this.f78606f = true;
        super.onAttachedToWindow();
        m86739a();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.f78606f = false;
        super.onDetachedFromWindow();
        PAGSurface pAGSurface = this.f78603c;
        if (pAGSurface != null) {
            pAGSurface.release();
            this.f78603c = null;
        }
        m86739a();
    }

    @Override // org.extra.tools.InterfaceC25674d
    public void onResume() {
        if (this.f78610j) {
            setVisibility(4);
            setVisibility(0);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        PAGSurface pAGSurface = this.f78603c;
        if (pAGSurface != null) {
            pAGSurface.release();
            this.f78603c = null;
        }
        PAGSurface pAGSurfaceFromSurfaceTexture = PAGSurface.FromSurfaceTexture(surfaceTexture, this.f78607g);
        this.f78603c = pAGSurfaceFromSurfaceTexture;
        this.f78602b.setSurface(pAGSurfaceFromSurfaceTexture);
        PAGSurface pAGSurface2 = this.f78603c;
        if (pAGSurface2 == null) {
            return;
        }
        pAGSurface2.clearAll();
        this.f78604d.update();
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f78601a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f78602b.setSurface(null);
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f78601a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
        }
        PAGSurface pAGSurface = this.f78603c;
        if (pAGSurface != null) {
            pAGSurface.freeCache();
        }
        post(new RunnableC25687b(surfaceTexture));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        PAGSurface pAGSurface = this.f78603c;
        if (pAGSurface != null) {
            pAGSurface.updateSize();
            this.f78603c.clearAll();
            this.f78604d.update();
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f78601a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f78601a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        m86739a();
    }

    public void pause() {
        this.f78604d.cancel();
    }

    public void play() {
        this.f78602b.prepare();
        this.f78604d.m86712a();
    }

    public void removeListener(PAGViewListener pAGViewListener) {
        synchronized (this) {
            this.f78608h.remove(pAGViewListener);
        }
    }

    @Deprecated
    public void removePAGFlushListener(PAGFlushListener pAGFlushListener) {
        synchronized (this) {
            this.f78609i.remove(pAGFlushListener);
        }
    }

    public int repeatCount() {
        return this.f78604d.repeatCount();
    }

    public int scaleMode() {
        return this.f78602b.scaleMode();
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    public void setCacheEnabled(boolean z) {
        this.f78602b.setCacheEnabled(z);
    }

    public void setCacheScale(float f) {
        this.f78602b.setCacheScale(f);
    }

    public void setComposition(PAGComposition pAGComposition) {
        this.f78605e = null;
        this.f78602b.setComposition(pAGComposition);
        this.f78604d.setProgress(this.f78602b.getProgress());
        if (this.f78610j) {
            this.f78604d.setDuration(this.f78602b.duration());
        }
    }

    public void setMatrix(Matrix matrix) {
        this.f78602b.setMatrix(matrix);
    }

    public void setMaxFrameRate(float f) {
        this.f78602b.setMaxFrameRate(f);
    }

    public boolean setPath(String str) {
        PAGFile pAGFileLoad = (str == null || !str.startsWith("assets://")) ? PAGFile.Load(str) : PAGFile.Load(getContext().getAssets(), str.substring(9));
        setComposition(pAGFileLoad);
        this.f78605e = str;
        return pAGFileLoad != null;
    }

    public void setPathAsync(final String str, final PAGFile.LoadListener loadListener) {
        NativeTask.Run(new Runnable() { // from class: org.libpag.PAGView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m86740a(str, loadListener);
            }
        });
    }

    public void setProgress(double d) {
        this.f78602b.setProgress(d);
        this.f78604d.setProgress(this.f78602b.getProgress());
        this.f78604d.update();
    }

    public void setRepeatCount(int i) {
        this.f78604d.setRepeatCount(i);
    }

    public void setScaleMode(int i) {
        this.f78602b.setScaleMode(i);
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        if (surfaceTextureListener == this) {
            super.setSurfaceTextureListener(surfaceTextureListener);
        } else {
            this.f78601a = surfaceTextureListener;
        }
    }

    public void setSync(boolean z) {
        this.f78604d.setSync(z);
    }

    public void setUseDiskCache(boolean z) {
        this.f78602b.setUseDiskCache(z);
    }

    public void setVideoEnabled(boolean z) {
        this.f78602b.setVideoEnabled(z);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        m86739a();
    }

    public void stop() {
        this.f78604d.cancel();
    }

    public boolean useDiskCache() {
        return this.f78602b.useDiskCache();
    }

    public boolean videoEnabled() {
        return this.f78602b.videoEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m86740a(String str, PAGFile.LoadListener loadListener) {
        setPath(str);
        if (loadListener != null) {
            loadListener.onLoad((PAGFile) this.f78602b.getComposition());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m86739a() {
        boolean z = this.f78606f && isShown();
        if (this.f78610j == z) {
            return;
        }
        this.f78610j = z;
        if (z) {
            this.f78604d.setDuration(this.f78602b.duration());
            this.f78604d.update();
        } else {
            this.f78604d.setDuration(0L);
        }
    }

    public PAGView(Context context, EGLContext eGLContext) {
        super(context);
        this.f78605e = "";
        this.f78606f = false;
        this.f78607g = null;
        this.f78608h = new ArrayList();
        this.f78609i = new ArrayList();
        this.f78610j = false;
        this.f78607g = eGLContext;
        m86741b();
    }

    public PAGView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f78605e = "";
        this.f78606f = false;
        this.f78607g = null;
        this.f78608h = new ArrayList();
        this.f78609i = new ArrayList();
        this.f78610j = false;
        m86741b();
    }

    public PAGView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f78605e = "";
        this.f78606f = false;
        this.f78607g = null;
        this.f78608h = new ArrayList();
        this.f78609i = new ArrayList();
        this.f78610j = false;
        m86741b();
    }
}
