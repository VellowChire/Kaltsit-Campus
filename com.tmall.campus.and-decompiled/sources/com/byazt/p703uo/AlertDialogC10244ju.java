package com.byazt.p703uo;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p575oy.C9390c;
import com.byazt.p587pl.C9488fo;
import com.byazt.p587pl.C9495y;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p662ss.InterfaceC10003mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.AlertDialogC10249t;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.uo.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 3})
public class AlertDialogC10244ju extends AlertDialogC10249t {

    /* JADX INFO: renamed from: dt */
    public InterfaceC10003mj f46343dt;

    /* JADX INFO: renamed from: i */
    public JSONObject f46344i;

    /* JADX INFO: renamed from: mj */
    public volatile boolean f46345mj;

    /* JADX INFO: renamed from: t */
    public Window f46346t;

    /* JADX INFO: renamed from: w */
    public C9495y f46347w;

    /* JADX INFO: renamed from: y */
    public boolean f46348y;

    @Override // com.byazt.p703uo.AlertDialogC10249t
    /* JADX INFO: renamed from: a */
    public void mo50029a() {
    }

    public AlertDialogC10244ju(Activity activity, JSONObject jSONObject, InterfaceC10003mj interfaceC10003mj) {
        super(activity);
        this.f46346t = activity == null ? null : activity.getWindow();
        this.f46344i = jSONObject;
        this.f46343dt = interfaceC10003mj;
        this.f46347w = new C9495y(activity);
    }

    @Override // com.byazt.p703uo.AlertDialogC10249t, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.byazt.p703uo.AlertDialogC10249t
    /* JADX INFO: renamed from: vf */
    public void mo50032vf() {
        if (this.f46417vf == null) {
            this.f46417vf = C9390c.getContext();
        }
        if (this.f46417vf.getResources().getConfiguration().orientation != 1) {
            this.f46348y = true;
            super.mo50032vf();
            super.mo50029a();
            m50025mj();
            return;
        }
        m50024i();
        m50028w();
    }

    /* JADX INFO: renamed from: i */
    private void m50024i() {
        if (this.f46346t != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            this.f46346t.setBackgroundDrawable(gradientDrawable);
            WindowManager.LayoutParams attributes = this.f46346t.getAttributes();
            attributes.alpha = 1.0f;
            this.f46346t.setAttributes(attributes);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m50028w() {
        JSONObject jSONObject = this.f46344i;
        if (jSONObject == null || this.f46343dt == null) {
            return;
        }
        JSONObject jSONObjectM45374vf = C9488fo.m45374vf(jSONObject.remove("ugen_url").toString(), this.f46344i.remove("ugen_md5").toString(), (InterfaceC9492t) null);
        if (jSONObjectM45374vf == null) {
            this.f46343dt.mo39931vf(11, "uegnTemplate is empty");
            this.f46345mj = true;
        } else {
            final FrameLayout frameLayout = new FrameLayout(this.f46417vf);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.f46347w.m45408vf(jSONObjectM45374vf, this.f46344i, new InterfaceC10003mj() { // from class: com.byazt.uo.ju.1
                @Override // com.byazt.p662ss.InterfaceC10003mj
                /* JADX INFO: renamed from: vf */
                public void mo39931vf(int i, String str) {
                    AlertDialogC10244ju.this.f46345mj = true;
                    if (AlertDialogC10244ju.this.f46343dt != null) {
                        FrameLayout frameLayout2 = frameLayout;
                        if (frameLayout2 != null) {
                            frameLayout2.removeAllViews();
                        }
                        AlertDialogC10244ju.this.f46343dt.mo39931vf(i, str);
                    }
                }

                @Override // com.byazt.p662ss.InterfaceC10003mj
                /* JADX INFO: renamed from: vf */
                public void mo39932vf(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
                    AlertDialogC10244ju.this.f46345mj = false;
                    if (AlertDialogC10244ju.this.f46343dt != null) {
                        AlertDialogC10244ju.this.f46343dt.mo39932vf(null);
                    }
                    frameLayout.addView(abstractViewOnTouchListenerC8137t.m36677g(), new FrameLayout.LayoutParams(abstractViewOnTouchListenerC8137t.m36702s(), abstractViewOnTouchListenerC8137t.m36734xj()));
                    AlertDialogC10244ju.this.setContentView(frameLayout);
                }
            });
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m50025mj() {
        JSONObject jSONObject = this.f46344i;
        if (jSONObject == null) {
            return;
        }
        m50099vf(jSONObject.optString("app_name"));
        m50094i(this.f46344i.optString("app_version"));
        m50101w(this.f46344i.optString("reg_number"));
        m50095mj(this.f46344i.optString("reg_url"));
        m50090a(this.f46344i.optString(C4582g.a.f12064p));
        m50102y(this.f46344i.optString("developer_name"));
        m50097vf(this.f46344i.optInt("score"));
        m50100vf(this.f46344i.optJSONArray("creative_tags"));
        m50091dt(this.f46344i.optString("description"));
    }

    @Override // com.byazt.p703uo.AlertDialogC10249t
    /* JADX INFO: renamed from: t */
    public void mo50031t() {
        if (this.f46348y) {
            super.mo50031t();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m50030a(AlertDialogC10249t.vf vfVar) {
        super.m50098vf(vfVar);
        C9495y c9495y = this.f46347w;
        if (c9495y != null) {
            c9495y.m45407vf(vfVar);
        }
    }

    @Override // com.byazt.p703uo.AlertDialogC10249t, android.app.Dialog
    public void show() {
        super.show();
        if (this.f46345mj) {
            hide();
            dismiss();
        }
    }
}
