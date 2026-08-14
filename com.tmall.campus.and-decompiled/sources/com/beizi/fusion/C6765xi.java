package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.xi */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6765xi implements InterfaceC6491pc {

    /* JADX INFO: renamed from: a */
    private final int f27585a;

    /* JADX INFO: renamed from: b */
    private final String f27586b;

    /* JADX INFO: renamed from: com.beizi.fusion.xi$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a implements InterfaceC6491pc {
        ERROR_UNEXPECTED(-99, "error unexpected"),
        ERROR_METHOD(504, "request method error"),
        ERROR_REDIRECT_LOOP(-97, "error redirect loop"),
        ERROR_INVALID_URL(-98, "error invalid request url");


        /* JADX INFO: renamed from: a */
        private final int f27592a;

        /* JADX INFO: renamed from: b */
        private final String f27593b;

        a(int i, String str) {
            this.f27592a = i;
            this.f27593b = str;
        }

        @Override // com.beizi.fusion.InterfaceC6491pc
        /* JADX INFO: renamed from: a */
        public String mo23402a() {
            return this.f27593b;
        }

        @Override // com.beizi.fusion.InterfaceC6491pc
        /* JADX INFO: renamed from: b */
        public int mo23403b() {
            return this.f27592a;
        }
    }

    public C6765xi(int i, String str) {
        this.f27585a = i;
        this.f27586b = str;
    }

    @Override // com.beizi.fusion.InterfaceC6491pc
    /* JADX INFO: renamed from: a */
    public String mo23402a() {
        return this.f27586b;
    }

    @Override // com.beizi.fusion.InterfaceC6491pc
    /* JADX INFO: renamed from: b */
    public int mo23403b() {
        return this.f27585a;
    }
}
