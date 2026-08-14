package com.amap.api.col.p0933l;

import com.autonavi.base.amap.api.mapcore.IGLSurfaceView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: renamed from: com.amap.api.col.3l.dj */
/* JADX INFO: compiled from: GlesUtility.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3895dj {
    /* JADX INFO: renamed from: a */
    public static void m3840a(IGLSurfaceView iGLSurfaceView) {
        iGLSurfaceView.setEGLContextFactory(new b());
        iGLSurfaceView.setEGLConfigChooser(new a());
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.dj$b */
    /* JADX INFO: compiled from: GlesUtility.java */
    public static class b extends C3894di {
        @Override // android.opengl.GLSurfaceView.EGLContextFactory, com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y.f
        public final EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            try {
                return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory, com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y.f
        public final void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            egl10.eglDestroyContext(eGLDisplay, eGLContext);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.dj$c */
    /* JADX INFO: compiled from: GlesUtility.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public int[] f6285a;

        /* JADX INFO: renamed from: b */
        public int[] f6286b;

        public c() {
            this.f6285a = null;
            this.f6286b = new int[1];
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.dj$a */
    /* JADX INFO: compiled from: GlesUtility.java */
    public static class a extends C3893dh {

        /* JADX INFO: renamed from: g */
        public static int f6277g = 4;

        /* JADX INFO: renamed from: h */
        public int[] f6284h = new int[1];

        /* JADX INFO: renamed from: a */
        public int f6278a = 5;

        /* JADX INFO: renamed from: b */
        public int f6279b = 6;

        /* JADX INFO: renamed from: c */
        public int f6280c = 5;

        /* JADX INFO: renamed from: d */
        public int f6281d = 0;

        /* JADX INFO: renamed from: e */
        public int f6282e = 16;

        /* JADX INFO: renamed from: f */
        public int f6283f = 8;

        /* JADX INFO: renamed from: a */
        public final int[] m3844a(boolean z) {
            return new int[]{12324, this.f6278a, 12323, this.f6279b, 12322, this.f6280c, 12321, this.f6281d, 12325, this.f6282e, 12326, this.f6283f, 12338, z ? 1 : 0, 12352, f6277g, 12344};
        }

        /* JADX INFO: renamed from: a */
        public final c m3843a(EGL10 egl10, EGLDisplay eGLDisplay) {
            c cVar = new c((byte) 0);
            int[] iArrM3844a = m3844a(true);
            cVar.f6285a = iArrM3844a;
            egl10.eglChooseConfig(eGLDisplay, iArrM3844a, null, 0, cVar.f6286b);
            if (cVar.f6286b[0] <= 0) {
                int[] iArrM3844a2 = m3844a(false);
                cVar.f6285a = iArrM3844a2;
                egl10.eglChooseConfig(eGLDisplay, iArrM3844a2, null, 0, cVar.f6286b);
                if (cVar.f6286b[0] <= 0) {
                    return null;
                }
            }
            return cVar;
        }

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser, com.amap.api.col.p0933l.TextureViewSurfaceTextureListenerC4114y.e
        public final EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr;
            int[] iArr2;
            c cVarM3843a = m3843a(egl10, eGLDisplay);
            if (cVarM3843a == null || (iArr = cVarM3843a.f6285a) == null) {
                return null;
            }
            int[] iArr3 = cVarM3843a.f6286b;
            int i = iArr3[0];
            EGLConfig[] eGLConfigArr = new EGLConfig[i];
            egl10.eglChooseConfig(eGLDisplay, iArr, eGLConfigArr, i, iArr3);
            EGLConfig eGLConfigM3841a = m3841a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigM3841a != null) {
                return eGLConfigM3841a;
            }
            this.f6278a = 8;
            this.f6279b = 8;
            this.f6280c = 8;
            c cVarM3843a2 = m3843a(egl10, eGLDisplay);
            if (cVarM3843a2 == null || (iArr2 = cVarM3843a2.f6285a) == null) {
                return eGLConfigM3841a;
            }
            int[] iArr4 = cVarM3843a2.f6286b;
            int i2 = iArr4[0];
            EGLConfig[] eGLConfigArr2 = new EGLConfig[i2];
            egl10.eglChooseConfig(eGLDisplay, iArr2, eGLConfigArr2, i2, iArr4);
            return m3841a(egl10, eGLDisplay, eGLConfigArr2);
        }

        /* JADX INFO: renamed from: a */
        private EGLConfig m3841a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int iM3842a = m3842a(egl10, eGLDisplay, eGLConfig, 12325);
                int iM3842a2 = m3842a(egl10, eGLDisplay, eGLConfig, 12326);
                if (iM3842a >= this.f6282e && iM3842a2 >= this.f6283f) {
                    int iM3842a3 = m3842a(egl10, eGLDisplay, eGLConfig, 12324);
                    int iM3842a4 = m3842a(egl10, eGLDisplay, eGLConfig, 12323);
                    int iM3842a5 = m3842a(egl10, eGLDisplay, eGLConfig, 12322);
                    int iM3842a6 = m3842a(egl10, eGLDisplay, eGLConfig, 12321);
                    if (iM3842a3 == this.f6278a && iM3842a4 == this.f6279b && iM3842a5 == this.f6280c && iM3842a6 == this.f6281d) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public final int m3842a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
            if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.f6284h)) {
                return this.f6284h[0];
            }
            return 0;
        }
    }
}
