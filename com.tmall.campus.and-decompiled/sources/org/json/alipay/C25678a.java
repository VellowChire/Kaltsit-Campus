package org.json.alipay;

import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: org.json.alipay.a */
/* JADX INFO: loaded from: classes8.dex */
public class C25678a {

    /* JADX INFO: renamed from: a */
    public ArrayList f78534a;

    public C25678a() {
        this.f78534a = new ArrayList();
    }

    public C25678a(Object obj) throws JSONException {
        this();
        if (!obj.getClass().isArray()) {
            throw new JSONException("JSONArray initial value should be a string or collection or array.");
        }
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f78534a.add(Array.get(obj, i));
        }
    }

    public C25678a(String str) {
        this(new C25680c(str));
    }

    public C25678a(Collection collection) {
        this.f78534a = collection == null ? new ArrayList() : new ArrayList(collection);
    }

    public C25678a(C25680c c25680c) throws JSONException {
        char c;
        ArrayList arrayList;
        Object objM86709d;
        this();
        char cM86708c = c25680c.m86708c();
        if (cM86708c == '[') {
            c = ']';
        } else {
            if (cM86708c != '(') {
                throw c25680c.m86705a("A JSONArray text must start with '['");
            }
            c = ')';
        }
        if (c25680c.m86708c() == ']') {
            return;
        }
        do {
            c25680c.m86706a();
            char cM86708c2 = c25680c.m86708c();
            c25680c.m86706a();
            if (cM86708c2 == ',') {
                arrayList = this.f78534a;
                objM86709d = null;
            } else {
                arrayList = this.f78534a;
                objM86709d = c25680c.m86709d();
            }
            arrayList.add(objM86709d);
            char cM86708c3 = c25680c.m86708c();
            if (cM86708c3 != ')') {
                if (cM86708c3 != ',' && cM86708c3 != ';') {
                    if (cM86708c3 != ']') {
                        throw c25680c.m86705a("Expected a ',' or ']'");
                    }
                }
            }
            if (c == cM86708c3) {
                return;
            }
            throw c25680c.m86705a("Expected a '" + new Character(c) + DXBindingXConstant.SINGLE_QUOTE);
        } while (c25680c.m86708c() != ']');
    }

    /* JADX INFO: renamed from: a */
    private String m86695a(String str) {
        int size = this.f78534a.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(C25679b.m86698a(this.f78534a.get(i)));
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public final int m86696a() {
        return this.f78534a.size();
    }

    /* JADX INFO: renamed from: a */
    public final Object m86697a(int i) throws JSONException {
        Object obj = (i < 0 || i >= this.f78534a.size()) ? null : this.f78534a.get(i);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONArray[" + i + "] not found.");
    }

    public String toString() {
        try {
            return "[" + m86695a(SymbolExpUtil.SYMBOL_COMMA) + ']';
        } catch (Exception unused) {
            return null;
        }
    }
}
