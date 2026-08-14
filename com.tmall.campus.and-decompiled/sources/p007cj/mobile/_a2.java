package p007cj.mobile;

import java.util.HashMap;
import org.android.agoo.common.AgooConstants;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _a2 {

    /* JADX INFO: renamed from: _a */
    public static final HashMap f220_a;

    static {
        HashMap map = new HashMap();
        f220_a = map;
        map.put("1", "bWlk");
        map.put("2", "aXA=");
        map.put("3", "dWE=");
        map.put("4", "ZGV2aWNlX3R5cGU=");
        map.put("5", "dg==");
        map.put("6", "bWltZXM=");
        map.put("7", "ZGV2aWNl");
        map.put("8", "c2k=");
        map.put("9", "c3R5cGU=");
        map.put("10", "cGtnX25hbWU=");
        map.put(AgooConstants.ACK_BODY_NULL, "YXBwX25hbWU=");
        map.put(AgooConstants.ACK_PACK_NULL, "YXBwX3ZlcnNpb24=");
        map.put(AgooConstants.ACK_FLAG_NULL, "YXBwX3ZlcnNpb25fY29kZQ==");
        map.put(AgooConstants.ACK_PACK_NOBIND, "c2RrX3ZlcnNpb24=");
        map.put(AgooConstants.ACK_PACK_ERROR, "c2RrX3ZlcnNpb25fY29kZQ==");
        map.put("16", "c3VwcG9ydA==");
        map.put("17", "b2FpZA==");
        map.put("18", "Z2FpZA==");
        map.put("19", "dXNlcg==");
        map.put("20", "ZmFu");
        map.put(AgooConstants.REPORT_MESSAGE_NULL, "YmY=");
        map.put(AgooConstants.REPORT_ENCRYPT_FAIL, "bXNp");
        map.put(AgooConstants.REPORT_DUPLICATE_FAIL, "cmVxaWQ=");
        map.put(AgooConstants.REPORT_NOT_ENCRYPT, "Y2hhbm5lbA==");
        map.put("25", "c2Vuc29yX3N0YXR1cw==");
        map.put("26", "Zml0");
        map.put("27", "aXQ=");
        map.put("28", "Y2R2");
        map.put("29", "dHM");
        map.put("30", "c2g=");
        map.put("31", "c2VsZl9yZW5kZXI=");
        map.put("32", "dXBz");
        map.put("33", "dXBycw==");
        map.put("34", "cG9saWN5VmVyc2lvbg==");
        map.put("35", "cGh5c2ljYWxNZW1vcnlLQnl0ZXM=");
        map.put("36", "aGFyZERpc2tTaXplS0J5dGVz");
        map.put("37", "Y291bnRyeQ==");
        map.put("38", "dGltZVpvbmU=");
        map.put("39", "ZGVuc2l0eQ==");
        map.put("40", "cEFycg==");
    }

    /* JADX INFO: renamed from: _a */
    public static String m377_a(String str) {
        return C1973_a.m1212_a((String) f220_a.get(str));
    }
}
