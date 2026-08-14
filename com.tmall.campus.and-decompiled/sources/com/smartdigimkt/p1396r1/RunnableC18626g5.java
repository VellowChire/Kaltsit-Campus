package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1448z4.RunnableC19308c;
import com.smartdigimkt.sdk.basead.p1406ui.SimpleMediaATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.g5 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18626g5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f68586a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18634h5 f68587b;

    public RunnableC18626g5(C18634h5 c18634h5, Bitmap bitmap) {
        this.f68587b = c18634h5;
        this.f68586a = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SimpleMediaATView simpleMediaATView = this.f68587b.f68598b;
        Bitmap bitmap = this.f68586a;
        simpleMediaATView.f69428f = bitmap;
        simpleMediaATView.m77801a(bitmap);
        this.f68587b.f68598b.f69426d.setImageBitmap(this.f68586a);
        this.f68587b.f68598b.f69426d.setVisibility(0);
        C19202e.m78157a().m78165c(new RunnableC19308c(this.f68587b.f68598b.getContext(), this.f68586a, new C18618f5(this)));
    }
}
