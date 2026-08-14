package com.smartdigimkt.sdk.basead.p1406ui;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.smartdigimkt.p1419v.C19067m;
import com.smartdigimkt.p1419v.RunnableC19065k;
import com.smartdigimkt.p1435x3.C19202e;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class MCView extends View {

    /* JADX INFO: renamed from: b */
    public static final C19067m f69281b = new C19067m();

    /* JADX INFO: renamed from: a */
    public volatile boolean f69282a;

    public MCView(Context context) {
        super(context);
        setClickable(false);
        setBackgroundColor(0);
    }

    public void handleMC(boolean z) {
        this.f69282a = z;
    }

    public boolean isMC() {
        return this.f69282a;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f69282a) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            handleMC(false);
        }
        return true;
    }

    public void runMC(Activity activity, Runnable runnable) {
        C19067m c19067m = f69281b;
        c19067m.getClass();
        if (runnable == null) {
            return;
        }
        if (activity == null) {
            C19202e.m78157a().m78162a(runnable);
            return;
        }
        RunnableC19065k runnableC19065k = new RunnableC19065k(c19067m, new WeakReference(this), new WeakReference(activity), runnable);
        C19202e.m78157a().getClass();
        if (C19202e.m78158b()) {
            runnableC19065k.run();
        } else {
            C19202e.m78157a().m78162a(runnableC19065k);
        }
    }
}
