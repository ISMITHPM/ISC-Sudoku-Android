package au.com.iansmithconsulting.sudoku;

import android.os.Bundle;
import android.webkit.JavascriptInterface;
import androidx.activity.EdgeToEdge;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getBridge().getWebView().addJavascriptInterface(new NativeAppBridge(), "NativeApp");
        EdgeToEdge.enable(this);
    }

    @androidx.annotation.Keep
    public final class NativeAppBridge {
        @JavascriptInterface
        @androidx.annotation.Keep
        public void exitApp() {
            runOnUiThread(() -> MainActivity.this.finishAndRemoveTask());
        }
    }
}