package com.kwad.components.core.page.recycle;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.sdk.mvp.Presenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.page.recycle.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13877d extends RecyclerView.Adapter<C13876c> {
    private List<Presenter> afr = new ArrayList();

    /* JADX INFO: renamed from: c */
    public abstract C13876c mo64196c(ViewGroup viewGroup, int i);

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C13876c onCreateViewHolder(ViewGroup viewGroup, int i) {
        C13876c c13876cMo64196c = mo64196c(viewGroup, i);
        this.afr.add(c13876cMo64196c.mPresenter);
        return c13876cMo64196c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C13876c c13876c, int i) {
        c13876c.mPresenter.m70404q(c13876c.adl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(C13876c c13876c) {
        super.onViewRecycled(c13876c);
        c13876c.mPresenter.m70403oe();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        m64333uM();
    }

    /* JADX INFO: renamed from: uM */
    public final void m64333uM() {
        Iterator<Presenter> it = this.afr.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
    }
}
