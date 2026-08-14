package com.smartdigimkt.p1366m2;

import android.view.View;
import com.smartdigimkt.p1429w3.AbstractC19173a;
import com.smartdigimkt.sdk.basead.p1406ui.specialnote.BaseSpecialNoteView;

/* JADX INFO: renamed from: com.smartdigimkt.m2.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18234d extends AbstractC19173a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSpecialNoteView f67675a;

    public C18234d(BaseSpecialNoteView baseSpecialNoteView) {
        this.f67675a = baseSpecialNoteView;
    }

    @Override // com.smartdigimkt.p1429w3.AbstractC19173a
    public final int getImpressionMinPercentageViewed() {
        return 50;
    }

    @Override // com.smartdigimkt.p1429w3.AbstractC19173a
    public final void recordImpression(View view) {
        BaseSpecialNoteView baseSpecialNoteView = this.f67675a;
        int i = BaseSpecialNoteView.f69838o;
        if (baseSpecialNoteView.f69844f == null) {
            return;
        }
        baseSpecialNoteView.postDelayed(baseSpecialNoteView.f69845g, 500L);
    }
}
