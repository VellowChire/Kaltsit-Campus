package com.nirvana.tools.jsoner;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.nirvana.tools.jsoner.a */
/* JADX INFO: loaded from: classes6.dex */
final class C17032a {

    /* JADX INFO: renamed from: b */
    private ConcurrentHashMap<String, C17033b> f62212b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    List<Field> f62211a = new ArrayList();

    public C17032a(Class cls) {
        while (!Object.class.equals(cls)) {
            Collections.addAll(this.f62211a, cls.getDeclaredFields());
            cls = cls.getSuperclass();
        }
        Iterator<Field> it = this.f62211a.iterator();
        while (it.hasNext()) {
            if (Modifier.isFinal(it.next().getModifiers())) {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17033b m73390a(String str) {
        return this.f62212b.get(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m73391a(String str, C17033b c17033b) {
        this.f62212b.put(str, c17033b);
    }
}
