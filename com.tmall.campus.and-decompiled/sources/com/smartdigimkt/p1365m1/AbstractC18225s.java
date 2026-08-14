package com.smartdigimkt.p1365m1;

import android.text.TextUtils;
import android.util.Log;
import com.smartdigimkt.p1300c.AbstractC17571i;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1390q1.C18492d;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19080z;
import java.io.File;
import java.io.FileOutputStream;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.m1.s */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18225s {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f67666a = 0;

    /* JADX INFO: renamed from: a */
    public static String m77289a(AbstractC18074c abstractC18074c, C18016a c18016a) {
        String string;
        string = "";
        if (!TextUtils.isEmpty(abstractC18074c.f66740B)) {
            if (C18492d.m77479a().m77480b() && !TextUtils.isEmpty(abstractC18074c.f66768b0) && !AbstractC19080z.m77995e(abstractC18074c, c18016a) && abstractC18074c.m77085j()) {
                C18492d c18492dM77479a = C18492d.m77479a();
                AbstractC19029h.m77918a(c18016a, abstractC18074c, c18492dM77479a.m77480b() ? c18492dM77479a.f68339a.getOmsdkVersion() : "", "1", "1", "can not inject omsdk js into offer_url");
            }
            return abstractC18074c.f66740B;
        }
        if (TextUtils.isEmpty(abstractC18074c.f66739A)) {
            return "";
        }
        C18479n c18479nM77464a = C18479n.m77464a();
        c18479nM77464a.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(c18016a.f66593f);
        sb.append("_");
        File file = new File(new File(c18479nM77464a.f68313b, "sdm_internal_html_resouce"), AbstractC17571i.m76523a(sb, abstractC18074c.f66765a, ".html"));
        FileOutputStream fileOutputStream = null;
        if (!file.exists()) {
            file = null;
        }
        if (file != null) {
            Log.e("s", "loadMraidResource: html exists: " + file.toURI().toString());
            return file.toURI().toString();
        }
        Log.e("s", "loadMraidResource: html no exists: ");
        String strInjectScriptContentIntoHtml = abstractC18074c.f66739A;
        C18492d c18492dM77479a2 = C18492d.m77479a();
        if (c18492dM77479a2.m77480b() && !AbstractC19080z.m77995e(abstractC18074c, c18016a) && abstractC18074c.m77085j()) {
            strInjectScriptContentIntoHtml = c18492dM77479a2.f68339a.injectScriptContentIntoHtml(strInjectScriptContentIntoHtml, abstractC18074c, c18016a);
        }
        C18479n c18479nM77464a2 = C18479n.m77464a();
        c18479nM77464a2.getClass();
        File file2 = new File(c18479nM77464a2.f68313b, "sdm_internal_html_resouce");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c18016a.f66593f);
        sb2.append("_");
        File file3 = new File(file2, AbstractC17571i.m76523a(sb2, abstractC18074c.f66765a, ".html"));
        try {
            try {
                byte[] bytes = strInjectScriptContentIntoHtml.getBytes(SymbolExpUtil.CHARSET_UTF8);
                FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                try {
                    fileOutputStream2.write(bytes, 0, bytes.length);
                    string = file3.toURI().toString();
                    fileOutputStream2.close();
                } catch (Throwable unused) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream == null) {
                        return "";
                    }
                    fileOutputStream.close();
                }
            } catch (Throwable unused2) {
                return string;
            }
        } catch (Throwable unused3) {
        }
        return string;
    }
}
