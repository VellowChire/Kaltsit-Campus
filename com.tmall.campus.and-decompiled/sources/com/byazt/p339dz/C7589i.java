package com.byazt.p339dz;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.ckv.C7401dt;
import com.byazt.ckv.C7402i;
import com.byazt.ckv.C7405w;
import com.byazt.ckv.InterfaceC7400a;
import com.byazt.ckv.InterfaceC7404vf;
import com.byazt.ckv.RewardBrowserMixTopLayoutImpl;
import com.byazt.ckv.TopLayoutImpl;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p440im.TopProxyLayout;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.sto.C10008a;
import com.byazt.yzq.UgenBanner;

/* JADX INFO: renamed from: com.byazt.dz.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 153, 73})
public class C7589i {

    /* JADX INFO: renamed from: a */
    public C7088k f32275a;

    /* JADX INFO: renamed from: dt */
    public TextView f32276dt;

    /* JADX INFO: renamed from: g */
    public C7402i f32277g;

    /* JADX INFO: renamed from: i */
    public UgenBanner f32278i;

    /* JADX INFO: renamed from: mj */
    public C7405w f32279mj;

    /* JADX INFO: renamed from: t */
    public InterfaceC7404vf f32280t;

    /* JADX INFO: renamed from: vf */
    public final TTBaseVideoActivity f32281vf;

    /* JADX INFO: renamed from: w */
    public C10008a f32282w;

    /* JADX INFO: renamed from: y */
    public C7401dt f32283y;

    public C7589i(TTBaseVideoActivity tTBaseVideoActivity) {
        this.f32281vf = tTBaseVideoActivity;
    }

    /* JADX INFO: renamed from: vf */
    public void m32550vf(C7088k c7088k, C7587a c7587a, boolean z, C10008a c10008a) {
        this.f32275a = c7088k;
        this.f32282w = c10008a;
        m32535y();
        this.f32279mj = new C7405w(this.f32281vf, this.f32275a, c7587a, this, z);
        this.f32277g = new C7402i(this.f32281vf, this.f32275a, c7587a, this, z);
        this.f32283y = new C7401dt(this.f32281vf, this.f32275a, c7587a, this, z);
        m32548vf(1);
    }

    /* JADX INFO: renamed from: y */
    private void m32535y() {
        TopProxyLayout topProxyLayout = (TopProxyLayout) this.f32281vf.findViewById(2114387721);
        if (topProxyLayout != null) {
            m32552vf(topProxyLayout);
        }
        this.f32276dt = (TextView) this.f32281vf.findViewById(2114387801);
        this.f32278i = (UgenBanner) this.f32281vf.findViewById(2114387901);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View, com.byazt.ckv.vf] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.byazt.dz.i] */
    /* JADX INFO: renamed from: vf */
    public void m32552vf(TopProxyLayout topProxyLayout) {
        ?? M31172vf;
        if (C7115tn.m28855ju(this.f32275a)) {
            M31172vf = new RewardBrowserMixTopLayoutImpl(topProxyLayout.getContext()).m31162vf(this.f32275a);
        } else {
            M31172vf = new TopLayoutImpl(topProxyLayout.getContext()).m31172vf(this.f32275a);
        }
        if (M31172vf != 0) {
            this.f32280t = M31172vf;
        } else {
            C8826qa.m41125dt("RewardFullTopProxyManager", "view not implements ITopLayout interface");
        }
        ViewParent parent = topProxyLayout.getParent();
        if (parent instanceof ViewGroup) {
            m32534vf(topProxyLayout, M31172vf, (ViewGroup) parent);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32534vf(TopProxyLayout topProxyLayout, View view, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(topProxyLayout);
        viewGroup.removeViewInLayout(topProxyLayout);
        ViewGroup.LayoutParams layoutParams = topProxyLayout.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32555vf(boolean z) {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.setVisible(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32538a(boolean z) {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.setShowDislike(z);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m32546t(boolean z) {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.setDislikeLeft(z);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m32540dt(boolean z) {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.setSoundMute(z);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m32541i(boolean z) {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.setShowSound(z);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m32558w(boolean z) {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.setShowBack(z);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32556vf(boolean z, String str, String str2, boolean z2, boolean z3) {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.mo31165vf(z, str, str2, z2, z3);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32554vf(String str, String str2, boolean z) {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.mo31164vf(str, str2, z);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32547vf() {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.mo31163vf();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32536a() {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.mo31160a();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m32545t() {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.mo31161t();
        }
    }

    /* JADX INFO: renamed from: dt */
    public View m32539dt() {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            return interfaceC7404vf.getCloseButton();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m32542i() {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            return interfaceC7404vf.getSkipOrCloseVisible();
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public void m32548vf(int i) {
        if (i == 2) {
            m32551vf(this.f32283y);
        } else if (i == 4) {
            m32551vf(this.f32277g);
        } else {
            m32551vf(this.f32279mj);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32551vf(InterfaceC7400a interfaceC7400a) {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.setListener(interfaceC7400a);
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m32544mj(boolean z) {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.setShowAgain(z);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m32553vf(String str) {
        InterfaceC7404vf interfaceC7404vf = this.f32280t;
        if (interfaceC7404vf != null) {
            interfaceC7404vf.setPlayAgainEntranceText(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32537a(String str) {
        TextView textView = this.f32276dt;
        if (textView != null) {
            textView.setText(str);
            this.f32276dt.setVisibility(0);
            this.f32276dt.postDelayed(new Runnable() { // from class: com.byazt.dz.i.1
                @Override // java.lang.Runnable
                public void run() {
                    C7589i.this.f32276dt.setVisibility(8);
                }
            }, C3774b.f5560a);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m32557w() {
        UgenBanner ugenBanner = this.f32278i;
        if (ugenBanner == null) {
            return;
        }
        ugenBanner.m53858vf(this.f32275a, this.f32282w);
    }

    /* JADX INFO: renamed from: mj */
    public void m32543mj() {
        UgenBanner ugenBanner = this.f32278i;
        if (ugenBanner == null) {
            return;
        }
        ugenBanner.m53857vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m32549vf(C7088k c7088k) {
        C7405w c7405w = this.f32279mj;
        if (c7405w != null) {
            c7405w.m31183vf(c7088k);
        }
        C7401dt c7401dt = this.f32283y;
        if (c7401dt != null) {
            c7401dt.m31183vf(c7088k);
        }
        C7402i c7402i = this.f32277g;
        if (c7402i != null) {
            c7402i.m31183vf(c7088k);
        }
    }
}
