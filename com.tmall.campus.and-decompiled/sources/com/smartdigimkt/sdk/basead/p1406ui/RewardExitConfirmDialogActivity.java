package com.smartdigimkt.sdk.basead.p1406ui;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18718s4;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18725t4;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class RewardExitConfirmDialogActivity extends Activity {

    /* JADX INFO: renamed from: b */
    public static Runnable f69380b = null;

    /* JADX INFO: renamed from: c */
    public static String f69381c = null;

    /* JADX INFO: renamed from: d */
    public static int f69382d = 1;

    /* JADX INFO: renamed from: a */
    public Dialog f69383a;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            View viewInflate = LayoutInflater.from(this).inflate(AbstractC19247k.m78322a(this, "myoffer_confirm_dialog", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null, false);
            TextView textView = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(this, "myoffer_confirm_msg", "id"));
            TextView textView2 = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(this, "myoffer_confirm_give_up", "id"));
            TextView textView3 = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(this, "myoffer_confirm_continue", "id"));
            textView2.setText(getResources().getString(AbstractC19247k.m78322a(this, "myoffer_reward_exit_confirm_give_up", "string")));
            if (f69382d != 2) {
                textView.setText(getResources().getString(AbstractC19247k.m78322a(this, "myoffer_reward_exit_confirm_msg", "string"), f69381c));
                textView3.setText(getResources().getString(AbstractC19247k.m78322a(this, "myoffer_reward_exit_confirm_continue", "string")));
            } else {
                textView.setText(getResources().getString(AbstractC19247k.m78322a(this, "myoffer_anim_reward_exit_confirm_msg", "string"), f69381c));
                textView3.setText(getResources().getString(AbstractC19247k.m78322a(this, "myoffer_anim_reward_exit_confirm_continue", "string")));
            }
            textView2.setOnClickListener(new ViewOnClickListenerC18718s4(this));
            textView3.setOnClickListener(new ViewOnClickListenerC18725t4(this));
            Dialog dialog = new Dialog(this, AbstractC19247k.m78322a(this, "style_full_screen_translucent_dialog", "style"));
            this.f69383a = dialog;
            dialog.setContentView(viewInflate);
            this.f69383a.setCancelable(false);
            this.f69383a.show();
        } catch (Throwable unused) {
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Dialog dialog = this.f69383a;
        if (dialog != null) {
            dialog.dismiss();
            this.f69383a = null;
        }
        f69380b = null;
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (4 == i) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
