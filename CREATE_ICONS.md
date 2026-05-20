# Launcher Icons

The project uses adaptive icons defined in:
- `/app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`
- `/app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml`

These use the pill icon (`ic_pill.xml`) with a green background.

For legacy devices (pre-API 26), you can generate icons using Android Studio:
1. Right-click on `res` folder
2. Select **New → Image Asset**
3. Choose **Launcher Icons (Adaptive and Legacy)**
4. Use the pill icon or upload a custom image
5. Click **Next** and **Finish**

This will automatically generate icons for all densities (mdpi, hdpi, xhdpi, xxhdpi, xxxhdpi).
