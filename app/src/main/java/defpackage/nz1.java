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
import android.service.notification.StatusBarNotification;
import android.widget.RemoteViews;
import java.util.Random;
import net.metaquotes.channels.PushMessage;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class nz1 {
    private static int e = 1;
    private static String f;
    private static long g;
    private final d2 a;
    private final wd2 b;
    private final wy1 c;
    private final ax0 d;

    public nz1(d2 d2Var, wd2 wd2Var, wy1 wy1Var, ax0 ax0Var) {
        this.a = d2Var;
        this.b = wd2Var;
        this.c = wy1Var;
        this.d = ax0Var;
    }

    private void a() {
        this.b.putInt("GCM.Messages", i() + 1);
    }

    public static String b(String str) {
        return "Broker".equalsIgnoreCase(str) ? "internal:Broker" : "Hosting Server".equalsIgnoreCase(str) ? "internal:Hosting" : xy1.d(str) ? "internal:Mql5" : xy1.g(str) ? "internal:Terminal" : "MQL5 Storage".equalsIgnoreCase(str) ? "internal:Storage" : "internal:Other";
    }

    public static void c(Context context) {
        if (context != null) {
            oo1.c(context).b();
        }
    }

    private boolean d(long j, String str) {
        int i;
        if ((xy1.b(str) || this.d.e()) && (i = e) != 0) {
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
        StatusBarNotification[] activeNotifications;
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (Build.VERSION.SDK_INT < 23) {
                return 0;
            }
            activeNotifications = notificationManager.getActiveNotifications();
            return activeNotifications.length;
        } catch (Exception e2) {
            e2.printStackTrace();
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
        PendingIntent activity = PendingIntent.getActivity(context, xy1.b(pushMessage.getCategory()) ? (int) (pushMessage.getId() % 2147483647L) : n(pushMessage.getCategory()), intent, o(false));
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
        builder.setContentTitle(author).setContentText(payload).setTicker(str).setSmallIcon(this.d.d() ? u02.B : u02.Q).setAutoCancel(true).setDefaults(i).setContentIntent(activity);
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
        if (!xy1.b(str)) {
            return null;
        }
        Bitmap Y = this.a.Y(this.a.J(j), false);
        if (Y != null) {
            return r(Y);
        }
        return null;
    }

    private Bitmap l(Context context, String str) {
        return r(BitmapFactory.decodeResource(context.getResources(), this.d.d() ? u02.w : cz1.a(str)));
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
            return (z || Build.VERSION.SDK_INT < 23) ? 134217728 : 201326592;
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
        builder.setStyle(gz1.a());
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), p12.l0);
        if (bitmap != null) {
            remoteViews.setImageViewBitmap(c12.K1, bitmap);
        }
        int i = c12.B0;
        remoteViews.setTextViewText(i, str);
        int i2 = c12.A0;
        remoteViews.setTextViewText(i2, str2);
        builder.setCustomContentView(remoteViews);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), p12.m0);
        if (bitmap2 != null) {
            remoteViews2.setImageViewBitmap(c12.K1, bitmap2);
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
                    fz1.a();
                    NotificationChannel a = tt0.a(h, h, 4);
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
