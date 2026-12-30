# M&A Shop

Native Android shopping app for footwear and sportswear, built with Kotlin and Firebase as an academic project at Modern Academy for Engineering.

<p>
  <img src="images/home.jpg" width="200" alt="Home screen with brands, a banner and products">
  <img src="images/product.jpg" width="200" alt="Product page with colors and sizes">
  <img src="images/cart.jpg" width="200" alt="Cart with quantities and totals">
  <img src="images/order.jpg" width="200" alt="Order details with tracking steps">
</p>

## Try it

1. On an Android phone (Android 7.0 or later), download **[ma-shop.apk](https://github.com/abdelrahmanzaher74/MA-Shop-Ecommerce-NATIVE-App/releases/latest/download/ma-shop.apk)**.
2. Open the file and allow the install. Android may warn you, because the app does not come from the Play Store.
3. Tap **Let's Start**, then **Continue as guest**. You can browse, fill the cart and place an order without an account.

This is a demo. Orders stay on your phone, and nothing is sold or delivered.

## Features

- Shop as a guest, or sign up with email, including email verification and password reset
- Home screen with banners, brands and popular products
- Product search by any part of the name
- Product details with images, colors and sizes
- Cart with quantities, tax and delivery cost
- Checkout with a shipping address and cash on delivery
- Order confirmation, order list and order details
- User profile

## Built with

| Area | Tools |
|---|---|
| Language | Kotlin |
| UI | XML layouts, View Binding, Material Components, Lottie |
| Architecture | ViewModel and LiveData for the home and search screens |
| Sign-in | Firebase Authentication |
| User data | Cloud Firestore |
| Product catalog | Firebase Realtime Database |
| Images | Glide |

## Current limitations

- Orders are saved on the device only. They do not sync to a server.
- Card payment is shown at checkout but does not work yet.
- The cart does not keep the chosen size and color.
- Favorites, notifications, saved addresses and settings are not built yet.

## Run it from the code

1. Clone the repository:
   ```bash
   git clone https://github.com/abdelrahmanzaher74/MA-Shop-Ecommerce-NATIVE-App.git
   ```
2. Open the folder in Android Studio, which includes the Java 17 it needs.
3. To use your own Firebase project, replace `app/google-services.json`, enable email sign-in, and add `Banner`, `Category` and `Items` to the Realtime Database.
4. Run the app on a device or emulator with Android 7.0 (API 24) or later.

GitHub runs the unit tests and builds the APK on every push.

## Team

| Name | Role |
|---|---|
| [Abdelrahman Zaher](https://github.com/abdelrahmanzaher74) | Lead developer: Kotlin code, Firebase integration and database design |
| Shahd Ahmed | UI/UX design: concept, wireframes and main UI structure |
| Yara Emad | UI/UX design: refinement and screen mockups |
