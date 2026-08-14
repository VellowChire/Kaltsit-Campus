package com.smartdigimkt.p1420v0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import java.util.Locale;

/* JADX INFO: renamed from: com.smartdigimkt.v0.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19086f implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: g */
    public static final int[] f70331g = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: a */
    public final Handler f70332a;

    /* JADX INFO: renamed from: b */
    public final int[] f70333b = new int[1];

    /* JADX INFO: renamed from: c */
    public EGLDisplay f70334c;

    /* JADX INFO: renamed from: d */
    public EGLContext f70335d;

    /* JADX INFO: renamed from: e */
    public EGLSurface f70336e;

    /* JADX INFO: renamed from: f */
    public SurfaceTexture f70337f;

    public RunnableC19086f(Handler handler) {
        this.f70332a = handler;
    }

    /* JADX INFO: renamed from: a */
    public final void m77999a(int i) {
        EGLConfig eGLConfig;
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == null) {
            throw new C19085e("eglGetDisplay failed");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            throw new C19085e("eglInitialize failed");
        }
        this.f70334c = eGLDisplayEglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, f70331g, 0, eGLConfigArr, 0, 1, iArr2, 0);
        if (!zEglChooseConfig || iArr2[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
            Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]};
            int i2 = AbstractC19100t.f70365a;
            throw new C19085e(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr));
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f70334c, eGLConfig, EGL14.EGL_NO_CONTEXT, i == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eGLContextEglCreateContext == null) {
            throw new C19085e("eglCreateContext failed");
        }
        this.f70335d = eGLContextEglCreateContext;
        EGLDisplay eGLDisplay = this.f70334c;
        if (i == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eGLSurfaceEglCreatePbufferSurface == null) {
                throw new C19085e("eglCreatePbufferSurface failed");
            }
        }
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
            throw new C19085e("eglMakeCurrent failed");
        }
        this.f70336e = eGLSurfaceEglCreatePbufferSurface;
        GLES20.glGenTextures(1, this.f70333b, 0);
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            throw new C19085e("glGenTextures failed. Error: " + Integer.toHexString(iGlGetError));
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f70333b[0]);
        this.f70337f = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX INFO: renamed from: b */
    public final SurfaceTexture m78000b() {
        SurfaceTexture surfaceTexture = this.f70337f;
        surfaceTexture.getClass();
        return surfaceTexture;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m78001c() {
        this.f70332a.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f70337f;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f70333b, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f70334c;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f70334c;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f70336e;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f70334c, this.f70336e);
            }
            EGLContext eGLContext = this.f70335d;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f70334c, eGLContext);
            }
            if (AbstractC19100t.f70365a >= 19) {
                EGL14.eglReleaseThread();
            }
            this.f70334c = null;
            this.f70335d = null;
            this.f70336e = null;
            this.f70337f = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f70332a.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.f70337f;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
        }
    }
}
