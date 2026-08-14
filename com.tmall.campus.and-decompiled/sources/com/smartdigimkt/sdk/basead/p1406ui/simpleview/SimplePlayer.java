package com.smartdigimkt.sdk.basead.p1406ui.simpleview;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1303c2.C17605q;
import com.smartdigimkt.p1303c2.C17610v;
import com.smartdigimkt.p1303c2.ViewOnClickListenerC17604p;
import com.smartdigimkt.p1315e0.C17747c;
import com.smartdigimkt.p1315e0.C17753f;
import com.smartdigimkt.p1315e0.C17762j0;
import com.smartdigimkt.p1346j0.C18092c;
import com.smartdigimkt.p1360l2.C18187d;
import com.smartdigimkt.p1360l2.C18188e;
import com.smartdigimkt.p1360l2.InterfaceC18189f;
import com.smartdigimkt.p1360l2.RunnableC18186c;
import com.smartdigimkt.p1395r0.C18552j;
import com.smartdigimkt.p1408t0.C18941g;
import com.smartdigimkt.p1414u0.C18988n;
import com.smartdigimkt.p1414u0.C18990p;
import com.smartdigimkt.p1419v.C19050b0;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.CountDownView;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class SimplePlayer extends RelativeLayout {
    public static final String TAG = "SimplePlayer";

    /* JADX INFO: renamed from: a */
    public C17762j0 f69828a;

    /* JADX INFO: renamed from: b */
    public C18552j f69829b;

    /* JADX INFO: renamed from: c */
    public final TextureView f69830c;

    /* JADX INFO: renamed from: d */
    public C18187d f69831d;

    /* JADX INFO: renamed from: e */
    public C18188e f69832e;

    /* JADX INFO: renamed from: f */
    public boolean f69833f;

    /* JADX INFO: renamed from: g */
    public String f69834g;

    /* JADX INFO: renamed from: h */
    public String f69835h;

    /* JADX INFO: renamed from: i */
    public boolean f69836i;

    /* JADX INFO: renamed from: j */
    public InterfaceC18189f f69837j;

    public SimplePlayer(Context context) {
        this(context, null);
    }

    private String getValidVideoPath() {
        return new File(this.f69834g).exists() ? this.f69834g : this.f69835h;
    }

    /* JADX INFO: renamed from: a */
    public final void m77844a(String str, boolean z) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (this.f69828a == null) {
                m77843a();
                return;
            }
            this.f69833f = TextUtils.equals(str, this.f69834g);
            Uri uri = Uri.parse(str);
            if (str.toLowerCase().startsWith("http")) {
                this.f69829b = new C18552j(uri, new C18990p(), new C18092c());
            } else {
                this.f69829b = new C18552j(uri, new C18988n(getContext()), new C18092c());
            }
            this.f69828a.m76689a(this.f69830c);
            this.f69828a.m76690a(this.f69829b);
        } catch (Throwable th) {
            th.printStackTrace();
            if (!TextUtils.equals(str, this.f69835h) && !z) {
                m77844a(this.f69835h, true);
            } else {
                th.getMessage();
                m77843a();
            }
        }
    }

    public void autoFitVideoSize(int i, int i2, View view) {
        float fMax = Math.max(i / view.getMeasuredWidth(), i2 / view.getMeasuredHeight());
        int iCeil = (int) Math.ceil(r4 / fMax);
        int iCeil2 = (int) Math.ceil(r5 / fMax);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = iCeil;
        layoutParams.height = iCeil2;
        view.setLayoutParams(layoutParams);
    }

    public void load(String str, boolean z) {
        this.f69835h = str;
        C19050b0.m77962a().getClass();
        this.f69834g = C19050b0.m77963a(3, str);
        this.f69836i = false;
        if (!new File(this.f69834g).exists() && TextUtils.isEmpty(this.f69835h)) {
            m77843a();
            return;
        }
        if (this.f69828a == null) {
            C17762j0 c17762j0 = new C17762j0(new C17753f(getContext()), new C18941g(), new C17747c());
            this.f69828a = c17762j0;
            C18187d c18187d = new C18187d(this);
            this.f69831d = c18187d;
            c17762j0.f65696b.f65714g.add(c18187d);
            C18188e c18188e = new C18188e(this);
            this.f69832e = c18188e;
            this.f69828a.f65699e.add(c18188e);
            this.f69828a.m76687a(1.0f);
            this.f69828a.m76691a(z);
            m77844a(getValidVideoPath(), false);
        }
        postDelayed(new RunnableC18186c(this), 5000L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C17762j0 c17762j0 = this.f69828a;
        if (c17762j0 != null) {
            if (c17762j0.m76693i()) {
                this.f69828a.m76695k();
            }
            C18187d c18187d = this.f69831d;
            if (c18187d != null) {
                this.f69828a.f65696b.f65714g.remove(c18187d);
            }
            C18188e c18188e = this.f69832e;
            if (c18188e != null) {
                this.f69828a.f65699e.remove(c18188e);
            }
            this.f69828a.m76694j();
            this.f69828a = null;
        }
        this.f69837j = null;
    }

    public void setSimplePlayerViewListener(InterfaceC18189f interfaceC18189f) {
        this.f69837j = interfaceC18189f;
    }

    public void stopVideo() {
        C17762j0 c17762j0 = this.f69828a;
        if (c17762j0 == null || !c17762j0.m76693i()) {
            return;
        }
        this.f69828a.m76695k();
    }

    public SimplePlayer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SimplePlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69834g = "";
        this.f69835h = "";
        this.f69833f = false;
        setBackgroundColor(Color.parseColor("#000000"));
        if (this.f69830c == null) {
            TextureView textureView = new TextureView(getContext());
            this.f69830c = textureView;
            textureView.setKeepScreenOn(true);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            removeAllViews();
            addView(textureView, layoutParams);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77843a() {
        SimplePlayer simplePlayer;
        InterfaceC18189f interfaceC18189f = this.f69837j;
        if (interfaceC18189f != null) {
            C17605q c17605q = (C17605q) interfaceC18189f;
            C17610v c17610v = c17605q.f65282a;
            if (!c17610v.f65290s && (simplePlayer = c17610v.f65288q) != null) {
                AbstractC19107d.m78052a(simplePlayer);
            }
            C17610v c17610v2 = c17605q.f65282a;
            c17610v2.f65255j = false;
            c17610v2.f65256k = null;
            c17610v2.f65259n.refresh(c17610v2.f65258m);
            CountDownView countDownView = c17605q.f65282a.f65259n;
            if (countDownView != null) {
                countDownView.setVisibility(0);
                C17610v c17610v3 = c17605q.f65282a;
                CountDownView countDownView2 = c17610v3.f65259n;
                Context context = c17610v3.f65246a;
                countDownView2.setCountDownEndDrawable(AbstractC19107d.m78048a(context, AbstractC19247k.m78322a(context, "myoffer_base_close_icon", "drawable")));
                c17605q.f65282a.f65259n.setOnClickListener(new ViewOnClickListenerC17604p(c17605q));
            }
        }
    }
}
