package com.beizi.fusion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.beizi.fusion.cp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EnumC6125cp implements InterfaceC6152dp {

    /* JADX INFO: renamed from: a */
    public static final EnumC6125cp f23381a = new a("DOUBLE", 0);

    /* JADX INFO: renamed from: b */
    public static final EnumC6125cp f23382b = new EnumC6125cp("LAZILY_PARSED_NUMBER", 1) { // from class: com.beizi.fusion.cp.b
        {
            a aVar = null;
        }
    };

    /* JADX INFO: renamed from: c */
    public static final EnumC6125cp f23383c = new EnumC6125cp("LONG_OR_DOUBLE", 2) { // from class: com.beizi.fusion.cp.c
        {
            a aVar = null;
        }
    };

    /* JADX INFO: renamed from: d */
    public static final EnumC6125cp f23384d = new EnumC6125cp("BIG_DECIMAL", 3) { // from class: com.beizi.fusion.cp.d
        {
            a aVar = null;
        }
    };

    /* JADX INFO: renamed from: e */
    private static final /* synthetic */ EnumC6125cp[] f23385e = m20502a();

    /* JADX INFO: renamed from: com.beizi.fusion.cp$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a extends EnumC6125cp {
        public a(String str, int i) {
            super(str, i, null);
        }
    }

    private EnumC6125cp(String str, int i) {
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ EnumC6125cp[] m20502a() {
        return new EnumC6125cp[]{f23381a, f23382b, f23383c, f23384d};
    }

    public static EnumC6125cp valueOf(String str) {
        return (EnumC6125cp) Enum.valueOf(EnumC6125cp.class, str);
    }

    public static EnumC6125cp[] values() {
        return (EnumC6125cp[]) f23385e.clone();
    }

    public /* synthetic */ EnumC6125cp(String str, int i, a aVar) {
        this(str, i);
    }
}
