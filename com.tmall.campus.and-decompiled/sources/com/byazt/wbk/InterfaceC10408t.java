package com.byazt.wbk;

import android.util.SparseArray;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wbk.t */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10408t {
    String getAdnName();

    String getAdnVersion();

    String getAdnVersionListKey();

    String getClassName();

    Function<SparseArray<Object>, Object> getInitBridge();

    Function<SparseArray<Object>, Object> getManager();

    String getUnSupportVersion();

    void saveManager(Function<SparseArray<Object>, Object> function);

    void saveUnSupportVersion(String str);
}
