package com.ali.user.open.ucc;

import com.ali.user.open.core.Site;
import com.ali.user.open.ucc.alipay3.AlipayUccServiceProviderImpl;
import com.ali.user.open.ucc.dingtalk.DingtalktUccServiceProviderImpl;
import com.ali.user.open.ucc.eleme.ElemeUccServiceProviderImpl;
import com.ali.user.open.ucc.icbu.IcbuUccServiceProviderImpl;
import com.ali.user.open.ucc.jiuyou.JiuYouUccServiceProviderImpl;
import com.ali.user.open.ucc.netease.NeteaseUccServiceProviderImpl;
import com.ali.user.open.ucc.p029qq.QQUccServiceProviderImpl;
import com.ali.user.open.ucc.taobao.TaobaoUccServiceProviderImpl;
import com.ali.user.open.ucc.wechat.WechatUccServiceProviderImpl;
import com.ali.user.open.ucc.weibo.WeiboUccServiceProviderImpl;
import com.ali.user.open.ucc.xianyu.XianyuUccServiceProviderImpl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UccServiceProviderFactory {
    private static volatile UccServiceProviderFactory instance;
    private Map<String, UccServiceProvider> mUccServiceProviderMap;

    public static UccServiceProviderFactory getInstance() {
        if (instance == null) {
            synchronized (UccServiceProviderFactory.class) {
                try {
                    if (instance == null) {
                        instance = new UccServiceProviderFactory();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private UccServiceProviderFactory() {
        HashMap map = new HashMap();
        this.mUccServiceProviderMap = map;
        if (map.isEmpty()) {
            HashMap map2 = new HashMap();
            this.mUccServiceProviderMap = map2;
            map2.put("alipay", new AlipayUccServiceProviderImpl());
            this.mUccServiceProviderMap.put("taobao", new TaobaoUccServiceProviderImpl());
            this.mUccServiceProviderMap.put("eleme", new ElemeUccServiceProviderImpl());
            this.mUccServiceProviderMap.put(Site.ICBU, new IcbuUccServiceProviderImpl());
            this.mUccServiceProviderMap.put("weibo", new WeiboUccServiceProviderImpl());
            this.mUccServiceProviderMap.put("wechat", new WechatUccServiceProviderImpl());
            this.mUccServiceProviderMap.put("qq", new QQUccServiceProviderImpl());
            this.mUccServiceProviderMap.put(Site.NETEASE, new NeteaseUccServiceProviderImpl());
            this.mUccServiceProviderMap.put("jiuyou", new JiuYouUccServiceProviderImpl());
            this.mUccServiceProviderMap.put("xianyu", new XianyuUccServiceProviderImpl());
            this.mUccServiceProviderMap.put(Site.DING, new DingtalktUccServiceProviderImpl());
        }
    }

    public UccServiceProvider getUccServiceProvider(String str) {
        UccServiceProvider uccServiceProvider = this.mUccServiceProviderMap.get(str);
        return uccServiceProvider != null ? uccServiceProvider : new DefaultUccServiceProviderImpl();
    }

    public void cleanUp() {
        this.mUccServiceProviderMap.clear();
    }
}
