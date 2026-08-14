package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;
import com.baidu.mobads.sdk.api.CpuChannelResponse;
import com.baidu.mobads.sdk.api.IOAdEvent;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.q */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC5806q implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ IOAdEvent f21678a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5805p f21679b;

    public RunnableC5806q(C5805p c5805p, IOAdEvent iOAdEvent) {
        this.f21679b = c5805p;
        this.f21678a = iOAdEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        IOAdEvent iOAdEvent = this.f21678a;
        if (iOAdEvent == null || TextUtils.isEmpty(iOAdEvent.getType())) {
            return;
        }
        String type = this.f21678a.getType();
        if (C5823z.f21874ar.equals(type)) {
            List<CpuChannelResponse> listM18594a = C5803n.m18594a((JSONArray) this.f21678a.getData().get("cpuChannelList"));
            if (this.f21679b.f21677a.f21674t != null) {
                this.f21679b.f21677a.f21674t.onChannelListLoaded(listM18594a);
                return;
            }
            return;
        }
        if (C5823z.f21875as.equals(type)) {
            Map<String, Object> data = this.f21678a.getData();
            int iIntValue = 0;
            if (data == null) {
                str = "";
            } else {
                str = (String) data.get("error_message");
                Object obj = data.get("error_code");
                if (obj == null) {
                    obj = 0;
                }
                iIntValue = ((Integer) obj).intValue();
            }
            if (this.f21679b.f21677a.f21674t != null) {
                this.f21679b.f21677a.f21674t.onChannelListError(str, iIntValue);
            }
        }
    }
}
