package com.vivo.push;

import android.content.Intent;
import com.vivo.push.p1583c.AbstractC24036y;

/* JADX INFO: loaded from: classes8.dex */
public interface IPushClientFactory {
    AbstractC24036y createReceiveTask(AbstractC24057o abstractC24057o);

    AbstractC24057o createReceiverCommand(Intent intent);

    AbstractRunnableC24052l createTask(AbstractC24057o abstractC24057o);
}
