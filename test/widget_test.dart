import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:flutter_test/flutter_test.dart';

import 'package:kaltsit_campus/app.dart';

void main() {
  testWidgets('App 启动后显示首页标题', (WidgetTester tester) async {
    await tester.pumpWidget(
      const ProviderScope(child: KaltsitCampusApp()),
    );
    await tester.pumpAndSettle();

    expect(find.text('Kaltsit Campus'), findsWidgets);
  });
}
