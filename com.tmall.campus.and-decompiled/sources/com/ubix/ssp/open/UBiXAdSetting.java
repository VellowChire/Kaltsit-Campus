package com.ubix.ssp.open;

import android.text.TextUtils;
import com.ubix.ssp.open.UBiXAdPrivacyManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class UBiXAdSetting {

    /* JADX INFO: renamed from: a */
    private String f73726a = "";

    /* JADX INFO: renamed from: b */
    private Gender f73727b = Gender.Unknown;

    /* JADX INFO: renamed from: c */
    private int f73728c = 0;

    /* JADX INFO: renamed from: d */
    private String f73729d = "";

    /* JADX INFO: renamed from: e */
    private boolean f73730e = false;

    /* JADX INFO: renamed from: f */
    private UBiXAdPrivacyManager f73731f;

    /* JADX INFO: renamed from: g */
    private Map<String, String> f73732g;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f73733a;

        /* JADX INFO: renamed from: d */
        private String f73736d;

        /* JADX INFO: renamed from: f */
        private UBiXAdPrivacyManager f73738f;

        /* JADX INFO: renamed from: g */
        private Map<String, String> f73739g;

        /* JADX INFO: renamed from: b */
        private Gender f73734b = Gender.Unknown;

        /* JADX INFO: renamed from: c */
        private int f73735c = 0;

        /* JADX INFO: renamed from: e */
        private boolean f73737e = false;

        public UBiXAdSetting build() {
            UBiXAdSetting uBiXAdSetting = new UBiXAdSetting();
            uBiXAdSetting.f73728c = this.f73735c;
            uBiXAdSetting.f73726a = TextUtils.isEmpty(this.f73733a) ? "" : this.f73733a;
            uBiXAdSetting.f73727b = this.f73734b;
            uBiXAdSetting.f73729d = TextUtils.isEmpty(this.f73736d) ? "" : this.f73736d;
            uBiXAdSetting.f73730e = this.f73737e;
            UBiXAdPrivacyManager uBiXAdPrivacyManagerBuild = this.f73738f;
            if (uBiXAdPrivacyManagerBuild == null) {
                uBiXAdPrivacyManagerBuild = new UBiXAdPrivacyManager.Builder().build();
            }
            uBiXAdSetting.f73731f = uBiXAdPrivacyManagerBuild;
            uBiXAdSetting.f73732g = this.f73739g;
            return uBiXAdSetting;
        }

        public Builder setAge(int i) {
            this.f73735c = Math.max(0, Math.min(100, i));
            return this;
        }

        public Builder setExtra(Map<String, String> map) {
            this.f73739g = map;
            return this;
        }

        public Builder setGender(Gender gender) {
            this.f73734b = gender;
            return this;
        }

        public Builder setPrivacyManager(UBiXAdPrivacyManager uBiXAdPrivacyManager) {
            this.f73738f = uBiXAdPrivacyManager;
            return this;
        }

        public Builder setPublisherId(String str) {
            this.f73736d = str;
            return this;
        }

        public Builder setUseTextureView(boolean z) {
            this.f73737e = z;
            return this;
        }

        public Builder setUserId(String str) {
            this.f73733a = str;
            return this;
        }
    }

    public enum Gender {
        Unknown,
        Male,
        Female
    }

    public int getAge() {
        return this.f73728c;
    }

    public Map<String, String> getExtra() {
        Map<String, String> map = this.f73732g;
        return map == null ? new HashMap() : map;
    }

    public Gender getGender() {
        return this.f73727b;
    }

    public UBiXAdPrivacyManager getPrivacyManager() {
        return this.f73731f;
    }

    public String getPublisherId() {
        return this.f73729d;
    }

    public String getUserId() {
        return this.f73726a;
    }

    public boolean isUseTextureView() {
        return this.f73730e;
    }
}
