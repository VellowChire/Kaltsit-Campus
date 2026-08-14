package com.byazt.p335du;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import com.byazt.evl.C7713a;
import com.byazt.evl.C7714t;
import com.byazt.p351en.C7654vf;
import com.byazt.p366fi.C7769a;
import com.byazt.p366fi.C7772vf;
import com.byazt.p398gu.C8063vf;
import com.byazt.p555nx.C9256dt;
import com.byazt.p555nx.InterfaceC9258t;
import com.byazt.p591pq.TTDownloadField;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p761xb.C10645t;
import com.byazt.p801yy.C11024a;
import com.byazt.rly.AbstractC9782vf;
import com.byazt.uzl.C10298t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.Loader;
import com.bykv.p828vk.openvk.api.proto.Manager;
import com.bykv.p828vk.openvk.api.proto.Result;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.AdConfig;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ExitInstallListener;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.mediation.bridge.init.MediationInitCLassLoader;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.du.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 978, 16})
public abstract class AbstractC7564vf {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f32052a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public TTAdSdk.InitCallback f32053vf;

    /* JADX INFO: renamed from: com.byazt.du.vf$a */
    public interface a<T> {
        /* JADX INFO: renamed from: vf */
        void mo32322vf(T t);
    }

    /* JADX INFO: renamed from: com.byazt.du.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 978, 303})
    public static abstract class vf<T> {
        private vf() {
        }

        /* JADX INFO: renamed from: vf */
        public abstract void mo32348vf(a<T> aVar, int i);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo32310a(Context context, C7714t c7714t);

    /* JADX INFO: renamed from: a */
    public abstract boolean mo32312a();

