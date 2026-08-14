package com.smartdigimkt.p1371n1;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.smartdigimkt.p1308d0.C17630c;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1377o1.C18395d;
import com.smartdigimkt.p1377o1.RunnableC18394c;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1419v.C19078x;
import com.smartdigimkt.p1425w.C19131e;
import com.smartdigimkt.p1429w3.C19175c;
import com.smartdigimkt.p1435x3.C19202e;
import java.util.Date;

/* JADX INFO: renamed from: com.smartdigimkt.n1.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18314m extends AbstractC18305d {

    /* JADX INFO: renamed from: g */
    public InterfaceC18164a f67902g;

    /* JADX INFO: renamed from: h */
    public C19175c f67903h;

    /* JADX INFO: renamed from: i */
    public C19078x f67904i;

    /* JADX INFO: renamed from: j */
    public View f67905j;

    /* JADX INFO: renamed from: k */
    public volatile boolean f67906k;

    /* JADX INFO: renamed from: l */
    public View f67907l;

    /* JADX INFO: renamed from: m */
    public final ViewOnClickListenerC18308g f67908m;

    /* JADX INFO: renamed from: n */
    public final ViewOnClickListenerC18309h f67909n;

    /* JADX INFO: renamed from: o */
    public C18313l f67910o;

    public C18314m(Context context, C18016a c18016a, String str, boolean z) {
        super(context, c18016a, str, z);
        this.f67908m = new ViewOnClickListenerC18308g(this);
        this.f67909n = new ViewOnClickListenerC18309h(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m77341a(View view, View[] viewArr) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m77341a(viewGroup.getChildAt(i), viewArr);
            }
            return;
        }
        if ((view instanceof Button) || (view instanceof TextView)) {
            String string = ((TextView) view).getText().toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            C18190a c18190a = this.f67888e;
            if (TextUtils.equals(string, c18190a != null ? c18190a.f66776h : "")) {
                viewArr[0] = view;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77339a(View view, ViewOnClickListenerC18308g viewOnClickListenerC18308g) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m77339a(viewGroup.getChildAt(i), viewOnClickListenerC18308g);
            }
            return;
        }
        view.setOnClickListener(viewOnClickListenerC18308g);
    }

    /* JADX INFO: renamed from: a */
    public final void m77340a(int i, int i2, boolean z) {
        if (!this.f67906k) {
            C18313l c18313l = this.f67910o;
            if (c18313l != null) {
                c18313l.m76931a(114);
            }
            this.f67906k = true;
            C18395d c18395dM77391a = C18395d.m77391a(this.f67884a);
            C18190a c18190a = this.f67888e;
            c18395dM77391a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = c18395dM77391a.f68087b.format(new Date(jCurrentTimeMillis));
            C17630c c17630cM77392a = c18395dM77391a.m77392a(c18190a);
            if (c17630cM77392a.f65388f.equals(str)) {
                c17630cM77392a.f65386d++;
            } else {
                c17630cM77392a.f65386d = 1;
                c17630cM77392a.f65388f = str;
            }
            c17630cM77392a.f65387e = jCurrentTimeMillis;
            C19202e.m78157a().m78165c(new RunnableC18394c(c18395dM77391a, c17630cM77392a));
            AbstractC19070p.m77974a(8, this.f67888e, new C17639l(this.f67885b, ""));
            InterfaceC18164a interfaceC18164a = this.f67902g;
            if (interfaceC18164a != null) {
                interfaceC18164a.onAdShow(new C18183t());
            }
        }
        if (this.f67904i == null) {
            this.f67904i = new C19078x(this.f67884a, this.f67885b, this.f67888e, this.f67905j);
        }
        C19131e c19131e = this.f67904i.f70315f;
        if (c19131e == null || !c19131e.f70467e.get()) {
            C19078x c19078x = this.f67904i;
            C18310i c18310i = new C18310i(this, i, i2);
            C19131e c19131e2 = c19078x.f70315f;
            if (c19131e2 != null) {
                c19131e2.f70463a = c18310i;
            }
            C17639l c17639l = new C17639l(this.f67885b, "");
            if (z) {
                c17639l.f65422k = true;
            }
            c19078x.m77981a(c17639l);
            C18313l c18313l2 = this.f67910o;
            if (c18313l2 != null) {
                c18313l2.m76931a(113);
            }
        }
    }
}
