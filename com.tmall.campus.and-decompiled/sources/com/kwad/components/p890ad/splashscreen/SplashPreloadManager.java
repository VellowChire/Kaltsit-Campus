package com.kwad.components.p890ad.splashscreen;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.video.C14010k;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.components.p890ad.splashscreen.monitor.SplashMonitorInfo;
import com.kwad.components.p890ad.splashscreen.p967b.C13488a;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.network.p1121a.C15072a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15624l;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class SplashPreloadManager {

    /* JADX INFO: renamed from: GJ */
    private HashMap<String, PreLoadItem> f57817GJ;

    /* JADX INFO: renamed from: GK */
    private List<String> f57818GK;

    /* JADX INFO: renamed from: GL */
    private volatile SharedPreferences f57819GL;
    private final Object mLock;

    @KsJson
    public static class PreLoadItem extends C15131a implements Serializable {
        public long cacheTime;
        public long expiredTime;
        public int materialType;
        public String preloadId;
    }

    public /* synthetic */ SplashPreloadManager(byte b) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.SplashPreloadManager$a */
    public static class C13484a {

        /* JADX INFO: renamed from: GM */
        private static final SplashPreloadManager f57820GM = new SplashPreloadManager(0);
    }

    private void init() {
        Context context = ServiceProvider.getContext();
        if (context != null) {
            this.f57819GL = context.getSharedPreferences("ksadsdk_splash_preload_id_list", 0);
            initData();
        }
    }

    private SplashPreloadManager() {
        this.mLock = new Object();
        this.f57817GJ = new HashMap<>();
        this.f57818GK = new ArrayList();
        init();
    }

    private void initData() {
        Map<String, ?> all = this.f57819GL.getAll();
        ArrayList arrayList = new ArrayList();
        for (String str : all.keySet()) {
            PreLoadItem preLoadItem = new PreLoadItem();
            try {
                Object obj = all.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (TextUtils.isEmpty(str2)) {
                        continue;
                    } else {
                        preLoadItem.parseJson(new JSONObject(str2));
                        if (TextUtils.isEmpty(preLoadItem.preloadId)) {
                            continue;
                        } else {
                            File fileM68332cO = C15000a.m68327Lx().m68332cO(preLoadItem.preloadId);
                            if (fileM68332cO != null && fileM68332cO.exists()) {
                                synchronized (this.mLock) {
                                    try {
                                        this.f57817GJ.put(str, preLoadItem);
                                        if (!this.f57818GK.contains(str)) {
                                            this.f57818GK.add(str);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            } else {
                                arrayList.add(preLoadItem.preloadId);
                                C14994c.m68247d("PreloadManager", "Remove null file list " + preLoadItem.preloadId);
                            }
                        }
                    }
                } else {
                    continue;
                }
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
        SharedPreferences.Editor editorEdit = this.f57819GL.edit();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a */
    public final void m62249a(long j, int i) {
        int i2;
        int i3;
        int i4;
        int size;
        char c;
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int size2 = this.f57818GK.size();
        synchronized (this.mLock) {
            try {
                ArrayList<String> arrayList = new ArrayList();
                i3 = 0;
                i4 = 0;
                for (String str : this.f57817GJ.keySet()) {
                    PreLoadItem preLoadItem = this.f57817GJ.get(str);
                    if (preLoadItem != null && preLoadItem.expiredTime < jCurrentTimeMillis) {
                        arrayList.add(str);
                        int i5 = preLoadItem.materialType;
                        if (i5 == 2) {
                            i3++;
                        } else if (i5 == 1) {
                            i4++;
                        }
                    }
                }
                SharedPreferences.Editor editorEdit = this.f57819GL.edit();
                for (String str2 : arrayList) {
                    this.f57818GK.remove(str2);
                    this.f57817GJ.remove(str2);
                    editorEdit.remove(str2);
                    C15000a.m68327Lx().remove(str2);
                }
                editorEdit.apply();
                size = this.f57818GK.size();
            } finally {
            }
        }
        if (size > 30) {
            C14994c.m68247d("PreloadManager", "大于 30 按失效日期远近顺序移除");
            int i6 = size - 15;
            for (i2 = 0; i2 < i6; i2++) {
                String str3 = "";
                synchronized (this.mLock) {
                    try {
                        long j2 = LongCompanionObject.MAX_VALUE;
                        for (PreLoadItem preLoadItem2 : this.f57817GJ.values()) {
                            long j3 = preLoadItem2.expiredTime;
                            if (j3 < j2) {
                                str3 = preLoadItem2.preloadId;
                                j2 = j3;
                            }
                        }
                        if (TextUtils.isEmpty(str3)) {
                            c = 2;
                            z = true;
                        } else {
                            PreLoadItem preLoadItem3 = this.f57817GJ.get(str3);
                            if (preLoadItem3 != null) {
                                int i7 = preLoadItem3.materialType;
                                c = 2;
                                if (i7 == 2) {
                                    i3++;
                                } else {
                                    z = true;
                                    if (i7 == 1) {
                                        i4++;
                                    }
                                    this.f57818GK.remove(str3);
                                    this.f57817GJ.remove(str3);
                                    this.f57819GL.edit().remove(str3).apply();
                                    C14994c.m68247d("PreloadManager", "移除 preloadId = " + str3 + " expiredTime =  " + j2);
                                }
                            } else {
                                c = 2;
                            }
                            z = true;
                            this.f57818GK.remove(str3);
                            this.f57817GJ.remove(str3);
                            this.f57819GL.edit().remove(str3).apply();
                            C14994c.m68247d("PreloadManager", "移除 preloadId = " + str3 + " expiredTime =  " + j2);
                        }
                    } finally {
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    C15000a.m68327Lx().remove(str3);
                }
            }
        }
        int i8 = i3;
        List<String> listM62252ma = m62252ma();
        int size3 = size2 - listM62252ma.size();
        List<Integer> listM62251i = m62251i(listM62252ma);
        C13505b.m62406mv();
        C13505b.m62370a(j, listM62252ma, listM62251i, i, size3, i4, i8);
    }

    @AnyThread
    /* JADX INFO: renamed from: lZ */
    public static SplashPreloadManager m62243lZ() {
        SplashPreloadManager splashPreloadManager = C13484a.f57820GM;
        if (splashPreloadManager.f57819GL == null) {
            splashPreloadManager.init();
        }
        return splashPreloadManager;
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public final int m62248a(AdResultData adResultData, boolean z, int i) {
        Iterator<AdInfo> it;
        String strM68775M;
        C13505b.m62406mv();
        C13505b.m62404k(adResultData);
        int i2 = 0;
        for (AdTemplate adTemplate : adResultData.getAdTemplateList()) {
            if (adTemplate != null) {
                Iterator<AdInfo> it2 = adTemplate.adInfoList.iterator();
                while (it2.hasNext()) {
                    AdInfo next = it2.next();
                    if (next.adPreloadInfo != null && this.f57819GL != null) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (!m62246r(next)) {
                            if (C15132a.m68879bi(next)) {
                                strM68775M = C15132a.m68775M(next);
                            } else {
                                strM68775M = C15132a.m68880bj(next) ? C15132a.m68871ba(next).materialUrl : null;
                            }
                            if (!TextUtils.isEmpty(strM68775M)) {
                                String strM68876bf = C15132a.m68876bf(next);
                                if (next.adPreloadInfo.preloadType != 1 || C15562aq.isWifiConnected(ServiceProvider.getContext()) || z) {
                                    C14994c.m68247d("PreloadManager", "start Download preloadId " + strM68876bf + " true url " + strM68775M);
                                    it = it2;
                                    m62249a(adResultData.getPosId(), 1);
                                    C15072a.a aVar = new C15072a.a();
                                    if (!m62245q(next) ? C14010k.m64914a(strM68775M, strM68876bf, aVar) : KSImageLoader.loadImageSync(strM68775M) != null) {
                                        m62244p(next);
                                        i2++;
                                        C13505b.m62406mv();
                                        C13505b.m62392b(adTemplate, SystemClock.elapsedRealtime() - jElapsedRealtime, 1, i);
                                    } else {
                                        C13505b.m62406mv();
                                        C13505b.m62398d(adTemplate, 4, aVar.msg);
                                        C13823a.m64115vL().m64134g(adTemplate, 1, aVar.msg);
                                    }
                                } else {
                                    C13505b.m62406mv();
                                    C13505b.m62398d(adTemplate, 1, SplashMonitorInfo.ERROR_NET_MSG);
                                    it = it2;
                                }
                            } else {
                                it = it2;
                                C13505b.m62406mv();
                                C13505b.m62398d(adTemplate, 2, SplashMonitorInfo.ERROR_URL_INVALID_MSG);
                            }
                        } else {
                            it = it2;
                            C13505b.m62406mv();
                            C13505b.m62392b(adTemplate, SystemClock.elapsedRealtime() - jElapsedRealtime, 2, i);
                            m62244p(next);
                            i2++;
                        }
                    } else {
                        it = it2;
                        C13505b.m62406mv();
                        C13505b.m62398d(adTemplate, 3, SplashMonitorInfo.ERROR_PRELOAD_ID_INVALID_MSG);
                    }
                    it2 = it;
                }
            }
        }
        AdTemplate adTemplate2 = adResultData.getAdTemplateList().size() > 0 ? adResultData.getAdTemplateList().get(0) : null;
        if (i2 > 0) {
            C15624l.m71393at("splashAd_", "onSplashVideoAdCacheSuccess");
            C13823a.m64115vL().m64137i(adTemplate2, i2);
        } else {
            C15624l.m71393at("splashAd_", "onSplashVideoAdCacheFailed");
        }
        return i2;
    }

    @AnyThread
    /* JADX INFO: renamed from: p */
    private void m62244p(AdInfo adInfo) {
        PreLoadItem preLoadItem = new PreLoadItem();
        preLoadItem.cacheTime = System.currentTimeMillis();
        preLoadItem.expiredTime = System.currentTimeMillis() + (((long) adInfo.adPreloadInfo.validityPeriod) * 1000);
        preLoadItem.preloadId = C15132a.m68876bf(adInfo);
        preLoadItem.materialType = C15132a.m68879bi(adInfo) ? 2 : 1;
        synchronized (this.mLock) {
            try {
                this.f57817GJ.put(adInfo.adPreloadInfo.preloadId, preLoadItem);
                if (!this.f57818GK.contains(adInfo.adPreloadInfo.preloadId)) {
                    this.f57818GK.add(adInfo.adPreloadInfo.preloadId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f57819GL != null) {
            SharedPreferences.Editor editorEdit = this.f57819GL.edit();
            editorEdit.putString(adInfo.adPreloadInfo.preloadId, preLoadItem.toJson().toString());
            editorEdit.apply();
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: h */
    public final boolean m62250h(AdResultData adResultData) {
        if (!adResultData.getAdTemplateList().isEmpty()) {
            AdTemplate adTemplate = adResultData.getAdTemplateList().get(0);
            if (!adTemplate.adInfoList.isEmpty()) {
                AdInfo adInfo = adTemplate.adInfoList.get(0);
                if (adInfo.adPreloadInfo != null) {
                    if (m62245q(adInfo)) {
                        return KSImageLoader.isImageExist(C15132a.m68871ba(adInfo).materialUrl);
                    }
                    return m62246r(adInfo);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    private static boolean m62245q(AdInfo adInfo) {
        return C14969e.m68210a(C13488a.f57855Hn) && C15132a.m68880bj(adInfo);
    }

    @AnyThread
    /* JADX INFO: renamed from: i */
    public static boolean m62241i(AdResultData adResultData) {
        if (!adResultData.getAdTemplateList().isEmpty()) {
            AdTemplate adTemplate = adResultData.getAdTemplateList().get(0);
            if (!adTemplate.adInfoList.isEmpty()) {
                return C15132a.m68880bj(adTemplate.adInfoList.get(0));
            }
        }
        return false;
    }

    @AnyThread
    /* JADX INFO: renamed from: j */
    public static boolean m62242j(AdResultData adResultData) {
        if (!adResultData.getAdTemplateList().isEmpty()) {
            AdTemplate adTemplate = adResultData.getAdTemplateList().get(0);
            if (!adTemplate.adInfoList.isEmpty()) {
                return C15132a.m68879bi(adTemplate.adInfoList.get(0));
            }
        }
        return false;
    }

    @AnyThread
    /* JADX INFO: renamed from: r */
    private boolean m62246r(AdInfo adInfo) {
        if (m62245q(adInfo)) {
            return KSImageLoader.isImageExist(C15132a.m68871ba(adInfo).materialUrl);
        }
        String str = adInfo.adPreloadInfo.preloadId;
        if (str != null) {
            File fileM68332cO = C15000a.m68327Lx().m68332cO(str);
            StringBuilder sb = new StringBuilder("check preloadId ");
            sb.append(str);
            sb.append(" file exists ");
            sb.append(fileM68332cO == null ? "null" : Boolean.valueOf(fileM68332cO.exists()));
            C14994c.m68247d("PreloadManager", sb.toString());
            if (fileM68332cO != null && fileM68332cO.exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ae */
    public static File m62240ae(String str) {
        if (str == null) {
            return null;
        }
        C14994c.m68247d("PreloadManager", "getVideoFile preloadId " + str + "  url " + str);
        File fileM68332cO = C15000a.m68327Lx().m68332cO(str);
        if (fileM68332cO == null || !fileM68332cO.exists()) {
            return null;
        }
        return fileM68332cO;
    }

    /* JADX INFO: renamed from: W */
    public final List<String> m62247W() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mLock) {
            try {
                C14994c.m68247d("PreloadManager", "getPreloadIdList start ");
                for (int i = 0; i < this.f57818GK.size(); i++) {
                    String str = this.f57818GK.get(i);
                    File fileM68332cO = C15000a.m68327Lx().m68332cO(str);
                    if (fileM68332cO != null && fileM68332cO.exists()) {
                        arrayList.add(str);
                    }
                }
                C14994c.m68247d("PreloadManager", "getPreloadIdList end ");
            } catch (Throwable th) {
                throw th;
            }
        }
        C14994c.m68247d("PreloadManager", "getPreloadIdList " + this.f57818GK.size());
        return arrayList;
    }

    /* JADX INFO: renamed from: ma */
    public final List<String> m62252ma() {
        ArrayList arrayList;
        synchronized (this.mLock) {
            C14994c.m68247d("PreloadManager", "getPreloadIdListWithoutClean start ");
            arrayList = new ArrayList(this.f57818GK);
            C14994c.m68247d("PreloadManager", "getPreloadIdListWithoutClean end ");
        }
        C14994c.m68247d("PreloadManager", "getPreloadIdListWithoutClean " + this.f57818GK.size());
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final List<Integer> m62251i(List<String> list) {
        PreLoadItem preLoadItem;
        ArrayList arrayList = new ArrayList();
        if (list == null || list.isEmpty()) {
            return arrayList;
        }
        synchronized (this.mLock) {
            try {
                C14994c.m68247d("PreloadManager", "getMaterialTypeList start ");
                for (int i = 0; i < list.size(); i++) {
                    String str = list.get(i);
                    if (this.f57817GJ.containsKey(str) && (preLoadItem = this.f57817GJ.get(str)) != null) {
                        arrayList.add(Integer.valueOf(preLoadItem.materialType));
                    }
                }
                C14994c.m68247d("PreloadManager", "getMaterialTypeList end ");
            } catch (Throwable th) {
                throw th;
            }
        }
        C14994c.m68247d("PreloadManager", "getMaterialTypeList " + arrayList.size());
        return arrayList;
    }
}
