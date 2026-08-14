package com.beizi.fusion;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import android.text.TextUtils;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.beizi.fusion.InterfaceC6364ld;
import com.kuaishou.weapon.p887p0.C12995g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.lh */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6368lh implements InterfaceC6392md {

    /* JADX INFO: renamed from: c */
    private final Context f24993c;

    /* JADX INFO: renamed from: d */
    private InterfaceC6364ld f24994d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6364ld f24995e;

    /* JADX INFO: renamed from: a */
    private final String f24991a = "scope_loc";

    /* JADX INFO: renamed from: b */
    private final String f24992b = "loc_last";

    /* JADX INFO: renamed from: f */
    private boolean f24996f = false;

    /* JADX INFO: renamed from: g */
    private boolean f24997g = false;

    /* JADX INFO: renamed from: h */
    private long f24998h = 0;

    /* JADX INFO: renamed from: i */
    private boolean f24999i = false;

    /* JADX INFO: renamed from: j */
    private boolean f25000j = false;

    /* JADX INFO: renamed from: com.beizi.fusion.lh$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b implements InterfaceC6364ld {

        /* JADX INFO: renamed from: a */
        private final Location f25001a;

        @Override // com.beizi.fusion.InterfaceC6364ld
        /* JADX INFO: renamed from: a */
        public double mo22727a() {
            return this.f25001a.getLatitude();
        }

        @Override // com.beizi.fusion.InterfaceC6364ld
        /* JADX INFO: renamed from: b */
        public double mo22728b() {
            return this.f25001a.getLongitude();
        }

        @Override // com.beizi.fusion.InterfaceC6364ld
        /* JADX INFO: renamed from: c */
        public InterfaceC6364ld.a mo22729c() {
            return InterfaceC6364ld.a.WGS_84;
        }

        @Override // com.beizi.fusion.InterfaceC6364ld
        /* JADX INFO: renamed from: d */
        public long mo22730d() {
            return this.f25001a.getTime();
        }

        private b(Location location) {
            this.f25001a = location;
        }
    }

    public C6368lh(Context context) {
        this.f24993c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC6364ld m22762b(LocationManager locationManager) {
        List<String> providers = locationManager.getProviders(true);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = providers.iterator();
        while (it.hasNext()) {
            Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
            if (lastKnownLocation != null) {
                arrayList.add(lastKnownLocation);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.beizi.fusion.lh$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C6368lh.m22760a((Location) obj, (Location) obj2);
            }
        });
        return new b((Location) arrayList.get(0));
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC6364ld m22763c(LocationManager locationManager) {
        return this.f24999i ? m22761a(locationManager) : m22762b(locationManager);
    }

    /* JADX INFO: renamed from: d */
    private boolean m22765d() {
        return AbstractC6121cl.m20477b(this.f24993c, C12995g.f54647h);
    }

    /* JADX INFO: renamed from: e */
    private boolean m22766e() {
        return AbstractC6121cl.m20477b(this.f24993c, C12995g.f54646g);
    }

    /* JADX INFO: renamed from: f */
    private boolean m22767f() {
        if (this.f24993c != null) {
            return m22766e() || m22765d();
        }
        return false;
    }

    @Override // com.beizi.fusion.InterfaceC6392md
    /* JADX INFO: renamed from: a */
    public InterfaceC6364ld mo22768a() {
        LocationManager locationManager;
        if (this.f24996f && m22767f() && m22764c()) {
            if (this.f24995e == null && (locationManager = (LocationManager) this.f24993c.getSystemService("location")) != null) {
                this.f24995e = m22763c(locationManager);
            }
            InterfaceC6364ld interfaceC6364ld = this.f24995e;
            if (interfaceC6364ld != null) {
                return interfaceC6364ld;
            }
        }
        return this.f24994d;
    }

    /* JADX INFO: renamed from: c */
    private boolean m22764c() {
        return System.currentTimeMillis() - AbstractC6595t5.m24565a(this.f24993c, "scope_loc", "loc_last", 0L) > this.f24998h;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC6364ld m22761a(LocationManager locationManager) {
        Location lastKnownLocation;
        if (!this.f24997g) {
            this.f24997g = true;
            String bestProvider = locationManager.getBestProvider(new Criteria(), true);
            if (!TextUtils.isEmpty(bestProvider)) {
                lastKnownLocation = locationManager.getLastKnownLocation(bestProvider);
            } else if (m22766e()) {
                lastKnownLocation = locationManager.getLastKnownLocation(GeocodeSearch.GPS);
            } else {
                lastKnownLocation = m22765d() ? locationManager.getLastKnownLocation("network") : null;
            }
            if (lastKnownLocation != null) {
                return new b(lastKnownLocation);
            }
        }
        return null;
    }

    @Override // com.beizi.fusion.InterfaceC6392md
    /* JADX INFO: renamed from: b */
    public void mo22771b() {
        this.f24996f = true;
    }

    @Override // com.beizi.fusion.InterfaceC6392md
    /* JADX INFO: renamed from: b */
    public void mo22772b(boolean z) {
        this.f24999i = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m22760a(Location location, Location location2) {
        return Long.compare(location2.getTime(), location.getTime());
    }

    @Override // com.beizi.fusion.InterfaceC6392md
    /* JADX INFO: renamed from: a */
    public void mo22769a(InterfaceC6364ld interfaceC6364ld) {
        this.f24994d = interfaceC6364ld;
    }

    @Override // com.beizi.fusion.InterfaceC6392md
    /* JADX INFO: renamed from: a */
    public void mo22770a(boolean z) {
        this.f25000j = z;
    }
}
