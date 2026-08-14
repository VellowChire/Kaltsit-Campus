package com.taobao.android.remoteso.api.fetcher;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.taobao.android.remoteso.api.RSoException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class BatchFetchResult {

    @Nullable
    private final RSoException error;

    @NonNull
    private final List<FetchResult> results;

    public BatchFetchResult(@NonNull List<FetchResult> list, @Nullable RSoException rSoException) {
        this.results = list;
        this.error = rSoException;
    }

    public static BatchFetchResult success(@NonNull List<FetchResult> list) {
        return new BatchFetchResult(list, null);
    }

    public static BatchFetchResult failure(@NonNull RSoException rSoException) {
        return new BatchFetchResult(Collections.emptyList(), rSoException);
    }

    @NonNull
    public List<FetchResult> getResults() {
        return this.results;
    }

    @Nullable
    public String getLibFullPath(@Nullable String str) {
        FetchResult result = getResult(str);
        if (result == null) {
            return null;
        }
        return result.getLibFullPath();
    }

    @Nullable
    public FetchResult getResult(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (FetchResult fetchResult : this.results) {
            if (fetchResult != null && str.equals(fetchResult.getLibName())) {
                return fetchResult;
            }
        }
        return null;
    }

    @NonNull
    public List<FetchResult> getFailedResult() {
        ArrayList arrayList = new ArrayList();
        for (FetchResult fetchResult : this.results) {
            if (!fetchResult.isFetchSuccess()) {
                arrayList.add(fetchResult);
            }
        }
        return arrayList;
    }

    public boolean isAllSuccess() {
        if (this.results.isEmpty()) {
            return false;
        }
        Iterator<FetchResult> it = this.results.iterator();
        while (it.hasNext()) {
            if (!it.next().isFetchSuccess()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "BatchFetchResult{results=" + this.results + C3781i.f5608d;
    }
}
