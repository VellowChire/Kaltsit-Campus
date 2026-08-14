package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.p7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6486p7 {
    RENDER_UNKNOWN(0),
    RENDER_VIDEO(1),
    RENDER_PIC(2),
    RENDER_H5(3),
    RENDER_JSON(4),
    RENDER_VAST_VIDEO(5),
    RENDER_UNIFIED(6);


    /* JADX INFO: renamed from: a */
    private final int f25774a;

    EnumC6486p7(int i) {
        this.f25774a = i;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC6486p7 m23763a(int i) {
        switch (i) {
            case 0:
                return RENDER_UNKNOWN;
            case 1:
                return RENDER_VIDEO;
            case 2:
                return RENDER_PIC;
            case 3:
                return RENDER_H5;
            case 4:
                return RENDER_JSON;
            case 5:
                return RENDER_VAST_VIDEO;
            case 6:
                return RENDER_UNIFIED;
            default:
                return null;
        }
    }
}
