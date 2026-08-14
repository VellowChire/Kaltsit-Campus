package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1310d2.C17684n;
import com.smartdigimkt.p1310d2.InterfaceC17653b;
import com.smartdigimkt.p1310d2.RunnableC17650a;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseG2CV2View extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public long f69653a;

    /* JADX INFO: renamed from: b */
    public InterfaceC17653b f69654b;

    /* JADX INFO: renamed from: c */
    public long f69655c;

    /* JADX INFO: renamed from: d */
    public RunnableC17650a f69656d;

    /* JADX INFO: renamed from: e */
    public InterfaceC17953e f69657e;

    /* JADX INFO: renamed from: f */
    public boolean f69658f;

    /* JADX INFO: renamed from: g */
    public boolean f69659g;

    public BaseG2CV2View(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m77821a() {
        if (this.f69654b == null || this.f69658f || !canStartNextAnim()) {
            return;
        }
        this.f69658f = true;
        ((C17684n) this.f69654b).f65527a.m76619c();
        pauseAnim();
    }

    public boolean canStartNextAnim() {
        return true;
    }

    public void init(long j, int i, int i2, InterfaceC17953e interfaceC17953e, InterfaceC17653b interfaceC17653b) {
        this.f69653a = j;
        this.f69657e = interfaceC17953e;
        this.f69654b = interfaceC17653b;
        this.f69658f = false;
        this.f69656d = new RunnableC17650a(this);
        initView(i, i2);
    }

    public abstract void initView(int i, int i2);

    public void pauseAnim() {
    }

    public void pauseAnimPlay() {
        if (this.f69659g) {
            this.f69659g = false;
            long j = this.f69653a;
            if (j > 0) {
                this.f69653a = Math.max(j - (SystemClock.elapsedRealtime() - this.f69655c), 0L);
            }
            C19202e c19202eM78157a = C19202e.m78157a();
            c19202eM78157a.f70788b.removeCallbacks(this.f69656d);
            pauseAnim();
        }
    }

    public void release() {
    }

    public void resumeAnim() {
    }

    public void resumeAnimPlay() {
        if (this.f69659g) {
            return;
        }
        this.f69659g = true;
        this.f69655c = SystemClock.elapsedRealtime();
        if (this.f69653a > 0) {
            resumeAnim();
            C19202e.m78157a().m78160a(this.f69653a, this.f69656d);
            return;
        }
        InterfaceC17653b interfaceC17653b = this.f69654b;
        if (interfaceC17653b != null) {
            ((C17684n) interfaceC17653b).f65527a.m76619c();
        }
    }

    public BaseG2CV2View(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseG2CV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69653a = 5000L;
        this.f69659g = false;
    }
}
