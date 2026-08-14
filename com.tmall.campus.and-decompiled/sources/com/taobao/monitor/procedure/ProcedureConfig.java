package com.taobao.monitor.procedure;

/* JADX INFO: loaded from: classes6.dex */
public class ProcedureConfig {
    public final boolean filtered;
    public final boolean independent;
    public final String pageSession;
    public final IProcedure parent;
    public final boolean parentNeedStats;
    public final boolean saveToFile;
    public final boolean upload;

    public ProcedureConfig(Builder builder) {
        this.saveToFile = builder.saveToFile;
        this.independent = builder.independent;
        this.parent = builder.parent;
        this.pageSession = builder.pageSession;
        this.parentNeedStats = builder.parentNeedStats;
        this.upload = builder.upload;
        this.filtered = builder.filtered;
    }

    public IProcedure getParent() {
        return this.parent;
    }

    public String getPageSession() {
        return this.pageSession;
    }

    public boolean isUpload() {
        return this.upload;
    }

    public boolean isIndependent() {
        return this.independent;
    }

    public boolean isParentNeedStats() {
        return this.parentNeedStats;
    }

    public boolean isSaveToFile() {
        return this.saveToFile;
    }

    public boolean isFiltered() {
        return this.filtered;
    }

    public static class Builder {
        public boolean filtered = false;
        public boolean independent;
        public String pageSession;
        public IProcedure parent;
        public boolean parentNeedStats;
        public boolean saveToFile;
        public boolean upload;

        public Builder setParent(IProcedure iProcedure) {
            this.parent = iProcedure;
            return this;
        }

        public Builder setUpload(boolean z) {
            this.upload = z;
            return this;
        }

        public Builder setIndependent(boolean z) {
            this.independent = z;
            return this;
        }

        public Builder setParentNeedStats(boolean z) {
            this.parentNeedStats = z;
            return this;
        }

        public Builder setSaveToFile(boolean z) {
            this.saveToFile = z;
            return this;
        }

        public Builder setPageSession(String str) {
            this.pageSession = str;
            return this;
        }

        public Builder setFilteredTag(boolean z) {
            this.filtered = z;
            return this;
        }

        public ProcedureConfig build() {
            return new ProcedureConfig(this);
        }
    }
}
