package p007cj.mobile.p013jt.core.modle;

/* JADX INFO: loaded from: classes.dex */
public class AdError {

    /* JADX INFO: renamed from: a */
    public final int f3629a;

    /* JADX INFO: renamed from: b */
    public final String f3630b;

    /* JADX INFO: renamed from: c */
    public final String f3631c;

    /* JADX INFO: renamed from: d */
    public final String f3632d;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        public int f3633a;

        /* JADX INFO: renamed from: b */
        public String f3634b;

        /* JADX INFO: renamed from: c */
        public String f3635c;

        /* JADX INFO: renamed from: d */
        public String f3636d;

        public Builder() {
            AdErrorCode adErrorCode = AdErrorCode.UNKNOWN;
            this.f3633a = adErrorCode.f3638a;
            this.f3634b = adErrorCode.f3639b;
            this.f3635c = "";
            this.f3636d = "";
        }

        public AdError build() {
            return new AdError(this);
        }

        public Builder fromAdErrorCode(AdErrorCode adErrorCode) {
            this.f3633a = adErrorCode.f3638a;
            this.f3634b = adErrorCode.f3639b;
            return this;
        }

        public Builder setCode(int i) {
            this.f3633a = i;
            return this;
        }

        public Builder setMessage(String str) {
            this.f3634b = str;
            return this;
        }

        public Builder setPlatFormCode(String str) {
            this.f3635c = str;
            return this;
        }

        public Builder setPlatFormMsg(String str) {
            this.f3636d = str;
            return this;
        }
    }

    public AdError(Builder builder) {
        this.f3629a = builder.f3633a;
        this.f3630b = builder.f3634b;
        this.f3631c = builder.f3635c;
        this.f3632d = builder.f3636d;
    }

    public int getCode() {
        return this.f3629a;
    }

    public String getMessage() {
        return this.f3630b;
    }

    public String getPlatFormCode() {
        return this.f3631c;
    }

    public String getPlatFormMsg() {
        return this.f3632d;
    }

    public String toString() {
        return "AdError{code=" + this.f3629a + ", message='" + this.f3630b + "', platFormCode='" + this.f3631c + "', platFormMsg='" + this.f3632d + "'}";
    }
}
