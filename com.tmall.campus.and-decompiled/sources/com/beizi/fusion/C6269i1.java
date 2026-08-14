package com.beizi.fusion;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.beizi.fusion.asnp.adn.p237ad.download.service.DownloadService;
import com.beizi.fusion.asnp.adn.p237ad.download.service.InterfaceC6058a;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.DownloadInfoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.link.LinkModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;

/* JADX INFO: renamed from: com.beizi.fusion.i1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6269i1 extends C6213g1 {

    /* JADX INFO: renamed from: f */
    private C6167ec f24523f;

    /* JADX INFO: renamed from: com.beizi.fusion.i1$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String stringExtra = intent.getStringExtra("prompt");
                LinkModel linkModelM21985c = C6269i1.this.m21985c();
                if (EventBusEnum.ResultType.RESULT_CANCEL.equals(stringExtra) && linkModelM21985c != null) {
                    C6269i1.this.m22197a(context, linkModelM21985c);
                }
                if ("confirm".equals(stringExtra) && linkModelM21985c != null) {
                    C6269i1.this.m21984b(context, linkModelM21985c);
                }
            }
            C6269i1.this.m21983b(context.getApplicationContext(), this);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.i1$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class c implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        private final Context f24525a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC6058a.a f24526b;

        /* JADX INFO: renamed from: a */
        private void m21990a(IBinder iBinder) {
            InterfaceC6058a interfaceC6058aM19885a;
            if (!(iBinder instanceof DownloadService.BinderC6054b) || (interfaceC6058aM19885a = ((DownloadService.BinderC6054b) iBinder).m19885a()) == null) {
                return;
            }
            interfaceC6058aM19885a.mo19881a(this.f24526b);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            m21990a(iBinder);
            this.f24525a.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        private c(Context context, String str, DownloadInfoModel downloadInfoModel, String str2, AdTraceModel adTraceModel) {
            this.f24525a = context.getApplicationContext();
            this.f24526b = new InterfaceC6058a.a(str, downloadInfoModel, str2, adTraceModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m21984b(Context context, LinkModel linkModel) {
        if (!TextUtils.isEmpty(linkModel.getMarketURL()) && m21987d(context, linkModel.getMarketURL())) {
            return true;
        }
        if (TextUtils.isEmpty(linkModel.getDownloadURL())) {
            return false;
        }
        return m21981a(linkModel.getDownloadURL(), this.f23358b.getDownloadInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public LinkModel m21985c() {
        NativeModel nativeModel = this.f23358b;
        if (nativeModel == null || nativeModel.getLink() == null) {
            return null;
        }
        return this.f23358b.getLink();
    }

    /* JADX INFO: renamed from: d */
    private boolean m21987d(Context context, String str) {
        return m21285a(context, str);
    }

    /* JADX INFO: renamed from: e */
    private boolean m21988e() {
        DownloadInfoModel downloadInfoModelM21982b;
        LinkModel linkModelM21985c = m21985c();
        if (linkModelM21985c != null && linkModelM21985c.getInteractType() == 1) {
            String marketURL = linkModelM21985c.getMarketURL();
            String downloadURL = linkModelM21985c.getDownloadURL();
            if ((!TextUtils.isEmpty(marketURL) || !TextUtils.isEmpty(downloadURL)) && (downloadInfoModelM21982b = m21982b()) != null && downloadInfoModelM21982b.isConformanceByDlInfo()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private boolean m21986c(Context context, String str) {
        if (m21982b() == null) {
            return false;
        }
        b bVar = new b();
        m21977a(context, bVar);
        DownloadInfoModel downloadInfo = this.f23358b.getDownloadInfo();
        if (downloadInfo == null) {
            return false;
        }
        boolean zM26319a = AbstractC6818zf.m26319a(context, str, downloadInfo.toJsonString());
        if (!zM26319a) {
            m21983b(context, bVar);
        }
        return zM26319a;
    }

    @Override // com.beizi.fusion.AbstractC6110ca
    /* JADX INFO: renamed from: a */
    public C6784y9 mo20436a() {
        C6167ec c6167ec = new C6167ec();
        this.f24523f = c6167ec;
        return c6167ec;
    }

    @Override // com.beizi.fusion.C6213g1, com.beizi.fusion.C6296j1, com.beizi.fusion.AbstractC6305ja
    /* JADX INFO: renamed from: a */
    public void mo21284a(LinkModel linkModel, View view, int i) {
        if (linkModel != null) {
            if (TextUtils.isEmpty(linkModel.getDeeplink()) || !m21285a(view.getContext(), linkModel.getDeeplink())) {
                if (m21988e()) {
                    if (m21979a(i)) {
                        if (m21986c(view.getContext(), linkModel.getDownloadURL())) {
                            return;
                        }
                    } else if (m21984b(view.getContext(), linkModel)) {
                        return;
                    }
                }
                super.mo21284a(linkModel, view, i);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private DownloadInfoModel m21982b() {
        NativeModel nativeModel = this.f23358b;
        if (nativeModel == null || nativeModel.getDownloadInfo() == null) {
            return null;
        }
        return this.f23358b.getDownloadInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m21983b(Context context, b bVar) {
        if (context != null) {
            C6284ih.m22101a(context.getApplicationContext()).m22104a(bVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m21979a(int i) {
        LinkModel linkModelM21985c = m21985c();
        return (i == 0 || linkModelM21985c == null || !linkModelM21985c.showDownloadPrompt()) ? false : true;
    }

    @Override // com.beizi.fusion.C6296j1
    /* JADX INFO: renamed from: a */
    public Bundle mo21989a(LinkModel linkModel) {
        if (linkModel != null && !TextUtils.isEmpty(linkModel.getLandingPageURL()) && m21982b() != null) {
            LinkModel linkModelM21985c = m21985c();
            boolean z = linkModelM21985c != null ? !linkModelM21985c.shouldWebIntercept() : false;
            Bundle bundleMo21989a = super.mo21989a(linkModelM21985c);
            bundleMo21989a.putBoolean("allow", z);
            return bundleMo21989a;
        }
        return super.mo21989a(linkModel);
    }

    /* JADX INFO: renamed from: a */
    private boolean m21981a(String str, DownloadInfoModel downloadInfoModel) {
        if (!AbstractC6531qo.m24041e(str)) {
            return false;
        }
        AbstractC6818zf.m26313a(this.f23359c, new c(this.f23359c, str, downloadInfoModel, this.f23360d, this.f24523f.m21043b()));
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m21977a(Context context, b bVar) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.asnp.ad.ACTION_DOWNLOAD_PROMPT_RESULT");
        if (context != null) {
            C6284ih.m22101a(context.getApplicationContext()).m22105a(bVar, intentFilter);
        }
    }
}
