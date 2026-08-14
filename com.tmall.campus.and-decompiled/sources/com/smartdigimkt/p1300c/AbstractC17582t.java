package com.smartdigimkt.p1300c;

import android.util.Log;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.c.t */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17582t {
    /* JADX INFO: renamed from: a */
    public static Object[] m76550a(Object obj, ArrayList arrayList, File file, ArrayList arrayList2) throws NoSuchMethodException {
        Method methodM76541a;
        try {
            methodM76541a = AbstractC17575m.m76541a(obj, "makeDexElements", ArrayList.class, File.class, ArrayList.class);
        } catch (NoSuchMethodException unused) {
            Log.e("sdm_plugin", "NoSuchMethodException: makeDexElements(ArrayList,File,ArrayList) failure");
            try {
                methodM76541a = AbstractC17575m.m76541a(obj, "makeDexElements", List.class, File.class, List.class);
            } catch (NoSuchMethodException e) {
                Log.e("sdm_plugin", "NoSuchMethodException: makeDexElements(List,File,List) failure");
                throw e;
            }
        }
        return (Object[]) methodM76541a.invoke(obj, arrayList, file, arrayList2);
    }
}
