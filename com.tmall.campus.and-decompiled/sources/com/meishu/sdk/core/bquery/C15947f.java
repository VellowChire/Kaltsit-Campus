package com.meishu.sdk.core.bquery;

import com.meishu.sdk.core.safe.RunnableC16036l;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: renamed from: com.meishu.sdk.core.bquery.f */
/* JADX INFO: compiled from: BQUtility.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15947f extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ File f59811a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f59812b;

    public C15947f(File file, long j) {
        this.f59811a = file;
        this.f59812b = j;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        File file = this.f59811a;
        long j = this.f59812b;
        try {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            Arrays.sort(fileArrListFiles);
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    file2.length();
                    if (System.currentTimeMillis() - file2.lastModified() >= j) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
