package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.c1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25382c1 {

    /* JADX INFO: renamed from: vf */
    private final Context f78314vf;

    public C25382c1(Context context) {
        this.f78314vf = context;
    }

    /* JADX INFO: renamed from: vf */
    public final String m86477vf() {
        Bundle bundleCall;
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f78314vf.getContentResolver().acquireContentProviderClient(Uri.parse((String) pgla.m83695a(16777217, 0, 0L, "9e76b8", new byte[]{43, 104, 74, 86, 88, 33, 46, 30, 41, 41, 43, 105, 10, 76, 72, 45, DXNanoExpressionOPCode.MAX_COUNT, 69, 40, 111, 44, 98, 74, 86, 84, 59, 35, 11, 111, 98, 45, 105, 80, 75, 73, 54})));
            bundleCall = contentProviderClientAcquireContentProviderClient.call((String) pgla.m83695a(16777217, 0, 0L, "868c98", new byte[]{46, DXNanoExpressionOPCode.OP_LOAD, 95, 56, 39, 6, 31}), null, null);
            contentProviderClientAcquireContentProviderClient.close();
        } catch (Exception unused) {
        }
        if (bundleCall.getInt((String) pgla.m83695a(16777217, 0, 0L, "77257d", new byte[]{37, 58, 69, 68}), -1) == 0) {
            return bundleCall.getString((String) pgla.m83695a(16777217, 0, 0L, "aca116", new byte[]{121, 101}));
        }
        bundleCall.getString((String) pgla.m83695a(16777217, 0, 0L, "c5ec86", new byte[]{ByteCompanionObject.MAX_VALUE, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 5, 4, 6, 38, 101}));
        return null;
    }
}
