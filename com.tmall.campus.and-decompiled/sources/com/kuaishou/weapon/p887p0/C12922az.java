package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.jni.Engine;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.az */
/* JADX INFO: loaded from: classes5.dex */
public class C12922az {

    /* JADX INFO: renamed from: a */
    private JSONObject f54236a;

    public C12922az(Context context, int i) {
        if (Engine.loadSuccess) {
            try {
                String strPqr = Engine.getInstance(context).pqr(Integer.valueOf(C12959ci.f54366d).intValue(), 2, i < 10 ? 10 : i, "");
                if (TextUtils.isEmpty(strPqr)) {
                    return;
                }
                this.f54236a = new JSONObject(strPqr);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58175a(String str) {
        JSONObject jSONObject = this.f54236a;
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
    public JSONObject m58180b(String str) {
        if (this.f54236a == null) {
            return null;
        }
        try {
            String strM58175a = m58175a(str);
            if (TextUtils.isEmpty(strM58175a) || strM58175a.length() <= 3) {
                return null;
            }
            return new JSONObject(strM58175a);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58177a(String str, boolean z) {
        if (this.f54236a != null) {
            try {
                String strM58175a = m58175a(str);
                if (!TextUtils.isEmpty(strM58175a) && strM58175a.length() > 3) {
                    JSONObject jSONObject = new JSONObject(strM58175a);
                    if (!z) {
                        return jSONObject;
                    }
                    Iterator<String> itKeys = jSONObject.keys();
                    boolean z2 = false;
                    while (itKeys.hasNext()) {
                        if (jSONObject.getInt(itKeys.next()) == 1) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        return jSONObject;
                    }
                    return null;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m58179a(Set set, String str) {
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!str2.equals(str) && str2.contains(str)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public Set m58176a(Set set) {
        if (set != null) {
            try {
                if (set.size() > 0) {
                    HashSet hashSet = new HashSet();
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (!m58179a(set, str)) {
                            hashSet.add(str);
                        }
                    }
                    return hashSet;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public JSONArray m58181c(String str) {
        JSONObject jSONObject = this.f54236a;
        if (jSONObject == null) {
            return null;
        }
        try {
            String string = jSONObject.getString(str);
            if (TextUtils.isEmpty(string) || string.length() <= 2) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(string);
            HashSet hashSet = new HashSet();
            for (int i = 0; i < jSONArray.length(); i++) {
                hashSet.add((String) jSONArray.get(i));
            }
            Set setM58176a = m58176a(hashSet);
            if (setM58176a == null || setM58176a.size() <= 0) {
                return null;
            }
            return new JSONArray((Collection<?>) setM58176a);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58178a(JSONObject jSONObject) {
        try {
            String strM58615a = C12997i.m58615a("da4c6c97b9", "0702");
            String strM58615a2 = C12997i.m58615a("da4c709eb15f", "0702");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(strM58615a);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(strM58615a2);
            JSONObject jSONObject2 = new JSONObject();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 3) {
                jSONObject2.put("0", jSONArrayOptJSONArray.get(2));
            }
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() == 3) {
                jSONObject2.put("1", jSONArrayOptJSONArray2.get(2));
            }
            if (jSONObject2.length() > 0) {
                return jSONObject2;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m58182d(String str) {
        if (this.f54236a == null) {
            return null;
        }
        try {
            String strM58175a = m58175a(str);
            if (TextUtils.isEmpty(strM58175a) || strM58175a.length() <= 3) {
                return null;
            }
            return m58178a(new JSONObject(strM58175a));
        } catch (Exception unused) {
            return null;
        }
    }
}
