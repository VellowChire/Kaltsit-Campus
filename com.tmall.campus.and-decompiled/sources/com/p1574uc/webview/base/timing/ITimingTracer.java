package com.p1574uc.webview.base.timing;

import com.p1574uc.webview.base.annotations.Interface;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public interface ITimingTracer {
    void mark(int i);

    void mark(int i, String str);

    void markBegin(int i);

    void markEnd(int i);

    /* JADX INFO: compiled from: U4Source */
    @Interface
    public static final class Instance {
        public static final ITimingTracer get() {
            return C23712a.m81695b();
        }
    }
}
