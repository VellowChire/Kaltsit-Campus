package com.kwad.components.core.proxy;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13964g;
import com.kwad.sdk.api.core.fragment.KsFragment;
import com.kwad.sdk.p1159l.p1160a.C15385a;
import com.kwad.sdk.p1159l.p1160a.InterfaceC15386b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.h */
/* JADX INFO: loaded from: classes5.dex */
public class C13918h extends KsFragment implements InterfaceC15386b {
    protected ViewGroup aiO;
    private final C15385a mBackPressDelete = new C15385a();
    protected Context mContext;

    /* JADX INFO: renamed from: oC */
    protected ViewGroup f59381oC;

    /* JADX INFO: renamed from: nP */
    public ViewGroup mo62286nP() {
        return null;
    }

    /* JADX INFO: renamed from: rI */
    public int mo63501rI() {
        return 0;
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public void onCreate(@Nullable Bundle bundle) {
        try {
            super.onCreate(bundle);
            this.mContext = C15668m.wrapContextIfNeed(getActivity());
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.aiO = viewGroup;
        if (this.f59381oC == null) {
            ViewGroup viewGroupMo62286nP = mo62286nP();
            this.f59381oC = viewGroupMo62286nP;
            if (viewGroupMo62286nP == null && mo63501rI() != 0) {
                this.f59381oC = (ViewGroup) layoutInflaterFrom.inflate(mo63501rI(), viewGroup, false);
            }
        }
        return this.f59381oC;
    }

    public final <T extends View> T findViewById(int i) {
        ViewGroup viewGroup = this.f59381oC;
        if (viewGroup == null) {
            throw new IllegalArgumentException("ID does not reference a View inside this View");
        }
        return (T) viewGroup.findViewById(i);
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public void onDestroy() {
        super.onDestroy();
        if (getHost() != null) {
            C13964g.destroyFragment(this.mContext, getView());
        }
    }

    public boolean onBackPressed() {
        return this.mBackPressDelete.onBackPressed();
    }
}
