package com.smartdigimkt.p1341i1;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.smartdigimkt.p1292a5.C17511u;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.OwnNativeATView;
import com.smartdigimkt.sdk.basead.p1406ui.SimpleMediaATView;
import com.smartdigimkt.sdk.basead.p1406ui.SimplePlayerMediaView;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.i1.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C18050o extends AbstractC18047l {

    /* JADX INFO: renamed from: F */
    public FrameLayout f66695F;

    public C18050o(Context context, AbstractC18079h abstractC18079h, C18016a c18016a, boolean z) {
        super(context, abstractC18079h, c18016a, z);
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: a */
    public final View mo77060a(Context context, C17511u c17511u) {
        AbstractC18075d abstractC18075d;
        if (this.f66708h == 1 && !TextUtils.isEmpty(this.f66702b.f66777i)) {
            SimplePlayerMediaView simplePlayerMediaView = new SimplePlayerMediaView(context);
            this.f66685s = simplePlayerMediaView;
            simplePlayerMediaView.initPlayerView(this.f66702b, this.f66703c, this.f66686t, this.f66678C);
            this.f66685s.setIsMuted(this.f66706f);
            this.f66685s.setAutoPlay(this.f66707g);
            this.f66685s.setVideoListener(c17511u);
            this.f66685s.setPlayerOnClickListener(new ViewOnClickListenerC18037b(this));
            return simplePlayerMediaView;
        }
        if (TextUtils.isEmpty(this.f66702b.f66774f)) {
            return null;
        }
        SimpleMediaATView simpleMediaATView = new SimpleMediaATView(context);
        simpleMediaATView.initView(this.f66702b);
        C18016a c18016a = this.f66703c;
        if (c18016a != null && (abstractC18075d = c18016a.f66605r) != null && abstractC18075d.f66883e != 1) {
            simpleMediaATView.setOnClickListener(this.f66679D);
        }
        return simpleMediaATView;
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: c */
    public final View mo77062c() {
        if (!AbstractC19080z.m77987a(this.f66703c)) {
            return null;
        }
        if (this.f66695F == null) {
            FrameLayout frameLayout = new FrameLayout(this.f66701a.getApplicationContext());
            this.f66695F = frameLayout;
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            this.f66692z.put("shake_view_extra_container", this.f66695F);
        }
        return this.f66695F;
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: d */
    public final ViewGroup mo77063d() {
        OwnNativeATView ownNativeATView = this.f66683q;
        if (ownNativeATView != null) {
            ownNativeATView.releaseAllCallback();
            C18491c c18491c = this.f66678C;
            if (c18491c != null) {
                c18491c.f68333d = true;
                this.f66678C = null;
            }
        }
        OwnNativeATView ownNativeATView2 = new OwnNativeATView(this.f66701a);
        ownNativeATView2.setClickRecordHelper(this.f66689w);
        this.f66677B = false;
        this.f66683q = ownNativeATView2;
        return ownNativeATView2;
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18047l
    /* JADX INFO: renamed from: n */
    public final View mo77056n() {
        View[] viewArr = new View[1];
        m77061a(this.f66683q, viewArr);
        if (viewArr[0] == null) {
            return this.f66683q;
        }
        this.f66684r = new WeakReference(viewArr[0]);
        return viewArr[0];
    }

    @Override // com.smartdigimkt.p1341i1.AbstractC18047l, com.smartdigimkt.p1341i1.AbstractC18055t
    /* JADX INFO: renamed from: a */
    public final void mo77046a(View view, List list, List list2, FrameLayout.LayoutParams layoutParams, View view2) {
        AbstractC18079h abstractC18079h;
        Context context;
        super.mo77046a(view, list, list2, layoutParams, view2);
        if (this.f66683q == null || (abstractC18079h = this.f66702b) == null || this.f66703c == null || TextUtils.isEmpty(abstractC18079h.f66758T) || (context = this.f66683q.getContext()) == null) {
            return;
        }
        ImageView imageView = new ImageView(context);
        char[] cArr = AbstractC19247k.f70998a;
        int i = (int) ((context.getResources().getDisplayMetrics().density * 5.0f) + 0.5f);
        int i2 = (int) ((context.getResources().getDisplayMetrics().density * 24.0f) + 0.5f);
        int i3 = (int) ((context.getResources().getDisplayMetrics().density * 4.0f) + 0.5f);
        imageView.setPadding(i, i, i, i);
        imageView.setBackgroundResource(AbstractC19247k.m78322a(context, "myoffer_bg_feedback_button", "drawable"));
        imageView.setImageResource(AbstractC19247k.m78322a(context, "myoffer_feedback_icon", "drawable"));
        if (layoutParams != null) {
            layoutParams.width = i2;
            layoutParams.height = i2;
        } else {
            layoutParams = new FrameLayout.LayoutParams(i2, i2);
            layoutParams.gravity = 83;
            layoutParams.bottomMargin = i3;
            layoutParams.leftMargin = i3;
        }
        imageView.setOnClickListener(new ViewOnClickListenerC18049n(this, context));
        this.f66683q.addView(imageView, layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public final void m77061a(View view, View[] viewArr) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m77061a(viewGroup.getChildAt(i), viewArr);
            }
            return;
        }
        if ((view instanceof TextView) && TextUtils.equals(((TextView) view).getText().toString(), this.f66702b.f66776h)) {
            viewArr[0] = view;
        }
    }
}
