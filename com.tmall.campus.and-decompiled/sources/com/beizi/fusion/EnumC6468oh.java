package com.beizi.fusion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.beizi.fusion.oh */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EnumC6468oh {

    /* JADX INFO: renamed from: a */
    public static final EnumC6468oh f25563a = new a("DEFAULT", 0);

    /* JADX INFO: renamed from: b */
    public static final EnumC6468oh f25564b = new EnumC6468oh("STRING", 1) { // from class: com.beizi.fusion.oh.b
        {
            a aVar = null;
        }
    };

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ EnumC6468oh[] f25565c = m23511a();

    /* JADX INFO: renamed from: com.beizi.fusion.oh$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a extends EnumC6468oh {
        public a(String str, int i) {
            super(str, i, null);
        }
    }

    private EnumC6468oh(String str, int i) {
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ EnumC6468oh[] m23511a() {
        return new EnumC6468oh[]{f25563a, f25564b};
    }

    public static EnumC6468oh valueOf(String str) {
        return (EnumC6468oh) Enum.valueOf(EnumC6468oh.class, str);
    }

    public static EnumC6468oh[] values() {
        return (EnumC6468oh[]) f25565c.clone();
    }

    public /* synthetic */ EnumC6468oh(String str, int i, a aVar) {
        this(str, i);
    }
}
