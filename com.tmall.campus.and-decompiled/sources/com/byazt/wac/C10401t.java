package com.byazt.wac;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.byazt.p271az.C7077g;
import com.byazt.p271az.C7088k;
import com.byazt.p386gf.C7966vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8571mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.InterfaceC9087c;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11134ot;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wac.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1151, 15})
public class C10401t extends C10402vf implements InterfaceC9087c {

    /* JADX INFO: renamed from: fo */
    public float f47277fo;

    /* JADX INFO: renamed from: g */
    public float f47278g;

    /* JADX INFO: renamed from: l */
    public AbstractViewOnTouchListenerC8137t f47279l;

    /* JADX INFO: renamed from: mj */
    public float f47280mj;

    /* JADX INFO: renamed from: w */
    public boolean f47281w;

    /* JADX INFO: renamed from: y */
    public float f47282y;

    /* JADX INFO: renamed from: z */
    public long f47283z;

    public C10401t(Activity activity, ViewGroup viewGroup, C8571mj c8571mj, C7088k c7088k, String str, int i, C7966vf c7966vf) {
        super(activity, viewGroup, c8571mj, c7088k, str, i, c7966vf);
    }

    @Override // com.byazt.wac.C10402vf
    /* JADX INFO: renamed from: vf */
    public void mo50816vf(JSONObject jSONObject) {
        this.f47284a.m50807vf((InterfaceC9087c) this);
        try {
            jSONObject.put("isPlayable", "true");
            jSONObject.put("remainTime", m50811i());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: i */
    private int m50811i() {
        return (int) (((double) (C11134ot.m54449i(this.f47297vf) * this.f47297vf.m28170dq())) / 100.0d);
    }

    @Override // com.byazt.wac.C10402vf
    /* JADX INFO: renamed from: vf */
    public void mo50815vf(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
        this.f47279l = abstractViewOnTouchListenerC8137t.m36670dt("fl_count_down");
    }

    /* JADX INFO: renamed from: vf */
    private void m50812vf(MotionEvent motionEvent) {
        if (!this.f47281w) {
            int displayDpi = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDisplayDpi();
            C8567dt.m39506vf("click", this.f47297vf, new C7077g.vf().m27957w(this.f47280mj).m27940i(this.f47282y).m27935dt(this.f47278g).m27944t(this.f47277fo).m27932a(this.f47283z).m27951vf(motionEvent.getEventTime()).m27936dt(motionEvent.getToolType(0)).m27941i(motionEvent.getDeviceId()).m27958w(this.f47290i).m27945t(C9420y.m44864qa().m44872a() ? 1 : 2).m27931a(displayDpi).m27949vf(C11112ab.m54288w(C9390c.getContext())).m27930a(C11112ab.m54251mj(C9390c.getContext())).m27950vf(C10635y.m51835a(this.f47297vf)).m27956vf(), this.f47286dt, true, null, -1, false, false);
        }
        this.f47281w = true;
    }

    @Override // com.byazt.wac.C10402vf
    /* JADX INFO: renamed from: dt */
    public void mo50814dt() {
        super.mo50814dt();
        m50813w();
    }

    /* JADX INFO: renamed from: w */
    private void m50813w() {
        Animation animation;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t = this.f47279l;
        if (abstractViewOnTouchListenerC8137t != null) {
            abstractViewOnTouchListenerC8137t.m36660a(8);
            View viewM36677g = this.f47279l.m36677g();
            if (viewM36677g == null || (animation = viewM36677g.getAnimation()) == null) {
                return;
            }
            animation.cancel();
        }
    }

    @Override // com.byazt.p537nb.InterfaceC9087c
    /* JADX INFO: renamed from: vf */
    public void mo42602vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent) {
        if (motionEvent == null || this.f47281w) {
            return;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f47283z = motionEvent.getDownTime();
            this.f47280mj = motionEvent.getRawX();
            this.f47282y = motionEvent.getRawY();
            m50813w();
            return;
        }
        if (action != 1) {
            return;
        }
        this.f47278g = motionEvent.getRawX();
        this.f47277fo = motionEvent.getRawY();
        m50812vf(motionEvent);
    }
}
