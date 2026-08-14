package com.byazt.qhs;

import android.os.Looper;
import android.os.Message;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.qhs.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 677, 63})
public class C9584a implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: a */
    public vf f43005a;

    /* JADX INFO: renamed from: t */
    public AtomicBoolean f43008t = new AtomicBoolean(true);

    /* JADX INFO: renamed from: vf */
    public final HandlerC8813gn f43009vf = new HandlerC8813gn(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: dt */
    public int f43006dt = 5;

    /* JADX INFO: renamed from: i */
    public int f43007i = 1;

    /* JADX INFO: renamed from: com.byazt.qhs.a$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo35346vf();

        /* JADX INFO: renamed from: vf */
        void mo35347vf(int i);
    }

    /* JADX INFO: renamed from: t */
    private void m45955t() {
        this.f43009vf.removeMessages(1);
        this.f43007i = 1;
    }

    /* JADX INFO: renamed from: vf */
    public void m45958vf() {
        m45955t();
    }

    /* JADX INFO: renamed from: vf */
    public void m45961vf(boolean z) {
        this.f43008t.set(z);
        if (!this.f43008t.get()) {
            m45953dt();
        } else {
            m45954i();
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m45953dt() {
        try {
            this.f43009vf.removeMessages(1);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private void m45954i() {
        try {
            this.f43009vf.sendEmptyMessage(1);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45957a() {
        m45955t();
        this.f43009vf.sendEmptyMessage(1);
    }

    /* JADX INFO: renamed from: vf */
    public void m45960vf(vf vfVar) {
        this.f43005a = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m45959vf(int i) {
        this.f43006dt = i;
        m45955t();
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what == 1) {
            m45956w();
        }
    }

    /* JADX INFO: renamed from: w */
    private void m45956w() {
        try {
            int i = this.f43007i;
            if (i >= this.f43006dt + 1) {
                vf vfVar = this.f43005a;
                if (vfVar != null) {
                    vfVar.mo35346vf();
                    return;
                }
                return;
            }
            int i2 = i + 1;
            this.f43007i = i2;
            vf vfVar2 = this.f43005a;
            if (vfVar2 != null) {
                vfVar2.mo35347vf(i2);
            }
            this.f43009vf.sendEmptyMessageDelayed(1, 1000L);
        } catch (Exception unused) {
        }
    }
}
