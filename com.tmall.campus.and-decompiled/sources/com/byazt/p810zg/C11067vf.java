package com.byazt.p810zg;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8814h;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p718vf.C10329i;
import com.byazt.p718vf.C10332vf;
import com.byazt.p718vf.C10333w;
import com.byazt.p718vf.InterfaceC10331t;
import com.byazt.p721vl.InterfaceC10342vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.abilitykit.AKBaseAbility;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zg.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1311, 16})
public class C11067vf {

    /* JADX INFO: renamed from: a */
    public SSWebView f50756a;

    /* JADX INFO: renamed from: dt */
    public int f50757dt;

    /* JADX INFO: renamed from: t */
    public Context f50760t;

    /* JADX INFO: renamed from: vf */
    public C7088k f50761vf;

    /* JADX INFO: renamed from: i */
    public int f50758i = 1;

    /* JADX INFO: renamed from: w */
    public int f50762w = -3;

    /* JADX INFO: renamed from: mj */
    public int f50759mj = -1;

    public C11067vf(SSWebView sSWebView, Context context, int i, C7088k c7088k) {
        this.f50756a = sSWebView;
        this.f50760t = context;
        this.f50757dt = i;
        this.f50761vf = c7088k;
    }

    @JavascriptInterface
    public int getNetOperatorType() {
        C8826qa.m41136vf("transmit_TTWifiObject", "getNetOperatorType PhoneNumStatus:" + this.f50757dt);
        final int iM54013vf = m54013vf();
        if (iM54013vf == -1 || iM54013vf == -2) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C8075y.m36204vf(new AbstractRunnableC10183mj("getNetOperatorType") { // from class: com.byazt.zg.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    C11067vf.this.m54011vf(-1, System.currentTimeMillis() - jCurrentTimeMillis, false, "获取运行商类型为-1或-2,直接标记取号失败", iM54013vf, C11067vf.this.f50758i);
                }
            });
        }
        C8826qa.m41136vf("transmit_TTWifiObject", "getNetOperatorType type:".concat(String.valueOf(iM54013vf)));
        return iM54013vf;
    }

    @JavascriptInterface
    public String sendNetworkSwitch(String str) {
        int iM54013vf;
        Context context;
        C8826qa.m41136vf("transmit_TTWifiObject", "send_switch PhoneNumStatus:" + this.f50757dt + "  params:" + str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f50757dt <= 0) {
            JSONObject jSONObject = new JSONObject();
            if (this.f50759mj == -1 && (context = this.f50760t) != null) {
                this.f50759mj = C10329i.m50456vf(context, C10329i.m50457vf(context));
            }
            try {
                jSONObject.put("data", "没有wifi网络下获取手机号权限");
                jSONObject.put("networkType", this.f50759mj);
            } catch (JSONException unused) {
            }
            SSWebView sSWebView = this.f50756a;
            if (sSWebView != null) {
                C8814h.m41003vf(sSWebView, "javascript:receiveNetworkSwitch(" + jSONObject + ")");
            }
            m54011vf(-1, System.currentTimeMillis() - jCurrentTimeMillis, false, "没有wifi网络下获取手机号权限", -1, this.f50758i);
            return "";
        }
        try {
            iM54013vf = new JSONObject(str).optInt("operType");
        } catch (JSONException unused2) {
            iM54013vf = -3;
        }
        if (iM54013vf != 1 && iM54013vf != 2 && iM54013vf != 3) {
            iM54013vf = m54013vf();
        }
        if (iM54013vf == 3 && this.f50762w == 3) {
            this.f50758i++;
        } else {
            this.f50758i = 1;
        }
        this.f50762w = iM54013vf;
        C8075y.m36204vf((AbstractRunnableC10183mj) new a(this.f50756a, this.f50760t, this.f50761vf, str, jCurrentTimeMillis, iM54013vf, this.f50758i));
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m54011vf(int i, long j, boolean z, String str, int i2, int i3) {
        C8826qa.m41136vf("transmit_TTWifiObject", "TTWifiObject sendWifiEvent duration:" + j + "  networkType:" + i + "   s:" + z + "  detailInfo:" + str + " simType:" + i2 + "  redirectTime:" + i3);
        C8567dt.m39492vf(this.f50761vf, "wifi_auth", "click_other", new t(j, i, z, str, i2, i3));
    }

    /* JADX INFO: renamed from: vf */
    public int m54013vf() {
        int i = this.f50757dt;
        if (i <= 0) {
            return -1;
        }
        Context context = this.f50760t;
        if (context == null || i == 1) {
            return -3;
        }
        int iM50456vf = C10329i.m50456vf(context, C10329i.m50457vf(context));
        this.f50759mj = iM50456vf;
        if (iM50456vf == 0 || iM50456vf == 2) {
            return -2;
        }
        String activeSimOperatorStr = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getActiveSimOperatorStr();
        activeSimOperatorStr.hashCode();
        switch (activeSimOperatorStr) {
            case "1":
                return 1;
            case "2":
                return 3;
            case "3":
                return 2;
            default:
                return -3;
        }
    }

    /* JADX INFO: renamed from: com.byazt.zg.vf$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 1311, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE})
    public static class t implements InterfaceC10342vf {

        /* JADX INFO: renamed from: a */
        public final int f50773a;

        /* JADX INFO: renamed from: dt */
        public final String f50774dt;

        /* JADX INFO: renamed from: i */
        public final int f50775i;

        /* JADX INFO: renamed from: t */
        public final boolean f50776t;

        /* JADX INFO: renamed from: vf */
        public final long f50777vf;

        /* JADX INFO: renamed from: w */
        public final int f50778w;

        public t(long j, int i, boolean z, String str, int i2, int i3) {
            this.f50777vf = j;
            this.f50773a = i;
            this.f50776t = z;
            this.f50774dt = str;
            this.f50775i = i2;
            this.f50778w = i3;
        }

        @Override // com.byazt.p721vl.InterfaceC10342vf
        public void onSend(JSONObject jSONObject) throws JSONException {
            jSONObject.put("duration", this.f50777vf);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("wifi_auth_referer", "huoshan_JSSDK");
            jSONObject2.putOpt("wifi_auth_network_type", Integer.valueOf(this.f50773a));
            jSONObject2.putOpt("wifi_auth_duration", Long.valueOf(this.f50777vf));
            jSONObject2.putOpt("wifi_auth_status", this.f50776t ? "success" : AKBaseAbility.CALLBACK_FAILURE);
            String str = this.f50774dt;
            if (str == null) {
                str = "";
            }
            jSONObject2.putOpt("wifi_auth_detail_info", str);
            jSONObject2.putOpt("wifi_auth_carrier", Integer.valueOf(this.f50775i));
            jSONObject2.putOpt("wifi_auth_redirect_time", Integer.valueOf(this.f50778w));
            jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
        }
    }

    /* JADX INFO: renamed from: com.byazt.zg.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 1311, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static class a extends AbstractRunnableC10183mj {

        /* JADX INFO: renamed from: a */
        public final Context f50766a;

        /* JADX INFO: renamed from: dt */
        public final String f50767dt;

        /* JADX INFO: renamed from: i */
        public final long f50768i;

        /* JADX INFO: renamed from: mj */
        public final int f50769mj;

        /* JADX INFO: renamed from: t */
        public final C7088k f50770t;

        /* JADX INFO: renamed from: vf */
        public final WeakReference<SSWebView> f50771vf;

        /* JADX INFO: renamed from: w */
        public final int f50772w;

        public a(SSWebView sSWebView, Context context, C7088k c7088k, String str, long j, int i, int i2) {
            super("send_network_switch");
            this.f50771vf = new WeakReference<>(sSWebView);
            this.f50766a = context != null ? context.getApplicationContext() : null;
            this.f50770t = c7088k;
            this.f50767dt = str;
            this.f50768i = j;
            this.f50772w = i;
            this.f50769mj = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.f50766a;
            if (context == null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("data", "取号失败，context is null");
                    jSONObject.put("networkType", 0);
                } catch (JSONException unused) {
                }
                SSWebView sSWebView = this.f50771vf.get();
                if (sSWebView != null) {
                    C8814h.m41003vf(sSWebView, "javascript:receiveNetworkSwitch(" + jSONObject + ")");
                }
                C8567dt.m39492vf(this.f50770t, "wifi_auth", "click_other", new t(System.currentTimeMillis() - this.f50768i, 0, false, "context is null", this.f50772w, this.f50769mj));
                return;
            }
            new C10333w(context, new C10332vf()).m50481vf(this.f50767dt, new vf(this.f50771vf, this.f50770t, this.f50768i, this.f50772w, this.f50769mj));
        }
    }

    /* JADX INFO: renamed from: com.byazt.zg.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1311, 303})
    public static class vf implements InterfaceC10331t {

        /* JADX INFO: renamed from: a */
        public final C7088k f50779a;

        /* JADX INFO: renamed from: dt */
        public final int f50780dt;

        /* JADX INFO: renamed from: i */
        public final int f50781i;

        /* JADX INFO: renamed from: t */
        public final long f50782t;

        /* JADX INFO: renamed from: vf */
        public final WeakReference<SSWebView> f50783vf;

        public vf(WeakReference<SSWebView> weakReference, C7088k c7088k, long j, int i, int i2) {
            this.f50783vf = weakReference;
            this.f50779a = c7088k;
            this.f50782t = j;
            this.f50780dt = i;
            this.f50781i = i2;
        }

        @Override // com.byazt.p718vf.InterfaceC10331t
        /* JADX INFO: renamed from: vf */
        public void mo50466vf(boolean z, int i, int i2, String str, Map<String, List<String>> map, String str2) {
            C8826qa.m41136vf("transmit_TTWifiObject", "TransmitBusiness_onResponse s : " + z + " code:" + i2 + " msg:" + str + "  body:" + str2);
            if (z) {
                str = "取号成功";
            } else if (TextUtils.isEmpty(str)) {
                str = "取号失败";
            }
            C8567dt.m39492vf(this.f50779a, "wifi_auth", "click_other", new t(System.currentTimeMillis() - this.f50782t, i, z, str, this.f50780dt, this.f50781i));
            JSONObject jSONObject = new JSONObject();
            if (str2 == null) {
                str2 = "";
            }
            try {
                jSONObject.put("data", str2);
                jSONObject.put("networkType", i);
            } catch (JSONException unused) {
            }
            SSWebView sSWebView = this.f50783vf.get();
            if (sSWebView != null) {
                C8814h.m41003vf(sSWebView, "javascript:receiveNetworkSwitch(" + jSONObject + ")");
            }
        }
    }
}
