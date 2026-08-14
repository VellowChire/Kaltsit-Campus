package com.ubix.ssp.p1504ad.p1569i;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.AdSize;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.open.nativee.NativeAd;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressInteractionListener;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressVideoListener;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23157a;
import com.ubix.ssp.p1504ad.p1508d.C23166j;
import com.ubix.ssp.p1504ad.p1508d.C23168l;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23407d;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23408e;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.ubix.ssp.ad.i.d */
/* JADX INFO: loaded from: classes7.dex */
public class C23433d implements InterfaceC23408e {

    /* JADX INFO: renamed from: a */
    private InterfaceC23407d f73475a;

    /* JADX INFO: renamed from: b */
    private C23432c f73476b;

    /* JADX INFO: renamed from: c */
    private AdSize f73477c;

    /* JADX INFO: renamed from: d */
    private SoftReference<Context> f73478d;

    /* JADX INFO: renamed from: e */
    private ConcurrentHashMap<Integer, HashMap<String, Object>> f73479e;

    public C23433d(Context context, String str, InterfaceC23407d interfaceC23407d) {
        this(context, str, new AdSize(-1, -2), interfaceC23407d);
    }

    public C23433d(Context context, String str, AdSize adSize, InterfaceC23407d interfaceC23407d) {
        this.f73479e = new ConcurrentHashMap<>();
        this.f73478d = new SoftReference<>(context);
        this.f73475a = interfaceC23407d;
        this.f73477c = adSize == null ? new AdSize(-1, -2) : adSize;
        this.f73476b = new C23432c(context, str, this);
    }

