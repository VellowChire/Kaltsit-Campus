package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.k7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6330k7 {
    ADP_UNKNOWN(0),
    ADP_IVIDEO(1),
    ADP_LOADING(2),
    ADP_TABLE(3),
    ADP_BANNER(4),
    ADP_CUSTOMER(5),
    ADP_NATIVE(6);


    /* JADX INFO: renamed from: a */
    private final int f24845a;

    EnumC6330k7(int i) {
        this.f24845a = i;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC6330k7 m22552a(int i) {
        switch (i) {
            case 0:
                return ADP_UNKNOWN;
            case 1:
                return ADP_IVIDEO;
            case 2:
                return ADP_LOADING;
            case 3:
                return ADP_TABLE;
            case 4:
                return ADP_BANNER;
            case 5:
                return ADP_CUSTOMER;
            case 6:
                return ADP_NATIVE;
            default:
                return null;
        }
    }
}
