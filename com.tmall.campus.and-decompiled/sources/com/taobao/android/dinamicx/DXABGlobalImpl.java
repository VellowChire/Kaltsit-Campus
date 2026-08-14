package com.taobao.android.dinamicx;

import android.content.Context;
import com.taobao.android.ab.api.ABGlobal;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DXABGlobalImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/taobao/android/dinamicx/DXABGlobalImpl;", "Lcom/taobao/android/dinamicx/IDXABGlobalInterface;", "()V", "abMap", "", "", "", "isFeatureOpened", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "featureName", "TBDinamicX_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class DXABGlobalImpl implements IDXABGlobalInterface {
    private final Map<String, Boolean> abMap = new LinkedHashMap();

    @Override // com.taobao.android.dinamicx.IDXABGlobalInterface
    public boolean isFeatureOpened(@NotNull Context context, @NotNull String featureName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Boolean boolValueOf = this.abMap.get(featureName);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(ABGlobal.isFeatureOpened(context, featureName));
            this.abMap.put(featureName, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }
}
