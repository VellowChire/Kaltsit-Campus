package com.beizi.fusion;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.WindowManager;
import com.beizi.fusion.DialogC6825zm;
import com.beizi.fusion.InterfaceC6812z9;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;

/* JADX INFO: renamed from: com.beizi.fusion.e1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6156e1 extends AbstractC6110ca {

    /* JADX INFO: renamed from: com.beizi.fusion.e1$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements DialogC6825zm.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f23714a;

        public a(View view) {
            this.f23714a = view;
        }

        @Override // com.beizi.fusion.DialogC6825zm.e
        /* JADX INFO: renamed from: a */
        public void mo20800a(String str) {
            C6156e1.this.m20798a(this.f23714a, str);
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.beizi.fusion.InterfaceC6196fc
    /* JADX INFO: renamed from: a */
    public void mo20514a(View view, int i) {
        ScopeExpressContainer expressRoot;
        Context context;
        if (!(view instanceof InterfaceC6085bd) || (expressRoot = ((InterfaceC6085bd) view).getExpressRoot()) == null || expressRoot.getRootView() == null || (context = expressRoot.getRootView().getContext()) == null) {
            return;
        }
        m20797a(context, view);
    }

    /* JADX INFO: renamed from: a */
    private void m20797a(Context context, View view) {
        try {
            new DialogC6825zm.b(context).m26379a(new a(view)).m26378a().show();
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m20798a(View view, String str) {
        ScopeExpressContainer expressRoot;
        if (view instanceof InterfaceC6085bd) {
            expressRoot = ((InterfaceC6085bd) view).getExpressRoot();
        } else {
            expressRoot = (ScopeExpressContainer) view.getTag(AbstractC6234gm.m21572a(this.f23359c, "scope_root_container"));
        }
        if (expressRoot != null) {
            ScopeExpressContainer.C6040d.m19757a(expressRoot, str);
        }
        this.f23357a.mo23767a(InterfaceC6812z9.a.COMPLAIN_CONFIRM, view, null);
    }
}
