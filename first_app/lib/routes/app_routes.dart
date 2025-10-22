import 'package:flutter/material.dart';
import '../pages/auth/login_page.dart';
import '../pages/auth/register_page.dart';
import '../pages/landing_page.dart';
import '../pages/home_page.dart';
import '../pages/second_page.dart';

class AppRoutes {
  static const String landing = '/';
  static const String login = '/login';
  static const String register = '/register';
  static const String home = '/home_page';
  static const String second_page = '/second_page';

  static final Map<String, WidgetBuilder> routes = {
    landing: (context) => LandingPage(),
    login: (context) => LoginPage(),
    register: (context) => RegisterPage(),
    home: (context) => HomePage(),
    second_page: (context) => SecondPage(),
  };
}
