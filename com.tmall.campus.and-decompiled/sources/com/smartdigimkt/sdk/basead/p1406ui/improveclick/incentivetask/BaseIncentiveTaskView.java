package com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1342i2.InterfaceC18059c;
import com.smartdigimkt.p1342i2.RunnableC18057a;
import com.smartdigimkt.p1342i2.ViewOnClickListenerC18058b;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1411t3.C18966d;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseIncentiveTaskView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public C18966d f69808a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18059c f69809b;

    public BaseIncentiveTaskView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo77841a();

    public void initSetting(AbstractC18074c abstractC18074c, AbstractC18075d abstractC18075d, long j, InterfaceC18059c interfaceC18059c) {
        this.f69809b = interfaceC18059c;
        C18966d c18966d = new C18966d(abstractC18075d.f66906l1, new RunnableC18057a(this));
        this.f69808a = c18966d;
        c18966d.m77884b();
        setOnClickListener(new ViewOnClickListenerC18058b());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C18966d c18966d = this.f69808a;
        if (c18966d != null) {
            c18966d.m77885c();
        }
    }

    public void onPause() {
        C18966d c18966d = this.f69808a;
        if (c18966d != null) {
            c18966d.m77883a();
        }
    }

    public void onResume() {
        C18966d c18966d = this.f69808a;
        if (c18966d != null) {
            c18966d.m77884b();
        }
    }

    public void release() {
        C18966d c18966d = this.f69808a;
        if (c18966d != null) {
            c18966d.m77885c();
        }
    }

    public BaseIncentiveTaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseIncentiveTaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        mo77841a();
    }
}
