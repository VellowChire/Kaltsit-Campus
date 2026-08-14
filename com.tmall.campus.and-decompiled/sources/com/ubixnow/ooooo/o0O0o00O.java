package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.ubixnow.core.api.UMNConfigUserInfo;
import com.ubixnow.ooooo.AbstractC23651n;
import com.ubixnow.ooooo.InterfaceRunnableC23658s;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.o0OO0oO0;
import com.ubixnow.utils.BaseUtils;
import java.net.HttpURLConnection;
import java.util.Map;
import mtopsdk.network.util.Constants;
import org.json.JSONObject;

/* JADX INFO: compiled from: RequestAdTask.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O0o00O extends AbstractC23651n {
    private o000O0 OooO0o;

    public o0O0o00O(o000O0 o000o0) {
        super(AbstractC23651n.OooO0O0.Post);
        this.OooO0o = o000o0;
    }

    private o0OO0oO0 OooO0o0() {
        o0OO0oO0.OooO0OO oooO0OO;
        C23661v c23661vOooO00o = C23661v.OooO00o().OooO00o(true);
        o0OO0oO0.OooO00o oooO00o = new o0OO0oO0.OooO00o();
        oooO00o.OooO0OO = this.OooO0o.OooO0O0.appId;
        oooO00o.OooO0Oo = BaseUtils.getContext().getPackageName();
        oooO00o.OooO0o0 = c23661vOooO00o.OooOo0O;
        oooO00o.OooO0o = this.OooO0o.OooO0O0.channel;
        oooO00o.OooO0oO = c23661vOooO00o.OooOo;
        o0OO0oO0.OooOO0 oooOO0 = new o0OO0oO0.OooOO0();
        UMNConfigUserInfo uMNConfigUserInfo = o0000O0O.OooO0o0;
        if (uMNConfigUserInfo != null) {
            oooOO0.OooO0o = uMNConfigUserInfo.getAge();
            oooOO0.OooO0Oo = o0000O0O.OooO0o0.getChannel();
            oooOO0.OooO0OO = o0000O0O.OooO0o0.getUserId();
            oooOO0.OooO0oO = o0000O0O.OooO0o0.getGender();
            oooOO0.OooO0oo = o0000O0O.OooO0o0.getSubScriber();
            oooOO0.OooO0o0 = o0000O0O.OooO0o0.getSubChannel();
            oooOO0.OooO = o0000O0O.OooO0o0.getPubSegmentId();
            if (o0000O0O.OooO0o0.getCustomUserInfo() != null && o0000O0O.OooO0o0.getCustomUserInfo().size() > 0) {
                oooOO0.OooOO0 = new JSONObject((Map<?, ?>) o0000O0O.OooO0o0.getCustomUserInfo()).toString();
            }
        }
        o0OOO00 o0ooo00 = new o0OOO00();
        o0ooo00.OooO0oo = c23661vOooO00o.OooO0OO;
        o0ooo00.OooO0oO = c23661vOooO00o.OooO0O0;
        o0OO0oO0.OooO oooO = new o0OO0oO0.OooO();
        oooO.OooO0OO = c23661vOooO00o.OooO0o0;
        oooO.OooO0Oo = c23661vOooO00o.OooO0o;
        o0OO0oO0.OooO0O0.OooO00o oooO00o2 = new o0OO0oO0.OooO0O0.OooO00o();
        oooO0OO = new o0OO0oO0.OooO0OO();
        o000O0 o000o0 = this.OooO0o;
        o000 o000Var = o000o0.OooO0Oo;
        oooO0OO.OooO0OO = o000Var.OooO00o.slotId;
        int i = o000o0.OooOOo.OooOo00;
        if (i > 0) {
            oooO0OO.OooOO0O = i;
        }
        String str = o000Var.OooO0O0;
        str.hashCode();
        switch (str) {
            case "1":
                oooO0OO.OooOO0 = 1;
                break;
            case "3":
                oooO0OO.OooOO0 = 2;
                break;
            case "5":
                oooO0OO.OooOO0 = 5;
                break;
            case "03":
                oooO0OO.OooOO0 = 3;
                break;
            case "04":
                oooO0OO.OooOO0 = 4;
                break;
            default:
                oooO0OO.OooOO0 = 0;
                break;
        }
        o0OO0oO0.OooO0O0 oooO0O0 = new o0OO0oO0.OooO0O0();
        oooO0O0.OooO0Oo = c23661vOooO00o.OooO0oO;
        oooO0O0.OooO0o0 = c23661vOooO00o.OooO0oo;
        oooO0O0.OooO0o = c23661vOooO00o.OooOO0;
        oooO0O0.OooOoo0 = c23661vOooO00o.OooO;
        oooO0O0.OooO0oO = c23661vOooO00o.OooOO0O;
        oooO0O0.OooOoO = oooO00o2;
        oooO0O0.OooO0oo = c23661vOooO00o.OooO0Oo;
        oooO0O0.OooOO0 = c23661vOooO00o.OooOOO;
        oooO0O0.OooO = c23661vOooO00o.OooOOO0;
        oooO0O0.OooOO0O = c23661vOooO00o.OooOOOo;
        oooO0O0.OooOO0o = c23661vOooO00o.OooOOo0;
        oooO0O0.OooOOO0 = oooO;
        oooO0O0.OooOOO = c23661vOooO00o.OooOOo;
        oooO0O0.OooOOOO = c23661vOooO00o.OooOOoo;
        oooO0O0.OooOOOo = c23661vOooO00o.OooOo00;
        oooO0O0.OooO0OO = o0ooo00;
        o0OO0oO0 o0oo0oo0 = new o0OO0oO0();
        o0oo0oo0.OooO0o0 = oooO0O0;
        o0oo0oo0.OooO0Oo = oooO00o;
        oO0OOo0o oo0ooo0o = o0oO0Ooo.OooO00o;
        if (oo0ooo0o == null || !oo0ooo0o.OooO0oO) {
            oO00o00O.OooO0O0("-----RequestAd ", " 扫包已关闭: ");
        } else {
            o0oo0oo0.OooO = (String[]) o0000O0O.OooO0OO.toArray(o0oo0oo0.OooO);
            oO00o00O.OooO0O0("-----RequestAd ", " mubixInstalledApps: " + o0000O0O.OooO0OO);
        }
        o0oo0oo0.OooO0oO = oooO0OO;
        o0oo0oo0.OooO0OO = o0000O0.OooO0O0;
        o0oo0oo0.OooO0o = System.currentTimeMillis() + "";
        o0oo0oo0.OooOO0 = this.OooO0o.OooO00o;
        o0oo0oo0.OooOO0o = oooOO0;
        String strOooO0o0 = oO00OOOo.OooO0o0(o0OO000.o000000O.OooOoo + this.OooO0o.OooO0Oo.OooO00o.slotId);
        if (!TextUtils.isEmpty(strOooO0o0)) {
            o0oo0oo0.OooOO0O = strOooO0o0 + "";
        }
        if (oO00o00O.OooO00o) {
            oO00o00O.OooO0O0("----广告请求参数", "-----Request md5: " + strOooO0o0);
            oO00o00O.OooO0O0("----广告请求参数", "-----Request: " + oO00O0oO.OooO0O0().OooO0O0(oO0o0o.OooO00o(o0oo0oo0)));
        }
        return o0oo0oo0;
    }

    @Override // com.ubixnow.ooooo.InterfaceRunnableC23658s
    public InterfaceRunnableC23658s.OooO00o OooO00o() {
        return InterfaceRunnableC23658s.OooO00o.ADD_NEW;
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public void OooO0O0(HttpURLConnection httpURLConnection) {
        httpURLConnection.setRequestProperty("Content-Type", "application/x-protobuf");
        httpURLConnection.setRequestProperty("UbiX-Trace-ID", this.OooO0o.OooO00o);
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        httpURLConnection.setRequestProperty(Constants.Protocol.CONTENT_ENCODING, "gzip");
        httpURLConnection.setRequestProperty("U-SEC-Encoding", "base64");
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public byte[] OooO0OO() {
        return o0OO000o.OooO0O0(oO00O0oO.OooO0O0().OooO00o(oO0o0o.OooO00o(OooO0o0())));
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public String OooO0Oo() throws Exception {
        String str = o0OO000.OooO00o.OooO00o + o0OO000.OooO00o.OooOO0O;
        oO00o00O.OooO0O0("-------RequestAdTask", "---url: " + str);
        return str;
    }

    @Override // com.ubixnow.ooooo.InterfaceRunnableC23658s
    public String getName() {
        return getClass().getSimpleName();
    }
}
