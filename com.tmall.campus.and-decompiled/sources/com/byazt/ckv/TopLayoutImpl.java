package com.byazt.ckv;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.byazt.ivl.C8460w;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7094mg;
import com.byazt.p271az.C7115tn;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.pny.C9503dt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 690, 1083})
public class TopLayoutImpl extends FrameLayout implements InterfaceC7404vf<TopLayoutImpl> {

    /* JADX INFO: renamed from: a */
    public ImageView f31127a;

    /* JADX INFO: renamed from: c */
    public boolean f31128c;

    /* JADX INFO: renamed from: cp */
    public C7088k f31129cp;

    /* JADX INFO: renamed from: cz */
    public View f31130cz;

    /* JADX INFO: renamed from: dt */
    public View f31131dt;

    /* JADX INFO: renamed from: fo */
    public View f31132fo;

    /* JADX INFO: renamed from: g */
    public TextView f31133g;

    /* JADX INFO: renamed from: h */
    public View f31134h;

    /* JADX INFO: renamed from: i */
    public TextView f31135i;

    /* JADX INFO: renamed from: jq */
    public View f31136jq;

    /* JADX INFO: renamed from: ju */
    public View f31137ju;

    /* JADX INFO: renamed from: l */
    public View f31138l;

    /* JADX INFO: renamed from: lg */
    public View f31139lg;

    /* JADX INFO: renamed from: mj */
    public View f31140mj;

    /* JADX INFO: renamed from: ot */
    public InterfaceC7400a f31141ot;

    /* JADX INFO: renamed from: qa */
    public TextView f31142qa;

    /* JADX INFO: renamed from: t */
    public View f31143t;

    /* JADX INFO: renamed from: tn */
    public TextView f31144tn;

    /* JADX INFO: renamed from: vf */
    public View f31145vf;

    /* JADX INFO: renamed from: w */
    public View f31146w;

    /* JADX INFO: renamed from: y */
    public View f31147y;

    /* JADX INFO: renamed from: z */
    public TextView f31148z;

    public TopLayoutImpl(Context context) {
        this(context, null);
    }

