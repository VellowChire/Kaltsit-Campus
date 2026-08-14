package com.smartdigimkt.p1426w0;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.WindowManager;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.smartdigimkt.w0.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C19156j {

    /* JADX INFO: renamed from: a */
    public final WindowManager f70565a;

    /* JADX INFO: renamed from: b */
    public final ChoreographerFrameCallbackC19155i f70566b;

    /* JADX INFO: renamed from: c */
    public final C19154h f70567c;

    /* JADX INFO: renamed from: d */
    public long f70568d;

    /* JADX INFO: renamed from: e */
    public long f70569e;

    /* JADX INFO: renamed from: f */
    public long f70570f;

    /* JADX INFO: renamed from: g */
    public long f70571g;

    /* JADX INFO: renamed from: h */
    public long f70572h;

    /* JADX INFO: renamed from: i */
    public boolean f70573i;

    /* JADX INFO: renamed from: j */
    public long f70574j;

    /* JADX INFO: renamed from: k */
    public long f70575k;

    /* JADX INFO: renamed from: l */
    public long f70576l;

    public C19156j(Context context) {
        DisplayManager displayManager;
        C19154h c19154h = null;
        if (context != null) {
            context = context.getApplicationContext();
            this.f70565a = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        } else {
            this.f70565a = null;
        }
        if (this.f70565a != null) {
            if (AbstractC19100t.f70365a >= 17 && (displayManager = (DisplayManager) context.getSystemService("display")) != null) {
                c19154h = new C19154h(this, displayManager);
            }
            this.f70567c = c19154h;
            this.f70566b = ChoreographerFrameCallbackC19155i.f70560e;
        } else {
            this.f70567c = null;
            this.f70566b = null;
        }
        this.f70568d = -9223372036854775807L;
        this.f70569e = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: a */
    public final void m78098a() {
        try {
            Display defaultDisplay = this.f70565a.getDefaultDisplay();
            if (defaultDisplay != null) {
                long refreshRate = (long) (1.0E9d / ((double) defaultDisplay.getRefreshRate()));
                this.f70568d = refreshRate;
                this.f70569e = (refreshRate * 80) / 100;
            }
        } catch (Throwable unused) {
        }
    }
}
