package com.taobao.orange;

import com.mobile.auth.BuildConfig;
import com.taobao.android.weex_framework.util.AtomString;
import mtopsdk.mtop.intf.MtopUnitStrategy;

/* JADX INFO: loaded from: classes6.dex */
public class OConstant {
    public static final String[] DC_TAOBAO_HOSTS = {"orange-dc.alibaba.com", "orange-dc-pre.alibaba.com", "orange-dc-daily.alibaba.net"};
    public static final String[] ACK_TAOBAO_HOSTS = {"orange-ack.alibaba.com", "orange-ack-pre.alibaba.com", "orange-ack-daily.alibaba.net"};
    public static final String[] DC_YOUKU_HOSTS = {"orange-dc.youku.com", "orange-dc-pre.youku.com", "orange-dc-daily.heyi.test"};
    public static final String[] ACK_YOUKU_HOSTS = {"orange-ack.youku.com", "orange-ack-pre.youku.com", "orange-ack-daily.heyi.test"};
    public static final String[][] PROBE_HOSTS = {new String[]{MtopUnitStrategy.CENTER_ONLINE_DOMAIN}, new String[]{MtopUnitStrategy.CENTER_PRE_DOMAIN}, new String[]{MtopUnitStrategy.CENTER_DAILY_DOMAIN}};
    public static final String[] SUB_PROCESS_INDEX_QUERY_HOSTS = {"channel-acs.m.taobao.com", "channel-acs.wapa.taobao.com", "channel-acs.waptest.taobao.com"};

    public enum ENV {
        ONLINE(0, BuildConfig.FLAVOR_env),
        PREPARE(1, "pre"),
        TEST(2, AtomString.ATOM_EXT_test);

        private String des;
        private int envMode;

        ENV(int i, String str) {
            this.envMode = i;
            this.des = str;
        }

        public int getEnvMode() {
            return this.envMode;
        }

        public String getDes() {
            return this.des;
        }

        public static ENV valueOf(int i) {
            if (i == 0) {
                return ONLINE;
            }
            if (i == 1) {
                return PREPARE;
            }
            if (i == 2) {
                return TEST;
            }
            return ONLINE;
        }
    }

    public enum SERVER {
        TAOBAO,
        YOUKU;

        public static SERVER valueOf(int i) {
            if (i == 0) {
                return TAOBAO;
            }
            if (i == 1) {
                return YOUKU;
            }
            return TAOBAO;
        }
    }

    public enum UPDMODE {
        O_XMD,
        O_EVENT,
        O_ALL;

        public static UPDMODE valueOf(int i) {
            if (i == 0) {
                return O_XMD;
            }
            if (i == 1) {
                return O_EVENT;
            }
            if (i == 2) {
                return O_ALL;
            }
            return O_XMD;
        }
    }
}
