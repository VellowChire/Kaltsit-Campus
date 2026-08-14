package androidx.paging;

import androidx.annotation.RestrictTo;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import kotlin.Metadata;

/* JADX INFO: compiled from: PagingDataDiffer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\t"}, m86443d2 = {"Landroidx/paging/DifferCallback;", "", "onChanged", "", "position", "", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "onInserted", "onRemoved", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface DifferCallback {
    void onChanged(int position, int count);

    void onInserted(int position, int count);

    void onRemoved(int position, int count);
}
