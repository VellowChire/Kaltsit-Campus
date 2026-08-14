package com.baidu.mobads.sdk.api;

import android.content.Context;
import android.view.View;
import com.baidu.mobads.sdk.api.EntryResponse;
import com.baidu.mobads.sdk.internal.C5688a;
import com.baidu.mobads.sdk.internal.C5773cs;
import com.baidu.mobads.sdk.internal.C5788dg;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class XAdEntryResponse implements EntryResponse {
    private static final String TAG = "XAdEntryResponse";
    private boolean isDownloadApp;
    private C5688a mAdInfo;
    private EntryResponse.EntryAdInteractionListener mAdInteractionListener;
    private Context mCxt;
    private C5788dg mFeedsProd;
    private C5773cs mUriUtils;

    public XAdEntryResponse(Context context, C5788dg c5788dg, C5688a c5688a) {
        this.isDownloadApp = false;
        this.mCxt = context;
        this.mFeedsProd = c5788dg;
        this.mAdInfo = c5688a;
        if (c5688a.m17861q() == 2) {
            this.isDownloadApp = true;
        }
        this.mUriUtils = C5773cs.m18423a();
    }

    public String getUniqueId() {
        C5688a c5688a = this.mAdInfo;
        if (c5688a != null) {
            return c5688a.m17827M();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.EntryResponse
    public void registerViewForInteraction(View view, List<View> list, List<View> list2, EntryResponse.EntryAdInteractionListener entryAdInteractionListener) {
        this.mAdInteractionListener = entryAdInteractionListener;
        if (this.mFeedsProd != null) {
            try {
                HashMap map = new HashMap();
                map.put(IReward.AD_VIEW, view);
                map.put("clickViews", list);
                map.put("creativeViews", list2);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("msg", "registerViewForInteraction");
                jSONObject.put("uniqueId", getUniqueId());
                jSONObject.put("isDownloadApp", this.isDownloadApp);
                this.mFeedsProd.m18192a(jSONObject, map);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.baidu.mobads.sdk.api.EntryResponse
    public String getAdLogoUrl() {
        C5688a c5688a = this.mAdInfo;
        if (c5688a != null) {
            return c5688a.m17852h();
        }
        return "https://cpro.baidustatic.com/cpro/logo/sdk/mob-adIcon_2x.png";
    }

    @Override // com.baidu.mobads.sdk.api.EntryResponse
    public String getBaiduLogoUrl() {
        C5688a c5688a = this.mAdInfo;
        if (c5688a != null) {
            return c5688a.m17853i();
        }
        return "https://cpro.baidustatic.com/cpro/logo/sdk/new-bg-logo.png";
    }

    @Override // com.baidu.mobads.sdk.api.EntryResponse
    public String getTitle() {
        C5688a c5688a = this.mAdInfo;
        if (c5688a != null) {
            return c5688a.m17841a();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.EntryResponse
    public void unionLogoClick() {
        if (this.mFeedsProd == null || this.mUriUtils == null) {
            return;
        }
        JSONObject jSONObjectM17839Y = this.mAdInfo.m17839Y();
        try {
            jSONObjectM17839Y.put("unionUrl", "https://union.baidu.com/");
            jSONObjectM17839Y.put("msg", "unionLogoClick");
        } catch (Throwable unused) {
        }
        this.mFeedsProd.m18191a(jSONObjectM17839Y);
    }

    @Override // com.baidu.mobads.sdk.api.EntryResponse
    public boolean isReady(Context context) {
        return this.mAdInfo != null && System.currentTimeMillis() - this.mAdInfo.m17870z() <= this.mAdInfo.m17825K();
    }

    @Override // com.baidu.mobads.sdk.api.EntryResponse
    public boolean isAdAvailable() {
        return this.mAdInfo != null && System.currentTimeMillis() - this.mAdInfo.m17870z() <= this.mAdInfo.m17825K();
    }

    public void onAdClick() {
        EntryResponse.EntryAdInteractionListener entryAdInteractionListener = this.mAdInteractionListener;
        if (entryAdInteractionListener != null) {
            entryAdInteractionListener.onAdClick();
        }
    }

    public void onADExposed() {
        EntryResponse.EntryAdInteractionListener entryAdInteractionListener = this.mAdInteractionListener;
        if (entryAdInteractionListener != null) {
            entryAdInteractionListener.onADExposed();
        }
    }

    public void onADExposureFailed(int i) {
        EntryResponse.EntryAdInteractionListener entryAdInteractionListener = this.mAdInteractionListener;
        if (entryAdInteractionListener != null) {
            entryAdInteractionListener.onADExposureFailed(i);
        }
    }

    public void onAdUnionClick() {
        EntryResponse.EntryAdInteractionListener entryAdInteractionListener = this.mAdInteractionListener;
        if (entryAdInteractionListener != null) {
            entryAdInteractionListener.onAdUnionClick();
        }
    }
}
