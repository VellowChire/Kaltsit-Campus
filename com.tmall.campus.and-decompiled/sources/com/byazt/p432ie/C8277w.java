package com.byazt.p432ie;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p259aj.C6986vf;
import com.byazt.p295cb.C7317g;
import com.byazt.p295cb.C7321l;
import com.byazt.p360f.C7734i;
import com.byazt.p360f.C7737w;
import com.byazt.p390gk.C7985t;
import com.byazt.p425hx.C8187vf;
import com.byazt.p453j.C8487a;
import com.byazt.p486ko.InterfaceC8664vf;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p532mx.DownloaderBuilder;
import com.byazt.p533my.C9028g;
import com.byazt.p535n.InterfaceC9061n;
import com.byazt.p609ql.C9615vf;
import com.byazt.p620r.C9693dt;
import com.byazt.p620r.DownloadHandlerService;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p648sd.C9891t;
import com.byazt.p669t.InterfaceC10089mj;
import com.byazt.p669t.InterfaceC10090t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p712v.C10300vf;
import com.byazt.p756ww.InterfaceC10560a;
import com.byazt.p756ww.InterfaceC10561c;
import com.byazt.p756ww.InterfaceC10562cp;
import com.byazt.p756ww.InterfaceC10565fo;
import com.byazt.p756ww.InterfaceC10566g;
import com.byazt.p756ww.InterfaceC10569jq;
import com.byazt.p756ww.InterfaceC10570ju;
import com.byazt.p756ww.InterfaceC10573mj;
import com.byazt.p756ww.InterfaceC10576t;
import com.byazt.p756ww.InterfaceC10580y;
import com.byazt.p756ww.InterfaceC10581z;

/* JADX INFO: renamed from: com.byazt.ie.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 894, 80})
public class C8277w implements InterfaceC8664vf {
    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37817vf(@NonNull InterfaceC10566g interfaceC10566g) {
        C7321l.m30822vf(interfaceC10566g);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37820vf(@NonNull InterfaceC10573mj interfaceC10573mj) {
        C7321l.m30825vf(interfaceC10573mj);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37819vf(@NonNull InterfaceC10570ju interfaceC10570ju) {
        C7321l.m30824vf(interfaceC10570ju);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37822vf(@NonNull InterfaceC10580y interfaceC10580y) {
        C7321l.m30827vf(interfaceC10580y);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37821vf(@NonNull InterfaceC10576t interfaceC10576t) {
        C7321l.m30826vf(interfaceC10576t);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37823vf(@NonNull InterfaceC10581z interfaceC10581z) {
        C7321l.m30828vf(interfaceC10581z);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37810vf(@NonNull C6986vf c6986vf) {
        C7321l.m30816vf(c6986vf);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37824vf(String str) {
        C7321l.m30829vf(str);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37813vf(InterfaceC10090t interfaceC10090t) {
        C7321l.m30818vf(interfaceC10090t);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37814vf(@NonNull final InterfaceC10560a interfaceC10560a) {
        C7321l.m30819vf(interfaceC10560a);
        C10300vf.m50370vf().m50378vf(new C10300vf.t() { // from class: com.byazt.ie.w.1
        });
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37811vf(DownloaderBuilder downloaderBuilder) {
        if (downloaderBuilder.getNotificationClickCallback() == null) {
            downloaderBuilder.notificationClickCallback(new InterfaceC9061n() { // from class: com.byazt.ie.w.2
                @Override // com.byazt.p535n.InterfaceC9061n
                /* JADX INFO: renamed from: a */
                public boolean mo33408a(DownloadInfo downloadInfo) {
                    return false;
                }

                @Override // com.byazt.p535n.InterfaceC9061n
                /* JADX INFO: renamed from: vf */
                public boolean mo33410vf(DownloadInfo downloadInfo) {
                    C8187vf c8187vfM37102vf = C8187vf.m37102vf(downloadInfo.getId());
                    if (c8187vfM37102vf.m37110a("notification_opt_2") == 1) {
                        if (downloadInfo.getStatus() == -2) {
                            DownloadHandlerService.m46241vf(C7321l.getContext(), downloadInfo, C9693dt.m46296z().m46311t(), Downloader.getInstance(C7321l.getContext()).getDownloadNotificationEventListener(downloadInfo.getId()));
                        }
                        return true;
                    }
                    boolean zM37826dt = m37826dt(downloadInfo);
                    if (c8187vfM37102vf.m37116vf("disable_delete_dialog", 0) == 1) {
                        return true;
                    }
                    return zM37826dt;
                }

                /* JADX INFO: renamed from: dt */
                private boolean m37826dt(DownloadInfo downloadInfo) {
                    String strM30712vf;
                    InterfaceC10562cp interfaceC10562cpM30813tn = C7321l.m30813tn();
                    if (interfaceC10562cpM30813tn == null) {
                        return false;
                    }
                    C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
                    if (c8782aM40720vf != null && c8782aM40720vf.mo40692t()) {
                        strM30712vf = C8187vf.m37102vf(downloadInfo.getId()).m37118vf("ad_notification_jump_url", (String) null);
                    } else {
                        strM30712vf = C7317g.m30712vf(downloadInfo);
                    }
                    if (TextUtils.isEmpty(strM30712vf)) {
                        return false;
                    }
                    return interfaceC10562cpM30813tn.m51619vf(C7321l.getContext(), strM30712vf);
                }

                @Override // com.byazt.p535n.InterfaceC9061n
                /* JADX INFO: renamed from: t */
                public boolean mo33409t(DownloadInfo downloadInfo) {
                    if (downloadInfo == null) {
                        return false;
                    }
                    C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
                    if (c8782aM40720vf != null) {
                        C9615vf.m46060vf(c8782aM40720vf);
                    } else {
                        C9028g.m42352a(C7321l.getContext(), downloadInfo.getPackageName());
                    }
                    C8487a.m38822vf().m38832w(downloadInfo.getId());
                    return true;
                }
            });
        }
        downloaderBuilder.addDownloadCompleteHandler(new C9891t());
        Downloader.initOrCover(downloaderBuilder, true);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37812vf(InterfaceC10089mj interfaceC10089mj) {
        C9693dt.m46296z().m46324vf(interfaceC10089mj);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37818vf(InterfaceC10569jq interfaceC10569jq) {
        C7321l.m30823vf(interfaceC10569jq);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37815vf(InterfaceC10561c interfaceC10561c) {
        C7321l.m30820vf(interfaceC10561c);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf mo37816vf(InterfaceC10565fo interfaceC10565fo) {
        C7321l.m30821vf(interfaceC10565fo);
        return this;
    }

    @Override // com.byazt.p486ko.InterfaceC8664vf
    /* JADX INFO: renamed from: vf */
    public void mo37825vf() {
        if (!C7321l.m30799e()) {
            C7985t.m35686vf().m35690vf("ttdownloader init error");
        }
        C7321l.m30817vf(C7985t.m35686vf());
        try {
            C9693dt.m46296z().m46299a(C7321l.m30810p());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C9693dt.m46296z().m46322vf(C8276vf.m37786vf());
        C8273i.m37763vf().m37765a(new Runnable() { // from class: com.byazt.ie.w.3
            @Override // java.lang.Runnable
            public void run() {
                C7734i.m33797vf("");
                if (C7734i.m33790lg()) {
                    C9018t.m42294vf(true);
                }
                if (C8187vf.m37100t().m37116vf("disable_security_init", 1) == 1) {
                    C7737w.m33822vf(C7321l.getContext());
                }
            }
        });
    }
}
