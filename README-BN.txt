Tanvir Router Manager - APK build without Android Studio
=======================================================

এই ZIP-এর GitHub Actions workflow দিয়ে Android Studio ইনস্টল না করেও cloud-এ APK build করা যায়।

ধাপ:
1. https://github.com এ account তৈরি/লগইন করো।
2. New repository তৈরি করো; নাম দাও TanvirRouterManager; Public বা Private যেকোনোটি।
3. Add file > Upload files নির্বাচন করে এই ZIP extract করে পাওয়া সব ফাইল ও .github ফোল্ডার upload করো।
   গুরুত্বপূর্ণ: .github ফোল্ডারসহ upload করতে হবে।
4. Commit changes চাপো।
5. Repository-র Actions tab খোলো।
6. বাম পাশে "Build Android APK" workflow নির্বাচন করো।
7. Run workflow > Run workflow চাপো।
8. Build শেষ হলে নিচে Artifacts থেকে TanvirRouterManager-debug-apk ডাউনলোড করো।
9. ZIP artifact extract করে app-debug.apk ফোনে পাঠিয়ে ইনস্টল করো।

দ্রষ্টব্য:
- APK debug build; Play Store release/signing নয়।
- Router admin page খোলার জন্য ফোনটি নিজের Mercusys Wi-Fi-তে যুক্ত থাকতে হবে।
- অ্যাপের এই প্রাথমিক সংস্করণটি Dashboard ও Admin shortcut; সব advanced router control এখনো বাস্তবায়িত নয়।
