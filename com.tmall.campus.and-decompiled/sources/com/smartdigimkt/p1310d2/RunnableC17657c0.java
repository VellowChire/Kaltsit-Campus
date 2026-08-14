package com.smartdigimkt.p1310d2;

import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1359l1.InterfaceC18181r;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.smartdigimkt.d2.c0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17657c0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f65479a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f65480b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17663e0 f65481c;

    public RunnableC17657c0(C17663e0 c17663e0, int i, BaseG2CV2View baseG2CV2View) {
        this.f65481c = c17663e0;
        this.f65479a = i;
        this.f65480b = baseG2CV2View;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC17653b interfaceC17653b;
        Object obj;
        InterfaceC17653b interfaceC17653b2;
        Object obj2;
        if (this.f65479a != 11) {
            RelativeLayout relativeLayout = this.f65481c.f65495d;
            if (relativeLayout != null && ((relativeLayout.getMeasuredHeight() < 100 || this.f65481c.f65495d.getMeasuredWidth() < 200) && (interfaceC17653b2 = this.f65481c.f65499h) != null)) {
                C17684n c17684n = (C17684n) interfaceC17653b2;
                Map map = c17684n.f65527a.f65538j;
                if (map != null && (obj2 = map.get("native_ad_event_listener")) != null && (obj2 instanceof InterfaceC18181r)) {
                    ((InterfaceC18181r) obj2).mo76492a(2);
                }
                C17686o c17686o = c17684n.f65527a;
                C17663e0 c17663e0 = c17686o.f65536h;
                if (c17663e0 != null) {
                    c17663e0.m76614a();
                }
                c17686o.m76616a();
                ConcurrentLinkedQueue concurrentLinkedQueue = c17686o.f65535g;
                if (concurrentLinkedQueue != null) {
                    concurrentLinkedQueue.clear();
                    return;
                }
                return;
            }
        } else {
            RelativeLayout relativeLayout2 = this.f65481c.f65495d;
            if (relativeLayout2 != null && ((relativeLayout2.getMeasuredHeight() < AbstractC19247k.m78321a(this.f65481c.f65495d.getContext(), 180) || this.f65481c.f65495d.getMeasuredWidth() < AbstractC19247k.m78321a(this.f65481c.f65495d.getContext(), 50)) && (interfaceC17653b = this.f65481c.f65499h) != null)) {
                C17684n c17684n2 = (C17684n) interfaceC17653b;
                Map map2 = c17684n2.f65527a.f65538j;
                if (map2 != null && (obj = map2.get("native_ad_event_listener")) != null && (obj instanceof InterfaceC18181r)) {
                    ((InterfaceC18181r) obj).mo76492a(2);
                }
                C17686o c17686o2 = c17684n2.f65527a;
                C17663e0 c17663e02 = c17686o2.f65536h;
                if (c17663e02 != null) {
                    c17663e02.m76614a();
                }
                c17686o2.m76616a();
                ConcurrentLinkedQueue concurrentLinkedQueue2 = c17686o2.f65535g;
                if (concurrentLinkedQueue2 != null) {
                    concurrentLinkedQueue2.clear();
                    return;
                }
                return;
            }
        }
        this.f65480b.setVisibility(0);
    }
}
