package com.byazt.p827zz;

import android.webkit.JavascriptInterface;
import com.byazt.p542nh.C9141vf;
import com.byazt.p542nh.InterfaceC9138a;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zz.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_OPEN_VIDEO_FIRST, 63})
public final class C11321a extends AbstractC11322vf {

    /* JADX INFO: renamed from: a */
    public final WebViewImpl f51702a;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC9138a f51703vf;

    public C11321a(Object obj, String str, InterfaceC9138a interfaceC9138a, WebViewImpl webViewImpl) {
        super(obj, str);
        this.f51703vf = interfaceC9138a;
        this.f51702a = webViewImpl;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m55157vf(JSONObject jSONObject) {
        JSONObject jSONObjectM55152a = m55152a(jSONObject, "addWebviewListener");
        if (jSONObjectM55152a == null) {
            return false;
        }
        String strOptString = jSONObjectM55152a.optString("event");
        if (strOptString == null || strOptString.length() <= 0) {
            return true;
        }
        this.f51703vf.mo42900vf(this.f51702a, strOptString);
        C9141vf.m42907vf(this.f51702a, strOptString);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m55153a(JSONObject jSONObject) {
        JSONObject jSONObjectM55152a = m55152a(jSONObject, "removeWebviewListener");
        if (jSONObjectM55152a == null) {
            return false;
        }
        String strOptString = jSONObjectM55152a.optString("event");
        if (strOptString == null || strOptString.length() <= 0) {
            return true;
        }
        this.f51703vf.mo42897a(this.f51702a, strOptString);
        C9141vf.m42904a(this.f51702a, strOptString);
        return true;
    }

    /* JADX INFO: renamed from: t */
    private boolean m55156t(JSONObject jSONObject) {
        JSONObject jSONObjectM55152a = m55152a(jSONObject, "sendWebviewEvent");
        if (jSONObjectM55152a == null) {
            return false;
        }
        String strOptString = jSONObjectM55152a.optString("event");
        if (strOptString == null) {
            return true;
        }
        Object objOpt = jSONObjectM55152a.opt(RemoteMessageConst.MessageBody.PARAM);
        this.f51703vf.mo42901vf(this.f51702a, m55160a(), strOptString, objOpt);
        C9141vf.m42908vf(this.f51702a, m55160a(), strOptString, objOpt);
        return true;
    }

    @Override // com.byazt.p827zz.AbstractC11322vf
    @JavascriptInterface
    public Object invokeMethod(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.contains("popWebview")) {
            if (m55155i(new JSONObject(str))) {
                return null;
            }
        } else if (str.contains("pushWebview")) {
            if (m55154dt(new JSONObject(str))) {
                return null;
            }
        } else if (str.contains("addWebviewListener")) {
            if (m55157vf(new JSONObject(str))) {
                return null;
            }
        } else if (str.contains("removeWebviewListener")) {
            if (m55153a(new JSONObject(str))) {
                return null;
            }
        } else {
            if (str.contains("sendWebviewEvent")) {
                if (m55156t(new JSONObject(str))) {
                    return null;
                }
            }
            return super.invokeMethod(str);
        }
        return super.invokeMethod(str);
    }

    /* JADX INFO: renamed from: dt */
    private boolean m55154dt(JSONObject jSONObject) {
        JSONObject jSONObjectM55152a = m55152a(jSONObject, "pushWebview");
        if (jSONObjectM55152a == null) {
            return false;
        }
        int iMo42898vf = this.f51703vf.mo42898vf(jSONObjectM55152a.optString("url"));
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("error_code", Integer.valueOf(iMo42898vf));
            jSONObject2.putOpt("result", Boolean.valueOf(iMo42898vf == 0));
        } catch (Exception unused) {
        }
        this.f51702a.m55083vf(m55160a(), jSONObject.optString("__callback_id"), jSONObject2);
        return true;
    }

    /* JADX INFO: renamed from: i */
    private boolean m55155i(JSONObject jSONObject) {
        if (!m55158vf(jSONObject, "popWebview")) {
            return false;
        }
        InterfaceC9139dt interfaceC9139dtMo42899vf = this.f51703vf.mo42899vf();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("error_code", Integer.valueOf(interfaceC9139dtMo42899vf == null ? 1 : 0));
            jSONObject2.putOpt("result", Boolean.valueOf(interfaceC9139dtMo42899vf != null));
        } catch (Exception unused) {
        }
        this.f51702a.m55083vf(m55160a(), jSONObject.optString("__callback_id"), jSONObject2);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m55158vf(JSONObject jSONObject, String str) {
        return jSONObject.optString("func").equals(str);
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m55152a(JSONObject jSONObject, String str) {
        if (m55158vf(jSONObject, str)) {
            return jSONObject.optJSONObject("params");
        }
        return null;
    }
}
