package com.byazt.p382g;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p295cb.C7321l;
import com.byazt.p390gk.C7985t;
import com.byazt.p432ie.C8273i;
import com.byazt.p432ie.C8278y;
import com.byazt.p493kx.C8755i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.InterfaceC10577tn;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.g.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS, 80})
public class C7947w {

    /* JADX INFO: renamed from: vf */
    public final AtomicInteger f34094vf;

    /* JADX INFO: renamed from: com.byazt.g.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS, 480})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C7947w f34105vf = new C7947w();
    }

    /* JADX INFO: renamed from: vf */
    public static C7947w m35296vf() {
        return vf.f34105vf;
    }

    private C7947w() {
        this.f34094vf = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m35293a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f34094vf.get() < 3 ? "https://apps.bytesfield.com" : "https://apps.bytesfield-b.com");
        sb.append("/customer/api/app/deep_link");
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public void m35307vf(final C8755i c8755i, final InterfaceC7948y interfaceC7948y) {
        if (C7321l.m30798dt() == null) {
            C7985t.m35686vf().m35690vf("getDownloadNetworkFactory == NULL");
            m35305vf(401, c8755i);
        } else {
            C8273i.m37763vf().m37771vf(new Runnable() { // from class: com.byazt.g.w.1
                @Override // java.lang.Runnable
                public void run() {
                    C7947w c7947w = C7947w.this;
                    c7947w.m35295a(c8755i, c7947w.m35293a(), C7947w.this.m35304vf(c8755i, true, 4), interfaceC7948y);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m35301vf(C8755i c8755i, String str, byte[] bArr, InterfaceC7948y interfaceC7948y) {
        if (this.f34094vf.get() < 6) {
            this.f34094vf.incrementAndGet();
            m35295a(c8755i, str, bArr, interfaceC7948y);
        } else {
            m35302vf("当前网络不佳，请稍后再试");
            this.f34094vf.set(0);
            m35305vf(402, c8755i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35295a(@NonNull final C8755i c8755i, final String str, final byte[] bArr, final InterfaceC7948y interfaceC7948y) {
        C7321l.m30798dt().mo46898vf(str, bArr, "application/json; charset=utf-8", 0, new InterfaceC10577tn() { // from class: com.byazt.g.w.2
            @Override // com.byazt.p756ww.InterfaceC10577tn
            /* JADX INFO: renamed from: vf */
            public void mo35211vf(String str2) {
                C7947w.this.m35300vf(c8755i, str2, interfaceC7948y);
            }

            @Override // com.byazt.p756ww.InterfaceC10577tn
            /* JADX INFO: renamed from: vf */
            public void mo35212vf(Throwable th) {
                C7947w.this.m35301vf(c8755i, str, bArr, interfaceC7948y);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m35302vf(final String str) {
        C8278y.m37832vf().m37835a().post(new Runnable() { // from class: com.byazt.g.w.3
            @Override // java.lang.Runnable
            public void run() {
                C7321l.m30812t().mo39044vf(6, C7321l.getContext(), null, str, null, 0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public byte[] m35304vf(C8755i c8755i, boolean z, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("download_url", c8755i.mo40694vf());
            jSONObject.put("package_name", c8755i.mo40682i());
            jSONObject.put("call_scene", 50);
            if (z) {
                jSONObject.put("sender_package_name", C7321l.getContext().getPackageName());
                jSONObject.put("sender_version", C7321l.m30800fo().f28303i);
                if (i > 0) {
                    jSONObject.put("store", i);
                }
            } else {
                jSONObject.put("id", String.valueOf(c8755i.mo40673a()));
                if (c8755i.mo40688ot().getDeepLink() != null) {
                    if (TextUtils.isEmpty(c8755i.mo40688ot().getDeepLink().getWebUrl())) {
                        C7985t.m35686vf().m35690vf("web_url is null");
                    }
                    jSONObject.put("web_url", c8755i.mo40688ot().getDeepLink().getWebUrl());
                } else {
                    C7985t.m35686vf().m35690vf("deeplink is null");
                }
            }
        } catch (Exception unused) {
            C7985t.m35686vf().m35690vf("param build error");
        }
        return jSONObject.toString().getBytes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m35300vf(@NonNull C8755i c8755i, String str, InterfaceC7948y interfaceC7948y) {
        try {
            if (TextUtils.isEmpty(str)) {
                C7985t.m35686vf().m35690vf("response content is null");
                m35305vf(404, c8755i);
                interfaceC7948y.mo30778vf();
                return;
            }
            this.f34094vf.set(0);
            C7943i c7943iM35225mj = C7943i.m35225mj(str);
            if (c7943iM35225mj.m35239vf() != 0) {
                m35305vf(403, c8755i);
                interfaceC7948y.mo30778vf();
            } else if (TextUtils.isEmpty(c7943iM35225mj.m35230a())) {
                m35305vf(405, c8755i);
                interfaceC7948y.mo30778vf();
            } else {
                interfaceC7948y.mo30779vf(c7943iM35225mj.m35230a());
            }
        } catch (Exception e) {
            C7985t.m35686vf().mo30835vf(e, "DownloadMiuiMarketHelper parseResponse");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m35305vf(int i, C8755i c8755i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_miui_market_fail_code", Integer.valueOf(i));
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41983vf("get_miui_market_compliance_error", jSONObject, c8755i);
    }

    /* JADX INFO: renamed from: vf */
    public void m35306vf(int i, C8755i c8755i, JSONObject jSONObject) {
        try {
            jSONObject.putOpt("download_miui_market_success_result", Integer.valueOf(i));
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41983vf("get_miui_market_compliance_success", jSONObject, c8755i);
    }
}
