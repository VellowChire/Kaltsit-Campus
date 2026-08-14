package com.kwad.components.core.pfmonitor;

import androidx.annotation.WorkerThread;
import com.kwad.components.core.pfmonitor.model.C13903c;
import com.kwad.components.core.pfmonitor.model.C13904d;
import com.kwad.sdk.core.p1107d.C14994c;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;

/* JADX INFO: renamed from: com.kwad.components.core.pfmonitor.b */
/* JADX INFO: loaded from: classes5.dex */
final class C13898b {

    /* JADX INFO: renamed from: com.kwad.components.core.pfmonitor.b$a */
    public interface a {
    }

    /* JADX INFO: renamed from: com.kwad.components.core.pfmonitor.b$b */
    public interface b {
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static C13903c m64469a(File file, a aVar, int i, b bVar) {
        int i2;
        if (!file.exists() || !file.isDirectory()) {
            C14994c.m68256w("DirectoryScanner", "目录不存在或不是有效目录: " + file.getAbsolutePath());
        }
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        HashMap map = new HashMap();
        Stack stack = new Stack();
        stack.push(file);
        while (true) {
            if (stack.isEmpty()) {
                break;
            }
            File file2 = (File) stack.pop();
            File[] fileArrListFiles = file2.listFiles();
            if (fileArrListFiles != null) {
                if (!file2.equals(file)) {
                    listSynchronizedList.add(new C13904d(file2, 0L, true));
                }
                for (File file3 : fileArrListFiles) {
                    if (file3.isDirectory()) {
                        stack.push(file3);
                    } else {
                        long length = file3.length();
                        C13904d c13904d = new C13904d(file3, length, false);
                        listSynchronizedList.add(c13904d);
                        m64470a(c13904d, i, listSynchronizedList2);
                        for (File parentFile = file3.getParentFile(); parentFile != null; parentFile = parentFile.getParentFile()) {
                            Long l = (Long) map.get(parentFile);
                            if (l == null) {
                                map.put(parentFile, Long.valueOf(length));
                            } else {
                                map.put(parentFile, Long.valueOf(l.longValue() + length));
                            }
                        }
                    }
                }
            }
        }
        for (i2 = 0; i2 < listSynchronizedList.size(); i2++) {
            C13904d c13904d2 = (C13904d) listSynchronizedList.get(i2);
            if (c13904d2.isDirectory()) {
                Long l2 = (Long) map.get(c13904d2.getFile());
                if (l2 == null) {
                    l2 = 0L;
                }
                listSynchronizedList.set(i2, new C13904d(c13904d2.getFile(), l2.longValue(), true));
            }
        }
        return new C13903c(listSynchronizedList, listSynchronizedList2);
    }

    /* JADX INFO: renamed from: a */
    private static void m64470a(C13904d c13904d, long j, List<C13904d> list) {
        if (!c13904d.isDirectory() && c13904d.getFile().length() / 1048576 >= j) {
            list.add(c13904d);
        }
    }
}
