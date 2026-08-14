package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.at */
/* JADX INFO: loaded from: classes5.dex */
public class C12916at {

    /* JADX INFO: renamed from: a */
    private JSONObject f54227a;

    /* JADX INFO: renamed from: b */
    private boolean f54228b;

    /* JADX INFO: renamed from: c */
    private boolean f54229c;

    public C12916at(Context context) {
        if (Engine.loadSuccess) {
            try {
                String strPqr = Engine.getInstance(context).pqr(Integer.valueOf(C12959ci.f54370h).intValue(), 0, 100, "");
                if (TextUtils.isEmpty(strPqr)) {
                    return;
                }
                this.f54227a = new JSONObject(strPqr);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58155a(String str) {
        JSONObject jSONObject = this.f54227a;
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public JSONArray m58159b(String str) {
        JSONObject jSONObject = this.f54227a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            if (TextUtils.isEmpty(string) || string.length() <= 3) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(string);
            HashSet hashSet = new HashSet();
            for (int i = 0; i < jSONArray.length(); i++) {
                hashSet.add(jSONArray.getString(i));
            }
            JSONArray jSONArray2 = new JSONArray();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                jSONArray2.put(it.next());
            }
            return jSONArray2;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public Set m58161c(String str) {
        JSONObject jSONObject = this.f54227a;
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString(str, null);
                if (!TextUtils.isEmpty(strOptString) && strOptString.length() > 3) {
                    HashSet hashSet = new HashSet();
                    JSONArray jSONArray = new JSONArray(strOptString);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        Integer numValueOf = Integer.valueOf((String) jSONArray.get(i), 16);
                        numValueOf.intValue();
                        hashSet.add(numValueOf);
                    }
                    return hashSet;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public Set m58156a(int i) {
        HashSet hashSet = new HashSet();
        if (i == 0) {
            hashSet.add("/preas/chi");
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public Set m58157a(Context context, String str, int i) {
        JSONObject jSONObject = this.f54227a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            Set setM58156a = m58156a(i);
            if (TextUtils.isEmpty(string) || string.length() <= 3) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(string);
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String strReplace = jSONArray.getString(i2).replaceAll(TextNode.PADDING_TEXT, "").replace("\n", "").replace("\t", "").replace("\u200b", "");
                boolean zStartsWith = strReplace.startsWith(SymbolExpUtil.SYMBOL_COLON);
                String strSubstring = strReplace;
                if (zStartsWith) {
                    strSubstring = strReplace.substring(1);
                }
                Object objSubstring = strSubstring.length() > 10 ? strSubstring.substring(0, 10) : strSubstring;
                String packageName = context.getPackageName();
                if (!strSubstring.contains(packageName) && !packageName.contains(strSubstring) && !setM58156a.contains(objSubstring)) {
                    hashSet.add(strSubstring);
                }
            }
            if (hashSet.size() > 0) {
                return hashSet;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public JSONArray m58162d(String str) {
        JSONObject jSONObject = this.f54227a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            int i = 0;
            if (TextUtils.equals(str, "46")) {
                if (TextUtils.isEmpty(string) || string.length() <= 3) {
                    return null;
                }
                JSONArray jSONArray = new JSONArray(string);
                JSONArray jSONArray2 = new JSONArray();
                while (i < jSONArray.length()) {
                    jSONArray2.put(jSONArray.getString(i).replaceAll(TextNode.PADDING_TEXT, "").replace("\n", "").replace(">", ""));
                    i++;
                }
                return jSONArray2;
            }
            if (!TextUtils.equals(str, "45")) {
                return null;
            }
            String strM58615a = C12997i.m58615a("aae31bed33c490b6613a", "0701");
            String strM58615a2 = C12997i.m58615a("99e111e83fc4d0a7662b", "0701");
            if (TextUtils.isEmpty(string) || string.length() <= 3) {
                return null;
            }
            JSONArray jSONArray3 = new JSONArray(string);
            HashSet hashSet = new HashSet();
            while (i < jSONArray3.length()) {
                hashSet.add(jSONArray3.getString(i).replaceAll(TextNode.PADDING_TEXT, "").replace("\n", ""));
                i++;
            }
            JSONArray jSONArray4 = new JSONArray();
            for (Object obj : hashSet) {
                jSONArray4.put(obj);
                String str2 = (String) obj;
                if (str2.contains(strM58615a)) {
                    this.f54228b = true;
                }
                if (str2.contains(strM58615a2)) {
                    this.f54229c = true;
                }
            }
            return jSONArray4;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m58158a() {
        return this.f54228b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m58160b() {
        return this.f54229c;
    }
}
