package com.byazt.bsp;

import com.byazt.bsp.InterfaceC7271t;
import com.byazt.eyk.C7723a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.bsp.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 17, 16})
public abstract class AbstractC7272vf implements InterfaceC7271t {

    /* JADX INFO: renamed from: a */
    public InterfaceC7271t.i f30537a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC7271t.vf f30538dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC7271t.w f30539i;

    /* JADX INFO: renamed from: mj */
    public InterfaceC7271t.t f30540mj;

    /* JADX INFO: renamed from: t */
    public InterfaceC7271t.a f30541t;

    /* JADX INFO: renamed from: vf */
    public boolean f30542vf = false;

    /* JADX INFO: renamed from: w */
    public InterfaceC7271t.mj f30543w;

    /* JADX INFO: renamed from: y */
    public InterfaceC7271t.dt f30544y;

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: vf */
    public final void mo30193vf(InterfaceC7271t.i iVar) {
        this.f30537a = iVar;
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: vf */
    public final void mo30191vf(InterfaceC7271t.a aVar) {
        this.f30541t = aVar;
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: vf */
    public final void mo30196vf(InterfaceC7271t.vf vfVar) {
        this.f30538dt = vfVar;
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: vf */
    public final void mo30197vf(InterfaceC7271t.w wVar) {
        this.f30539i = wVar;
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: vf */
    public final void mo30195vf(InterfaceC7271t.t tVar) {
        this.f30540mj = tVar;
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: vf */
    public final void mo30192vf(InterfaceC7271t.dt dtVar) {
        this.f30544y = dtVar;
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: vf */
    public final void mo30194vf(InterfaceC7271t.mj mjVar) {
        this.f30543w = mjVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m30203vf() {
        this.f30537a = null;
        this.f30538dt = null;
        this.f30541t = null;
        this.f30539i = null;
        this.f30543w = null;
        this.f30540mj = null;
        this.f30544y = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m30199a() {
        try {
            InterfaceC7271t.i iVar = this.f30537a;
            if (iVar != null) {
                iVar.mo30181a(this);
            }
        } catch (Throwable th) {
            C7723a.m33726t("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnPrepared error: ", th);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m30202t() {
        try {
            InterfaceC7271t.a aVar = this.f30541t;
            if (aVar != null) {
                aVar.mo30185vf(this);
            }
        } catch (Throwable th) {
            C7723a.m33726t("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnCompletion error: ", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public final void m30204vf(int i) {
        try {
            InterfaceC7271t.vf vfVar = this.f30538dt;
            if (vfVar != null) {
                vfVar.mo30186vf(this, i);
            }
        } catch (Throwable th) {
            C7723a.m33726t("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnBufferingUpdate error: ", th);
        }
    }

    /* JADX INFO: renamed from: dt */
    public final void m30201dt() {
        try {
            InterfaceC7271t.w wVar = this.f30539i;
            if (wVar != null) {
                wVar.mo30183t(this);
            }
        } catch (Throwable th) {
            C7723a.m33726t("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnSeekComplete error: ", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public final void m30205vf(int i, int i2, int i3, int i4) {
        try {
            InterfaceC7271t.mj mjVar = this.f30543w;
            if (mjVar != null) {
                mjVar.mo30187vf(this, i, i2, i3, i4);
            }
        } catch (Throwable th) {
            C7723a.m33726t("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnVideoSizeChanged error: ", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public final boolean m30206vf(int i, int i2) {
        try {
            InterfaceC7271t.t tVar = this.f30540mj;
            if (tVar != null) {
                if (tVar.mo30188vf(this, i, i2)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            C7723a.m33726t("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnError error: ", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m30200a(int i, int i2) {
        try {
            InterfaceC7271t.dt dtVar = this.f30544y;
            if (dtVar != null) {
                if (dtVar.mo30182a(this, i, i2)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            C7723a.m33726t("AbstractMediaPlayer", "AbstractMediaPlayer.notifyOnInfo error: ", th);
            return false;
        }
    }

    @Override // com.byazt.bsp.InterfaceC7271t
    /* JADX INFO: renamed from: vf */
    public void mo30198vf(boolean z) {
        this.f30542vf = z;
    }
}
