package com.ubixnow.adtype.banner.api;

import com.ubixnow.core.common.BaseDevConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class UMNBannerParams extends BaseDevConfig {
    public int height;
    public int width;

    public static class Builder extends BaseDevConfig.Builder {
        private int width = 320;
        private int height = 50;

        @Override // com.ubixnow.core.common.BaseDevConfig.Builder
        public BaseDevConfig.Builder setExtra(Map<String, Object> map) {
            this.map = map;
            return this;
        }

        public Builder setHeight(int i) {
            this.height = i;
            return this;
        }

        public Builder setWidth(int i) {
            this.width = i;
            return this;
        }

        @Override // com.ubixnow.core.common.BaseDevConfig.Builder
        public UMNBannerParams build() {
            return new UMNBannerParams(this);
        }

        @Override // com.ubixnow.core.common.BaseDevConfig.Builder
        public Builder fetchAdTimeOut(int i) {
            this.timeout = i;
            return this;
        }

        @Override // com.ubixnow.core.common.BaseDevConfig.Builder
        public Builder setSlotId(String str) {
            this.slotId = str;
            return this;
        }
    }

    private UMNBannerParams(Builder builder) {
        this.slotId = builder.slotId;
        this.map = builder.map;
        this.width = builder.width;
        this.height = builder.height;
        this.timeout = builder.timeout;
    }
}