    public TopLayoutImpl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopLayoutImpl(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setVisible(boolean z) {
        setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: renamed from: vf */
    public TopLayoutImpl m31172vf(C7088k c7088k) {
        this.f31129cp = c7088k;
        if (C7115tn.m28855ju(c7088k)) {
            addView(C8460w.m38738y(getContext()));
        } else if (C7086jr.m28093y(this.f31129cp)) {
            addView(C8460w.m38713mj(getContext()));
        } else {
            addView(C8460w.m38734w(getContext()));
        }
        this.f31145vf = findViewById(2114387845);
        this.f31127a = (ImageView) findViewById(2114387758);
        this.f31143t = findViewById(2114387819);
        this.f31131dt = findViewById(2114387673);
        this.f31135i = (TextView) findViewById(2114387632);
        this.f31146w = findViewById(2114387713);
        this.f31140mj = findViewById(2114387951);
        this.f31147y = findViewById(2114387725);
        this.f31133g = (TextView) findViewById(2114387606);
        this.f31132fo = findViewById(2114387635);
        this.f31148z = (TextView) findViewById(2114387785);
        this.f31138l = findViewById(2114387738);
        this.f31137ju = findViewById(2114387924);
        this.f31134h = findViewById(2114387950);
        this.f31139lg = findViewById(2114387949);
        this.f31142qa = (TextView) findViewById(2114387948);
        this.f31130cz = findViewById(2114387947);
        this.f31136jq = findViewById(2114387946);
        this.f31144tn = (TextView) findViewById(2114387945);
        View view = this.f31132fo;
        if (view != null) {
            view.setEnabled(false);
            this.f31132fo.setClickable(false);
        }
        m31168dt();
        return this;
    }

    /* JADX INFO: renamed from: dt */
    private void m31168dt() {
        C11112ab.m54272vf(this.f31145vf, new View.OnClickListener() { // from class: com.byazt.ckv.TopLayoutImpl.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TopLayoutImpl.this.f31141ot != null) {
                    TopLayoutImpl.this.f31141ot.mo31177t(view);
                }
            }
        }, "top_dislike_button");
        C11112ab.m54272vf(this.f31127a, new View.OnClickListener() { // from class: com.byazt.ckv.TopLayoutImpl.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TopLayoutImpl.this.f31128c = !r0.f31128c;
                C8819lg.m41042vf(TopLayoutImpl.this.getContext(), TopLayoutImpl.this.f31128c ? "tt_mute" : "tt_unmute", TopLayoutImpl.this.f31127a, 320);
                if (TopLayoutImpl.this.f31141ot != null) {
                    TopLayoutImpl.this.f31141ot.mo31173a(view);
                }
            }
        }, "top_mute_button");
        C11112ab.m54272vf(this.f31140mj, new View.OnClickListener() { // from class: com.byazt.ckv.TopLayoutImpl.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "top_before_button");
        C11112ab.m54272vf(this.f31132fo, new View.OnClickListener() { // from class: com.byazt.ckv.TopLayoutImpl.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("topListener", TopLayoutImpl.this.f31141ot);
                    jSONObject.put("topImpl", 1);
                } catch (Throwable unused) {
                }
                if (!C7094mg.m28579vf(TopLayoutImpl.this.f31129cp) || C9503dt.m45455vf(String.valueOf(C11136po.m54514l(TopLayoutImpl.this.f31129cp)))) {
                    C10944h.m53426vf().m53475vf(TopLayoutImpl.this.f31129cp, "stats_reward_full_click_native_close", jSONObject);
                }
                if (TopLayoutImpl.this.f31141ot != null) {
                    TopLayoutImpl.this.f31141ot.mo31178vf(view);
                }
            }
        }, "top_skip_button");
        C11112ab.m54272vf(this.f31143t, new View.OnClickListener() { // from class: com.byazt.ckv.TopLayoutImpl.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TopLayoutImpl.this.f31141ot != null) {
                    TopLayoutImpl.this.f31141ot.mo31174dt(view);
                }
            }
        }, "top_back_button");
        C11112ab.m54272vf(this.f31131dt, new View.OnClickListener() { // from class: com.byazt.ckv.TopLayoutImpl.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TopLayoutImpl.this.f31141ot != null) {
                    TopLayoutImpl.this.f31141ot.mo31175i(view);
                }
            }
        }, "top_again_button");
        C11112ab.m54272vf(this.f31146w, new View.OnClickListener() { // from class: com.byazt.ckv.TopLayoutImpl.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TopLayoutImpl.this.f31141ot != null) {
                    TopLayoutImpl.this.f31141ot.mo31179w(view);
                }
            }
        }, "top_skip_border");
        C11112ab.m54272vf(this.f31136jq, new View.OnClickListener() { // from class: com.byazt.ckv.TopLayoutImpl.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TopLayoutImpl.this.f31141ot != null) {
                    TopLayoutImpl.this.f31141ot.mo31176mj(view);
                }
            }
        }, "top_next_video_cancel");
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setShowSound(boolean z) {
        ImageView imageView = this.f31127a;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setSoundMute(boolean z) {
        this.f31128c = z;
        C8819lg.m41042vf(getContext(), this.f31128c ? "tt_mute" : "tt_unmute", this.f31127a, 320);
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setShowBack(boolean z) {
        View view = this.f31143t;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    /* JADX INFO: renamed from: vf */
    public void mo31165vf(boolean z, String str, String str2, boolean z2, boolean z3) {
        C11112ab.m54270vf(this.f31146w, 0);
        boolean z4 = z || !TextUtils.isEmpty(str);
        boolean z5 = z2 || !TextUtils.isEmpty(str2);
        boolean z6 = z4 && z5;
        C11112ab.m54270vf(this.f31146w, (z4 || z5) ? 0 : 4);
        C11112ab.m54270vf(this.f31140mj, z4 ? 0 : 8);
        C11112ab.m54270vf(this.f31132fo, z5 ? 0 : 8);
        C11112ab.m54270vf(this.f31137ju, z6 ? 0 : 8);
        C11112ab.m54270vf(this.f31147y, z ? 0 : 8);
        C11112ab.m54270vf((View) this.f31133g, !TextUtils.isEmpty(str) ? 0 : 8);
        C11112ab.m54270vf(this.f31138l, z2 ? 0 : 8);
        C11112ab.m54270vf((View) this.f31148z, TextUtils.isEmpty(str2) ? 8 : 0);
        if (!TextUtils.isEmpty(str)) {
            C11112ab.m54282vf(this.f31133g, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            C11112ab.m54282vf(this.f31148z, str2);
        }
        View view = this.f31132fo;
        if (view != null) {
            view.setEnabled(z3);
            this.f31132fo.setClickable(z3);
        }
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    /* JADX INFO: renamed from: vf */
    public void mo31164vf(String str, String str2, boolean z) {
        boolean z2 = !TextUtils.isEmpty(str);
        boolean z3 = !TextUtils.isEmpty(str2);
        boolean z4 = z2 && z3;
        C11112ab.m54270vf(this.f31134h, (z2 || z3) ? 0 : 4);
        C11112ab.m54270vf(this.f31139lg, z2 ? 0 : 8);
        C11112ab.m54270vf(this.f31136jq, z3 ? 0 : 8);
        C11112ab.m54270vf(this.f31130cz, z4 ? 0 : 8);
        C11112ab.m54270vf((View) this.f31142qa, !TextUtils.isEmpty(str) ? 0 : 8);
        C11112ab.m54270vf((View) this.f31144tn, TextUtils.isEmpty(str2) ? 8 : 0);
        if (!TextUtils.isEmpty(str)) {
            C11112ab.m54282vf(this.f31142qa, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            C11112ab.m54282vf(this.f31144tn, str2);
        }
        View view = this.f31132fo;
        if (view != null) {
            view.setEnabled(z);
            this.f31132fo.setClickable(z);
        }
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setShowDislike(boolean z) {
        View view = this.f31145vf;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setListener(InterfaceC7400a interfaceC7400a) {
        this.f31141ot = interfaceC7400a;
    }

    public InterfaceC7400a getTopListener() {
        return this.f31141ot;
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    /* JADX INFO: renamed from: vf */
    public void mo31163vf() {
        View view = this.f31132fo;
        if (view != null) {
            view.performClick();
        }
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    /* JADX INFO: renamed from: a */
    public void mo31160a() {
        ImageView imageView = this.f31127a;
        if (imageView != null) {
            imageView.performClick();
        }
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    /* JADX INFO: renamed from: t */
    public void mo31161t() {
        View view = this.f31145vf;
        if (view != null) {
            view.performClick();
        }
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public View getCloseButton() {
        return this.f31132fo;
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public boolean getSkipOrCloseVisible() {
        return C11112ab.m54238dt(this.f31132fo) || (this.f31146w != null && C11112ab.m54238dt(this.f31148z) && !TextUtils.isEmpty(this.f31148z.getText()));
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setShowAgain(boolean z) {
        C11112ab.m54270vf(this.f31131dt, z ? 0 : 8);
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setPlayAgainEntranceText(String str) {
        C11112ab.m54282vf(this.f31135i, str);
    }

    @Override // com.byazt.ckv.InterfaceC7404vf
    public void setDislikeLeft(boolean z) {
        if (this.f31145vf.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f31145vf.getLayoutParams();
            layoutParams.gravity = z ? GravityCompat.START : GravityCompat.END;
            this.f31145vf.setLayoutParams(layoutParams);
        }
    }
}
