package com.byazt.hvi;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xml.C10776z;
import com.byazt.ydj.C10897w;
import com.bytedance.pangle.log.ZeusLogger;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.File;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hvi.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1279, 16})
public class C8172vf {

    /* JADX INFO: renamed from: a */
    public String f35626a;

    /* JADX INFO: renamed from: dt */
    public List<File> f35627dt;

    /* JADX INFO: renamed from: i */
    public File f35628i;

    /* JADX INFO: renamed from: mj */
    public String f35629mj;

    /* JADX INFO: renamed from: t */
    public JSONObject f35630t;

    /* JADX INFO: renamed from: vf */
    public String f35631vf;

    /* JADX INFO: renamed from: w */
    public JSONObject f35632w;

    /* JADX INFO: renamed from: vf */
    public static C8172vf m37018vf(JSONObject jSONObject, File file, List<File> list) {
        C8172vf c8172vf = new C8172vf();
        c8172vf.f35631vf = jSONObject.optString("version");
        c8172vf.f35626a = jSONObject.optString("package_name");
        c8172vf.f35630t = jSONObject.optJSONObject("adn_adapter_md5");
        c8172vf.f35629mj = jSONObject.optString("alias_package_name");
        c8172vf.f35627dt = list;
        c8172vf.f35628i = file;
        c8172vf.f35632w = jSONObject;
        return c8172vf;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m37026vf() {
        return m37019y() && m37017g();
    }

    /* JADX INFO: renamed from: y */
    private boolean m37019y() {
        JSONObject jSONObject;
        Map<String, JSONObject> mapM52851i = C10776z.m52844vf().m52851i();
        if (mapM52851i != null && mapM52851i.size() > 0 && (jSONObject = mapM52851i.get(this.f35626a)) != null && jSONObject.has("packageName") && TextUtils.equals(jSONObject.optString("packageName"), this.f35626a)) {
            ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPluginConfig check packageName success , packageName=" + this.f35626a);
            return true;
        }
        ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "DexPluginConfig check packageName fail, packageName=" + this.f35626a + ", packageManager=" + mapM52851i);
        return false;
    }

    /* JADX INFO: renamed from: g */
    private boolean m37017g() {
        JSONObject jSONObject;
        List<File> list = this.f35627dt;
        boolean z = false;
        if (list != null && list.size() != 0 && (jSONObject = this.f35630t) != null && jSONObject.length() != 0) {
            int size = this.f35627dt.size();
            int length = this.f35630t.length();
            for (File file : this.f35627dt) {
                String strM53194vf = C10897w.m53194vf(file);
                if (strM53194vf != null) {
                    strM53194vf = strM53194vf.toLowerCase();
                }
                String strM37025vf = m37025vf(file.getName());
                if (TextUtils.equals(strM37025vf, strM53194vf)) {
                    size--;
                    length--;
                } else {
                    ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "DexPluginConfig check md5 fail, packageName=" + this.f35626a + "downloadFileMd5=" + strM53194vf + " configMd5=" + strM37025vf);
                }
            }
            if (size == 0 && length == 0) {
                z = true;
            }
            StringBuilder sb = new StringBuilder("DexPluginConfig check md5 ");
            sb.append(z ? "success" : "fail");
            sb.append(", packageName=");
            sb.append(this.f35626a);
            sb.append(" fileSize=");
            sb.append(size);
            sb.append(" configFileSize=");
            sb.append(length);
            ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, sb.toString());
            return z;
        }
        StringBuilder sb2 = new StringBuilder("DexPluginConfig check md5 fail, packageName=");
        sb2.append(this.f35626a);
        sb2.append(" dexlist is ");
        sb2.append(this.f35627dt);
        sb2.append(" dexlist size is ");
        List<File> list2 = this.f35627dt;
        sb2.append(list2 == null ? -1 : list2.size());
        ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, sb2.toString());
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public String m37025vf(String str) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str) && (jSONObject = this.f35630t) != null && jSONObject.has(str)) {
            return this.f35630t.optString(str);
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public String m37020a() {
        return this.f35626a;
    }

    /* JADX INFO: renamed from: t */
    public int m37024t() {
        if (TextUtils.isEmpty(this.f35631vf)) {
            return -1;
        }
        String strReplace = this.f35631vf.replace(".", "");
        if (TextUtils.isEmpty(strReplace)) {
            return -1;
        }
        try {
            return Integer.valueOf(strReplace).intValue();
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: dt */
    public List<File> m37021dt() {
        return this.f35627dt;
    }

    /* JADX INFO: renamed from: i */
    public File m37022i() {
        return this.f35628i;
    }

    /* JADX INFO: renamed from: w */
    public JSONObject m37027w() {
        return this.f35632w;
    }

    /* JADX INFO: renamed from: mj */
    public String m37023mj() {
        return this.f35629mj;
    }

    public String toString() {
        return "DexPluginConfig{mVersion='" + this.f35631vf + DinamicTokenizer.TokenSQ + ", mPackageName='" + this.f35626a + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
