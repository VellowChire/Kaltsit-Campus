package com.beizi.fusion;

import java.io.File;

/* JADX INFO: renamed from: com.beizi.fusion.pm */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6501pm {
    /* JADX INFO: renamed from: a */
    public static void m23800a(File file) {
        try {
            if (!file.isDirectory()) {
                if (file.exists()) {
                    file.delete();
                    return;
                }
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    m23800a(file2);
                }
            }
            file.delete();
        } catch (Exception unused) {
        }
    }
}
