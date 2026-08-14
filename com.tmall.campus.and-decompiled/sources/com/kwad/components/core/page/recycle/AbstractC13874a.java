package com.kwad.components.core.page.recycle;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.components.core.proxy.C13918h;
import com.kwad.sdk.C14385R;

/* JADX INFO: renamed from: com.kwad.components.core.page.recycle.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13874a extends C13918h {

    /* JADX INFO: renamed from: YL */
    private RecyclerView f59369YL;
    private AbstractC13877d aeP;

    /* JADX INFO: renamed from: a */
    public abstract AbstractC13877d mo64194a(RecyclerView recyclerView);

    /* JADX INFO: renamed from: uC */
    private void m64322uC() {
        RecyclerView recyclerView = (RecyclerView) findViewById(m64325uG());
        this.f59369YL = recyclerView;
        recyclerView.setItemAnimator(null);
        this.f59369YL.setLayoutManager(m64324uF());
        this.aeP = mo64194a(this.f59369YL);
    }

    /* JADX INFO: renamed from: uD */
    private void m64323uD() {
        this.f59369YL.setAdapter(this.aeP);
    }

    /* JADX INFO: renamed from: uE */
    public final RecyclerView m64326uE() {
        return this.f59369YL;
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        m64322uC();
        m64323uD();
    }

    /* JADX INFO: renamed from: uF */
    private RecyclerView.LayoutManager m64324uF() {
        return new LinearLayoutManager(this.mContext);
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public void onDestroyView() {
        super.onDestroyView();
        this.f59369YL.clearOnChildAttachStateChangeListeners();
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public void onPause() {
        super.onPause();
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public void onResume() {
        super.onResume();
    }

    @Override // com.kwad.components.core.proxy.C13918h, com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: renamed from: uG */
    private static int m64325uG() {
        return C14385R.id.ksad_recycler_view;
    }
}
