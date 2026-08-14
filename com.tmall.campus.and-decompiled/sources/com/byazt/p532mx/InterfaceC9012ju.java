package com.byazt.p532mx;

import android.app.Notification;
import com.byazt.p535n.IDownloadFileUriProvider;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p535n.InterfaceC9061n;
import com.byazt.p535n.InterfaceC9064po;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p803z.EnumC11046w;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mx.ju */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9012ju {
    /* JADX INFO: renamed from: a */
    DownloadInfo mo32840a(String str, String str2);

    /* JADX INFO: renamed from: a */
    List<DownloadInfo> mo32841a(String str);

    /* JADX INFO: renamed from: a */
    void mo32842a(int i, int i2, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z);

    /* JADX INFO: renamed from: a */
    void mo32843a(int i, List<C9876a> list);

    /* JADX INFO: renamed from: a */
    void mo32844a(int i, boolean z);

    /* JADX INFO: renamed from: a */
    void mo32845a(DownloadInfo downloadInfo);

    /* JADX INFO: renamed from: a */
    void mo32846a(DownloadTask downloadTask);

    /* JADX INFO: renamed from: a */
    void mo32847a(List<String> list);

    /* JADX INFO: renamed from: a */
    boolean mo32848a();

    /* JADX INFO: renamed from: a */
    boolean mo32849a(int i);

    /* JADX INFO: renamed from: cz */
    InterfaceC9074ww mo32850cz(int i);

    /* JADX INFO: renamed from: dt */
    List<DownloadInfo> mo32851dt();

    /* JADX INFO: renamed from: dt */
    List<DownloadInfo> mo32852dt(String str);

    /* JADX INFO: renamed from: dt */
    void mo32853dt(int i);

    /* JADX INFO: renamed from: fo */
    void mo32854fo(int i);

    /* JADX INFO: renamed from: g */
    List<C9876a> mo32855g(int i);

    /* JADX INFO: renamed from: h */
    boolean mo32856h(int i);

    /* JADX INFO: renamed from: i */
    long mo32857i(int i);

    /* JADX INFO: renamed from: i */
    List<DownloadInfo> mo32858i(String str);

    /* JADX INFO: renamed from: i */
    boolean mo32859i();

    /* JADX INFO: renamed from: jq */
    InterfaceC9061n mo32860jq(int i);

    /* JADX INFO: renamed from: ju */
    int mo32861ju(int i);

    /* JADX INFO: renamed from: l */
    boolean mo32862l(int i);

    /* JADX INFO: renamed from: lg */
    void mo32863lg(int i);

    /* JADX INFO: renamed from: mj */
    boolean mo32864mj();

    /* JADX INFO: renamed from: mj */
    boolean mo32865mj(int i);

    /* JADX INFO: renamed from: qa */
    boolean mo32866qa(int i);

    void startService();

    /* JADX INFO: renamed from: t */
    List<DownloadInfo> mo32867t(String str);

    /* JADX INFO: renamed from: t */
    void mo32868t(int i);

    /* JADX INFO: renamed from: t */
    void mo32869t(int i, boolean z);

    /* JADX INFO: renamed from: t */
    boolean mo32870t();

    /* JADX INFO: renamed from: t */
    boolean mo32871t(DownloadInfo downloadInfo);

    /* JADX INFO: renamed from: tn */
    IDownloadFileUriProvider mo32872tn(int i);

    /* JADX INFO: renamed from: vf */
    int mo32873vf(String str, String str2);

    /* JADX INFO: renamed from: vf */
    List<DownloadInfo> mo32874vf(String str);

    /* JADX INFO: renamed from: vf */
    void mo32875vf();

    /* JADX INFO: renamed from: vf */
    void mo32876vf(int i);

    /* JADX INFO: renamed from: vf */
    void mo32877vf(int i, int i2);

    /* JADX INFO: renamed from: vf */
    void mo32878vf(int i, int i2, int i3, int i4);

    /* JADX INFO: renamed from: vf */
    void mo32879vf(int i, int i2, int i3, long j);

    /* JADX INFO: renamed from: vf */
    void mo32880vf(int i, int i2, long j);

    /* JADX INFO: renamed from: vf */
    void mo32881vf(int i, int i2, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z);

    /* JADX INFO: renamed from: vf */
    void mo32882vf(int i, int i2, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z, boolean z2);

    /* JADX INFO: renamed from: vf */
    void mo32883vf(int i, long j);

    /* JADX INFO: renamed from: vf */
    void mo32884vf(int i, Notification notification);

    /* JADX INFO: renamed from: vf */
    void mo32885vf(int i, InterfaceC9074ww interfaceC9074ww);

    /* JADX INFO: renamed from: vf */
    void mo32886vf(int i, List<C9876a> list);

    /* JADX INFO: renamed from: vf */
    void mo32887vf(int i, boolean z);

    /* JADX INFO: renamed from: vf */
    void mo32889vf(InterfaceC9064po interfaceC9064po);

    /* JADX INFO: renamed from: vf */
    void mo32890vf(DownloadTask downloadTask);

    /* JADX INFO: renamed from: vf */
    void mo32891vf(C9876a c9876a);

    /* JADX INFO: renamed from: vf */
    void mo32892vf(List<String> list);

    /* JADX INFO: renamed from: vf */
    void mo32893vf(boolean z, boolean z2);

    /* JADX INFO: renamed from: vf */
    boolean mo32894vf(DownloadInfo downloadInfo);

    /* JADX INFO: renamed from: w */
    int mo32895w(int i);

    /* JADX INFO: renamed from: w */
    void mo32896w();

    /* JADX INFO: renamed from: y */
    DownloadInfo mo32897y(int i);

    /* JADX INFO: renamed from: z */
    void mo32899z(int i);
}
