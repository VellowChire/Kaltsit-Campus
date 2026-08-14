package com.byazt.p404hb;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.byazt.p397gs.C8054a;
import com.byazt.p397gs.C8055dt;
import com.byazt.p397gs.C8057vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8832w;
import com.byazt.p505ln.C8834y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p823zt.C11194fo;
import com.byazt.p823zt.C11196i;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hb.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 92, 63})
public class C8102a {

    /* JADX INFO: renamed from: vf */
    public static Object f35036vf = new Object();

    /* JADX INFO: renamed from: vf */
    public static void m36395vf() {
        C8104i.m36404a();
    }

    /* JADX INFO: renamed from: a */
    public static void m36382a() {
        try {
            C8109y.m36465dt();
            File fileM36406mj = C8104i.m36406mj();
            if (fileM36406mj == null || !fileM36406mj.exists()) {
                return;
            }
            if (fileM36406mj.getParentFile() != null) {
                C8834y.m41185t(fileM36406mj.getParentFile());
            } else {
                C8834y.m41185t(fileM36406mj);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m36389t() {
        return C8108w.m36454t();
    }

    /* JADX INFO: renamed from: vf */
    public static void m36397vf(C8055dt c8055dt) {
        C8105mj.m36419vf().m36428vf(c8055dt, c8055dt.f34784w);
    }

    /* JADX INFO: renamed from: vf */
    public static Set<C8054a> m36394vf(String str, boolean z) {
        final Set<C8054a> setM36425a = C8105mj.m36419vf().m36425a(str);
        if (setM36425a != null && setM36425a.size() > 0) {
            if (z) {
                C11196i.m54935vf(new AbstractRunnableC10183mj("updateTmplTime") { // from class: com.byazt.hb.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C8102a.m36383a((Set<C8054a>) setM36425a);
                    }
                }, 5);
            } else {
                m36383a(setM36425a);
            }
        }
        return setM36425a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m36383a(Set<C8054a> set) {
        try {
            for (C8054a c8054a : set) {
                c8054a.m36061vf(Long.valueOf(System.currentTimeMillis()));
                C8108w.m36455vf().m36460vf(c8054a, true);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C8054a m36392vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C8054a c8054aM36426vf = C8105mj.m36419vf().m36426vf(str);
        if (c8054aM36426vf != null) {
            c8054aM36426vf.m36061vf(Long.valueOf(System.currentTimeMillis()));
            m36396vf(c8054aM36426vf);
        }
        return c8054aM36426vf;
    }

    /* JADX INFO: renamed from: vf */
    private static void m36396vf(final C8054a c8054a) {
        C11196i.m54935vf(new AbstractRunnableC10183mj("updateTmplTime") { // from class: com.byazt.hb.a.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (C8102a.f35036vf) {
                    C8108w.m36455vf().m36460vf(c8054a, true);
                }
            }
        }, 10);
    }

    /* JADX INFO: renamed from: dt */
    public static C8057vf m36385dt() {
        return C8104i.m36404a().m36410i();
    }

    @Deprecated
    /* JADX INFO: renamed from: w */
    private static String m36401w() {
        C8057vf c8057vfM36385dt = m36385dt();
        if (c8057vfM36385dt == null) {
            return null;
        }
        return c8057vfM36385dt.m36081dt();
    }

    /* JADX INFO: renamed from: a */
    public static String m36381a(String str) {
        C8057vf c8057vf;
        C8057vf c8057vfM36385dt = m36385dt();
        if (c8057vfM36385dt == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            Map<String, C8057vf> mapM36086vf = c8057vfM36385dt.m36086vf();
            if (mapM36086vf == null || mapM36086vf.size() <= 0 || (c8057vf = mapM36086vf.get(str)) == null) {
                return null;
            }
            return c8057vf.m36081dt();
        }
        return m36401w();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m36388i() {
        return C8104i.m36404a().m36409dt();
    }

    /* JADX INFO: renamed from: vf */
    public static C8107vf m36393vf(String str, C11194fo.vf vfVar, String str2, String str3) {
        File fileM36386dt;
        C8107vf c8107vf = new C8107vf();
        if (TextUtils.isEmpty(str3)) {
            fileM36386dt = null;
        } else {
            fileM36386dt = m36380a(str3, str);
            if (fileM36386dt != null) {
                c8107vf.m36451vf(1);
            }
        }
        if (fileM36386dt == null && (fileM36386dt = m36387i(str)) != null) {
            c8107vf.m36451vf(3);
        }
        if (fileM36386dt == null && (fileM36386dt = m36386dt(str)) != null) {
            c8107vf.m36451vf(2);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (!m36399vf(str, str3)) {
                c8107vf.m36451vf(4);
            }
        } else if (!m36390t(str)) {
            c8107vf.m36451vf(6);
        }
        c8107vf.getType();
        if (fileM36386dt != null) {
            try {
                c8107vf.m36452vf(new WebResourceResponse(vfVar.getType(), SymbolExpUtil.CHARSET_UTF8, new FileInputStream(fileM36386dt)));
            } catch (Throwable th) {
                C8826qa.m41128t("TTDynamic", "get html WebResourceResponse error", th);
            }
        }
        return c8107vf;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m36399vf(String str, String str2) {
        C8057vf c8057vfM36385dt;
        C8057vf c8057vf;
        if (!m36388i() || (c8057vfM36385dt = m36385dt()) == null) {
            return false;
        }
        Map<String, C8057vf> mapM36086vf = c8057vfM36385dt.m36086vf();
        if (mapM36086vf.size() == 0 || (c8057vf = mapM36086vf.get(str2)) == null) {
            return false;
        }
        for (C8057vf.vf vfVar : c8057vf.getResources()) {
            if (vfVar != null && TextUtils.equals(str, vfVar.m36100vf())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    private static boolean m36390t(String str) {
        C8057vf c8057vfM36385dt;
        List<C8057vf.vf> resources;
        if (!m36388i() || (c8057vfM36385dt = m36385dt()) == null || (resources = c8057vfM36385dt.getResources()) == null) {
            return false;
        }
        for (C8057vf.vf vfVar : resources) {
            if (vfVar != null && TextUtils.equals(str, vfVar.m36100vf())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: dt */
    private static File m36386dt(String str) {
        if (!m36388i()) {
            return null;
        }
        for (C8057vf.vf vfVar : m36385dt().getResources()) {
            if (vfVar.m36100vf() != null && vfVar.m36100vf().equals(str)) {
                File file = new File(C8104i.m36406mj(), C8832w.m41168a(vfVar.m36100vf()));
                String strM41169vf = C8832w.m41169vf(file);
                if (vfVar.m36097a() == null || !vfVar.m36097a().equals(strM41169vf)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static File m36387i(String str) {
        List<Pair<String, String>> listM36092a;
        C8057vf.a aVarM36082i = m36385dt().m36082i();
        if (aVarM36082i == null || (listM36092a = aVarM36082i.m36092a()) == null || listM36092a.size() <= 0) {
            return null;
        }
        for (Pair<String, String> pair : listM36092a) {
            Object obj = pair.second;
            if (obj != null && ((String) obj).equals(str)) {
                return new File(C8104i.m36406mj(), (String) pair.first);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static File m36380a(String str, String str2) {
        C8057vf c8057vf;
        C8057vf c8057vfM36385dt = m36385dt();
        if (c8057vfM36385dt == null || !m36388i()) {
            return null;
        }
        Map<String, C8057vf> mapM36086vf = c8057vfM36385dt.m36086vf();
        if (mapM36086vf.size() == 0 || (c8057vf = mapM36086vf.get(str)) == null) {
            return null;
        }
        for (C8057vf.vf vfVar : c8057vf.getResources()) {
            if (vfVar.m36100vf() != null && vfVar.m36100vf().equals(str2)) {
                File file = new File(C8104i.m36406mj(), C8832w.m41168a(vfVar.m36100vf()));
                String strM41169vf = C8832w.m41169vf(file);
                if (vfVar.m36097a() == null || !vfVar.m36097a().equals(strM41169vf)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m36400vf(JSONObject jSONObject) {
        Object objOpt;
        return (jSONObject == null || (objOpt = jSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(objOpt.toString())) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m36384a(JSONObject jSONObject) {
        Object objOpt;
        return (jSONObject == null || (objOpt = jSONObject.opt("xTemplate")) == null || TextUtils.isEmpty(objOpt.toString())) ? false : true;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m36391t(JSONObject jSONObject) {
        Object objOpt;
        if (jSONObject == null) {
            return false;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject == null || (objOpt = jSONObjectOptJSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(objOpt.toString())) {
                        return false;
                    }
                }
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
