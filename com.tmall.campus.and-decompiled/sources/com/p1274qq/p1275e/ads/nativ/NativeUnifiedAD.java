package com.p1274qq.p1275e.ads.nativ;

import android.content.Context;
import android.text.TextUtils;
import com.p1274qq.p1275e.ads.NativeAbstractAD;
import com.p1274qq.p1275e.comm.adevent.ADEvent;
import com.p1274qq.p1275e.comm.adevent.ADListener;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.p1276pi.NUADI;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.util.AdErrorConvertor;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class NativeUnifiedAD extends NativeAbstractAD<NUADI> {

    /* JADX INFO: renamed from: h */
    private AdListenerAdapter f64710h;

    /* JADX INFO: renamed from: i */
    private NativeADUnifiedListener f64711i;

    /* JADX INFO: renamed from: j */
    private List<Integer> f64712j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private List<String> f64713k;

    /* JADX INFO: renamed from: l */
    private volatile int f64714l;

    /* JADX INFO: renamed from: m */
    private volatile int f64715m;

    /* JADX INFO: renamed from: n */
    private String f64716n;

    /* JADX INFO: renamed from: o */
    private LoadAdParams f64717o;

    public static class AdListenerAdapter implements ADListener {

        /* JADX INFO: renamed from: a */
        private NativeADUnifiedListener f64718a;

        public AdListenerAdapter(NativeADUnifiedListener nativeADUnifiedListener) {
            this.f64718a = nativeADUnifiedListener;
        }

        @Override // com.p1274qq.p1275e.comm.adevent.ADListener
        public void onADEvent(ADEvent aDEvent) {
            if (this.f64718a != null) {
                int type = aDEvent.getType();
                if (type != 100) {
                    if (type != 101) {
                        return;
                    }
                    this.f64718a.onNoAD(AdErrorConvertor.getAdError(aDEvent));
                    return;
                }
                List list = (List) aDEvent.getParam(List.class);
                if (list == null || list.size() <= 0) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new NativeUnifiedADDataAdapter((NativeUnifiedADData) it.next()));
                }
                this.f64718a.onADLoaded(arrayList);
            }
        }
    }

    public NativeUnifiedAD(Context context, String str, NativeADUnifiedListener nativeADUnifiedListener) {
        this.f64711i = nativeADUnifiedListener;
        this.f64710h = new AdListenerAdapter(nativeADUnifiedListener);
        m76117a(context, str);
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NUADI mo76115a(Context context, POFactory pOFactory, String str, String str2, String str3) {
        return pOFactory.getNativeAdManagerDelegate(context, str, str2, str3, this.f64710h);
    }

    public String getAdNetWorkName() {
        T t = this.f64599a;
        if (t != 0) {
            return ((NUADI) t).getAdNetWorkName();
        }
        m76120a("getAdNetWorkName");
        return null;
    }

    public void loadData(int i) {
        m76164a(i, true);
    }

    public void setCategories(List<String> list) {
        this.f64713k = list;
        T t = this.f64599a;
        if (t == 0 || list == null) {
            return;
        }
        ((NUADI) t).setCategories(list);
    }

    public void setMaxVideoDuration(int i) {
        this.f64715m = i;
        if (this.f64715m > 0 && this.f64714l > this.f64715m) {
            GDTLogger.m76282e("maxVideoDuration 设置值非法，不得小于minVideoDuration");
        }
        T t = this.f64599a;
        if (t != 0) {
            ((NUADI) t).setMaxVideoDuration(this.f64715m);
        }
    }

    public void setMinVideoDuration(int i) {
        this.f64714l = i;
        if (this.f64715m > 0 && this.f64714l > this.f64715m) {
            GDTLogger.m76282e("minVideoDuration 设置值非法，不得大于maxVideoDuration");
        }
        T t = this.f64599a;
        if (t != 0) {
            ((NUADI) t).setMinVideoDuration(this.f64714l);
        }
    }

    public void setVastClassName(String str) {
        if (TextUtils.isEmpty(str)) {
            GDTLogger.m76282e("Vast class name 不能为空");
            return;
        }
        this.f64716n = str;
        T t = this.f64599a;
        if (t != 0) {
            ((NUADI) t).setVastClassName(str);
        }
    }

    public NativeUnifiedAD(Context context, String str, NativeADUnifiedListener nativeADUnifiedListener, String str2) {
        this.f64711i = nativeADUnifiedListener;
        this.f64710h = new AdListenerAdapter(nativeADUnifiedListener);
        m76118a(context, str, str2);
    }

    /* JADX INFO: renamed from: a */
    private void m76164a(int i, boolean z) {
        if (m76121a()) {
            if (!m76123b()) {
                if (z) {
                    this.f64712j.add(Integer.valueOf(i));
                    return;
                }
                return;
            }
            T t = this.f64599a;
            if (t != 0) {
                LoadAdParams loadAdParams = this.f64717o;
                NUADI nuadi = (NUADI) t;
                if (loadAdParams != null) {
                    nuadi.loadData(i, loadAdParams);
                } else {
                    nuadi.loadData(i);
                }
            }
        }
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b */
    public void mo76122b(int i) {
        NativeADUnifiedListener nativeADUnifiedListener = this.f64711i;
        if (nativeADUnifiedListener != null) {
            nativeADUnifiedListener.onNoAD(AdErrorConvertor.formatErrorCode(i));
        }
    }

    public void loadData(int i, LoadAdParams loadAdParams) {
        this.f64717o = loadAdParams;
        loadData(i);
    }

    @Override // com.p1274qq.p1275e.ads.NativeAbstractAD, com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo76119a(NUADI nuadi) {
        super.mo76119a(nuadi);
        nuadi.setMinVideoDuration(this.f64714l);
        nuadi.setMaxVideoDuration(this.f64715m);
        nuadi.setVastClassName(this.f64716n);
        List<String> list = this.f64713k;
        if (list != null) {
            setCategories(list);
        }
        Iterator<Integer> it = this.f64712j.iterator();
        while (it.hasNext()) {
            m76164a(it.next().intValue(), false);
        }
    }
}
