package com.byazt.wac;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p468js.C8571mj;
import com.byazt.p537nb.C9098lg;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9087c;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p575oy.C9400jq;
import com.byazt.p662ss.InterfaceC10003mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11095w;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wac.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1151, 63})
public class C10400a implements InterfaceC9087c, InterfaceC9095jq {

    /* JADX INFO: renamed from: a */
    public C8571mj f47266a;

    /* JADX INFO: renamed from: dt */
    public vf f47267dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC9087c f47268i;

    /* JADX INFO: renamed from: mj */
    public int f47269mj;

    /* JADX INFO: renamed from: t */
    public AbstractViewOnTouchListenerC8137t<View> f47270t;

    /* JADX INFO: renamed from: vf */
    public Context f47271vf;

    /* JADX INFO: renamed from: w */
    public String f47272w;

    /* JADX INFO: renamed from: com.byazt.wac.a$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo50810vf(C9101qa c9101qa);
    }

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27536vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
    }

    public C10400a(Context context, C8571mj c8571mj, String str, int i) {
        this.f47271vf = context;
        this.f47266a = c8571mj;
        this.f47272w = str;
        this.f47269mj = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m50808vf(vf vfVar) {
        this.f47267dt = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m50807vf(InterfaceC9087c interfaceC9087c) {
        this.f47268i = interfaceC9087c;
    }

    /* JADX INFO: renamed from: vf */
    public void m50809vf(final JSONObject jSONObject, final JSONObject jSONObject2, final InterfaceC10003mj interfaceC10003mj) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m50805a(jSONObject, jSONObject2, interfaceC10003mj);
        } else {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.wac.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C10400a.this.m50805a(jSONObject, jSONObject2, interfaceC10003mj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m50805a(JSONObject jSONObject, JSONObject jSONObject2, InterfaceC10003mj interfaceC10003mj) {
        C9098lg c9098lg = new C9098lg(this.f47271vf);
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42662vf = c9098lg.m42662vf(jSONObject);
        this.f47270t = abstractViewOnTouchListenerC8137tM42662vf;
        if (abstractViewOnTouchListenerC8137tM42662vf == null) {
            C8571mj c8571mj = this.f47266a;
            if (c8571mj != null) {
                c8571mj.m39598vf(-1, "ugeno render fail");
            }
            if (interfaceC10003mj != null) {
                interfaceC10003mj.mo39931vf(-1, "");
                return;
            }
            return;
        }
        c9098lg.m42667vf((InterfaceC9087c) this);
        c9098lg.m42669vf((InterfaceC9095jq) this);
        c9098lg.m42657a(jSONObject2);
        this.f47266a.m39599vf(0L);
        if (interfaceC10003mj != null) {
            interfaceC10003mj.mo39932vf(this.f47270t);
        }
    }

    @Override // com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27537vf(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
        vf vfVar2;
        if (c9101qa == null || c9101qa.m42684a() != 1 || (vfVar2 = this.f47267dt) == null) {
            return;
        }
        vfVar2.mo50810vf(c9101qa);
    }

    @Override // com.byazt.p537nb.InterfaceC9087c
    /* JADX INFO: renamed from: vf */
    public void mo42602vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent) {
        InterfaceC9087c interfaceC9087c = this.f47268i;
        if (interfaceC9087c != null) {
            interfaceC9087c.mo42602vf(abstractViewOnTouchListenerC8137t, motionEvent);
        }
    }
}
