package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1448z4.RunnableC19308c;
import com.smartdigimkt.sdk.basead.p1406ui.MediaATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.n3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18680n3 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaATView f68659a;

    public C18680n3(MediaATView mediaATView) {
        this.f68659a = mediaATView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(this.f68659a.f69072a.f66774f, str)) {
            this.f68659a.f69286n.setVisibility(0);
            this.f68659a.f69286n.setImageBitmap(bitmap);
            this.f68659a.post(new RunnableC18664l3(this, bitmap));
            C19202e.m78157a().m78165c(new RunnableC19308c(this.f68659a.getContext(), bitmap, new C18672m3(this)));
        }
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
        Log.e(MediaATView.TAG, "load: image load fail:" + str);
    }
}
