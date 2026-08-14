package com.alibaba.ability.inject;

import com.ali.user.open.core.util.ParamsConstants;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ILogging.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fH&J \u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H&J \u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H&¨\u0006\u0011"}, m86443d2 = {"Lcom/alibaba/ability/inject/ILogging;", "", "rvLog", "", DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, "", "module", "", "eventName", ParamsConstants.Key.PARAM_TRACE_ID, "parentId", "ext", "", "tLogE", "tag", "msg", "tLogI", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface ILogging {
    void rvLog(int level, @NotNull String module, @NotNull String eventName, @Nullable String traceId, @Nullable String parentId, @Nullable Map<String, ? extends Object> ext);

    void tLogE(@NotNull String module, @NotNull String tag, @NotNull String msg);

    void tLogI(@NotNull String module, @NotNull String tag, @NotNull String msg);
}
