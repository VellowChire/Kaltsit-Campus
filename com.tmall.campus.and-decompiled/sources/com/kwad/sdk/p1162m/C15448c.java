package com.kwad.sdk.p1162m;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1162m.p1163a.C15440b;
import com.kwad.sdk.p1162m.p1164b.C15442a;
import com.kwad.sdk.p1162m.p1164b.p1165a.C15446d;
import com.kwad.sdk.p1162m.p1164b.p1165a.C15447e;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15621i;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.kwad.sdk.m.c */
/* JADX INFO: loaded from: classes5.dex */
public class C15448c {
    public static final String TAG = "Ranger_" + C15448c.class.getSimpleName();
    private String value;

    private C15448c() {
    }

    public /* synthetic */ C15448c(byte b) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C15446d m70279a(C15448c c15448c, String str, String str2) {
        return m70283aq(str, str2);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.m.c$a */
    public static class a {
        private static final C15448c bmP = new C15448c(0);
    }

    /* JADX INFO: renamed from: TI */
    public static C15448c m70278TI() {
        return a.bmP;
    }

    /* JADX INFO: renamed from: c */
    public final void m70288c(C15449d c15449d) {
        List<C15440b> list;
        if (c15449d == null || (list = c15449d.bmS) == null || list.isEmpty()) {
            return;
        }
        final List<C15440b> list2 = c15449d.bmS;
        C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.m.c.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ArrayList arrayList = new ArrayList();
                for (C15440b c15440b : list2) {
                    if (c15440b != null && !TextUtils.isEmpty(c15440b.bni)) {
                        String str = c15440b.bni;
                        C15448c c15448c = C15448c.this;
                        c15448c.value = c15448c.m70287a(c15440b);
                        C15448c c15448c2 = C15448c.this;
                        C15446d c15446dM70279a = C15448c.m70279a(c15448c2, str, c15448c2.value);
                        if (c15446dM70279a != null) {
                            arrayList.add(c15446dM70279a);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                C15447e c15447e = new C15447e();
                c15447e.bnD = arrayList;
                C15442a.m70271a(c15447e);
            }
        }, 20L, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: a */
    public final String m70287a(C15440b c15440b) {
        C15440b c15440b2 = c15440b.bnk;
        if (c15440b2 != null && !c15440b2.m70237TO()) {
            if (!TextUtils.isEmpty(c15440b.bng)) {
                c15440b.bnk.bne = m70285c(c15440b);
            } else {
                C15440b.b bVar = c15440b.bnj;
                if (bVar != null && !bVar.m70241TO()) {
                    c15440b.bnk.bne = m70284b(c15440b);
                }
            }
            return m70287a(c15440b.bnk);
        }
        if (!TextUtils.isEmpty(c15440b.bng)) {
            return m70286r(m70285c(c15440b));
        }
        C15440b.b bVar2 = c15440b.bnj;
        if (bVar2 != null && !bVar2.m70241TO()) {
            return m70286r(m70284b(c15440b));
        }
        C14994c.m68247d(TAG, "node.nodeClassName:" + c15440b.bnf);
        return C15547ab.classExists(c15440b.bnf) ? "true" : "false";
    }

    /* JADX INFO: renamed from: b */
    private Object m70284b(C15440b c15440b) {
        Class<?> cls;
        if (c15440b.bnj.bns) {
            try {
                if (!TextUtils.isEmpty(c15440b.bnf)) {
                    cls = Class.forName(c15440b.bnf);
                } else {
                    Object obj = c15440b.bne;
                    cls = obj != null ? obj.getClass() : null;
                }
                if (cls != null) {
                    return m70280a(c15440b, true, cls);
                }
                return null;
            } catch (Exception e) {
                C14994c.m68256w(TAG, Log.getStackTraceString(e));
                return null;
            }
        }
        if (c15440b.bne != null) {
            return m70280a(c15440b, false, (Class<?>) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static Object m70280a(C15440b c15440b, boolean z, Class<?> cls) {
        Object[] objArrM70242TR = c15440b.bnj.m70242TR();
        if (objArrM70242TR == null || objArrM70242TR.length == 0) {
            if (z) {
                return C15547ab.callStaticMethod(cls, c15440b.bnj.name, new Object[0]);
            }
            return C15547ab.callMethod(c15440b.bne, c15440b.bnj.name, new Object[0]);
        }
        if (z) {
            return C15547ab.callStaticMethod(cls, c15440b.bnj.name, objArrM70242TR);
        }
        return C15547ab.callMethod(c15440b.bne, c15440b.bnj.name, objArrM70242TR);
    }

    /* JADX INFO: renamed from: c */
    private static Object m70285c(C15440b c15440b) {
        if (c15440b.bnh) {
            try {
                return C15547ab.m70803c(Class.forName(c15440b.bnf), c15440b.bng);
            } catch (Exception e) {
                C14994c.m68256w(TAG, Log.getStackTraceString(e));
            }
        } else {
            Object obj = c15440b.bne;
            if (obj != null) {
                return C15547ab.getField(obj, c15440b.bng);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    private static String m70286r(Object obj) {
        if (obj != null) {
            return String.valueOf(obj);
        }
        C14994c.m68256w(TAG, "value is null by ob null");
        return "";
    }

    @Nullable
    /* JADX INFO: renamed from: aq */
    private static C15446d m70283aq(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        C15446d c15446d = new C15446d();
        c15446d.name = str;
        c15446d.bnC = str2;
        return c15446d;
    }
}
