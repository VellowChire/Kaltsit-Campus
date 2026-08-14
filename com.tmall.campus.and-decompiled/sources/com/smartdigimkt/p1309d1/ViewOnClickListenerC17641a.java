package com.smartdigimkt.p1309d1;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.d1.a */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17641a implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC17649i f65440a;

    public ViewOnClickListenerC17641a(DialogC17649i dialogC17649i) {
        this.f65440a = dialogC17649i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            String string = textView.getTag().toString();
            DialogC17649i dialogC17649i = this.f65440a;
            if (TextUtils.isEmpty(dialogC17649i.f65465r)) {
                dialogC17649i.f65465r = string;
                dialogC17649i.f65466s = textView;
                textView.setTextColor(Color.parseColor("#2265FF"));
                dialogC17649i.f65466s.setBackgroundResource(AbstractC19247k.m78322a(textView.getContext(), "myoffer_bg_feedback_textview_pressed", "drawable"));
            } else if (TextUtils.equals(dialogC17649i.f65465r, string)) {
                TextView textView2 = dialogC17649i.f65466s;
                if (textView2 != null) {
                    textView2.setTextColor(Color.parseColor("#84879D"));
                    dialogC17649i.f65466s.setBackgroundResource(AbstractC19247k.m78322a(textView.getContext(), "myoffer_bg_feedback_textview", "drawable"));
                }
                dialogC17649i.f65465r = "";
                dialogC17649i.f65466s = null;
            } else {
                TextView textView3 = dialogC17649i.f65466s;
                if (textView3 != null) {
                    textView3.setTextColor(Color.parseColor("#84879D"));
                    dialogC17649i.f65466s.setBackgroundResource(AbstractC19247k.m78322a(textView.getContext(), "myoffer_bg_feedback_textview", "drawable"));
                }
                dialogC17649i.f65465r = string;
                dialogC17649i.f65466s = textView;
                textView.setTextColor(Color.parseColor("#2265FF"));
                dialogC17649i.f65466s.setBackgroundResource(AbstractC19247k.m78322a(textView.getContext(), "myoffer_bg_feedback_textview_pressed", "drawable"));
            }
            if (TextUtils.isEmpty(dialogC17649i.f65465r) && TextUtils.isEmpty(dialogC17649i.f65453f.getText().toString())) {
                dialogC17649i.f65455h.setEnabled(false);
            } else {
                dialogC17649i.f65455h.setEnabled(true);
            }
        }
    }
}
