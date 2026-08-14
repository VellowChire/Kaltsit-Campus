package com.ubixnow.adtype.splash.api;

import com.ubixnow.core.common.BaseDevConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class UMNSplashParams extends BaseDevConfig {
    public int height;
    public int width;

    public static class Builder extends BaseDevConfig.Builder {
        private int width = 0;
        private int height = 0;

        @Override // com.ubixnow.core.common.BaseDevConfig.Builder
        public /* bridge */ /* synthetic */ BaseDevConfig.Builder setExtra(Map map) {
            return setExtra((Map<String, Object>) map);
        }

        public Builder setSplashHeight(int i) {
            this.height = i;
            return this;
        }

        public Builder setSplashWidth(int i) {
            this.width = i;
            return this;
        }

        @Override // com.ubixnow.core.common.BaseDevConfig.Builder
        public UMNSplashParams build() {
            return new UMNSplashParams(this);
        }

        @Override // com.ubixnow.core.common.BaseDevConfig.Builder
        public Builder fetchAdTimeOut(int i) {
            this.timeout = i;
            return this;
        }

        @Override // com.ubixnow.core.common.BaseDevConfig.Builder
        public Builder setExtra(Map<String, Object> map) {
            this.map = map;
            return this;
        }

        @Override // com.ubixnow.core.common.BaseDevConfig.Builder
        public Builder setSlotId(String str) {
            this.slotId = str;
            return this;
        }
    }

    private UMNSplashParams(Builder builder) {
        this.slotId = builder.slotId;
        this.map = builder.map;
        this.width = builder.width;
        this.height = builder.height;
        this.timeout = builder.timeout;
    }
}
