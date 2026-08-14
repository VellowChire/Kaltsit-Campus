package com.p1574uc.webview.internal.interfaces;

import com.p1574uc.webview.base.annotations.Interface;
import com.p1574uc.webview.export.DownloadListener;
import java.util.ArrayList;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public abstract class DownloadExtensionListener implements DownloadListener {
    public void onDownloadStartEx(String str, String str2, String str3, String str4, String str5, long j, boolean z, boolean z2, String str6, String str7, ArrayList<String> arrayList) {
    }

    @Override // com.p1574uc.webview.export.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        throw new RuntimeException("browser should override onDownloadStartEx instead");
    }
}
