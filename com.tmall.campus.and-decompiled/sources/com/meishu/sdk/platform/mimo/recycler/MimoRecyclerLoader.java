package com.meishu.sdk.platform.mimo.recycler;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.recycler.InterfaceC15928a;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.csj.CSJPlatformError;
import com.meishu.sdk.platform.mimo.MimoPlatformError;
import com.miui.zeus.mimo.sdk.NativeAd;
import com.miui.zeus.mimo.sdk.NativeAdData;
import com.miui.zeus.mimo.sdk.TemplateAd;
import java.util.ArrayList;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes5.dex */
public class MimoRecyclerLoader extends BasePlatformLoader<RecyclerMixAdLoader, InterfaceC15928a> {
    private static final String TAG = "MimoRecyclerLoader";

    public MimoRecyclerLoader(RecyclerMixAdLoader recyclerMixAdLoader, SdkAdInfo sdkAdInfo) {
        super(recyclerMixAdLoader, sdkAdInfo);
    }

    private void loadFeed() {
        final NativeAd nativeAd = new NativeAd();
        Log.e(TAG, "loadFeed");
        nativeAd.load(this.sdkAdInfo.getPid(), new NativeAd.NativeAdLoadListener() { // from class: com.meishu.sdk.platform.mimo.recycler.MimoRecyclerLoader.2
            public void onAdLoadFailed(int i, String str) {
                LogUtil.m71804i(MimoRecyclerLoader.TAG, "onAdLoadFailed" + i + ResponseProtocolType.COMMENT + str);
                new MimoPlatformError(str, Integer.valueOf(i), MimoRecyclerLoader.this.getSdkAdInfo()).post(MimoRecyclerLoader.this.loadListener);
            }

            public void onAdLoadSuccess(final NativeAdData nativeAdData) {
                LogUtil.m71804i(MimoRecyclerLoader.TAG, "NativeAd.onAdLoadSuccess");
                new Handler(Looper.getMainLooper()).post(new RunnableC16036l() { // from class: com.meishu.sdk.platform.mimo.recycler.MimoRecyclerLoader.2.1
                    @Override // com.meishu.sdk.core.safe.RunnableC16036l
                    public void safeRun() {
                        if (MimoRecyclerLoader.this.getLoaderListener() != null) {
                            ArrayList arrayList = new ArrayList();
                            C164562 c164562 = C164562.this;
                            arrayList.add(new MimoRecyclerAd(nativeAd, nativeAdData, MimoRecyclerLoader.this));
                            if (MimoRecyclerLoader.this.getLoaderListener() != null) {
                                MimoRecyclerLoader.this.getLoaderListener().onAdLoaded(arrayList);
                                MimoRecyclerLoader.this.getLoaderListener().onAdReady(arrayList);
                            }
                        }
                    }
                });
            }
        });
    }

    private void loadPreRender() {
        final TemplateAd templateAd = new TemplateAd();
        templateAd.load(this.sdkAdInfo.getPid(), new TemplateAd.TemplateAdLoadListener() { // from class: com.meishu.sdk.platform.mimo.recycler.MimoRecyclerLoader.1
            public void onAdLoadFailed(int i, String str) {
                LogUtil.m71804i(MimoRecyclerLoader.TAG, "TemplateAd.onAdLoadFailed" + i + ResponseProtocolType.COMMENT + str);
                new MimoPlatformError(str, Integer.valueOf(i), MimoRecyclerLoader.this.getSdkAdInfo()).post(MimoRecyclerLoader.this.loadListener);
            }

            public void onAdLoaded() {
                LogUtil.m71804i(MimoRecyclerLoader.TAG, "TemplateAd.onAdLoaded");
                new Handler(Looper.getMainLooper()).post(new RunnableC16036l() { // from class: com.meishu.sdk.platform.mimo.recycler.MimoRecyclerLoader.1.1
                    @Override // com.meishu.sdk.core.safe.RunnableC16036l
                    public void safeRun() {
                        StringBuilder sbM71655a = C15897a.m71655a("loadFeedAd success,主线程： ");
                        sbM71655a.append(Thread.currentThread());
                        Log.e(MimoRecyclerLoader.TAG, sbM71655a.toString());
                        if (MimoRecyclerLoader.this.getLoaderListener() != null) {
                            ArrayList arrayList = new ArrayList();
                            C164551 c164551 = C164551.this;
                            arrayList.add(new MimoRecyclerAd(templateAd, MimoRecyclerLoader.this));
                            if (MimoRecyclerLoader.this.getLoaderListener() != null) {
                                MimoRecyclerLoader.this.getLoaderListener().onAdLoaded(arrayList);
                                MimoRecyclerLoader.this.getLoaderListener().onAdReady(arrayList);
                            }
                        }
                    }
                });
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0054, code lost:
    
        if (r0 == 100000) goto L14;
     */
    @Override // com.meishu.sdk.core.loader.IAdLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void loadAd() {
        C16063a0.m71815a(((RecyclerMixAdLoader) this.adLoader).getContext(), C16088i0.m71902a(getSdkAdInfo().getReq()), new C16087i());
        int adPatternType = getAdLoader().getAdPatternType();
        if (adPatternType == 200000) {
            int drawing = getSdkAdInfo().getDrawing();
            if (drawing != 1) {
                if (drawing != 2) {
                    new CSJPlatformError("信息流模式不支持", -1, getSdkAdInfo()).post(this.loadListener);
                    return;
                }
                loadPreRender();
                return;
            }
            loadFeed();
        }
    }
}
