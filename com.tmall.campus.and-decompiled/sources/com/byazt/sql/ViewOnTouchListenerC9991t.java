package com.byazt.sql;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.sql.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1668, 15})
public class ViewOnTouchListenerC9991t implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public float f44953a;

    /* JADX INFO: renamed from: dt */
    public vf f44954dt;

    /* JADX INFO: renamed from: i */
    public int f44955i;

    /* JADX INFO: renamed from: t */
    public boolean f44956t;

    /* JADX INFO: renamed from: vf */
    public float f44957vf;

    /* JADX INFO: renamed from: w */
    public Context f44958w;

    /* JADX INFO: renamed from: com.byazt.sql.t$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo48234a();

        /* JADX INFO: renamed from: vf */
        void mo48235vf();
    }

    public ViewOnTouchListenerC9991t(Context context, vf vfVar, int i) {
        this.f44958w = context;
        this.f44955i = i;
        this.f44954dt = vfVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f44957vf = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                this.f44953a = y;
                if (Math.abs(y - this.f44957vf) > 10.0f) {
                    this.f44956t = true;
                }
            }
        } else {
            if (!this.f44956t) {
                vf vfVar = this.f44954dt;
                if (vfVar != null) {
                    vfVar.mo48234a();
                }
                return true;
            }
            int iM54235dt = C11112ab.m54235dt(this.f44958w, Math.abs(this.f44953a - this.f44957vf));
            if (this.f44953a - this.f44957vf < 0.0f && iM54235dt > this.f44955i) {
                vf vfVar2 = this.f44954dt;
                if (vfVar2 != null) {
                    vfVar2.mo48235vf();
                }
            } else {
                vf vfVar3 = this.f44954dt;
                if (vfVar3 != null) {
                    vfVar3.mo48234a();
                }
            }
        }
        return true;
    }
}
