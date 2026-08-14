package com.kwad.components.core;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.p890ad.p892b.InterfaceC13026a;
import com.kwad.components.p890ad.p892b.InterfaceC13030b;
import com.kwad.components.p890ad.p892b.InterfaceC13031c;
import com.kwad.components.p890ad.p892b.InterfaceC13032d;
import com.kwad.components.p890ad.p892b.InterfaceC13033e;
import com.kwad.components.p890ad.p892b.InterfaceC13034f;
import com.kwad.components.p890ad.p892b.InterfaceC13035g;
import com.kwad.components.p890ad.p892b.InterfaceC13036h;
import com.kwad.components.p890ad.p892b.InterfaceC13037i;
import com.kwad.components.p890ad.p908f.C13102a;
import com.kwad.sdk.C15337f;
import com.kwad.sdk.C15471n;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsBannerAd;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.api.KsExitInstallListener;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsFullScreenVideoAd;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13570b implements KsLoadManager {
    @Override // com.kwad.sdk.api.KsLoadManager
    public final String getBidRequestToken(KsScene ksScene) {
        InterfaceC13030b interfaceC13030b = (InterfaceC13030b) C14513d.m67002f(InterfaceC13030b.class);
        if (interfaceC13030b != null) {
            return interfaceC13030b.getBidRequestToken(ksScene);
        }
        return "";
    }

    @Override // com.kwad.sdk.api.KsLoadManager
    public final String getBidRequestTokenV2(KsScene ksScene) {
        InterfaceC13030b interfaceC13030b = (InterfaceC13030b) C14513d.m67002f(InterfaceC13030b.class);
        if (interfaceC13030b != null) {
            return interfaceC13030b.getBidRequestTokenV2(ksScene);
        }
        return "";
    }

    @Override // com.kwad.sdk.api.KsLoadManager
    public final boolean showInstallDialog(Activity activity, KsExitInstallListener ksExitInstallListener) {
        InterfaceC13030b interfaceC13030b = (InterfaceC13030b) C14513d.m67002f(InterfaceC13030b.class);
        if (interfaceC13030b != null) {
            return interfaceC13030b.showInstallDialog(activity, ksExitInstallListener);
        }
        return false;
    }

    @Override // com.kwad.sdk.api.KsLoadManager
    public final void loadFullScreenVideoAd(final KsScene ksScene, @NonNull final KsLoadManager.FullScreenVideoAdListener fullScreenVideoAdListener) {
        try {
            if (!m62969oD()) {
                C15085e c15085e = C15085e.aTn;
                fullScreenVideoAdListener.onError(c15085e.errorCode, c15085e.msg);
                return;
            }
            InterfaceC13033e interfaceC13033e = (InterfaceC13033e) C14513d.m67002f(InterfaceC13033e.class);
            final KsLoadManager.FullScreenVideoAdListener fullScreenVideoAdListener2 = new KsLoadManager.FullScreenVideoAdListener() { // from class: com.kwad.components.core.b.1
                @Override // com.kwad.sdk.api.KsLoadManager.FullScreenVideoAdListener
                public final void onError(int i, String str) {
                    fullScreenVideoAdListener.onError(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.FullScreenVideoAdListener
                public final void onFullScreenVideoResult(@Nullable List<KsFullScreenVideoAd> list) {
                    fullScreenVideoAdListener.onFullScreenVideoResult(list);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.FullScreenVideoAdListener
                public final void onFullScreenVideoAdLoad(@Nullable List<KsFullScreenVideoAd> list) {
                    fullScreenVideoAdListener.onFullScreenVideoAdLoad(list);
                }
            };
            if (interfaceC13033e != null) {
                interfaceC13033e.loadFullScreenVideoAd(ksScene, fullScreenVideoAdListener2);
            } else {
                m62968a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.core.b.12
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(Boolean bool) {
                        InterfaceC13033e interfaceC13033e2 = (InterfaceC13033e) C14513d.m67002f(InterfaceC13033e.class);
                        if (bool.booleanValue() && interfaceC13033e2 != null) {
                            interfaceC13033e2.loadFullScreenVideoAd(ksScene, fullScreenVideoAdListener2);
                        } else if (C13102a.f55364pe.booleanValue()) {
                            C15085e c15085e2 = C15085e.aTb;
                            fullScreenVideoAdListener.onError(c15085e2.errorCode, c15085e2.msg);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            C15085e c15085e2 = C15085e.aTj;
            fullScreenVideoAdListener.onError(c15085e2.errorCode, c15085e2.msg);
        }
    }

    @Override // com.kwad.sdk.api.KsLoadManager
    public final void loadRewardVideoAd(final KsScene ksScene, @NonNull final KsLoadManager.RewardVideoAdListener rewardVideoAdListener) {
        try {
            if (!m62969oD()) {
                C15085e c15085e = C15085e.aTn;
                rewardVideoAdListener.onError(c15085e.errorCode, c15085e.msg);
                return;
            }
            InterfaceC13036h interfaceC13036h = (InterfaceC13036h) C14513d.m67002f(InterfaceC13036h.class);
            final KsLoadManager.RewardVideoAdListener rewardVideoAdListener2 = new KsLoadManager.RewardVideoAdListener() { // from class: com.kwad.components.core.b.15
                @Override // com.kwad.sdk.api.KsLoadManager.RewardVideoAdListener
                public final void onError(int i, String str) {
                    rewardVideoAdListener.onError(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.RewardVideoAdListener
                public final void onRewardVideoResult(@Nullable List<KsRewardVideoAd> list) {
                    rewardVideoAdListener.onRewardVideoResult(list);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.RewardVideoAdListener
                public final void onRewardVideoAdLoad(@Nullable List<KsRewardVideoAd> list) {
                    rewardVideoAdListener.onRewardVideoAdLoad(list);
                }
            };
            if (interfaceC13036h != null) {
                interfaceC13036h.loadRewardVideoAd(ksScene, rewardVideoAdListener2);
            } else {
                m62968a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.core.b.16
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(Boolean bool) {
                        InterfaceC13036h interfaceC13036h2 = (InterfaceC13036h) C14513d.m67002f(InterfaceC13036h.class);
                        if (bool.booleanValue() && interfaceC13036h2 != null) {
                            interfaceC13036h2.loadRewardVideoAd(ksScene, rewardVideoAdListener2);
                        } else if (C13102a.f55364pe.booleanValue()) {
                            C15085e c15085e2 = C15085e.aTb;
                            rewardVideoAdListener.onError(c15085e2.errorCode, c15085e2.msg);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            C15085e c15085e2 = C15085e.aTj;
            rewardVideoAdListener.onError(c15085e2.errorCode, c15085e2.msg);
        }
    }

    @Override // com.kwad.sdk.api.KsLoadManager
    public final void loadFeedAd(final KsScene ksScene, @NonNull final KsLoadManager.FeedAdListener feedAdListener) {
        try {
            if (!m62969oD()) {
                C15085e c15085e = C15085e.aTn;
                feedAdListener.onError(c15085e.errorCode, c15085e.msg);
                return;
            }
            InterfaceC13032d interfaceC13032d = (InterfaceC13032d) C14513d.m67002f(InterfaceC13032d.class);
            final KsLoadManager.FeedAdListener feedAdListener2 = new KsLoadManager.FeedAdListener() { // from class: com.kwad.components.core.b.17
                @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
                public final void onError(int i, String str) {
                    feedAdListener.onError(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
                public final void onFeedAdLoad(@Nullable List<KsFeedAd> list) {
                    feedAdListener.onFeedAdLoad(list);
                }
            };
            if (interfaceC13032d != null) {
                interfaceC13032d.loadFeedAd(ksScene, feedAdListener2);
            } else {
                m62968a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.core.b.18
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(Boolean bool) {
                        InterfaceC13032d interfaceC13032d2 = (InterfaceC13032d) C14513d.m67002f(InterfaceC13032d.class);
                        if (bool.booleanValue() && interfaceC13032d2 != null) {
                            interfaceC13032d2.loadFeedAd(ksScene, feedAdListener2);
                        } else if (C13102a.f55364pe.booleanValue()) {
                            C15085e c15085e2 = C15085e.aTb;
                            feedAdListener.onError(c15085e2.errorCode, c15085e2.msg);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            C15085e c15085e2 = C15085e.aTj;
            feedAdListener.onError(c15085e2.errorCode, c15085e2.msg);
        }
    }

    @Override // com.kwad.sdk.api.KsLoadManager
    public final void loadConfigFeedAd(final KsScene ksScene, @NonNull final KsLoadManager.FeedAdListener feedAdListener) {
        try {
            if (!m62969oD()) {
                C15085e c15085e = C15085e.aTn;
                feedAdListener.onError(c15085e.errorCode, c15085e.msg);
                return;
            }
            InterfaceC13032d interfaceC13032d = (InterfaceC13032d) C14513d.m67002f(InterfaceC13032d.class);
            final KsLoadManager.FeedAdListener feedAdListener2 = new KsLoadManager.FeedAdListener() { // from class: com.kwad.components.core.b.19
                @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
                public final void onError(int i, String str) {
                    feedAdListener.onError(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
                public final void onFeedAdLoad(@Nullable List<KsFeedAd> list) {
                    feedAdListener.onFeedAdLoad(list);
                }
            };
            if (interfaceC13032d != null) {
                interfaceC13032d.loadConfigFeedAd(ksScene, feedAdListener2);
            } else {
                m62968a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.core.b.20
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(Boolean bool) {
                        InterfaceC13032d interfaceC13032d2 = (InterfaceC13032d) C14513d.m67002f(InterfaceC13032d.class);
                        if (bool.booleanValue() && interfaceC13032d2 != null) {
                            interfaceC13032d2.loadConfigFeedAd(ksScene, feedAdListener2);
                        } else if (C13102a.f55364pe.booleanValue()) {
                            C15085e c15085e2 = C15085e.aTb;
                            feedAdListener.onError(c15085e2.errorCode, c15085e2.msg);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            C15085e c15085e2 = C15085e.aTj;
            feedAdListener.onError(c15085e2.errorCode, c15085e2.msg);
        }
    }

    @Override // com.kwad.sdk.api.KsLoadManager
    public final void loadDrawAd(final KsScene ksScene, @NonNull final KsLoadManager.DrawAdListener drawAdListener) {
        try {
            if (!m62969oD()) {
                C15085e c15085e = C15085e.aTn;
                drawAdListener.onError(c15085e.errorCode, c15085e.msg);
                return;
            }
            InterfaceC13031c interfaceC13031c = (InterfaceC13031c) C14513d.m67002f(InterfaceC13031c.class);
            final KsLoadManager.DrawAdListener drawAdListener2 = new KsLoadManager.DrawAdListener() { // from class: com.kwad.components.core.b.21
                @Override // com.kwad.sdk.api.KsLoadManager.DrawAdListener
                public final void onError(int i, String str) {
                    drawAdListener.onError(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.DrawAdListener
                public final void onDrawAdLoad(@Nullable List<KsDrawAd> list) {
                    drawAdListener.onDrawAdLoad(list);
                }
            };
            if (interfaceC13031c != null) {
                interfaceC13031c.loadDrawAd(ksScene, drawAdListener2);
            } else {
                m62968a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.core.b.2
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(Boolean bool) {
                        InterfaceC13031c interfaceC13031c2 = (InterfaceC13031c) C14513d.m67002f(InterfaceC13031c.class);
                        if (bool.booleanValue() && interfaceC13031c2 != null) {
                            interfaceC13031c2.loadDrawAd(ksScene, drawAdListener2);
                        } else if (C13102a.f55364pe.booleanValue()) {
                            C15085e c15085e2 = C15085e.aTb;
                            drawAdListener.onError(c15085e2.errorCode, c15085e2.msg);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            C15085e c15085e2 = C15085e.aTj;
            drawAdListener.onError(c15085e2.errorCode, c15085e2.msg);
        }
    }

    @Override // com.kwad.sdk.api.KsLoadManager
    public final void loadNativeAd(final KsScene ksScene, @NonNull final KsLoadManager.NativeAdListener nativeAdListener) {
        try {
            if (!m62969oD()) {
                C15085e c15085e = C15085e.aTn;
                nativeAdListener.onError(c15085e.errorCode, c15085e.msg);
                return;
            }
            InterfaceC13035g interfaceC13035g = (InterfaceC13035g) C14513d.m67002f(InterfaceC13035g.class);
            final KsLoadManager.NativeAdListener nativeAdListener2 = new KsLoadManager.NativeAdListener() { // from class: com.kwad.components.core.b.3
                @Override // com.kwad.sdk.api.KsLoadManager.NativeAdListener
                public final void onError(int i, String str) {
                    nativeAdListener.onError(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.NativeAdListener
                public final void onNativeAdLoad(@Nullable List<KsNativeAd> list) {
                    nativeAdListener.onNativeAdLoad(list);
                }
            };
            if (interfaceC13035g != null) {
                interfaceC13035g.loadNativeAd(ksScene, nativeAdListener2);
            } else {
                m62968a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.core.b.4
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(Boolean bool) {
                        InterfaceC13035g interfaceC13035g2 = (InterfaceC13035g) C14513d.m67002f(InterfaceC13035g.class);
                        if (bool.booleanValue() && interfaceC13035g2 != null) {
                            interfaceC13035g2.loadNativeAd(ksScene, nativeAdListener2);
                        } else if (C13102a.f55364pe.booleanValue()) {
                            C15085e c15085e2 = C15085e.aTb;
                            nativeAdListener.onError(c15085e2.errorCode, c15085e2.msg);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            C15085e c15085e2 = C15085e.aTj;
            nativeAdListener.onError(c15085e2.errorCode, c15085e2.msg);
        }
    }

    @Override // com.kwad.sdk.api.KsLoadManager
    public final void loadNativeAd(final String str, @NonNull final KsLoadManager.NativeAdListener nativeAdListener) {
        try {
            if (!m62969oD()) {
                C15085e c15085e = C15085e.aTn;
                nativeAdListener.onError(c15085e.errorCode, c15085e.msg);
                return;
            }
            InterfaceC13035g interfaceC13035g = (InterfaceC13035g) C14513d.m67002f(InterfaceC13035g.class);
            final KsLoadManager.NativeAdListener nativeAdListener2 = new KsLoadManager.NativeAdListener() { // from class: com.kwad.components.core.b.5
                @Override // com.kwad.sdk.api.KsLoadManager.NativeAdListener
                public final void onError(int i, String str2) {
                    nativeAdListener.onError(i, str2);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.NativeAdListener
                public final void onNativeAdLoad(@Nullable List<KsNativeAd> list) {
                    nativeAdListener.onNativeAdLoad(list);
                }
            };
            if (interfaceC13035g != null) {
                interfaceC13035g.loadNativeAd(str, nativeAdListener2);
            } else {
                m62968a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.core.b.6
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(Boolean bool) {
                        InterfaceC13035g interfaceC13035g2 = (InterfaceC13035g) C14513d.m67002f(InterfaceC13035g.class);
                        if (bool.booleanValue() && interfaceC13035g2 != null) {
                            interfaceC13035g2.loadNativeAd(str, nativeAdListener2);
                        } else if (C13102a.f55364pe.booleanValue()) {
                            C15085e c15085e2 = C15085e.aTb;
                            nativeAdListener.onError(c15085e2.errorCode, c15085e2.msg);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            C15085e c15085e2 = C15085e.aTj;
            nativeAdListener.onError(c15085e2.errorCode, c15085e2.msg);
        }
    }

    @Override // com.kwad.sdk.api.KsLoadManager
    public final void loadBannerAd(final KsScene ksScene, @NonNull final KsLoadManager.BannerAdListener bannerAdListener) {
        try {
            if (!m62969oD()) {
                C15085e c15085e = C15085e.aTn;
                bannerAdListener.onError(c15085e.errorCode, c15085e.msg);
                return;
            }
            InterfaceC13026a interfaceC13026a = (InterfaceC13026a) C14513d.m67002f(InterfaceC13026a.class);
            final KsLoadManager.BannerAdListener bannerAdListener2 = new KsLoadManager.BannerAdListener() { // from class: com.kwad.components.core.b.7
                @Override // com.kwad.sdk.api.KsLoadManager.BannerAdListener
                public final void onError(int i, String str) {
                    bannerAdListener.onError(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.BannerAdListener
                public final void onBannerAdLoad(@Nullable KsBannerAd ksBannerAd) {
                    bannerAdListener.onBannerAdLoad(ksBannerAd);
                }
            };
            if (interfaceC13026a != null) {
                interfaceC13026a.loadBannerAd(ksScene, bannerAdListener2);
            } else {
                m62968a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.core.b.8
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(Boolean bool) {
                        InterfaceC13026a interfaceC13026a2 = (InterfaceC13026a) C14513d.m67002f(InterfaceC13026a.class);
                        if (bool.booleanValue() && interfaceC13026a2 != null) {
                            interfaceC13026a2.loadBannerAd(ksScene, bannerAdListener2);
                        } else if (C13102a.f55364pe.booleanValue()) {
                            C15085e c15085e2 = C15085e.aTb;
                            bannerAdListener.onError(c15085e2.errorCode, c15085e2.msg);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            C15085e c15085e2 = C15085e.aTj;
            bannerAdListener.onError(c15085e2.errorCode, c15085e2.msg);
        }
    }

    @Override // com.kwad.sdk.api.KsLoadManager
    public final void loadSplashScreenAd(@NonNull final KsScene ksScene, @NonNull final KsLoadManager.SplashScreenAdListener splashScreenAdListener) {
        try {
            if (!m62969oD()) {
                C15085e c15085e = C15085e.aTn;
                splashScreenAdListener.onError(c15085e.errorCode, c15085e.msg);
                return;
            }
            InterfaceC13037i interfaceC13037i = (InterfaceC13037i) C14513d.m67002f(InterfaceC13037i.class);
            final KsLoadManager.SplashScreenAdListener splashScreenAdListener2 = new KsLoadManager.SplashScreenAdListener() { // from class: com.kwad.components.core.b.9
                @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
                public final void onError(int i, String str) {
                    splashScreenAdListener.onError(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
                public final void onRequestResult(int i) {
                    splashScreenAdListener.onRequestResult(i);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
                public final void onSplashScreenAdLoad(@Nullable KsSplashScreenAd ksSplashScreenAd) {
                    splashScreenAdListener.onSplashScreenAdLoad(ksSplashScreenAd);
                }
            };
            if (interfaceC13037i != null) {
                interfaceC13037i.loadSplashScreenAd(ksScene, splashScreenAdListener2);
            } else {
                m62968a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.core.b.10
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(Boolean bool) {
                        InterfaceC13037i interfaceC13037i2 = (InterfaceC13037i) C14513d.m67002f(InterfaceC13037i.class);
                        if (bool.booleanValue() && interfaceC13037i2 != null) {
                            interfaceC13037i2.loadSplashScreenAd(ksScene, splashScreenAdListener2);
                        } else if (C13102a.f55364pe.booleanValue()) {
                            C15085e c15085e2 = C15085e.aTb;
                            splashScreenAdListener.onError(c15085e2.errorCode, c15085e2.msg);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            C15085e c15085e2 = C15085e.aTj;
            splashScreenAdListener.onError(c15085e2.errorCode, c15085e2.msg);
        }
    }

    @Override // com.kwad.sdk.api.KsLoadManager
    public final void loadInterstitialAd(@NonNull final KsScene ksScene, @NonNull final KsLoadManager.InterstitialAdListener interstitialAdListener) {
        try {
            if (!m62969oD()) {
                C15085e c15085e = C15085e.aTn;
                interstitialAdListener.onError(c15085e.errorCode, c15085e.msg);
                return;
            }
            InterfaceC13034f interfaceC13034f = (InterfaceC13034f) C14513d.m67002f(InterfaceC13034f.class);
            final KsLoadManager.InterstitialAdListener interstitialAdListener2 = new KsLoadManager.InterstitialAdListener() { // from class: com.kwad.components.core.b.11
                @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
                public final void onError(int i, String str) {
                    interstitialAdListener.onError(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
                public final void onRequestResult(int i) {
                    interstitialAdListener.onRequestResult(i);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
                public final void onInterstitialAdLoad(@Nullable List<KsInterstitialAd> list) {
                    interstitialAdListener.onInterstitialAdLoad(list);
                }
            };
            if (interfaceC13034f != null) {
                interfaceC13034f.loadInterstitialAd(ksScene, interstitialAdListener2);
            } else {
                m62968a(new InterfaceC15341a<Boolean>() { // from class: com.kwad.components.core.b.13
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(Boolean bool) {
                        InterfaceC13034f interfaceC13034f2 = (InterfaceC13034f) C14513d.m67002f(InterfaceC13034f.class);
                        if (bool.booleanValue() && interfaceC13034f2 != null) {
                            interfaceC13034f2.loadInterstitialAd(ksScene, interstitialAdListener2);
                        } else if (C13102a.f55364pe.booleanValue()) {
                            C15085e c15085e2 = C15085e.aTb;
                            interstitialAdListener.onError(c15085e2.errorCode, c15085e2.msg);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            C15085e c15085e2 = C15085e.aTj;
            interstitialAdListener.onError(c15085e2.errorCode, c15085e2.msg);
        }
    }

    /* JADX INFO: renamed from: oD */
    private static boolean m62969oD() {
        return C15472o.m70427Gs().m70452Gu();
    }

    /* JADX INFO: renamed from: a */
    private void m62968a(final InterfaceC15341a<Boolean> interfaceC15341a) {
        if (C15472o.m70427Gs().m70449GV()) {
            interfaceC15341a.accept(Boolean.TRUE);
        } else {
            C15337f.m69911a(new C15471n() { // from class: com.kwad.components.core.b.14
                @Override // com.kwad.sdk.C15471n, com.kwad.sdk.InterfaceC15437m
                /* JADX INFO: renamed from: M */
                public final void mo59045M() {
                    interfaceC15341a.accept(Boolean.TRUE);
                    m70405Gr();
                }

                @Override // com.kwad.sdk.C15471n, com.kwad.sdk.InterfaceC15437m
                /* JADX INFO: renamed from: N */
                public final void mo59046N() {
                    interfaceC15341a.accept(Boolean.FALSE);
                    m70405Gr();
                }
            });
        }
    }
}
