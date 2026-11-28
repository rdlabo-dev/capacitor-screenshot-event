package jp.rdlabo.capacitor.plugin.screenshotevent;

import android.app.Activity;
import android.os.Build;
import android.os.Environment;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.Lifecycle;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "ScreenshotEvent")
public class ScreenshotEventPlugin extends Plugin {

    private static final String PATH = Environment.getExternalStorageDirectory().toString() + "/Pictures/Screenshots/";
    private final ScreenshotEvent fileObserver = new ScreenshotEvent(PATH, this::notifyListeners);
    private Activity.ScreenCaptureCallback captureCallback;
    private boolean watching;

    @PluginMethod
    public void startWatchEvent(PluginCall call) {
        getActivity().runOnUiThread(() -> {
            watching = true;
            if (Build.VERSION.SDK_INT >= 34) {
                if (getActivity().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                    registerCaptureCallback();
                }
            } else {
                fileObserver.startWatching();
            }
            call.resolve();
        });
    }

    @PluginMethod
    public void removeWatchEvent(PluginCall call) {
        getActivity().runOnUiThread(() -> {
            stopWatching();
            call.resolve();
        });
    }

    @Override
    protected void handleOnStart() {
        if (watching && Build.VERSION.SDK_INT >= 34) {
            registerCaptureCallback();
        }
    }

    @Override
    protected void handleOnStop() {
        if (Build.VERSION.SDK_INT >= 34) {
            unregisterCaptureCallback();
        }
    }

    @Override
    protected void handleOnDestroy() {
        stopWatching();
    }

    private void stopWatching() {
        watching = false;
        if (Build.VERSION.SDK_INT >= 34) {
            unregisterCaptureCallback();
        } else {
            fileObserver.stopWatching();
        }
    }

    @RequiresApi(34)
    private void registerCaptureCallback() {
        if (captureCallback == null) {
            captureCallback = () -> notifyListeners("userDidTakeScreenshot", new JSObject());
            getActivity().registerScreenCaptureCallback(getActivity().getMainExecutor(), captureCallback);
        }
    }

    @RequiresApi(34)
    private void unregisterCaptureCallback() {
        if (captureCallback != null) {
            getActivity().unregisterScreenCaptureCallback(captureCallback);
            captureCallback = null;
        }
    }
}
