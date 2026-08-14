package com.smartdigimkt.p1371n1;

import android.content.Context;
import android.view.ViewGroup;
import com.smartdigimkt.sdk.basead.p1406ui.AsseblemSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.SinglePictureSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.n1.p */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18317p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewGroup f67915a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18318q f67916b;

    public RunnableC18317p(C18318q c18318q, ViewGroup viewGroup) {
        this.f67916b = c18318q;
        this.f67915a = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18318q c18318q = this.f67916b;
        if (BaseSdkSplashATView.isSinglePicture(c18318q.f67888e, c18318q.f67885b.f66605r)) {
            C18318q c18318q2 = this.f67916b;
            Context context = this.f67915a.getContext();
            C18318q c18318q3 = this.f67916b;
            c18318q2.f67918h = new SinglePictureSplashATView(context, c18318q3.f67885b, c18318q3.f67888e, c18318q3.f67917g);
        } else {
            C18318q c18318q4 = this.f67916b;
            Context context2 = this.f67915a.getContext();
            C18318q c18318q5 = this.f67916b;
            c18318q4.f67918h = new AsseblemSplashATView(context2, c18318q5.f67885b, c18318q5.f67888e, c18318q5.f67917g);
        }
        C18318q c18318q6 = this.f67916b;
        c18318q6.f67918h.setDontCountDown(c18318q6.f67919i);
        this.f67915a.addView(this.f67916b.f67918h);
    }
}
