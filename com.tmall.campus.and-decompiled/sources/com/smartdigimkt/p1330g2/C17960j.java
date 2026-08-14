package com.smartdigimkt.p1330g2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1310d2.C17663e0;
import com.smartdigimkt.p1310d2.C17686o;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.smartdigimkt.g2.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C17960j extends AbstractC17955f {

    /* JADX INFO: renamed from: i */
    public boolean f66479i = false;

    /* JADX INFO: renamed from: j */
    public C17686o f66480j;

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76937a(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, InterfaceC17953e interfaceC17953e) {
        super.mo76937a(context, abstractC18074c, c18016a, viewGroup, relativeLayout, view, i, interfaceC17953e);
        this.f66480j = new C17686o(context, abstractC18074c, c18016a, i, relativeLayout, view, interfaceC17953e);
    }

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76936a(int i, HashMap map) {
        C17686o c17686o;
        int i2;
        C17663e0 c17663e0;
        int i3;
        C17686o c17686o2;
        if (i == 107 || i == 108) {
            if (this.f66467e != 1 || (c17686o = this.f66480j) == null) {
                return;
            }
            C17663e0 c17663e02 = c17686o.f65536h;
            if (c17663e02 != null) {
                c17663e02.m76614a();
            }
            c17686o.m76616a();
            ConcurrentLinkedQueue concurrentLinkedQueue = c17686o.f65535g;
            if (concurrentLinkedQueue != null) {
                concurrentLinkedQueue.clear();
            }
            this.f66480j = null;
            return;
        }
        if (i == 110) {
            C17686o c17686o3 = this.f66480j;
            if (c17686o3 != null) {
                if (this.f66479i || (i2 = this.f66467e) == 1 || i2 == 2) {
                    c17686o3.m76618b();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 111) {
            C17686o c17686o4 = this.f66480j;
            if (c17686o4 != null) {
                if ((this.f66479i || (i3 = this.f66467e) == 1 || i3 == 2) && (c17663e0 = c17686o4.f65536h) != null) {
                    c17663e0.m76614a();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 113) {
            C17686o c17686o5 = this.f66480j;
            if (c17686o5 != null) {
                C17663e0 c17663e03 = c17686o5.f65536h;
                if (c17663e03 != null) {
                    c17663e03.m76614a();
                }
                c17686o5.m76616a();
                ConcurrentLinkedQueue concurrentLinkedQueue2 = c17686o5.f65535g;
                if (concurrentLinkedQueue2 != null) {
                    concurrentLinkedQueue2.clear();
                }
                this.f66480j = null;
                return;
            }
            return;
        }
        if (i == 114) {
            this.f66479i = true;
            C17686o c17686o6 = this.f66480j;
            if (c17686o6 != null) {
                c17686o6.f65538j = map;
                c17686o6.m76618b();
                return;
            }
            return;
        }
        if (i == 119 && (c17686o2 = this.f66480j) != null) {
            C17663e0 c17663e04 = c17686o2.f65536h;
            if (c17663e04 != null) {
                c17663e04.m76614a();
            }
            c17686o2.m76616a();
            ConcurrentLinkedQueue concurrentLinkedQueue3 = c17686o2.f65535g;
            if (concurrentLinkedQueue3 != null) {
                concurrentLinkedQueue3.clear();
            }
            this.f66480j = null;
        }
    }
}
