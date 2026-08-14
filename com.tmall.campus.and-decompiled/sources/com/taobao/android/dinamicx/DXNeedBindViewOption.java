package com.taobao.android.dinamicx;

/* JADX INFO: loaded from: classes6.dex */
public class DXNeedBindViewOption {
    DXNeedBindImageOption imageOption;

    public DXNeedBindImageOption getImageOption() {
        return this.imageOption;
    }

    public void setImageOption(DXNeedBindImageOption dXNeedBindImageOption) {
        this.imageOption = dXNeedBindImageOption;
    }

    public static class DXNeedBindImageOption {
        protected boolean mFadeIn;
        private boolean mWhenNullClearImg = true;
        private boolean autoRelease = true;

        public boolean ismWhenNullClearImg() {
            return this.mWhenNullClearImg;
        }

        public void setmWhenNullClearImg(boolean z) {
            this.mWhenNullClearImg = z;
        }

        public boolean ismFadeIn() {
            return this.mFadeIn;
        }

        public void setmFadeIn(boolean z) {
            this.mFadeIn = z;
        }

        public boolean isAutoRelease() {
            return this.autoRelease;
        }

        public void setAutoRelease(boolean z) {
            this.autoRelease = z;
        }
    }
}
