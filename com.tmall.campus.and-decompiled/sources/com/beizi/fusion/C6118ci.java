package com.beizi.fusion;

import android.content.Context;
import com.opos.mobae.base.api.MobAEManager;
import com.opos.mobae.base.api.params.ClientTokenSupportHelper;
import com.opos.mobae.base.api.params.InitConfig;
import com.opos.mobae.dp.api.DpManager;
import com.opos.mobae.dp.api.params.IOpenDpListener;
import com.opos.mobae.dp.api.params.OpenDpRequest;
import com.opos.mobae.dp.api.params.OpenDpResult;

/* JADX INFO: renamed from: com.beizi.fusion.ci */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6118ci {

    /* JADX INFO: renamed from: com.beizi.fusion.ci$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements IOpenDpListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6380m1 f23366a;

        public a(InterfaceC6380m1 interfaceC6380m1) {
            this.f23366a = interfaceC6380m1;
        }

        public void onResult(OpenDpResult openDpResult) {
            if (openDpResult != null) {
                if (openDpResult.getCode() == 0) {
                    InterfaceC6380m1 interfaceC6380m1 = this.f23366a;
                    if (interfaceC6380m1 != null) {
                        interfaceC6380m1.mo18988a();
                        return;
                    }
                    return;
                }
                InterfaceC6380m1 interfaceC6380m12 = this.f23366a;
                if (interfaceC6380m12 != null) {
                    interfaceC6380m12.mo18989b();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20453a(Context context, boolean z) {
        MobAEManager.getInstance().init(context.getApplicationContext(), new InitConfig.Builder().build());
    }

    /* JADX INFO: renamed from: b */
    public boolean m20455b() {
        try {
            Class.forName("com.opos.mobae.base.api.MobAEManager");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20454a(String str, String str2, String str3, InterfaceC6380m1 interfaceC6380m1) {
        try {
            DpManager.getInstance().openDeepLink(new OpenDpRequest.Builder().setDeepLinkUrl(str).setTokenInfo(str2).setReqId(str3).build(), new a(interfaceC6380m1));
        } catch (Exception unused) {
            if (interfaceC6380m1 != null) {
                interfaceC6380m1.mo18989b();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m20452a() {
        try {
            return new ClientTokenSupportHelper().putClientTokenSupportInfo(DpManager.getInstance().getClientTokenSupportInfo()).build();
        } catch (Exception unused) {
            return null;
        }
    }
}
