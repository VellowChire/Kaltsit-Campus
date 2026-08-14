package com.tencent.p1478mm.opensdk.diffdev.p1480a;

import android.os.AsyncTask;
import android.util.Base64;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.tencent.p1478mm.opensdk.channel.p1479a.C21072a;
import com.tencent.p1478mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.p1478mm.opensdk.diffdev.OAuthListener;
import com.tencent.p1478mm.opensdk.utils.Log;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.tencent.mm.opensdk.diffdev.a.b */
/* JADX INFO: loaded from: classes7.dex */
public class AsyncTaskC21074b extends AsyncTask<Void, Void, a> {

    /* JADX INFO: renamed from: a */
    private String f71364a;

    /* JADX INFO: renamed from: b */
    private String f71365b;

    /* JADX INFO: renamed from: c */
    private String f71366c;

    /* JADX INFO: renamed from: d */
    private String f71367d;

    /* JADX INFO: renamed from: e */
    private String f71368e;

    /* JADX INFO: renamed from: f */
    private OAuthListener f71369f;

    /* JADX INFO: renamed from: g */
    private AsyncTaskC21075c f71370g;

    /* JADX INFO: renamed from: com.tencent.mm.opensdk.diffdev.a.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public OAuthErrCode f71371a;

        /* JADX INFO: renamed from: b */
        public String f71372b;

        /* JADX INFO: renamed from: c */
        public String f71373c;

        /* JADX INFO: renamed from: d */
        public String f71374d;

        /* JADX INFO: renamed from: e */
        public byte[] f71375e;

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public static a m78636a(byte[] bArr) {
            OAuthErrCode oAuthErrCode;
            String str;
            a aVar = new a();
            if (bArr != null && bArr.length != 0) {
                try {
                } catch (Exception e) {
                    str = String.format("parse fail, build String fail, ex = %s", e.getMessage());
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr, SymbolExpUtil.CHARSET_UTF8));
                    int i = jSONObject.getInt("errcode");
                    if (i != 0) {
                        Log.m78639e("MicroMsg.SDK.GetQRCodeResult", String.format("resp errcode = %d", Integer.valueOf(i)));
                        aVar.f71371a = OAuthErrCode.WechatAuth_Err_NormalErr;
                        jSONObject.optString("errmsg");
                        return aVar;
                    }
                    String string = jSONObject.getJSONObject("qrcode").getString("qrcodebase64");
                    if (string != null && string.length() != 0) {
                        byte[] bArrDecode = Base64.decode(string, 0);
                        if (bArrDecode != null && bArrDecode.length != 0) {
                            aVar.f71371a = OAuthErrCode.WechatAuth_Err_OK;
                            aVar.f71375e = bArrDecode;
                            aVar.f71372b = jSONObject.getString(AlipayConstant.SSO_ALIPAY_UUID_KEY);
                            String string2 = jSONObject.getString("appname");
                            aVar.f71373c = string2;
                            Log.m78638d("MicroMsg.SDK.GetQRCodeResult", String.format("parse succ, save in memory, uuid = %s, appname = %s, imgBufLength = %d", aVar.f71372b, string2, Integer.valueOf(aVar.f71375e.length)));
                            return aVar;
                        }
                        Log.m78639e("MicroMsg.SDK.GetQRCodeResult", "parse fail, qrcodeBuf is null");
                        aVar.f71371a = OAuthErrCode.WechatAuth_Err_JsonDecodeErr;
                        return aVar;
                    }
                    Log.m78639e("MicroMsg.SDK.GetQRCodeResult", "parse fail, qrcodeBase64 is null");
                    aVar.f71371a = OAuthErrCode.WechatAuth_Err_JsonDecodeErr;
                    return aVar;
                } catch (Exception e2) {
                    str = String.format("parse json fail, ex = %s", e2.getMessage());
                    Log.m78639e("MicroMsg.SDK.GetQRCodeResult", str);
                    oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
                    aVar.f71371a = oAuthErrCode;
                    return aVar;
                }
            }
            Log.m78639e("MicroMsg.SDK.GetQRCodeResult", "parse fail, buf is null");
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_NetworkErr;
            aVar.f71371a = oAuthErrCode;
            return aVar;
        }
    }

    public AsyncTaskC21074b(String str, String str2, String str3, String str4, String str5, OAuthListener oAuthListener) {
        this.f71364a = str;
        this.f71365b = str2;
        this.f71366c = str3;
        this.f71367d = str4;
        this.f71368e = str5;
        this.f71369f = oAuthListener;
    }

    /* JADX INFO: renamed from: a */
    public boolean m78635a() {
        Log.m78640i("MicroMsg.SDK.GetQRCodeTask", "cancelTask");
        AsyncTaskC21075c asyncTaskC21075c = this.f71370g;
        return asyncTaskC21075c == null ? cancel(true) : asyncTaskC21075c.cancel(true);
    }

    @Override // android.os.AsyncTask
    public a doInBackground(Void[] voidArr) throws Throwable {
        Thread.currentThread().setName("OpenSdkGetQRCodeTask");
        Log.m78640i("MicroMsg.SDK.GetQRCodeTask", "doInBackground");
        String str = String.format("https://open.weixin.qq.com/connect/sdk/qrconnect?appid=%s&noncestr=%s&timestamp=%s&scope=%s&signature=%s", this.f71364a, this.f71366c, this.f71367d, this.f71365b, this.f71368e);
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrM78630a = C21072a.m78630a(str, 60000);
        Log.m78638d("MicroMsg.SDK.GetQRCodeTask", String.format("doInBackground, url = %s, time consumed = %d(ms)", str, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return a.m78636a(bArrM78630a);
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(a aVar) {
        a aVar2 = aVar;
        OAuthErrCode oAuthErrCode = aVar2.f71371a;
        if (oAuthErrCode != OAuthErrCode.WechatAuth_Err_OK) {
            Log.m78639e("MicroMsg.SDK.GetQRCodeTask", String.format("onPostExecute, get qrcode fail, OAuthErrCode = %s", oAuthErrCode));
            this.f71369f.onAuthFinish(aVar2.f71371a, null);
            return;
        }
        Log.m78638d("MicroMsg.SDK.GetQRCodeTask", "onPostExecute, get qrcode success imgBufSize = " + aVar2.f71375e.length);
        this.f71369f.onAuthGotQrcode(aVar2.f71374d, aVar2.f71375e);
        AsyncTaskC21075c asyncTaskC21075c = new AsyncTaskC21075c(aVar2.f71372b, this.f71369f);
        this.f71370g = asyncTaskC21075c;
        asyncTaskC21075c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }
}
