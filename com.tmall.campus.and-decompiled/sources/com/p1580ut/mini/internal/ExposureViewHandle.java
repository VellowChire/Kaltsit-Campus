package com.p1580ut.mini.internal;

import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public interface ExposureViewHandle {
    Map<String, String> getExposureViewProperties(String str, View view);

    ExposureViewTag getExposureViewTag(String str, View view);

    boolean isExposureView(String str, View view);
}
