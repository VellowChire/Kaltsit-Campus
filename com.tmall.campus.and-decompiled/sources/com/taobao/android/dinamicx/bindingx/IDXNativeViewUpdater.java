package com.taobao.android.dinamicx.bindingx;

import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.android.bindingx.core.PlatformManager;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXNativeViewUpdater {
    boolean update(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map);
}
