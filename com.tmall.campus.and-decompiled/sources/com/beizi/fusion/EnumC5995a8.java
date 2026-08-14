package com.beizi.fusion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.beizi.fusion.a8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EnumC5995a8 implements InterfaceC6080b8 {

    /* JADX INFO: renamed from: a */
    public static final EnumC5995a8 f22770a = new a("IDENTITY", 0);

    /* JADX INFO: renamed from: b */
    public static final EnumC5995a8 f22771b = new EnumC5995a8("UPPER_CAMEL_CASE", 1) { // from class: com.beizi.fusion.a8.b
        {
            a aVar = null;
        }
    };

    /* JADX INFO: renamed from: c */
    public static final EnumC5995a8 f22772c = new EnumC5995a8("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: com.beizi.fusion.a8.c
        {
            a aVar = null;
        }
    };

    /* JADX INFO: renamed from: d */
    public static final EnumC5995a8 f22773d = new EnumC5995a8("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: com.beizi.fusion.a8.d
        {
            a aVar = null;
        }
    };

    /* JADX INFO: renamed from: e */
    public static final EnumC5995a8 f22774e = new EnumC5995a8("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: com.beizi.fusion.a8.e
        {
            a aVar = null;
        }
    };

    /* JADX INFO: renamed from: f */
    public static final EnumC5995a8 f22775f = new EnumC5995a8("LOWER_CASE_WITH_DASHES", 5) { // from class: com.beizi.fusion.a8.f
        {
            a aVar = null;
        }
    };

    /* JADX INFO: renamed from: g */
    public static final EnumC5995a8 f22776g = new EnumC5995a8("LOWER_CASE_WITH_DOTS", 6) { // from class: com.beizi.fusion.a8.g
        {
            a aVar = null;
        }
    };

    /* JADX INFO: renamed from: h */
    private static final /* synthetic */ EnumC5995a8[] f22777h = m19475a();

    /* JADX INFO: renamed from: com.beizi.fusion.a8$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a extends EnumC5995a8 {
        public a(String str, int i) {
            super(str, i, null);
        }
    }

    private EnumC5995a8(String str, int i) {
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ EnumC5995a8[] m19475a() {
        return new EnumC5995a8[]{f22770a, f22771b, f22772c, f22773d, f22774e, f22775f, f22776g};
    }

    public static EnumC5995a8 valueOf(String str) {
        return (EnumC5995a8) Enum.valueOf(EnumC5995a8.class, str);
    }

    public static EnumC5995a8[] values() {
        return (EnumC5995a8[]) f22777h.clone();
    }

    public /* synthetic */ EnumC5995a8(String str, int i, a aVar) {
        this(str, i);
    }
}
