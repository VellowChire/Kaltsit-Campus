package com.taobao.themis.container;

import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IContainerHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m86443d2 = {"Lcom/taobao/themis/container/IContainerHelper;", "", "Lcom/taobao/themis/kernel/solution/TMSSolutionType;", "solutionType", "Lcom/taobao/themis/kernel/TMSInstance$IRenderListener;", "renderListener", "", "launch", "(Lcom/taobao/themis/kernel/solution/TMSSolutionType;Lcom/taobao/themis/kernel/TMSInstance$IRenderListener;)V", "Lcom/taobao/themis/kernel/TMSContainerType;", "getContainerType", "()Lcom/taobao/themis/kernel/TMSContainerType;", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public interface IContainerHelper {
    @NotNull
    TMSContainerType getContainerType();

    void launch(@Nullable TMSSolutionType solutionType, @Nullable TMSInstance.IRenderListener renderListener);

    /* JADX INFO: compiled from: IContainerHelper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void launch$default(IContainerHelper iContainerHelper, TMSSolutionType tMSSolutionType, TMSInstance.IRenderListener iRenderListener, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launch");
            }
            if ((i & 1) != 0) {
                tMSSolutionType = null;
            }
            if ((i & 2) != 0) {
                iRenderListener = null;
            }
            iContainerHelper.launch(tMSSolutionType, iRenderListener);
        }
    }
}
