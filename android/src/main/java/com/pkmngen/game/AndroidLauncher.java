package com.pkmngen.game;

import android.os.Bundle;
import android.util.Log;
import android.view.WindowManager;
import com.badlogic.gdx.backends.android.AndroidApplication;
import com.badlogic.gdx.backends.android.AndroidApplicationConfiguration;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class AndroidLauncher extends AndroidApplication {
    private static final String TAG = "PokeWilds";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        unpackAssetsIfNeeded();

        AndroidApplicationConfiguration config = new AndroidApplicationConfiguration();
        config.useImmersiveMode = true;
        config.useWakelock = true;
        config.useGL30 = false;
        config.numSamples = 0;

        android.app.UiModeManager uiModeManager = (android.app.UiModeManager) getSystemService(UI_MODE_SERVICE);
        boolean isTv = uiModeManager != null && uiModeManager.getCurrentModeType() == android.content.res.Configuration.UI_MODE_TYPE_TELEVISION;
        boolean hasTouch = getPackageManager().hasSystemFeature(android.content.pm.PackageManager.FEATURE_TOUCHSCREEN);
        if (isTv || !hasTouch) {
            DrawMobileControls.visible = false;
        }

        initialize(new Game(new String[0], 2), config);
    }

    @Override
    public boolean dispatchKeyEvent(android.view.KeyEvent event) {
        if (event.getAction() == android.view.KeyEvent.ACTION_DOWN) {
            DrawMobileControls.visible = false;
        }
        return super.dispatchKeyEvent(event);
    }

    @Override
    public boolean dispatchGenericMotionEvent(android.view.MotionEvent event) {
        if ((event.getSource() & android.view.InputDevice.SOURCE_JOYSTICK) != 0 ||
            (event.getSource() & android.view.InputDevice.SOURCE_GAMEPAD) != 0) {
            DrawMobileControls.visible = false;
        }
        return super.dispatchGenericMotionEvent(event);
    }

    @Override
    public boolean dispatchTouchEvent(android.view.MotionEvent event) {
        if (event.getAction() == android.view.MotionEvent.ACTION_DOWN) {
            if (getPackageManager().hasSystemFeature(android.content.pm.PackageManager.FEATURE_TOUCHSCREEN)) {
                DrawMobileControls.visible = true;
            }
        }
        return super.dispatchTouchEvent(event);
    }

    private void unpackAssetsIfNeeded() {
        File marker = new File(getFilesDir(), ".attacks_unpacked_v1");
        File attacksDir = new File(getFilesDir(), "attacks");
        if (marker.exists() && attacksDir.exists() && attacksDir.isDirectory()) {
            return;
        }

        Log.i(TAG, "Unpacking attack animations archive on first launch...");
        try (InputStream is = getAssets().open("attacks.zip");
             ZipInputStream zis = new ZipInputStream(new BufferedInputStream(is))) {
            ZipEntry entry;
            byte[] buffer = new byte[8192];
            while ((entry = zis.getNextEntry()) != null) {
                File file = new File(getFilesDir(), entry.getName());
                if (entry.isDirectory()) {
                    file.mkdirs();
                } else {
                    File parent = file.getParentFile();
                    if (parent != null && !parent.exists()) {
                        parent.mkdirs();
                    }
                    try (FileOutputStream fos = new FileOutputStream(file);
                         BufferedOutputStream bos = new BufferedOutputStream(fos, buffer.length)) {
                        int len;
                        while ((len = zis.read(buffer)) > 0) {
                            bos.write(buffer, 0, len);
                        }
                    }
                }
                zis.closeEntry();
            }
            marker.createNewFile();
            Log.i(TAG, "Attack animations unpacked successfully.");
        } catch (IOException e) {
            Log.e(TAG, "Failed unpacking attacks.zip: " + e.getMessage(), e);
        }
    }
}
