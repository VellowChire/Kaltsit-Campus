package com.smartdigimkt.p1426w0;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.view.Surface;
import com.smartdigimkt.p1420v0.AbstractC19100t;

/* JADX INFO: renamed from: com.smartdigimkt.w0.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C19150d extends Surface {

    /* JADX INFO: renamed from: c */
    public static int f70510c;

    /* JADX INFO: renamed from: d */
    public static boolean f70511d;

    /* JADX INFO: renamed from: a */
    public final HandlerThreadC19149c f70512a;

    /* JADX INFO: renamed from: b */
    public boolean f70513b;

    public C19150d(HandlerThreadC19149c handlerThreadC19149c, SurfaceTexture surfaceTexture) {
        super(surfaceTexture);
        this.f70512a = handlerThreadC19149c;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m78088a(Context context) {
        String strEglQueryString;
        try {
            if (!f70511d) {
                int i = AbstractC19100t.f70365a;
                f70510c = (i >= 24 && (i >= 26 || !("samsung".equals(AbstractC19100t.f70367c) || "XT1650".equals(AbstractC19100t.f70368d))) && ((i >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content"))) ? strEglQueryString.contains("EGL_KHR_surfaceless_context") ? 1 : 2 : 0;
                f70511d = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f70510c != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f70512a) {
            try {
                if (!this.f70513b) {
                    HandlerThreadC19149c handlerThreadC19149c = this.f70512a;
                    handlerThreadC19149c.f70506b.getClass();
                    handlerThreadC19149c.f70506b.sendEmptyMessage(2);
                    this.f70513b = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
