import 'package:flutter_test/flutter_test.dart';
import 'package:ableready/main.dart';

void main() {
  testWidgets('AbleReady welcome screen renders', (WidgetTester tester) async {
    await tester.pumpWidget(const AbleReadyApp());
    expect(find.text('AbleReady'), findsOneWidget);
    expect(find.text('Get Started'), findsOneWidget);
  });
}
