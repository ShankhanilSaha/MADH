# Wallpaper

Android Java + XML auto-changing wallpaper application converted from `Wallpaper.docx`.

## Package
`com.example.myapplication`

## Notes
- `Wallpaper.docx` contained `MainActivity.java` only; `app/src/main/res/layout/activity_main.xml` was created with `btn_click`.
- Added `android.permission.SET_WALLPAPER` to `AndroidManifest.xml`.
- Generated placeholder PNG drawables (`one.png` through `five.png`) in `app/src/main/res/drawable/` so `BitmapDrawable` conversion works out of the box.

## Files
- `app/src/main/java/com/example/myapplication/MainActivity.java`
- `app/src/main/res/layout/activity_main.xml`
- `app/src/main/res/drawable/one.png` .. `five.png`
- `app/src/main/AndroidManifest.xml`
