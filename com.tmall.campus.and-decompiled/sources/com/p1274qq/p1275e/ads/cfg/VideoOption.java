package com.p1274qq.p1275e.ads.cfg;

import com.p1274qq.p1275e.comm.util.GDTLogger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class VideoOption {

    /* JADX INFO: renamed from: a */
    private final boolean f64631a;

    /* JADX INFO: renamed from: b */
    private final int f64632b;

    /* JADX INFO: renamed from: c */
    private final boolean f64633c;

    /* JADX INFO: renamed from: d */
    private final boolean f64634d;

    /* JADX INFO: renamed from: e */
    private final boolean f64635e;

    /* JADX INFO: renamed from: f */
    private final boolean f64636f;

    /* JADX INFO: renamed from: g */
    private final boolean f64637g;

    /* JADX INFO: renamed from: h */
    private final int f64638h;

    /* JADX INFO: renamed from: i */
    private final int f64639i;

    public static final class AutoPlayPolicy {
        public static final int ALWAYS = 1;
        public static final int NEVER = 2;
        public static final int WIFI = 0;
    }

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private boolean f64640a = true;

        /* JADX INFO: renamed from: b */
        private int f64641b = 1;

        /* JADX INFO: renamed from: c */
        private boolean f64642c = true;

        /* JADX INFO: renamed from: d */
        private boolean f64643d = true;

        /* JADX INFO: renamed from: e */
        private boolean f64644e = true;

        /* JADX INFO: renamed from: f */
        private boolean f64645f = false;

        /* JADX INFO: renamed from: g */
        private boolean f64646g = false;

        /* JADX INFO: renamed from: h */
        private int f64647h;

        /* JADX INFO: renamed from: i */
        private int f64648i;

        public VideoOption build() {
            return new VideoOption(this);
        }

        public Builder setAutoPlayMuted(boolean z) {
            this.f64640a = z;
            return this;
        }

        public Builder setAutoPlayPolicy(int i) {
            if (i < 0 || i > 2) {
                GDTLogger.m76282e("setAutoPlayPolicy 设置失败，值只能为0到2之间的数值, 重置为 : 1");
                i = 1;
            }
            this.f64641b = i;
            return this;
        }

        @Deprecated
        public Builder setDetailPageMuted(boolean z) {
            this.f64646g = z;
            return this;
        }

        @Deprecated
        public Builder setEnableDetailPage(boolean z) {
            this.f64644e = z;
            return this;
        }

        public Builder setEnableUserControl(boolean z) {
            this.f64645f = z;
            return this;
        }

        public Builder setMaxVideoDuration(int i) {
            this.f64647h = i;
            return this;
        }

        public Builder setMinVideoDuration(int i) {
            this.f64648i = i;
            return this;
        }

        public Builder setNeedCoverImage(boolean z) {
            this.f64643d = z;
            return this;
        }

        public Builder setNeedProgressBar(boolean z) {
            this.f64642c = z;
            return this;
        }
    }

    private VideoOption(Builder builder) {
        this.f64631a = builder.f64640a;
        this.f64632b = builder.f64641b;
        this.f64633c = builder.f64642c;
        this.f64634d = builder.f64643d;
        this.f64635e = builder.f64644e;
        this.f64636f = builder.f64645f;
        this.f64637g = builder.f64646g;
        this.f64638h = builder.f64647h;
        this.f64639i = builder.f64648i;
    }

    public boolean getAutoPlayMuted() {
        return this.f64631a;
    }

    public int getAutoPlayPolicy() {
        return this.f64632b;
    }

    public int getMaxVideoDuration() {
        return this.f64638h;
    }

    public int getMinVideoDuration() {
        return this.f64639i;
    }

    public JSONObject getOptions() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("autoPlayMuted", Boolean.valueOf(this.f64631a));
            jSONObject.putOpt("autoPlayPolicy", Integer.valueOf(this.f64632b));
            jSONObject.putOpt("detailPageMuted", Boolean.valueOf(this.f64637g));
        } catch (Exception e) {
            e.getMessage();
        }
        return jSONObject;
    }

    @Deprecated
    public boolean isDetailPageMuted() {
        return this.f64637g;
    }

    @Deprecated
    public boolean isEnableDetailPage() {
        return this.f64635e;
    }

    public boolean isEnableUserControl() {
        return this.f64636f;
    }

    public boolean isNeedCoverImage() {
        return this.f64634d;
    }

    public boolean isNeedProgressBar() {
        return this.f64633c;
    }
}
