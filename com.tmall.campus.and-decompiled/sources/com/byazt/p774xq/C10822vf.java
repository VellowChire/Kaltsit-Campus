package com.byazt.p774xq;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.xq.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1228, 16})
public final class C10822vf {

    /* JADX INFO: renamed from: vf */
    public volatile C10820dt<HandlerC10819a> f49320vf = C10820dt.m52877vf(2);

    /* JADX INFO: renamed from: vf */
    public HandlerC10819a m52884vf(InterfaceC9804fj.vf vfVar, final String str) {
        HandlerC10819a handlerC10819a = this.f49320vf != null ? (HandlerC10819a) this.f49320vf.m52879vf() : null;
        if (handlerC10819a != null) {
            handlerC10819a.m52876vf(vfVar);
            handlerC10819a.post(new Runnable() { // from class: com.byazt.xq.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().setName(str);
                }
            });
            return handlerC10819a;
        }
        return m52881a(vfVar, str);
    }

    /* JADX INFO: renamed from: vf */
    public Handler m52883vf(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "csj-handler";
        }
        return m52884vf(null, str);
    }

    /* JADX INFO: renamed from: a */
    private HandlerC10819a m52881a(InterfaceC9804fj.vf vfVar, String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        return new HandlerC10819a(handlerThread.getLooper(), vfVar);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m52886vf(Handler handler) {
        if (this.f49320vf == null) {
            if (handler != null) {
                handler.getLooper().quit();
            }
            return false;
        }
        if (!(handler instanceof HandlerC10819a)) {
            return false;
        }
        HandlerC10819a handlerC10819a = (HandlerC10819a) handler;
        if (this.f49320vf.m52880vf(handlerC10819a)) {
            return true;
        }
        handlerC10819a.m52874a();
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m52885vf() {
        m52882vf(0);
        this.f49320vf = null;
    }

    /* JADX INFO: renamed from: vf */
    private void m52882vf(int i) {
        HandlerC10819a handlerC10819a;
        while (this.f49320vf.m52878a() > i && (handlerC10819a = (HandlerC10819a) this.f49320vf.m52879vf()) != null) {
            handlerC10819a.m52874a();
        }
    }
}
