package com.smartdigimkt.p1366m2;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.specialnote.BaseSpecialNoteView;

/* JADX INFO: renamed from: com.smartdigimkt.m2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18231a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSpecialNoteView f67673a;

    public RunnableC18231a(BaseSpecialNoteView baseSpecialNoteView) {
        this.f67673a = baseSpecialNoteView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseSpecialNoteView baseSpecialNoteView = this.f67673a;
        int i = BaseSpecialNoteView.f69838o;
        if (baseSpecialNoteView.getWindowVisibility() == 0) {
            View view = baseSpecialNoteView.f69843e;
            if (view != null && view.getParent() != null) {
                Object parent = baseSpecialNoteView.f69843e.getParent();
                if ((parent instanceof View) && baseSpecialNoteView.f69847i.m78110a((View) parent, baseSpecialNoteView.f69843e, 50, 0)) {
                    long j = baseSpecialNoteView.f69840b;
                    if (j > 0) {
                        baseSpecialNoteView.f69840b = j - 500;
                    } else {
                        long j2 = baseSpecialNoteView.f69842d;
                        if (j2 > 0) {
                            baseSpecialNoteView.f69842d = j2 - 500;
                        }
                    }
                    baseSpecialNoteView.m77846b();
                    if (baseSpecialNoteView.f69844f == null) {
                        return;
                    }
                    baseSpecialNoteView.postDelayed(baseSpecialNoteView.f69845g, 500L);
                    return;
                }
            }
        } else if (baseSpecialNoteView.mo77849e()) {
            baseSpecialNoteView.f69840b = baseSpecialNoteView.f69839a;
            baseSpecialNoteView.f69842d = baseSpecialNoteView.f69841c;
            baseSpecialNoteView.setVisibility(4);
            baseSpecialNoteView.f69852n = false;
        }
        View view2 = baseSpecialNoteView.f69843e;
        if (view2 == null) {
            return;
        }
        baseSpecialNoteView.f69846h.m78108a(view2, new C18234d(baseSpecialNoteView));
    }
}
