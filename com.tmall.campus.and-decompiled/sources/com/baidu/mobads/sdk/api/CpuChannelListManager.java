package com.baidu.mobads.sdk.api;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.C5743bv;
import com.baidu.mobads.sdk.internal.C5804o;
import com.baidu.mobads.sdk.internal.EnumC5739br;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CpuChannelListManager {
    private static final String TAG = "CpuChannelListManager";
    private C5804o mCPUChannelListProd;
    private CpuChannelListListener mChannelIdListListener;

    public interface CpuChannelListListener {
        void onChannelListError(String str, int i);

        void onChannelListLoaded(List<CpuChannelResponse> list);
    }

    public CpuChannelListManager(Context context, CpuChannelListListener cpuChannelListListener) {
        C5804o c5804o = new C5804o(context);
        this.mCPUChannelListProd = c5804o;
        this.mChannelIdListListener = cpuChannelListListener;
        c5804o.m18598a(cpuChannelListListener);
    }

    public void loadChannelList(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C5743bv.m18291a().m18308c(TAG, "SubChannelId is null!");
            CpuChannelListListener cpuChannelListListener = this.mChannelIdListListener;
            if (cpuChannelListListener != null) {
                cpuChannelListListener.onChannelListError("SubChannelId is null.", EnumC5739br.INTERFACE_USE_PROBLEM.m18258b());
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C5743bv.m18291a().m18308c(TAG, "appsid is null!");
            CpuChannelListListener cpuChannelListListener2 = this.mChannelIdListListener;
            if (cpuChannelListListener2 != null) {
                cpuChannelListListener2.onChannelListError("appsid is null.", EnumC5739br.INTERFACE_USE_PROBLEM.m18258b());
                return;
            }
            return;
        }
        try {
            int i = Integer.parseInt(str2);
            C5804o c5804o = this.mCPUChannelListProd;
            if (c5804o != null) {
                c5804o.m18599a(str, i);
                this.mCPUChannelListProd.mo17923a();
            }
        } catch (Exception unused) {
            C5743bv.m18291a().m18308c(TAG, "SubChannelId is not Integer!");
            if (this.mChannelIdListListener != null) {
                this.mChannelIdListListener.onChannelListError("SubChannelId is not Integer!", EnumC5739br.INTERFACE_USE_PROBLEM.m18258b());
            }
        }
    }
}
