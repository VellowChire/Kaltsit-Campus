package com.baidu.mobads.sdk.api;

import android.content.Context;
import android.view.View;
import com.baidu.mobads.sdk.internal.C5780cz;

/* JADX INFO: loaded from: classes2.dex */
public class CPUNovelAd {
    private C5780cz mCpuNovelProd;

    public interface CpuNovelListener {
        void onAdClick();

        void onAdImpression();

        void onReadTime(long j);
    }

    public CPUNovelAd(Context context, String str, CPUWebAdRequestParam cPUWebAdRequestParam, CpuNovelListener cpuNovelListener) {
        C5780cz c5780cz = new C5780cz(context, str, cPUWebAdRequestParam);
        this.mCpuNovelProd = c5780cz;
        c5780cz.m18455a(cpuNovelListener);
        this.mCpuNovelProd.mo17923a();
    }

    public View getNovelView() {
        return this.mCpuNovelProd.mo18232w();
    }

    public void destory() {
        C5780cz c5780cz = this.mCpuNovelProd;
        if (c5780cz != null) {
            c5780cz.m18460y();
        }
    }
}
