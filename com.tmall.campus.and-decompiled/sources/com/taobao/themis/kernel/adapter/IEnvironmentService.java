package com.taobao.themis.kernel.adapter;

import android.app.Application;
import com.taobao.themis.kernel.basic.DefaultAdapterImpl;
import com.taobao.themis.kernel.basic.TMSAdapter;

/* JADX INFO: loaded from: classes7.dex */
@DefaultAdapterImpl("com.taobao.themis.taobao.env.TBEnvironmentAdapterImpl")
public interface IEnvironmentService extends TMSAdapter {
    String getAppVersion();

    Application getApplicationContext();
}
