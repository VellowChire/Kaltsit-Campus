package com.byazt.rly;

import android.util.Pair;
import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p366fi.C7769a;
import com.byazt.p666sx.C10069a;
import com.byazt.p666sx.C10070dt;
import com.byazt.p666sx.C10071i;
import com.byazt.p666sx.C10072t;
import com.byazt.p666sx.C10073vf;
import com.byazt.p666sx.C10074w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CSJAdError;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.mediation.bridge.MediationAdClassLoader;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rly.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1394, 16})
public abstract class AbstractC9782vf {
    /* JADX INFO: renamed from: a */
    public abstract void mo32324a(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    /* JADX INFO: renamed from: dt */
    public abstract void mo32325dt(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    /* JADX INFO: renamed from: g */
    public abstract void mo32326g(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    /* JADX INFO: renamed from: i */
    public abstract void mo32327i(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    /* JADX INFO: renamed from: mj */
    public abstract void mo32328mj(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    /* JADX INFO: renamed from: t */
    public abstract void mo32329t(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    /* JADX INFO: renamed from: vf */
    public abstract Pair<Integer, String> mo32330vf(Exception exc);

    /* JADX INFO: renamed from: vf */
    public abstract void mo32331vf(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    /* JADX INFO: renamed from: vf */
    public abstract void mo32332vf(ValueSet valueSet, Function<SparseArray<Object>, Object> function, int i);

    /* JADX INFO: renamed from: w */
    public abstract void mo32333w(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    /* JADX INFO: renamed from: y */
    public abstract void mo32334y(ValueSet valueSet, Function<SparseArray<Object>, Object> function);

    /* JADX INFO: renamed from: vf */
    public TTAdNative m47153vf() {
        return new vf(this);
    }

    /* JADX INFO: renamed from: com.byazt.rly.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1394, 303})
    public static class vf implements TTAdNative {

        /* JADX INFO: renamed from: vf */
        public final AbstractC9782vf f44016vf;

        public vf(AbstractC9782vf abstractC9782vf) {
            this.f44016vf = abstractC9782vf;
        }

        /* JADX INFO: renamed from: vf */
        private ValueSet m47154vf(AdSlot adSlot) {
            C7714t c7714tM33660vf = C7714t.m33660vf(C7769a.m34233vf(adSlot));
            c7714tM33660vf.m33666vf(8302, MediationAdClassLoader.getInstance());
            return c7714tM33660vf.m33661a();
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadFeedAd(AdSlot adSlot, TTAdNative.FeedAdListener feedAdListener) {
            try {
                this.f44016vf.mo32331vf(m47154vf(adSlot), new C10069a(feedAdListener));
            } catch (Exception e) {
                if (feedAdListener != null) {
                    Pair<Integer, String> pairMo32330vf = this.f44016vf.mo32330vf(e);
                    feedAdListener.onError(((Integer) pairMo32330vf.first).intValue(), (String) pairMo32330vf.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadStream(AdSlot adSlot, TTAdNative.FeedAdListener feedAdListener) {
            try {
                this.f44016vf.mo32324a(m47154vf(adSlot), new C10069a(feedAdListener));
            } catch (Exception e) {
                if (feedAdListener != null) {
                    Pair<Integer, String> pairMo32330vf = this.f44016vf.mo32330vf(e);
                    feedAdListener.onError(((Integer) pairMo32330vf.first).intValue(), (String) pairMo32330vf.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadDrawFeedAd(AdSlot adSlot, TTAdNative.DrawFeedAdListener drawFeedAdListener) {
            try {
                this.f44016vf.mo32329t(m47154vf(adSlot), new C10073vf(drawFeedAdListener));
            } catch (Exception e) {
                if (drawFeedAdListener != null) {
                    Pair<Integer, String> pairMo32330vf = this.f44016vf.mo32330vf(e);
                    drawFeedAdListener.onError(((Integer) pairMo32330vf.first).intValue(), (String) pairMo32330vf.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadNativeAd(AdSlot adSlot, TTAdNative.NativeAdListener nativeAdListener) {
            try {
                this.f44016vf.mo32325dt(m47154vf(adSlot), new C10070dt(nativeAdListener));
            } catch (Exception e) {
                if (nativeAdListener != null) {
                    Pair<Integer, String> pairMo32330vf = this.f44016vf.mo32330vf(e);
                    nativeAdListener.onError(((Integer) pairMo32330vf.first).intValue(), (String) pairMo32330vf.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadSplashAd(AdSlot adSlot, TTAdNative.CSJSplashAdListener cSJSplashAdListener, int i) {
            try {
                this.f44016vf.mo32332vf(m47154vf(adSlot), new C9781a(cSJSplashAdListener), i);
            } catch (Exception e) {
                if (cSJSplashAdListener != null) {
                    final Pair<Integer, String> pairMo32330vf = this.f44016vf.mo32330vf(e);
                    cSJSplashAdListener.onSplashLoadFail(new CSJAdError() { // from class: com.byazt.rly.vf.vf.1
                        @Override // com.bytedance.sdk.openadsdk.CSJAdError
                        public int getCode() {
                            return ((Integer) pairMo32330vf.first).intValue();
                        }

                        @Override // com.bytedance.sdk.openadsdk.CSJAdError
                        public String getMsg() {
                            return (String) pairMo32330vf.second;
                        }
                    });
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadRewardVideoAd(AdSlot adSlot, TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
            try {
                this.f44016vf.mo32327i(m47154vf(adSlot), new C10074w(rewardVideoAdListener));
            } catch (Exception e) {
                if (rewardVideoAdListener != null) {
                    Pair<Integer, String> pairMo32330vf = this.f44016vf.mo32330vf(e);
                    rewardVideoAdListener.onError(((Integer) pairMo32330vf.first).intValue(), (String) pairMo32330vf.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadFullScreenVideoAd(AdSlot adSlot, TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
            try {
                this.f44016vf.mo32333w(m47154vf(adSlot), new C10072t(fullScreenVideoAdListener));
            } catch (Exception e) {
                if (fullScreenVideoAdListener != null) {
                    Pair<Integer, String> pairMo32330vf = this.f44016vf.mo32330vf(e);
                    fullScreenVideoAdListener.onError(((Integer) pairMo32330vf.first).intValue(), (String) pairMo32330vf.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadNativeExpressAd(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
            try {
                this.f44016vf.mo32328mj(m47154vf(adSlot), new C10071i(nativeExpressAdListener));
            } catch (Exception e) {
                if (nativeExpressAdListener != null) {
                    Pair<Integer, String> pairMo32330vf = this.f44016vf.mo32330vf(e);
                    nativeExpressAdListener.onError(((Integer) pairMo32330vf.first).intValue(), (String) pairMo32330vf.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadExpressDrawFeedAd(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
            try {
                this.f44016vf.mo32334y(m47154vf(adSlot), new C10071i(nativeExpressAdListener));
            } catch (Exception e) {
                if (nativeExpressAdListener != null) {
                    Pair<Integer, String> pairMo32330vf = this.f44016vf.mo32330vf(e);
                    nativeExpressAdListener.onError(((Integer) pairMo32330vf.first).intValue(), (String) pairMo32330vf.second);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative
        public void loadBannerExpressAd(AdSlot adSlot, TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
            try {
                this.f44016vf.mo32326g(m47154vf(adSlot), new C10071i(nativeExpressAdListener));
            } catch (Exception e) {
                if (nativeExpressAdListener != null) {
                    Pair<Integer, String> pairMo32330vf = this.f44016vf.mo32330vf(e);
                    nativeExpressAdListener.onError(((Integer) pairMo32330vf.first).intValue(), (String) pairMo32330vf.second);
                }
            }
        }
    }
}
