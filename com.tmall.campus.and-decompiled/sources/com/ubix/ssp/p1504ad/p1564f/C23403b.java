package com.ubix.ssp.p1504ad.p1564f;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.AdSize;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.open.nativee.NativeAd;
import com.ubix.ssp.open.nativee.UBiXNativeInteractionListener;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23157a;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23405b;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23408e;
import com.ubix.ssp.p1504ad.p1569i.C23432c;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ubix.ssp.ad.f.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23403b implements InterfaceC23408e {

    /* JADX INFO: renamed from: a */
    private InterfaceC23405b f73280a;

    /* JADX INFO: renamed from: b */
    private C23432c f73281b;

    /* JADX INFO: renamed from: c */
    private AdSize f73282c;

    /* JADX INFO: renamed from: d */
    private SoftReference<Context> f73283d;

    /* JADX INFO: renamed from: e */
    private C23402a f73284e;

    /* JADX INFO: renamed from: f */
    private NativeAd f73285f;

    /* JADX INFO: renamed from: g */
    private boolean f73286g;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.f.b$a */
    public class a implements AbstractC23206e.b {
        public a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z) {
            C23403b.this.m80528b(str);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78767a(AdError adError) {
            C23403b.this.m80527a(adError);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.f.b$b */
    public class b implements UBiXNativeInteractionListener {
        public b() {
        }

        @Override // com.ubix.ssp.open.nativee.UBiXNativeInteractionListener
        public void onAdClicked(View view) {
            if (C23403b.this.f73280a != null) {
                C23403b.this.f73280a.onAdClicked(view);
            }
        }

        @Override // com.ubix.ssp.open.nativee.UBiXNativeInteractionListener
        public void onAdClosed() {
            if (C23403b.this.f73280a != null) {
                C23403b.this.f73280a.onAdClosed();
            }
        }

        @Override // com.ubix.ssp.open.nativee.UBiXNativeInteractionListener
        public void onAdExposeFailed(AdError adError) {
            if (C23403b.this.f73280a != null) {
                C23403b.this.f73280a.onAdExposeFailed(adError);
            }
        }

        @Override // com.ubix.ssp.open.nativee.UBiXNativeInteractionListener
        public void onAdExposed() {
            if (C23403b.this.f73280a != null) {
                C23403b.this.f73280a.onAdExposed();
            }
        }
    }

    public C23403b(Context context, String str) {
        this(context, str, new AdSize(-1, -2));
    }

    public C23403b(Context context, String str, AdSize adSize) {
        this.f73286g = false;
        this.f73283d = new SoftReference<>(context);
        this.f73282c = adSize == null ? new AdSize(-1, -2) : adSize;
        C23432c c23432c = new C23432c(context, str, this);
        this.f73281b = c23432c;
        c23432c.m80713p(3);
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<View> m80524a(ViewGroup viewGroup) {
        ArrayList<View> arrayList = new ArrayList<>();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m80527a(AdError adError) {
        this.f73286g = false;
        this.f73281b.mo78729c(adError);
        this.f73281b.m80705e(adError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m80528b(String str) {
        this.f73281b.mo78755r();
        this.f73281b.m80716w();
        C23157a c23157aM80709m = this.f73281b.m80709m(0);
        Bundle bundle = new Bundle();
        bundle.putStringArray("IMAGE_URL", new String[]{str});
        bundle.putInt("AD_WIDTH", this.f73282c.getWidth());
        bundle.putInt("AD_HEIGHT", this.f73282c.getHeight());
        bundle.putInt("TEMPLATE_ID", c23157aM80709m.f71774o);
        bundle.putString("AD_SOURCE", c23157aM80709m.f71760a.ubixCreative.ubixSource);
        C23402a c23402a = (C23402a) AbstractC23137b.m78792a(this.f73283d.get(), bundle, 3, true);
        this.f73284e = c23402a;
        c23402a.mo78813a(bundle);
        C23432c c23432c = this.f73281b;
        C23402a c23402a2 = this.f73284e;
        c23432c.m80702b(c23157aM80709m, c23402a2, m80524a(c23402a2), this.f73284e.findViewById(600004), new b());
        this.f73286g = true;
        InterfaceC23405b interfaceC23405b = this.f73280a;
        if (interfaceC23405b != null) {
            interfaceC23405b.onAdLoadSucceed();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80529a() {
    }

    /* JADX INFO: renamed from: a */
    public void m80530a(long j) {
        C23157a c23157aM80709m = this.f73281b.m80709m(0);
        if (c23157aM80709m != null) {
            this.f73281b.m80694a(c23157aM80709m, j);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80531a(InterfaceC23405b interfaceC23405b) {
        this.f73280a = interfaceC23405b;
    }

    /* JADX INFO: renamed from: a */
    public void m80532a(String str) {
        C23432c c23432c = this.f73281b;
        if (c23432c != null) {
            c23432c.m80706f(str);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23408e
    /* JADX INFO: renamed from: a */
    public void mo80533a(ArrayList<NativeAd> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        NativeAd nativeAd = arrayList.get(0);
        this.f73285f = nativeAd;
        String imageUrl = nativeAd.getImageUrl();
        this.f73281b.mo78754q();
        AbstractC23206e.m79414b().mo79400a(imageUrl, new a());
    }

    /* JADX INFO: renamed from: a */
    public void m80534a(HashMap<String, String> map) {
        C23157a c23157aM80709m = this.f73281b.m80709m(0);
        if (c23157aM80709m != null) {
            this.f73281b.m80703d(c23157aM80709m, map);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m80535b() {
        C23432c c23432c = this.f73281b;
        if (c23432c != null) {
            return c23432c.m80714u();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public View m80536c() {
        return this.f73284e;
    }

    /* JADX INFO: renamed from: d */
    public ParamsReview m80537d() {
        try {
            C23432c c23432c = this.f73281b;
            if (c23432c == null) {
                return null;
            }
            return this.f73281b.m80708j(c23432c.m80709m(0));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public long m80538e() {
        NativeAd nativeAd = this.f73285f;
        if (nativeAd != null) {
            return nativeAd.getPrice();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: f */
    public boolean m80539f() {
        C23432c c23432c = this.f73281b;
        return c23432c != null && this.f73286g && c23432c.m80710m(c23432c.m80709m(0));
    }

    /* JADX INFO: renamed from: g */
    public void m80540g() {
        this.f73281b.m80715v();
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.InterfaceC23408e
    public void onAdLoadFailed(AdError adError) {
        InterfaceC23405b interfaceC23405b = this.f73280a;
        if (interfaceC23405b != null) {
            interfaceC23405b.onAdLoadFailed(adError);
        }
    }
}
