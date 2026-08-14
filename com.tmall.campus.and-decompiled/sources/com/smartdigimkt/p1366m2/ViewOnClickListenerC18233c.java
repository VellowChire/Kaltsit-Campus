package com.smartdigimkt.p1366m2;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.specialnote.BaseSpecialNoteView;

/* JADX INFO: renamed from: com.smartdigimkt.m2.c */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18233c implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSpecialNoteView f67674a;

    public ViewOnClickListenerC18233c(BaseSpecialNoteView baseSpecialNoteView) {
        this.f67674a = baseSpecialNoteView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f67674a.release();
    }
}
