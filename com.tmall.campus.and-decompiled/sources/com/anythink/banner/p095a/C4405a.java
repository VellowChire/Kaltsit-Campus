package com.anythink.banner.p095a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.anythink.banner.unitgroup.api.CustomBannerAdapter;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdMultipleLoadedListener;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.inner.mixad.p129b.C4709b;
import com.anythink.core.common.p117d.C4553c;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.InterfaceC4551a;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4828a;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4829b;
import com.anythink.core.common.p145l.p151d.C4834a;
import com.anythink.core.common.p145l.p152e.AbstractC4836a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.banner.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4405a {

    /* JADX INFO: renamed from: a */
    public static final String f10150a = C4559i.o.f11462c + C4405a.class.getSimpleName();

    /* JADX INFO: renamed from: e */
    private static final Map<String, C4405a> f10151e = new ConcurrentHashMap(3);

    /* JADX INFO: renamed from: b */
    private final Context f10152b;

    /* JADX INFO: renamed from: c */
    private final String f10153c;

    /* JADX INFO: renamed from: d */
    private final C4575f f10154d;

    /* JADX INFO: renamed from: a */
    public static C4405a m7151a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, C4405a> map = f10151e;
        C4405a c4405a = map.get(str);
        if (c4405a == null) {
            synchronized (C4405a.class) {
                if (c4405a == null) {
                    try {
                        c4405a = new C4405a(context, str);
                        map.put(str, c4405a);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return c4405a;
    }

    private C4405a(Context context, String str) {
        this.f10152b = context.getApplicationContext();
        this.f10153c = str;
        this.f10154d = C4575f.m8382a(context, str, "2");
    }

    /* JADX INFO: renamed from: a */
    public final void m7158a(Context context, int i, InterfaceC4551a interfaceC4551a, C4553c c4553c, ATAdMultipleLoadedListener aTAdMultipleLoadedListener, Map<String, Object> map, ATAdRequest aTAdRequest) {
        C4619ar c4619ar = new C4619ar();
        c4619ar.f12585d = c4553c;
        c4619ar.f12587f = aTAdMultipleLoadedListener;
        c4619ar.m9076a(context);
        c4619ar.m9077a(aTAdRequest);
        c4619ar.f12584c = i;
        if (map != null) {
            try {
                c4619ar.f12588g = new HashMap(map);
            } catch (Throwable unused) {
            }
        }
        if (aTAdRequest != null) {
            c4619ar.f12593l = aTAdRequest.getATAdxBidFloorInfo();
        }
        this.f10154d.m8450b(this.f10152b, "2", this.f10153c, c4619ar, interfaceC4551a);
    }

    /* JADX INFO: renamed from: a */
    public final String m7156a() {
        C4575f c4575f = this.f10154d;
        if (c4575f != null) {
            return c4575f.m8458h();
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public final List<ATAdInfo> m7157a(Context context) {
        return this.f10154d.m8435a(context);
    }

    /* JADX INFO: renamed from: a */
    public final ATAdStatusInfo m7154a(Context context, Map<String, Object> map) {
        return this.f10154d.m8432a(context, map);
    }

    /* JADX INFO: renamed from: a */
    public final C4655c m7155a(Context context, boolean z, C4606ae c4606ae) {
        return this.f10154d.m8447b(context, false, z, c4606ae);
    }

    /* JADX INFO: renamed from: a */
    public final void m7159a(C4655c c4655c) {
        this.f10154d.m8441a(c4655c);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7160b() {
        return this.f10154d.m8457g();
    }

    /* JADX INFO: renamed from: a */
    public final View m7153a(Context context, C4655c c4655c, CustomBannerAdapter customBannerAdapter, final C4406b c4406b, ATNativeAdCustomRender aTNativeAdCustomRender) {
        if (customBannerAdapter != null && c4655c != null) {
            if (!customBannerAdapter.isMixNative()) {
                customBannerAdapter.setAdEventListener(c4406b);
                return customBannerAdapter.getBannerView();
            }
            if (c4655c.m9860f() == null) {
                return null;
            }
            InterfaceC4828a interfaceC4828aM10932a = C4709b.m10932a(customBannerAdapter, new C4834a.a().m11478a(context).m11481a(customBannerAdapter.getTrackingInfo()).m11480a(c4655c.m9860f()).m11479a(aTNativeAdCustomRender).m11483a(new AbstractC4836a(c4655c) { // from class: com.anythink.banner.a.a.1
                @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
                public final void onAdImpressed() {
                    C4406b c4406b2 = c4406b;
                    if (c4406b2 != null) {
                        c4406b2.onBannerAdShow();
                    }
                }

                @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
                public final void onAdClicked(View view) {
                    super.onAdClicked(view);
                    C4406b c4406b2 = c4406b;
                    if (c4406b2 != null) {
                        c4406b2.onBannerAdClicked();
                    }
                }

                @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
                public final void onClose() {
                    C4406b c4406b2 = c4406b;
                    if (c4406b2 != null) {
                        c4406b2.onBannerAdClose();
                    }
                }

                @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
                public final void onDeeplinkCallback(boolean z) {
                    C4406b c4406b2 = c4406b;
                    if (c4406b2 != null) {
                        c4406b2.onDeeplinkCallback(z);
                    }
                }

                @Override // com.anythink.core.common.p145l.p152e.AbstractC4836a, com.anythink.core.common.p145l.p152e.p153a.InterfaceC4838b
                public final void onDownloadConfirmCallback(Context context2, View view, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
                    C4406b c4406b2 = c4406b;
                    if (c4406b2 != null) {
                        c4406b2.onDownloadConfirm(context2, aTNetworkConfirmInfo);
                    }
                }
            }).m11485a());
            if (interfaceC4828aM10932a instanceof InterfaceC4829b) {
                return ((InterfaceC4829b) interfaceC4828aM10932a).mo10934a();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m7152a(String str) {
        Map<String, C4405a> map = f10151e;
        if (map == null || TextUtils.isEmpty(str)) {
            return;
        }
        map.remove(str);
    }
}