    /* JADX INFO: renamed from: a */
    private int m80717a(int i) {
        HashMap<String, Object> map = this.f73479e.get(Integer.valueOf(i));
        if (map != null && map.get("native_ad_index_key") != null) {
            try {
                return Integer.parseInt(map.get("native_ad_index_key") + "");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private void m80718a(int i, String str, Object obj) {
        HashMap<String, Object> map = this.f73479e.get(Integer.valueOf(i));
        if (map != null) {
            map.put(str, obj);
            return;
        }
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put(str, obj);
        this.f73479e.put(Integer.valueOf(i), map2);
    }

    /* JADX INFO: renamed from: a */
    private boolean m80719a(C23157a c23157a) {
        if (c23157a == null) {
            return false;
        }
        switch (c23157a.f71774o) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public String m80720a() {
        C23432c c23432c = this.f73476b;
        if (c23432c != null) {
            return c23432c.m80714u();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m80721a(NativeAd nativeAd) {
        if (nativeAd == null) {
            return;
        }
        try {
            HashMap<String, Object> map = this.f73479e.get(Integer.valueOf(nativeAd.hashCode()));
            if (map != null) {
                ViewOnClickListenerC23430a viewOnClickListenerC23430a = (ViewOnClickListenerC23430a) map.get("native_core_view");
                ViewGroup viewGroup = (ViewGroup) map.get("native_parent_view_key");
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                if (viewOnClickListenerC23430a != null) {
                    viewOnClickListenerC23430a.mo78818f();
                }
                map.clear();
            }
            nativeAd.destroy();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80722a(NativeAd nativeAd, long j) {
        this.f73476b.m80694a(this.f73476b.m80709m(m80717a(nativeAd.hashCode())), j);
    }

    /* JADX INFO: renamed from: a */
    public void m80723a(NativeAd nativeAd, UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener) {
        RelativeLayout relativeLayout;
        C23241a.a aVar;
        C23241a.a.C26304a c26304a;
        C23241a.a.e eVar;
        C23432c c23432c = this.f73476b;
        if (c23432c == null) {
            AdError adErrorM80317e = C23353a.m80317e(12, "参数异常");
            if (uBiXNativeExpressInteractionListener != null) {
                uBiXNativeExpressInteractionListener.onAdRenderFailed(adErrorM80317e);
                return;
            }
            return;
        }
        c23432c.mo78754q();
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        Bundle bundle = new Bundle();
        int iM80717a = m80717a(nativeAd.hashCode());
        try {
            C23168l c23168lM80712o = this.f73476b.m80712o(iM80717a);
            if (c23168lM80712o == null || iM80717a < 0) {
                AdError adErrorM80317e2 = C23353a.m80317e(12, "参数异常");
                if (uBiXNativeExpressInteractionListener != null) {
                    uBiXNativeExpressInteractionListener.onAdRenderFailed(adErrorM80317e2);
                    return;
                }
                return;
            }
            if (!m80732d(nativeAd)) {
                AdError adErrorM80317e3 = C23353a.m80317e(4, "文件已经过期");
                if (uBiXNativeExpressInteractionListener != null) {
                    uBiXNativeExpressInteractionListener.onAdRenderFailed(adErrorM80317e3);
                    return;
                }
                return;
            }
            C23157a c23157aM80709m = this.f73476b.m80709m(iM80717a);
            bundle.putInt("AD_WIDTH", this.f73477c.getWidth());
            bundle.putInt("AD_HEIGHT", this.f73477c.getHeight());
            bundle.putString("TITLE", nativeAd.getDesc());
            bundle.putInt("TEMPLATE_ID", c23157aM80709m.f71774o);
            if (c23168lM80712o.m79058b()) {
                bundle.putString("AD_SOURCE", nativeAd.getAdSource());
            }
            bundle.putString("BUTTON_TEXT", nativeAd.getActionButtonText());
            bundle.putBoolean("AUTO_MUTE", c23168lM80712o.m79047V());
            bundle.putInt("AUTO_PLAY", c23168lM80712o.m79059c());
            bundle.putBoolean("DO_NOT_RESTRICT_SIZE", true);
            bundle.putBoolean("IS_DOWNLOAD", nativeAd.isDownloadAd());
            bundle.putInt("VIDEO_RENDER_TYPE", c23168lM80712o.m79036K());
            bundle.putBoolean("isSlided", c23157aM80709m.f71778s);
            C23241a c23241a = c23157aM80709m.f71760a;
            if (c23241a != null && (aVar = c23241a.ubixCreative) != null && (c26304a = aVar.ubixAdStyle) != null && (eVar = c26304a.ubixMargin) != null) {
                bundle.putFloat("AD_MARGIN_LEFT", eVar.ubixLeft);
                bundle.putFloat("AD_MARGIN_TOP", c23157aM80709m.f71760a.ubixCreative.ubixAdStyle.ubixMargin.ubixTop);
                bundle.putFloat("AD_MARGIN_RIGHT", c23157aM80709m.f71760a.ubixCreative.ubixAdStyle.ubixMargin.ubixRight);
                bundle.putFloat("AD_MARGIN_BOTTOM", c23157aM80709m.f71760a.ubixCreative.ubixAdStyle.ubixMargin.ubixBottom);
            }
            ViewOnClickListenerC23430a viewOnClickListenerC23430a = (ViewOnClickListenerC23430a) AbstractC23137b.m78792a(this.f73478d.get(), bundle, 2, true);
            if (viewOnClickListenerC23430a == null) {
                if (uBiXNativeExpressInteractionListener != null) {
                    uBiXNativeExpressInteractionListener.onAdRenderFailed(C23353a.m80317e(6, "创建ViewClass失败，请勿重试"));
                    return;
                }
                return;
            }
            HashMap<String, Object> map = this.f73479e.get(Integer.valueOf(nativeAd.hashCode()));
            C23431b c23431b = new C23431b(this.f73476b, nativeAd, viewOnClickListenerC23430a, c23168lM80712o, this.f73479e);
            c23431b.m80665b(uBiXNativeExpressInteractionListener);
            c23431b.m80663a(c23157aM80709m, uBiXNativeExpressInteractionListener, arrayList, arrayList2);
            if (viewOnClickListenerC23430a.getParent() == null && this.f73479e != null && map != null && map.get("native_parent_view_key") != null && (relativeLayout = (RelativeLayout) map.get("native_parent_view_key")) != null) {
                relativeLayout.addView(viewOnClickListenerC23430a);
            }
            m80718a(nativeAd.hashCode(), "native_core_view", viewOnClickListenerC23430a);
            m80718a(nativeAd.hashCode(), "native_notify_id_key", Integer.valueOf(c23157aM80709m.f71773n));
            m80718a(nativeAd.hashCode(), "interaction_listener_key", uBiXNativeExpressInteractionListener);
            m80718a(nativeAd.hashCode(), "native_images_array_key", arrayList);
            m80718a(nativeAd.hashCode(), "native_videos_array_key", arrayList2);
            m80718a(nativeAd.hashCode(), "native_single_render", c23431b);
        } catch (Throwable unused) {
            AdError adErrorM80317e4 = C23353a.m80317e(12, "参数异常");
            if (uBiXNativeExpressInteractionListener != null) {
                uBiXNativeExpressInteractionListener.onAdRenderFailed(adErrorM80317e4);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80724a(NativeAd nativeAd, UBiXNativeExpressVideoListener uBiXNativeExpressVideoListener) {
        m80718a(nativeAd.hashCode(), "video_listener_key", uBiXNativeExpressVideoListener);
    }

    /* JADX INFO: renamed from: a */
    public void m80725a(NativeAd nativeAd, HashMap<String, String> map) {
        this.f73476b.m80703d(this.f73476b.m80709m(m80717a(nativeAd.hashCode())), map);
    }

    /* JADX INFO: renamed from: a */
    public void m80726a(String str) {
        this.f73476b.m80706f(str);
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23408e
    /* JADX INFO: renamed from: a */
    public void mo80533a(ArrayList<NativeAd> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            NativeAd nativeAd = arrayList.get(i);
            if (!m80719a(this.f73476b.m80709m(i))) {
                AdError adErrorM80321i = C23353a.m80321i(9, "广告模板Id异常,或资源与模板不匹配");
                InterfaceC23407d interfaceC23407d = this.f73475a;
                if (interfaceC23407d != null) {
                    interfaceC23407d.onAdLoadFailed(adErrorM80321i);
                    return;
                }
                return;
            }
            C23166j c23166j = new C23166j();
            c23166j.m79019a(nativeAd);
            c23166j.m79018a(this);
            c23166j.m79020a(nativeAd.isVideoAd());
            c23166j.m79021b(nativeAd.getVideoDuration());
            c23166j.m79016a(nativeAd.getCreativeType());
            c23166j.m79017a(nativeAd.getPrice());
            arrayList2.add(c23166j);
            RelativeLayout relativeLayout = new RelativeLayout(this.f73478d.get());
            relativeLayout.setId(200000);
            m80718a(nativeAd.hashCode(), "native_ad_bean_key", nativeAd);
            m80718a(nativeAd.hashCode(), "native_parent_view_key", relativeLayout);
            m80718a(nativeAd.hashCode(), "native_ad_index_key", Integer.valueOf(i));
        }
        InterfaceC23407d interfaceC23407d2 = this.f73475a;
        if (interfaceC23407d2 != null) {
            interfaceC23407d2.onAdLoadSucceed(arrayList2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80727a(HashMap<String, String> map) {
        C23432c c23432c = this.f73476b;
        if (c23432c != null) {
            c23432c.mo78711a(map);
        }
    }

    /* JADX INFO: renamed from: b */
    public RelativeLayout m80728b(NativeAd nativeAd) {
        try {
            HashMap<String, Object> map = this.f73479e.get(Integer.valueOf(nativeAd.hashCode()));
            if (map != null) {
                return (RelativeLayout) map.get("native_parent_view_key");
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m80729b() {
        m80730b(1);
    }

    /* JADX INFO: renamed from: b */
    public void m80730b(int i) {
        this.f73476b.mo78749l(i);
    }

    /* JADX INFO: renamed from: c */
    public ParamsReview m80731c(NativeAd nativeAd) {
        try {
            return this.f73476b.m80708j(this.f73476b.m80709m(m80717a(nativeAd.hashCode())));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m80732d(NativeAd nativeAd) {
        try {
            C23432c c23432c = this.f73476b;
            if (c23432c != null) {
                return c23432c.m80710m(c23432c.m80709m(m80717a(nativeAd.hashCode())));
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23408e
    public void onAdLoadFailed(AdError adError) {
        InterfaceC23407d interfaceC23407d = this.f73475a;
        if (interfaceC23407d != null) {
            interfaceC23407d.onAdLoadFailed(adError);
        }
    }
}
