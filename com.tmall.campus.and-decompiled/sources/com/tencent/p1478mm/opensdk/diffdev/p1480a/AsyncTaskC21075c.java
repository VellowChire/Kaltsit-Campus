package com.tencent.p1478mm.opensdk.diffdev.p1480a;

import android.os.AsyncTask;
import com.tencent.p1478mm.opensdk.channel.p1479a.C21072a;
import com.tencent.p1478mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.p1478mm.opensdk.diffdev.OAuthListener;
import com.tencent.p1478mm.opensdk.utils.Log;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.tencent.mm.opensdk.diffdev.a.c */
/* JADX INFO: loaded from: classes7.dex */
class AsyncTaskC21075c extends AsyncTask<Void, Void, a> {

    /* JADX INFO: renamed from: a */
    private String f71376a;

    /* JADX INFO: renamed from: b */
    private String f71377b;

    /* JADX INFO: renamed from: c */
    private OAuthListener f71378c;

    /* JADX INFO: renamed from: d */
    private int f71379d;

    /* JADX INFO: renamed from: com.tencent.mm.opensdk.diffdev.a.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public OAuthErrCode f71380a;

        /* JADX INFO: renamed from: b */
        public String f71381b;

        /* JADX INFO: renamed from: c */
        public int f71382c;
    }

    public AsyncTaskC21075c(String str, OAuthListener oAuthListener) {
        this.f71376a = str;
        this.f71378c = oAuthListener;
        this.f71377b = String.format("https://long.open.weixin.qq.com/connect/l/qrconnect?f=json&uuid=%s", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d5 A[Catch: Exception -> 0x00ca, TryCatch #1 {Exception -> 0x00ca, blocks: (B:20:0x008d, B:22:0x009e, B:26:0x00b8, B:28:0x00bc, B:31:0x00cc, B:35:0x00d7, B:32:0x00cf, B:33:0x00d2, B:34:0x00d5), top: B:66:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0165 A[SYNTHETIC] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a doInBackground(Void[] voidArr) throws Throwable {
        a aVar;
        OAuthErrCode oAuthErrCode;
        String str;
        OAuthErrCode oAuthErrCode2;
        OAuthErrCode oAuthErrCode3;
        String str2;
        JSONObject jSONObject;
        int i;
        OAuthErrCode oAuthErrCode4;
        Thread.currentThread().setName("OpenSdkNoopingTask");
        String str3 = this.f71376a;
        if (str3 != null && str3.length() != 0) {
            Log.m78640i("MicroMsg.SDK.NoopingTask", "doInBackground start " + isCancelled());
            while (!isCancelled()) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f71377b);
                if (this.f71379d == 0) {
                    str = "";
                } else {
                    str = "&last=" + this.f71379d;
                }
                sb.append(str);
                String string = sb.toString();
                long jCurrentTimeMillis = System.currentTimeMillis();
                byte[] bArrM78630a = C21072a.m78630a(string, 60000);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                aVar = new a();
                Log.m78638d("MicroMsg.SDK.NoopingResult", "star parse NoopingResult");
                if (bArrM78630a != null && bArrM78630a.length != 0) {
                    try {
                    } catch (Exception e) {
                        str2 = String.format("parse fail, build String fail, ex = %s", e.getMessage());
                    }
                    try {
                        jSONObject = new JSONObject(new String(bArrM78630a, SymbolExpUtil.CHARSET_UTF8));
                        int i2 = jSONObject.getInt("wx_errcode");
                        aVar.f71382c = i2;
                        Log.m78638d("MicroMsg.SDK.NoopingResult", String.format("nooping uuidStatusCode = %d", Integer.valueOf(i2)));
                        i = aVar.f71382c;
                    } catch (Exception e2) {
                        str2 = String.format("parse json fail, ex = %s", e2.getMessage());
                        Log.m78639e("MicroMsg.SDK.NoopingResult", str2);
                        oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_NormalErr;
                        aVar.f71380a = oAuthErrCode2;
                    }
                    if (i == 408) {
                        oAuthErrCode4 = OAuthErrCode.WechatAuth_Err_OK;
                        aVar.f71380a = oAuthErrCode4;
                        Log.m78638d("MicroMsg.SDK.NoopingTask", String.format("nooping, url = %s, errCode = %s, uuidStatusCode = %d, time consumed = %d(ms)", string, aVar.f71380a.toString(), Integer.valueOf(aVar.f71382c), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis)));
                        oAuthErrCode3 = aVar.f71380a;
                        if (oAuthErrCode3 != OAuthErrCode.WechatAuth_Err_OK) {
                            int i3 = aVar.f71382c;
                            this.f71379d = i3;
                            if (i3 == EnumC21076d.UUID_SCANED.m78637a()) {
                                this.f71378c.onQrcodeScanned();
                            } else if (aVar.f71382c != EnumC21076d.UUID_KEEP_CONNECT.m78637a() && aVar.f71382c == EnumC21076d.UUID_CONFIRM.m78637a()) {
                                String str4 = aVar.f71381b;
                                if (str4 == null || str4.length() == 0) {
                                    Log.m78639e("MicroMsg.SDK.NoopingTask", "nooping fail, confirm with an empty code!!!");
                                }
                            }
                        } else {
                            Log.m78639e("MicroMsg.SDK.NoopingTask", String.format("nooping fail, errCode = %s, uuidStatusCode = %d", oAuthErrCode3.toString(), Integer.valueOf(aVar.f71382c)));
                        }
                    } else if (i != 500) {
                        switch (i) {
                            case 402:
                                oAuthErrCode4 = OAuthErrCode.WechatAuth_Err_Timeout;
                                aVar.f71380a = oAuthErrCode4;
                                break;
                            case 403:
                                oAuthErrCode4 = OAuthErrCode.WechatAuth_Err_Cancel;
                                aVar.f71380a = oAuthErrCode4;
                                break;
                            case 404:
                                break;
                            case 405:
                                aVar.f71380a = OAuthErrCode.WechatAuth_Err_OK;
                                aVar.f71381b = jSONObject.getString("wx_code");
                                break;
                            default:
                                oAuthErrCode4 = OAuthErrCode.WechatAuth_Err_NormalErr;
                                aVar.f71380a = oAuthErrCode4;
                                break;
                        }
                        Log.m78638d("MicroMsg.SDK.NoopingTask", String.format("nooping, url = %s, errCode = %s, uuidStatusCode = %d, time consumed = %d(ms)", string, aVar.f71380a.toString(), Integer.valueOf(aVar.f71382c), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis)));
                        oAuthErrCode3 = aVar.f71380a;
                        if (oAuthErrCode3 != OAuthErrCode.WechatAuth_Err_OK) {
                        }
                    } else {
                        oAuthErrCode4 = OAuthErrCode.WechatAuth_Err_NormalErr;
                        aVar.f71380a = oAuthErrCode4;
                        Log.m78638d("MicroMsg.SDK.NoopingTask", String.format("nooping, url = %s, errCode = %s, uuidStatusCode = %d, time consumed = %d(ms)", string, aVar.f71380a.toString(), Integer.valueOf(aVar.f71382c), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis)));
                        oAuthErrCode3 = aVar.f71380a;
                        if (oAuthErrCode3 != OAuthErrCode.WechatAuth_Err_OK) {
                        }
                    }
                    return aVar;
                }
                Log.m78639e("MicroMsg.SDK.NoopingResult", "parse fail, buf is null");
                oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_NetworkErr;
                aVar.f71380a = oAuthErrCode2;
                Log.m78638d("MicroMsg.SDK.NoopingTask", String.format("nooping, url = %s, errCode = %s, uuidStatusCode = %d, time consumed = %d(ms)", string, aVar.f71380a.toString(), Integer.valueOf(aVar.f71382c), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis)));
                oAuthErrCode3 = aVar.f71380a;
                if (oAuthErrCode3 != OAuthErrCode.WechatAuth_Err_OK) {
                }
                return aVar;
            }
            Log.m78640i("MicroMsg.SDK.NoopingTask", "IDiffDevOAuth.stopAuth / detach invoked");
            aVar = new a();
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_Auth_Stopped;
            aVar.f71380a = oAuthErrCode;
            return aVar;
        }
        Log.m78639e("MicroMsg.SDK.NoopingTask", "run fail, uuid is null");
        aVar = new a();
        oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
        aVar.f71380a = oAuthErrCode;
        return aVar;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(a aVar) {
        a aVar2 = aVar;
        this.f71378c.onAuthFinish(aVar2.f71380a, aVar2.f71381b);
    }
}
