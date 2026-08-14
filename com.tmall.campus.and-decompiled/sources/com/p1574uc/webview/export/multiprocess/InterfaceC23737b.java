package com.p1574uc.webview.export.multiprocess;

/* JADX INFO: renamed from: com.uc.webview.export.multiprocess.b */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC23737b {

    /* JADX INFO: renamed from: com.uc.webview.export.multiprocess.b$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static String m81740a(int i) {
            if (i == 0) {
                return "NormalRenderProc";
            }
            if (i == 1) {
                return "IsolateRenderProc";
            }
            if (i == 2) {
                return "GPUProc";
            }
            return "UnknownProc";
        }
    }
}
