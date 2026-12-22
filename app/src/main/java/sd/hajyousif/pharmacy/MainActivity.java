package sd.hajyousif.pharmacy;
import android.app.Activity;
import android.content.*;
import android.net.Uri;
import android.os.*;
import android.webkit.*;
import android.widget.Toast;

public class MainActivity extends Activity {
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    WebView w = new WebView(this);
    w.getSettings().setJavaScriptEnabled(true);
    w.getSettings().setDomStorageEnabled(true);
    w.setWebChromeClient(new WebChromeClient());
    w.setWebViewClient(new WebViewClient() {
      @Override public boolean shouldOverrideUrlLoading(WebView v, String url) {
        try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); }
        catch (Exception e) { Toast.makeText(MainActivity.this, "ما في تطبيق يفتح الرابط", Toast.LENGTH_LONG).show(); }
        return true;
      }
    });
    w.addJavascriptInterface(this, "Android");
    w.loadUrl("file:///android_asset/index.html");
    setContentView(w);
    if (Build.VERSION.SDK_INT >= 33) requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1);
  }
  @JavascriptInterface public void schedule(String id, String time, String text) {
    getSharedPreferences("r", 0).edit().putString(id, time + "|" + text).apply();
    Alarm.set(this, id, Long.parseLong(time), text);
  }
  @JavascriptInterface public void cancel(String id) {
    getSharedPreferences("r", 0).edit().remove(id).apply();
    Alarm.cancel(this, id);
  }
}