    /* JADX INFO: renamed from: a */
    public boolean mo32313a(Context context, AdConfig adConfig, TTAdSdk.InitCallback initCallback) {
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public abstract InterfaceC9258t mo32314dt();

    /* JADX INFO: renamed from: t */
    public abstract t mo32315t();

    /* JADX INFO: renamed from: vf */
    public void mo32316vf(int i2, Result result) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo32319vf(Result result) {
    }

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo32321vf(Context context, C7714t c7714t);

    /* JADX INFO: renamed from: vf */
    public boolean m32320vf() {
        return this.f32052a.get();
    }

    /* JADX INFO: renamed from: vf */
    public void m32317vf(final Context context, AdConfig adConfig, TTAdSdk.InitCallback initCallback) {
        if (C7562i.m32307vf()) {
            if (initCallback != null) {
                initCallback.fail(4209, "init csj sdk fail, that only support android os >= android 7.0（API-24）");
                return;
            }
            return;
        }
        C9256dt.instance().setBridgeFactory(mo32314dt());
        if (mo32313a(context, adConfig, initCallback)) {
            this.f32053vf = initCallback;
            this.f32052a.set(false);
            final C7714t c7714tM33660vf = C7714t.m33660vf(C7772vf.m34258vf(adConfig));
            m32309vf(adConfig, c7714tM33660vf);
            c7714tM33660vf.m33665vf(1, SystemClock.elapsedRealtime());
            c7714tM33660vf.m33667vf(5, "main");
            c7714tM33660vf.m33668vf(4, true);
            c7714tM33660vf.m33664vf(6, 1000);
            c7714tM33660vf.m33664vf(10, 7611);
            c7714tM33660vf.m33667vf(11, "7.6.1.1");
            c7714tM33660vf.m33667vf(12, "com.byted.pangle");
            c7714tM33660vf.m33668vf(14, true);
            c7714tM33660vf.m33668vf(26, C10298t.m50359t());
            c7714tM33660vf.m33666vf(16, C9256dt.instance());
            c7714tM33660vf.m33666vf(17, C7654vf.m33164vf().m33165a());
            Thread threadCurrentThread = Thread.currentThread();
            c7714tM33660vf.m33667vf(2, threadCurrentThread.getName());
            c7714tM33660vf.m33664vf(3, threadCurrentThread.getPriority());
            c7714tM33660vf.m33666vf(15, new dt());
            c7714tM33660vf.m33666vf(8301, new MediationInitCLassLoader());
            if (!mo32321vf(context, c7714tM33660vf)) {
                C7654vf.m33164vf().m33168vf(new Runnable() { // from class: com.byazt.du.vf.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC7564vf.this.mo32310a(context, c7714tM33660vf);
                    }
                });
            }
            mo32315t().m32347vf(true);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32309vf(AdConfig adConfig, C7714t c7714t) {
        long j;
        Map<String, Object> initExtra;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (adConfig == null || (initExtra = adConfig.getInitExtra()) == null) {
            j = jElapsedRealtime;
        } else {
            Object obj = initExtra.get("csj_b_st_ts");
            long jLongValue = obj instanceof Long ? ((Long) obj).longValue() : jElapsedRealtime;
            Object obj2 = initExtra.get("csj_c_i_ts");
            if (obj2 instanceof Long) {
                jElapsedRealtime = ((Long) obj2).longValue();
            }
            long j2 = jElapsedRealtime;
            jElapsedRealtime = jLongValue;
            j = j2;
        }
        c7714t.m33665vf(25, jElapsedRealtime);
        c7714t.m33665vf(24, j);
    }

    /* JADX INFO: renamed from: vf */
    public void m32318vf(Manager manager, boolean z) {
        C7565w.m32350a("_tt_ad_sdk_", "update manager");
        mo32315t().m32344vf(manager, z);
        mo32315t().register(C9256dt.instance());
    }

    /* JADX INFO: renamed from: a */
    public void m32311a(Result result) {
        mo32319vf(result);
        if (!this.f32052a.compareAndSet(false, true)) {
            C7565w.m32353dt("_tt_ad_sdk_", "finishInit callback already invoked, skip");
            return;
        }
        if (result.isSuccess()) {
            C7565w.m32350a("_tt_ad_sdk_", "init sdk success ");
            TTAdSdk.InitCallback initCallback = this.f32053vf;
            if (initCallback != null) {
                initCallback.success();
            }
        } else {
            C7565w.m32355i("_tt_ad_sdk_", "int sdk failed, code: " + result.code() + ", message: " + result.message());
            TTAdSdk.InitCallback initCallback2 = this.f32053vf;
            if (initCallback2 != null) {
                initCallback2.fail(result.code(), result.message() != null ? result.message() : "");
            }
        }
        this.f32053vf = null;
    }

    /* JADX INFO: renamed from: com.byazt.du.vf$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, 978, 1292})
    public class dt implements Function<SparseArray<Object>, Object> {
        private dt() {
        }

        @Override // java.util.function.Function
        public Object apply(SparseArray<Object> sparseArray) {
            SparseArray sparseArray2;
            if (sparseArray == null || (sparseArray2 = (SparseArray) C7714t.m33660vf(sparseArray).m33661a().objectValue(-99999979, SparseArray.class)) == null) {
                return null;
            }
            ValueSet valueSetM33661a = C7714t.m33660vf((SparseArray<Object>) sparseArray2).m33661a();
            Result resultM33653a = C7713a.m33652vf().m33654vf(valueSetM33661a.intValue(-999900)).m33656vf(valueSetM33661a.stringValue(-999901)).m33657vf(valueSetM33661a.booleanValue(-999903)).m33655vf(C7714t.m33660vf((SparseArray<Object>) valueSetM33661a.objectValue(-999902, SparseArray.class)).m33661a()).m33653a();
            if (resultM33653a.isSuccess()) {
                AbstractC7564vf.this.mo32316vf(1, resultM33653a);
            }
            AbstractC7564vf.this.m32311a(resultM33653a);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.du.vf$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 978, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE})
    public static abstract class t implements TTAdManager {

        /* JADX INFO: renamed from: a */
        public volatile Manager f32090a;

        /* JADX INFO: renamed from: dt */
        public volatile boolean f32091dt;

        /* JADX INFO: renamed from: i */
        public Map<a<Manager>, Object> f32092i = new WeakHashMap();

        /* JADX INFO: renamed from: t */
        public volatile boolean f32093t;

        /* JADX INFO: renamed from: vf */
        public volatile Manager f32094vf;

        /* JADX INFO: renamed from: vf */
        public Object mo32345vf(Object obj) {
            return obj;
        }

        /* JADX INFO: renamed from: vf */
        public void mo32346vf(Throwable th) {
        }

        /* JADX INFO: renamed from: vf */
        public void m32347vf(boolean z) {
            this.f32093t = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public void m32344vf(Manager manager, boolean z) {
            if (C7562i.m32307vf()) {
                return;
            }
            this.f32091dt = z;
            this.f32094vf = manager;
            if (!z) {
                this.f32090a = manager;
            }
            if (this.f32094vf == null || !z) {
                return;
            }
            try {
                Iterator<a<Manager>> it = this.f32092i.keySet().iterator();
                while (it.hasNext()) {
                    it.next().mo32322vf(this.f32094vf);
                }
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public void m32340vf(a<Manager> aVar) {
            if (C7562i.m32307vf() || this.f32091dt) {
                return;
            }
            this.f32092i.put(aVar, null);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public TTAdNative createAdNative(Context context) {
            if (C7562i.m32307vf()) {
                return null;
            }
            return new i(new AnonymousClass1(new SoftReference(context))).m47153vf();
        }

        /* JADX INFO: renamed from: com.byazt.du.vf$t$1, reason: invalid class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 978, 841})
        public class AnonymousClass1 extends vf<Loader> {

            /* JADX INFO: renamed from: a */
            public final a<Manager> f32095a;

            /* JADX INFO: renamed from: t */
            public final /* synthetic */ SoftReference f32097t;

            /* JADX INFO: renamed from: vf */
            public Loader f32098vf;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SoftReference softReference) {
                super();
                this.f32097t = softReference;
                this.f32095a = new a<Manager>() { // from class: com.byazt.du.vf.t.1.1
                    @Override // com.byazt.p335du.AbstractC7564vf.a
                    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo32322vf(Manager manager) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        anonymousClass1.f32098vf = manager.createLoader((Context) anonymousClass1.f32097t.get());
                    }
                };
            }

            @Override // com.byazt.p335du.AbstractC7564vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo32348vf(final a<Loader> aVar, int i) {
                Loader loader = this.f32098vf;
                if (loader == null) {
                    t.this.call(new a<Manager>() { // from class: com.byazt.du.vf.t.1.2
                        @Override // com.byazt.p335du.AbstractC7564vf.a
                        /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public void mo32322vf(Manager manager) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            t.this.m32340vf(anonymousClass1.f32095a);
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            anonymousClass12.f32098vf = manager.createLoader((Context) anonymousClass12.f32097t.get());
                            aVar.mo32322vf(AnonymousClass1.this.f32098vf);
                        }
                    }, i + 10000);
                } else {
                    aVar.mo32322vf(loader);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public void register(final Object obj) {
            if (C7562i.m32307vf()) {
                return;
            }
            call(new a<Manager>() { // from class: com.byazt.du.vf.t.2
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Manager manager) {
                    Function<SparseArray<Object>, Object> functionM32308vf;
                    SparseArray<Object> sparseArray = C7714t.m33659vf(2).m33666vf(8, t.this.mo32345vf(obj)).m33664vf(-99999987, 4).m33666vf(-99999985, Void.class).m33661a().sparseArray();
                    if (!(manager instanceof C7563t) || (functionM32308vf = ((C7563t) manager).m32308vf(1)) == null) {
                        return;
                    }
                    functionM32308vf.apply(sparseArray);
                }
            }, 4);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public void unregister(final Object obj) {
            if (C7562i.m32307vf()) {
                return;
            }
            call(new a<Manager>() { // from class: com.byazt.du.vf.t.3
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Manager manager) {
                    Function<SparseArray<Object>, Object> functionM32308vf;
                    Object c11024a = obj;
                    if (C11024a.checkType(c11024a)) {
                        c11024a = new C11024a(obj);
                    }
                    SparseArray<Object> sparseArray = C7714t.m33659vf(2).m33666vf(8, c11024a).m33664vf(-99999987, 5).m33666vf(-99999985, Void.class).m33661a().sparseArray();
                    if (!(manager instanceof C7563t) || (functionM32308vf = ((C7563t) manager).m32308vf(1)) == null) {
                        return;
                    }
                    functionM32308vf.apply(sparseArray);
                }
            }, 5);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public <T> T getExtra(final Class<T> cls, final Bundle bundle) {
            if (C7562i.m32307vf()) {
                return null;
            }
            if (this.f32094vf != null) {
                return (T) m32335a(m32336vf(bundle), cls, bundle);
            }
            call(new a<Manager>() { // from class: com.byazt.du.vf.t.4
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Manager manager) {
                    t.m32335a(t.this.m32336vf(bundle), cls, bundle);
                }
            }, 6);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public Manager m32336vf(Bundle bundle) {
            if (bundle != null && bundle.containsKey("layerType") && bundle.getInt("layerType") == 1 && this.f32090a != null) {
                return this.f32090a;
            }
            return this.f32094vf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static <T> T m32335a(Manager manager, Class<T> cls, Bundle bundle) {
            Function<SparseArray<Object>, Object> functionM32308vf;
            if (C7562i.m32307vf()) {
                return null;
            }
            SparseArray<Object> sparseArray = C7714t.m33659vf(3).m33666vf(9, cls).m33666vf(10, bundle).m33664vf(-99999987, 6).m33666vf(-99999985, cls).m33661a().sparseArray();
            if (!(manager instanceof C7563t) || (functionM32308vf = ((C7563t) manager).m32308vf(1)) == null) {
                return null;
            }
            return (T) functionM32308vf.apply(sparseArray);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public void requestPermissionIfNecessary(final Context context) {
            if (C7562i.m32307vf()) {
                return;
            }
            call(new a<Manager>() { // from class: com.byazt.du.vf.t.5
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Manager manager) {
                    Function<SparseArray<Object>, Object> functionM32308vf;
                    SparseArray<Object> sparseArray = C7714t.m33659vf(2).m33666vf(7, context).m33664vf(-99999987, 3).m33666vf(-99999985, Void.class).m33661a().sparseArray();
                    if (!(manager instanceof C7563t) || (functionM32308vf = ((C7563t) manager).m32308vf(1)) == null) {
                        return;
                    }
                    functionM32308vf.apply(sparseArray);
                }
            }, 3);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public boolean tryShowInstallDialogWhenExit(Activity activity, ExitInstallListener exitInstallListener) {
            if (C7562i.m32307vf()) {
                return false;
            }
            HashMap map = new HashMap();
            map.put("activity", activity);
            map.put(TTDownloadField.TT_EXIT_INSTALL_LISTENER, new C8063vf(exitInstallListener));
            Object objApply = C10645t.instance(TTAppContextHolder.getContext()).apply(C7714t.m33659vf(2).m33666vf(0, map).m33664vf(-99999987, 0).m33666vf(-99999985, Boolean.class).m33661a().sparseArray());
            if (objApply == null) {
                return false;
            }
            return ((Boolean) objApply).booleanValue();
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public String getSDKVersion() {
            return "7.6.1.1";
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public String getPluginVersion() {
            return this.f32094vf != null ? this.f32094vf.values().stringValue(12) : "";
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public String getBiddingToken(AdSlot adSlot) {
            return getBiddingToken(adSlot, false, adSlot.getAdType() > 0 ? adSlot.getAdType() : adSlot.getNativeAdType());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public String getBiddingToken(AdSlot adSlot, boolean z, int i) {
            Function<SparseArray<Object>, Object> functionM32308vf;
            if (C7562i.m32307vf()) {
                return null;
            }
            if (i <= 0) {
                i = adSlot.getAdType() > 0 ? adSlot.getAdType() : adSlot.getNativeAdType();
            }
            ValueSet valueSetM33661a = C7714t.m33660vf(C7769a.m34233vf(adSlot)).m33668vf(13, z).m33664vf(14, i).m33664vf(-99999987, 2).m33666vf(-99999985, String.class).m33661a();
            if ((this.f32094vf instanceof C7563t) && (functionM32308vf = ((C7563t) this.f32094vf).m32308vf(1)) != null) {
                Object objApply = functionM32308vf.apply(valueSetM33661a.sparseArray());
                if (objApply instanceof String) {
                    return (String) objApply;
                }
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public Bundle handleEvent(Bundle bundle) {
            Function<SparseArray<Object>, Object> functionM32308vf;
            ValueSet valueSetM33661a = C7714t.m33658vf().m33666vf(20, bundle).m33664vf(-99999987, 19).m33666vf(-99999985, Bundle.class).m33661a();
            if ((this.f32094vf instanceof C7563t) && (functionM32308vf = ((C7563t) this.f32094vf).m32308vf(1)) != null) {
                Object objApply = functionM32308vf.apply(valueSetM33661a.sparseArray());
                if (objApply instanceof Bundle) {
                    return (Bundle) objApply;
                }
            }
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public void setThemeStatus(final int i) {
            if (C7562i.m32307vf()) {
                return;
            }
            call(new a<Manager>() { // from class: com.byazt.du.vf.t.6
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Manager manager) {
                    Function<SparseArray<Object>, Object> functionM32308vf;
                    ValueSet valueSetM33661a = C7714t.m33658vf().m33664vf(11, i).m33664vf(-99999987, 1).m33666vf(-99999985, Void.class).m33661a();
                    if (!(manager instanceof C7563t) || (functionM32308vf = ((C7563t) manager).m32308vf(1)) == null) {
                        return;
                    }
                    functionM32308vf.apply(valueSetM33661a.sparseArray());
                }
            }, 1);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public int getThemeStatus() {
            if (this.f32094vf != null) {
                return this.f32094vf.values().intValue(11);
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void call(final a<Manager> aVar, final int i) {
            if (C7562i.m32307vf()) {
                return;
            }
            if (this.f32094vf != null) {
                try {
                    aVar.mo32322vf(this.f32094vf);
                    return;
                } catch (Throwable th) {
                    C7565w.m32353dt("_tt_ad_sdk_", "Unexpected manager call error: " + th.getMessage());
                    mo32346vf(th);
                    return;
                }
            }
            if (!this.f32093t && i > 10000) {
                throw new IllegalStateException("广告SDK未Ready, 请在load(请求广告）之前，先调用init and start方法，以避免无法请求广告");
            }
            C7654vf.m33164vf().m33168vf(new Runnable() { // from class: com.byazt.du.vf.t.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (t.this.f32094vf != null) {
                            aVar.mo32322vf(t.this.f32094vf);
                            return;
                        }
                        C7565w.m32353dt("_tt_ad_sdk_", "Not ready, no manager: " + i);
                    } catch (Throwable th2) {
                        C7565w.m32353dt("_tt_ad_sdk_", "Unexpected manager call error: " + th2.getMessage());
                        t.this.mo32346vf(th2);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.byazt.du.vf$i */
    @InterfaceC10114vf(m49241vf = {0, 1, 978, 128})
    public static class i extends AbstractC9782vf {

        /* JADX INFO: renamed from: vf */
        public vf<Loader> f32058vf;

        public i(vf<Loader> vfVar) {
            this.f32058vf = vfVar;
        }

        /* JADX INFO: renamed from: vf */
        private void m32323vf(a<Loader> aVar, int i) {
            C7565w.m32350a("_tt_ad_sdk_", "load ad slot type: ".concat(String.valueOf(i)));
            this.f32058vf.mo32348vf(aVar, i);
        }

        @Override // com.byazt.rly.AbstractC9782vf
        /* JADX INFO: renamed from: vf */
        public void mo32331vf(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            m32323vf(new a<Loader>() { // from class: com.byazt.du.vf.i.1
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(5, C7714t.m33660vf(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).m33666vf(1, function).m33661a(), null);
                }
            }, 5);
        }

        @Override // com.byazt.rly.AbstractC9782vf
        /* JADX INFO: renamed from: a */
        public void mo32324a(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            m32323vf(new a<Loader>() { // from class: com.byazt.du.vf.i.3
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(6, C7714t.m33660vf(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).m33666vf(1, function).m33661a(), null);
                }
            }, 6);
        }

        @Override // com.byazt.rly.AbstractC9782vf
        /* JADX INFO: renamed from: t */
        public void mo32329t(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            m32323vf(new a<Loader>() { // from class: com.byazt.du.vf.i.4
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(9, C7714t.m33660vf(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).m33666vf(1, function).m33661a(), null);
                }
            }, 9);
        }

        @Override // com.byazt.rly.AbstractC9782vf
        /* JADX INFO: renamed from: dt */
        public void mo32325dt(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            m32323vf(new a<Loader>() { // from class: com.byazt.du.vf.i.5
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(1, C7714t.m33660vf(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).m33666vf(1, function).m33661a(), null);
                }
            }, 1);
        }

        @Override // com.byazt.rly.AbstractC9782vf
        /* JADX INFO: renamed from: vf */
        public void mo32332vf(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function, final int i) {
            m32323vf(new a<Loader>() { // from class: com.byazt.du.vf.i.6
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(3, C7714t.m33660vf(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).m33664vf(3, i).m33666vf(1, function).m33661a(), null);
                }
            }, 3);
        }

        @Override // com.byazt.rly.AbstractC9782vf
        /* JADX INFO: renamed from: i */
        public void mo32327i(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            m32323vf(new a<Loader>() { // from class: com.byazt.du.vf.i.7
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(7, C7714t.m33660vf(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).m33666vf(1, function).m33661a(), null);
                }
            }, 7);
        }

        @Override // com.byazt.rly.AbstractC9782vf
        /* JADX INFO: renamed from: w */
        public void mo32333w(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            m32323vf(new a<Loader>() { // from class: com.byazt.du.vf.i.8
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(8, C7714t.m33660vf(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).m33666vf(1, function).m33661a(), null);
                }
            }, 8);
        }

        @Override // com.byazt.rly.AbstractC9782vf
        /* JADX INFO: renamed from: mj */
        public void mo32328mj(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            m32323vf(new a<Loader>() { // from class: com.byazt.du.vf.i.9
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(5, C7714t.m33660vf(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).m33668vf(2, true).m33666vf(1, function).m33661a(), null);
                }
            }, 5);
        }

        @Override // com.byazt.rly.AbstractC9782vf
        /* JADX INFO: renamed from: y */
        public void mo32334y(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            m32323vf(new a<Loader>() { // from class: com.byazt.du.vf.i.10
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(9, C7714t.m33660vf(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).m33668vf(2, true).m33666vf(1, function).m33661a(), null);
                }
            }, 9);
        }

        @Override // com.byazt.rly.AbstractC9782vf
        /* JADX INFO: renamed from: g */
        public void mo32326g(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            m32323vf(new a<Loader>() { // from class: com.byazt.du.vf.i.2
                @Override // com.byazt.p335du.AbstractC7564vf.a
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo32322vf(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(1, C7714t.m33660vf(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).m33668vf(2, true).m33666vf(1, function).m33661a(), null);
                }
            }, 1);
        }

        @Override // com.byazt.rly.AbstractC9782vf
        /* JADX INFO: renamed from: vf */
        public Pair<Integer, String> mo32330vf(Exception exc) {
            C7565w.m32353dt("_tt_ad_sdk_", "Load ad failed: " + exc.getMessage());
            if ((exc instanceof IllegalStateException) && "广告SDK未Ready, 请在load(请求广告）之前，先调用init and start方法，以避免无法请求广告".equals(exc.getMessage())) {
                return new Pair<>(4208, exc.getMessage());
            }
            return new Pair<>(Integer.valueOf(TTAdConstant.INIT_FAILED_CREATE_INVOKE_FAILED), "Load ad failed: " + exc.getMessage());
        }
    }
}
