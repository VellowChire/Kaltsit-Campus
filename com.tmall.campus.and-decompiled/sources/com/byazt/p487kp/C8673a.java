package com.byazt.p487kp;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7109r;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p505ln.C8819lg;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.EmptyView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p726vr.UpieImageView;
import com.byazt.p763xd.C10674z;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.sto.C10008a;
import com.byazt.wwl.C10582vf;
import com.byazt.yvs.C11012y;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.kp.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 375, 63})
public class C8673a {

    /* JADX INFO: renamed from: a */
    public final TTBaseVideoActivity f38351a;

    /* JADX INFO: renamed from: dt */
    public final int f38352dt;

    /* JADX INFO: renamed from: fo */
    public TextView f38353fo;

    /* JADX INFO: renamed from: g */
    public FrameLayout f38354g;

    /* JADX INFO: renamed from: i */
    public final float f38355i;

    /* JADX INFO: renamed from: ju */
    public int f38356ju = 3;

    /* JADX INFO: renamed from: l */
    public TextView f38357l;

    /* JADX INFO: renamed from: mj */
    public ViewGroup f38358mj;

    /* JADX INFO: renamed from: t */
    public final C7088k f38359t;

    /* JADX INFO: renamed from: vf */
    public final String f38360vf;

    /* JADX INFO: renamed from: w */
    public final boolean f38361w;

    /* JADX INFO: renamed from: y */
    public RelativeLayout f38362y;

    /* JADX INFO: renamed from: z */
    public RelativeLayout f38363z;

    /* JADX INFO: renamed from: a */
    public void mo40127a(int i) {
    }

    /* JADX INFO: renamed from: dt */
    public void mo40128dt(int i) {
    }

    /* JADX INFO: renamed from: fo */
    public void mo40129fo() {
    }

    /* JADX INFO: renamed from: t */
    public void mo40136t(int i) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo40139vf(DownloadListener downloadListener) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo40141vf(C10008a c10008a, C10008a c10008a2) {
    }

    public C8673a(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, boolean z) {
        this.f38351a = tTBaseVideoActivity;
        this.f38359t = c7088k;
        this.f38352dt = c7088k.m28362qw();
        this.f38355i = c7088k.m28183ej();
        this.f38361w = z;
        this.f38360vf = z ? "rewarded_video" : "fullscreen_interstitial_ad";
    }

    /* JADX INFO: renamed from: vf */
    public void mo40138vf() {
        ViewGroup viewGroup = (ViewGroup) this.f38351a.findViewById(2114387959);
        this.f38358mj = viewGroup;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(-16777216);
        }
        C11012y.m53799vf(this.f38358mj);
        if (C7084if.m28061vf(this.f38359t) != 2) {
            m40125a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40125a() {
        ViewGroup viewGroup = this.f38358mj;
        if (viewGroup != null) {
            EmptyView emptyViewM40126vf = m40126vf(viewGroup);
            if (emptyViewM40126vf == null) {
                C7088k c7088k = this.f38359t;
                EmptyView emptyView = new EmptyView(this.f38351a, this.f38358mj, c7088k != null ? c7088k.m28481vz() : 1000);
                emptyView.m44346vf(this.f38359t, this.f38360vf);
                this.f38358mj.addView(emptyView);
                emptyViewM40126vf = emptyView;
            }
            emptyViewM40126vf.setNeedCheckingShow(false);
            emptyViewM40126vf.setCallback(new EmptyView.InterfaceC9386vf() { // from class: com.byazt.kp.a.1
                @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
                /* JADX INFO: renamed from: a */
                public void mo29627a() {
                }

                @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
                /* JADX INFO: renamed from: vf */
                public void mo29628vf() {
                }

                @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
                /* JADX INFO: renamed from: vf */
                public void mo29629vf(View view, Map<String, Object> map) {
                }

                @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
                /* JADX INFO: renamed from: vf */
                public void mo29630vf(boolean z) {
                }
            });
        }
    }

    /* JADX INFO: renamed from: z */
    public void m40143z() {
        if (this.f38361w) {
            int iM28410to = this.f38359t.m28410to();
            this.f38356ju = iM28410to;
            if (iM28410to == -200) {
                C10674z c10674zM44357a = C9390c.m44357a();
                StringBuilder sb = new StringBuilder();
                sb.append(C11136po.m54514l(this.f38359t));
                this.f38356ju = c10674zM44357a.m52436z(sb.toString());
            }
            if (this.f38356ju == -1) {
                C11112ab.m54270vf((View) this.f38362y, 0);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m40131i(int i) {
        C11112ab.m54270vf((View) this.f38353fo, i);
    }

    /* JADX INFO: renamed from: w */
    public void m40142w(int i) {
        C11112ab.m54270vf((View) this.f38362y, i);
    }

    /* JADX INFO: renamed from: l */
    public FrameLayout m40133l() {
        return this.f38354g;
    }

    /* JADX INFO: renamed from: ju */
    public RelativeLayout m40132ju() {
        return this.f38362y;
    }

    /* JADX INFO: renamed from: h */
    public String m40130h() {
        return C11136po.m54480c(this.f38359t);
    }

    /* JADX INFO: renamed from: lg */
    public String m40134lg() {
        return C11136po.m54526ot(this.f38359t);
    }

    /* JADX INFO: renamed from: vf */
    public void m40140vf(ImageView imageView, UpieImageView upieImageView) {
        List<C7109r> listM28346pv = this.f38359t.m28346pv();
        if (listM28346pv == null || listM28346pv.size() <= 0) {
            return;
        }
        C8661a.m40082vf(listM28346pv.get(0)).mo35633to(imageView);
        if (C10582vf.m51630dt(this.f38359t)) {
            C10582vf.m51639vf(imageView, upieImageView);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m40137t(boolean z) {
        this.f38351a.m35922s().getWidgetFrameContainer().setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: renamed from: qa */
    public void m40135qa() {
        C7088k c7088k = this.f38359t;
        String strM28404te = c7088k != null ? c7088k.m28404te() : null;
        if (this.f38353fo == null || !TextUtils.isEmpty(strM28404te)) {
            return;
        }
        C8819lg.m41041vf(this.f38351a, "tt_ad_logo_backup", this.f38353fo, 320);
    }

    /* JADX INFO: renamed from: vf */
    private EmptyView m40126vf(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }
}
