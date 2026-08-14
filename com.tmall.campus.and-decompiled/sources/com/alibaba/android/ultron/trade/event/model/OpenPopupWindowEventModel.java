package com.alibaba.android.ultron.trade.event.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class OpenPopupWindowEventModel implements Serializable {
    Css css;
    Options options;

    public Css getCss() {
        return this.css;
    }

    public void setCss(Css css) {
        this.css = css;
    }

    public Options getOptions() {
        return this.options;
    }

    public void setOptions(Options options) {
        this.options = options;
    }

    public static class Css implements Serializable {
        String height = "0.6";
        String maxHeight;
        String minHeight;

        public String getHeight() {
            return this.height;
        }

        public void setHeight(String str) {
            this.height = str;
        }

        public String getMinHeight() {
            return this.minHeight;
        }

        public void setMinHeight(String str) {
            this.minHeight = str;
        }

        public String getMaxHeight() {
            return this.maxHeight;
        }

        public void setMaxHeight(String str) {
            this.maxHeight = str;
        }
    }

    public static class Options implements Serializable {
        String needCloseButton = "true";

        public String getNeedCloseButton() {
            return this.needCloseButton;
        }

        public void setNeedCloseButton(String str) {
            this.needCloseButton = str;
        }
    }
}
