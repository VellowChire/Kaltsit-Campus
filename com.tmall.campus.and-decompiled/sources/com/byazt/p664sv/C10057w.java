package com.byazt.p664sv;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sv.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 80})
public class C10057w extends RecyclerView.AbstractC10041tn {

    /* JADX INFO: renamed from: t */
    public PointF f45468t;

    /* JADX INFO: renamed from: w */
    public final float f45470w;

    /* JADX INFO: renamed from: vf */
    public final LinearInterpolator f45469vf = new LinearInterpolator();

    /* JADX INFO: renamed from: a */
    public final DecelerateInterpolator f45465a = new DecelerateInterpolator();

    /* JADX INFO: renamed from: dt */
    public int f45466dt = 0;

    /* JADX INFO: renamed from: i */
    public int f45467i = 0;

    /* JADX INFO: renamed from: a */
    private int m48986a(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    public C10057w(Context context) {
        this.f45470w = mo48845vf(context.getResources().getDisplayMetrics());
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10041tn
    /* JADX INFO: renamed from: vf */
    public void mo48747vf(View view, RecyclerView.C10024c c10024c, RecyclerView.AbstractC10041tn.vf vfVar) {
        int iM48988a = m48988a(view, m48987a());
        int iM48992vf = m48992vf(view, m48989t());
        int iM48990vf = m48990vf((int) Math.sqrt((iM48988a * iM48988a) + (iM48992vf * iM48992vf)));
        if (iM48990vf > 0) {
            vfVar.update(-iM48988a, -iM48992vf, iM48990vf, this.f45465a);
        }
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10041tn
    /* JADX INFO: renamed from: vf */
    public void mo48745vf(int i, int i2, RecyclerView.C10024c c10024c, RecyclerView.AbstractC10041tn.vf vfVar) {
        if (m48737g() == 0) {
            m48739i();
            return;
        }
        this.f45466dt = m48986a(this.f45466dt, i);
        int iM48986a = m48986a(this.f45467i, i2);
        this.f45467i = iM48986a;
        if (this.f45466dt == 0 && iM48986a == 0) {
            m48993vf(vfVar);
        }
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10041tn
    /* JADX INFO: renamed from: vf */
    public void mo48743vf() {
        this.f45467i = 0;
        this.f45466dt = 0;
        this.f45468t = null;
    }

    /* JADX INFO: renamed from: vf */
    public float mo48845vf(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: renamed from: vf */
    public int m48990vf(int i) {
        return (int) Math.ceil(((double) mo48844a(i)) / 0.3356d);
    }

    /* JADX INFO: renamed from: a */
    public int mo48844a(int i) {
        return (int) Math.ceil(Math.abs(i) * this.f45470w);
    }

    /* JADX INFO: renamed from: a */
    public int m48987a() {
        PointF pointF = this.f45468t;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.x;
        if (f != 0.0f) {
            return f > 0.0f ? 1 : -1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: t */
    public int m48989t() {
        PointF pointF = this.f45468t;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.y;
        if (f != 0.0f) {
            return f > 0.0f ? 1 : -1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public void m48993vf(RecyclerView.AbstractC10041tn.vf vfVar) {
        PointF pointFM48735dt = m48735dt(m48750y());
        if (pointFM48735dt != null && (pointFM48735dt.x != 0.0f || pointFM48735dt.y != 0.0f)) {
            m48746vf(pointFM48735dt);
            this.f45468t = pointFM48735dt;
            this.f45466dt = (int) (pointFM48735dt.x * 10000.0f);
            this.f45467i = (int) (pointFM48735dt.y * 10000.0f);
            vfVar.update((int) (this.f45466dt * 1.2f), (int) (this.f45467i * 1.2f), (int) (mo48844a(10000) * 1.2f), this.f45469vf);
            return;
        }
        vfVar.m48753vf(m48750y());
        m48739i();
    }

    /* JADX INFO: renamed from: vf */
    public int m48991vf(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public int m48992vf(View view, int i) {
        RecyclerView.AbstractC10029g abstractC10029gM48736dt = m48736dt();
        if (abstractC10029gM48736dt == null || !abstractC10029gM48736dt.mo48557dt()) {
            return 0;
        }
        RecyclerView.C10028fo c10028fo = (RecyclerView.C10028fo) view.getLayoutParams();
        return m48991vf(abstractC10029gM48736dt.m48629y(view) - ((ViewGroup.MarginLayoutParams) c10028fo).topMargin, abstractC10029gM48736dt.m48559fo(view) + ((ViewGroup.MarginLayoutParams) c10028fo).bottomMargin, abstractC10029gM48736dt.m48583pw(), abstractC10029gM48736dt.m48582p() - abstractC10029gM48736dt.m48593td(), i);
    }

    /* JADX INFO: renamed from: a */
    public int m48988a(View view, int i) {
        RecyclerView.AbstractC10029g abstractC10029gM48736dt = m48736dt();
        if (abstractC10029gM48736dt == null || !abstractC10029gM48736dt.mo48592t()) {
            return 0;
        }
        RecyclerView.C10028fo c10028fo = (RecyclerView.C10028fo) view.getLayoutParams();
        return m48991vf(abstractC10029gM48736dt.m48577mj(view) - ((ViewGroup.MarginLayoutParams) c10028fo).leftMargin, abstractC10029gM48736dt.m48561g(view) + ((ViewGroup.MarginLayoutParams) c10028fo).rightMargin, abstractC10029gM48736dt.m48558e(), abstractC10029gM48736dt.m48549cp() - abstractC10029gM48736dt.m48628ww(), i);
    }
}
