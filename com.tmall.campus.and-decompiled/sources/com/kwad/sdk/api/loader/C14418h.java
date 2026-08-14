package com.kwad.sdk.api.loader;

import android.text.TextUtils;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.kwad.sdk.api.core.TLSConnectionUtils;
import com.kwad.sdk.api.loader.C14408a;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.h */
/* JADX INFO: loaded from: classes5.dex */
class C14418h {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final InterfaceC14410ab aIe;
    private int currentNum;
    private String mCurrentUrl;
    private final String mUrl;

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.h$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo66466a(C14408a.b bVar);
    }

    public C14418h(InterfaceC14410ab interfaceC14410ab) {
        this.aIe = interfaceC14410ab;
        String strMo66439HM = interfaceC14410ab.mo66439HM();
        this.mUrl = strMo66439HM;
        this.mCurrentUrl = strMo66439HM;
    }

    /* JADX INFO: renamed from: a */
    public final void m66465a(a aVar) {
        HttpURLConnection httpURLConnection = null;
        try {
            Map<String, String> mapBuildHeader = buildHeader();
            String strM66464g = m66464g(mapBuildHeader);
            HttpURLConnection httpURLConnectionCreateUrlConnection = createUrlConnection(this.mCurrentUrl);
            setConnectionHeader(httpURLConnectionCreateUrlConnection, mapBuildHeader);
            httpURLConnectionCreateUrlConnection.connect();
            new DataOutputStream(httpURLConnectionCreateUrlConnection.getOutputStream()).write(strM66464g.getBytes());
            int responseCode = httpURLConnectionCreateUrlConnection.getResponseCode();
            if (responseCode == 200) {
                String strInputStream2String = inputStream2String(httpURLConnectionCreateUrlConnection.getInputStream());
                C14408a.b bVar = new C14408a.b();
                JSONObject jSONObject = new JSONObject(strInputStream2String);
                String strOptString = jSONObject.optString("data");
                if (!TextUtils.isEmpty(strOptString) && !"null".equals(strOptString)) {
                    jSONObject.put("data", new JSONObject(this.aIe.mo66440HN().getRD(strOptString)));
                }
                bVar.parseJson(jSONObject);
                aVar.mo66466a(bVar);
            } else if (responseCode / 100 == 3) {
                if (this.currentNum < 21) {
                    this.mCurrentUrl = httpURLConnectionCreateUrlConnection.getHeaderField("Location");
                    this.currentNum++;
                    m66465a(aVar);
                }
            } else {
                throw new RuntimeException("response code = " + responseCode);
            }
            try {
                httpURLConnectionCreateUrlConnection.disconnect();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            if (0 != 0) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception unused3) {
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception unused4) {
                }
            }
            throw th;
        }
    }

    private static String inputStream2String(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (IOException e) {
            e = e;
            byteArrayOutputStream = null;
        } catch (Throwable th) {
            th = th;
        }
        while (true) {
            try {
                try {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
            }
            th = th2;
            byteArrayOutputStream2 = byteArrayOutputStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                    throw th;
                } catch (IOException e6) {
                    e6.printStackTrace();
                    throw th;
                }
            }
            throw th;
        }
        String string = byteArrayOutputStream.toString();
        try {
            inputStream.close();
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        try {
            byteArrayOutputStream.close();
        } catch (IOException e8) {
            e8.printStackTrace();
        }
        return string;
    }

    private static void setConnectionHeader(HttpURLConnection httpURLConnection, Map<String, String> map) {
        if (map == null || httpURLConnection == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: g */
    private String m66464g(Map<String, String> map) {
        String strM66468bo = C14419i.m66468bo(this.aIe.getContext());
        if (TextUtils.isEmpty(strM66468bo)) {
            strM66468bo = this.aIe.mo66440HN().getSDKVersion();
        }
        int sDKVersionCode = this.aIe.mo66440HN().getSDKVersionCode();
        JSONObject appInfo = this.aIe.mo66440HN().getAppInfo();
        JSONObject deviceInfo = this.aIe.mo66440HN().getDeviceInfo();
        JSONObject networkInfo = this.aIe.mo66440HN().getNetworkInfo();
        JSONObject jSONObject = new JSONObject();
        C14424n.putValue(jSONObject, "sdkApiVersion", BuildConfig.VERSION_NAME);
        C14424n.putValue(jSONObject, "sdkApiVersionCode", BuildConfig.VERSION_CODE);
        C14424n.putValue(jSONObject, "sdkVersion", strM66468bo);
        C14424n.putValue(jSONObject, "SDKVersionCode", sDKVersionCode);
        C14424n.putValue(jSONObject, "sdkType", 1);
        C14424n.putValue(jSONObject, "appInfo", appInfo);
        C14424n.putValue(jSONObject, "deviceInfo", deviceInfo);
        C14424n.putValue(jSONObject, "networkInfo", networkInfo);
        C14424n.putValue(jSONObject, "sdkAbi", C14411ac.m66443Ex());
        String string = jSONObject.toString();
        this.aIe.mo66440HN().addHp(map);
        JSONObject jSONObject2 = new JSONObject();
        C14424n.putValue(jSONObject2, "version", BuildConfig.VERSION_NAME);
        C14424n.putValue(jSONObject2, "appId", appInfo.optString("appId"));
        C14424n.putValue(jSONObject2, "message", this.aIe.mo66440HN().getRM(string));
        this.aIe.mo66440HN().mo66293sR(this.mUrl, map, jSONObject2.toString());
        return jSONObject2.toString();
    }

    private static Map<String, String> buildHeader() {
        HashMap map = new HashMap();
        map.put("Accept-Language", "zh-CN");
        map.put("Connection", "keep-alive");
        map.put("Charset", "UTF-8");
        map.put("Content-Type", "application/json; charset=UTF-8");
        map.put(RequestParamsUtils.USER_AGENT_KEY, RequestParamsUtils.getUserAgent());
        return map;
    }

    private static HttpURLConnection createUrlConnection(String str) throws ProtocolException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        TLSConnectionUtils.wrapHttpURLConnection(httpURLConnection);
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(30000);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(true);
        return httpURLConnection;
    }
}
