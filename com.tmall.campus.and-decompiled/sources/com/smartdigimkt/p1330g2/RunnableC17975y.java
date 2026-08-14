package com.smartdigimkt.p1330g2;

import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.sdk.basead.p1406ui.specialnote.BaseSpecialNoteView;

/* JADX INFO: renamed from: com.smartdigimkt.g2.y */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17975y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f66521a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f66522b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f66523c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17976z f66524d;

    public RunnableC17975y(C17976z c17976z, int i, long j, long j2) {
        this.f66524d = c17976z;
        this.f66521a = i;
        this.f66522b = j;
        this.f66523c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseSpecialNoteView baseSpecialNoteView = this.f66524d.f66525i;
        if (baseSpecialNoteView != null) {
            if (baseSpecialNoteView.getParent() == null) {
                C17976z c17976z = this.f66524d;
                c17976z.f66525i.initSetting(c17976z.f66466d, this.f66521a, new C17974x(this), this.f66522b, this.f66523c);
                C17976z c17976z2 = this.f66524d;
                c17976z2.f66466d.addView(c17976z2.f66525i);
                return;
            }
            if (this.f66521a == 7) {
                C17976z c17976z3 = this.f66524d;
                if (!AbstractC19080z.m77995e(c17976z3.f66464b, c17976z3.f66465c) || this.f66524d.f66525i.hasBeenShow()) {
                    return;
                }
                this.f66524d.f66525i.pause();
                this.f66524d.f66525i.reset(this.f66521a, this.f66522b, this.f66523c);
                this.f66524d.f66525i.resume();
            }
        }
    }
}
