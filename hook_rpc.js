import Java from 'frida-java-bridge';

// 真实登录态兜底值 (抓包获取, XState 读不到时用)
const FB = {
  sid: 'YOUR_SID',
  uid: 'YOUR_UID',
  utdid: 'YOUR_UTDID',
  deviceId: 'YOUR_DEVICE_ID',
  ttid: '36324134270422@TmallCampusAndroid_5.5.2',
  appKey: '34270422',
};

let signInstance = null;
Java.perform(() => {
  Java.choose('mtopsdk.security.InnerSignImpl', {
    onMatch: function (inst) { signInstance = inst; },
    onComplete: function () { send(signInstance ? 'ok' : 'no instance'); },
  });
});

// 从 XState 实时读取一个值, 读不到就用兜底
function xs(key, fb) {
  try {
    const XState = Java.use('mtopsdk.xstate.XState');
    const v = XState.getValue(key);
    const s = v ? v.toString() : '';
    return s && s.length > 0 ? s : fb;
  } catch (_) { return fb; }
}

rpc.exports = {
  // 一次性 dump 所有签名相关 XState 值, 便于诊断
  dump: function () {
    return new Promise(function (resolve) {
      Java.perform(function () {
        resolve({
          sid: xs('sid', FB.sid),
          uid: xs('uid', FB.uid),
          utdid: xs('utdid', FB.utdid),
          deviceId: xs('deviceId', FB.deviceId),
          ttid: xs('ttid', FB.ttid),
          appKey: xs('appKey', FB.appKey),
          reqbizExt: xs('reqbiz-ext', ''),
          lat: xs('lat', ''),
          lng: xs('lng', ''),
          umt: xs('umt', ''),
        });
      });
    });
  },
  getSign: function (api, data, ts) {
    return new Promise(function (resolve, reject) {
      Java.perform(function () {
        if (!signInstance) { reject('no instance'); return; }
        try {
          // 全部实时读取, 不再硬编码 deviceId/ttid
          const sid = xs('sid', FB.sid);
          const uid = xs('uid', FB.uid);
          const utdid = xs('utdid', FB.utdid);
          const deviceId = xs('deviceId', FB.deviceId);
          const ttid = xs('ttid', FB.ttid);
          const appKey = xs('appKey', FB.appKey);
          const reqbizExt = xs('reqbiz-ext', '');
          const lat = xs('lat', '');
          const lng = xs('lng', '');

          const HashMap = Java.use('java.util.HashMap');
          const params = HashMap.$new();
          params.put('api', api);
          params.put('data', data);
          params.put('t', ts);
          params.put('appKey', appKey);
          params.put('v', '1.0');
          params.put('pv', '6.2');
          params.put('utdid', utdid);
          params.put('sid', sid);
          params.put('uid', uid);
          params.put('deviceId', deviceId);
          params.put('ttid', ttid);
          params.put('x-features', '27');
          // 真实 App 若设置了这些也一并放入 (convertInnerBaseStrMap 会读)
          if (reqbizExt) params.put('reqbiz-ext', reqbizExt);
          if (lat) params.put('lat', lat);
          if (lng) params.put('lng', lng);

          const sign = signInstance.getMtopApiSign(params, appKey, null);
          resolve({
            sign: sign,
            sid: sid, uid: uid, utdid: utdid,
            deviceId: deviceId, ttid: ttid, appKey: appKey,
            reqbizExt: reqbizExt, lat: lat, lng: lng,
          });
        } catch (e) { reject(e.toString()); }
      });
    });
  },
};
