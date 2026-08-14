package com.byazt.p356et;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import kotlin.text.Typography;

/* JADX INFO: renamed from: com.byazt.et.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 581, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7698g {
    /* JADX INFO: renamed from: vf */
    public static StringBuilder m33349vf(StringBuilder sb, String str) {
        sb.append(Typography.quote);
        sb.append(str);
        sb.append(Typography.quote);
        return sb;
    }

    /* JADX INFO: renamed from: vf */
    public static StringBuilder m33350vf(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(".\"");
        sb.append(str2);
        sb.append(Typography.quote);
        return sb;
    }

    /* JADX INFO: renamed from: vf */
    public static StringBuilder m33352vf(StringBuilder sb, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(Typography.quote);
            sb.append(strArr[i]);
            sb.append(Typography.quote);
            if (i < length - 1) {
                sb.append(DinamicTokenizer.TokenCMA);
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: vf */
    public static StringBuilder m33348vf(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < i - 1) {
                sb.append("?,");
            } else {
                sb.append('?');
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: a */
    public static StringBuilder m33344a(StringBuilder sb, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            m33349vf(sb, strArr[i]).append("=?");
            if (i < strArr.length - 1) {
                sb.append(DinamicTokenizer.TokenCMA);
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: vf */
    public static StringBuilder m33351vf(StringBuilder sb, String str, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            m33350vf(sb, str, strArr[i]).append("=?");
            if (i < strArr.length - 1) {
                sb.append(DinamicTokenizer.TokenCMA);
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: vf */
    public static String m33345vf(String str, String str2, String[] strArr) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(Typography.quote);
        sb.append(str2);
        sb.append(Typography.quote);
        sb.append(" (");
        m33352vf(sb, strArr);
        sb.append(") VALUES (");
        m33348vf(sb, strArr.length);
        sb.append(DinamicTokenizer.TokenRPR);
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static String m33346vf(String str, String[] strArr) {
        String str2 = "\"" + str + Typography.quote;
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(str2);
        if (strArr != null && strArr.length > 0) {
            sb.append(" WHERE ");
            m33351vf(sb, str2, strArr);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static String m33347vf(String str, String[] strArr, String[] strArr2) {
        String str2 = "\"" + str + Typography.quote;
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(str2);
        sb.append(" SET ");
        m33344a(sb, strArr);
        if (strArr2 != null && strArr2.length > 0) {
            sb.append(" WHERE ");
            m33351vf(sb, str2, strArr2);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m33343a(String str, String[] strArr, String[] strArr2) {
        StringBuilder sb = new StringBuilder("INSERT OR REPLACE INTO ");
        sb.append("\"" + str + Typography.quote);
        sb.append(" (");
        m33352vf(sb, strArr);
        sb.append(") VALUES (");
        m33348vf(sb, strArr.length);
        sb.append(DinamicTokenizer.TokenRPR);
        return sb.toString();
    }
}
