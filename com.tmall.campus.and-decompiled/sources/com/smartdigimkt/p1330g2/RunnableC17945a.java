package com.smartdigimkt.p1330g2;

import android.view.ViewGroup;
import com.smartdigimkt.sdk.basead.p1406ui.specialnote.BaseSpecialNoteView;

/* JADX INFO: renamed from: com.smartdigimkt.g2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17945a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17976z f66444a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC17949c f66445b;

    public RunnableC17945a(AbstractC17949c abstractC17949c, C17976z c17976z) {
        this.f66445b = abstractC17949c;
        this.f66444a = c17976z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseSpecialNoteView baseSpecialNoteView;
        ViewGroup.LayoutParams layoutParamsMo76930a = this.f66445b.mo76930a();
        if (this.f66444a == null || this.f66445b.mo76930a() == null || (baseSpecialNoteView = this.f66444a.f66525i) == null) {
            return;
        }
        baseSpecialNoteView.setLayoutParams(layoutParamsMo76930a);
    }
}
