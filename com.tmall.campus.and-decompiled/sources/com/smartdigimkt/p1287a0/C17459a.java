package com.smartdigimkt.p1287a0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.a0.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17459a implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f64976a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17465g f64977b;

    public C17459a(C17465g c17465g, Context context) {
        this.f64977b = c17465g;
        this.f64976a = context;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        Context context;
        View viewFindViewById;
        View view = this.f64977b.f64987c;
        if (view == null || (context = this.f64976a) == null || (viewFindViewById = view.findViewById(AbstractC19247k.m78322a(context, "myoffer_letter_top", "id"))) == null) {
            return;
        }
        viewFindViewById.setBackground(new BitmapDrawable(this.f64976a.getResources(), bitmap));
    }
}
