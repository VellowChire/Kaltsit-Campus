package com.smartdigimkt.p1308d0;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.smartdigimkt.p1321f.C17825g;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: renamed from: com.smartdigimkt.d0.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C17636i {

    /* JADX INFO: renamed from: a */
    public final AbstractC18074c f65405a;

    /* JADX INFO: renamed from: b */
    public final String f65406b;

    /* JADX INFO: renamed from: c */
    public final String f65407c;

    /* JADX INFO: renamed from: d */
    public final C17825g f65408d;

    /* JADX INFO: renamed from: e */
    public final long f65409e;

    public C17636i(AbstractC18074c abstractC18074c, String str, String str2, C17825g c17825g, long j) {
        this.f65406b = str;
        this.f65407c = str2;
        this.f65405a = abstractC18074c;
        this.f65408d = c17825g;
        this.f65409e = j;
    }

    /* JADX INFO: renamed from: a */
    public final void m76609a(Activity activity) {
        try {
            AbstractC18074c abstractC18074c = this.f65405a;
            String str = abstractC18074c instanceof AbstractC18079h ? ((AbstractC18079h) abstractC18074c).f67005j0 : "";
            if (TextUtils.isEmpty(str)) {
                str = this.f65405a.f66769c;
            }
            Context contextM78225d = C19229g.m78213f().m78225d();
            View viewInflate = LayoutInflater.from(activity).inflate(AbstractC19247k.m78322a(contextM78225d, "myoffer_confirm_dialog", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null, false);
            TextView textView = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(contextM78225d, "myoffer_confirm_msg", "id"));
            TextView textView2 = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(contextM78225d, "myoffer_confirm_give_up", "id"));
            TextView textView3 = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(contextM78225d, "myoffer_confirm_continue", "id"));
            String string = contextM78225d.getString(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_confirm_msg", "string"));
            String string2 = contextM78225d.getString(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_give_up", "string"));
            String string3 = contextM78225d.getString(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_continue", "string"));
            textView.setText(string + "\"" + str + "\"?");
            textView2.setText(string2);
            textView3.setText(string3);
            Dialog dialog = new Dialog(activity, AbstractC19247k.m78322a(contextM78225d, "style_full_screen_translucent_dialog", "style"));
            dialog.setContentView(viewInflate);
            dialog.setCancelable(false);
            textView2.setOnClickListener(new ViewOnClickListenerC17634g(this, dialog));
            textView3.setOnClickListener(new ViewOnClickListenerC17635h(this, contextM78225d, dialog));
            dialog.show();
        } catch (Throwable unused) {
        }
    }
}
