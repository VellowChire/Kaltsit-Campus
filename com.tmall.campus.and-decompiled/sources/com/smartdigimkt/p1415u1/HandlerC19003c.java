package com.smartdigimkt.p1415u1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.u1.c */
/* JADX INFO: loaded from: classes6.dex */
public final class HandlerC19003c extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseAnimPlayerView f70148a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC19003c(BaseAnimPlayerView baseAnimPlayerView, Looper looper) {
        super(looper);
        this.f70148a = baseAnimPlayerView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        BaseAnimPlayerView baseAnimPlayerView = this.f70148a;
        if (baseAnimPlayerView.f69522o != null && baseAnimPlayerView.f69517j) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() + baseAnimPlayerView.f69501t;
            BaseAnimPlayerView baseAnimPlayerView2 = this.f70148a;
            baseAnimPlayerView.f69509b = jElapsedRealtime - baseAnimPlayerView2.f69502u;
            if (!baseAnimPlayerView2.f69518k && !baseAnimPlayerView2.f69519l) {
                baseAnimPlayerView2.f69518k = true;
                InterfaceC19011k interfaceC19011k = baseAnimPlayerView2.f69522o;
                if (interfaceC19011k != null) {
                    interfaceC19011k.mo77565f();
                }
            }
            BaseAnimPlayerView baseAnimPlayerView3 = this.f70148a;
            InterfaceC19011k interfaceC19011k2 = baseAnimPlayerView3.f69522o;
            if (interfaceC19011k2 != null) {
                interfaceC19011k2.mo77561b(baseAnimPlayerView3.f69509b);
            }
            BaseAnimPlayerView baseAnimPlayerView4 = this.f70148a;
            if (!baseAnimPlayerView4.f69513f && baseAnimPlayerView4.f69509b >= baseAnimPlayerView4.f69510c) {
                baseAnimPlayerView4.f69513f = true;
                InterfaceC19011k interfaceC19011k3 = baseAnimPlayerView4.f69522o;
                if (interfaceC19011k3 != null) {
                    interfaceC19011k3.mo77557a(25);
                }
            } else if (!baseAnimPlayerView4.f69514g && baseAnimPlayerView4.f69509b >= baseAnimPlayerView4.f69511d) {
                baseAnimPlayerView4.f69514g = true;
                InterfaceC19011k interfaceC19011k4 = baseAnimPlayerView4.f69522o;
                if (interfaceC19011k4 != null) {
                    interfaceC19011k4.mo77557a(50);
                }
            } else if (!baseAnimPlayerView4.f69515h && baseAnimPlayerView4.f69509b >= baseAnimPlayerView4.f69512e) {
                baseAnimPlayerView4.f69515h = true;
                InterfaceC19011k interfaceC19011k5 = baseAnimPlayerView4.f69522o;
                if (interfaceC19011k5 != null) {
                    interfaceC19011k5.mo77557a(75);
                }
            }
            BaseAnimPlayerView baseAnimPlayerView5 = this.f70148a;
            if (baseAnimPlayerView5.f69519l || baseAnimPlayerView5.f69509b < baseAnimPlayerView5.f69508a) {
                return;
            }
            baseAnimPlayerView5.f69517j = false;
            baseAnimPlayerView5.f69520m = null;
            baseAnimPlayerView5.f69507z = false;
            baseAnimPlayerView5.f69519l = true;
            InterfaceC19011k interfaceC19011k6 = baseAnimPlayerView5.f69522o;
            if (interfaceC19011k6 != null) {
                interfaceC19011k6.mo77556a();
            }
            this.f70148a.f69522o = null;
        }
    }
}
