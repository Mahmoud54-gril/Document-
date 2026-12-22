package sd.hajyousif.pharmacy;
import android.content.*;
import java.util.Map;

public class Boot extends BroadcastReceiver {
  @Override public void onReceive(Context c, Intent i) {
    for (Map.Entry<String, ?> e : c.getSharedPreferences("r", 0).getAll().entrySet()) {
      String[] p = ((String) e.getValue()).split("\\|", 2);
      Alarm.set(c, e.getKey(), Long.parseLong(p[0]), p[1]);
    }
  }
}
