package com.byazt.njz;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.ajc.C6988dt;
import com.byazt.ajc.C6993w;
import com.byazt.gvs.C8077a;
import com.byazt.nmf.C9185t;
import com.byazt.nmf.C9186vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p546nm.AbstractC9166vf;
import com.byazt.p546nm.C9164i;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import mtopsdk.network.impl.ResponseProtocolType;
import mtopsdk.network.util.Constants;
import org.json.HTTP;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.njz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1312, 16})
public final class C9150vf {

    /* JADX INFO: renamed from: a */
    public static final Handler f40560a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: vf */
    public static final Charset f40561vf = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: vf */
    public static void m42938vf(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42939vf(RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            try {
                randomAccessFile.getFD().sync();
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42941vf(String str) {
        if (str != null) {
            return str.startsWith("http://") || str.startsWith("https://");
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static int m42931vf(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m42933vf(int i, int i2) {
        String strM42923a = m42923a(i, i2);
        if (strM42923a == null) {
            return null;
        }
        return "bytes=" + strM42923a;
    }

    /* JADX INFO: renamed from: a */
    public static String m42923a(int i, int i2) {
        if (i >= 0 && i2 > 0) {
            return i + "-" + i2;
        }
        if (i > 0) {
            return i + "-";
        }
        if (i >= 0 || i2 <= 0) {
            return null;
        }
        return "-" + i2;
    }

    /* JADX INFO: renamed from: vf */
    public static List<String> m42937vf(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (m42941vf(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public static int m42929vf() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 1);
    }

    /* JADX INFO: renamed from: com.byazt.njz.vf$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 1312, 47})
    public static class AnonymousClass1 implements FilenameFilter {

        /* JADX INFO: renamed from: vf */
        public Pattern f40562vf = Pattern.compile("^cpu[0-9]+$");

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.f40562vf.matcher(str).matches();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m42930vf(AbstractC9166vf abstractC9166vf) {
        int iLastIndexOf;
        if (abstractC9166vf == null) {
            return -1;
        }
        if (abstractC9166vf.mo43091vf() == 200) {
            return m42931vf(abstractC9166vf.mo43093vf(Constants.Protocol.CONTENT_LENGTH, null), -1);
        }
        if (abstractC9166vf.mo43091vf() == 206) {
            String strMo43093vf = abstractC9166vf.mo43093vf("Content-Range", null);
            if (!TextUtils.isEmpty(strMo43093vf) && (iLastIndexOf = strMo43093vf.lastIndexOf("/")) >= 0 && iLastIndexOf < strMo43093vf.length() - 1) {
                return m42931vf(strMo43093vf.substring(iLastIndexOf + 1), -1);
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public static String m42934vf(AbstractC9166vf abstractC9166vf, boolean z, boolean z2) {
        String strMo43093vf;
        if (abstractC9166vf == null) {
            if (C6988dt.f28328i) {
                C8826qa.m41125dt("TAG_PROXY_Response", "response null");
            }
            return "response null";
        }
        if (!abstractC9166vf.mo43087a()) {
            if (C6988dt.f28328i) {
                C8826qa.m41125dt("TAG_PROXY_Response", "response code: " + abstractC9166vf.mo43091vf());
            }
            return "response code: " + abstractC9166vf.mo43091vf();
        }
        String strMo43093vf2 = abstractC9166vf.mo43093vf("Content-Type", null);
        if (!m42928a(strMo43093vf2)) {
            if (C6988dt.f28328i) {
                C8826qa.m41125dt("TAG_PROXY_Response", "Content-Type: " + strMo43093vf2);
            }
            return "Content-Type: " + strMo43093vf2;
        }
        int iM42930vf = m42930vf(abstractC9166vf);
        if (iM42930vf <= 0) {
            if (C6988dt.f28328i) {
                C8826qa.m41125dt("TAG_PROXY_Response", "Content-Length: " + iM42930vf);
            }
            return "Content-Length: " + iM42930vf;
        }
        if (z && ((strMo43093vf = abstractC9166vf.mo43093vf("Accept-Ranges", null)) == null || !strMo43093vf.contains("bytes"))) {
            if (C6988dt.f28328i) {
                C8826qa.m41125dt("TAG_PROXY_Response", "Accept-Ranges: " + strMo43093vf);
            }
            return "Accept-Ranges: " + strMo43093vf;
        }
        if (!z2 || abstractC9166vf.mo43088dt() != null) {
            return null;
        }
        if (C6988dt.f28328i) {
            C8826qa.m41125dt("TAG_PROXY_Response", "response body null");
        }
        return "response body null";
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42928a(String str) {
        if (str != null) {
            return str.startsWith("video/") || "application/octet-stream".equals(str) || "binary/octet-stream".equals(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42927a() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    /* JADX INFO: renamed from: vf */
    public static void m42940vf(Runnable runnable) {
        if (runnable != null) {
            if (m42927a()) {
                ((InterfaceC9804fj) C9619dt.getService("thread_service")).executeFastTask(runnable);
                C8077a c8077a = C6988dt.f28331vf;
            } else {
                runnable.run();
                C8077a c8077a2 = C6988dt.f28331vf;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42926a(Runnable runnable) {
        if (runnable != null) {
            if (m42927a()) {
                runnable.run();
            } else {
                f40560a.post(runnable);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static List<C6993w.a> m42935vf(List<C6993w.a> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        if (C6988dt.f28328i) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C6993w.a aVar = list.get(i);
                if (aVar != null) {
                    C8826qa.m41136vf("TAG_PROXY_PRE_FILTER", aVar.f28382vf + ResponseProtocolType.COMMENT + aVar.f28382vf);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (C6993w.a aVar2 : list) {
            if ("Host".equals(aVar2.f28382vf) || "Keep-Alive".equals(aVar2.f28382vf) || "Connection".equals(aVar2.f28382vf) || "Proxy-Connection".equals(aVar2.f28382vf)) {
                arrayList.add(aVar2);
            }
        }
        list.removeAll(arrayList);
        if (C6988dt.f28328i) {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C6993w.a aVar3 = list.get(i2);
                if (aVar3 != null) {
                    C8826qa.m41136vf("TAG_PROXY_POST_FILTER", aVar3.f28382vf + ResponseProtocolType.COMMENT + aVar3.f28381a);
                }
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: vf */
    public static List<C6993w.a> m42936vf(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            try {
                Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : setEntrySet) {
                    arrayList.add(new C6993w.a(entry.getKey(), entry.getValue()));
                }
                return arrayList;
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static C9186vf m42932vf(AbstractC9166vf abstractC9166vf, C9185t c9185t, String str, int i) {
        String strM42925a;
        String str2;
        String string;
        C9186vf c9186vfQuery = c9185t.query(str, i);
        if (c9186vfQuery != null) {
            return c9186vfQuery;
        }
        int iM42930vf = m42930vf(abstractC9166vf);
        String strMo43093vf = abstractC9166vf.mo43093vf("Content-Type", null);
        if (iM42930vf <= 0 || TextUtils.isEmpty(strMo43093vf)) {
            return c9186vfQuery;
        }
        C9164i c9164iM43089i = abstractC9166vf.m43089i();
        if (c9164iM43089i == null) {
            strM42925a = "";
            str2 = strM42925a;
        } else {
            str2 = c9164iM43089i.f40657a;
            strM42925a = m42925a(c9164iM43089i.f40659i);
        }
        String strM42924a = m42924a(abstractC9166vf.mo43090t());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestUrl", str2);
            jSONObject.put("requestHeaders", strM42925a);
            jSONObject.put("responseHeaders", strM42924a);
            string = jSONObject.toString();
        } catch (Throwable unused) {
            string = "";
        }
        C9186vf c9186vf = new C9186vf(str, strMo43093vf, iM42930vf, i, string);
        c9185t.insert(c9186vf);
        return c9186vf;
    }

    /* JADX INFO: renamed from: a */
    public static String m42924a(List<C6993w.a> list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C6993w.a aVar = list.get(i);
            if (aVar != null) {
                sb.append(aVar.f28382vf);
                sb.append(ResponseProtocolType.COMMENT);
                sb.append(aVar.f28381a);
                sb.append(HTTP.CRLF);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m42925a(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append((Object) entry.getKey());
            sb.append(ResponseProtocolType.COMMENT);
            sb.append((Object) entry.getValue());
            sb.append(HTTP.CRLF);
        }
        return sb.toString();
    }
}
