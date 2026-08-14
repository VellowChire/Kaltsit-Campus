package com.kwad.framework.filedownloader.p1063a;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.a.b */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC14255b {
    /* JADX INFO: renamed from: BO */
    Map<String, List<String>> mo65603BO();

    /* JADX INFO: renamed from: BP */
    Map<String, List<String>> mo65604BP();

    /* JADX INFO: renamed from: BQ */
    void mo65605BQ();

    void addHeader(String str, String str2);

    /* JADX INFO: renamed from: bW */
    String mo65606bW(String str);

    void execute();

    InputStream getInputStream();

    int getResponseCode();
}
