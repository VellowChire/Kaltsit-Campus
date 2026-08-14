package com.byazt.yvs;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.byazt.cxp.C7461dt;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11137pw;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.byazt.yvs.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C11012y {

    /* JADX INFO: renamed from: i */
    public static volatile String f50478i;

    /* JADX INFO: renamed from: w */
    public static String f50480w;

    /* JADX INFO: renamed from: vf */
    public GLSurfaceView f50485vf;

    /* JADX INFO: renamed from: mj */
    public static AtomicBoolean f50479mj = new AtomicBoolean();

    /* JADX INFO: renamed from: y */
    public static AtomicInteger f50481y = new AtomicInteger();

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f50483dt = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public Handler f50482a = C8811fo.m41000vf();

    /* JADX INFO: renamed from: t */
    public Handler f50484t = C8811fo.m40998a();

    /* JADX INFO: renamed from: com.byazt.yvs.y$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo53803vf(GLSurfaceView gLSurfaceView);
    }

    /* JADX INFO: renamed from: vf */
    public static String m53796vf() {
        if (!TextUtils.isEmpty(f50478i)) {
            return f50478i;
        }
        String strM31697t = C7461dt.m31667vf().m31697t("dev20", LongCompanionObject.MAX_VALUE);
        f50478i = strM31697t;
        if (!TextUtils.isEmpty(strM31697t)) {
            return f50478i;
        }
        if (!TextUtils.isEmpty(f50480w)) {
            return f50480w;
        }
        String strM31697t2 = C7461dt.m31667vf().m31697t("dev21", LongCompanionObject.MAX_VALUE);
        f50480w = strM31697t2;
        if (!TextUtils.isEmpty(strM31697t2)) {
            return f50480w;
        }
        if (f50481y.addAndGet(1) >= 3) {
            return f50480w;
        }
        String strM54608vf = C11137pw.m54608vf("ro.board.gpu");
        f50480w = strM54608vf;
        if (TextUtils.isEmpty(strM54608vf)) {
            f50480w = C11137pw.m54608vf("ro.hardware.egl");
        }
        if (!TextUtils.isEmpty(f50480w)) {
            C7461dt.m31667vf().m31700t("dev21", f50480w);
        }
        return f50480w;
    }

    /* JADX INFO: renamed from: vf */
    public static void m53799vf(View view) {
        if (TextUtils.isEmpty(f50478i) && (view instanceof ViewGroup) && C9390c.m44357a().m52254em() && f50479mj.compareAndSet(false, true)) {
            String strM31697t = C7461dt.m31667vf().m31697t("dev20", LongCompanionObject.MAX_VALUE);
            if (!TextUtils.isEmpty(strM31697t)) {
                f50478i = strM31697t;
            } else {
                new C11012y().m53802vf((ViewGroup) view, new InterfaceC11008mj() { // from class: com.byazt.yvs.y.1
                    @Override // com.byazt.yvs.InterfaceC11008mj
                    /* JADX INFO: renamed from: vf */
                    public void mo53740vf(String str) {
                        String unused = C11012y.f50478i = str;
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        C7461dt.m31667vf().m31700t("dev20", C11012y.f50478i);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m53802vf(final ViewGroup viewGroup, final InterfaceC11008mj interfaceC11008mj) {
        Handler handler = this.f50484t;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.byazt.yvs.y.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Context context = viewGroup.getContext();
                        C11012y.this.f50485vf = new GLSurfaceView(context);
                        C11012y.this.f50485vf.setAlpha(0.0f);
                        C11012y.this.f50485vf.setLayoutParams(new FrameLayout.LayoutParams(1, 1));
                        viewGroup.addView(C11012y.this.f50485vf);
                        C11012y c11012y = C11012y.this;
                        c11012y.m53800vf(viewGroup, c11012y.f50485vf, interfaceC11008mj, new vf() { // from class: com.byazt.yvs.y.2.1
                            @Override // com.byazt.yvs.C11012y.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo53803vf(GLSurfaceView gLSurfaceView) {
                                C11012y.this.m53798vf(gLSurfaceView);
                            }
                        });
                    } catch (Throwable th) {
                        C8826qa.m41125dt("gpuInfo", th.getMessage());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m53798vf(final GLSurfaceView gLSurfaceView) {
        Handler handler = this.f50484t;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.byazt.yvs.y.3
                @Override // java.lang.Runnable
                public void run() {
                    ViewParent parent = gLSurfaceView.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(gLSurfaceView);
                    }
                    C11012y.this.f50485vf = null;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m53800vf(ViewGroup viewGroup, final GLSurfaceView gLSurfaceView, final InterfaceC11008mj interfaceC11008mj, final vf vfVar) {
        final String[] strArr = new String[1];
        final Runnable runnable = new Runnable() { // from class: com.byazt.yvs.y.4
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC11008mj interfaceC11008mj2;
                C11012y.this.f50483dt.set(true);
                try {
                    gLSurfaceView.onPause();
                    String str = strArr[0];
                    if (str != null && (interfaceC11008mj2 = interfaceC11008mj) != null) {
                        interfaceC11008mj2.mo53740vf(str);
                    }
                    vf vfVar2 = vfVar;
                    if (vfVar2 != null) {
                        vfVar2.mo53803vf(gLSurfaceView);
                    }
                } catch (Throwable th) {
                    C8826qa.m41125dt("gpuInfo2", th.getMessage());
                }
            }
        };
        try {
            gLSurfaceView.setEGLContextClientVersion(2);
            gLSurfaceView.setRenderer(new GLSurfaceView.Renderer() { // from class: com.byazt.yvs.y.5
                @Override // android.opengl.GLSurfaceView.Renderer
                public void onSurfaceChanged(GL10 gl10, int i, int i2) {
                }

                @Override // android.opengl.GLSurfaceView.Renderer
                public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
                    strArr[0] = GLES20.glGetString(7937);
                    Handler handler = C11012y.this.f50482a;
                    if (handler == null || C11012y.this.f50483dt.get()) {
                        return;
                    }
                    handler.removeCallbacks(runnable);
                    handler.post(runnable);
                }

                @Override // android.opengl.GLSurfaceView.Renderer
                public void onDrawFrame(GL10 gl10) {
                    gLSurfaceView.setRenderMode(0);
                }
            });
            gLSurfaceView.setRenderMode(0);
            Handler handler = this.f50482a;
            if (handler != null) {
                handler.postDelayed(runnable, 2000L);
            }
        } catch (Throwable th) {
            C8826qa.m41125dt("gpuInfo1", th.getMessage());
        }
    }
}
