package ms.p1592bz.p1593bd.p1594c.Pgl;

import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.io.BufferedInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.ByteCompanionObject;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblz;

/* JADX INFO: loaded from: classes8.dex */
public abstract class pbly extends pblz.pgla {
    /* JADX INFO: renamed from: vf */
    public static void m86562vf(BufferedInputStream bufferedInputStream) {
        if (bufferedInputStream != null) {
            try {
                bufferedInputStream.close();
            } catch (IOException unused) {
                pgla.m83695a(16777217, 0, 0L, "89a9c1", new byte[]{36, 56, 45, 78, 85});
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m86563vf(DataOutputStream dataOutputStream) {
        if (dataOutputStream != null) {
            try {
                dataOutputStream.close();
            } catch (IOException unused) {
                pgla.m83695a(16777217, 0, 0L, "4633b1", new byte[]{40, 55, ByteCompanionObject.MAX_VALUE, 68, 82});
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Object[] mo86564a(String str, String str2, String str3);

    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    /* JADX INFO: renamed from: vf */
    public final Object mo86558vf(int i, int i2, long j, String str, Object obj) throws Throwable {
        if (!C25394g1.m86485vf((String) pgla.m83695a(16777217, 0, 0L, "ebec9c", new byte[]{117, 110, 18, 5, 9, 125, 98, 13, 36, 54, 102, 109, 31, 4, 21, 125, 105, 77, 122, 26, 90, 84, DXNanoExpressionOPCode.MAX_COUNT, 37, 40, 81, 82}))) {
            return null;
        }
        switch (i) {
            case 196609:
                Object[] objArr = (Object[]) obj;
                return mo86566vf(str, (byte[]) objArr[0], (String) objArr[1], (String) objArr[2]);
            case 196610:
                Object[] objArr2 = (Object[]) obj;
                return mo86565vf(str, (String) objArr2[0], (String) objArr2[1]);
            case 196611:
                Object[] objArr3 = (Object[]) obj;
                return mo86564a(str, (String) objArr3[0], (String) objArr3[1]);
            default:
                return super.mo86558vf(i, i2, j, str, obj);
        }
    }

    /* JADX INFO: renamed from: vf */
    public abstract Object[] mo86565vf(String str, String str2, String str3);

    /* JADX INFO: renamed from: vf */
    public abstract Object[] mo86566vf(String str, byte[] bArr, String str2, String str3);
}
