package com.baidu.mobads.sdk.api;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.C5698ae;
import com.baidu.mobads.sdk.internal.C5743bv;
import com.baidu.mobads.sdk.internal.EnumC5739br;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NativeCPUManager {
    private static final String TAG = "NativeCPUManager";
    private CPUAdListener mCPUAdListener;
    private C5698ae mCPUAdProd;
    private Context mContext;
    private int mPageSize = 10;
    private HashMap<String, Object> mParams = new HashMap<>();

    public interface CPUAdListener {
        void onAdError(String str, int i);

        void onAdLoaded(List<IBasicCPUData> list);

        void onDisLikeAdClick(int i, String str);

        void onExitLp();

        void onLpCustomEventCallBack(HashMap<String, Object> map, DataPostBackListener dataPostBackListener);

        void onVideoDownloadFailed();

        void onVideoDownloadSuccess();
    }

    public interface DataPostBackListener {
        void postback(JSONObject jSONObject);
    }

    public NativeCPUManager(Context context, String str, CPUAdListener cPUAdListener) {
        this.mCPUAdProd = null;
        if (context != null && !TextUtils.isEmpty(str)) {
            this.mCPUAdListener = cPUAdListener;
            this.mContext = context;
            C5698ae c5698ae = new C5698ae(context, str, this);
            this.mCPUAdProd = c5698ae;
            c5698ae.m17929a(cPUAdListener);
            return;
        }
        C5743bv.m18291a().m18308c(TAG, "Init params error!");
        if (cPUAdListener != null) {
            cPUAdListener.onAdError("Input params error.", EnumC5739br.INTERFACE_USE_PROBLEM.m18258b());
        }
    }

    public void openAppActivity(String str) {
        C5698ae c5698ae = this.mCPUAdProd;
        if (c5698ae != null) {
            c5698ae.m17930a(str);
            this.mCPUAdProd.mo17923a();
        }
    }

    public void loadAd(int i, int i2, boolean z) {
        loadAd(i, new int[]{i2}, z);
    }

    private void loadAd(int i, int[] iArr, boolean z) {
        if (i > 0 && iArr != null) {
            C5698ae c5698ae = this.mCPUAdProd;
            if (c5698ae != null) {
                c5698ae.m17925a(i, this.mPageSize, iArr, z, this.mParams);
                this.mCPUAdProd.m17938e();
                this.mCPUAdProd.mo17923a();
                return;
            }
            return;
        }
        C5743bv.m18291a().m18308c(TAG, "LoadAd with terrible params!");
    }

    public void setRequestTimeoutMillis(int i) {
        C5698ae c5698ae = this.mCPUAdProd;
        if (c5698ae != null) {
            c5698ae.m17924a(i);
        }
    }

    public void setRequestParameter(CPUAdRequest cPUAdRequest) {
        if (cPUAdRequest == null || cPUAdRequest.getExtras() == null) {
            return;
        }
        this.mParams = cPUAdRequest.getExtras();
    }

    public void setPageSize(int i) {
        if (i > 0 && i <= 20) {
            this.mPageSize = i;
        } else {
            C5743bv.m18291a().m18308c(TAG, "Input page size is wrong which should be in (0,20]!");
        }
    }
}
