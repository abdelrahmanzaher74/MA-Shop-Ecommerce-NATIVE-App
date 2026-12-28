# M&A Shop

Native Android shopping app for footwear and sportswear, built with Kotlin and Firebase as an academic project at Modern Academy for Engineering.

## Features

- Sign up and log in with email, including email verification and password reset
- Home screen with banners, brands and popular products
- Product search by name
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

## Run it

1. Clone the repository:
   ```bash
   git clone https://github.com/abdelrahmanzaher74/MA-Shop-Ecommerce-NATIVE-App.git
   ```
2. Open the folder in Android Studio.
3. To use your own Firebase project, replace `app/google-services.json`, enable email sign-in, and add `Banner`, `Category` and `Items` to the Realtime Database.
4. Run the app on a device or emulator with Android 7.0 (API 24) or later.

## Team

| Name | Role |
|---|---|
| [Abdelrahman Zaher](https://github.com/abdelrahmanzaher74) | Lead developer: Kotlin code, Firebase integration and database design |
| Shahd Ahmed | UI/UX design: concept, wireframes and main UI structure |
| Yara Emad | UI/UX design: refinement and screen mockups |
