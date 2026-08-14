package com.kwad.sdk.core.webview.p1134b;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.baidu.mobads.sdk.internal.C5750cb;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.p1134b.p1135a.C15232b;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15236a;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15237b;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15238c;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.crash.utils.C15326h;
import com.kwad.sdk.p1152h.p1153a.C15351b;
import com.kwad.sdk.utils.C15637y;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15233b {
    private static final Map<String, C15232b> bcJ = new ConcurrentHashMap();
    private static final Map<String, String> bcK = new ConcurrentHashMap();

    @Nullable
    /* JADX INFO: renamed from: a */
    public static WebResourceResponse m69536a(Context context, String str, C15351b c15351b, C15237b.a aVar, boolean z) throws Throwable {
        C15232b c15232bM69538a;
        try {
            c15232bM69538a = m69538a(context, c15351b, str, aVar);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            aVar.msg = "获取配置文件失败 崩溃" + Log.getStackTraceString(e);
            c15232bM69538a = null;
        }
        if (c15232bM69538a == null) {
            m69540a(z, aVar.msg);
            if (TextUtils.isEmpty(aVar.msg)) {
                aVar.msg = "获取配置文件失败";
            }
            return null;
        }
        if (TextUtils.isEmpty(c15232bM69538a.bcR)) {
            m69540a(z, "getResource [" + str + "] getFilePath from url fail");
            aVar.msg = "getFilePath from url fail";
            return null;
        }
        if (!C15238c.m69571fU(c15232bM69538a.bcN)) {
            m69540a(z, "mimetype为: " + c15232bM69538a.bcN + "不在拦截范围的文件");
            aVar.msg = "mimetype为: " + c15232bM69538a.bcN + "不在拦截范围的文件";
            return null;
        }
        BufferedInputStream bufferedInputStreamM71472hF = C15637y.m71472hF(c15232bM69538a.bcR);
        if (bufferedInputStreamM71472hF == null) {
            m69540a(z, "getResource [" + str + "] inputStream is null");
            StringBuilder sb = new StringBuilder("inputStream is null,本地加载路径：");
            sb.append(c15232bM69538a.bcR);
            aVar.msg = sb.toString();
            return null;
        }
        return m69537a(bufferedInputStreamM71472hF, c15232bM69538a);
    }

    /* JADX INFO: renamed from: a */
    private static void m69540a(boolean z, String str) {
        if (z) {
            return;
        }
        C14994c.m68247d("HybridResourceManager", str);
    }

    /* JADX INFO: renamed from: a */
    private static WebResourceResponse m69537a(InputStream inputStream, C15232b c15232b) {
        String str = c15232b.bcN;
        HashMap map = new HashMap();
        map.put("Access-Control-Allow-Origin", c15232b.bcQ.bcL);
        map.put("Access-Control-Allow-Credentials", "true");
        map.put("Timing-Allow-Origin", c15232b.bcQ.bcM);
        map.put("content-type", str);
        map.put("Date", c15232b.bcQ.bcO);
        map.put("union-cache ", "1");
        return new WebResourceResponse(c15232b.bcN, "", c15232b.status, C5750cb.f21390k, map, inputStream);
    }

    /* JADX INFO: renamed from: a */
    private static C15232b m69538a(Context context, C15351b c15351b, String str, C15237b.a aVar) throws Throwable {
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream = null;
        try {
            String strM69544fN = m69544fN(c15351b.bgG);
            C15232b c15232bM69543fM = !TextUtils.isEmpty(strM69544fN) ? m69543fM(m69541af(strM69544fN, str)) : null;
            if (c15232bM69543fM != null) {
                C15320b.closeQuietly((Closeable) null);
                C15320b.closeQuietly((Closeable) null);
                return c15232bM69543fM;
            }
            String strM69550N = C15236a.m69550N(context, c15351b.bgH);
            if (strM69550N == null) {
                aVar.msg = "获取配置文件失败 offlinepackage 为空";
                C15320b.closeQuietly((Closeable) null);
                C15320b.closeQuietly((Closeable) null);
                return null;
            }
            File file = new File(strM69550N);
            if (!file.exists()) {
                aVar.msg = "获取配置文件失败 下载文件路径不存在 " + strM69550N;
                C15320b.closeQuietly((Closeable) null);
                C15320b.closeQuietly((Closeable) null);
                return null;
            }
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                inputStreamReader = new InputStreamReader(fileInputStream2);
                try {
                    String strM69882b = C15326h.m69882b(inputStreamReader);
                    if (TextUtils.isEmpty(strM69882b)) {
                        aVar.msg = "获取配置文件失败 mainfest文件不存在";
                        C15320b.closeQuietly(fileInputStream2);
                        C15320b.closeQuietly(inputStreamReader);
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject(strM69882b);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        C15232b c15232b = new C15232b();
                        c15232b.parseJson(jSONObject2);
                        String host = Uri.parse("https://" + next).getHost();
                        c15232b.bcS = host;
                        c15232b.bcR = C15236a.m69549M(context, c15351b.bgH) + "/" + next;
                        if (TextUtils.isEmpty(c15232b.bcN)) {
                            c15232b.bcN = URLConnection.getFileNameMap().getContentTypeFor(c15232b.bcR);
                        }
                        m69539a(next, c15232b);
                        strM69544fN = host;
                    }
                    m69542ag(c15351b.bgG, strM69544fN);
                    C15232b c15232bM69543fM2 = m69543fM(m69541af(strM69544fN, str));
                    C15320b.closeQuietly(fileInputStream2);
                    C15320b.closeQuietly(inputStreamReader);
                    return c15232bM69543fM2;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    C15320b.closeQuietly(fileInputStream);
                    C15320b.closeQuietly(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamReader = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m69539a(String str, C15232b c15232b) {
        bcJ.put(String.valueOf(str.hashCode()), c15232b);
    }

    /* JADX INFO: renamed from: fM */
    private static C15232b m69543fM(String str) {
        return bcJ.get(String.valueOf(str.hashCode()));
    }

    /* JADX INFO: renamed from: af */
    private static String m69541af(String str, String str2) {
        return str + Uri.parse(str2).getPath();
    }

    /* JADX INFO: renamed from: ag */
    private static void m69542ag(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        bcK.put(str, str2);
    }

    /* JADX INFO: renamed from: fN */
    private static String m69544fN(String str) {
        return bcK.get(str);
    }
}
