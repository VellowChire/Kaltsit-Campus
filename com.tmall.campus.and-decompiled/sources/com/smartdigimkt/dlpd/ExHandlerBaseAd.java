package com.smartdigimkt.dlpd;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1321f.C17826h;
import com.smartdigimkt.p1321f.C17839u;
import com.smartdigimkt.p1327g.C17889o;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.EnumC17875c;
import com.smartdigimkt.p1327g.InterfaceC17872a0;
import com.smartdigimkt.p1327g.InterfaceC17874b0;
import com.smartdigimkt.p1327g.InterfaceC17888n;
import com.smartdigimkt.p1327g.RunnableC17886l;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1345j.AbstractC18088b;
import com.smartdigimkt.p1357l.AbstractC18152a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.IExHandlerBaseAd;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class ExHandlerBaseAd implements IExHandlerBaseAd {
    private static final String TAG = "ExHandlerBaseAd";
    private final InterfaceC17874b0 apkManager;
    private volatile boolean haveRecoverDownload = false;
    private CopyOnWriteArrayList<IExHandlerBaseAd.DataFetchListener> uniqueIdDownloadListenerList = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: com.smartdigimkt.dlpd.ExHandlerBaseAd$4 */
    public static /* synthetic */ class C177284 {

        /* JADX INFO: renamed from: $SwitchMap$com$smartdigimkt$dlopt$common$download$ApkDownloadConst$Status */
        static final /* synthetic */ int[] f65621xcad49120;

        static {
            int[] iArr = new int[EnumC17875c.values().length];
            f65621xcad49120 = iArr;
            try {
                iArr[5] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65621xcad49120[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65621xcad49120[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65621xcad49120[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f65621xcad49120[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f65621xcad49120[1] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f65621xcad49120[6] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ExHandlerBaseAd(InterfaceC17874b0 interfaceC17874b0) {
        this.apkManager = interfaceC17874b0;
        if (interfaceC17874b0 != null) {
            ((C17839u) interfaceC17874b0).f66001r = new InterfaceC17872a0() { // from class: com.smartdigimkt.dlpd.ExHandlerBaseAd.1
                @Override // com.smartdigimkt.p1327g.InterfaceC17872a0
                public void onStatusChanged(C17892r c17892r) {
                    if (c17892r == null) {
                        return;
                    }
                    final EnumC17875c enumC17875c = c17892r.f66156s;
                    final String str = c17892r.f66152o;
                    if (ExHandlerBaseAd.this.uniqueIdDownloadListenerList != null) {
                        final List listFindDataFetchListener = ExHandlerBaseAd.this.findDataFetchListener(c17892r.f66147j);
                        C19202e.m78157a().m78162a(new Runnable() { // from class: com.smartdigimkt.dlpd.ExHandlerBaseAd.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (listFindDataFetchListener.size() > 0) {
                                    for (int i = 0; i < listFindDataFetchListener.size(); i++) {
                                        IExHandlerBaseAd.DataFetchListener dataFetchListener = (IExHandlerBaseAd.DataFetchListener) listFindDataFetchListener.get(i);
                                        if (dataFetchListener != null) {
                                            AbstractC18074c baseAdContent = dataFetchListener.getBaseAdContent();
                                            if (baseAdContent != null) {
                                                baseAdContent.f66746H = ExHandlerBaseAd.this.convertToApkDownloadStatus(enumC17875c);
                                            }
                                            String strM77171a = AbstractC18088b.m77171a(C19229g.m78213f().m78225d(), enumC17875c);
                                            if (!TextUtils.isEmpty(strM77171a)) {
                                                dataFetchListener.onStatusChanged(ExHandlerBaseAd.this.convertToApkDownloadStatus(enumC17875c), strM77171a);
                                            }
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int convertToApkDownloadStatus(EnumC17875c enumC17875c) {
        switch (C177284.f65621xcad49120[enumC17875c.ordinal()]) {
            case 1:
                return 6;
            case 2:
                return 1;
            case 3:
            case 4:
                return 7;
            case 5:
                return 5;
            case 6:
                return 4;
            case 7:
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<IExHandlerBaseAd.DataFetchListener> findDataFetchListener(AbstractC18074c abstractC18074c) {
        ArrayList arrayList = new ArrayList();
        if (this.uniqueIdDownloadListenerList != null && abstractC18074c != null) {
            String strM78317a = AbstractC19246j.m78317a(abstractC18074c);
            for (IExHandlerBaseAd.DataFetchListener dataFetchListener : this.uniqueIdDownloadListenerList) {
                if (dataFetchListener.getBaseAdContent() != null && TextUtils.equals(AbstractC19246j.m78317a(dataFetchListener.getBaseAdContent()), strM78317a)) {
                    String str = dataFetchListener.getBaseAdContent().f66792x;
                    arrayList.add(dataFetchListener);
                }
            }
        }
        return arrayList;
    }

    private String getListenerKey(AbstractC18074c abstractC18074c) {
        return AbstractC18152a.m77238a(AbstractC19246j.m78317a(abstractC18074c), abstractC18074c.f66792x);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public void addDataFetchListener(final IExHandlerBaseAd.DataFetchListener dataFetchListener) {
        C19202e.m78157a().m78164b(new Runnable() { // from class: com.smartdigimkt.dlpd.ExHandlerBaseAd.2
            @Override // java.lang.Runnable
            public void run() {
                ConcurrentHashMap concurrentHashMap;
                IExHandlerBaseAd.DataFetchListener dataFetchListener2 = dataFetchListener;
                if (dataFetchListener2 == null || dataFetchListener2.getBaseAdContent() == null) {
                    return;
                }
                AbstractC18074c baseAdContent = dataFetchListener.getBaseAdContent();
                if (ExHandlerBaseAd.this.uniqueIdDownloadListenerList != null) {
                    ExHandlerBaseAd.this.uniqueIdDownloadListenerList.add(dataFetchListener);
                }
                if (baseAdContent != null) {
                    ExHandlerBaseAd exHandlerBaseAd = ExHandlerBaseAd.this;
                    C17839u c17839u = (C17839u) exHandlerBaseAd.apkManager;
                    c17839u.getClass();
                    String strM78317a = AbstractC19246j.m78317a(baseAdContent);
                    if (!TextUtils.isEmpty(strM78317a)) {
                        int i = 0;
                        while (true) {
                            if (i < c17839u.f65985b.size()) {
                                C17892r c17892r = (C17892r) c17839u.f65985b.get(i);
                                if (c17892r != null && c17892r.f66152o.equals(strM78317a)) {
                                    c17892r = c17892r;
                                    break;
                                }
                                i++;
                            } else {
                                ConcurrentHashMap concurrentHashMap2 = c17839u.f65986c;
                                c17892r = concurrentHashMap2 != null ? (C17892r) concurrentHashMap2.get(strM78317a) : null;
                                if (c17892r == null) {
                                    ConcurrentHashMap concurrentHashMap3 = c17839u.f65987d;
                                    if (concurrentHashMap3 != null) {
                                        c17892r = (C17892r) concurrentHashMap3.get(strM78317a);
                                    }
                                    if (c17892r == null) {
                                        ConcurrentHashMap concurrentHashMap4 = c17839u.f65989f;
                                        if (concurrentHashMap4 != null) {
                                            c17892r = (C17892r) concurrentHashMap4.get(strM78317a);
                                        }
                                        if (c17892r == null) {
                                            ConcurrentHashMap concurrentHashMap5 = c17839u.f65990g;
                                            if (concurrentHashMap5 != null) {
                                                c17892r = (C17892r) concurrentHashMap5.get(strM78317a);
                                            }
                                            if (c17892r == null) {
                                                ConcurrentHashMap concurrentHashMap6 = c17839u.f65991h;
                                                if (concurrentHashMap6 != null) {
                                                    c17892r = (C17892r) concurrentHashMap6.get(strM78317a);
                                                }
                                                if (c17892r == null && (concurrentHashMap = c17839u.f65992i) != null) {
                                                    c17892r = (C17892r) concurrentHashMap.get(strM78317a);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    baseAdContent.f66746H = exHandlerBaseAd.convertToApkDownloadStatus(c17892r != null ? c17892r.f66156s : EnumC17875c.IDLE);
                }
            }
        });
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public void addDataFetchListenerV2(IExHandlerBaseAd.DataFetchListener dataFetchListener) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        InterfaceC17874b0 interfaceC17874b0 = this.apkManager;
        if (interfaceC17874b0 == null || (copyOnWriteArrayList = ((C17839u) interfaceC17874b0).f65994k) == null || dataFetchListener == null) {
            return;
        }
        copyOnWriteArrayList.add(dataFetchListener);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public void onAdxAdDestroy(Context context) {
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public void pause(AbstractC18074c abstractC18074c) {
        Context contextM78225d = C19229g.m78213f().m78225d();
        if (contextM78225d == null || abstractC18074c == null) {
            return;
        }
        C17839u.m76803a(contextM78225d).m76808a(AbstractC19246j.m78317a(abstractC18074c), "LOADING", -1, false);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public void removeDataFetchListener(IExHandlerBaseAd.DataFetchListener dataFetchListener) {
        CopyOnWriteArrayList<IExHandlerBaseAd.DataFetchListener> copyOnWriteArrayList;
        if (dataFetchListener == null || dataFetchListener.getBaseAdContent() == null || (copyOnWriteArrayList = this.uniqueIdDownloadListenerList) == null) {
            return;
        }
        copyOnWriteArrayList.remove(dataFetchListener);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public void removeDataFetchListenerV2(IExHandlerBaseAd.DataFetchListener dataFetchListener) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        InterfaceC17874b0 interfaceC17874b0 = this.apkManager;
        if (interfaceC17874b0 == null || (copyOnWriteArrayList = ((C17839u) interfaceC17874b0).f65994k) == null || dataFetchListener == null) {
            return;
        }
        copyOnWriteArrayList.remove(dataFetchListener);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public void updateOfferInfoWithDataInfo(final AbstractC18074c abstractC18074c) {
        Context contextM78225d = C19229g.m78213f().m78225d();
        if (this.apkManager == null || abstractC18074c == null || contextM78225d == null) {
            return;
        }
        if (AbstractC18088b.m77173b(contextM78225d, abstractC18074c.f66781m)) {
            abstractC18074c.f66776h = contextM78225d.getResources().getString(AbstractC19247k.m78322a(contextM78225d, "cta_download_installed", "string"));
            return;
        }
        final String strM78317a = AbstractC19246j.m78317a(abstractC18074c);
        InterfaceC17874b0 interfaceC17874b0 = this.apkManager;
        InterfaceC17888n interfaceC17888n = new InterfaceC17888n() { // from class: com.smartdigimkt.dlpd.ExHandlerBaseAd.3
            @Override // com.smartdigimkt.p1327g.InterfaceC17888n
            public void onCallback(C17892r c17892r) {
                if (c17892r == null) {
                    return;
                }
                String strM77171a = AbstractC18088b.m77171a(C19229g.m78213f().m78225d(), c17892r.f66156s);
                if (TextUtils.isEmpty(strM77171a)) {
                    return;
                }
                abstractC18074c.f66776h = strM77171a;
            }
        };
        C17839u c17839u = (C17839u) interfaceC17874b0;
        C17889o c17889o = c17839u.f65998o;
        if (c17889o != null) {
            c17889o.f66123c.m78164b(new RunnableC17886l(c17889o, strM78317a, new C17826h(c17839u, interfaceC17888n)));
        }
    }
}
