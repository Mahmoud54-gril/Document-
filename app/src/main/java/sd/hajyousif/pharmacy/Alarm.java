package sd.hajyousif.pharmacy;
import android.app.*;
import android.content.*;
import android.os.Build;

public class Alarm extends BroadcastReceiver {
  static PendingIntent pi(Context c, String id, String text) {
    Intent i = new Intent(c, Alarm.class).setAction(id).putExtra("text", text);
    return PendingIntent.getBroadcast(c, 0, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
  }
  static void set(Context c, String id, long time, String text) {
    ((AlarmManager) c.getSystemService(Context.ALARM_SERVICE)).setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, time, pi(c, id, text));
  }
  static void cancel(Context c, String id) {
    ((AlarmManager) c.getSystemService(Context.ALARM_SERVICE)).cancel(pi(c, id, ""));
  }
  @Override public void onReceive(Context c, Intent i) {
    NotificationManager n = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
    Notification.Builder b;
    if (Build.VERSION.SDK_INT >= 26) {
      n.createNotificationChannel(new NotificationChannel("r", "تذكير الجرعات", NotificationManager.IMPORTANCE_HIGH));
      b = new Notification.Builder(c, "r");
    } else b = new Notification.Builder(c);
    PendingIntent open = PendingIntent.getActivity(c, 0, new Intent(c, MainActivity.class), PendingIntent.FLAG_IMMUTABLE);
    n.notify(i.getAction().hashCode(), b.setSmallIcon(android.R.drawable.ic_popup_reminder)
      .setContentTitle("دواء قرب يخلص").setContentText(i.getStringExtra("text"))
      .setContentIntent(open).setAutoCancel(true).build());
    c.getSharedPreferences("r", 0).edit().remove(i.getAction()).apply();
  }
}
