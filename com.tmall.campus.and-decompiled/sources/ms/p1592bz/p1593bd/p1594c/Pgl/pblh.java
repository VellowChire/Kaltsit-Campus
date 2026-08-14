package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.text.TextUtils;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.util.HashMap;
import java.util.regex.Pattern;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.p1590io.encoding.Base64;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class pblh {

    /* JADX INFO: renamed from: vf */
    private static final String f78363vf = (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0, "5c2f99", new byte[]{20, 115, 78, 17, 3, Base64.padSymbol, 37, 77, 113});

    /* JADX INFO: renamed from: a */
    private static final String f78356a = (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0, "5da33d", new byte[]{12, 103, 0, 67, 27, 114, 36, InterfaceC5106c.f17081b});

    /* JADX INFO: renamed from: t */
    private static final String f78362t = (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0, "210bd9", new byte[]{5, 54, 66, 2, 78, 60, 52, 3});

    /* JADX INFO: renamed from: dt */
    private static final String f78357dt = (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0, "5b688c", new byte[]{52, 99});

    /* JADX INFO: renamed from: i */
    private static final String f78360i = (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0, "a52d56", new byte[]{120, 32});

    /* JADX INFO: renamed from: w */
    private static final String f78364w = (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0, "d8bb5d", new byte[]{115, 46});

    /* JADX INFO: renamed from: mj */
    private static final String f78361mj = (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0, "f58dd1", new byte[]{122, 54, 83});

    /* JADX INFO: renamed from: y */
    private static final String f78365y = (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0, "462f1a", new byte[]{40, Base64.padSymbol, 79});

    /* JADX INFO: renamed from: g */
    private static final String f78359g = (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0, "5905b0", new byte[]{39, 52, 81, 68});

    /* JADX INFO: renamed from: fo */
    private static final FileFilter f78358fo = new pgla();

    public class pgla implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return Pattern.matches((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "f1d2ff", new byte[]{116, 35, 2, 125, 9, 60, 60, 45}), file.getName());
        }
    }

    /* JADX INFO: renamed from: a */
    private static HashMap<String, String> m86524a() {
        FileReader fileReader;
        HashMap<String, String> map = new HashMap<>();
        BufferedReader bufferedReader = null;
        try {
            fileReader = new FileReader((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "b59ea2", new byte[]{60, 39, 88, 30, 93, 106, 98, 4, 125, 60, 125, DXNanoExpressionOPCode.OP_LOAD, 69}));
            try {
                BufferedReader bufferedReader2 = new BufferedReader(fileReader);
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            try {
                                break;
                            } catch (Throwable unused) {
                            }
                        } else {
                            String[] strArrSplit = line.split((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "8eddc5", new byte[]{115}), 2);
                            if (strArrSplit.length >= 2) {
                                String strTrim = strArrSplit[0].trim();
                                String strTrim2 = strArrSplit[1].trim();
                                if (map.get(strTrim) == null) {
                                    map.put(strTrim, strTrim2);
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (fileReader != null) {
                        }
                        return map;
                    }
                }
                bufferedReader2.close();
            } catch (Throwable unused4) {
            }
        } catch (Throwable unused5) {
            fileReader = null;
        }
        try {
            fileReader.close();
        } catch (Throwable unused6) {
        }
        return map;
    }

    /* JADX INFO: renamed from: t */
    private static int m86525t() {
        try {
            return new File((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "5e9c25", new byte[]{107, 116, 83, 4, 66, 38, DXNanoExpressionOPCode.MAX_COUNT, 82, 97, 48, 33, 116, 5, 4, 20, DXNanoExpressionOPCode.OP_LOAD, 34, 65, 101, 124, 39, 119, 95, 88})).listFiles(f78358fo).length;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m86526vf() {
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap<String, String> mapM86524a = m86524a();
            jSONObject.put(f78359g, m86525t());
            String str3 = null;
            try {
                str = mapM86524a.get(f78363vf);
            } catch (Throwable unused) {
                str = null;
            }
            jSONObject.put(f78357dt, str == null ? "" : str.trim());
            try {
                str2 = mapM86524a.get(f78356a);
            } catch (Throwable unused2) {
                str2 = null;
            }
            jSONObject.put(f78360i, str2 == null ? "" : str2.trim());
            jSONObject.put(f78361mj, m86527vf((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "bec69e", new byte[]{60, 116, 9, 81, 73, 118, 100, 82, 59, 101, 118, 116, 95, 81, 31, 97, 117, 65, InterfaceC5106c.f17082c, 41, 112, 119, 5, 13, 5, 98, 116, 20, 125, 101, 99, 114, 22, 80, 3, 99, 46, 71, 34, 115, 122, 105, 22, 77, 57, ByteCompanionObject.MAX_VALUE, 96, 92, 13, 96, 97, 98, 1})));
            jSONObject.put(f78365y, m86527vf((String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "fe3d9d", new byte[]{56, 116, 89, 3, 73, 119, 96, 82, 107, 55, 114, 116, 15, 3, 31, 96, 113, 65, 111, 123, 116, 119, 85, 95, 5, 99, 112, 20, 45, 55, 103, 114, 70, 2, 3, 98, 42, 71, 114, 33, 126, 105, 70, 31, 57, 126, 108, 74, 93, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 101, 98, 81})));
            try {
                str3 = mapM86524a.get(f78362t);
            } catch (Throwable unused3) {
            }
            jSONObject.put(f78364w, str3 != null ? str3.trim() : "");
        } catch (Throwable unused4) {
        }
        String string = jSONObject.toString();
        return TextUtils.isEmpty(string) ? (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "06979c", new byte[]{58, 41}) : string.trim();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:7|(2:34|8)|(4:37|9|32|10)|30|11|(2:20|21)(2:22|23)) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m86527vf(String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        File file;
        String line = null;
        try {
            file = new File(str);
        } catch (Throwable unused) {
            fileReader = null;
            bufferedReader = null;
        }
        if (!file.exists()) {
            return (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "aa1e0a", new byte[]{32});
        }
        fileReader = new FileReader(file);
        try {
            bufferedReader = new BufferedReader(fileReader);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        try {
            line = bufferedReader.readLine();
            try {
                bufferedReader.close();
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused5) {
                }
            }
            if (fileReader != null) {
            }
            if (line != null) {
            }
        }
        fileReader.close();
        return line != null ? (String) com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0L, "d36e6e", new byte[]{37}) : line.trim();
    }
}
