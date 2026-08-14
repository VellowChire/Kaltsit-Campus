package com.amap.api.col.p0933l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.opengl.GLSurfaceView;
import android.util.Log;
import android.view.TextureView;
import com.amap.api.maps.MapsInitializer;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: renamed from: com.amap.api.col.3l.y */
/* JADX INFO: compiled from: GLTextureView.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public class TextureViewSurfaceTextureListenerC4114y extends TextureView implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a */
    public static final j f7984a = new j(0);

    /* JADX INFO: renamed from: b */
    public final WeakReference<TextureViewSurfaceTextureListenerC4114y> f7985b;

    /* JADX INFO: renamed from: c */
    public i f7986c;

    /* JADX INFO: renamed from: d */
    public GLSurfaceView.Renderer f7987d;

    /* JADX INFO: renamed from: e */
    public boolean f7988e;

    /* JADX INFO: renamed from: f */
    public e f7989f;

    /* JADX INFO: renamed from: g */
    public f f7990g;

    /* JADX INFO: renamed from: h */
    public g f7991h;

    /* JADX INFO: renamed from: j */
    public int f7992j;

    /* JADX INFO: renamed from: k */
    public int f7993k;

    /* JADX INFO: renamed from: l */
    public boolean f7994l;

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$e */
    /* JADX INFO: compiled from: GLTextureView.java */
    public interface e {
        EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$f */
    /* JADX INFO: compiled from: GLTextureView.java */
    public interface f {
        EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$g */
    /* JADX INFO: compiled from: GLTextureView.java */
    public interface g {
        /* JADX INFO: renamed from: a */
        EGLSurface mo5633a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        /* JADX INFO: renamed from: a */
        void mo5634a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$k */
    /* JADX INFO: compiled from: GLTextureView.java */
    public interface k {
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5623f() {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ k m5621e(TextureViewSurfaceTextureListenerC4114y textureViewSurfaceTextureListenerC4114y) {
        textureViewSurfaceTextureListenerC4114y.getClass();
        return null;
    }

    public TextureViewSurfaceTextureListenerC4114y(Context context) {
        super(context, null);
        this.f7985b = new WeakReference<>(this);
        m5626a();
    }

    public void finalize() throws Throwable {
        try {
            i iVar = this.f7986c;
            if (iVar != null) {
                iVar.m5656g();
            }
        } finally {
            super.finalize();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5626a() {
        setSurfaceTextureListener(this);
    }

    public void setRenderer(GLSurfaceView.Renderer renderer) {
        m5629e();
        if (this.f7989f == null) {
            this.f7989f = new m();
        }
        byte b2 = 0;
        if (this.f7990g == null) {
            this.f7990g = new c(this, b2);
        }
        if (this.f7991h == null) {
            this.f7991h = new d(b2);
        }
        this.f7987d = renderer;
        i iVar = new i(this.f7985b);
        this.f7986c = iVar;
        iVar.start();
    }

    /* JADX INFO: renamed from: a */
    public final void m5628a(f fVar) {
        m5629e();
        this.f7990g = fVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m5627a(e eVar) {
        m5629e();
        this.f7989f = eVar;
    }

    public void setRenderMode(int i2) {
        this.f7986c.m5648a(i2);
    }

    public void requestRender() {
        this.f7986c.m5651b();
    }

    public int getRenderMode() {
        return this.f7986c.m5647a();
    }

    /* JADX INFO: renamed from: b */
    public void mo5557b() {
        this.f7986c.m5654e();
    }

    /* JADX INFO: renamed from: c */
    public void mo5558c() {
        this.f7986c.m5655f();
    }

    public void queueEvent(Runnable runnable) {
        this.f7986c.m5650a(runnable);
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7988e && this.f7987d != null) {
            i iVar = this.f7986c;
            int iM5647a = iVar != null ? iVar.m5647a() : 1;
            i iVar2 = new i(this.f7985b);
            this.f7986c = iVar2;
            if (iM5647a != 1) {
                iVar2.m5648a(iM5647a);
            }
            this.f7986c.start();
        }
        this.f7988e = false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        i iVar = this.f7986c;
        if (iVar != null) {
            iVar.m5656g();
        }
        this.f7988e = true;
        super.onDetachedFromWindow();
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$c */
    /* JADX INFO: compiled from: GLTextureView.java */
    public class c implements f {
        public c() {
        }

        public /* synthetic */ c(TextureViewSurfaceTextureListenerC4114y textureViewSurfaceTextureListenerC4114y, byte b) {
            this();
        }

        @Override // com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y.f
        public final EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {12440, TextureViewSurfaceTextureListenerC4114y.this.f7993k, 12344};
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (TextureViewSurfaceTextureListenerC4114y.this.f7993k == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }

        @Override // com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y.f
        public final void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
            h.m5635a("eglDestroyContex", egl10.eglGetError());
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$d */
    /* JADX INFO: compiled from: GLTextureView.java */
    public static class d implements g {
        public d() {
        }

        public /* synthetic */ d(byte b) {
            this();
        }

        @Override // com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y.g
        /* JADX INFO: renamed from: a */
        public final EGLSurface mo5633a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e) {
                Log.e("GLSurfaceView", "eglCreateWindowSurface", e);
                return null;
            }
        }

        @Override // com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y.g
        /* JADX INFO: renamed from: a */
        public final void mo5634a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$a */
    /* JADX INFO: compiled from: GLTextureView.java */
    public abstract class a implements e {

        /* JADX INFO: renamed from: a */
        public int[] f7995a;

        /* JADX INFO: renamed from: a */
        public abstract EGLConfig mo5630a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        public a(int[] iArr) {
            this.f7995a = m5631a(iArr);
        }

        @Override // com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y.e
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f7995a, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i = iArr[0];
            if (i <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f7995a, eGLConfigArr, i, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig eGLConfigMo5630a = mo5630a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigMo5630a != null) {
                return eGLConfigMo5630a;
            }
            throw new IllegalArgumentException("No config chosen");
        }

        /* JADX INFO: renamed from: a */
        public final int[] m5631a(int[] iArr) {
            if (TextureViewSurfaceTextureListenerC4114y.this.f7993k != 2 && TextureViewSurfaceTextureListenerC4114y.this.f7993k != 3) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr2[i] = 12352;
            if (TextureViewSurfaceTextureListenerC4114y.this.f7993k == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            return iArr2;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$b */
    /* JADX INFO: compiled from: GLTextureView.java */
    public class b extends a {

        /* JADX INFO: renamed from: c */
        public int f7997c;

        /* JADX INFO: renamed from: d */
        public int f7998d;

        /* JADX INFO: renamed from: e */
        public int f7999e;

        /* JADX INFO: renamed from: f */
        public int f8000f;

        /* JADX INFO: renamed from: g */
        public int f8001g;

        /* JADX INFO: renamed from: h */
        public int f8002h;

        /* JADX INFO: renamed from: j */
        public int[] f8004j;

        public b() {
            super(new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 0, 12325, 16, 12326, 0, 12344});
            this.f8004j = new int[1];
            this.f7997c = 8;
            this.f7998d = 8;
            this.f7999e = 8;
            this.f8000f = 0;
            this.f8001g = 16;
            this.f8002h = 0;
        }

        @Override // com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y.a
        /* JADX INFO: renamed from: a */
        public final EGLConfig mo5630a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int iM5632a = m5632a(egl10, eGLDisplay, eGLConfig, 12325);
                int iM5632a2 = m5632a(egl10, eGLDisplay, eGLConfig, 12326);
                if (iM5632a >= this.f8001g && iM5632a2 >= this.f8002h) {
                    int iM5632a3 = m5632a(egl10, eGLDisplay, eGLConfig, 12324);
                    int iM5632a4 = m5632a(egl10, eGLDisplay, eGLConfig, 12323);
                    int iM5632a5 = m5632a(egl10, eGLDisplay, eGLConfig, 12322);
                    int iM5632a6 = m5632a(egl10, eGLDisplay, eGLConfig, 12321);
                    if (iM5632a3 == this.f7997c && iM5632a4 == this.f7998d && iM5632a5 == this.f7999e && iM5632a6 == this.f8000f) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        private int m5632a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
            if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.f8004j)) {
                return this.f8004j[0];
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$m */
    /* JADX INFO: compiled from: GLTextureView.java */
    public class m extends b {
        public m() {
            super();
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$h */
    /* JADX INFO: compiled from: GLTextureView.java */
    public static class h {

        /* JADX INFO: renamed from: a */
        public EGL10 f8006a;

        /* JADX INFO: renamed from: b */
        public EGLDisplay f8007b;

        /* JADX INFO: renamed from: c */
        public EGLSurface f8008c;

        /* JADX INFO: renamed from: d */
        public EGLConfig f8009d;

        /* JADX INFO: renamed from: e */
        public EGLContext f8010e;

        /* JADX INFO: renamed from: f */
        public WeakReference<TextureViewSurfaceTextureListenerC4114y> f8011f;

        public h(WeakReference<TextureViewSurfaceTextureListenerC4114y> weakReference) {
            this.f8011f = weakReference;
        }

        /* JADX INFO: renamed from: a */
        public final void m5638a() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f8006a = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f8007b = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            }
            if (!this.f8006a.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                throw new RuntimeException("eglInitialize failed");
            }
            TextureViewSurfaceTextureListenerC4114y textureViewSurfaceTextureListenerC4114y = this.f8011f.get();
            if (textureViewSurfaceTextureListenerC4114y != null) {
                this.f8009d = textureViewSurfaceTextureListenerC4114y.f7989f.chooseConfig(this.f8006a, this.f8007b);
                this.f8010e = textureViewSurfaceTextureListenerC4114y.f7990g.createContext(this.f8006a, this.f8007b, this.f8009d);
            } else {
                this.f8009d = null;
                this.f8010e = null;
            }
            EGLContext eGLContext = this.f8010e;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f8010e = null;
                m5639a("createContext");
            }
            this.f8008c = null;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m5640b() {
            if (this.f8006a == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.f8007b == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.f8009d == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            m5645g();
            TextureViewSurfaceTextureListenerC4114y textureViewSurfaceTextureListenerC4114y = this.f8011f.get();
            if (textureViewSurfaceTextureListenerC4114y != null) {
                this.f8008c = textureViewSurfaceTextureListenerC4114y.f7991h.mo5633a(this.f8006a, this.f8007b, this.f8009d, textureViewSurfaceTextureListenerC4114y.getSurfaceTexture());
            } else {
                this.f8008c = null;
            }
            EGLSurface eGLSurface = this.f8008c;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f8006a.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f8006a.eglMakeCurrent(this.f8007b, eGLSurface, eGLSurface, this.f8010e)) {
                return true;
            }
            m5636a("EGLHelper", "eglMakeCurrent", this.f8006a.eglGetError());
            return false;
        }

        /* JADX INFO: renamed from: c */
        public final GL m5641c() {
            GL gl = this.f8010e.getGL();
            TextureViewSurfaceTextureListenerC4114y textureViewSurfaceTextureListenerC4114y = this.f8011f.get();
            if (textureViewSurfaceTextureListenerC4114y == null) {
                return gl;
            }
            TextureViewSurfaceTextureListenerC4114y.m5621e(textureViewSurfaceTextureListenerC4114y);
            if ((textureViewSurfaceTextureListenerC4114y.f7992j & 3) != 0) {
                return GLDebugHelper.wrap(gl, (textureViewSurfaceTextureListenerC4114y.f7992j & 1) == 0 ? 0 : 1, (textureViewSurfaceTextureListenerC4114y.f7992j & 2) != 0 ? new l() : null);
            }
            return gl;
        }

        /* JADX INFO: renamed from: d */
        public final int m5642d() {
            if (this.f8006a.eglSwapBuffers(this.f8007b, this.f8008c)) {
                return 12288;
            }
            return this.f8006a.eglGetError();
        }

        /* JADX INFO: renamed from: e */
        public final void m5643e() {
            m5645g();
        }

        /* JADX INFO: renamed from: g */
        public final void m5645g() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.f8008c;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f8006a.eglMakeCurrent(this.f8007b, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            TextureViewSurfaceTextureListenerC4114y textureViewSurfaceTextureListenerC4114y = this.f8011f.get();
            if (textureViewSurfaceTextureListenerC4114y != null) {
                textureViewSurfaceTextureListenerC4114y.f7991h.mo5634a(this.f8006a, this.f8007b, this.f8008c);
            }
            this.f8008c = null;
        }

        /* JADX INFO: renamed from: f */
        public final void m5644f() {
            if (this.f8010e != null) {
                TextureViewSurfaceTextureListenerC4114y textureViewSurfaceTextureListenerC4114y = this.f8011f.get();
                if (textureViewSurfaceTextureListenerC4114y != null) {
                    textureViewSurfaceTextureListenerC4114y.f7990g.destroyContext(this.f8006a, this.f8007b, this.f8010e);
                }
                this.f8010e = null;
            }
            EGLDisplay eGLDisplay = this.f8007b;
            if (eGLDisplay != null) {
                this.f8006a.eglTerminate(eGLDisplay);
                this.f8007b = null;
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m5639a(String str) {
            m5635a(str, this.f8006a.eglGetError());
        }

        /* JADX INFO: renamed from: a */
        public static void m5635a(String str, int i) {
            throw new RuntimeException(m5637b(str, i));
        }

        /* JADX INFO: renamed from: a */
        public static void m5636a(String str, String str2, int i) {
            Log.w(str, m5637b(str2, i));
        }

        /* JADX INFO: renamed from: b */
        public static String m5637b(String str, int i) {
            return str + " failed: " + i;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$i */
    /* JADX INFO: compiled from: GLTextureView.java */
    public static class i extends Thread {

        /* JADX INFO: renamed from: a */
        public boolean f8012a;

        /* JADX INFO: renamed from: b */
        public boolean f8013b;

        /* JADX INFO: renamed from: c */
        public boolean f8014c;

        /* JADX INFO: renamed from: d */
        public boolean f8015d;

        /* JADX INFO: renamed from: e */
        public boolean f8016e;

        /* JADX INFO: renamed from: f */
        public boolean f8017f;

        /* JADX INFO: renamed from: g */
        public boolean f8018g;

        /* JADX INFO: renamed from: h */
        public boolean f8019h;

        /* JADX INFO: renamed from: i */
        public boolean f8020i;

        /* JADX INFO: renamed from: j */
        public boolean f8021j;

        /* JADX INFO: renamed from: k */
        public boolean f8022k;

        /* JADX INFO: renamed from: p */
        public boolean f8027p;

        /* JADX INFO: renamed from: s */
        public h f8030s;

        /* JADX INFO: renamed from: t */
        public WeakReference<TextureViewSurfaceTextureListenerC4114y> f8031t;

        /* JADX INFO: renamed from: q */
        public ArrayList<Runnable> f8028q = new ArrayList<>();

        /* JADX INFO: renamed from: r */
        public boolean f8029r = true;

        /* JADX INFO: renamed from: l */
        public int f8023l = 0;

        /* JADX INFO: renamed from: m */
        public int f8024m = 0;

        /* JADX INFO: renamed from: o */
        public boolean f8026o = true;

        /* JADX INFO: renamed from: n */
        public int f8025n = 1;

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m5646a(i iVar) {
            iVar.f8013b = true;
            return true;
        }

        public i(WeakReference<TextureViewSurfaceTextureListenerC4114y> weakReference) {
            this.f8031t = weakReference;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            setName("GLThread " + getId());
            try {
                m5662m();
            } catch (InterruptedException unused) {
            } finally {
                TextureViewSurfaceTextureListenerC4114y.f7984a.m5665a(this);
            }
        }

        /* JADX INFO: renamed from: k */
        public final void m5660k() {
            if (this.f8020i) {
                this.f8020i = false;
                this.f8030s.m5643e();
            }
        }

        /* JADX INFO: renamed from: l */
        public final void m5661l() {
            if (this.f8019h) {
                this.f8030s.m5644f();
                this.f8019h = false;
                TextureViewSurfaceTextureListenerC4114y.f7984a.m5671c(this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:169:0x0222 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX INFO: renamed from: m */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m5662m() throws InterruptedException {
            boolean z;
            boolean z2;
            TextureViewSurfaceTextureListenerC4114y textureViewSurfaceTextureListenerC4114y;
            this.f8030s = new h(this.f8031t);
            this.f8019h = false;
            this.f8020i = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            int i = 0;
            int i2 = 0;
            boolean z10 = false;
            GL10 gl10 = null;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                            while (!this.f8012a) {
                                if (!this.f8028q.isEmpty()) {
                                    runnableRemove = this.f8028q.remove(0);
                                    z = false;
                                } else {
                                    boolean z11 = this.f8015d;
                                    boolean z12 = this.f8014c;
                                    if (z11 != z12) {
                                        this.f8015d = z12;
                                        TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                                    } else {
                                        z12 = false;
                                    }
                                    if (this.f8022k) {
                                        m5660k();
                                        m5661l();
                                        this.f8022k = false;
                                        z5 = true;
                                    }
                                    if (z3) {
                                        m5660k();
                                        m5661l();
                                        z3 = false;
                                    }
                                    if (z12 && this.f8020i) {
                                        m5660k();
                                    }
                                    if (z12 && this.f8019h && ((textureViewSurfaceTextureListenerC4114y = this.f8031t.get()) == null || !textureViewSurfaceTextureListenerC4114y.f7994l || TextureViewSurfaceTextureListenerC4114y.f7984a.m5667a())) {
                                        m5661l();
                                    }
                                    if (z12 && TextureViewSurfaceTextureListenerC4114y.f7984a.m5668b()) {
                                        this.f8030s.m5644f();
                                    }
                                    if (!this.f8016e && !this.f8018g) {
                                        if (this.f8020i) {
                                            m5660k();
                                        }
                                        this.f8018g = true;
                                        this.f8017f = false;
                                        TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                                    }
                                    if (this.f8016e && this.f8018g) {
                                        this.f8018g = false;
                                        TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                                    }
                                    if (z4) {
                                        this.f8027p = true;
                                        TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                                        z4 = false;
                                        z10 = false;
                                    }
                                    if (m5664o()) {
                                        if (!this.f8019h) {
                                            if (z5) {
                                                z5 = false;
                                            } else if (TextureViewSurfaceTextureListenerC4114y.f7984a.m5669b(this)) {
                                                try {
                                                    this.f8030s.m5638a();
                                                    this.f8019h = true;
                                                    TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                                                    z6 = true;
                                                } catch (RuntimeException e) {
                                                    TextureViewSurfaceTextureListenerC4114y.f7984a.m5671c(this);
                                                    throw e;
                                                }
                                            }
                                        }
                                        if (this.f8019h && !this.f8020i) {
                                            this.f8020i = true;
                                            z7 = true;
                                            z8 = true;
                                            z9 = true;
                                        }
                                        if (this.f8020i) {
                                            if (this.f8029r) {
                                                i = this.f8023l;
                                                i2 = this.f8024m;
                                                z = false;
                                                this.f8029r = false;
                                                z7 = true;
                                                z9 = true;
                                                z10 = true;
                                            } else {
                                                z = false;
                                            }
                                            this.f8026o = z;
                                            TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                                        }
                                    }
                                    TextureViewSurfaceTextureListenerC4114y.f7984a.wait();
                                }
                            }
                            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                                m5660k();
                                m5661l();
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                        }
                    }
                    if (runnableRemove != null) {
                        break;
                    }
                    if (z7) {
                        if (this.f8030s.m5640b()) {
                            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                                this.f8021j = true;
                                TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                            }
                            z7 = z;
                        } else {
                            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                                this.f8021j = true;
                                this.f8017f = true;
                                TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                            }
                        }
                        synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                            m5660k();
                            m5661l();
                            throw th;
                        }
                    }
                    if (z8) {
                        GL10 gl102 = (GL10) this.f8030s.m5641c();
                        TextureViewSurfaceTextureListenerC4114y.f7984a.m5666a(gl102);
                        z8 = z;
                        gl10 = gl102;
                    }
                    if (z6) {
                        TextureViewSurfaceTextureListenerC4114y textureViewSurfaceTextureListenerC4114y2 = this.f8031t.get();
                        if (textureViewSurfaceTextureListenerC4114y2 != null) {
                            textureViewSurfaceTextureListenerC4114y2.f7987d.onSurfaceCreated(gl10, this.f8030s.f8009d);
                        }
                        z6 = z;
                    }
                    if (z9) {
                        TextureViewSurfaceTextureListenerC4114y textureViewSurfaceTextureListenerC4114y3 = this.f8031t.get();
                        if (textureViewSurfaceTextureListenerC4114y3 != null) {
                            textureViewSurfaceTextureListenerC4114y3.f7987d.onSurfaceChanged(gl10, i, i2);
                        }
                        z9 = z;
                    }
                    TextureViewSurfaceTextureListenerC4114y textureViewSurfaceTextureListenerC4114y4 = this.f8031t.get();
                    if (textureViewSurfaceTextureListenerC4114y4 != null) {
                        textureViewSurfaceTextureListenerC4114y4.f7987d.onDrawFrame(gl10);
                    }
                    int iM5642d = this.f8030s.m5642d();
                    if (iM5642d == 12288) {
                        z2 = true;
                    } else if (iM5642d != 12302) {
                        h.m5636a("GLThread", "eglSwapBuffers", iM5642d);
                        synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                            z2 = true;
                            this.f8017f = true;
                            TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                        }
                    } else {
                        z2 = true;
                        z3 = true;
                    }
                    if (z10) {
                        z4 = z2;
                    }
                }
                runnableRemove.run();
            }
        }

        /* JADX INFO: renamed from: n */
        public final boolean m5663n() {
            return this.f8019h && this.f8020i && m5664o();
        }

        /* JADX INFO: renamed from: o */
        public final boolean m5664o() {
            if (this.f8015d || !this.f8016e || this.f8017f || this.f8023l <= 0 || this.f8024m <= 0) {
                return false;
            }
            return this.f8026o || this.f8025n == 1;
        }

        /* JADX INFO: renamed from: a */
        public final void m5648a(int i) {
            if (i >= 0 && i <= 1) {
                synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                    this.f8025n = i;
                    TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("renderMode");
        }

        /* JADX INFO: renamed from: a */
        public final int m5647a() {
            int i;
            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                i = this.f8025n;
            }
            return i;
        }

        /* JADX INFO: renamed from: b */
        public final void m5651b() {
            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                this.f8026o = true;
                TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m5652c() {
            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                this.f8016e = true;
                this.f8021j = false;
                TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                while (this.f8018g && !this.f8021j && !this.f8013b) {
                    try {
                        TextureViewSurfaceTextureListenerC4114y.f7984a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m5653d() {
            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                try {
                    this.f8016e = false;
                    TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                    while (!this.f8018g && !this.f8013b) {
                        try {
                            if (MapsInitializer.getTextureViewDestorySync()) {
                                TextureViewSurfaceTextureListenerC4114y.f7984a.wait();
                            } else {
                                TextureViewSurfaceTextureListenerC4114y.f7984a.wait(2000L);
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m5654e() {
            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                try {
                    this.f8014c = true;
                    TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                    while (!this.f8013b && !this.f8015d) {
                        try {
                            if (MapsInitializer.getTextureViewDestorySync()) {
                                TextureViewSurfaceTextureListenerC4114y.f7984a.wait();
                            } else {
                                TextureViewSurfaceTextureListenerC4114y.f7984a.wait(2000L);
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m5655f() {
            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                this.f8014c = false;
                this.f8026o = true;
                this.f8027p = false;
                TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                while (!this.f8013b && this.f8015d && !this.f8027p) {
                    try {
                        TextureViewSurfaceTextureListenerC4114y.f7984a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m5649a(int i, int i2) {
            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                this.f8023l = i;
                this.f8024m = i2;
                this.f8029r = true;
                this.f8026o = true;
                this.f8027p = false;
                TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                while (!this.f8013b && !this.f8015d && !this.f8027p && m5663n()) {
                    try {
                        TextureViewSurfaceTextureListenerC4114y.f7984a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m5656g() {
            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                this.f8012a = true;
                TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                while (!this.f8013b) {
                    try {
                        TextureViewSurfaceTextureListenerC4114y.f7984a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m5657h() {
            this.f8022k = true;
            TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
        }

        /* JADX INFO: renamed from: a */
        public final void m5650a(Runnable runnable) {
            if (runnable != null) {
                synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                    this.f8028q.add(runnable);
                    TextureViewSurfaceTextureListenerC4114y.f7984a.notifyAll();
                }
                return;
            }
            throw new IllegalArgumentException("r must not be null");
        }

        /* JADX INFO: renamed from: i */
        public final int m5658i() {
            int i;
            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                i = this.f8023l;
            }
            return i;
        }

        /* JADX INFO: renamed from: j */
        public final int m5659j() {
            int i;
            synchronized (TextureViewSurfaceTextureListenerC4114y.f7984a) {
                i = this.f8024m;
            }
            return i;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$l */
    /* JADX INFO: compiled from: GLTextureView.java */
    public static class l extends Writer {

        /* JADX INFO: renamed from: a */
        public StringBuilder f8038a = new StringBuilder();

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            m5672a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
            m5672a();
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                char c = cArr[i + i3];
                if (c == '\n') {
                    m5672a();
                } else {
                    this.f8038a.append(c);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m5672a() {
            if (this.f8038a.length() > 0) {
                Log.v("GLSurfaceView", this.f8038a.toString());
                StringBuilder sb = this.f8038a;
                sb.delete(0, sb.length());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5629e() {
        if (this.f7986c != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.y$j */
    /* JADX INFO: compiled from: GLTextureView.java */
    public static class j {

        /* JADX INFO: renamed from: b */
        public boolean f8032b;

        /* JADX INFO: renamed from: c */
        public int f8033c;

        /* JADX INFO: renamed from: d */
        public boolean f8034d;

        /* JADX INFO: renamed from: e */
        public boolean f8035e;

        /* JADX INFO: renamed from: f */
        public boolean f8036f;

        /* JADX INFO: renamed from: g */
        public i f8037g;

        public j() {
        }

        public /* synthetic */ j(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m5665a(i iVar) {
            try {
                i.m5646a(iVar);
                if (this.f8037g == iVar) {
                    this.f8037g = null;
                }
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m5669b(i iVar) {
            i iVar2 = this.f8037g;
            if (iVar2 == iVar || iVar2 == null) {
                this.f8037g = iVar;
                notifyAll();
                return true;
            }
            m5670c();
            if (this.f8035e) {
                return true;
            }
            i iVar3 = this.f8037g;
            if (iVar3 == null) {
                return false;
            }
            iVar3.m5657h();
            return false;
        }

        /* JADX INFO: renamed from: c */
        public final void m5671c(i iVar) {
            if (this.f8037g == iVar) {
                this.f8037g = null;
            }
            notifyAll();
        }

        /* JADX INFO: renamed from: a */
        public final synchronized boolean m5667a() {
            return this.f8036f;
        }

        /* JADX INFO: renamed from: b */
        public final synchronized boolean m5668b() {
            m5670c();
            return !this.f8035e;
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m5666a(GL10 gl10) {
            try {
                if (!this.f8034d && gl10 != null) {
                    m5670c();
                    String strGlGetString = gl10.glGetString(7937);
                    if (this.f8033c < 131072) {
                        this.f8035e = !strGlGetString.startsWith("Q3Dimension MSM7500 ");
                        notifyAll();
                    }
                    this.f8036f = !this.f8035e;
                    this.f8034d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m5670c() {
            if (this.f8032b) {
                return;
            }
            this.f8033c = 131072;
            this.f8035e = true;
            this.f8032b = true;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.f7986c.m5652c();
        if (m5623f() || MapsInitializer.getTextureSizeChangedInvoked()) {
            onSurfaceTextureSizeChanged(surfaceTexture, i2, i3);
        } else {
            if (this.f7986c.m5658i() == i2 && this.f7986c.m5659j() == i3) {
                return;
            }
            onSurfaceTextureSizeChanged(surfaceTexture, i2, i3);
        }
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f7986c.m5653d();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.f7986c.m5649a(i2, i3);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        onSurfaceTextureSizeChanged(getSurfaceTexture(), i4 - i2, i5 - i3);
        super.onLayout(z, i2, i3, i4, i5);
    }
}
