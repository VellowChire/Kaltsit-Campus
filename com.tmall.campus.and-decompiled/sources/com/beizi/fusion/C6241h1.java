package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.DownloadInfoModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeDlInfoTextView;
import com.beizi.fusion.asnp.adn.p237ad.widget.activity.ASNPDlInfoDetailActivity;

/* JADX INFO: renamed from: com.beizi.fusion.h1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6241h1 extends AbstractC6110ca {
    /* JADX INFO: renamed from: b */
    private DownloadInfoModel m21594b() {
        NativeModel nativeModel = this.f23358b;
        if (nativeModel == null || nativeModel.getDownloadInfo() == null) {
            return null;
        }
        return this.f23358b.getDownloadInfo();
    }

    @Override // com.beizi.fusion.InterfaceC6196fc
    /* JADX INFO: renamed from: a */
    public void mo20514a(View view, int i) {
        String whereDetailActivityTab;
        if (view instanceof ScopeDlInfoTextView) {
            ScopeDlInfoTextView scopeDlInfoTextView = (ScopeDlInfoTextView) view;
            whereDetailActivityTab = scopeDlInfoTextView.getWhereDetailActivityTab();
            scopeDlInfoTextView.clearDetailActivityTab();
        } else {
            whereDetailActivityTab = null;
        }
        DownloadInfoModel downloadInfoModelM21594b = m21594b();
        if (downloadInfoModelM21594b != null) {
            m21593a(view.getContext(), downloadInfoModelM21594b, whereDetailActivityTab);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21593a(Context context, DownloadInfoModel downloadInfoModel, String str) {
        Intent intent = new Intent(context, (Class<?>) ASNPDlInfoDetailActivity.class);
        intent.putExtra("dlm", downloadInfoModel.toJsonString());
        intent.putExtra("whichTab", str);
        AbstractC6818zf.m26323c(context, intent);
    }
}
