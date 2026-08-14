import 'package:freezed_annotation/freezed_annotation.dart';

part 'user_info.freezed.dart';
part 'user_info.g.dart';

/// 用户信息 (字段逆向自原App UserInfo.kt)
@freezed
class UserInfo with _$UserInfo {
  const factory UserInfo({
    @JsonKey(name: 'midNickName') String? midNickName,
    @JsonKey(name: 'campusNickName') String? campusNickName,
    @JsonKey(name: 'phone') String? phone,
    @JsonKey(name: 'avatarUrl') String? avatarUrl,
    @JsonKey(name: 'doHaveLogin') @Default(false) bool doHaveLogin,
    @JsonKey(name: 'realNameAuthentication') @Default(false) bool realNameAuthentication,
  }) = _UserInfo;

  factory UserInfo.fromJson(Map<String, dynamic> json) =>
      _$UserInfoFromJson(json);
}
