package com.byazt.p295cb;

import com.byazt.p314cw.InterfaceC7445y;
import com.byazt.p340e.C7601jq;
import com.byazt.p356et.C7703w;
import com.byazt.p390gk.C7985t;
import com.byazt.p498ld.C8782a;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9030i;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p757wx.InterfaceC10584dt;
import com.byazt.p757wx.InterfaceC10586t;
import com.p1449ss.android.downloadlib.activity.TTDelegateActivity;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cb.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, 68})
public class C7322lg {

    /* JADX INFO: renamed from: a */
    public static InterfaceC10586t f30899a;

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10584dt f30900vf;

    /* JADX INFO: renamed from: vf */
    public static boolean m30841vf(int i) {
        return i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 7 || i == 8;
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10584dt m30838vf() {
        return f30900vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30839vf(InterfaceC10584dt interfaceC10584dt) {
        f30900vf = interfaceC10584dt;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC10586t m30837a() {
        return f30899a;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30840vf(InterfaceC10586t interfaceC10586t) {
        f30899a = interfaceC10586t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX INFO: renamed from: vf */
    public static boolean m30842vf(final C8782a c8782a, DownloadInfo downloadInfo, int i, final InterfaceC7445y interfaceC7445y, final boolean z, final InterfaceC10586t interfaceC10586t) {
        ?? M42366a;
        if (c8782a == null) {
            C7985t.m35686vf().m35690vf("tryReverseWifi nativeModel null");
            return false;
        }
        if (downloadInfo == null) {
            C7985t.m35686vf().m35690vf("tryReverseWifi info null");
            return false;
        }
        final int id = downloadInfo.getId();
        if (z) {
            M42366a = C9030i.m42379t((InterfaceC8783vf) c8782a);
        } else {
            M42366a = C9030i.m42366a((InterfaceC8783vf) c8782a);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("switch_status", Integer.valueOf((int) M42366a));
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        if (z) {
            C8962vf.m41961vf().m41983vf("cancel_pause_reserve_wifi_switch_status", jSONObject, c8782a);
        } else {
            C8962vf.m41961vf().m41983vf("pause_reserve_wifi_switch_status", jSONObject, c8782a);
        }
        if (M42366a == 0 || !m30841vf(i) || C7703w.m33475a(C7321l.getContext())) {
            return false;
        }
        if (!z && downloadInfo.hasPauseReservedOnWifi()) {
            return false;
        }
        m30839vf(new InterfaceC10584dt() { // from class: com.byazt.cb.lg.1
            @Override // com.byazt.p757wx.InterfaceC10584dt
            /* JADX INFO: renamed from: vf */
            public void mo30844vf() {
                C7322lg.m30839vf((InterfaceC10584dt) null);
                DownloadInfo downloadInfo2 = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(id);
                if (downloadInfo2 != null) {
                    downloadInfo2.startPauseReserveOnWifi();
                    C7601jq.m32755vf().m32771vf(downloadInfo2);
                    if (z) {
                        C8962vf.m41961vf().m41979vf("cancel_pause_reserve_wifi_confirm", c8782a);
                    } else {
                        C8962vf.m41961vf().m41968a("pause_reserve_wifi_confirm", c8782a);
                    }
                }
                interfaceC7445y.mo30781vf(c8782a);
            }

            @Override // com.byazt.p757wx.InterfaceC10584dt
            /* JADX INFO: renamed from: a */
            public void mo30843a() {
                C7322lg.m30839vf((InterfaceC10584dt) null);
                DownloadInfo downloadInfo2 = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(id);
                if (downloadInfo2 != null) {
                    downloadInfo2.stopPauseReserveOnWifi();
                }
                if (z) {
                    C8962vf.m41961vf().m41979vf("cancel_pause_reserve_wifi_cancel", c8782a);
                } else {
                    C8962vf.m41961vf().m41968a("pause_reserve_wifi_cancel", c8782a);
                }
                interfaceC7445y.mo30781vf(c8782a);
            }
        });
        if (z && interfaceC10586t != null) {
            m30840vf(new InterfaceC10586t() { // from class: com.byazt.cb.lg.2
                @Override // com.byazt.p757wx.InterfaceC10586t
                public void delete() {
                    C8962vf.m41961vf().m41979vf("cancel_pause_reserve_wifi_delete", c8782a);
                    interfaceC10586t.delete();
                }
            });
        }
        if (z) {
            TTDelegateActivity.m78434vf(c8782a, "删除");
        } else {
            TTDelegateActivity.m78419a(c8782a);
        }
        return true;
    }
}
