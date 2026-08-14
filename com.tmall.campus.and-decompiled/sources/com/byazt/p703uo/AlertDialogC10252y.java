package com.byazt.p703uo;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.ivl.C8457mj;
import com.byazt.p271az.C7088k;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p587pl.C9493vf;
import com.byazt.p662ss.InterfaceC10003mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.C10247mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.uo.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class AlertDialogC10252y extends AlertDialog {

    /* JADX INFO: renamed from: a */
    public JSONObject f46458a;

    /* JADX INFO: renamed from: dt */
    public C10247mj.vf f46459dt;

    /* JADX INFO: renamed from: i */
    public String f46460i;

    /* JADX INFO: renamed from: mj */
    public InterfaceC10003mj f46461mj;

    /* JADX INFO: renamed from: t */
    public Context f46462t;

    /* JADX INFO: renamed from: vf */
    public JSONObject f46463vf;

    /* JADX INFO: renamed from: w */
    public C9493vf f46464w;

    /* JADX INFO: renamed from: y */
    public boolean f46465y;

    public AlertDialogC10252y(String str, Context context, JSONObject jSONObject, JSONObject jSONObject2, InterfaceC10003mj interfaceC10003mj, C7088k c7088k) {
        super(context);
        this.f46461mj = interfaceC10003mj;
        this.f46462t = context;
        this.f46463vf = jSONObject;
        this.f46460i = str;
        this.f46458a = jSONObject2;
        this.f46464w = new C9493vf(context, c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public String m50128vf() {
        return this.f46460i;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        if (this.f46465y) {
            hide();
            dismiss();
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        C8457mj.m38672a(this);
        m50125a();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        C10247mj.vf vfVar = this.f46459dt;
        if (vfVar != null) {
            vfVar.mo50059t(this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50130vf(C10247mj.vf vfVar) {
        this.f46459dt = vfVar;
        C9493vf c9493vf = this.f46464w;
        if (c9493vf != null) {
            c9493vf.m45402vf(vfVar);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50129vf(InterfaceC10003mj interfaceC10003mj) {
        this.f46461mj = interfaceC10003mj;
    }

    /* JADX INFO: renamed from: a */
    private void m50125a() {
        if (this.f46463vf == null || this.f46458a == null || this.f46464w == null) {
            return;
        }
        this.f46465y = false;
        final FrameLayout frameLayout = new FrameLayout(this.f46462t);
        this.f46464w.m45403vf(this.f46463vf, this.f46458a, new InterfaceC10003mj() { // from class: com.byazt.uo.y.1
            @Override // com.byazt.p662ss.InterfaceC10003mj
            /* JADX INFO: renamed from: vf */
            public void mo39931vf(int i, String str) {
                AlertDialogC10252y.this.f46465y = true;
                if (AlertDialogC10252y.this.f46461mj != null) {
                    FrameLayout frameLayout2 = frameLayout;
                    if (frameLayout2 != null) {
                        frameLayout2.removeAllViews();
                    }
                    AlertDialogC10252y.this.f46461mj.mo39931vf(i, str);
                }
            }

            @Override // com.byazt.p662ss.InterfaceC10003mj
            /* JADX INFO: renamed from: vf */
            public void mo39932vf(AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t) {
                AlertDialogC10252y.this.f46465y = false;
                if (AlertDialogC10252y.this.f46461mj != null) {
                    AlertDialogC10252y.this.f46461mj.mo39932vf(null);
                }
                frameLayout.addView(abstractViewOnTouchListenerC8137t.m36677g(), new FrameLayout.LayoutParams(abstractViewOnTouchListenerC8137t.m36702s(), abstractViewOnTouchListenerC8137t.m36734xj()));
                AlertDialogC10252y.this.setContentView(frameLayout);
            }
        });
    }
}
