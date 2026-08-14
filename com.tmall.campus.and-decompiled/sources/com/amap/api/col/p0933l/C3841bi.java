package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.bi */
/* JADX INFO: compiled from: UpdateItem.java */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC3998hf(m4882a = "update_item", m4883b = true)
public class C3841bi extends C3844bl {

    /* JADX INFO: renamed from: n */
    public String f6049n = "";

    /* JADX INFO: renamed from: o */
    public Context f6050o;

    public C3841bi() {
    }

    public C3841bi(OfflineMapCity offlineMapCity, Context context) {
        this.f6050o = context;
        this.f6058a = offlineMapCity.getCity();
        this.f6060c = offlineMapCity.getAdcode();
        this.f6059b = offlineMapCity.getUrl();
        this.f6064g = offlineMapCity.getSize();
        this.f6062e = offlineMapCity.getVersion();
        this.f6068k = offlineMapCity.getCode();
        this.f6066i = 0;
        this.f6069l = offlineMapCity.getState();
        this.f6067j = offlineMapCity.getcompleteCode();
        this.f6070m = offlineMapCity.getPinyin();
        m3542i();
    }

    public C3841bi(OfflineMapProvince offlineMapProvince, Context context) {
        this.f6050o = context;
        this.f6058a = offlineMapProvince.getProvinceName();
        this.f6060c = offlineMapProvince.getProvinceCode();
        this.f6059b = offlineMapProvince.getUrl();
        this.f6064g = offlineMapProvince.getSize();
        this.f6062e = offlineMapProvince.getVersion();
        this.f6066i = 1;
        this.f6069l = offlineMapProvince.getState();
        this.f6067j = offlineMapProvince.getcompleteCode();
        this.f6070m = offlineMapProvince.getPinyin();
        m3542i();
    }

    /* JADX INFO: renamed from: i */
    public final void m3542i() {
        this.f6061d = C3908dx.m3980c(this.f6050o) + this.f6070m + ".zip.tmp";
    }

    /* JADX INFO: renamed from: a */
    public final String m3538a() {
        return this.f6049n;
    }

    /* JADX INFO: renamed from: a */
    public final void m3539a(String str) {
        this.f6049n = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m3541b(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                if ("".equals(str) || (jSONObject = new JSONObject(str).getJSONObject(FileSchemeHandler.SCHEME)) == null) {
                    return;
                }
                this.f6058a = jSONObject.optString("title");
                this.f6060c = jSONObject.optString("code");
                this.f6059b = jSONObject.optString("url");
                this.f6061d = jSONObject.optString("fileName");
                this.f6063f = jSONObject.optLong("lLocalLength");
                this.f6064g = jSONObject.optLong("lRemoteLength");
                this.f6069l = jSONObject.optInt("mState");
                this.f6062e = jSONObject.optString("version");
                this.f6065h = jSONObject.optString("localPath");
                this.f6049n = jSONObject.optString("vMapFileNames");
                this.f6066i = jSONObject.optInt("isSheng");
                this.f6067j = jSONObject.optInt("mCompleteCode");
                this.f6068k = jSONObject.optString("mCityCode");
                String strM3537a = m3537a(jSONObject, "pinyin");
                this.f6070m = strM3537a;
                if ("".equals(strM3537a)) {
                    String str2 = this.f6059b;
                    String strSubstring = str2.substring(str2.lastIndexOf("/") + 1);
                    this.f6070m = strSubstring.substring(0, strSubstring.lastIndexOf("."));
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "UpdateItem", "readFileToJSONObject");
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3540b() {
        OutputStreamWriter outputStreamWriter;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("title", this.f6058a);
            jSONObject2.put("code", this.f6060c);
            jSONObject2.put("url", this.f6059b);
            jSONObject2.put("fileName", this.f6061d);
            jSONObject2.put("lLocalLength", this.f6063f);
            jSONObject2.put("lRemoteLength", this.f6064g);
            jSONObject2.put("mState", this.f6069l);
            jSONObject2.put("version", this.f6062e);
            jSONObject2.put("localPath", this.f6065h);
            String str = this.f6049n;
            if (str != null) {
                jSONObject2.put("vMapFileNames", str);
            }
            jSONObject2.put("isSheng", this.f6066i);
            jSONObject2.put("mCompleteCode", this.f6067j);
            jSONObject2.put("mCityCode", this.f6068k);
            jSONObject2.put("pinyin", this.f6070m);
            jSONObject.put(FileSchemeHandler.SCHEME, jSONObject2);
            File file = new File(this.f6061d + ".dt");
            file.delete();
            OutputStreamWriter outputStreamWriter2 = null;
            try {
                try {
                    outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file, true), SymbolExpUtil.CHARSET_UTF8);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                outputStreamWriter.write(jSONObject.toString());
                try {
                    outputStreamWriter.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (IOException e3) {
                e = e3;
                outputStreamWriter2 = outputStreamWriter;
                C3987gv.m4789b(e, "UpdateItem", "saveJSONObjectToFile");
                e.printStackTrace();
                if (outputStreamWriter2 != null) {
                    try {
                        outputStreamWriter2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                outputStreamWriter2 = outputStreamWriter;
                if (outputStreamWriter2 != null) {
                    try {
                        outputStreamWriter2.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            C3987gv.m4789b(th3, "UpdateItem", "saveJSONObjectToFile parseJson");
            th3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m3537a(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject == null || !jSONObject.has(str) || "[]".equals(jSONObject.getString(str))) {
            return "";
        }
        return jSONObject.optString(str).trim();
    }
}
