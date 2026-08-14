package com.tmall.campus.webview.internal.adapter;

import android.taobao.windvane.export.adapter.IDeviceAdapter;
import android.taobao.windvane.util.ScreenUtil;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/webview/internal/adapter/DeviceAdapter;", "Landroid/taobao/windvane/export/adapter/IDeviceAdapter;", "()V", "getScreenHeight", "", "getScreenWidth", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class DeviceAdapter implements IDeviceAdapter {
    @Override // android.taobao.windvane.export.adapter.IDeviceAdapter
    public int getScreenWidth() {
        return ScreenUtil.getScreenWidth();
    }

    @Override // android.taobao.windvane.export.adapter.IDeviceAdapter
    public int getScreenHeight() {
        return ScreenUtil.getScreenHeight();
    }
}
