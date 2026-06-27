# Asset Setup Instructions for Android Studio

This guide walks through adding your audio and card files to the Android project.

## Prerequisites

- Android Studio installed
- ArodonnaNaijaWhot project open
- Audio files (MP3) ready
- Card image files (PNG) ready

## Part 1: Adding Audio Files

### Step 1: Create Raw Resources Directory

In Android Studio:

1. Right-click on `app/src/main/res` folder in Project view
2. Select **New** → **Directory**
3. Name it `raw`
4. Press Enter

### Step 2: Create Voice Pack Directories

Within the `raw` folder you just created:

1. Create 3 new directories: `voice1`, `voice2`, `voice3`
2. Each should contain your 18 MP3 files

In Android Studio:
1. Right-click on `raw` folder
2. Select **New** → **Directory**
3. Name it `voice1`
4. Repeat for `voice2` and `voice3`

### Step 3: Add Audio Files to Voice Packs

For each voice pack (voice1, voice2, voice3):

1. Right-click on the voice directory (e.g., `raw/voice1`)
2. Select **Show in Explorer** (Windows) or **Reveal in Finder** (Mac)
3. Copy-paste your MP3 files into that folder
4. Android Studio will automatically index them

**Required audio files for each voice pack:**
```
changecard.mp3
checkup.mp3
continue.mp3
drawcard.mp3
generalmarket.mp3
givemecircle.mp3
givemecross.mp3
givemesquare.mp3
givemestar.mp3
givemetryangle.mp3
holdon.mp3
pause.mp3
pickthree.mp3
picktwo.mp3
resume.mp3
start.mp3
suspension.mp3
voicechanged.mp3
whot.mp3
```

### Step 4: Add Shared Audio Files

Also add these files directly to the `raw/` folder (not in voice subdirectories):

```
start.mp3
drawcard.mp3
changecard.mp3
checkup.mp3
continue.mp3
holdon.mp3
pause.mp3
pickthree.mp3
picktwo.mp3
resume.mp3
suspension.mp3
generalmarket.mp3
whot.mp3
```

Steps:
1. In Android Studio file explorer, right-click on `app/src/main/res/raw`
2. Select **Show in Explorer**
3. Copy-paste MP3 files directly into that folder
4. Return to Android Studio and refresh

## Part 2: Adding Card Skin Files

### Step 1: Create Card Skins Directory

