package defpackage;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import android.widget.RemoteViews;
import java.util.Random;
import net.metaquotes.channels.PushMessage;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class x82 {
    private static int e = 1;
    private static String f;
    private static long g;
    private final e2 a;
    private final yo2 b;
    private final h82 c;
    private final m11 d;

    public x82(e2 e2Var, yo2 yo2Var, h82 h82Var, m11 m11Var) {
        this.a = e2Var;
        this.b = yo2Var;
        this.c = h82Var;
        this.d = m11Var;
    }

    private void a() {
        this.b.putInt("GCM.Messages", i() + 1);
    }

    public static String b(String str) {
        return "Broker".equalsIgnoreCase(str) ? "internal:Broker" : "Hosting Server".equalsIgnoreCase(str) ? "internal:Hosting" : i82.d(str) ? "internal:Mql5" : i82.g(str) ? "internal:Terminal" : "MQL5 Storage".equalsIgnoreCase(str) ? "internal:Storage" : "internal:Other";
    }

    public static void c(Context context) {
        if (context != null) {
            mw1.c(context).b();
        }
    }

    private boolean d(long j, String str) {
        int i;
        if ((i82.b(str) || this.d.e()) && (i = e) != 0) {
            if (i != 2) {
                if (i != 3) {
                    return true;
                }
                long j2 = g;
                return j2 != j || j2 == 0;
            }
            if (f != str) {
                return true;
            }
        }
        return false;
    }

    public static void e(String str) {
        e = 2;
        f = str;
    }

    public static void f(long j) {
        e = 3;
        g = j;
    }

    public static int g(Context context) {
        try {
            return ((NotificationManager) context.getSystemService("notification")).getActiveNotifications().length;
        } catch (Exception e2) {
            Log.e("PushManager", e2.getMessage(), e2);
            return 0;
        }
    }

    private static String h(String str) {
        str.getClass();
        switch (str) {
            case "MQL5.com":
                return "MQL5.com";
            case "Chat":
                return "Chat";
            case "MetaTrader 5 Terminal":
            case "MetaTrader 4 Terminal":
                return "MetaTrader Terminal";
            case "Broker":
                return "Broker";
            default:
                return "Other";
        }
    }

    private int i() {
        return this.b.getInt("GCM.Messages", 0);
    }

    private Notification j(long j, PushMessage pushMessage, Context context, Intent intent, int i, Uri uri, int i2, Bitmap bitmap) {
        String str;
        if (context == null || intent == null) {
            return null;
        }
        PendingIntent activity = PendingIntent.getActivity(context, i82.b(pushMessage.getCategory()) ? (int) (pushMessage.getId() % 2147483647L) : n(pushMessage.getCategory()), intent, o(false));
        String author = pushMessage.getAuthor();
        String payload = pushMessage.getPayload();
        if (payload == null || payload.length() <= 110) {
            str = payload;
        } else {
            str = payload.substring(0, 110) + "…";
        }
        Notification.Builder builder = new Notification.Builder(context);
        Bitmap k = bitmap != null ? bitmap : k(j, pushMessage.getCategory());
        if (k == null) {
            k = l(context, pushMessage.getCategory());
        }
        Bitmap bitmap2 = k;
        builder.setContentTitle(author).setContentText(payload).setTicker(str).setSmallIcon(this.d.d() ? ea2.A : ea2.P).setAutoCancel(true).setDefaults(i).setContentIntent(activity);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 24) {
            s(context, builder, author, payload, bitmap2, bitmap);
        }
        if (i3 >= 26) {
            builder.setChannelId(h(pushMessage.getCategory()));
        }
        builder.setPriority(1);
        if (uri != null) {
            builder.setSound(uri);
        }
        if (i3 < 26 && i2 > 1) {
            builder.setSubText(String.valueOf(i2));
        }
        return builder.build();
    }

    private Bitmap k(long j, String str) {
        if (!i82.b(str)) {
            return null;
        }
        Bitmap Y = this.a.Y(this.a.J(j), false);
        if (Y != null) {
            return r(Y);
        }
        return null;
    }

    private Bitmap l(Context context, String str) {
        return r(BitmapFactory.decodeResource(context.getResources(), this.d.d() ? ea2.v : n82.a(str)));
    }

    private static int m() {
        return new Random().nextInt(100);
    }

    private int n(String str) {
        int i;
        if (str == null) {
            i = ((int) System.currentTimeMillis()) / 1000000;
        } else {
            int i2 = 0;
            for (int i3 = 0; i3 < str.length(); i3++) {
                i2 += str.charAt(i3);
            }
            i = i2;
        }
        return i * (-1);
    }

    private int o(boolean z) {
        if (!z || Build.VERSION.SDK_INT < 31) {
            return !z ? 201326592 : 134217728;
        }
        return 167772160;
    }

    private Uri p() {
        String string = this.b.getString("GCM.Sound", Settings.System.DEFAULT_NOTIFICATION_URI.toString());
        if (string == null || string.isEmpty()) {
            return null;
        }
        return Uri.parse(string);
    }

    private static Bitmap r(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        int width = createBitmap.getWidth() / 2;
        int height = createBitmap.getHeight() / 2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setShader(bitmapShader);
        canvas.drawCircle(width, height, Math.min(width, height), paint);
        return createBitmap;
    }

    private static void s(Context context, Notification.Builder builder, String str, String str2, Bitmap bitmap, Bitmap bitmap2) {
        builder.setStyle(r82.a());
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), za2.k0);
        if (bitmap != null) {
            remoteViews.setImageViewBitmap(ma2.F1, bitmap);
        }
        int i = ma2.y0;
        remoteViews.setTextViewText(i, str);
        int i2 = ma2.x0;
        remoteViews.setTextViewText(i2, str2);
        builder.setCustomContentView(remoteViews);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), za2.l0);
        if (bitmap2 != null) {
            remoteViews2.setImageViewBitmap(ma2.F1, bitmap2);
        }
        remoteViews2.setTextViewText(i, str);
        remoteViews2.setTextViewText(i2, str2);
        builder.setCustomBigContentView(remoteViews2);
    }

    public static void u() {
        e = 1;
    }

    public void q(Activity activity) {
        this.b.putInt("GCM.Messages", 0);
        c(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void t(Context context, long j, PushMessage pushMessage, boolean z, Bitmap bitmap) {
        Context context2 = context;
        long j2 = j;
        if (context2 == null || pushMessage == null || !d(j2, pushMessage.getCategory())) {
            return;
        }
        Intent intent = new Intent(context2, (Class<?>) this.c.a());
        intent.putExtra("PUSH_CATEGORY", pushMessage.getCategory());
        intent.putExtra("PUSH_GROUP", pushMessage.getGroup());
        if (j2 != 0) {
            intent.putExtra("MainActivityPushBy", j2);
        } else {
            intent.putExtra("MainActivityPushBy", pushMessage.getCategory());
        }
        intent.setFlags(268451840);
        NotificationManager notificationManager = (NotificationManager) context2.getSystemService("notification");
        if (notificationManager == null) {
            return;
        }
        Uri p = p();
        int i = i();
        AudioManager audioManager = (AudioManager) context2.getSystemService("audio");
        int i2 = this.b.getInt("GCM.Vibration", 2);
        int i3 = (i2 == 1 ? audioManager.getRingerMode() == 1 : i2 == 2) ? 6 : 4;
        Uri uri = null;
        if (p != null && p.equals(Settings.System.DEFAULT_NOTIFICATION_URI)) {
            i3 |= 1;
            p = null;
        }
        Uri uri2 = p;
        int i4 = 0;
        for (int i5 = 2; i4 < i5; i5 = 2) {
            int i6 = i4 + 1;
            String str = uri;
            int i7 = i3;
            Notification j3 = j(j2, pushMessage, context2, intent, i7, uri2, i + 1, bitmap);
            if (j3 == null) {
                return;
            }
            String valueOf = pushMessage.getCategory() == "Chat" ? String.valueOf(j) : b(pushMessage.getCategory());
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    String h = h(pushMessage.getCategory());
                    q82.a();
                    NotificationChannel a = xx0.a(h, h, 4);
                    a.enableLights(true);
                    a.enableVibration(true);
                    notificationManager.createNotificationChannel(a);
                    notificationManager.notify(valueOf, m(), j3);
                } else {
                    notificationManager.notify(valueOf, m(), j3);
                }
                a();
                return;
            } catch (RuntimeException e2) {
                e2.printStackTrace();
                this.b.putString("GCM.Sound", str);
                i3 = i7 | 1;
                context2 = context;
                j2 = j;
                uri = str;
                uri2 = uri;
                i4 = i6;
            }
        }
    }
}
