package com.bytedance.pangle.activity;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.byazt.svf.InterfaceC10060a;
import com.bytedance.pangle.plugin.Plugin;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public interface IPluginActivity {
    void _requestPermissions(String[] strArr, int i);

    void attachBaseContext(Context context);

    String getPluginPkgName();

    void onCreate(Bundle bundle);

    void setPluginProxyActivity(InterfaceC10060a interfaceC10060a, Plugin plugin);

    void setProxyTheme2Plugin(int i);
}
