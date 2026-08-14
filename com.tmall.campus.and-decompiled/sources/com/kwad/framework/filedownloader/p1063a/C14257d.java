package com.kwad.framework.filedownloader.p1063a;

import com.kwad.framework.filedownloader.download.C14277b;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.a.d */
/* JADX INFO: loaded from: classes5.dex */
public class C14257d {
    /* JADX INFO: renamed from: cA */
    private static boolean m65613cA(int i) {
        return i == 301 || i == 302 || i == 303 || i == 300 || i == 307 || i == 308;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC14255b m65611a(Map<String, List<String>> map, InterfaceC14255b interfaceC14255b, List<String> list) throws IllegalAccessException {
        int responseCode = interfaceC14255b.getResponseCode();
        String strMo65606bW = interfaceC14255b.mo65606bW("Location");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (m65613cA(responseCode)) {
            if (strMo65606bW == null) {
                throw new IllegalAccessException(C14294f.m65906c("receive %d (redirect) but the location is null with response [%s]", Integer.valueOf(responseCode), interfaceC14255b.mo65604BP()));
            }
            if (C14292d.aDr) {
                C14292d.m65880c(C14257d.class, "redirect to %s with %d, %s", strMo65606bW, Integer.valueOf(responseCode), arrayList);
            }
            interfaceC14255b.mo65605BQ();
            interfaceC14255b = m65612a(map, strMo65606bW);
            arrayList.add(strMo65606bW);
            interfaceC14255b.execute();
            responseCode = interfaceC14255b.getResponseCode();
            strMo65606bW = interfaceC14255b.mo65606bW("Location");
            i++;
            if (i >= 10) {
                throw new IllegalAccessException(C14294f.m65906c("redirect too many times! %s", arrayList));
            }
        }
        if (list != null) {
            list.addAll(arrayList);
        }
        return interfaceC14255b;
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC14255b m65612a(Map<String, List<String>> map, String str) {
        InterfaceC14255b interfaceC14255bM65794ca = C14277b.m65780Ca().m65794ca(str);
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (value != null) {
                Iterator<String> it = value.iterator();
                while (it.hasNext()) {
                    interfaceC14255bM65794ca.addHeader(key, it.next());
                }
            }
        }
        return interfaceC14255bM65794ca;
    }
}
