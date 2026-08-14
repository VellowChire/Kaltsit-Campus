package com.anythink.core.common.p164n.p166b.p167a.p172e;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.b */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC4970b {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);


    /* JADX INFO: renamed from: l */
    public final int f15754l;

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ EnumC4970b[] m12197a() {
        return new EnumC4970b[]{NO_ERROR, PROTOCOL_ERROR, INTERNAL_ERROR, FLOW_CONTROL_ERROR, REFUSED_STREAM, CANCEL, COMPRESSION_ERROR, CONNECT_ERROR, ENHANCE_YOUR_CALM, INADEQUATE_SECURITY, HTTP_1_1_REQUIRED};
    }

    EnumC4970b(int i) {
        this.f15754l = i;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC4970b m12196a(int i) {
        for (EnumC4970b enumC4970b : values()) {
            if (enumC4970b.f15754l == i) {
                return enumC4970b;
            }
        }
        return null;
    }
}
