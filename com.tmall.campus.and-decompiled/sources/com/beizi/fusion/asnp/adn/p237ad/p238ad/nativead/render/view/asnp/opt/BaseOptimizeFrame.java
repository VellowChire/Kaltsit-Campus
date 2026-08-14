package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.beizi.fusion.AbstractC6234gm;
import com.beizi.fusion.C6795yk;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.InterfaceC6815zc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.OptimizeModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BaseOptimizeFrame extends FrameLayout {

    /* JADX INFO: renamed from: a */
    protected final OptimizeModel f22881a;

    /* JADX INFO: renamed from: b */
    private InterfaceC6815zc f22882b;

    /* JADX INFO: renamed from: c */
    protected View f22883c;

    public BaseOptimizeFrame(@NonNull Context context, OptimizeModel optimizeModel) {
        super(context);
        this.f22881a = optimizeModel;
    }

    public void addToWindow() {
        InterfaceC6815zc interfaceC6815zc = this.f22882b;
        if (interfaceC6815zc != null) {
            interfaceC6815zc.mo21058a();
        }
        View view = this.f22883c;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).addView(this, this.f22883c.getLayoutParams());
            }
        }
    }

    public void bindInteractionForm(InterfaceC6815zc interfaceC6815zc) {
        this.f22882b = interfaceC6815zc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void linkedTo(View view) {
        ScopeExpressContainer expressRoot;
        this.f22883c = view;
        if (view instanceof ScopeExpressContainer) {
            setTag(AbstractC6234gm.m21572a(getContext(), "scope_root_container"), view);
        } else {
            if (!(view instanceof InterfaceC6309je) || (expressRoot = ((InterfaceC6309je) view).getExpressRoot()) == null) {
                return;
            }
            setTag(AbstractC6234gm.m21572a(getContext(), "scope_root_container"), expressRoot);
        }
    }

    public void onViewHide() {
        InterfaceC6815zc interfaceC6815zc = this.f22882b;
        if (interfaceC6815zc != null) {
            interfaceC6815zc.mo21063b();
        }
    }

    public void onViewReappear() {
        InterfaceC6815zc interfaceC6815zc = this.f22882b;
        if (interfaceC6815zc != null) {
            interfaceC6815zc.mo21058a();
        }
    }

    public void removeFromParent() {
        ScopeExpressContainer.C6040d.m19748a(this);
        InterfaceC6815zc interfaceC6815zc = this.f22882b;
        if (interfaceC6815zc instanceof C6795yk) {
            ((C6795yk) interfaceC6815zc).m26177e();
        }
    }
}
