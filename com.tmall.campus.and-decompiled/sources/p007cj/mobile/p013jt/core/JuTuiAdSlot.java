package p007cj.mobile.p013jt.core;

/* JADX INFO: loaded from: classes.dex */
public class JuTuiAdSlot {

    /* JADX INFO: renamed from: a */
    public final String f3498a;

    /* JADX INFO: renamed from: b */
    public final int f3499b;

    /* JADX INFO: renamed from: c */
    public final int f3500c;

    /* JADX INFO: renamed from: d */
    public final int f3501d;

    /* JADX INFO: renamed from: e */
    public final int f3502e;

    /* JADX INFO: renamed from: f */
    public final int f3503f;

    /* JADX INFO: renamed from: g */
    public final boolean f3504g;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        public String f3505a;

        /* JADX INFO: renamed from: b */
        public int f3506b;

        /* JADX INFO: renamed from: d */
        public int f3508d;

        /* JADX INFO: renamed from: e */
        public int f3509e;

        /* JADX INFO: renamed from: f */
        public int f3510f;

        /* JADX INFO: renamed from: c */
        public int f3507c = 1;

        /* JADX INFO: renamed from: g */
        public boolean f3511g = true;

        public JuTuiAdSlot build() {
            return new JuTuiAdSlot(this);
        }

        public Builder setAdType(int i) {
            this.f3506b = i;
            return this;
        }

        public Builder setFetchTime(int i) {
            this.f3510f = i;
            return this;
        }

        public Builder setHeight(int i) {
            this.f3509e = i;
            return this;
        }

        public Builder setMaxAdNum(int i) {
            this.f3507c = Math.max(i, 1);
            return this;
        }

        public Builder setShakeAble(boolean z) {
            this.f3511g = z;
            return this;
        }

        public Builder setSlotId(String str) {
            this.f3505a = str;
            return this;
        }

        public Builder setWidth(int i) {
            this.f3508d = i;
            return this;
        }
    }

    public JuTuiAdSlot(Builder builder) {
        this.f3503f = 5000;
        this.f3498a = builder.f3505a;
        this.f3499b = builder.f3506b;
        this.f3500c = builder.f3507c;
        this.f3501d = builder.f3508d;
        this.f3502e = builder.f3509e;
        this.f3503f = builder.f3510f;
        this.f3504g = builder.f3511g;
    }

    public int getAdType() {
        return this.f3499b;
    }

    public int getFetchTime() {
        return this.f3503f;
    }

    public int getHeight() {
        return this.f3502e;
    }

    public boolean getIsMute() {
        return true;
    }

    public int getMaxAdNum() {
        return this.f3500c;
    }

    public String getSlotId() {
        return this.f3498a;
    }

    public int getWidth() {
        return this.f3501d;
    }

    public boolean isShakeAble() {
        return this.f3504g;
    }
}
