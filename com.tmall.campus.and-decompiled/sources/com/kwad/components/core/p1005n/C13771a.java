package com.kwad.components.core.p1005n;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1005n.p1006a.InterfaceC13772a;
import com.kwad.sdk.mvp.AbstractC15470a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.n.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13771a extends AbstractC15470a {
    public List<InterfaceC13772a> abk = new ArrayList();

    @NonNull
    private final AbstractC13774b<?> abl;

    @NonNull
    public final Context mContext;

    @NonNull
    public final View mRootView;

    public C13771a(AbstractC13774b<?> abstractC13774b) {
        this.abl = abstractC13774b;
        this.mContext = abstractC13774b.mContext;
        this.mRootView = abstractC13774b.mRootView;
    }

    @Override // com.kwad.sdk.mvp.AbstractC15470a
    public void release() {
        this.abk.clear();
    }

    /* JADX INFO: renamed from: iM */
    public final void m63964iM() {
        this.abl.finish();
    }

    @Deprecated
    public final Activity getActivity() {
        return this.abl.getActivity();
    }
}
