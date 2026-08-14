package com.byazt.vdc;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p399gv.C8070l;
import com.byazt.p427hz.C8196w;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p749wp.C10493dt;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p817zn.C11112ab;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 715, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_STREAM_RECEIVED_WINDOW})
public class NativeVideoView extends NativeVideoTsView implements InterfaceC8551t.vf {

    /* JADX INFO: renamed from: a */
    public C10320vf f46893a;

    /* JADX INFO: renamed from: cp */
    public boolean f46894cp;

    /* JADX INFO: renamed from: ot */
    public InterfaceC7246dt f46895ot;

    /* JADX INFO: renamed from: vf */
    public int f46896vf;

    public NativeVideoView(Context context) {
        super(context);
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo33214vf(true);
        }
        this.f47693c.set(true);
        setNeedNativeVideoPlayBtnVisible(false);
        setEnableBlur(true);
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    /* JADX INFO: renamed from: H_ */
    public void mo50398H_() {
        super.mo50398H_();
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    /* JADX INFO: renamed from: vf */
    public InterfaceC8551t mo34363vf(Context context, ViewGroup viewGroup, C7088k c7088k, String str, boolean z, boolean z2, boolean z3) {
        C10320vf c10320vf = new C10320vf(context, viewGroup, c7088k, str, z, z2, z3);
        this.f46893a = c10320vf;
        return c10320vf;
    }

    public void setPlayerType(int i) {
        this.f46896vf = i;
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    /* JADX INFO: renamed from: dt */
    public void mo50401dt() {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t == null) {
            mo50398H_();
        } else if ((interfaceC8551t instanceof C10493dt) && !m51134cz()) {
            ((C10493dt) this.f47707i).m51301f();
        }
        if (this.f47707i == null || !this.f47693c.get()) {
            return;
        }
        this.f47693c.set(false);
        mo51102mj();
        if (m51142lg()) {
            C11112ab.m54270vf((View) this.f47703fo, 0);
            ImageView imageView = this.f47713l;
            if (imageView != null) {
                C11112ab.m54270vf((View) imageView, 8);
            }
            if (C7104ox.m28719lg(this.f47698dt) != null) {
                C8196w c8196wM28724vf = C7104ox.m28724vf(4, this.f47698dt);
                c8196wM28724vf.setCid(this.f47698dt.mo28171dt());
                c8196wM28724vf.setWidth(this.f47736w.getWidth());
                c8196wM28724vf.setHeight(this.f47736w.getHeight());
                c8196wM28724vf.setLogExtra(this.f47698dt.mo28488w_());
                this.f47698dt.m28162dd(this.f46896vf);
                c8196wM28724vf.setPlayerType(this.f46896vf);
                c8196wM28724vf.setAudio(C8070l.m36175vf(this.f47698dt));
                c8196wM28724vf.setCurrent(this.f47707i.mo33219z());
                c8196wM28724vf.setQuiet(this.f47707i.mo33206tn());
                ((C10493dt) this.f47707i).m51299dt(this.f46896vf);
                ((C10493dt) this.f47707i).m51297a(this.f47698dt);
                m51151vf(c8196wM28724vf);
                this.f47707i.mo33204t(false);
                return;
            }
            C8826qa.m41125dt("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
            return;
        }
        if (this.f47707i.mo33182c()) {
            C11112ab.m54270vf((View) this.f47703fo, 0);
            return;
        }
        C8826qa.m41136vf("NativeVideoAdView", "attachTask.......mRlImgCover.....VISIBLE");
        m51141l();
        C11112ab.m54270vf((View) this.f47703fo, 0);
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    /* JADX INFO: renamed from: i */
    public void mo50402i() {
        super.mo50402i();
        C11112ab.m54270vf((View) this.f47703fo, 0);
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    public void setIsAutoPlay(boolean z) {
        super.setIsAutoPlay(z);
        C11112ab.m54270vf((View) this.f47703fo, 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m50404vf(boolean z, boolean z2) {
        m51141l();
        C11112ab.m54270vf((View) this.f47703fo, 0);
        C11112ab.m54270vf((View) this.f47711ju, z ? 0 : 8);
        C11112ab.m54270vf((View) this.f47743z, z2 ? 0 : 8);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC7246dt interfaceC7246dt = this.f46895ot;
        if (interfaceC7246dt != null) {
            int[] iArrMo29955vf = interfaceC7246dt.mo29955vf(i, i2);
            super.onMeasure(iArrMo29955vf[0], iArrMo29955vf[1]);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // com.byazt.p749wp.NativeVideoTsView
    /* JADX INFO: renamed from: vf */
    public boolean mo50405vf(long j, boolean z, boolean z2) {
        this.f47736w.setVisibility(0);
        if (this.f47707i == null) {
            this.f47707i = new C10493dt(getContext(), this.f47717mj, this.f47698dt, this.f47714lg, false, false);
        }
        if (m51140ju() || this.f47704g) {
            m51148vf(this.f47730t, 25, C7104ox.m28709a(this.f47698dt));
        }
        return false;
    }

    @Override // com.byazt.p749wp.NativeVideoTsView, com.byazt.p749wp.C10493dt.vf
    /* JADX INFO: renamed from: I_ */
    public void mo50399I_() {
        C11112ab.m54270vf((View) this.f47703fo, 8);
        super.mo50399I_();
    }

    @Override // com.byazt.p749wp.NativeVideoTsView, com.byazt.p465jp.InterfaceC8551t.vf
    /* JADX INFO: renamed from: a */
    public void mo39432a(long j, int i) {
        super.mo39432a(j, i);
        C11112ab.m54270vf((View) this.f47703fo, 0);
    }

    @Override // com.byazt.p749wp.NativeVideoTsView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (!this.f46894cp && i == 8) {
            mo50402i();
        }
    }

    public void setExtraMap(Map<String, Object> map) {
        InterfaceC8551t interfaceC8551t = this.f47707i;
        if (interfaceC8551t != null) {
            interfaceC8551t.mo34003a(map);
        }
    }

    /* JADX INFO: renamed from: S_ */
    public void m50400S_() {
        C10320vf c10320vf = this.f46893a;
        if (c10320vf != null) {
            c10320vf.mo34047y();
            C11112ab.m54270vf((View) this.f47703fo, 8);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m50406y() {
        C10320vf c10320vf = this.f46893a;
        if (c10320vf != null) {
            c10320vf.mo34045w();
        }
    }

    public void setLp(boolean z) {
        this.f46894cp = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m50403vf(InterfaceC7246dt interfaceC7246dt) {
        this.f46895ot = interfaceC7246dt;
    }
}
