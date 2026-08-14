package com.byazt.p320dd;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.bsp.C7270dt;
import com.byazt.p401gx.C8084fo;
import com.byazt.p401gx.C8088t;
import com.byazt.p427hz.C8192dt;
import com.byazt.p427hz.C8196w;
import com.byazt.p433if.C8300c;
import com.byazt.p433if.C8318y;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p505ln.C8826qa;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p611qp.InterfaceC9642t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.huawei.hms.adapter.internal.CommonCode;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.dd.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, 63})
public class C7478a extends C7486mj {

    /* JADX INFO: renamed from: fo */
    public C7270dt f31603fo;

    /* JADX INFO: renamed from: g */
    public float f31604g;

    /* JADX INFO: renamed from: h */
    public LottieAnimationView f31605h;

    /* JADX INFO: renamed from: ju */
    public vf f31606ju;

    /* JADX INFO: renamed from: l */
    public volatile boolean f31607l;

    /* JADX INFO: renamed from: lg */
    public final Handler f31608lg;

    /* JADX INFO: renamed from: qa */
    public final Runnable f31609qa;

    /* JADX INFO: renamed from: y */
    public float f31610y;

    /* JADX INFO: renamed from: z */
    public InterfaceC9641mj.vf f31611z;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7478a(C8318y c8318y, C7490y c7490y, final Context context) {
        JSONObject jSONObject;
        super(c8318y, c7490y);
        this.f31610y = -1.0f;
        this.f31604g = -1.0f;
        this.f31608lg = new Handler(Looper.getMainLooper());
        this.f31609qa = new Runnable() { // from class: com.byazt.dd.a.4
            @Override // java.lang.Runnable
            public void run() {
                if (C7478a.this.f31605h != null) {
                    C7478a.this.f31605h.invalidate();
                }
                C7478a.this.f31608lg.postDelayed(C7478a.this.f31609qa, 40L);
            }
        };
        if (((C7486mj) this).f31673mj == null || c8318y == null || context == null) {
            return;
        }
        LottieAnimationView lottieAnimationViewM38093a = c8318y.m38093a();
        this.f31605h = lottieAnimationViewM38093a;
        if (lottieAnimationViewM38093a == null) {
            return;
        }
        float fM36265vf = C8084fo.m36265vf();
        this.f31610y = (int) (((C7486mj) this).f31673mj.m37962vf() * fM36265vf);
        this.f31604g = (int) (((C7486mj) this).f31673mj.m37950a() * fM36265vf);
        C8300c c8300cM38128pw = c8318y.m38128pw();
        if (c8300cM38128pw != null) {
            String strMo30647vf = c8300cM38128pw.mo30647vf(((C7486mj) this).f31673mj.m37956ju());
            if (TextUtils.isEmpty(strMo30647vf)) {
                jSONObject = null;
            } else {
                try {
                    jSONObject = new JSONObject(strMo30647vf);
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                    jSONObject = null;
                }
            }
        }
        if (jSONObject != null) {
            final String strOptString = jSONObject.optString("file_hash");
            final String strOptString2 = jSONObject.optString(C4594s.a.f12185b);
            jSONObject.optString("video_duration");
            jSONObject.optString(CommonCode.MapKey.HAS_RESOLUTION);
            if (TextUtils.isEmpty(strOptString2)) {
                return;
            }
            vf vfVar = new vf(context);
            this.f31606ju = vfVar;
            vfVar.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.byazt.dd.a.1
                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                    C7478a.this.m31888vf(strOptString2, strOptString, context, surfaceTexture);
                    C7478a.this.m31880jq();
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                    C7478a.this.m31881lg();
                    surfaceTexture.release();
                    C7478a.this.m31877cz();
                    return true;
                }
            });
            this.f31605h.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.dd.a.2
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    if (C7478a.this.f31605h == view) {
                        if (C7478a.this.m31963a()) {
                            C7478a.this.f31605h.removeOnAttachStateChangeListener(this);
                        } else {
                            C7478a.this.m31975vf(new Runnable() { // from class: com.byazt.dd.a.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    C7478a.this.m31883qa();
                                }
                            });
                        }
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    if (C7478a.this.f31605h == view) {
                        C7478a.this.m31975vf(new Runnable() { // from class: com.byazt.dd.a.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                ViewParent parent = C7478a.this.f31606ju.getParent();
                                if (parent instanceof ViewGroup) {
                                    ((ViewGroup) parent).removeView(C7478a.this.f31606ju);
                                }
                            }
                        });
                    }
                }
            });
            m31883qa();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m31888vf(String str, String str2, Context context, SurfaceTexture surfaceTexture) {
        m31881lg();
        LottieAnimationView lottieAnimationView = this.f31605h;
        C7270dt c7270dt = new C7270dt("uttie", lottieAnimationView != null ? lottieAnimationView.getVideoStats() : null);
        this.f31603fo = c7270dt;
        c7270dt.setSurface(surfaceTexture);
        InterfaceC9641mj.vf vfVar = new InterfaceC9641mj.vf() { // from class: com.byazt.dd.a.3
            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onBufferEnd(InterfaceC9641mj interfaceC9641mj, int i) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onBufferStart(InterfaceC9641mj interfaceC9641mj, int i, int i2, int i3) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onBufferingUpdate(InterfaceC9641mj interfaceC9641mj, int i) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onCompletion(InterfaceC9641mj interfaceC9641mj) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onMonitorLog(InterfaceC9641mj interfaceC9641mj, JSONObject jSONObject, String str3) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onPause(InterfaceC9641mj interfaceC9641mj) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onPlayPositionUpdate(InterfaceC9641mj interfaceC9641mj, long j, long j2) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onRelease(InterfaceC9641mj interfaceC9641mj) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onRenderStart(InterfaceC9641mj interfaceC9641mj, long j) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onResume(InterfaceC9641mj interfaceC9641mj) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onSeekCompletion(InterfaceC9641mj interfaceC9641mj, boolean z) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onStart(InterfaceC9641mj interfaceC9641mj) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onVideoSizeChanged(InterfaceC9641mj interfaceC9641mj, int i, int i2) {
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onPrepared(InterfaceC9641mj interfaceC9641mj) {
                C7478a.this.f31607l = true;
                interfaceC9641mj.setLoop(true);
            }

            @Override // com.byazt.p611qp.InterfaceC9641mj.vf
            public void onError(InterfaceC9641mj interfaceC9641mj, InterfaceC9642t interfaceC9642t) {
                C8826qa.m41125dt("uttie-video", interfaceC9642t.getCode() + SymbolExpUtil.SYMBOL_COLON + interfaceC9642t.getExtraCode() + SymbolExpUtil.SYMBOL_COLON + interfaceC9642t.getMsg());
            }
        };
        this.f31611z = vfVar;
        this.f31603fo.addIVideoPlayerCallback(vfVar);
        C8192dt c8192dt = new C8192dt();
        c8192dt.setVideo_url(str);
        c8192dt.setFileHash(str2);
        this.f31603fo.setDataSource(new C8196w(C8088t.m36321a(context), c8192dt, null, 0, 0));
        this.f31603fo.setQuietPlay(true);
        this.f31603fo.start(true, 0L, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lg */
    public void m31881lg() {
        if (this.f31603fo != null) {
            if (this.f31607l) {
                this.f31603fo.stop();
            }
            this.f31603fo.release();
            this.f31603fo = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: qa */
    public void m31883qa() {
        ViewParent parent = this.f31606ju.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f31606ju);
        }
        ViewParent parent2 = this.f31605h.getParent();
        if (parent2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent2;
            int i = 0;
            while (i < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof vf) {
                    viewGroup.removeView(childAt);
                    i--;
                }
                i++;
            }
            this.f31606ju.setTranslationX(2.1474836E9f);
            viewGroup.addView(this.f31606ju);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public void m31877cz() {
        this.f31608lg.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jq */
    public void m31880jq() {
        m31877cz();
        if (this.f31605h != null) {
            this.f31608lg.postDelayed(this.f31609qa, 40L);
        }
    }

    @Override // com.byazt.p320dd.C7486mj, com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: a */
    public void mo31892a(Canvas canvas, Matrix matrix, int i) {
        if (this.f31610y <= 0.0f || this.f31606ju == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        m31971vf(i);
        float fM31978y = m31978y();
        m31885vf(this.f31606ju, (int) this.f31610y, (int) this.f31604g);
        this.f31606ju.setAlpha(fM31978y);
        this.f31606ju.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: renamed from: vf */
    private static void m31885vf(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    /* JADX INFO: renamed from: com.byazt.dd.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 59, 108})
    public static class vf extends TextureView {
        public vf(Context context) {
            super(context);
        }
    }
}
