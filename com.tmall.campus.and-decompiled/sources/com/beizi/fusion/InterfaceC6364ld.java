package com.beizi.fusion;

import com.amap.api.location.AMapLocation;

/* JADX INFO: renamed from: com.beizi.fusion.ld */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6364ld {

    /* JADX INFO: renamed from: com.beizi.fusion.ld$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a {
        WGS_84(AMapLocation.COORD_TYPE_WGS84),
        GCJ_02(AMapLocation.COORD_TYPE_GCJ02),
        BD_09("BD09");


        /* JADX INFO: renamed from: a */
        private final String f24975a;

        a(String str) {
            this.f24975a = str;
        }

        /* JADX INFO: renamed from: b */
        public String m22732b() {
            return this.f24975a;
        }
    }

    /* JADX INFO: renamed from: a */
    double mo22727a();

    /* JADX INFO: renamed from: b */
    double mo22728b();

    /* JADX INFO: renamed from: c */
    a mo22729c();

    /* JADX INFO: renamed from: d */
    long mo22730d();
}