1. Right-click on `app/src/main/res` folder
2. Select **New** → **Directory**
3. Name it `drawable` (if it doesn't exist)

**Note:** The drawable directory may already exist. If so, skip to Step 2.

### Step 2: Create Skin Subdirectories

Inside the `drawable` folder, create a `card_skins` folder:

1. Right-click on `drawable` folder
2. Select **New** → **Directory**
3. Name it `card_skins`

Inside `card_skins`, create three skin folders:

1. Right-click on `card_skins` folder
2. Select **New** → **Directory**
3. Create: `skin_default`, `skin_classic`, `skin_premium`

### Step 3: Add Card Images to Skins

For each skin (skin_default, skin_classic, skin_premium):

1. Right-click on the skin folder (e.g., `card_skins/skin_default`)
2. Select **Show in Explorer**
3. Copy-paste your PNG files into that folder

**Important Naming Convention:**

Files must be named with the pattern: `skin_{skinname}_{cardname}.png`

Example valid names:
```
skin_default_back.png
skin_default_circle_1.png
skin_default_circle_2.png
skin_default_circle_3.png
skin_default_circle_5.png
...
skin_default_whot_20.png
```

### Step 4: Verify File Structure

After adding all files, your structure should look like:

```
app/src/main/res/
├── raw/
│   ├── sounds/
│   │   ├── voice1/
│   │   │   ├── changecard.mp3
│   │   │   ├── checkup.mp3
│   │   │   └── ... (18 files total)
│   │   ├── voice2/
│   │   │   └── ... (18 files)
│   │   └── voice3/
│   │       └── ... (18 files)
│   ├── start.mp3
│   ├── drawcard.mp3
│   └── ... (13 shared audio files)
│
├── drawable/
│   └── card_skins/
│       ├── skin_default/
│       │   ├── skin_default_back.png
│       │   ├── skin_default_circle_1.png
│       │   └── ... (51 files total)
│       ├── skin_classic/
│       │   └── ... (51 files)
│       └── skin_premium/
│           └── ... (51 files)
│
└── ... (other resource directories)
```

## Part 3: File Validation

### Android Studio Resource Validation

Android Studio automatically validates resource files:

1. If files appear with a red underline, there's a naming error
2. Right-click on the file and select **Rename** to fix
3. Names must be lowercase with underscores only
4. No spaces or special characters

### Quick Checklist

- [ ] All MP3 files are in `raw/sounds/voice{1-3}/` directories
- [ ] All shared MP3 files are in `raw/` directory
- [ ] All PNG files are in `drawable/card_skins/skin_{name}/` directories
- [ ] Card PNG files start with `skin_{skinname}_`
- [ ] No filenames have spaces or uppercase letters
- [ ] All 51 card images per skin are present
- [ ] All 18 audio files per voice pack are present

## Part 4: Testing Asset Integration

### Test Audio Files

After adding audio files:

1. Open the project's build.gradle files
2. Android Studio should show no resource errors
3. In your code editor, type: `R.raw.start`
4. Android Studio autocomplete should show all raw audio resources
5. This indicates audio files are properly indexed

### Test Card Images

After adding card images:

1. In your code editor, type: `R.drawable.skin_default`
2. Android Studio autocomplete should show: `skin_default_back`, `skin_default_circle_1`, etc.
3. This indicates drawable resources are properly indexed

## Part 5: Gradle Build Verification

### Check Resources in Build

Run the build to verify all resources are included:

```bash
./gradlew assembleDebug
```

**Expected output:**
- No resource errors in build output
- APK builds successfully
- All resource files included in APK

### View Build Report

After successful build:

1. In Android Studio: **View** → **Tool Windows** → **Build**
2. Expand build messages
3. Should show no resource-related warnings
4. Green checkmark indicates success

## Part 6: Runtime Testing

### Test in Emulator/Device

1. Run the app on an emulator or device
2. Navigate to **Settings** screen
3. Verify:
   - Voice pack dropdown shows "Voice Pack 1", "Voice Pack 2", "Voice Pack 3"
   - Card skins dropdown shows "Classic", "Default", "Premium"
   - Card skins display correctly
   - Voice pack changes affect audio playback
   - Sounds play when expected

### Debug Resource Issues

If resources don't appear:

1. Open **Build** → **Clean Project**
2. Open **Build** → **Rebuild Project**
3. If still not working, invalidate caches:
   - **File** → **Invalidate Caches**
   - Select "Invalidate and Restart"
4. Verify file names match exactly (case-sensitive on Linux)

## Part 7: File Organization Tips

### Organizing Your Files Locally First

Before adding to Android Studio, organize them:

```
Local Folder: C:\WhotAssets\
├── audio/
│   ├── voice1/ (18 MP3 files)
│   ├── voice2/ (18 MP3 files)
│   ├── voice3/ (18 MP3 files)
│   └── shared/ (13 MP3 files)
│
└── cards/
    ├── skin_default/ (51 PNG files)
    ├── skin_classic/ (51 PNG files)
    └── skin_premium/ (51 PNG files)
```

### Batch Rename Tool

If you have files with wrong names:

Use **Bulk Rename Utility** (Windows) or **Rename extension** (Mac):

**Example transformation:**
```
From: Circle_5_default.png
To:   skin_default_circle_5.png
```

## Part 8: Troubleshooting

### Issue: Files Don't Appear in Android Studio

**Solution:**
1. Close Android Studio
2. Delete `.gradle` folder in project
3. Delete `.idea` folder in project
4. Reopen project
5. Click **File** → **Sync Now**

### Issue: Gradle Build Fails with Resource Error

**Solution:**
1. Check file names for uppercase letters or spaces
2. Rename to lowercase with underscores only
3. Run **Build** → **Clean Project**
4. Run **Build** → **Rebuild Project**

### Issue: Audio Files Not Streaming

**Solution:**
1. Verify MP3 files are valid (not corrupted)
2. Check file size (shouldn't be > 5MB each)
3. Convert to MP3 if in different format
4. Use constant bitrate (CBR) encoding

### Issue: Card Images Appear Blurry

**Solution:**
1. Check image resolution (use high-res PNGs)
2. Verify PNG files are not corrupted
3. Ensure aspect ratio is consistent
4. Resize consistently across all cards

### Issue: App Size is Too Large

**Solution:**
1. Compress PNG files using TinyPNG or similar
2. Use lossy compression for card images
3. Consider splitting into multiple APK splits by density
4. Use Android's resource optimization

## Part 9: Asset File Size Guidelines

### Audio Files
- **Per file**: 200KB - 500KB (MP3, 128kbps)
- **Per voice pack**: ~3.6MB (18 files)
- **Total audio**: ~11MB (3 voice packs + shared)

### Card Images
- **Per card**: 50KB - 100KB (PNG, 512x800)
- **Per skin**: ~2.5MB (51 cards)
- **Total cards**: ~7.5MB (3 skins)

### Total Asset Size
- **Estimated**: ~20-25MB for all assets
- This will increase APK size by ~10-15MB after compression

## Part 10: Advanced Configuration

### Using Asset Compression

In `app/build.gradle.kts`:

```kotlin
android {
    packagingOptions {
        resources {
            excludes += "/META-INF/proguard/androidx-*.pro"
        }
    }
}
```

### Selective Resource Inclusion

If you want only specific voice packs in debug/release:

```kotlin
android {
    productFlavors {
        debug {
            // Include all voice packs
        }
        release {
            // Can exclude some voice packs for smaller APK
        }
    }
}
```

## Quick Reference: File Locations

### Audio Files Location
```
project/
└── app/
    └── src/
        └── main/
            └── res/
                └── raw/
                    ├── sounds/
                    │   ├── voice1/
                    │   ├── voice2/
                    │   └── voice3/
                    └── [shared audio files]
```

### Card Files Location
```
project/
└── app/
    └── src/
        └── main/
            └── res/
                └── drawable/
                    └── card_skins/
                        ├── skin_default/
                        ├── skin_classic/
                        └── skin_premium/
```

### In Code (Resource Access)
```kotlin
// Audio
R.raw.start  // Shared sound
// Card images  
R.drawable.skin_default_circle_5  // Card from specific skin
```

## Summary Checklist

- [ ] Created `raw` directory with `sounds/voice1`, `voice2`, `voice3` subdirectories
- [ ] Added 18 audio files to each voice pack directory
- [ ] Added 13 shared audio files to `raw` directory
- [ ] Created `drawable/card_skins` directory with `skin_default`, `skin_classic`, `skin_premium`
- [ ] Added 51 correctly-named PNG files to each skin directory
- [ ] Project builds without resource errors
- [ ] Settings screen displays voice pack options
- [ ] Settings screen displays card skin options
- [ ] Audio files stream correctly when selected
- [ ] Card images display correctly when selected
- [ ] Settings persist after app restart

Once all items are checked, your assets are ready for the game!
