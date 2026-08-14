package com.ali.user.open.oauth;

import android.content.Context;
import android.text.TextUtils;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.Site;
import com.ali.user.open.oauth.alipay3.AlipayOauthServiceProviderImpl;
import com.ali.user.open.oauth.damai.DamaiOauthServiceProviderImpl;
import com.ali.user.open.oauth.dingtalk.DingtalkOauthServiceProviderImpl;
import com.ali.user.open.oauth.eleme.ElemeOauthServiceProviderImpl;
import com.ali.user.open.oauth.honor.HonorOauthServiceProviderImpl;
import com.ali.user.open.oauth.icbu.IcbuOauthServiceProviderImpl;
import com.ali.user.open.oauth.jiuyou.JiuyouOauthServiceProviderImpl;
import com.ali.user.open.oauth.p026qq.QQOauthServiceProviderImpl;
import com.ali.user.open.oauth.taobao.TaobaoOauthServiceProviderImpl;
import com.ali.user.open.oauth.wechat.WechatOauthServiceProviderImpl;
import com.ali.user.open.oauth.weibo.WeiboOauthServiceProviderImpl;
import com.ali.user.open.oauth.xianyu.XianyuOauthServiceProviderImpl;
import com.ali.user.open.service.SessionService;
import com.ali.user.open.service.impl.SessionManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class OauthServiceProviderFactory {
    private static volatile OauthServiceProviderFactory instance;
    private Map<String, OauthServiceProvider> mServiceProviderMap;

    public static OauthServiceProviderFactory getInstance() {
        if (instance == null) {
            synchronized (OauthServiceProviderFactory.class) {
                try {
                    if (instance == null) {
                        instance = new OauthServiceProviderFactory();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private OauthServiceProviderFactory() {
        HashMap map = new HashMap();
        this.mServiceProviderMap = map;
        if (map.isEmpty()) {
            HashMap map2 = new HashMap();
            this.mServiceProviderMap = map2;
            map2.put("alipay", new AlipayOauthServiceProviderImpl());
            this.mServiceProviderMap.put("taobao", new TaobaoOauthServiceProviderImpl());
            this.mServiceProviderMap.put("eleme", new ElemeOauthServiceProviderImpl());
            this.mServiceProviderMap.put(Site.ICBU, new IcbuOauthServiceProviderImpl());
            this.mServiceProviderMap.put(Site.DAMAI, new DamaiOauthServiceProviderImpl());
            this.mServiceProviderMap.put("weibo", new WeiboOauthServiceProviderImpl());
            this.mServiceProviderMap.put("wechat", new WechatOauthServiceProviderImpl());
            this.mServiceProviderMap.put("qq", new QQOauthServiceProviderImpl());
            this.mServiceProviderMap.put("jiuyou", new JiuyouOauthServiceProviderImpl());
            this.mServiceProviderMap.put("xianyu", new XianyuOauthServiceProviderImpl());
            this.mServiceProviderMap.put(Site.DING, new DingtalkOauthServiceProviderImpl());
            this.mServiceProviderMap.put("honor", new HonorOauthServiceProviderImpl());
        }
    }

    public OauthServiceProvider getOauthServiceProvider(String str) {
        OauthServiceProvider oauthServiceProvider = this.mServiceProviderMap.get(str);
        return oauthServiceProvider != null ? oauthServiceProvider : new DefaultOauthServiceProviderImpl();
    }

    public OauthServiceProvider putOauthServiceProvider(String str, OauthServiceProvider oauthServiceProvider) {
        return this.mServiceProviderMap.put(str, oauthServiceProvider);
    }

    public void cleanUp() {
        this.mServiceProviderMap.clear();
    }

    public List<String> logoutAll(Context context) {
        ArrayList arrayList = new ArrayList();
        Set<String> allSessionSites = SessionManager.INSTANCE.getAllSessionSites();
        for (String str : this.mServiceProviderMap.keySet()) {
            if (this.mServiceProviderMap.get(str) != null && !TextUtils.equals(str, AliMemberSDK.getMasterSite())) {
                if (allSessionSites != null) {
                    allSessionSites.remove(str);
                }
                this.mServiceProviderMap.get(str).logout(context, str);
                arrayList.add(str);
            }
        }
        if (allSessionSites != null) {
            for (String str2 : allSessionSites) {
                try {
                    if (!TextUtils.equals(str2, AliMemberSDK.getMasterSite())) {
                        arrayList.add(str2);
                        ((SessionService) AliMemberSDK.getService(SessionService.class)).logout(str2);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return arrayList;
    }
}
