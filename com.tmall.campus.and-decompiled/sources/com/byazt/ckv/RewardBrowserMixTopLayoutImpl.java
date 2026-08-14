package com.byazt.ckv;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.ivl.C8460w;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 690, 1357})
public class RewardBrowserMixTopLayoutImpl extends FrameLayout implements InterfaceC7404vf<RewardBrowserMixTopLayoutImpl> {

    /* JADX INFO: renamed from: a */
    public View f31120a;

    /* JADX INFO: renamed from: dt */
    public C7088k f31121dt;

    /* JADX INFO: renamed from: i */
    public Context f31122i;

    /* JADX INFO: renamed from: t */
    public InterfaceC7400a f31123t;

    /* JADX INFO: renamed from: vf */
    public View f31124vf;

    @Override // com.byazt.ckv.InterfaceC7404vf
    /* JADX INFO: renamed from: a */
    public void mo31160a() {
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setDislikeLeft(boolean z) {
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setPlayAgainEntranceText(String str) {
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setShowAgain(boolean z) {
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setShowBack(boolean z) {
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setShowDislike(boolean z) {
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setShowSound(boolean z) {
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setSoundMute(boolean z) {
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    /* JADX INFO: renamed from: vf */
    public void mo31164vf(String str, String str2, boolean z) {
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    /* JADX INFO: renamed from: vf */
    public void mo31165vf(boolean z, String str, String str2, boolean z2, boolean z3) {
    }

    public RewardBrowserMixTopLayoutImpl(Context context) {
        this(context, null);
    }

    public RewardBrowserMixTopLayoutImpl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RewardBrowserMixTopLayoutImpl(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31122i = context;
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setVisible(boolean z) {
        setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: renamed from: vf */
    public RewardBrowserMixTopLayoutImpl m31162vf(C7088k c7088k) {
        this.f31121dt = c7088k;
        addView(C8460w.m38738y(getContext()));
        this.f31124vf = findViewById(2114387869);
        View viewFindViewById = findViewById(2114387453);
        this.f31120a = findViewById(2114387454);
        if (C7115tn.m28857lg(c7088k)) {
            this.f31124vf = findViewById(2114387869);
            this.f31120a.setVisibility(8);
            viewFindViewById.setVisibility(8);
            this.f31124vf.setBackground(C8460w.m38737xp(this.f31122i));
        } else if (C7115tn.m28859qa(c7088k)) {
            findViewById(2114387738).setVisibility(8);
            this.f31124vf = findViewById(2114387869);
        } else {
            this.f31124vf = findViewById(2114387713);
            this.f31120a.setVisibility(8);
            viewFindViewById.setVisibility(8);
        }
        if (this.f31124vf != null) {
            if (c7088k.m28191f()) {
                this.f31124vf.setVisibility(8);
            } else {
                this.f31124vf.setVisibility(0);
                this.f31124vf.setEnabled(true);
                this.f31124vf.setClickable(true);
            }
        }
        m31158dt();
        return this;
    }

    /* JADX INFO: renamed from: dt */
    private void m31158dt() {
        C11112ab.m54272vf(this.f31124vf, new View.OnClickListener() { // from class: com.byazt.ckv.RewardBrowserMixTopLayoutImpl.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("topListener", RewardBrowserMixTopLayoutImpl.this.f31123t);
                    jSONObject.put("topImpl", 2);
                } catch (Throwable unused) {
                }
                C10944h.m53426vf().m53475vf(RewardBrowserMixTopLayoutImpl.this.f31121dt, "stats_reward_full_click_native_close", jSONObject);
                if (RewardBrowserMixTopLayoutImpl.this.f31123t != null) {
                    RewardBrowserMixTopLayoutImpl.this.f31123t.mo31178vf(view);
                }
            }
        }, "top_skip_border");
        C11112ab.m54272vf(this.f31120a, new View.OnClickListener() { // from class: com.byazt.ckv.RewardBrowserMixTopLayoutImpl.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RewardBrowserMixTopLayoutImpl.this.f31123t != null) {
                    RewardBrowserMixTopLayoutImpl.this.f31123t.mo31177t(view);
                }
            }
        }, "top_dislike_button");
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setListener(InterfaceC7400a interfaceC7400a) {
        this.f31123t = interfaceC7400a;
    }

    public InterfaceC7400a getTopListener() {
        return this.f31123t;
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    /* JADX INFO: renamed from: vf */
    public void mo31163vf() {
        View view = this.f31124vf;
        if (view != null) {
            view.performClick();
        }
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    /* JADX INFO: renamed from: t */
    public void mo31161t() {
        View view = this.f31120a;
        if (view != null) {
            view.performClick();
        }
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public View getCloseButton() {
        return this.f31124vf;
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public boolean getSkipOrCloseVisible() {
        return C11112ab.m54238dt(this.f31124vf);
    }
}
