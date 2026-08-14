package com.byazt.p575oy;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.SparseArray;
import com.byazt.orr.C9361i;
import com.byazt.p364fe.C7763dt;
import com.byazt.p364fe.C7764t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.kuaishou.weapon.p887p0.C12995g;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.oy.pw */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 34})
public class C9409pw extends C7763dt implements Serializable, Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f41868a;

    /* JADX INFO: renamed from: vf */
    public C7763dt f41869vf;

    @Override // com.byazt.p364fe.C7763dt
    public boolean isCanUsePermissionRecordAudio() {
        return false;
    }

    public C9409pw(C7763dt c7763dt) {
        super(null);
        this.f41868a = 0;
        this.f41869vf = c7763dt;
    }

    @Override // com.byazt.p364fe.C7763dt
    public boolean isCanUseLocation() {
        C7763dt c7763dt = this.f41869vf;
        if (c7763dt == null) {
            if (!super.isCanUseLocation() || !C9361i.m44241vf().m44248vf(C9390c.getContext(), C12995g.f54647h) || !C9361i.m44241vf().m44248vf(C9390c.getContext(), C12995g.f54646g)) {
                return false;
            }
        } else if (!c7763dt.isCanUseLocation() || !C9361i.m44241vf().m44248vf(C9390c.getContext(), C12995g.f54647h) || !C9361i.m44241vf().m44248vf(C9390c.getContext(), C12995g.f54646g)) {
            return false;
        }
        return true;
    }

    @Override // com.byazt.p364fe.C7763dt
    public C7764t getTTLocation() {
        C7763dt c7763dt = this.f41869vf;
        if (c7763dt == null) {
            return super.getTTLocation();
        }
        return c7763dt.getTTLocation();
    }

    @Override // com.byazt.p364fe.C7763dt
    public boolean alist() {
        C7763dt c7763dt = this.f41869vf;
        if (c7763dt == null) {
            return super.alist();
        }
        return c7763dt.alist();
    }

    @Override // com.byazt.p364fe.C7763dt
    public boolean isCanUsePhoneState() {
        C7763dt c7763dt = this.f41869vf;
        if (c7763dt == null) {
            return super.isCanUsePhoneState();
        }
        return c7763dt.isCanUsePhoneState() && C9361i.m44241vf().m44248vf(C9390c.getContext(), "android.permission.READ_PHONE_STATE");
    }

    @Override // com.byazt.p364fe.C7763dt
    public String getDevImei() {
        C7763dt c7763dt = this.f41869vf;
        if (c7763dt == null) {
            return super.getDevImei();
        }
        return c7763dt.getDevImei();
    }

    @Override // com.byazt.p364fe.C7763dt
    public boolean isCanUseWifiState() {
        C7763dt c7763dt = this.f41869vf;
        if (c7763dt == null) {
            return super.isCanUseWifiState();
        }
        return c7763dt.isCanUseWifiState() && C9361i.m44241vf().m44248vf(C9390c.getContext(), C12995g.f54643d);
    }

    @Override // com.byazt.p364fe.C7763dt
    public String getMacAddress() {
        C7763dt c7763dt = this.f41869vf;
        if (c7763dt == null) {
            return super.getMacAddress();
        }
        return c7763dt.getMacAddress();
    }

    @Override // com.byazt.p364fe.C7763dt
    public boolean isCanUseWriteExternal() {
        if (this.f41869vf == null) {
            return super.isCanUseWriteExternal();
        }
        Context context = C9390c.getContext();
        if (context == null) {
            return super.isCanUseWriteExternal();
        }
        boolean zM44248vf = C9361i.m44241vf().m44248vf(context, "android.permission.WRITE_EXTERNAL_STORAGE");
        boolean zIsCanUseWriteExternal = this.f41869vf.isCanUseWriteExternal();
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        int i = applicationInfo.targetSdkVersion;
        int i2 = Build.VERSION.SDK_INT;
        return i2 >= 30 ? i < 30 ? zM44248vf && zIsCanUseWriteExternal && m44705vf(applicationInfo) : zIsCanUseWriteExternal : i2 == 29 ? zM44248vf && zIsCanUseWriteExternal && m44705vf(applicationInfo) : zIsCanUseWriteExternal && zM44248vf;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m44705vf(ApplicationInfo applicationInfo) {
        try {
            if (this.f41868a == 0) {
                Field declaredField = ApplicationInfo.class.getDeclaredField("privateFlags");
                declaredField.setAccessible(true);
                this.f41868a = ((Integer) declaredField.get(applicationInfo)).intValue();
            }
            return (this.f41868a & 536870912) != 0;
        } catch (Throwable th) {
            C10944h.m53426vf().m53487vf("hasLegacyStorage", th);
            return false;
        }
    }

    @Override // com.byazt.p364fe.C7763dt
    public String getDevOaid() {
        C7763dt c7763dt = this.f41869vf;
        if (c7763dt == null) {
            return super.getDevOaid();
        }
        return c7763dt.getDevOaid();
    }

    @Override // com.byazt.p364fe.C7763dt
    public boolean isCanUseAndroidId() {
        C7763dt c7763dt = this.f41869vf;
        if (c7763dt == null) {
            return super.isCanUseAndroidId();
        }
        return c7763dt.isCanUseAndroidId();
    }

    @Override // com.byazt.p364fe.C7763dt
    public String getAndroidId() {
        C7763dt c7763dt = this.f41869vf;
        if (c7763dt == null) {
            return super.getAndroidId();
        }
        return c7763dt.getAndroidId();
    }

    @Override // com.byazt.p364fe.C7763dt
    public Map<String, Object> userPrivacyConfig() {
        if (C9414td.f41929dt < 6408) {
            return null;
        }
        C7763dt c7763dt = this.f41869vf;
        if (c7763dt == null) {
            return super.userPrivacyConfig();
        }
        return c7763dt.userPrivacyConfig();
    }

    @Override // com.byazt.p364fe.C7763dt
    public boolean isCanUseMessage() {
        if (C9414td.f41929dt < 7000) {
            return true;
        }
        C7763dt c7763dt = this.f41869vf;
        if (c7763dt == null) {
            return super.isCanUseMessage();
        }
        return c7763dt.isCanUseMessage();
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // java.util.function.Function
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            r1 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            java.lang.Object r6 = r6.get(r1)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            switch(r6) {
                case 262101: goto L9a;
                case 262102: goto L70;
                case 262103: goto L67;
                case 262104: goto L5e;
                case 262105: goto L59;
                case 262106: goto L50;
                case 262107: goto L4b;
                case 262108: goto L42;
                case 262109: goto L3d;
                case 262110: goto L34;
                case 262111: goto L2b;
                case 262112: goto L26;
                default: goto L14;
            }
        L14:
            switch(r6) {
                case 262119: goto L21;
                case 262120: goto L18;
                default: goto L17;
            }
        L17:
            return r0
        L18:
            boolean r6 = r5.isCanUseMessage()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L21:
            java.util.Map r6 = r5.userPrivacyConfig()
            return r6
        L26:
            java.lang.String r6 = r5.getAndroidId()
            return r6
        L2b:
            boolean r6 = r5.isCanUsePermissionRecordAudio()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L34:
            boolean r6 = r5.isCanUseAndroidId()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L3d:
            java.lang.String r6 = r5.getDevOaid()
            return r6
        L42:
            boolean r6 = r5.isCanUseWriteExternal()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L4b:
            java.lang.String r6 = r5.getMacAddress()
            return r6
        L50:
            boolean r6 = r5.isCanUseWifiState()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L59:
            java.lang.String r6 = r5.getDevImei()
            return r6
        L5e:
            boolean r6 = r5.isCanUsePhoneState()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L67:
            boolean r6 = r5.alist()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L70:
            com.byazt.fe.t r6 = r5.getTTLocation()
            if (r6 == 0) goto L99
            double r0 = r6.m34160vf()
            double r2 = r6.m34159a()
            com.byazt.evl.vf r6 = com.byazt.evl.C7715vf.m33669vf()
            r4 = 262001(0x3ff71, float:3.67142E-40)
            com.byazt.evl.vf r6 = r6.m33674vf(r4, r0)
            r0 = 262002(0x3ff72, float:3.67143E-40)
            com.byazt.evl.vf r6 = r6.m33674vf(r0, r2)
            com.bykv.vk.openvk.api.proto.PluginValueSet r6 = r6.m33673a()
            android.util.SparseArray r6 = r6.sparseArray()
            return r6
        L99:
            return r0
        L9a:
            boolean r6 = r5.isCanUseLocation()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.p575oy.C9409pw.apply(android.util.SparseArray):java.lang.Object");
    }
}
