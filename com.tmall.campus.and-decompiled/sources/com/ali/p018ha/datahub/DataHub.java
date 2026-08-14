package com.ali.p018ha.datahub;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class DataHub {
    public SubProcedure mSubProcedure;
    public BizSubscriber mSubscriber;

    public static final class SingleInstanceHolder {
        public static final DataHub sInstance = new DataHub();
    }

    public DataHub() {
    }

    public static final DataHub getInstance() {
        return SingleInstanceHolder.sInstance;
    }

    public void publish(String str, HashMap<String, String> map) {
        BizSubscriber bizSubscriber = this.mSubscriber;
        if (bizSubscriber == null) {
            return;
        }
        bizSubscriber.pub(str, shallowCopy(map));
    }

    public void init(BizSubscriber bizSubscriber) {
        if (this.mSubscriber == null) {
            this.mSubscriber = bizSubscriber;
            this.mSubProcedure = new SubProcedure(bizSubscriber);
        }
    }

    public final HashMap<String, String> shallowCopy(HashMap<String, String> map) {
        if (!DataHubConstants.needCopyParamMap) {
            return map;
        }
        if (map == null) {
            return null;
        }
        try {
            return new HashMap<>(map);
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }

    public static class SubProcedure {
        public BizSubscriber mSubscriber;

        public SubProcedure(BizSubscriber bizSubscriber) {
            this.mSubscriber = bizSubscriber;
        }
    }
}
