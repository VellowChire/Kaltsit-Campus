package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.push.InterfaceC24389iq;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.s */
/* JADX INFO: loaded from: classes8.dex */
public class C24155s {
    /* JADX INFO: renamed from: a */
    public static <T extends InterfaceC24389iq<T, ?>> void m83993a(Context context, Config config) {
        if (config == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_cr_config");
        intent.putExtra("action_cr_event_switch", config.isEventUploadSwitchOpen());
        intent.putExtra("action_cr_event_frequency", config.getEventUploadFrequency());
        intent.putExtra("action_cr_perf_switch", config.isPerfUploadSwitchOpen());
        intent.putExtra("action_cr_perf_frequency", config.getPerfUploadFrequency());
        intent.putExtra("action_cr_event_en", config.isEventEncrypted());
        intent.putExtra("action_cr_max_file_size", config.getMaxFileLength());
        C24129an.m83860a(context).m83874a(intent);
    }
}
