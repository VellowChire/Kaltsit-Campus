package android.taobao.windvane.prerender;

import android.net.Uri;
import android.text.TextUtils;
import com.ali.user.mobile.utils.UTConstans;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DefaultPrerenderChecker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m86443d2 = {"Landroid/taobao/windvane/prerender/DefaultPrerenderChecker;", "Landroid/taobao/windvane/prerender/IPrerenderChecker;", "preRenderType", "", "spmBValues", "", "", "queryIgnores", "(ILjava/util/List;Ljava/util/List;)V", "hit", "", "preRenderUrl", "pageUrl", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class DefaultPrerenderChecker implements IPrerenderChecker {
    public final int preRenderType;
    public final List<String> queryIgnores;
    public final List<String> spmBValues;

    public DefaultPrerenderChecker(int i, @Nullable List<String> list, @Nullable List<String> list2) {
        this.preRenderType = i;
        this.spmBValues = list;
        this.queryIgnores = list2;
    }

    @Override // android.taobao.windvane.prerender.IPrerenderChecker
    public boolean hit(@NotNull String preRenderUrl, @NotNull String pageUrl) {
        Intrinsics.checkNotNullParameter(preRenderUrl, "preRenderUrl");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        try {
            Result.Companion companion = Result.INSTANCE;
            int i = this.preRenderType;
            if (i == 0) {
                return false;
            }
            if (i == 1) {
                String queryParameter = Uri.parse(pageUrl).getQueryParameter(UTConstans.Args.UT_SPM);
                List listSplit$default = queryParameter != null ? StringsKt__StringsKt.split$default((CharSequence) queryParameter, new String[]{"."}, false, 0, 6, (Object) null) : null;
                List<String> list = this.spmBValues;
                if (list != null) {
                    List<String> list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        for (String str : list2) {
                            if (!TextUtils.equals(str, AtomString.ATOM__star_)) {
                                if (listSplit$default != null && listSplit$default.size() >= 2 && TextUtils.equals(str, (String) listSplit$default.get(1))) {
                                }
                            }
                        }
                    }
                }
                RVLLog.log(RVLLevel.Error, "Themis/Performance/Prerender", "spm not matched");
                return false;
            }
            Uri preRenderUri = Uri.parse(preRenderUrl);
            Uri pageUri = Uri.parse(pageUrl);
            Intrinsics.checkNotNullExpressionValue(preRenderUri, "preRenderUri");
            String scheme = preRenderUri.getScheme();
            Intrinsics.checkNotNullExpressionValue(pageUri, "pageUri");
            if (!(!Intrinsics.areEqual(scheme, pageUri.getScheme())) && !(!Intrinsics.areEqual(preRenderUri.getHost(), pageUri.getHost())) && !(!Intrinsics.areEqual(preRenderUri.getPath(), pageUri.getPath()))) {
                for (String query : preRenderUri.getQueryParameterNames()) {
                    List<String> list3 = this.queryIgnores;
                    if (list3 == null || !list3.contains(query)) {
                        Intrinsics.checkNotNullExpressionValue(query, "query");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) pageUrl, (CharSequence) query, false, 2, (Object) null) || (!Intrinsics.areEqual(preRenderUri.getQueryParameter(query), pageUri.getQueryParameter(query)))) {
                            return false;
                        }
                    }
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m87511constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }
}
