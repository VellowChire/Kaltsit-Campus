package com.qumeng.advlib.core;

import android.os.Bundle;
import androidx.annotation.Keep;
import com.qumeng.advlib.core.ICliUtils;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public interface _request {
    void InvokeADV(String str, int i, int i2, int i3);

    void InvokeADV(String str, int i, int i2, int i3, Bundle bundle);

    void InvokeADV(List<String> list);

    void InvokeADV(String... strArr);

    void bindAdContentListener(ICliUtils.InterfaceC17422a interfaceC17422a);

    void onClickedReport();

    void onShowedReport();

    void removeAdContentListener();

    void unbindAdContentListener(ICliUtils.InterfaceC17422a interfaceC17422a);
}
