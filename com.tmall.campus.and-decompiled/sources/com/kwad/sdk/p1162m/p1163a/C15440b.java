package com.kwad.sdk.p1162m.p1163a;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15547ab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.m.a.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C15440b extends C15131a {
    public static final String TAG = "Ranger_" + C15440b.class.getSimpleName();
    public Object bne;
    public String bnf;
    public String bng;
    public boolean bnh;

    @NonNull
    public String bni;
    public b bnj;
    public C15440b bnk;

    /* JADX INFO: renamed from: com.kwad.sdk.m.a.b$a */
    @KsJson
    public static class a extends C15131a {
        public String bnl;
        public String bnm;
        public String bnn;
        public List<String> bno;
        public List<a> bnp = new ArrayList();
        public Object bnq;
        public List<Object> bnr;
        public String className;
        public String fieldName;

        public final Object getValue() {
            if (!TextUtils.isEmpty(this.bnl) || !TextUtils.isEmpty(this.bnn)) {
                return m70239TQ();
            }
            return m70238TP();
        }

        /* JADX INFO: renamed from: TP */
        private Object m70238TP() {
            Object objM70808hK = null;
            try {
            } catch (Exception e) {
                C14994c.m68247d(C15440b.TAG, Log.getStackTraceString(e));
            }
            if (TextUtils.isEmpty(this.className)) {
                C14994c.m68256w(C15440b.TAG, "SpecialParam className is null");
                return null;
            }
            objM70808hK = C15547ab.m70808hK(this.className);
            C14994c.m68247d(C15440b.TAG, "Class.forName(className):" + this.className + " value:" + objM70808hK);
            List<a> list = this.bnp;
            if (list != null && !list.isEmpty()) {
                for (a aVar : this.bnp) {
                    aVar.bnq = objM70808hK;
                    C14994c.m68247d(C15440b.TAG, "param.ob:" + aVar.bnq);
                    try {
                        C15547ab.m70798a(aVar.bnq, aVar.fieldName, aVar.getValue());
                    } catch (Exception e2) {
                        C14994c.m68247d(C15440b.TAG, Log.getStackTraceString(e2));
                    }
                }
            }
            C14994c.m68247d(C15440b.TAG, "return value in special:" + objM70808hK);
            return objM70808hK;
        }

        /* JADX INFO: renamed from: TQ */
        private Object m70239TQ() {
            if (TextUtils.isEmpty(this.bnn)) {
                return m70240ar(this.bnl, this.bnm);
            }
            this.bnr = new ArrayList();
            Iterator<String> it = this.bno.iterator();
            while (it.hasNext()) {
                Object objM70240ar = m70240ar(this.bnn, it.next());
                if (objM70240ar != null) {
                    this.bnr.add(objM70240ar);
                }
            }
            return this.bnr;
        }

        /* JADX INFO: renamed from: ar */
        private static Object m70240ar(String str, String str2) {
            Object objValueOf = null;
            try {
                Class<?> cls = Class.forName(str);
                if (cls == Integer.class) {
                    objValueOf = Integer.valueOf(Integer.parseInt(str2));
                } else if (cls == Long.class) {
                    objValueOf = Long.valueOf(Long.parseLong(str2));
                } else if (cls == Float.class) {
                    objValueOf = Float.valueOf(Float.parseFloat(str2));
                } else if (cls == Boolean.class) {
                    objValueOf = Boolean.valueOf(Boolean.parseBoolean(str2));
                } else if (cls == Double.class) {
                    objValueOf = Double.valueOf(Double.parseDouble(str2));
                } else {
                    if (cls != String.class) {
                        str2 = null;
                    }
                    objValueOf = str2;
                }
            } catch (Exception e) {
                C14994c.m68256w(C15440b.TAG, Log.getStackTraceString(e));
            }
            return objValueOf;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.m.a.b$b */
    @KsJson
    public static class b extends C15131a {
        public boolean bns;
        public List<a> bnt;
        public Object[] bnu;
        public String name;

        /* JADX INFO: renamed from: TR */
        public final Object[] m70242TR() {
            List<a> list = this.bnt;
            if (list == null || list.isEmpty()) {
                return null;
            }
            Object[] objArr = new Object[this.bnt.size()];
            for (int i = 0; i < this.bnt.size(); i++) {
                objArr[i] = this.bnt.get(i).getValue();
            }
            return objArr;
        }

        /* JADX INFO: renamed from: TO */
        public final boolean m70241TO() {
            if (!TextUtils.isEmpty(this.name)) {
                return false;
            }
            List<a> list = this.bnt;
            return (list == null || list.isEmpty()) && this.bnu == null;
        }
    }

    /* JADX INFO: renamed from: TO */
    public final boolean m70237TO() {
        if (this.bne != null || !TextUtils.isEmpty(this.bnf) || !TextUtils.isEmpty(this.bng) || !TextUtils.isEmpty(this.bni)) {
            return false;
        }
        b bVar = this.bnj;
        if (bVar != null && !bVar.m70241TO()) {
            return false;
        }
        C15440b c15440b = this.bnk;
        return c15440b == null || c15440b.m70237TO();
    }
}
